package week5;

class prabhasdad{
    void laddu() {
        System.out.println("prabhas dad won");
    }
}
class prabhas extends prabhasdad{
    void laddu() {
        System.out.println("prabhas  won");
    }
    void jumka(){
        System.out.println("jum jum thara jum jum thara");
    }

}

public class RuntimePolymorphismEx {
    public static void main(String[] args){
//        prabhasdad obj =new prabhasdad();
        prabhas obj1=new prabhas();

        prabhasdad obj=new prabhas();
        obj.laddu();
        obj1.jumka();
    }
}

/*
prabhasdad obj=new prabhas();
reference          actual object
 */