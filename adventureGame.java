//2.# Choose Your Own Adventure Game
//In your HelloWorld.java file, you'll be creating a "Choose your own Adventure Game".
// You'll come up with your own story-based game for a user to play, with different outcomes based on their choices throughout the story.
//Create a program that uses the Scanner for user input, and, depending on what the user selects, you change the output of the story.
 // Use your knowledge of program control flow to create endings to your adventure story.
import java.util.Scanner; 

public class adventureGame{
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);
        String restart = "y";

        while(restart.equalsIgnoreCase("y")) {
            System.out.println("You have been transported to the year 3433. You wake up and notice you're no longer on Earth.");
            System.out.println(" Gravity feels different. It's dark outside and as you stand up, you realize you're outside.. a house? ");
            System.out.println("Select one: [a] Walk towards the house or [b] call out to the house");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("a")) {
                System.out.println("You approach the house and walk up the stairs to the front door.");
                System.out.println("You're about to knock when you suddenly notice the lights inside the house turn on.");
                System.out.println("");
                System.out.println("Select one: [a] Hide [b] Knock on the door");
                String choice2 = scanner.nextLine();

                if (choice2.equalsIgnoreCase("a")) {
                    System.out.println("The door opens slightly. Just enough for darkness to leak out. ");
                    System.out.println("And you realize something terrifying: The darkness inside the house is darker than the night outside.");
                    System.out.println("GAME OVER - You couldn't escape the darkness!");
                }
                else if (choice2.equalsIgnoreCase("b")) {
                    System.out.println("The door opens instantly. No footsteps. No sound. Just open ");
                    System.out.println("The living room looks untouched for centuries… yet the lights are warm and glowing like someone lives here.");
                    System.out.println("The TV suddenly turns on and a voice comes from it saying:");
                    System.out.println("You're late.");
                    System.out.println("You turn toward the hallway, but the hallway looks longer than the house should allow.");
                    System.out.println("At the end of it, something moves");
                    System.out.println("Not walking, not crawling, just changing position when you blink.");
                    System.out.println("Select one: [a] Walk down tha hall [b] Check the kitchen [c] Leave the house immediately");
                    String choice3 = scanner.nextLine();

                    if (choice3.equalsIgnoreCase("a")) {
                        System.out.println("Every step makes the light flicker.");
                        System.out.println("Halfway down the hall you pass a mirror, your reflection waves, you didn't.");
                        System.out.println("When you look back at it, it's normal");
                        System.out.println("At the end of the hallway is a door slightly opened. Inside is a child's room, toys neatly arranged");
                        System.out.println("You hear footsteps behind you. From the direction of the front door.");
                        System.out.println("Slow...Heavy...Not human.");
                        System.out.println("GAME OVER - The entity catches you!");
                    }
                    else if (choice3.equalsIgnoreCase("b")) {
                        System.out.println("The fridge hums loudly. Too loudly.");
                        System.out.println("It sounds like a generator trying to keep something alive.");
                        System.out.println("You open it, inside is:");
                        System.out.println("A bowl of glowing berries");
                        System.out.println("A glass jar labeled \"DO NOT WAKE IT\"");
                        System.out.println("A note that reads: \"Food for the guest.\"");
                        System.out.println("CONGRATULATIONS! You found a way to survive!");
                    }
                    else if (choice3.equalsIgnoreCase("c")) {
                        System.out.println("The porch is gone.");
                        System.out.print("The stairs are gone.");
                        System.out.println("The ground beyond the doorway drops into a black abyss.");
                        System.out.println("From behind you: \"Leaving already?\"");
                        System.out.println("GAME OVER - There's no escape!");
                    }
                    else {
                        System.out.println("Invalid choice! The entity consumes you while you hesitate!");
                    }
                    ;
                }
                else if (choice.equalsIgnoreCase("b")) {
                    System.out.println("The lights suddenly turn on, you hear screams coming from the house.");
                    System.out.println("Shadows start pouring out of the house");
                    System.out.println("You start running away from the house towards a nearby cliff");
                    System.out.println("You trip and fall to your death!");
                    System.out.println("YOU DIED!");
                }
            }
            else {
                System.out.println("Invalid answer! The shadows claimed you!");
            }
            System.out.println("\nPress [y] to restart or any other key to quit.");
            restart = scanner.nextLine();
            System.out.println("----------------------------");
        }
        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
    