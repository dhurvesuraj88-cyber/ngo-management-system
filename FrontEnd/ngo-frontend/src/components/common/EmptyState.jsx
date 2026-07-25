import { Box, Typography, Paper } from '@mui/material';
import InboxOutlinedIcon from '@mui/icons-material/InboxOutlined';

// Shown wherever a list is genuinely empty (no NGOs yet, no bank
// accounts yet, ...) rather than just loading. `action` accepts a
// button element (e.g. <Button onClick={...}>Add NGO</Button>) so the
// empty state can invite the next action instead of just stating a fact.
function EmptyState({ title = 'Nothing here yet', description, icon, action }) {
  return (
    <Paper
      variant="outlined"
      sx={{
        p: 6,
        display: 'flex',
        flexDirection: 'column',
        alignItems: 'center',
        justifyContent: 'center',
        gap: 1.5,
        textAlign: 'center',
      }}
    >
      <Box sx={{ color: 'text.secondary' }}>
        {icon || <InboxOutlinedIcon sx={{ fontSize: 40 }} />}
      </Box>
      <Typography variant="h6">{title}</Typography>
      {description && (
        <Typography variant="body2" color="text.secondary" sx={{ maxWidth: 360 }}>
          {description}
        </Typography>
      )}
      {action}
    </Paper>
  );
}

export default EmptyState;
