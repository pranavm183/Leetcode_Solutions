import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals==null || intervals.length==0){
            return new int[0][];
        }
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));

        List<int[]>merged=new ArrayList<>();
        int[] current=intervals[0];
        merged.add(current);

        for(int[] next:intervals){
            int currentEnd=current[1];
            int nextStart=next[0];
            int nextEnd=next[1];

            if(nextStart<=currentEnd){
                current[1]=Math.max(currentEnd,nextEnd);
            }else{
                current=next;
                merged.add(current);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}