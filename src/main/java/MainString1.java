public class MainString1 {
    public static void main (String[] args){
        System.out.println(find_char("avvbcde", 'v'));
        System.out.println(find_char("hello world", ' '));
        System.out.println(find_char("abcdeed", 'f'));


    }

    public static int find_char(String a, char c){
        int sum = 0;
        for (int i = 0; i < a.length(); i++){
            if (a.charAt(i) == c) {
                sum++;
            }
        }
        return sum;
    }

}
