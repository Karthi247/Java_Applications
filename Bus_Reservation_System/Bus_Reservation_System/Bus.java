
public class Bus {
    private int Busno;
    private boolean AC;
    private int Capacity;
    private String Route;

    public Bus(int Busno, boolean AC, int Capacity, String Route) {
        this.Busno = Busno;
        this.AC = AC;
        this.Capacity = Capacity;
        this.Route = Route;
    }
    public int getBusno() {
        return Busno;
    }
    public void setBusno(int busno) {
        Busno = busno;
    }
    public boolean isAC() {
        return AC;
    }
    public void setAC(boolean aC) {
        AC = aC;
    }
    public int getCapacity() {
        return Capacity;
    }
    public void setCapacity(int capacity) {
        Capacity = capacity;
    }
    public String getRoute() {
        return Route;
    }
    public void setRoute(String route) {
        Route = route;
    }

    public void BusInfo(){
        System.out.println("BusNo:"+Busno+" AC Is Available: "+AC+"Bus Capacity: "+Capacity+" Bus Route:"+Route);
    }

}
