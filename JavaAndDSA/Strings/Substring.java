public class Substring {

    public static String subStr(String str, int s, int e) {
        String substr = "";
        for(int i=s; i<e; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }
    public static void main(String[] args) {
        String str = "HelloWorld";
        System.out.println(subStr(str, 0, 4));

        //inbuilt function
        System.out.println(str.substring(0, 4));
    }
}