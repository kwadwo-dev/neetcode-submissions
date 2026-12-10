class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();

        for (String s : strs) {
            // Count occurrences of each lowercase English letter ('a' to 'z')
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }

            // Convert the frequency array into a unique string key (e.g., "[1, 0, 1, ...]")
            String key = Arrays.toString(count);

            // Group the original string under its frequency signature
            anagramMap.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(anagramMap.values());
    }
}