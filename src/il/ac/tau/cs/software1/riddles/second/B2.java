package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    private int num;

    public A2 getA(int num) {
        B2 a = new B2();
        a.num = num;
        return a;
    }

    @Override
    public String foo(String str) {
        return str.substring(0, str.length() / (num + 1));
    }
}