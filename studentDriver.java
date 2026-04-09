import java.util.*;
class studentDriver
{
    public static void main(String args[])
    {
        ArrayList<studentinfo> li = new ArrayList<>();
        li.add(new studentinfo(1,"Umadevi"));
        li.add(new studentinfo(3,"Deepika"));
        li.add(new studentinfo(2,"Amrutha"));
        collections.sort(li,new NameComparator());
        system.out.println(li);
    }
}