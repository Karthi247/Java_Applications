
public class Reservation {
    private String Name;
    private int Busno;

    public Reservation(String Name, int Busno) {
        this.Name = Name;
        this.Busno = Busno;
    }

    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }
    public int getBusno() {
        return Busno;
    }
    public void setBusno(int busno) {
        Busno = busno;
    }

    public void DisplayReservation(){
        System.out.println("Pasenger Name: "+Name+" Bus No:"+Busno);
    }
    
}
