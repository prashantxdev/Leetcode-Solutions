class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] earliest = new int[n];
        int p = 0;
        for (int i = 0; i < n; i++) {
            earliest[i] = p;
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p < m) {
                p++;
            } else {
                p = m + 1;
            }
        }
        if (p <= m) {
            return true;
        }

        int[] latest = new int[n];
        int q = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            latest[i] = q;
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            if (q >= 0) {
                q--;
            } else {
                q = -1;
            }
        }

        for (int i = 0; i < n; i++) {
            if (earliest[i] < m && latest[i] >= 0 && earliest[i] <= latest[i]) {
                return true;
            }
        }

        return false;
    }
}