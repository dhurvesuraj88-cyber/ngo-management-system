import { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate, useParams } from 'react-router-dom';
import { Box, Typography, Paper, Grid, Button, Stack } from '@mui/material';
import { toast } from 'react-toastify';
import TextInput from '../components/common/TextInput';
import Select from '../components/common/Select';
import DatePicker from '../components/common/DatePicker';
import FormField from '../components/common/FormField';
import Loader from '../components/common/Loader';
import { useSingletonChildResource } from '../hooks/useSingletonChildResource';
import { getRegistration, createRegistration, updateRegistration } from '../services/registrationService';
import { REGISTRATION_TYPE, enumOptions } from '../utils/enums';
import { buildRoute } from '../routes/routePaths';

function RegistrationFormPage() {
  const { ngoId } = useParams();
  const navigate = useNavigate();
  const [submitting, setSubmitting] = useState(false);
  const { control, handleSubmit, reset } = useForm({ mode: 'onBlur' });

  const { loading, initialData, save } = useSingletonChildResource({
    ngoId,
    getFn: getRegistration,
    createFn: createRegistration,
    updateFn: updateRegistration,
  });

  useEffect(() => {
    if (!loading) reset(initialData || {});
  }, [loading, initialData, reset]);

  const onSubmit = async (formValues) => {
    setSubmitting(true);
    try {
      await save(formValues);
      toast.success('Registration details saved.');
      navigate(buildRoute.ngoDetails(ngoId));
    } catch (err) {
      toast.error(err.message || 'Failed to save registration details.');
      err.errors?.forEach((e) => toast.error(e));
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <Loader message="Loading registration details..." />;

  return (
    <Box>
      <Typography variant="h5" fontWeight={700} sx={{ mb: 3 }}>
        Registration Details
      </Typography>
      <Paper variant="outlined" sx={{ p: 3 }} component="form" onSubmit={handleSubmit(onSubmit)}>
        <Grid container spacing={2}>
          <FormField>
            <Select name="registrationType" control={control} label="Registration Type" required
              options={enumOptions(REGISTRATION_TYPE)} rules={{ required: 'Registration type is required' }} />
          </FormField>
          <FormField>
            <TextInput name="registrationNumber" control={control} label="Registration Number" required
              rules={{ required: 'Registration number is required' }} />
          </FormField>
          <FormField>
            <DatePicker name="registrationDate" control={control} label="Registration Date" required
              rules={{ required: 'Registration date is required' }} />
          </FormField>
          <FormField>
            <TextInput name="issuingAuthority" control={control} label="Issuing Authority" required
              rules={{ required: 'Issuing authority is required' }} />
          </FormField>
          <FormField>
            <DatePicker name="validTill" control={control} label="Valid Till" />
          </FormField>
          <FormField>
            <TextInput name="certificatePath" control={control} label="Certificate Path / URL" />
          </FormField>
        </Grid>

        <Stack direction="row" spacing={2} justifyContent="flex-end" sx={{ mt: 3 }}>
          <Button onClick={() => navigate(buildRoute.ngoDetails(ngoId))} disabled={submitting}>
            Cancel
          </Button>
          <Button type="submit" variant="contained" disabled={submitting}>
            {submitting ? 'Saving...' : 'Save Registration'}
          </Button>
        </Stack>
      </Paper>
    </Box>
  );
}

export default RegistrationFormPage;
