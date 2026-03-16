public class Main {
    public static void main(String[] args) {
//        PersonalComputer personalComputer = new PersonalComputer("MSI", "NVIDIA)");
        ComputerCase theCase = new ComputerCase("4431", "DELL", "345W");
        Monitor theMonitor = new Monitor("3332", "Samsung", 44, "1440");
        Motherboard theMotherboard = new Motherboard("12312", "Brown", 3,
                1, "v2.44");
    PersonalComputer myComputer = new PersonalComputer("1", "ExtremeTech",
           theMonitor, theMotherboard, theCase );


        myComputer.getMonitor().drawPixelAt(6,7,"red");
        myComputer.getMotherboard().loadProgram("Albion Online");
        myComputer.getComputerCase().pressPowerButton();
        }


}
