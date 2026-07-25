import { useCallback, useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import {
  Box,
  Typography,
  Paper,
  Tabs,
  Tab,
  Grid,
  Chip,
  Button,
  Stack,
  Divider,
} from '@mui/material';
import EditIcon from '@mui/icons-material/EditOutlined';
import AddIcon from '@mui/icons-material/AddOutlined';
import ArrowBackIcon from '@mui/icons-material/ArrowBackOutlined';
import { toast } from 'react-toastify';
import Loader from '../components/common/Loader';
import EmptyState from '../components/common/EmptyState';
import DetailRow from '../components/common/DetailRow';
import DataTable from '../components/common/DataTable';
import { getCompleteProfile } from '../services/ngoService';
import { enumToLabel } from '../utils/enums';
import { ROUTES, buildRoute } from '../routes/routePaths';

const STATUS_COLOR = {
  ACTIVE: 'success',
  INACTIVE: 'default',
  SUSPENDED: 'warning',
  UNDER_REVIEW: 'info',
  DEREGISTERED: 'error',
};

const TABS = ['General', 'Registration', 'Tax Details', '12A / 80G', 'FCRA', 'Bank Accounts', 'Branches'];

function TabPanel({ active, children }) {
  if (!active) return null;
  return <Box sx={{ pt: 3 }}>{children}</Box>;
}

function SectionEmpty({ label, onAdd }) {
  return (
    <EmptyState
      title={`No ${label} on file`}
      description={`Add ${label.toLowerCase()} details for this NGO.`}
      action={
        <Button variant="contained" startIcon={<AddIcon />} onClick={onAdd}>
          Add {label}
        </Button>
      }
    />
  );
}

function NgoDetailsPage() {
  const { ngoId } = useParams();
  const navigate = useNavigate();
  const [profile, setProfile] = useState(null);
  const [loading, setLoading] = useState(true);
  const [tab, setTab] = useState(0);

  const load = useCallback(async () => {
    setLoading(true);
    try {
      const data = await getCompleteProfile(ngoId);
      setProfile(data);
    } catch (err) {
      toast.error(err.message || 'Failed to load NGO profile.');
    } finally {
      setLoading(false);
    }
  }, [ngoId]);

  useEffect(() => {
    load();
  }, [load]);

  if (loading) return <Loader message="Loading NGO profile..." />;
  if (!profile) return <EmptyState title="NGO not found" />;

  const { ngo, registration, taxDetails, taxExemption, fcra, bankAccounts = [], branches = [] } = profile;

  const bankColumns = [
    { field: 'bankName', headerName: 'Bank', flex: 1, minWidth: 150 },
    { field: 'accountNumber', headerName: 'Account Number', width: 170 },
    { field: 'accountType', headerName: 'Type', width: 120, valueFormatter: (p) => enumToLabel(p.value) },
    {
      field: 'primaryAccount',
      headerName: 'Primary',
      width: 100,
      renderCell: (p) => (p.value ? <Chip label="Primary" size="small" color="primary" /> : null),
    },
    { field: 'status', headerName: 'Status', width: 110, valueFormatter: (p) => enumToLabel(p.value) },
  ];

  const branchColumns = [
    { field: 'branchName', headerName: 'Branch', flex: 1, minWidth: 160 },
    { field: 'branchCode', headerName: 'Code', width: 110 },
    { field: 'branchType', headerName: 'Type', width: 150, valueFormatter: (p) => enumToLabel(p.value) },
    { field: 'city', headerName: 'City', width: 130 },
    { field: 'state', headerName: 'State', width: 130 },
    { field: 'status', headerName: 'Status', width: 110, valueFormatter: (p) => enumToLabel(p.value) },
  ];

  return (
    <Box>
      <Button startIcon={<ArrowBackIcon />} onClick={() => navigate(ROUTES.NGO_LIST)} sx={{ mb: 2 }}>
        Back to NGOs
      </Button>

      <Paper variant="outlined" sx={{ p: 3, mb: 3 }}>
        <Stack direction="row" justifyContent="space-between" alignItems="flex-start" flexWrap="wrap" gap={2}>
          <Box>
            <Stack direction="row" spacing={1.5} alignItems="center" flexWrap="wrap">
              <Typography variant="h5" fontWeight={700}>
                {ngo.ngoName}
              </Typography>
              <Chip
                label={enumToLabel(ngo.status)}
                size="small"
                color={STATUS_COLOR[ngo.status] || 'default'}
              />
            </Stack>
            <Typography variant="body2" color="text.secondary">
              {ngo.ngoCode} &middot; {enumToLabel(ngo.ngoType)}
            </Typography>
          </Box>
          <Button variant="contained" startIcon={<EditIcon />} onClick={() => navigate(buildRoute.ngoEdit(ngoId))}>
            Edit NGO
          </Button>
        </Stack>
      </Paper>

      <Paper variant="outlined" sx={{ p: { xs: 2, sm: 3 } }}>
        <Tabs value={tab} onChange={(_, v) => setTab(v)} variant="scrollable" scrollButtons="auto">
          {TABS.map((label) => (
            <Tab key={label} label={label} />
          ))}
        </Tabs>
        <Divider />

        <TabPanel active={tab === 0}>
          <Grid container spacing={2.5}>
            <DetailRow label="NGO Name" value={ngo.ngoName} />
            <DetailRow label="Short Name" value={ngo.shortName} />
            <DetailRow label="NGO Code" value={ngo.ngoCode} />
            <DetailRow label="NGO Type" value={enumToLabel(ngo.ngoType)} />
            <DetailRow label="Established Date" value={ngo.establishedDate} />
            <DetailRow label="Status" value={enumToLabel(ngo.status)} />
            <DetailRow label="Email" value={ngo.email} />
            <DetailRow label="Mobile" value={ngo.mobile} />
            <DetailRow label="Alternate Mobile" value={ngo.alternateMobile} />
            <DetailRow label="Website" value={ngo.website} />
            <DetailRow label="Address" value={ngo.address} xs={12} sm={12} />
            <DetailRow label="City" value={ngo.city} />
            <DetailRow label="District" value={ngo.district} />
            <DetailRow label="State" value={ngo.state} />
            <DetailRow label="Pincode" value={ngo.pincode} />
            <DetailRow label="Mission" value={ngo.mission} xs={12} sm={12} />
            <DetailRow label="Vision" value={ngo.vision} xs={12} sm={12} />
            <DetailRow label="About" value={ngo.about} xs={12} sm={12} />
          </Grid>
        </TabPanel>

        <TabPanel active={tab === 1}>
          {registration ? (
            <>
              <Grid container spacing={2.5}>
                <DetailRow label="Registration Type" value={enumToLabel(registration.registrationType)} />
                <DetailRow label="Registration Number" value={registration.registrationNumber} />
                <DetailRow label="Registration Date" value={registration.registrationDate} />
                <DetailRow label="Issuing Authority" value={registration.issuingAuthority} />
                <DetailRow label="Valid Till" value={registration.validTill} />
              </Grid>
              <Box sx={{ mt: 3 }}>
                <Button startIcon={<EditIcon />} onClick={() => navigate(buildRoute.registrationForm(ngoId))}>
                  Edit Registration
                </Button>
              </Box>
            </>
          ) : (
            <SectionEmpty label="Registration" onAdd={() => navigate(buildRoute.registrationForm(ngoId))} />
          )}
        </TabPanel>

        <TabPanel active={tab === 2}>
          {taxDetails ? (
            <>
              <Grid container spacing={2.5}>
                <DetailRow label="PAN Number" value={taxDetails.panNumber} />
                <DetailRow label="PAN Holder Name" value={taxDetails.panHolderName} />
                <DetailRow label="GST Available" value={taxDetails.gstAvailable ? 'Yes' : 'No'} />
                <DetailRow label="GST Number" value={taxDetails.gstNumber} />
                <DetailRow label="GST Registration Date" value={taxDetails.gstRegistrationDate} />
              </Grid>
              <Box sx={{ mt: 3 }}>
                <Button startIcon={<EditIcon />} onClick={() => navigate(buildRoute.taxDetailsForm(ngoId))}>
                  Edit Tax Details
                </Button>
              </Box>
            </>
          ) : (
            <SectionEmpty label="Tax Details" onAdd={() => navigate(buildRoute.taxDetailsForm(ngoId))} />
          )}
        </TabPanel>

        <TabPanel active={tab === 3}>
          {taxExemption ? (
            <>
              <Grid container spacing={2.5}>
                <DetailRow label="12A Registration No." value={taxExemption.registration12A} />
                <DetailRow label="12A Registration Date" value={taxExemption.registrationDate12A} />
                <DetailRow label="12A Expiry Date" value={taxExemption.expiryDate12A} />
                <DetailRow label="80G Registration No." value={taxExemption.registration80G} />
                <DetailRow label="80G Registration Date" value={taxExemption.registrationDate80G} />
                <DetailRow label="80G Expiry Date" value={taxExemption.expiryDate80G} />
              </Grid>
              <Box sx={{ mt: 3 }}>
                <Button startIcon={<EditIcon />} onClick={() => navigate(buildRoute.taxExemptionForm(ngoId))}>
                  Edit Tax Exemption
                </Button>
              </Box>
            </>
          ) : (
            <SectionEmpty label="Tax Exemption" onAdd={() => navigate(buildRoute.taxExemptionForm(ngoId))} />
          )}
        </TabPanel>

        <TabPanel active={tab === 4}>
          {fcra ? (
            <>
              <Grid container spacing={2.5}>
                <DetailRow label="Has FCRA" value={fcra.hasFcra ? 'Yes' : 'No'} />
                <DetailRow label="FCRA Number" value={fcra.fcraNumber} />
                <DetailRow label="Registration Date" value={fcra.registrationDate} />
                <DetailRow label="Expiry Date" value={fcra.expiryDate} />
                <DetailRow label="Designated Bank" value={fcra.designatedBank} />
                <DetailRow label="Branch Name" value={fcra.branchName} />
                <DetailRow label="Account Number" value={fcra.accountNumber} />
                <DetailRow label="SWIFT Code" value={fcra.swiftCode} />
              </Grid>
              <Box sx={{ mt: 3 }}>
                <Button startIcon={<EditIcon />} onClick={() => navigate(buildRoute.fcraForm(ngoId))}>
                  Edit FCRA
                </Button>
              </Box>
            </>
          ) : (
            <SectionEmpty label="FCRA" onAdd={() => navigate(buildRoute.fcraForm(ngoId))} />
          )}
        </TabPanel>

        <TabPanel active={tab === 5}>
          <Stack direction="row" justifyContent="flex-end" sx={{ mb: 2 }}>
            <Button variant="contained" onClick={() => navigate(buildRoute.bankAccounts(ngoId))}>
              Manage Bank Accounts
            </Button>
          </Stack>
          <DataTable
            rows={bankAccounts}
            columns={bankColumns}
            searchPlaceholder="Search bank accounts..."
            emptyTitle="No bank accounts yet"
            emptyDescription="Add a bank account for this NGO."
            emptyAction={
              <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(buildRoute.bankAccountNew(ngoId))}>
                Add Bank Account
              </Button>
            }
          />
        </TabPanel>

        <TabPanel active={tab === 6}>
          <Stack direction="row" justifyContent="flex-end" sx={{ mb: 2 }}>
            <Button variant="contained" onClick={() => navigate(buildRoute.branches(ngoId))}>
              Manage Branches
            </Button>
          </Stack>
          <DataTable
            rows={branches}
            columns={branchColumns}
            searchPlaceholder="Search branches..."
            emptyTitle="No branches yet"
            emptyDescription="Add a branch for this NGO."
            emptyAction={
              <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(buildRoute.branchNew(ngoId))}>
                Add Branch
              </Button>
            }
          />
        </TabPanel>
      </Paper>
    </Box>
  );
}

export default NgoDetailsPage;
