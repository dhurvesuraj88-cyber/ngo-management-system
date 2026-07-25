import { useCallback, useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import {
  Box,
  Typography,
  Button,
  Chip,
  IconButton,
  Tooltip,
  Stack,
  Dialog,
  DialogTitle,
  DialogContent,
  Grid,
} from '@mui/material';
import AddIcon from '@mui/icons-material/Add';
import VisibilityIcon from '@mui/icons-material/VisibilityOutlined';
import EditIcon from '@mui/icons-material/EditOutlined';
import DeleteIcon from '@mui/icons-material/DeleteOutline';
import ArrowBackIcon from '@mui/icons-material/ArrowBackOutlined';
import { toast } from 'react-toastify';
import DataTable from '../components/common/DataTable';
import Loader from '../components/common/Loader';
import ConfirmDialog from '../components/common/ConfirmDialog';
import DetailRow from '../components/common/DetailRow';
import { getAllBankAccounts, deleteBankAccount } from '../services/bankAccountService';
import { enumToLabel } from '../utils/enums';
import { buildRoute } from '../routes/routePaths';

function BankAccountsPage() {
  const { ngoId } = useParams();
  const navigate = useNavigate();
  const [accounts, setAccounts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [viewTarget, setViewTarget] = useState(null);
  const [deleteTarget, setDeleteTarget] = useState(null);
  const [deleting, setDeleting] = useState(false);

  const load = useCallback(async () => {
    setLoading(true);
    try {
      const data = await getAllBankAccounts(ngoId);
      setAccounts(data);
    } catch (err) {
      toast.error(err.message || 'Failed to load bank accounts.');
    } finally {
      setLoading(false);
    }
  }, [ngoId]);

  useEffect(() => {
    load();
  }, [load]);

  const handleDeleteConfirm = async () => {
    if (!deleteTarget) return;
    setDeleting(true);
    try {
      await deleteBankAccount(ngoId, deleteTarget.id);
      toast.success(`Bank account "${deleteTarget.bankName}" deleted.`);
      setDeleteTarget(null);
      load();
    } catch (err) {
      toast.error(err.message || 'Failed to delete bank account.');
    } finally {
      setDeleting(false);
    }
  };

  const columns = [
    { field: 'bankName', headerName: 'Bank', flex: 1, minWidth: 150 },
    { field: 'branchName', headerName: 'Branch', width: 150 },
    { field: 'ifsc', headerName: 'IFSC', width: 130 },
    { field: 'accountNumber', headerName: 'Account Number', width: 170 },
    { field: 'accountType', headerName: 'Type', width: 110, valueFormatter: (p) => enumToLabel(p.value) },
    {
      field: 'primaryAccount',
      headerName: 'Primary',
      width: 100,
      renderCell: (p) => (p.value ? <Chip label="Primary" size="small" color="primary" /> : null),
    },
    {
      field: 'status',
      headerName: 'Status',
      width: 110,
      renderCell: (p) => (
        <Chip label={enumToLabel(p.value)} size="small" color={p.value === 'ACTIVE' ? 'success' : 'default'} variant="outlined" />
      ),
    },
    {
      field: 'actions',
      headerName: 'Actions',
      width: 140,
      sortable: false,
      filterable: false,
      renderCell: (params) => (
        <Stack direction="row" spacing={0.5}>
          <Tooltip title="View">
            <IconButton size="small" onClick={() => setViewTarget(params.row)}>
              <VisibilityIcon fontSize="small" />
            </IconButton>
          </Tooltip>
          <Tooltip title="Edit">
            <IconButton size="small" onClick={() => navigate(buildRoute.bankAccountEdit(ngoId, params.row.id))}>
              <EditIcon fontSize="small" />
            </IconButton>
          </Tooltip>
          <Tooltip title="Delete">
            <IconButton size="small" color="error" onClick={() => setDeleteTarget(params.row)}>
              <DeleteIcon fontSize="small" />
            </IconButton>
          </Tooltip>
        </Stack>
      ),
    },
  ];

  if (loading) return <Loader message="Loading bank accounts..." />;

  return (
    <Box>
      <Button startIcon={<ArrowBackIcon />} onClick={() => navigate(buildRoute.ngoDetails(ngoId))} sx={{ mb: 2 }}>
        Back to NGO
      </Button>

      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h5" fontWeight={700}>
          Bank Accounts
        </Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(buildRoute.bankAccountNew(ngoId))}>
          Add Bank Account
        </Button>
      </Box>

      <DataTable
        rows={accounts}
        columns={columns}
        searchPlaceholder="Search bank accounts..."
        emptyTitle="No bank accounts yet"
        emptyDescription="Add a bank account for this NGO."
        emptyAction={
          <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(buildRoute.bankAccountNew(ngoId))}>
            Add Bank Account
          </Button>
        }
      />

      <Dialog open={!!viewTarget} onClose={() => setViewTarget(null)} maxWidth="sm" fullWidth>
        <DialogTitle>Bank Account Details</DialogTitle>
        <DialogContent>
          {viewTarget && (
            <Grid container spacing={2.5} sx={{ pt: 1 }}>
              <DetailRow label="Bank Name" value={viewTarget.bankName} />
              <DetailRow label="Branch Name" value={viewTarget.branchName} />
              <DetailRow label="IFSC" value={viewTarget.ifsc} />
              <DetailRow label="Account Number" value={viewTarget.accountNumber} />
              <DetailRow label="Account Holder" value={viewTarget.accountHolder} />
              <DetailRow label="Account Type" value={enumToLabel(viewTarget.accountType)} />
              <DetailRow label="Primary Account" value={viewTarget.primaryAccount ? 'Yes' : 'No'} />
              <DetailRow label="Status" value={enumToLabel(viewTarget.status)} />
            </Grid>
          )}
        </DialogContent>
      </Dialog>

      <ConfirmDialog
        open={!!deleteTarget}
        title="Delete Bank Account"
        message={`Are you sure you want to delete "${deleteTarget?.bankName} - ${deleteTarget?.accountNumber}"?`}
        confirmLabel="Delete"
        loading={deleting}
        onConfirm={handleDeleteConfirm}
        onCancel={() => setDeleteTarget(null)}
      />
    </Box>
  );
}

export default BankAccountsPage;
