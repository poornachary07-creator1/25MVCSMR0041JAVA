package week4;

class prabhasdad{
    int height(){
        return 6;
    }
}
class prabhas extends prabhasdad{
    int height(){
        return 7;
    }

}

public class inheritanceEx {
    public static void main(String[] args){
        prabhas obj=new prabhas();
        System.out.println(obj.height());
    }
}
/*
inheritance
accquring properties and methods fromm 1 class to another class

total 5

single
multi level
hierarchial

java doesn't support multiple and hybrid
 */