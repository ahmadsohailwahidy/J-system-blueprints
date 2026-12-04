package CommandDP;
public class FanSpeedUpCommand implements Command {

    private final Fan fan;

    public FanSpeedUpCommand(Fan fan) {this.fan=fan;}

    @Override
    public void execute(){
        fan.increaseSpeed();
    }
    
}
