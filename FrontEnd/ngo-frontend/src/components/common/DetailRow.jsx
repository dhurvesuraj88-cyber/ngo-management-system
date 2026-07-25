import { Grid, Typography } from '@mui/material';

// Read-only label/value pair used across every "details" style view
// (NGO details tabs, bank account / branch detail displays, ...).
function DetailRow({ label, value, xs = 12, sm = 6 }) {
  return (
    <Grid item xs={xs} sm={sm}>
      <Typography variant="caption" color="text.secondary" display="block">
        {label}
      </Typography>
      <Typography variant="body2" sx={{ wordBreak: 'break-word' }}>
        {value || value === 0 ? value : '—'}
      </Typography>
    </Grid>
  );
}

export default DetailRow;
