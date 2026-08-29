public class Main {

    public static void main(String[] args) {

        Light light = new Light();
        Thermostat thermostat = new Thermostat();
        MusicPlayer musicPlayer = new MusicPlayer();

        SmartHub hub = new SmartHub();

        // Turn on light
        hub.setCommand(new TurnOnCommand(light));
        hub.pressButton();

        // Turn off light
        hub.setCommand(new TurnOffCommand(light));
        hub.pressButton();

        // Increase temperature
        hub.setCommand(new IncreaseTemperatureCommand(thermostat));
        hub.pressButton();

        // Decrease music volume
        hub.setCommand(new DecreaseVolumeCommand(musicPlayer));
        hub.pressButton();
    }
}