import axios from 'axios';

// All backend endpoints for this module live under /api/ngos.
// In dev, Vite's proxy (see vite.config.js) forwards /api/* to
// http://localhost:8080 so no CORS setup is needed on the backend.
const BASE_URL = '/api/ngos';

const axiosInstance = axios.create({
  baseURL: BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// The backend has two different response shapes:
//  - Success: the raw DTO (e.g. NgoResponse) is returned directly.
//  - Error: GlobalExceptionHandler wraps it as
//      { success: false, message, errors: [...], timestamp }
// This interceptor normalizes every rejected promise into a single
// shape: { message, errors, status } so calling code never has to
// branch on where the error came from.
axiosInstance.interceptors.response.use(
  (response) => response,
  (error) => {
    const status = error.response?.status;
    const data = error.response?.data;

    let message = 'Something went wrong. Please try again.';
    let errors = [];

    if (data?.message) {
      message = data.message;
    } else if (error.message) {
      message = error.message;
    }

    if (Array.isArray(data?.errors)) {
      errors = data.errors;
    }

    return Promise.reject({ message, errors, status });
  }
);

export default axiosInstance;
