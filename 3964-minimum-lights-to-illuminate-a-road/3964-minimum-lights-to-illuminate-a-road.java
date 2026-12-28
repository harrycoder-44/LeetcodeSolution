class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                diff[Math.max(0, i - lights[i])]++;
                diff[Math.min(n - 1, i + lights[i]) + 1]--;
            }
        }
        int cover = 0, dark = 0, ans = 0;
        for (int i = 0; i < n; i++) {
            cover += diff[i];
            if (cover == 0) dark++;
            else {
                ans += (dark + 2) / 3;
                dark = 0;
            }
        }
        return ans + (dark + 2) / 3;
    }
}