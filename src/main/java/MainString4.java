public class MainString4 {
    public static void main (String[] args){
        System.out.println(isPalindrome ("Madam, I'm Adam"));
        System.out.println(isPalindrome ("Was it a car or a cat I saw?"));
        System.out.println(isPalindrome ("Nurse, I spy gypsies run!"));
        System.out.println(isPalindrome ("trgyrfwuejre[olrrh"));
        System.out.println(isPalindrome ("Not New York, - Roy went on"));
    }

    // Есть вопрос. Можно ли было это все проверить одним методом?

    public static boolean isPalindrome (String str){
        str = str.replace(" ","");
        str = str.replace("'","");
        str = str.replace(",","");
        str = str.replace("?","");
        str = str.replace("!","");
        str = str.replace("-","");
        StringBuilder bStr = new StringBuilder(str);
        bStr.reverse();
        return str.equalsIgnoreCase(bStr.toString());
    }
}


