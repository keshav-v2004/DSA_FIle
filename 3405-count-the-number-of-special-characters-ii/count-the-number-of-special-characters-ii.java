class Solution {
    public int numberOfSpecialChars(String word) {
        
        int n = word.length();
        int count = 0;

        Map<Character , Integer> upper = new HashMap<>();
        Map<Character , List<Integer>> lower = new HashMap<>();


        for(int i = 0 ; i < n ; i++){

            char ch = word.charAt(i);

            if(ch >= 'A' && ch <= 'Z'){
                upper.putIfAbsent(ch, i);
            }
            else{
                lower.putIfAbsent(ch , new ArrayList<>());
                lower.get(ch).add(i);
            }
        }

        Set<Character> already = new HashSet<>();
        for(int i = 0 ; i < n ; i++){

            char ch = word.charAt(i);

            if(ch >= 'A' && ch <= 'Z'){
                continue;
            }
            else{
                
                List<Integer> indices = lower.get(ch);

                int val = ch - 'a' + 'A';
                char mirror = (char)(val);

                if(upper.containsKey(mirror) && indices.get(indices.size()-1) < upper.get(mirror) && !already.contains(ch)){
                    count++;
                    already.add(ch);
                }
            }
        }
        return count;
    }
}