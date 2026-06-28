public class Test {
    public static void main(String args[]){
        try {
            System.out.println("calling the method");
            method();
            System.out.println("After the method call");
        }
        catch (RuntimeException ex) {
            System.out.println("RuntimeException in main");
        }
        catch (Exception ex) {
            System.out.println("Exception in main");
        }
        finally {
            System.out.println("OK! All is done!");
        }
    }

    static void method()  throws Exception{
        try {
            String s = "abc";
            System.out.println(s.charAt(3));
        }
        catch (RuntimeException ex) {
            System.out.println("RuntimeException in method");
        }
        catch (Exception ex) {
            System.out.println("Exception in method");
        }
        finally {
            System.out.println("method return");
        }
    }
}