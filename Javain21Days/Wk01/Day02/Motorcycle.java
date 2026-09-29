class Motorcycle {
    String make;
    String color;
    boolean engineState;

    void startEngine() {
        if (engineState == true)
            System.out.println("The engine is already on.");
        else {
            engineState = true;
            System.out.println("The engine is now ON.");
        }
    }

    void showAtts() {
        System.out.println ("This motcycle is a " 
                           + color + " " + make);
        if (engineState == true)
            System.out.println("The engine is on.");
        else System.out.println("The engine is off.");
    }
    public static void main(String args[]) {
        Motorcycle m = new Motorcycle();
        m.make = "Yamaha Rz350";
        m.color = "blue";
        System.out.println("Calling showAtts...");
        m.showAtts();
        System.out.println("........");
        System.out.println("Starting engine...");
        m.startEngine();
        System.out.println("........");
        System.out.println("Calling showAtts...");
        m.showAtts();
        System.out.println("........");
        System.out.println("Starting engine...");
        m.startEngine();
    }
}