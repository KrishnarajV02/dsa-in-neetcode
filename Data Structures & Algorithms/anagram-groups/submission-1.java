class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> groups = new HashMap<>();

        for (int i = 0; i < strs.length; i++){
            int[] alpFreq = new int[26];

            for (char ch : strs[i].toCharArray()){
                int valueInd = (ch - 'a');
                alpFreq[valueInd] += 1;
            }
            

            String alFreqKey = Arrays.toString(alpFreq);

            if (!groups.containsKey(alFreqKey)){
                groups.put(alFreqKey, new ArrayList<String>());
            }

            groups.get(alFreqKey).add(strs[i]);
            
        }

        return new ArrayList(groups.values());

    }
}
