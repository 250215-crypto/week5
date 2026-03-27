public class SmartDevice {
    private String brand;
    private boolean isPowerOn;
    public SmartDevice(String brand,boolean isPowerOn){
        this.brand=brand;
        this.isPowerOn=isPowerOn;
    }

    public String getBrand() {
        return brand;
    }
    public boolean isPowerOn() {
        return isPowerOn;
    }
}
class Hub<T>{
    private T device;
    public void storeDevice(T item){
        this.device=device;
    }

    public T getDevice() {
        return device;
    }
    public void stat(){
        System.out.println("devices stored: "+device);
    }
}
