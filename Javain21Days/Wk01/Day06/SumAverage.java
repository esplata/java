class SumAverage {
    public static void main(String args[]) {
        int somma = 0;

        for (int i = 0; i < args.length; i++) {
            somma += Integer.parseInt(args[i]);
        }

        System.out.println("Sum is: " + somma);
        System.out.println("Average is: " + (float) somma / (float) args.length);
    }
}
