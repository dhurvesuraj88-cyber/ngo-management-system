import { useEffect, useState } from 'react';
import { useForm, useWatch } from 'react-hook-form';
import { useNavigate, useParams } from 'react-router-dom';
import { Box, Typography, Paper, Grid, Button, Stack } from '@mui/material';
import { toast } from 'react-toastify';
import TextInput from '../components/common/TextInput';
import SwitchInput from '../components/common/SwitchInput';
import DatePicker from '../components/common/DatePicker';
import FormField from '../components/common/FormField';
import Loader from '../components/common/Loader';
import { useSingletonChildResource } from '../hooks/useSingletonChildResource';
import { getTaxDetails, createTaxDetails, updateTaxDetails } from '../services/taxService';
import { buildRoute } from '../routes/routePaths';

function TaxDetailsFormPage() {
  const { ngoId } = useParams();
  const navigate = useNavigate();
  const [submitting, setSubmitting] = useState(false);
  const { control, handleSubmit, reset } = useForm({ mode: 'onBlur' });
  const gstAvailable = useWatch({ control, name: 'gstAvailable' });

  const { loading, initialData, save } = useSingletonChildResource({
    ngoId,
    getFn: getTaxDetails,
    createFn: createTaxDetails,
    updateFn: updateTaxDetails,
  });

  useEffect(() => {
    if (!loading) reset(initialData || { gstAvailable: false });
  }, [loading, initialData, reset]);

  const onSubmit = async (formValues) => {
    setSubmitting(true);
    try {
      await save(formValues);
      toast.success('Tax details saved.');
      navigate(buildRoute.ngoDetails(ngoId));
    } catch (err) {
      toast.error(err.message || 'Failed to save tax details.');
      err.errors?.forEach((e) => toast.error(e));
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <Loader message="Loading tax details..." />;

  return (
    <Box>
      <Typography variant="h5" fontWeight={700} sx={{ mb: 3 }}>
        Tax Details (PAN / GST)
      </Typography>
      <Paper variant="outlined" sx={{ p: 3 }} component="form" onSubmit={handleSubmit(onSubmit)}>
        <Grid container spacing={2}>
          <FormField>
            <TextInput name="panNumber" control={control} label="PAN Number" required
              rules={{ required: 'PAN number is required' }} />
          </FormField>
          <FormField>
            <TextInput name="panHolderName" control={control} label="PAN Holder Name" required
              rules={{ required: 'PAN holder name is required' }} />
          </FormField>
          <FormField>
            <TextInput name="panFile" control={control} label="PAN File Path / URL" />
          </FormField>
          <FormField fullWidth>
            <SwitchInput name="gstAvailable" control={control} label="GST Available" />
          </FormField>
          {gstAvailable && (
            <>
              <FormField>
                <TextInput name="gstNumber" control={control} label="GST Number" />
              </FormField>
              <FormField>
                <DatePicker name="gstRegistrationDate" control={control} label="GST Registration Date" />
              </FormField>
              <FormField>
                <TextInput name="gstCertificate" control={control} label="GST Certificate Path / URL" />
              </FormField>
            </>
          )}
        </Grid>

        <Stack direction="row" spacing={2} justifyContent="flex-end" sx={{ mt: 3 }}>
          <Button onClick={() => navigate(buildRoute.ngoDetails(ngoId))} disabled={submitting}>
            Cancel
          </Button>
          <Button type="submit" variant="contained" disabled={submitting}>
            {submitting ? 'Saving...' : 'Save Tax Details'}
          </Button>
        </Stack>
      </Paper>
    </Box>
  );
}

export default TaxDetailsFormPage;
