import { useState } from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate } from 'react-router-dom';
import { Box, Paper, Typography, Button, Stack } from '@mui/material';
import VolunteerActivismIcon from '@mui/icons-material/VolunteerActivismOutlined';
import { toast } from 'react-toastify';
import TextInput from '../components/common/TextInput';
import { ROUTES } from '../routes/routePaths';

// UI-only login screen — the backend has no authentication endpoint,
// so this simply validates the form and drops the user into the
// dashboard. Wire this up to a real auth API when one exists.
function LoginPage() {
  const navigate = useNavigate();
  const [submitting, setSubmitting] = useState(false);
  const { control, handleSubmit } = useForm({ mode: 'onBlur' });

  const onSubmit = () => {
    setSubmitting(true);
    setTimeout(() => {
      toast.success('Logged in.');
      setSubmitting(false);
      navigate(ROUTES.DASHBOARD);
    }, 400);
  };

  return (
    <Box
      sx={{
        minHeight: '100vh',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        bgcolor: 'background.default',
        p: 2,
      }}
    >
      <Paper variant="outlined" sx={{ p: 4, width: '100%', maxWidth: 400 }}>
        <Stack alignItems="center" spacing={1} sx={{ mb: 3 }}>
          <VolunteerActivismIcon sx={{ fontSize: 40, color: 'secondary.main' }} />
          <Typography variant="h5" fontWeight={700}>
            NGO Management Portal
          </Typography>
          <Typography variant="body2" color="text.secondary">
            Sign in to continue
          </Typography>
        </Stack>

        <Box component="form" onSubmit={handleSubmit(onSubmit)}>
          <Stack spacing={2}>
            <TextInput
              name="email"
              control={control}
              label="Email"
              required
              rules={{
                required: 'Email is required',
                pattern: { value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/, message: 'Invalid email' },
              }}
            />
            <TextInput
              name="password"
              control={control}
              label="Password"
              type="password"
              required
              rules={{ required: 'Password is required' }}
            />
            <Button type="submit" variant="contained" size="large" fullWidth disabled={submitting}>
              {submitting ? 'Signing in...' : 'Sign In'}
            </Button>
          </Stack>
        </Box>
      </Paper>
    </Box>
  );
}

export default LoginPage;
