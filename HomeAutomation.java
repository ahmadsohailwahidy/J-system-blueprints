public class HomeAutomation {
    
    public static void main (String[] args) {

        Light light = new Light();
        Fan fan = new Fan();

        RemoteControl remote = new RemoteControl(light, fan);

        remote.pressButton("Light", "ON");
        remote.pressButton("Fan", "ON");
        remote.pressButton("Fan", "SPEED_UP");
        remote.pressButton("AC", "ON");
        remote.pressButton("Light", "DIM");
    }
}
