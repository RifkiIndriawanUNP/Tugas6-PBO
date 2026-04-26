public class Toshiba implements  Laptop {
    private int volume;
    boolean is_power_on;

    public Toshiba(){
        this.volume =50;
    }
    public int getVolume(){
        return this.volume;
    }
    @Override
    public void powerON(){
        this.is_power_on = true;
        System.out.println("Laptop is ON");
        System.out.println("TOSHIBA");
    }

    @Override
    public void powerOff(){
        this.is_power_on = false;
        System.out.println("Shutting Down...");
    }

    @Override
    public void volumeUp(){
        if(this.is_power_on){
            if(this.volume < MAX_VOL){
                this.volume++;
                System.out.println("Volume: " + this.volume);
            }
        }
    }

    @Override
    public void volumeDown(){
        if(this.is_power_on){
            if(this.volume > MIN_VOL){
                this.volume--;
                System.out.println("Volume: " + this.volume);
            }
        }
    }
}