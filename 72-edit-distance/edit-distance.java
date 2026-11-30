class Solution {
    public int minDistance(String word1, String word2) {
        int m=word1.length();
        int n=word2.length();
        Integer[][] memo=new Integer[m][n];
        return solve(word1,word2,0,0,memo);
    }
    private int solve(String w1,String w2,int i,int j,Integer[][] memo){
        if(i==w1.length())return w2.length()-j;
        if(j==w2.length())return w1.length()-i;
        if(memo[i][j]!=null){
            return memo[i][j];
        }
        if(w1.charAt(i)==w2.charAt(j)){
            memo[i][j]=solve(w1,w2,i+1,j+1,memo);
        }else{
            int insert=solve(w1,w2,i,j+1,memo);
            int delete=solve(w1,w2,i+1,j,memo);
            int replace=solve(w1,w2,i+1,j+1,memo);

            memo[i][j]=1+Math.min(insert,Math.min(delete,replace));

        }
        return memo[i][j];
    }
}