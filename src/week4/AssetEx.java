package week4;

class Raju{
    int asset(){
        return 50000;
    }
}
class Sai extends Raju{

}
public class AssetEx {
    public static void main(String[] args){
        Raju obj =new Raju();
        System.out.println(obj.asset());



    }
}
