class Solution {
    public int rotatedDigits(int n) {

        int count = 0;

        for(int i = 1 ; i<= n ; i++){

            int origNumber = i;

            int rotatedNumber = rotateNumber(origNumber);

            if(  rotatedNumber != -1 && origNumber != rotatedNumber ){
                count++;
            }
        }    

        return count;
    }

    public int rotateNumber(int origNumber){


        int answer = 0;
        int base = 1 ;

        while(origNumber > 0){
            int digit = origNumber % 10;

            if(
                digit == 0 || 
                digit == 1 || digit == 8 || digit == 2 || digit == 5 ||
                digit == 6 || digit == 9
            ){
                if(
                    digit == 0 || 
                    digit == 1 || digit == 8
                ){
                    int finalDigit = digit;
                    answer = answer + (finalDigit * base);
                    base= base* 10;

                }
                else if(digit == 2 || digit == 5){
                    int finalDigit;
                    if(digit==2){
                        finalDigit = 5;
                    }
                    else{
                        finalDigit = 2;
                    }
                    answer += finalDigit*base ;
                    base = base* 10;
                }
                else{
                    int finalDigit;
                    if(digit==6){
                        finalDigit = 9;
                    }
                    else{
                        finalDigit = 6;
                    }
                    answer += finalDigit*base ;
                    base = base* 10;   
                }
                origNumber /= 10;
            }
            else{
                return -1;
            }            
        }

        return answer;
    }


}