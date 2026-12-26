class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int n = 0;

        for (int bulb : bulbs) {
            n = Math.max(n, bulb);
        }

        int[] listBulb = new int[n + 1];

        for (int bulb : bulbs) {
            if (listBulb[bulb] == 0) {
                listBulb[bulb] = 1;
            } else {
                listBulb[bulb] = 0;
            }
        }

        List<Integer> res = new ArrayList<>();

        for (int x = 1; x <= n; x++) {
            if (listBulb[x] == 1) {
                res.add(x);
            }
        }

        return res;
    }
}