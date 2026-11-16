public class ClosestFinder {
    private final int[] array;
    public ClosestFinder(int[] array) {
        this.array = array;
    }
    public String solve(int[] queries) { //Loop that initiate search
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < queries.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(findClosest(queries[i]));
        }
        return sb.toString();
    }
    private int findClosest(int x) { //Search itself
        int left = 0;
        int right = array.length - 1;
        while (right - left > 1) { // Till they cross
            int mid = left + (right - left) / 2;
            if (array[mid] < x) {
                left = mid; // we get smaller, then move to right by placing int left to mid
            } else {
                right = mid; // we get bigger, then move to left by placing int right to mid
            }
        }
        if (Math.abs(array[left] - x) <= Math.abs(array[right] - x)) { //compare who closer
            return array[left];
        }
        return array[right];
    }
}