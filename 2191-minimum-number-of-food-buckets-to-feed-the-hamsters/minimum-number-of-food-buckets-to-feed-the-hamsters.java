class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {

                // Already fed by the left bucket
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing a bucket on the right
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Otherwise, place a bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                // Hamster cannot be fed
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}