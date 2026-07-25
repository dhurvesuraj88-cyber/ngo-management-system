import { Controller } from 'react-hook-form';
import { TextField, MenuItem } from '@mui/material';

// Wraps MUI's TextField(select) in an RHF Controller. `options` is an
// array of { value, label } — pass the output of utils/enums.js's
// enumOptions() to keep dropdowns in sync with the backend enums.
function Select({ name, control, label, options, rules, disabled = false, required = false, defaultValue = '' }) {
  return (
    <Controller
      name={name}
      control={control}
      rules={rules}
      defaultValue={defaultValue}
      render={({ field, fieldState: { error } }) => (
        <TextField
          {...field}
          select
          label={label}
          disabled={disabled}
          required={required}
          fullWidth
          size="small"
          error={!!error}
          helperText={error?.message || ' '}
        >
          <MenuItem value="">
            <em>None</em>
          </MenuItem>
          {options.map((option) => (
            <MenuItem key={option.value} value={option.value}>
              {option.label}
            </MenuItem>
          ))}
        </TextField>
      )}
    />
  );
}

export default Select;
