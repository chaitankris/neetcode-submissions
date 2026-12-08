class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> s = new HashSet<>();

        int sum = n;
        while(sum != 1  && !s.contains(sum) ){
            s.add(sum);
            sum = digitSquare(n);
            n = sum;
        }

        return sum == 1;
    }

    public int digitSquare(int n){
        int sum = 0;
        while(n > 0){
            int pos = n%10;
            sum += pos*pos;
            n = n/10;
        }
        return sum;
    }
}
