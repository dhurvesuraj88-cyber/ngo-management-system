import { useCallback, useEffect, useState } from 'react';
import { toast } from 'react-toastify';

// Registration / Tax Details / Tax Exemption / FCRA are all 1:1 child
// resources with identical create-or-update semantics: GET may 404 if
// the record doesn't exist yet (meaning "create"), otherwise it exists
// (meaning "update"). This hook centralizes that so each form page
// only has to supply its own service functions and fields.
export function useSingletonChildResource({ ngoId, getFn, createFn, updateFn }) {
  const [loading, setLoading] = useState(true);
  const [isExisting, setIsExisting] = useState(false);
  const [initialData, setInitialData] = useState(null);

  useEffect(() => {
    let active = true;
    setLoading(true);
    getFn(ngoId)
      .then((data) => {
        if (!active) return;
        setInitialData(data);
        setIsExisting(true);
      })
      .catch((err) => {
        if (!active) return;
        if (err.status === 404) {
          // Not created yet — this is expected, not an error.
          setInitialData(null);
          setIsExisting(false);
        } else {
          toast.error(err.message || 'Failed to load data.');
        }
      })
      .finally(() => {
        if (active) setLoading(false);
      });
    return () => {
      active = false;
    };
  }, [ngoId, getFn]);

  const save = useCallback(
    (data) => (isExisting ? updateFn(ngoId, data) : createFn(ngoId, data)),
    [ngoId, isExisting, createFn, updateFn]
  );

  return { loading, isExisting, initialData, save };
}
