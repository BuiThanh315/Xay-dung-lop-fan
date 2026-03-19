//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Fan fan1 = new Fan();
    fan1.setSpeed(Fan.FAST);
    fan1.setRadius(10);
    fan1.setColor("đỏ");
    fan1.setOn(true);

    Fan fan2 = new Fan();
    fan2.setSpeed(Fan.MEDIUM);
    fan2.setRadius(5);
    fan2.setColor("nâu");
    fan2.setOn(false);

    System.out.println("Thông tin quạt 1-" + fan1.toString());
    System.out.println("Thông tin quạt 2-" + fan2.toString());
}
