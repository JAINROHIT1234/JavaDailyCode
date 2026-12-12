package Day_6;

public class WeatherCheck {

	public static void main(String[] args) {

		int temp = Integer.parseInt(args[0]);
		int humidity = Integer.parseInt(args[1]);

		if (temp >= 0 && temp < 30 && humidity >= 0 && humidity < 30) {

			System.out.println("Cold Winters Days");

		} else if ((temp > 30 && temp < 60) && humidity > 30 && humidity < 60) {

			System.out.println("Shiny Hot Summer Day");

		} else {

			System.out.println("Normally Weather lies in these two criteria");

		}

	}

}
