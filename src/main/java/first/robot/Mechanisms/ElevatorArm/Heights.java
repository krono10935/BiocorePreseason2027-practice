package first.robot.Mechanisms.ElevatorArm;

public enum Heights {
    
    LOW(0.0),
    MID(0.75),
    HIGH(1.5);

    private final double height;

    Heights(double height){
        this.height = height;
    }

    public double getHeight(){
        return height;
    }

}
