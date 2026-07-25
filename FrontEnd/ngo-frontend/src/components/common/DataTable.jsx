import { useMemo, useState } from 'react';
import { DataGrid } from '@mui/x-data-grid';
import { Box, TextField, InputAdornment, Paper } from '@mui/material';
import SearchIcon from '@mui/icons-material/Search';
import EmptyState from './EmptyState';

// Thin wrapper around MUI DataGrid: adds a search box that filters
// across all string/number field values client-side, and standardizes
// pagination + sorting defaults so every table (NGOs, bank accounts,
// branches) behaves the same way.
function DataTable({
  rows,
  columns,
  loading = false,
  searchPlaceholder = 'Search...',
  emptyTitle = 'No records found',
  emptyDescription,
  emptyAction,
  pageSizeOptions = [10, 25, 50],
  initialPageSize = 10,
  getRowId,
}) {
  const [search, setSearch] = useState('');

  const filteredRows = useMemo(() => {
    if (!search.trim()) return rows;
    const query = search.trim().toLowerCase();
    return rows.filter((row) =>
      columns.some((col) => {
        const value = row[col.field];
        return value != null && String(value).toLowerCase().includes(query);
      })
    );
  }, [rows, columns, search]);

  if (!loading && rows.length === 0) {
    return <EmptyState title={emptyTitle} description={emptyDescription} action={emptyAction} />;
  }

  return (
    <Paper variant="outlined" sx={{ p: 2 }}>
      <Box sx={{ mb: 2 }}>
        <TextField
          size="small"
          placeholder={searchPlaceholder}
          value={search}
          onChange={(e) => setSearch(e.target.value)}
          sx={{ maxWidth: 320 }}
          InputProps={{
            startAdornment: (
              <InputAdornment position="start">
                <SearchIcon fontSize="small" />
              </InputAdornment>
            ),
          }}
        />
      </Box>
      <Box sx={{ width: '100%' }}>
        <DataGrid
          autoHeight
          rows={filteredRows}
          columns={columns}
          loading={loading}
          getRowId={getRowId}
          initialState={{
            pagination: { paginationModel: { pageSize: initialPageSize } },
          }}
          pageSizeOptions={pageSizeOptions}
          disableRowSelectionOnClick
          density="comfortable"
        />
      </Box>
    </Paper>
  );
}

export default DataTable;
