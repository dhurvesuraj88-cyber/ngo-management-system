import { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate, useParams } from 'react-router-dom';
import { Box, Typography, Paper, Grid, Button, Stack, Divider } from '@mui/material';
import { toast } from 'react-toastify';
import TextInput from '../components/common/TextInput';
import Select from '../components/common/Select';
import FormField from '../components/common/FormField';
import Loader from '../components/common/Loader';
import { getBranch, createBranch, updateBranch } from '../services/branchService';
import { BRANCH_TYPE, RECORD_STATUS, enumOptions } from '../utils/enums';
import { buildRoute } from '../routes/routePaths';

function BranchFormPage() {
  const { ngoId, branchId } = useParams();
  const isEditMode = Boolean(branchId);
  const navigate = useNavigate();
  const [loading, setLoading] = useState(isEditMode);
  const [submitting, setSubmitting] = useState(false);
  const { control, handleSubmit, reset } = useForm({ mode: 'onBlur' });

  useEffect(() => {
    if (!isEditMode) return;
    (async () => {
      try {
        const data = await getBranch(ngoId, branchId);
        reset(data);
      } catch (err) {
        toast.error(err.message || 'Failed to load branch.');
      } finally {
        setLoading(false);
      }
    })();
  }, [ngoId, branchId, isEditMode, reset]);

  const onSubmit = async (formValues) => {
    setSubmitting(true);
    try {
      if (isEditMode) {
        await updateBranch(ngoId, branchId, formValues);
        toast.success('Branch updated.');
      } else {
        await createBranch(ngoId, formValues);
        toast.success('Branch created.');
      }
      navigate(buildRoute.branches(ngoId));
    } catch (err) {
      toast.error(err.message || 'Failed to save branch.');
      err.errors?.forEach((e) => toast.error(e));
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <Loader message="Loading branch..." />;

  return (
    <Box>
      <Typography variant="h5" fontWeight={700} sx={{ mb: 3 }}>
        {isEditMode ? 'Edit Branch' : 'Add Branch'}
      </Typography>
      <Paper variant="outlined" sx={{ p: 3 }} component="form" onSubmit={handleSubmit(onSubmit)}>
        <Grid container spacing={2}>
          <FormField>
            <TextInput name="branchName" control={control} label="Branch Name" required
              rules={{ required: 'Branch name is required' }} />
          </FormField>
          <FormField>
            <TextInput name="branchCode" control={control} label="Branch Code" required
              rules={{ required: 'Branch code is required' }} />
          </FormField>
          <FormField>
            <Select name="branchType" control={control} label="Branch Type" required
              options={enumOptions(BRANCH_TYPE)} rules={{ required: 'Branch type is required' }} />
          </FormField>
          <FormField>
            <Select name="status" control={control} label="Status" options={enumOptions(RECORD_STATUS)} defaultValue="ACTIVE" />
          </FormField>
          <FormField>
            <TextInput name="contactPerson" control={control} label="Contact Person" required
              rules={{ required: 'Contact person is required' }} />
          </FormField>
          <FormField>
            <TextInput name="email" control={control} label="Email"
              rules={{ pattern: { value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/, message: 'Invalid email' } }} />
          </FormField>
          <FormField>
            <TextInput name="phone" control={control} label="Phone"
              rules={{ pattern: { value: /^[0-9]{10,15}$/, message: 'Must be 10-15 digits' } }} />
          </FormField>
        </Grid>

        <Divider sx={{ my: 3 }} />
        <Typography variant="subtitle1" fontWeight={600} sx={{ mb: 2 }}>
          Address
        </Typography>
        <Grid container spacing={2}>
          <FormField fullWidth>
            <TextInput name="address" control={control} label="Address" required
              rules={{ required: 'Address is required' }} />
          </FormField>
          <FormField>
            <TextInput name="state" control={control} label="State" required
              rules={{ required: 'State is required' }} />
          </FormField>
          <FormField>
            <TextInput name="district" control={control} label="District" />
          </FormField>
          <FormField>
            <TextInput name="city" control={control} label="City" required
              rules={{ required: 'City is required' }} />
          </FormField>
          <FormField>
            <TextInput name="pincode" control={control} label="Pincode"
              rules={{ pattern: { value: /^[0-9]{6}$/, message: 'Must be 6 digits' } }} />
          </FormField>
        </Grid>

        <Stack direction="row" spacing={2} justifyContent="flex-end" sx={{ mt: 3 }}>
          <Button onClick={() => navigate(buildRoute.branches(ngoId))} disabled={submitting}>
            Cancel
          </Button>
          <Button type="submit" variant="contained" disabled={submitting}>
            {submitting ? 'Saving...' : isEditMode ? 'Save Changes' : 'Add Branch'}
          </Button>
        </Stack>
      </Paper>
    </Box>
  );
}

export default BranchFormPage;
