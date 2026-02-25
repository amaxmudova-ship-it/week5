public class prob2 {
    static class SmartDeviceHub{
        private String brand;
        private boolean isPowerOn;
        public SmartDeviceHub(String brand){
            this.brand=brand;
            this.isPowerOn=false;
        }
        public void powerOn(){
            isPowerOn=true;
        }
        public void powerOff(){
            isPowerOn=false;
        }
        public boolean isPowerOn(){
            return isPowerOn;
        }
        public String toString(){
            return "Brand: "+brand+", Power Status: "+(isPowerOn? "On":"Off");
        }
    }
    static class Hub<T>{
        private T device;
        public void storeDevice(T item){
            this.device=item;
        }
        public T getDevice(){
            return device;
        }
        public void statusReport(){
            if(device==null){
                System.out.print("No device connected! ");
            } else{
                System.out.print("Connected Device: "+ device.toString());
            }
        }

    }
    public static void main(){
        SmartDeviceHub tv=new SmartDeviceHub("Samsung");
        tv.powerOn();
        Hub<SmartDeviceHub> smarthub=new Hub<>();
        smarthub.statusReport();
        smarthub=null;
        System.out.println("Device still exists outside Hub: "+ tv);

    }





}
