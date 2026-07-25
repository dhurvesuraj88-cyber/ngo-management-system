import { createTheme } from '@mui/material/styles';

// Signature palette for the portal: a deep institutional teal (trust,
// stability — appropriate for a compliance-heavy NGO admin tool) paired
// with a warm gold accent for calls to action, instead of MUI's default
// indigo. Neutral, slightly cool grays keep dense forms and tables legible.
const palette = {
  primary: {
    main: '#0F5C57',
    light: '#3D7F7A',
    dark: '#0A423E',
    contrastText: '#FFFFFF',
  },
  secondary: {
    main: '#C98A3B',
    light: '#DBA968',
    dark: '#A06B26',
    contrastText: '#1A1A1A',
  },
  background: {
    default: '#F5F7F6',
    paper: '#FFFFFF',
  },
  text: {
    primary: '#1C2624',
    secondary: '#5B6A67',
  },
  error: { main: '#C4432B' },
  warning: { main: '#C98A3B' },
  success: { main: '#2E7D5B' },
  info: { main: '#2A6F97' },
  divider: '#E1E7E5',
};

const theme = createTheme({
  palette,
  typography: {
    fontFamily: '"Inter", "Roboto", "Helvetica", "Arial", sans-serif',
    h1: { fontWeight: 700 },
    h2: { fontWeight: 700 },
    h3: { fontWeight: 600 },
    h4: { fontWeight: 600 },
    h5: { fontWeight: 600 },
    h6: { fontWeight: 600 },
    button: { fontWeight: 600, textTransform: 'none' },
  },
  shape: {
    borderRadius: 10,
  },
  components: {
    MuiButton: {
      styleOverrides: {
        root: { borderRadius: 8 },
      },
    },
    MuiPaper: {
      styleOverrides: {
        root: { backgroundImage: 'none' },
      },
    },
    MuiAppBar: {
      styleOverrides: {
        root: {
          backgroundColor: palette.primary.dark,
        },
      },
    },
    MuiCard: {
      styleOverrides: {
        root: {
          border: `1px solid ${palette.divider}`,
          boxShadow: 'none',
        },
      },
    },
    MuiChip: {
      styleOverrides: {
        root: { fontWeight: 600 },
      },
    },
  },
});

export default theme;
