import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Box, Typography, Grid, Paper, Stack, Button } from '@mui/material';
import Diversity3Icon from '@mui/icons-material/Diversity3Outlined';
import AccountBalanceIcon from '@mui/icons-material/AccountBalanceOutlined';
import AccountBalanceWalletIcon from '@mui/icons-material/AccountBalanceWalletOutlined';
import AssignmentIcon from '@mui/icons-material/AssignmentOutlined';
import ReceiptLongIcon from '@mui/icons-material/ReceiptLongOutlined';
import PublicIcon from '@mui/icons-material/PublicOutlined';
import AddIcon from '@mui/icons-material/Add';
import { toast } from 'react-toastify';
import Loader from '../components/common/Loader';
import { getAllNgos, getCompleteProfile } from '../services/ngoService';
import { ROUTES } from '../routes/routePaths';

// The backend has no aggregate/summary endpoint, so these counts are
// derived here from getAllNgos() + getCompleteProfile() per NGO — the
// same data the rest of the app already uses, just totalled up.
function StatCard({ label, value, icon, color }) {
  return (
    <Paper variant="outlined" sx={{ p: 2.5, display: 'flex', alignItems: 'center', gap: 2, height: '100%' }}>
      <Box
        sx={{
          width: 48,
          height: 48,
          borderRadius: 2,
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'center',
          bgcolor: `${color}.main`,
          color: `${color}.contrastText`,
          flexShrink: 0,
        }}
      >
        {icon}
      </Box>
      <Box>
        <Typography variant="h5" fontWeight={700}>
          {value}
        </Typography>
        <Typography variant="body2" color="text.secondary">
          {label}
        </Typography>
      </Box>
    </Paper>
  );
}

function DashboardPage() {
  const navigate = useNavigate();
  const [loading, setLoading] = useState(true);
  const [stats, setStats] = useState({
    totalNgos: 0,
    totalBranches: 0,
    totalBankAccounts: 0,
    registrations: 0,
    taxDetails: 0,
    fcraActive: 0,
  });

  useEffect(() => {
    (async () => {
      setLoading(true);
      try {
        const ngos = await getAllNgos();
        const profiles = await Promise.all(
          ngos.map((n) => getCompleteProfile(n.id).catch(() => null))
        );
        const valid = profiles.filter(Boolean);

        setStats({
          totalNgos: ngos.length,
          totalBranches: valid.reduce((sum, p) => sum + (p.branches?.length || 0), 0),
          totalBankAccounts: valid.reduce((sum, p) => sum + (p.bankAccounts?.length || 0), 0),
          registrations: valid.filter((p) => p.registration).length,
          taxDetails: valid.filter((p) => p.taxDetails).length,
          fcraActive: valid.filter((p) => p.fcra?.hasFcra).length,
        });
      } catch (err) {
        toast.error(err.message || 'Failed to load dashboard data.');
      } finally {
        setLoading(false);
      }
    })();
  }, []);

  if (loading) return <Loader message="Loading dashboard..." />;

  const cards = [
    { label: 'Total NGOs', value: stats.totalNgos, icon: <Diversity3Icon />, color: 'primary' },
    { label: 'Total Branches', value: stats.totalBranches, icon: <PublicIcon />, color: 'secondary' },
    { label: 'Bank Accounts', value: stats.totalBankAccounts, icon: <AccountBalanceWalletIcon />, color: 'info' },
    { label: 'Registrations', value: stats.registrations, icon: <AssignmentIcon />, color: 'success' },
    { label: 'Tax Details', value: stats.taxDetails, icon: <ReceiptLongIcon />, color: 'warning' },
    { label: 'FCRA Active', value: stats.fcraActive, icon: <AccountBalanceIcon />, color: 'primary' },
  ];

  return (
    <Box>
      <Stack direction="row" justifyContent="space-between" alignItems="center" sx={{ mb: 3 }} flexWrap="wrap" gap={2}>
        <Typography variant="h5" fontWeight={700}>
          Dashboard
        </Typography>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => navigate(ROUTES.NGO_NEW)}>
          Add NGO
        </Button>
      </Stack>

      <Grid container spacing={2.5}>
        {cards.map((card) => (
          <Grid item xs={12} sm={6} md={4} key={card.label}>
            <StatCard {...card} />
          </Grid>
        ))}
      </Grid>
    </Box>
  );
}

export default DashboardPage;
