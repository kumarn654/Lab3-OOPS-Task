package Tasks;

public class ComputerClass {
    String SystemId;
    String ProcessorType;
    int RamSize;
    String OperatingSystem;

    ComputerClass(String SystemId,String ProcessorType, int RamSize,String OperatingSystem){
        this.SystemId = SystemId;
        this.ProcessorType = ProcessorType;
        this.RamSize = RamSize;
        this.OperatingSystem = OperatingSystem;
    }
    void display(){
        System.out.println("The ID of System is:"+SystemId);
        System.out.println("The Processor Type of System is:"+ProcessorType);
        System.out.println("The Ram size is:"+RamSize+"GB");
        System.out.println("The Operating System  is:"+OperatingSystem);
    }

    public static void main(String[] args) {
        ComputerClass obj = new ComputerClass("SAM-0102","Snapdragon 8 Gen 3",16,"OxygenOs");
        ComputerClass obj2 = new ComputerClass("OPM-3401","Exynos 2400",8,"IOS");
        System.out.println("Details of Computer Systems");
        obj.display();
        obj2.display();
    }
}
