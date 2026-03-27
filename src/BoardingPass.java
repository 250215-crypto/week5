public class BoardingPass {
    private String seatNumber;
    private String gate;
    public BoardingPass(String seatNumber,String gate){
        this.seatNumber=seatNumber;
        this.gate=gate;
    }
    public String ToString(){
        return "Seat: "+seatNumber+", Gate: "+gate;
    }
}
