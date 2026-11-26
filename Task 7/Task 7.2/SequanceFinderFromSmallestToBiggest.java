
public class SequanceFinderFromSmallestToBiggest {
//maybe just SFFTB?
    public static long[] findLis(long[] a) {
        int n = a.length;
        int[] currentOrder = new int[n];
        int[] previosIndex = new int[n];
        int length = 0;

        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = length;
            while (left < right) {
                int mid = (left + right) >>> 1;
                if (a[currentOrder[mid]] < a[i]) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
                //binary search 
            }

            if (left > 0) {
                previosIndex[i] = currentOrder[left - 1];
            } else {
                previosIndex[i] = -1;
            }
            currentOrder[left] = i;

            if (left == length) {
                length++;
            }
        }

        long[] result = new long[length];
        int index = length > 0 ? currentOrder[length - 1] : -1;
        for (int k = length - 1; k >= 0; k--) {
            result[k] = a[index];
            index = previosIndex[index];
            //backward
        }
        return result;
    }
}