import { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate, useParams } from 'react-router-dom';
import { Box, Typography, Paper, Grid, Button, Divider, Stack } from '@mui/material';
import dayjs from 'dayjs';
import { toast } from 'react-toastify';
import TextInput from '../components/common/TextInput';
import Select from '../components/common/Select';
import DatePicker from '../components/common/DatePicker';
import FormField from '../components/common/FormField';
import Loader from '../components/common/Loader';
import { createNgo, updateNgo, getNgo } from '../services/ngoService';
import { NGO_TYPE, NGO_STATUS, enumOptions } from '../utils/enums';
import { buildRoute } from '../routes/routePaths';

const PHONE_RULE = {
  pattern: { value: /^[0-9]{10,15}$/, message: 'Must be 10-15 digits' },
};

function NgoFormPage() {
  const { ngoId } = useParams();
  const isEditMode = Boolean(ngoId);
  const navigate = useNavigate();
  const [loading, setLoading] = useState(isEditMode);
  const [submitting, setSubmitting] = useState(false);

  const {
    control,
    handleSubmit,
    reset,
  } = useForm({ mode: 'onBlur' });

  useEffect(() => {
    if (!isEditMode) return;
    (async () => {
      try {
        const data = await getNgo(ngoId);
        reset(data);
      } catch (err) {
        toast.error(err.message || 'Failed to load NGO.');
      } finally {
        setLoading(false);
      }
    })();
  }, [ngoId, isEditMode, reset]);

  const onSubmit = async (formValues) => {
    setSubmitting(true);
    try {
      if (isEditMode) {
        await updateNgo(ngoId, formValues);
        toast.success('NGO updated successfully.');
        navigate(buildRoute.ngoDetails(ngoId));
      } else {
        const created = await createNgo(formValues);
        toast.success('NGO created successfully.');
        navigate(buildRoute.ngoDetails(created.id));
      }
    } catch (err) {
      toast.error(err.message || 'Failed to save NGO.');
      if (err.errors?.length) {
        err.errors.forEach((e) => toast.error(e));
      }
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <Loader message="Loading NGO..." />;

  return (
    <Box>
      <Typography variant="h5" fontWeight={700} sx={{ mb: 3 }}>
        {isEditMode ? 'Edit NGO' : 'Create NGO'}
      </Typography>

      <Paper variant="outlined" sx={{ p: 3 }} component="form" onSubmit={handleSubmit(onSubmit)}>
        <Typography variant="subtitle1" fontWeight={600} sx={{ mb: 2 }}>
          Basic Information
        </Typography>
        <Grid container spacing={2}>
          <FormField>
            <TextInput name="ngoName" control={control} label="NGO Name" required
              rules={{ required: 'NGO name is required', maxLength: { value: 255, message: 'Max 255 characters' } }} />
          </FormField>
          <FormField>
            <TextInput name="shortName" control={control} label="Short Name"
              rules={{ maxLength: { value: 100, message: 'Max 100 characters' } }} />
          </FormField>
          <FormField>
            <TextInput name="ngoCode" control={control} label="NGO Code" required
              rules={{ required: 'NGO code is required', maxLength: { value: 50, message: 'Max 50 characters' } }} />
          </FormField>
          <FormField>
            <Select name="ngoType" control={control} label="NGO Type" required
              options={enumOptions(NGO_TYPE)} rules={{ required: 'NGO type is required' }} />
          </FormField>
          <FormField>
            <DatePicker name="establishedDate" control={control} label="Established Date" required
              rules={{
                required: 'Established date is required',
                validate: (v) => !v || v <= dayjs().format('YYYY-MM-DD') || 'Date cannot be in the future',
              }} />
          </FormField>
          {isEditMode && (
            <FormField>
              <Select name="status" control={control} label="Status" options={enumOptions(NGO_STATUS)} />
            </FormField>
          )}
          <FormField fullWidth>
            <TextInput name="mission" control={control} label="Mission" multiline rows={2} />
          </FormField>
          <FormField fullWidth>
            <TextInput name="vision" control={control} label="Vision" multiline rows={2} />
          </FormField>
          <FormField fullWidth>
            <TextInput name="about" control={control} label="About" multiline rows={3} />
          </FormField>
          <FormField>
            <TextInput name="website" control={control} label="Website"
              rules={{ maxLength: { value: 255, message: 'Max 255 characters' } }} />
          </FormField>
        </Grid>

        <Divider sx={{ my: 3 }} />
        <Typography variant="subtitle1" fontWeight={600} sx={{ mb: 2 }}>
          Contact
        </Typography>
        <Grid container spacing={2}>
          <FormField>
            <TextInput name="email" control={control} label="Email" required
              rules={{
                required: 'Email is required',
                pattern: { value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/, message: 'Invalid email' },
              }} />
          </FormField>
          <FormField>
            <TextInput name="mobile" control={control} label="Mobile" required
              rules={{ required: 'Mobile number is required', ...PHONE_RULE }} />
          </FormField>
          <FormField>
            <TextInput name="alternateMobile" control={control} label="Alternate Mobile" rules={PHONE_RULE} />
          </FormField>
          <FormField>
            <TextInput name="logo" control={control} label="Logo URL" />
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
            <TextInput name="pincode" control={control} label="Pincode" required
              rules={{
                required: 'Pincode is required',
                pattern: { value: /^[0-9]{6}$/, message: 'Must be 6 digits' },
              }} />
          </FormField>
        </Grid>

        <Divider sx={{ my: 3 }} />
        <Stack direction="row" spacing={2} justifyContent="flex-end">
          <Button onClick={() => navigate(-1)} disabled={submitting}>
            Cancel
          </Button>
          <Button type="submit" variant="contained" disabled={submitting}>
            {submitting ? 'Saving...' : isEditMode ? 'Save Changes' : 'Create NGO'}
          </Button>
        </Stack>
      </Paper>
    </Box>
  );
}

export default NgoFormPage;
