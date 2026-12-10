class TimeMap {
    private Map<String, List<Pair<Integer, String>>> keyStore;
    public TimeMap() {
        keyStore = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        keyStore.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair<>(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Pair<Integer, String>> arr = keyStore.getOrDefault(key, null);
        if (arr == null) {
            return "";
        }

        int l = 0;
        int r = arr.size() - 1;

        while (l <= r) {
            int m = l + (r - l) / 2;
            if (arr.get(m).getKey() <= timestamp) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        // r points to the floor element
        return r >= 0 ? arr.get(r).getValue() : "";
    }

    private static class Pair<K, V> {
        private final K key;
        private final V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }
    }
}
