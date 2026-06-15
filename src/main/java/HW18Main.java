public class HW18Main {
    public static void main(String[] args) {
        String s1 = "-2", s2 = "6";
        int r = 0;

        try {
            r = parseAndSum2(s1, s2);
            System.out.println("parseAndSum2 res = " + r);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        int[] ar = {9, -2, 7, 1};
        try {
            r = findSum(ar, 2, "6");
            System.out.println("findSum res = " + r);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static int parseAndSum2(String s1, String s2)
            throws NullPointerException, Exception, NumberFormatException {
        int num1 = 0;
        int num2 = 0;

        if (s1 == null) {
            throw new NullPointerException("String s1 is null");
        }
        if (s2 == null) {
            throw new NullPointerException("String s2 is null");
        }
        if (s1.isBlank() == true) {
            throw new Exception("String s1 is empty or blank");
        }
        if (s2.isBlank() == true) {
            throw new Exception("String s2 is empty or blank");
        }

        try {
            num1 = Integer.parseInt(s1);
            num2 = Integer.parseInt(s2);
        } catch (NumberFormatException e) {
            throw e;
        }

        return num1 + num2;
    }

    public static int findSum(int[] ar, int index, String s)
            throws NullPointerException, Exception,
            IndexOutOfBoundsException, NumberFormatException {
        int num = 0;

        if (ar == null) {
            throw new NullPointerException("Array is null");
        }
        if (ar.length == 0) {
            throw new Exception("Array length is empty");
        }
        if (index < 0 || index >= ar.length) {
            throw new ArrayIndexOutOfBoundsException("Index out of bounds");
        }
        if (s == null) {
            throw new NullPointerException("String is null");
        }
        if (s.isBlank() == true) {
            throw new Exception("String is empty or blank");
        }

        try {
            num = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw e;
        }

        return ar[index] + num;
    }
}
/*
                                HOMEWORK
     1.
     public static int parseAndSum2(String s1,String s2)
     s1 ->"-2"         s2-> "6"
           -2        +         6      = 4
           return 4;

      2.
      public static int findSum(int[] ar, int index, String s)
               0   1  2  3
       ar->   [9][-2][7][1]   index = 2      s=> "6"

               7 + 6 = 13
               return 13;

       3.advanced *****
       public static double findParseSum(String[] ar,int index1,int index2)

                0      1     2       3      4
       ar-> ["2.4"]["7.8"]["6.1"]["-2.3"]["9.4"]
       index1 =2      index2 = 0        Double.parseDouble()

       "6.1"                 "2.4"
       6.1         +           2.4 = 8.5
       return 8.5


 */