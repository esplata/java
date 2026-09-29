// HelloWorld.java
// 07/29/2026
// Cesare Frediani


class HelloWorld {
    String testo;
    HelloWorld(String testo){
        this.testo = testo;
    }
    void msg(){
        System.out.println(testo);
    }
    void prtLista(){
        for (int i = 0; i < testo.length(); i++){
            System.out.println(testo.charAt(i));
        }
    }
}

class numeri {
    int a = 1, b = 3;
    int somma(int a, int b){
        return (a + b);
    }
    void out(){
        System.out.println ("a: " + a + " b: " + b);
        System.out.println ("La somma è: " + somma(a,b));
    }
}

public class MainHelloWorld {
    public static void main (String[] args) {
        if (args.length > 0) {
            HelloWorld p = new HelloWorld(args[0]);
            p.msg();
            p.prtLista();
        } else {
            HelloWorld p = new HelloWorld("cazzo");
            p.msg();
            p.prtLista();
        }
        numeri p = new numeri();
        p.out();
    }
    
}
