import { Box, Typography, Button } from '@mui/material';
import { useNavigate } from 'react-router-dom';
import { ROUTES } from '../routes/routePaths';

function NotFoundPage() {
  const navigate = useNavigate();
  return (
    <Box
      sx={{
        display: 'flex',
        flexDirection: 'column',
        alignItems: 'center',
        justifyContent: 'center',
        gap: 2,
        minHeight: 320,
        textAlign: 'center',
      }}
    >
      <Typography variant="h3" fontWeight={700} color="primary.main">
        404
      </Typography>
      <Typography variant="body1" color="text.secondary">
        This page doesn't exist.
      </Typography>
      <Button variant="contained" onClick={() => navigate(ROUTES.DASHBOARD)}>
        Back to Dashboard
      </Button>
    </Box>
  );
}

export default NotFoundPage;
