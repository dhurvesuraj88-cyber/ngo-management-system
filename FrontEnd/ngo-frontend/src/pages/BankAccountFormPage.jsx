import { useEffect, useState } from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate, useParams } from 'react-router-dom';
import { Box, Typography, Paper, Grid, Button, Stack } from '@mui/material';
import { toast } from 'react-toastify';
import TextInput from '../components/common/TextInput';
import Select from '../components/common/Select';
import SwitchInput from '../components/common/SwitchInput';
import FormField from '../components/common/FormField';
import Loader from '../components/common/Loader';
import {
  getBankAccount,
  createBankAccount,
  updateBankAccount,
} from '../services/bankAccountService';
import { ACCOUNT_TYPE, RECORD_STATUS, enumOptions } from '../utils/enums';
import { buildRoute } from '../routes/routePaths';

function BankAccountFormPage() {
  const { ngoId, accountId } = useParams();
  const isEditMode = Boolean(accountId);
  const navigate = useNavigate();
  const [loading, setLoading] = useState(isEditMode);
  const [submitting, setSubmitting] = useState(false);
  const { control, handleSubmit, reset } = useForm({ mode: 'onBlur' });

  useEffect(() => {
    if (!isEditMode) return;
    (async () => {
      try {
        const data = await getBankAccount(ngoId, accountId);
        reset(data);
      } catch (err) {
        toast.error(err.message || 'Failed to load bank account.');
      } finally {
        setLoading(false);
      }
    })();
  }, [ngoId, accountId, isEditMode, reset]);

  const onSubmit = async (formValues) => {
    setSubmitting(true);
    try {
      if (isEditMode) {
        await updateBankAccount(ngoId, accountId, formValues);
        toast.success('Bank account updated.');
      } else {
        await createBankAccount(ngoId, formValues);
        toast.success('Bank account created.');
      }
      navigate(buildRoute.bankAccounts(ngoId));
    } catch (err) {
      toast.error(err.message || 'Failed to save bank account.');
      err.errors?.forEach((e) => toast.error(e));
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <Loader message="Loading bank account..." />;

  return (
    <Box>
      <Typography variant="h5" fontWeight={700} sx={{ mb: 3 }}>
        {isEditMode ? 'Edit Bank Account' : 'Add Bank Account'}
      </Typography>
      <Paper variant="outlined" sx={{ p: 3 }} component="form" onSubmit={handleSubmit(onSubmit)}>
        <Grid container spacing={2}>
          <FormField>
            <TextInput name="bankName" control={control} label="Bank Name" required
              rules={{ required: 'Bank name is required' }} />
          </FormField>
          <FormField>
            <TextInput name="branchName" control={control} label="Branch Name" required
              rules={{ required: 'Branch name is required' }} />
          </FormField>
          <FormField>
            <TextInput name="ifsc" control={control} label="IFSC Code" required
              rules={{ required: 'IFSC code is required' }} />
          </FormField>
          <FormField>
            <TextInput name="accountNumber" control={control} label="Account Number" required
              rules={{ required: 'Account number is required' }} />
          </FormField>
          <FormField>
            <TextInput name="accountHolder" control={control} label="Account Holder Name" required
              rules={{ required: 'Account holder name is required' }} />
          </FormField>
          <FormField>
            <Select name="accountType" control={control} label="Account Type" required
              options={enumOptions(ACCOUNT_TYPE)} rules={{ required: 'Account type is required' }} />
          </FormField>
          <FormField>
            <Select name="status" control={control} label="Status" options={enumOptions(RECORD_STATUS)} defaultValue="ACTIVE" />
          </FormField>
          <FormField>
            <TextInput name="cancelledCheque" control={control} label="Cancelled Cheque Path / URL" />
          </FormField>
          <FormField fullWidth>
            <SwitchInput name="primaryAccount" control={control} label="Set as Primary Account" />
          </FormField>
        </Grid>

        <Stack direction="row" spacing={2} justifyContent="flex-end" sx={{ mt: 3 }}>
          <Button onClick={() => navigate(buildRoute.bankAccounts(ngoId))} disabled={submitting}>
            Cancel
          </Button>
          <Button type="submit" variant="contained" disabled={submitting}>
            {submitting ? 'Saving...' : isEditMode ? 'Save Changes' : 'Add Bank Account'}
          </Button>
        </Stack>
      </Paper>
    </Box>
  );
}

export default BankAccountFormPage;
