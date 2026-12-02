class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> groups = new HashMap<>();

        for (int i = 0; i < strs.length; i++){
            String sortedStr = sortString(strs[i]);

            if (!groups.containsKey(sortedStr)){
                    groups.put(sortedStr, new ArrayList<String>());
            }

            groups.get(sortedStr).add(strs[i]);
        }

        return new ArrayList(groups.values());

    }

    public String sortString(String str){
        char[] characters = str.toCharArray();
        Arrays.sort(characters);
        String sortedStr = new String(characters);
        return sortedStr;
    }
}
