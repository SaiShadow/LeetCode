/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        return binarySearch(1, n);
    }

    private int binarySearch(int left, int right) {
        if (left == right) {
            return left;
        }

        int middle = left + (right - left) / 2;

        if (isBadVersion(middle)) {
            return binarySearch(left, middle);
        } else {
            return binarySearch(middle + 1, right);
        }

    }
}