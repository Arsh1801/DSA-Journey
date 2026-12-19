class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        int Maxsum = 0;
        int win = 0;
        if(k == cardPoints.length){
            for(int i = 0;i<k;i++){
                sum+=cardPoints[i];
            }
            return sum;
        }
        int s = 0, l = cardPoints.length - 1,ep = 0;;
        for(int i = 0; i<k;i++){
            sum+= cardPoints[i];
            ep = i;
        }
        Maxsum = sum;
        while(ep>=0){
            sum = (sum + cardPoints[l]) - cardPoints[ep];
            ep--;
            l--;
            Maxsum = Math.max(sum,Maxsum);
        }
        return Maxsum;
    }
}