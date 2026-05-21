class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> answer = new ArrayList<>();

        for(int elem : nums){

            List<Integer> each = helper(elem);

            for(int x : each){
                answer.add(x);
            }
        }

        int[] output = new int[answer.size()];

        for(int i = 0 ; i < answer.size() ; i++){
            output[i] = answer.get(i);
        }

        return output;

    }

    public List<Integer> helper(int num){

        List<Integer> each = new ArrayList<>();

        while(num > 0){
            int digit = num % 10;
            each.add(digit);

            num /= 10;
        }
        Collections.reverse(each);

        return each;
    }
}