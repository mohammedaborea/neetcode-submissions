
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            char[] letters = strs[i].toCharArray();
            Arrays.sort(letters);

            String sorted = new String(letters);

            if (map.containsKey(sorted)) {
                map.get(sorted).add(strs[i]);
            } else {
                List<String> group = new ArrayList<>();
                group.add(strs[i]);
                map.put(sorted, group);
            }
        }

        List<List<String>> groups = new ArrayList<>();

        for (List<String> group : map.values()) {
            groups.add(group);
        }

        return groups;
    }
}