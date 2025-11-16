public class DSA_106 {
    static class ListNode{
        ListNode next;
        int data;
        ListNode(int data){
            this.data = data;
            this.next = null;
        }

        public static ListNode sum(ListNode list1, ListNode list2){
            ListNode head = null;
            ListNode curr = null;
            int carry = 0;
            while(list1 != null || list2 != null || carry != 0 ){
                int sum = carry;
                if(list1 != null ){
                    sum += list1.data;
                    list1 = list1.next;
                }
                if(list2!= null){
                    sum += list2.data;
                    list2 = list2.next;
                }
                int digit = sum % 10;
                carry = sum /10;

                ListNode newnode = new ListNode(digit);
                if(head == null){
                    head = newnode;
                    curr  = newnode;
                }
                else{
                    curr.next = newnode;
                    curr = curr.next;

                }


            }
            return head;
        }

        public static void printList(ListNode head){
            ListNode temp = head;
            while(temp != null){
                System.out.print(temp.data + "->");
                temp = temp.next;

            }
            System.out.println("null");
        }
    }

    public static void main(String[] args){
        ListNode list1 = new ListNode(1);
        list1.next = new ListNode(3);
        list1.next.next = new ListNode(5);

        ListNode list2 = new ListNode(7);
        list2.next = new ListNode(8);
        list2.next.next = new ListNode(2);

        System.out.println("the sum of two linked list : ");
        
        list1.printList(list1.sum(list1,list2));

    }
}
