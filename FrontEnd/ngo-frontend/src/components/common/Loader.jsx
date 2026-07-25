import { Box, CircularProgress, Typography } from '@mui/material';

// Centered spinner for page/section-level loading states. Kept
// deliberately simple — the same component is used whether it's a
// full-page load or a loading state inside a card/tab panel.
function Loader({ message, size = 36, minHeight = 240 }) {
  return (
    <Box
      sx={{
        display: 'flex',
        flexDirection: 'column',
        alignItems: 'center',
        justifyContent: 'center',
        gap: 1.5,
        minHeight,
        width: '100%',
      }}
    >
      <CircularProgress size={size} />
      {message && (
        <Typography variant="body2" color="text.secondary">
          {message}
        </Typography>
      )}
    </Box>
  );
}

export default Loader;
