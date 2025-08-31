import java.util.*;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserProfile user = new UserProfile();

        System.out.print("Full name: ");
        user.setFullName(sc.nextLine());

        System.out.print("Age: ");
        user.setAge(sc.nextInt());
        sc.nextLine(); // pojede newline

        System.out.print("Gender: ");
        user.setGender(sc.nextLine());

        System.out.print("Height (cm): ");
        user.setHeightCm(sc.nextInt());

        System.out.print("Weight (kg): ");
        user.setWeightKg(sc.nextInt());
        sc.nextLine();

        System.out.print("Days per week (1-7): ");
        user.setDaysPerWeek(sc.nextInt());

        System.out.print("Session minutes (15-150): ");
        user.setSessionMinutes(sc.nextInt());

        Goal goal = null;
        while (goal == null) {
            System.out.print("Goal (FAT_LOSS/MUSCLE_GAIN/PERFORMANCE/MAINTENANCE): ");
            try {
                goal = Goal.valueOf(sc.next().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input. Try again.");
            }
        }
        user.setGoal(goal);

        ActivityLevel activityLevel = null;
        while (activityLevel == null) {
            System.out.print("Activity Level (SEDENTARY / LIGHT / MODERATE / ACTIVE / VERY_ACTIVE): ");
            try {
                activityLevel = ActivityLevel.valueOf(sc.next().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input. Try again.");
            }
        }
        user.setActivityLevel(activityLevel);

        ExperienceLevel experienceLevel = null;
        while (experienceLevel == null) {
            System.out.print("Experience Level (BEGINNER / INTERMEDIATE / ADVANCED): ");
            try {
                experienceLevel = ExperienceLevel.valueOf(sc.next().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input. Try again.");
            }
        }
        user.setExperienceLevel(experienceLevel);

        Set<EquipmentType> equipmentSet = new HashSet<>();

        System.out.println("\nEnter your equipment (type 'stop' to finish). Options: ");
        for (EquipmentType e : EquipmentType.values()) {
            System.out.println("- " + e);
        }

        while (true) {
            System.out.print("Equipment: ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("stop")) {
                break;
            }

            if (input.isEmpty()) {
                continue;
            }

            // normalize input so "dumbbells" or "DUMBBELLS" both work
            String normalized = input.toUpperCase().replace(" ", "_");

            try {
                EquipmentType chosen = EquipmentType.valueOf(normalized);
                if (!equipmentSet.add(chosen)) {
                    System.out.println("⚠ Already added: " + chosen);
                } else {
                    System.out.println("Added: " + chosen);
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid equipment. Try again. Valid options: " + Arrays.toString(EquipmentType.values()));
            }
        }

        user.setEquipment(equipmentSet);

        sc.close();

        List<String> errors = user.validate();
        if (errors.isEmpty()) {
            System.out.println("User profile created successfully:");
            System.out.println(user);
        } else {
            System.out.println("Validation errors: " + errors);
        }

    }
}
