public class Engine {

    private double cc;
    private int cylinderCount;
    private int hp;
    public Engine(double cc,int cylinderCount, int hp){
        this.cc=cc;
        this.cylinderCount=cylinderCount;
        this.hp=hp;
    }

    // Getter for cc
    public double getCc() {
        return cc;
    }
    // Getter for cylinderCount
    public int getCylinderCount() {
        return cylinderCount;
    }

    // Getter for hp
    public int getHp() {
        return hp;
    }

    public void displayEngineInfo(){
        System.out.println("ENgine Details");
        System.out.println("---------------");
        System.out.println("cc "+getCc());
        System.out.println("cylinderCount "+getCylinderCount());
        System.out.println("Hp "+getHp());
    }

}
