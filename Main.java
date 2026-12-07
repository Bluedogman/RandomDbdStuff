import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public class Main {
    public static void main(String args[]) {
        Scanner scannerIn = new Scanner(System.in);
        //Almighty killer perk lookup
        Map<String, String> almightyKillerPerksMap = new LinkedHashMap<>();
        almightyKillerPerksMap.put("The Trapper", "Unnerving Presence, Brutal Strength, Agitation");
        almightyKillerPerksMap.put("The Wraith", "Predator, Bloodhound, Shadowborn");
        almightyKillerPerksMap.put("The Hillbilly", "Enduring, Lightborn, Tinkerer");
        almightyKillerPerksMap.put("The Nurse", "Stridor, Thanatophobia, A Nurse's Calling");
        almightyKillerPerksMap.put("The Shape", "Save the Best for Last, Play with Your Food, Dying Light");
        almightyKillerPerksMap.put("The Hag", "Hex: The Third Seal, Hex: Ruin, Hex: Devour Hope");
        almightyKillerPerksMap.put("The Doctor", "Overwhelming Presence, Monitor & Abuse, Overcharge");
        almightyKillerPerksMap.put("The Huntress", "Beast of Prey, Territorial Imperative, Hex: Huntress Lullaby");
        almightyKillerPerksMap.put("The Cannibal", "Knock Out, Barbecue & Chilli, Franklin's Demise");
        almightyKillerPerksMap.put("The Nightmare", "Fire Up, Remember Me, Blood Warden");
        almightyKillerPerksMap.put("The Pig", "Hangman's Trick, Surveillance, Make Your Choice");
        almightyKillerPerksMap.put("The Clown", "Bamboozle, Coulrophobia, Pop Goes the Weasel");
        almightyKillerPerksMap.put("The Spirit", "Spirit Fury, Hex: Haunted Ground, Rancor");
        almightyKillerPerksMap.put("The Legion", "Discordance, Mad Grit, Iron Maiden");
        almightyKillerPerksMap.put("The Plague", "Corrupt Intervention, Infectious Fright, Dark Devotion");
        almightyKillerPerksMap.put("The Ghost Face", "I'm All Ears, Thrilling Tremors, Furtive Chase");
        almightyKillerPerksMap.put("The Demogorgon", "Surge, Cruel Limits, Mindbreaker");
        almightyKillerPerksMap.put("The Oni", "Zanshin Tactics, Blood Echo, Nemesis");
        almightyKillerPerksMap.put("The Deathslinger", "Gearhead, Dead Man's Switch, Hex: Retribution");
        almightyKillerPerksMap.put("The Executioner", "Forced Penance, Trail of Torment, Deathbound");
        almightyKillerPerksMap.put("The Blight", "Dragon's Grip, Hex: Blood Favour, Hex: Undying");
        almightyKillerPerksMap.put("The Twins", "Hoarder, Oppression, Coup de Grâce");
        almightyKillerPerksMap.put("The Trickster", "Starstruck, Hex: Crowd Control, No Way Out");
        almightyKillerPerksMap.put("The Nemesis", "Lethal Pursuer, Hysteria, Eruption");
        almightyKillerPerksMap.put("The Cenobite", "Deadlock, Hex: Plaything, Scourge Hook: Gift of Pain");
        almightyKillerPerksMap.put("The Artist", "Grim Embrace, Scourge Hook: Pain Resonance, Hex: Pentimento");
        almightyKillerPerksMap.put("The Onryō", "Scourge Hook: Floods of Rage, Call of Brine, Merciless Storm");
        almightyKillerPerksMap.put("The Dredge", "Dissolution, Darkness Revealed, Septic Touch");
        almightyKillerPerksMap.put("The Mastermind", "Superior Anatomy, Awakened Awareness, Terminus");
        almightyKillerPerksMap.put("The Knight", "Nowhere to Hide, Hex: Face the Darkness, Hubris");
        almightyKillerPerksMap.put("The Skull Merchant", "Game Afoot, THWACK!, Leverage");
        almightyKillerPerksMap.put("The Singularity", "Genetic Limits, Forced Hesitation, Machine Learning");
        almightyKillerPerksMap.put("The Xenomorph", "Rapid Brutality, Alien Instinct, Ultimate Weapon");
        almightyKillerPerksMap.put("The Good Guy", "Hex: Two Can Play, Friends 'til the End, Batteries Included");
        almightyKillerPerksMap.put("The Unknown", "Unbound, Unforeseen, Undone");
        almightyKillerPerksMap.put("The Lich", "Weave Attunement, Languid Touch, Dark Arrogance");
        almightyKillerPerksMap.put("The Dark Lord", "Hex: Wretched Fate, Human Greed, Dominance");
        almightyKillerPerksMap.put("The Houndmaster", "All-Shaking Thunder, Scourge Hook: Jagged Compass, No Quarter");
        almightyKillerPerksMap.put("The Ghoul", "Hex: Nothing But Misery, Forever Entwined, None Are Free");
        almightyKillerPerksMap.put("The Animatronic", "Help Wanted, Phantom Fear, Haywire");
        almightyKillerPerksMap.put("The Krasue", "Hex: Overture of Doom, Ravenous, Wandering Eye");
        almightyKillerPerksMap.put("The First", "Turn Back the Clock, Secret Project, Hex: Hive Mind");
        almightyKillerPerksMap.put("The Slasher", "Hex: Scared to Death, Silent Shadow, Rampage");
        almightyKillerPerksMap.put("The Judgment", "Celestial Witness, Hex: Under Your Thumb, Lay Waste");
        almightyKillerPerksMap.put("The Terrifier", "Laughingstock, Kill Spree, Funny Business");

        System.out.println("What killers do you have? If you have them already cached then enter -1\n" +
        "The format for entering killers is The Trapper,The Xenomorph,The Good Guy,...\nUse official names:");
        for(int i=0; i<5; i++){
            System.out.println(almightyKillerPerksMap.keySet().toArray(new String[0])[i]);
        }
        String killerInput = scannerIn.nextLine();
        Path ownedKillersPath = Paths.get("ownedKillers.txt");
        String[] killersList = killerInput.split(",");
        List<String> ownedKillers = new ArrayList<>();
        if(killerInput.length() == 2) {
            try {
                List<String> tempStuff = Files.readAllLines(ownedKillersPath);
                 ownedKillers.addAll(tempStuff);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            //Read in input as a List<String> and store each element to ownedKillers.txt
            StringBuilder killerStr = new StringBuilder("");
            for (String killer : killersList) {
                killerStr.append(killer+"\n");
            }
            try {
                 Files.writeString(ownedKillersPath, killerStr);   
                } catch (Exception e) {
                    e.printStackTrace();
                }
        }
        //Let user's add new killers!
        System.out.println("Do you need to add a new killer? Y/N");
        String newKiller = scannerIn.nextLine().trim().toLowerCase();
        if(newKiller.equals("y")){
            System.out.println("Please enter new killers you own in the same format as given above.");
            StringBuilder killerStr = new StringBuilder("");
            //Add what is already in ownedKillers.txt as to not override killers already cached
            try {
                killerStr.append(String.join("\n", Files.readAllLines(ownedKillersPath)));
            } catch (Exception e) {
                e.printStackTrace();
            }
            String[] killersToAdd = scannerIn.nextLine().trim().split(",");
            for (String killer : killersToAdd) {
                killerStr.append("\n" + killer);
            }
            try {
                Files.writeString(ownedKillersPath, killerStr.toString());   
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        //Ask about using general perks
        List<String> availablePerks = new ArrayList<>();
        System.out.println("Do you want to include general killer perks? Y/N");
        String includeGeneral = scannerIn.nextLine().trim().toLowerCase();
        if(includeGeneral.equals("y")) {
            try {
                //Add each line from that file into the List of available perks
                availablePerks.addAll(Files.readAllLines(Paths.get("generalKIllerPerks.txt")));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        //Load individual killer perks into memory now
        Random random = new Random();
        for(String killer : ownedKillers) {
            if(!almightyKillerPerksMap.containsKey(killer)){
                System.out.println(String.format("Error: Could not find killer '%s' in list of killers", killer));
                continue;
            }
            //The killer was found in the map for sure
            int idx = random.nextInt(3);
            availablePerks.add(
                almightyKillerPerksMap.get(killer).split(",")[idx]
            );
        }
        List<String> randomBuild = new ArrayList<>();
        for(int i=0; i<4; i++) {
            int idx = random.nextInt(availablePerks.size());
            String perkToAdd = availablePerks.get(idx);
            //Stops repeated perks being added to the build
            if(randomBuild.contains(perkToAdd)) {
                i--;
                continue;
            }
            randomBuild.add(perkToAdd);
        }
        System.out.println("Random build:" + randomBuild);
        scannerIn.close();
    }
}