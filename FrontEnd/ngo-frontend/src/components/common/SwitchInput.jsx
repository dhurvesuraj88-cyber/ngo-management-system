import { Controller } from 'react-hook-form';
import { FormControlLabel, Switch, Box, FormHelperText } from '@mui/material';

// Wraps MUI Switch in an RHF Controller for boolean DTO fields
// (hasFcra, gstAvailable, primaryAccount, ...).
function SwitchInput({ name, control, label, rules, disabled = false, defaultValue = false }) {
  return (
    <Controller
      name={name}
      control={control}
      rules={rules}
      defaultValue={defaultValue}
      render={({ field: { value, onChange, ...field }, fieldState: { error } }) => (
        <Box>
          <FormControlLabel
            control={<Switch {...field} checked={!!value} onChange={(e) => onChange(e.target.checked)} disabled={disabled} />}
            label={label}
          />
          {error && <FormHelperText error>{error.message}</FormHelperText>}
        </Box>
      )}
    />
  );
}

export default SwitchInput;
