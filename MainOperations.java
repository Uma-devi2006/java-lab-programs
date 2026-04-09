import mypack.operations;
class MainOperations{
    public static void main(String args[])
    {
        operations op= new operations();
        System.out.println("Addition "+ op.add(10,20));
        System.out.println("Subraction "+ op.sub(10,5));
        System.out.println("Multiplication "+op.mul(2,3));
    }
}

