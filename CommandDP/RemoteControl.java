package CommandDP;
/**
 * RemoteControl
 */
public class RemoteControl {

    private Command command;

    public void setCommand(Command command){
        this.command = command;
    }

    // Light light;
    // Fan fan;

    // public RemoteControl(Light light, Fan fan){
    //     this.light = light;
    //     this.fan = fan;
    // }

    public void pressButton() {


        if (command == null){
            System.out.println("No command assigned");
            return;
        }


        // if (device.equalsIgnoreCase("Light")) {
        //     if (action.equalsIgnoreCase("ON")){
        //         light.turnOn();
        //     } else if (action.equalsIgnoreCase("OFF")) {
        //         light.turnOff();
        //     } else {
        //         System.out.println("Invalid action pressed for light");
        //     }      
        // } else if (device.equalsIgnoreCase("Fan")) {
        //     if (action.equalsIgnoreCase("ON")){
        //         fan.turnOn();
        //     } else if (action.equalsIgnoreCase("OFF")){
        //         fan.turnOff();
        //     } else if (action.equalsIgnoreCase("SPEED_UP")) {
        //         fan.increaseSpeed();
        //     } else {
        //         System.out.println("invalid option slected for Fan");
        //     }
        // }


        command.execute();
    }
}