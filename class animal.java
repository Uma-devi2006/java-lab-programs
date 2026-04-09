class Payment
{
    Payment()
    {
        System.out.println("Payment is a parent class");
    }
}

class Phonepay extends Payment
{
    Phonepay()
    {
        System.out.println("PhonePay is a child class");
    }
}

class Single
{
    public static void main(String[] args)
    {
        Phonepay p = new Phonepay();
    }
}