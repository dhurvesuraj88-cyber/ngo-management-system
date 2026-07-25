import { Grid, Typography, Box } from '@mui/material';

// Consistent grid-item wrapper for a single form field. Handles the
// column width and vertical rhythm so every form in the app lines up
// the same way, regardless of which input it wraps (TextInput, Select,
// DatePicker, or something custom).
function FormField({ children, xs = 12, sm = 6, fullWidth = false, helperText, ...gridProps }) {
  return (
    <Grid item xs={xs} sm={fullWidth ? 12 : sm} {...gridProps}>
      <Box sx={{ width: '100%' }}>
        {children}
        {helperText && (
          <Typography variant="caption" color="text.secondary" sx={{ display: 'block', mt: 0.5 }}>
            {helperText}
          </Typography>
        )}
      </Box>
    </Grid>
  );
}

export default FormField;
