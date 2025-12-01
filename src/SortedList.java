public class SortedList {
    private String[] data;
    private int size;

    public SortedList() {
        data = new String[10];
        size = 0;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) return;
        int newCap = Math.max(data.length * 2, minCapacity);
        String[] tmp = new String[newCap];
        System.arraycopy(data, 0, tmp, 0, size);
        data = tmp;
    }
    private int binarySearch(String target) {
        int low = 0;
        int high = size - 1;

        while (low <= high) {
            int mid = (low + high) >>> 1;
            int cmp = target.compareTo(data[mid]);

            if (cmp == 0) return mid;
            else if (cmp < 0) high = mid - 1;
            else low = mid + 1;
        }
        return -(low + 1);
    }

    public void add(String value) {
        if (value == null) return;

        int idx = binarySearch(value);

        if (idx >= 0) {
            idx = idx + 1;
        } else {
            idx = -(idx + 1);
        }

        ensureCapacity(size + 1);

        for (int i = size; i > idx; i--) {
            data[i] = data[i - 1];
        }

        data[idx] = value;
        size++;
    }
    public String search(String value) {
        if (value == null) return "Invalid search value";

        int idx = binarySearch(value);

        if (idx >= 0)
            return "\"" + value + "\" FOUND at index " + idx + ".";
        else {
            int insertPos = -(idx + 1);
            return "\"" + value + "\" NOT FOUND; would be at index " + insertPos + ".";
        }
    }

    public int size() {
        return size;
    }

    public String get(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
        return data[index];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SortedList (size = ").append(size).append(")\n");
        for (int i = 0; i < size; i++) {
            sb.append(String.format("%2d: %s%n", i, data[i]));
        }
        return sb.toString();
    }
}