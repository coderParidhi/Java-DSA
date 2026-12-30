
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

public class Main
{
    public static boolean hasCycle(ListNode head)
    {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast)
                return true;
        }

        return false;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of nodes:");
        int n = sc.nextInt();

        if(n == 0)
        {
            System.out.println(false);
            return;
        }

        ListNode head = null;
        ListNode tail = null;

        System.out.println("Enter node values:");

        for(int i = 0; i < n; i++)
        {
            int x = sc.nextInt();

            ListNode newNode = new ListNode(x);

            if(head == null)
            {
                head = newNode;
                tail = newNode;
            }
            else
            {
                tail.next = newNode;
                tail = newNode;
            }
        }

        System.out.println("Enter pos:");
        int pos = sc.nextInt();

        // Create cycle if pos is valid
        if(pos >= 0 && pos < n)
        {
            ListNode temp = head;

            for(int i = 0; i < pos; i++)
            {
                temp = temp.next;
            }

            tail.next = temp;
        }

        System.out.println("Has Cycle: " + hasCycle(head));
    }
}
