//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int costPerMile = 20; // цена за милю
        int ticketPrice = 33133; // стоимость билета(ов)
        int bonus = ticketPrice / costPerMile; // количество начисленных миль/бонусов за купленный билет
        System.out.println("Вам начислено " + bonus + " бонуса(ов)");

    }
}