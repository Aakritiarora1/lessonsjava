public class reversestring {
    public static void main(String[] args) {
        String s = "hello";
        char[] ch = s.toCharArray();

        int left = 0;
        int right = ch.length - 1;

        while (left < right) {
            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
        }

        String reversed = new String(ch);
        System.out.println(reversed);
    }
}

    