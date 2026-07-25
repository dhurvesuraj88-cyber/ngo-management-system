import { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate, useParams } from 'react-router-dom';
import { Box, Typography, Paper, Grid, Button, Stack, Divider } from '@mui/material';
import { toast } from 'react-toastify';
import TextInput from '../components/common/TextInput';
import DatePicker from '../components/common/DatePicker';
import FormField from '../components/common/FormField';
import Loader from '../components/common/Loader';
import { useSingletonChildResource } from '../hooks/useSingletonChildResource';
import { getTaxExemption, createTaxExemption, updateTaxExemption } from '../services/taxExemptionService';
import { buildRoute } from '../routes/routePaths';

function TaxExemptionFormPage() {
  const { ngoId } = useParams();
  const navigate = useNavigate();
  const [submitting, setSubmitting] = useState(false);
  const { control, handleSubmit, reset } = useForm({ mode: 'onBlur' });

  const { loading, initialData, save } = useSingletonChildResource({
    ngoId,
    getFn: getTaxExemption,
    createFn: createTaxExemption,
    updateFn: updateTaxExemption,
  });

  useEffect(() => {
    if (!loading) reset(initialData || {});
  }, [loading, initialData, reset]);

  const onSubmit = async (formValues) => {
    setSubmitting(true);
    try {
      await save(formValues);
      toast.success('Tax exemption details saved.');
      navigate(buildRoute.ngoDetails(ngoId));
    } catch (err) {
      toast.error(err.message || 'Failed to save tax exemption details.');
      err.errors?.forEach((e) => toast.error(e));
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <Loader message="Loading tax exemption details..." />;

  return (
    <Box>
      <Typography variant="h5" fontWeight={700} sx={{ mb: 3 }}>
        Tax Exemption (12A / 80G)
      </Typography>
      <Paper variant="outlined" sx={{ p: 3 }} component="form" onSubmit={handleSubmit(onSubmit)}>
        <Typography variant="subtitle1" fontWeight={600} sx={{ mb: 2 }}>
          12A Registration
        </Typography>
        <Grid container spacing={2}>
          <FormField>
            <TextInput name="registration12A" control={control} label="12A Registration Number" />
          </FormField>
          <FormField>
            <DatePicker name="registrationDate12A" control={control} label="12A Registration Date" />
          </FormField>
          <FormField>
            <DatePicker name="expiryDate12A" control={control} label="12A Expiry Date" />
          </FormField>
          <FormField>
            <TextInput name="certificate12A" control={control} label="12A Certificate Path / URL" />
          </FormField>
        </Grid>

        <Divider sx={{ my: 3 }} />
        <Typography variant="subtitle1" fontWeight={600} sx={{ mb: 2 }}>
          80G Registration
        </Typography>
        <Grid container spacing={2}>
          <FormField>
            <TextInput name="registration80G" control={control} label="80G Registration Number" />
          </FormField>
          <FormField>
            <DatePicker name="registrationDate80G" control={control} label="80G Registration Date" />
          </FormField>
          <FormField>
            <DatePicker name="expiryDate80G" control={control} label="80G Expiry Date" />
          </FormField>
          <FormField>
            <TextInput name="certificate80G" control={control} label="80G Certificate Path / URL" />
          </FormField>
        </Grid>

        <Stack direction="row" spacing={2} justifyContent="flex-end" sx={{ mt: 3 }}>
          <Button onClick={() => navigate(buildRoute.ngoDetails(ngoId))} disabled={submitting}>
            Cancel
          </Button>
          <Button type="submit" variant="contained" disabled={submitting}>
            {submitting ? 'Saving...' : 'Save Tax Exemption'}
          </Button>
        </Stack>
      </Paper>
    </Box>
  );
}

export default TaxExemptionFormPage;
