public class Main {

    static void printReport(Printer printer){
        printer.print("Final Exam");
    }
    public static void main(String[] args){
        LegacyPrinter old = new LegacyPrinter();
        Printer printer = new PrinterAdapter(old);

        printReport(printer);
    }
}
