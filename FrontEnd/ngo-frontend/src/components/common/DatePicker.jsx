import { Controller } from 'react-hook-form';
import { DatePicker as MuiDatePicker } from '@mui/x-date-pickers/DatePicker';
import dayjs from 'dayjs';

// Wraps MUI X DatePicker in an RHF Controller. The RHF field value is
// always kept as a plain 'YYYY-MM-DD' string (or null) — matching how
// Jackson serializes/deserializes java.time.LocalDate — so services
// can send the form value straight to the API with no extra mapping.
function DatePicker({ name, control, label, rules, disabled = false, required = false, defaultValue = null }) {
  return (
    <Controller
      name={name}
      control={control}
      rules={rules}
      defaultValue={defaultValue}
      render={({ field: { onChange, value, ...field }, fieldState: { error } }) => (
        <MuiDatePicker
          {...field}
          label={label}
          disabled={disabled}
          value={value ? dayjs(value) : null}
          onChange={(newValue) => onChange(newValue && newValue.isValid() ? newValue.format('YYYY-MM-DD') : null)}
          slotProps={{
            textField: {
              fullWidth: true,
              size: 'small',
              required,
              error: !!error,
              helperText: error?.message || ' ',
            },
          }}
        />
      )}
    />
  );
}

export default DatePicker;
