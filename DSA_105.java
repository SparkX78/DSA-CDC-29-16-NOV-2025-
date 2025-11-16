public class DSA_105 {
    static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
            this.next = null;
        }
        
        public static ListNode mergeList(ListNode list1, ListNode list2){
            ListNode head = null;
            ListNode curr = null;
            if(list1 != null && (list2 == null || list1.val <= list2.val)){
                head = list1;
                list1 = list1.next;
            }
            else if(list2 != null){
                head = list2;
                list2 = list2.next;
            }
            curr = head;
            while(list1 != null && list2!= null){
                if(list1.val <= list2.val){
                    curr.next = list1;
                    list1 = list1.next;
                }
                else{
                    curr.next = list2;
                    list2 = list2.next;
                }
                curr = curr.next;
            }
            if(list1!= null )curr.next = list1;
            if(list2!= null) curr.next = list2;

            return head;
        }

        public static void printList(ListNode head){
            ListNode temp = head;
            while(temp != null){
                System.out.print(temp.val + "->");
                temp = temp.next;

            }
            System.out.println("null");
        }
    }

    public static void main(String[] args){
        ListNode list1 = new ListNode(21);
        list1.next = new ListNode(22);
        list1.next.next = new ListNode(23);
        list1.next.next.next = new ListNode(24);
        list1.next.next.next.next = new ListNode(25);
        list1.next.next.next.next.next = new ListNode(26);

        ListNode list2 = new ListNode(11);
        list2.next = new ListNode(12);
        list2.next.next = new ListNode(13);
        list2.next.next.next = new ListNode(14);
        list2.next.next.next.next = new ListNode(15);

        System.out.println("-------- BEFORE MERGING -------");
        list1.printList(list1);
        list2.printList(list2);

        System.out.println(" ----- AFTER MERGING -------");
        
        list1.printList(list1.mergeList(list1,list2));
    }
}
