import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Pilih Laptop:");
        System.out.println("1. Lenovo");
        System.out.println("2. Toshiba");
        System.out.println("3. MacBook");
        System.out.print("Masukkan pilihan: ");

        int pilih = input.nextInt();
        input.nextLine();

        Laptop laptop;

        if(pilih == 1){
            laptop = new Lenovo();
        } else if(pilih == 2){
            laptop = new Toshiba();
        } else {
            laptop = new Macbook();
        }

        String command = "";

        while(!command.equals("EXIT")){
            System.out.print("Masukkan perintah (ON/OFF/UP/DOWN/EXIT): ");
            command = input.nextLine();

            if(command.equalsIgnoreCase("ON")){
                laptop.powerON();
            } 
            else if(command.equalsIgnoreCase("OFF")){
                laptop.powerOff();
            } 
            else if(command.equalsIgnoreCase("UP")){
                laptop.volumeUp();
            } 
            else if(command.equalsIgnoreCase("DOWN")){
                laptop.volumeDown();
            } 
            else if(command.equalsIgnoreCase("EXIT")){
                System.out.println("Program selesai");
                break;
            } 
            else {
                System.out.println("Perintah salah");
            }
        }

        input.close();
    }
}