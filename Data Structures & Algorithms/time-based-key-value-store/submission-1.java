class TimeMap {
    Map<String, List<Pair<String, Integer>>> keystore;
    public TimeMap() {
        keystore = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        keystore.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair<>(value, timestamp));
    }

    public String get(String key, int timestamp) {
        String res = "";
            List < Pair < String, Integer >> pairs = keystore.getOrDefault(key, new ArrayList<>());
            int l = 0, r = pairs.size() - 1;
        
            while (l <= r) {
                int m = l + (r - l) / 2;
                if (pairs.get(m).getValue() <= timestamp) {
                    res = pairs.get(m).getKey();
                    l = m + 1;
                } else {
                    r = m -1;
                }
            }
        return res;
    }

    private static class Pair<K, V> {
        private final K  key;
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
