public class Device {
    public enum Logic {
        OFF,
        AUTO_ON,
        AUTO_OFF,
        ON
    }

    public enum Button {
        OFF,
        AUTO_ON,
        AUTO_OFF,
        ON
    }

    private Logic logic = Logic.OFF;
    private Button previousButton;
    private int pressCount = 0;

    public Logic getLogic() {
        return logic;
    }

    public void press(Button button) {
       
    }
}