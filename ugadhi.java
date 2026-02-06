/*
 Simple Ugadi facts program for Andhra Pradesh.
 Compile: javac ugadhi.java
 Run: java ugadhi

 This prints fun facts, traditional recipes, cultural significance,
 and a small interactive menu for users to explore Ugadi information.
*/

import java.util.*;

public class ugadhi {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Happy Ugadi! Welcome to Ugadi Facts (Andhra Pradesh)");
		while (true) {
			System.out.println();
			System.out.println("Menu:");
			System.out.println("1. Fun Facts");
			System.out.println("2. Traditional Recipes");
			System.out.println("3. Cultural Significance");
			System.out.println("4. Greeting Message");
			System.out.println("5. Random Fact");
			System.out.println("6. Exit");
			System.out.print("Choose an option: ");
			String choice = sc.nextLine().trim();
			switch (choice) {
				case "1":
					printFacts();
					break;
				case "2":
					printRecipes();
					break;
				case "3":
					printSignificance();
					break;
				case "4":
					printGreeting();
					break;
				case "5":
					printRandomFact();
					break;
				case "6":
					System.out.println("Goodbye. Happy Ugadi!");
					return;
				default:
					System.out.println("Invalid option. Please enter 1-6.");
			}
		}
	}

	static void printFacts() {
		String[] facts = {
				"Ugadi marks the Telugu New Year and usually falls in March/April.",
				"Name 'Ugadi' comes from Sanskrit 'Yuga-Aadi' meaning 'the beginning of a new age'.",
				"People prepare 'Ugadi Pachadi' — a chutney combining six tastes symbolizing life.",
				"Astrologers prepare the yearly almanac 'Panchangam' and predict fortunes for the year.",
				"It is widely celebrated in Andhra Pradesh with cultural programs and family gatherings.",
				"Traditional rituals include oil bath, new clothes, house cleaning, and temple visits."
		};
		System.out.println();
		System.out.println("Fun Facts about Ugadi:");
		for (String f : facts) {
			System.out.println("- " + f);
		}
	}

	static void printRecipes() {
		System.out.println();
		System.out.println("Traditional Ugadi Recipes:");
		System.out.println("- Ugadi Pachadi: raw mango, neem flowers, jaggery, tamarind, salt, and chili.");
		System.out.println("- Pulihora (tamarind rice) and Bobbatlu (sweet flatbread) are festive staples.");
		System.out.println("- Lentil and vegetable dishes often accompany the festival meal.");
	}

	static void printSignificance() {
		System.out.println();
		System.out.println("Cultural Significance:");
		System.out.println("- Symbolizes renewal, hope, and the cycle of life.");
		System.out.println("- Families visit temples, perform pujas, and exchange wishes.");
		System.out.println("- New farming season often begins; farmers pray for a good harvest.");
	}

	static void printGreeting() {
		System.out.println();
		System.out.println("Greeting:");
		System.out.println("Ugadi Subhakankshalu! (Wishing you a happy and prosperous New Year)");
	}

	static void printRandomFact() {
		String[] facts = {
				"Ugadi Pachadi represents six emotions of life: sweet, sour, bitter, tangy, salty, and astringent.",
				"The festival aligns with the first day of the Chaitra month in the Hindu lunisolar calendar.",
				"Golden mangoes and neem flowers are short-lived but their combination teaches balance.",
				"In many households, new account books are opened on Ugadi for businesses."
		};
		Random r = new Random();
		System.out.println();
		System.out.println("Random Ugadi Fact: " + facts[r.nextInt(facts.length)]);
	}
}
