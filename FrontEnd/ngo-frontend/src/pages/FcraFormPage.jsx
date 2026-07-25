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
import { getFcra, createFcra, updateFcra } from '../services/fcraService';
import { buildRoute } from '../routes/routePaths';

function FcraFormPage() {
  const { ngoId } = useParams();
  const navigate = useNavigate();
  const [submitting, setSubmitting] = useState(false);
  const { control, handleSubmit, reset } = useForm({ mode: 'onBlur' });
  const hasFcra = useWatch({ control, name: 'hasFcra' });

  const { loading, initialData, save } = useSingletonChildResource({
    ngoId,
    getFn: getFcra,
    createFn: createFcra,
    updateFn: updateFcra,
  });

  useEffect(() => {
    if (!loading) reset(initialData || { hasFcra: false });
  }, [loading, initialData, reset]);

  const onSubmit = async (formValues) => {
    setSubmitting(true);
    try {
      await save(formValues);
      toast.success('FCRA details saved.');
      navigate(buildRoute.ngoDetails(ngoId));
    } catch (err) {
      toast.error(err.message || 'Failed to save FCRA details.');
      err.errors?.forEach((e) => toast.error(e));
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <Loader message="Loading FCRA details..." />;

  return (
    <Box>
      <Typography variant="h5" fontWeight={700} sx={{ mb: 3 }}>
        FCRA Details
      </Typography>
      <Paper variant="outlined" sx={{ p: 3 }} component="form" onSubmit={handleSubmit(onSubmit)}>
        <Grid container spacing={2}>
          <FormField fullWidth>
            <SwitchInput name="hasFcra" control={control} label="Has FCRA Registration" />
          </FormField>
          {hasFcra && (
            <>
              <FormField>
                <TextInput name="fcraNumber" control={control} label="FCRA Number" />
              </FormField>
              <FormField>
                <DatePicker name="registrationDate" control={control} label="Registration Date" />
              </FormField>
              <FormField>
                <DatePicker name="expiryDate" control={control} label="Expiry Date" />
              </FormField>
              <FormField>
                <TextInput name="designatedBank" control={control} label="Designated Bank" />
              </FormField>
              <FormField>
                <TextInput name="branchName" control={control} label="Branch Name" />
              </FormField>
              <FormField>
                <TextInput name="accountNumber" control={control} label="Account Number" />
              </FormField>
              <FormField>
                <TextInput name="swiftCode" control={control} label="SWIFT Code" />
              </FormField>
              <FormField>
                <TextInput name="certificate" control={control} label="Certificate Path / URL" />
              </FormField>
            </>
          )}
        </Grid>

        <Stack direction="row" spacing={2} justifyContent="flex-end" sx={{ mt: 3 }}>
          <Button onClick={() => navigate(buildRoute.ngoDetails(ngoId))} disabled={submitting}>
            Cancel
          </Button>
          <Button type="submit" variant="contained" disabled={submitting}>
            {submitting ? 'Saving...' : 'Save FCRA'}
          </Button>
        </Stack>
      </Paper>
    </Box>
  );
}

export default FcraFormPage;
