public class Lenovo implements Laptop {
    private int volume;
    boolean is_power_on;

    public Lenovo(){
        this.volume =50;
    }
    public int getVolume(){
        return this.volume;
    }

    @Override
    public void powerON(){
        is_power_on = true;
        System.out.println("Laptop is on");
        System.out.println("Lenovo ThinkPad");
    }
     
    @Override
    public void powerOff(){
        is_power_on = false;
        System.out.println("Shutdown Proccess");
    }

    @Override
    public void volumeUp(){
        if(is_power_on){
            if(this.volume == MAX_VOL){
                System.out.println("Volume is Full");
            }
            else{
                this.volume += 10;
                System.out.println("Volume is: " + this.getVolume());
            }
        }
    }
    @Override
    public void volumeDown(){
        if(is_power_on){
            if (this.volume == MIN_VOL){
                System.out.println("Volume 0%");
            }
            else{
                this.volume -= 10;
                System.out.println("Volume is: " + this.getVolume()); 
            }
        }
    }
}
