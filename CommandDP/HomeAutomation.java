package CommandDP;
public class HomeAutomation {
    
    public static void main (String[] args) {

        Light light = new Light();
        Fan fan = new Fan();

        RemoteControl remote = new RemoteControl();

        Command on = new LightOnCommand(light);

        remote.setCommand(on);
        remote.pressButton();
        remote.setCommand(new FanOnCommand(fan));
        remote.pressButton();
        remote.setCommand(new FanSpeedUpCommand(fan));
        remote.pressButton();
        remote.setCommand(new LightOffCommand(light));
        remote.pressButton();
        remote.setCommand(new FanOffCommand(fan));
        remote.pressButton();

    }
}
