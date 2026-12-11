class DynamicArray {
    int[] arr;
    int size;
    int emptyIndex;

    public DynamicArray(int capacity) {
        this.arr = new int[capacity];
        this.size = capacity;
        this.emptyIndex = 0;
    }

    public int get(int i) {
        return arr[i];
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    public void pushback(int n) {
        if (emptyIndex >= size) {
            resize();
        }
        arr[emptyIndex] = n;
        emptyIndex++;
    }

    public int popback() {
        int sol = arr[emptyIndex - 1];
        emptyIndex--;
        return sol;
    }

    private void resize() {
        size *= 2;
        int[] newArr = new int[size];
        for (int i = 0; i < emptyIndex; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
    }

    public int getSize() {
        return emptyIndex;
    }

    public int getCapacity() {
        return size;
    }
}
