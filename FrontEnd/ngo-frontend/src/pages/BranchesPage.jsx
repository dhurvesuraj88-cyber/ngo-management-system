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
import { getAllBranches, deleteBranch } from '../services/branchService';
import { enumToLabel } from '../utils/enums';
import { buildRoute } from '../routes/routePaths';

function BranchesPage() {
  const { ngoId } = useParams();
  const navigate = useNavigate();
  const [branches, setBranches] = useState([]);
  const [loading, setLoading] = useState(true);
  const [viewTarget, setViewTarget] = useState(null);
  const [deleteTarget, setDeleteTarget] = useState(null);
  const [deleting, setDeleting] = useState(false);

  const load = useCallback(async () => {
    setLoading(true);
    try {
      const data = await getAllBranches(ngoId);
      setBranches(data);
    } catch (err) {
      toast.error(err.message || 'Failed to load branches.');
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
      await deleteBranch(ngoId, deleteTarget.id);
      toast.success(`Branch "${deleteTarget.branchName}" deleted.`);
      setDeleteTarget(null);
      load();
    } catch (err) {
      toast.error(err.message || 'Failed to delete branch.');
    } finally {
      setDeleting(false);
    }
  };

  const columns = [
    { field: 'branchName', headerName: 'Branch', flex: 1, minWidth: 160 },
    { field: 'branchCode', headerName: 'Code', width: 110 },
    { field: 'branchType', headerName: 'Type', width: 150, valueFormatter: (p) => enumToLabel(p.value) },
    { field: 'city', headerName: 'City', width: 130 },
    { field: 'state', headerName: 'State', width: 130 },
    { field: 'contactPerson', headerName: 'Contact Person', width: 160 },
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
            <IconButton size="small" onClick={() => navigate(buildRoute.branchEdit(ngoId, params.row.id))}>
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

  if (loading) return <Loader message="Loading branches..." />;

  return (
    <Box>
      <Button startIcon={<ArrowBackIcon />} onClick={() => navigate(buildRoute.ngoDetails(ngoId))} sx={{ mb: 2 }}>
        Back to NGO
      </Button>

      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h5" fontWeight={700}>
          Branches
        </Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(buildRoute.branchNew(ngoId))}>
          Add Branch
        </Button>
      </Box>

      <DataTable
        rows={branches}
        columns={columns}
        searchPlaceholder="Search branches..."
        emptyTitle="No branches yet"
        emptyDescription="Add a branch for this NGO."
        emptyAction={
          <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(buildRoute.branchNew(ngoId))}>
            Add Branch
          </Button>
        }
      />

      <Dialog open={!!viewTarget} onClose={() => setViewTarget(null)} maxWidth="sm" fullWidth>
        <DialogTitle>Branch Details</DialogTitle>
        <DialogContent>
          {viewTarget && (
            <Grid container spacing={2.5} sx={{ pt: 1 }}>
              <DetailRow label="Branch Name" value={viewTarget.branchName} />
              <DetailRow label="Branch Code" value={viewTarget.branchCode} />
              <DetailRow label="Branch Type" value={enumToLabel(viewTarget.branchType)} />
              <DetailRow label="Contact Person" value={viewTarget.contactPerson} />
              <DetailRow label="Email" value={viewTarget.email} />
              <DetailRow label="Phone" value={viewTarget.phone} />
              <DetailRow label="Address" value={viewTarget.address} xs={12} sm={12} />
              <DetailRow label="City" value={viewTarget.city} />
              <DetailRow label="District" value={viewTarget.district} />
              <DetailRow label="State" value={viewTarget.state} />
              <DetailRow label="Pincode" value={viewTarget.pincode} />
              <DetailRow label="Status" value={enumToLabel(viewTarget.status)} />
            </Grid>
          )}
        </DialogContent>
      </Dialog>

      <ConfirmDialog
        open={!!deleteTarget}
        title="Delete Branch"
        message={`Are you sure you want to delete "${deleteTarget?.branchName}"?`}
        confirmLabel="Delete"
        loading={deleting}
        onConfirm={handleDeleteConfirm}
        onCancel={() => setDeleteTarget(null)}
      />
    </Box>
  );
}

export default BranchesPage;
