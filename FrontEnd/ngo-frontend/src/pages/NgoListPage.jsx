import { useCallback, useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Box, Typography, Button, Chip, IconButton, Tooltip, Stack } from '@mui/material';
import AddIcon from '@mui/icons-material/Add';
import VisibilityIcon from '@mui/icons-material/VisibilityOutlined';
import EditIcon from '@mui/icons-material/EditOutlined';
import DeleteIcon from '@mui/icons-material/DeleteOutline';
import { toast } from 'react-toastify';
import DataTable from '../components/common/DataTable';
import Loader from '../components/common/Loader';
import ConfirmDialog from '../components/common/ConfirmDialog';
import { getAllNgos, deleteNgo } from '../services/ngoService';
import { enumToLabel } from '../utils/enums';
import { ROUTES, buildRoute } from '../routes/routePaths';

const STATUS_COLOR = {
  ACTIVE: 'success',
  INACTIVE: 'default',
  SUSPENDED: 'warning',
  UNDER_REVIEW: 'info',
  DEREGISTERED: 'error',
};

function NgoListPage() {
  const navigate = useNavigate();
  const [ngos, setNgos] = useState([]);
  const [loading, setLoading] = useState(true);
  const [deleteTarget, setDeleteTarget] = useState(null);
  const [deleting, setDeleting] = useState(false);

  const loadNgos = useCallback(async () => {
    setLoading(true);
    try {
      const data = await getAllNgos();
      setNgos(data);
    } catch (err) {
      toast.error(err.message || 'Failed to load NGOs.');
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    loadNgos();
  }, [loadNgos]);

  const handleDeleteConfirm = async () => {
    if (!deleteTarget) return;
    setDeleting(true);
    try {
      await deleteNgo(deleteTarget.id);
      toast.success(`"${deleteTarget.ngoName}" deleted successfully.`);
      setDeleteTarget(null);
      loadNgos();
    } catch (err) {
      toast.error(err.message || 'Failed to delete NGO.');
    } finally {
      setDeleting(false);
    }
  };

  const columns = [
    { field: 'ngoCode', headerName: 'Code', width: 120 },
    { field: 'ngoName', headerName: 'NGO Name', flex: 1, minWidth: 200 },
    {
      field: 'ngoType',
      headerName: 'Type',
      width: 170,
      valueFormatter: (params) => enumToLabel(params.value),
    },
    { field: 'city', headerName: 'City', width: 130 },
    { field: 'state', headerName: 'State', width: 140 },
    {
      field: 'status',
      headerName: 'Status',
      width: 150,
      renderCell: (params) => (
        <Chip
          label={enumToLabel(params.value)}
          size="small"
          color={STATUS_COLOR[params.value] || 'default'}
          variant="outlined"
        />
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
            <IconButton size="small" onClick={() => navigate(buildRoute.ngoDetails(params.row.id))}>
              <VisibilityIcon fontSize="small" />
            </IconButton>
          </Tooltip>
          <Tooltip title="Edit">
            <IconButton size="small" onClick={() => navigate(buildRoute.ngoEdit(params.row.id))}>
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

  if (loading) return <Loader message="Loading NGOs..." />;

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h5" fontWeight={700}>
          NGOs
        </Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(ROUTES.NGO_NEW)}>
          Add NGO
        </Button>
      </Box>

      <DataTable
        rows={ngos}
        columns={columns}
        searchPlaceholder="Search by name, code, city..."
        emptyTitle="No NGOs yet"
        emptyDescription="Get started by adding your first NGO record."
        emptyAction={
          <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(ROUTES.NGO_NEW)}>
            Add NGO
          </Button>
        }
      />

      <ConfirmDialog
        open={!!deleteTarget}
        title="Delete NGO"
        message={`Are you sure you want to delete "${deleteTarget?.ngoName}"? This cannot be undone.`}
        confirmLabel="Delete"
        loading={deleting}
        onConfirm={handleDeleteConfirm}
        onCancel={() => setDeleteTarget(null)}
      />
    </Box>
  );
}

export default NgoListPage;
