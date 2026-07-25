import { Controller } from 'react-hook-form';
import { TextField } from '@mui/material';

// Wraps MUI TextField in an RHF Controller so every text input in the
// app wires up validation error display the same way, without each
// page re-implementing register/error boilerplate.
function TextInput({
  name,
  control,
  label,
  rules,
  type = 'text',
  multiline = false,
  rows,
  disabled = false,
  required = false,
  defaultValue = '',
}) {
  return (
    <Controller
      name={name}
      control={control}
      rules={rules}
      defaultValue={defaultValue}
      render={({ field, fieldState: { error } }) => (
        <TextField
          {...field}
          label={label}
          type={type}
          multiline={multiline}
          rows={rows}
          disabled={disabled}
          required={required}
          fullWidth
          size="small"
          error={!!error}
          helperText={error?.message || ' '}
        />
      )}
    />
  );
}

export default TextInput;
