class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
   if (head == null || k == 1) {
            return head;
        }

        // Step 1: Check k nodes available or not
        ListNode point = head;

        for (int i = 0; i < k; i++) {
            if (point == null) {
                return head;
            }
            point = point.next;
        }
        ListNode curr = head;
        ListNode prev = null;

        for(int i = 0; i < k; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head.next = reverseKGroup(curr, k);

        return prev;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna