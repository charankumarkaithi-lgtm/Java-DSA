//swaping
public static Node sorting(Node head){
    Node temp=head;
    while(temp!=null){
        Node curr=temp.next;
        while(curr!=null){
            if(temp.data > curr.data){
                int swap=temp.data;
                temp.data=curr.data;
                curr.data=swap;
            }
            curr=curr.next;
        }
        temp=temp.next;
    }
    return head;
}