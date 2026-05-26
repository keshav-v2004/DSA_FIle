class Solution {
    public int numberOfSpecialChars(String word) {

        int count = 0;

        Set<Character> set = new HashSet<>();

        Set<Character> already = new HashSet<>();

        for(char ch : word.toCharArray()){
            set.add(ch);
        }   

        for(char ch : word.toCharArray()){

            if(Character.isLowerCase(ch)){

                int val = ch-'a';

                char mirror = (char)(val - 32);

                if(set.contains(mirror) && (!already.contains(ch) && !already.contains(mirror)) ){
                    count++;
                    already.add(ch);
                    already.add(mirror);
                }
            }
            else{

                int val = ch-'A';
                char mirror = (char)(ch + 32);
                if(set.contains(mirror) && (!already.contains(ch) && !already.contains(mirror))){
                    count++;
                    already.add(ch);
                    already.add(mirror);
                }
            }
        }

        return count;
    }
}