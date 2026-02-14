package Tasks;

public class MobileClass {
    String BrandName;
    String Model;
    int price;

    MobileClass(){
        BrandName = "OPPO";
        Model = "Oppo Find X9";
        price = 90000;
    }

    MobileClass(String BrandName,String Model,int price){
        this.BrandName = BrandName;
        this.Model = Model;
        this.price = price;
    }

    public static void main(String[] args) {
        MobileClass obj2 = new MobileClass();  // calls default constructors
        MobileClass obj = new MobileClass("Vivo","Vivo Find X9",50000);    // calls parametrized constructor

        System.out.println("The Brand Name of Mobile Phone is:"+obj.BrandName);
        System.out.println("The Model of Mobile Phone is:"+obj.Model);
        System.out.println("The Price of Mobile Phone is:"+obj.price);
        System.out.println("The Brand Name of Mobile Phone is:"+obj2.BrandName);
        System.out.println("The Model of Mobile Phone is:"+obj2.Model);
        System.out.println("The Price  of Mobile Phone is:"+obj2.price);

    }

}
