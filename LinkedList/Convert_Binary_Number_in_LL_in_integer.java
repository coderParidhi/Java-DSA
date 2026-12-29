
import java.util.*;

class ListNode
{
    int val;
    ListNode next;

    ListNode(int val)
    {
        this.val = val;
        this.next = null;
    }
}

class Solution 
{
    public int getDecimalValue(ListNode head) 
    {
        int arr = 0;

        while(head != null)
        {
            arr = arr * 2 + head.val;
            head = head.next;
        }

        return arr;
    }
}

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of nodes:");
        int n = sc.nextInt();

        ListNode head = null;
        ListNode temp = null;

        System.out.println("Enter binary values:");

        for(int i = 0; i < n; i++)
        {
            int x = sc.nextInt();

            ListNode newNode = new ListNode(x);

            if(head == null)
            {
                head = newNode;
                temp = newNode;
            }
            else
            {
                temp.next = newNode;
                temp = newNode;
            }
        }

        Solution obj = new Solution();

        System.out.println("Decimal value: " + obj.getDecimalValue(head));
    }
}
