/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null)return null;
        Map<Integer,Integer>freqMap=new LinkedHashMap<>();
        ListNode current=head;
        while(current!=null){
            freqMap.put(current.val,freqMap.getOrDefault(current.val,0)+1);
            current=current.next;
        }
        ListNode dummy=new ListNode(0);
        ListNode tail=dummy;

        for(Map.Entry<Integer,Integer>entry:freqMap.entrySet()){
            if(entry.getValue()==1){
                tail.next=new ListNode(entry.getKey());
                tail=tail.next;
            }
        }
        return dummy.next;
    }
}