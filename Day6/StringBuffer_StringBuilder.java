public class StringBuffer_StringBuilder {
    public static void main(String[] args) {

        String str = "sandeep";

        StringBuffer sb = new StringBuffer(str);
        
        System.out.println(sb.capacity());

        System.out.println(sb.length());

        sb.append(" kumar");
        System.out.println(sb);

        //covererting string buffer to string
        String str1 = sb.toString();

        sb.deleteCharAt(2);
        System.out.println(sb);

        sb.insert(2, "n");
        sb.insert(0, "R ");
        System.out.println(sb);

        sb.setLength(30);
        System.out.println(sb);

        System.out.println(str.length());
        System.out.println(str1.length());
        System.out.println(str1);
    }
}
