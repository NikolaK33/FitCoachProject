import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UserProfile {

    private String fullName;
    private Integer age;
    private String gender;
    private Integer heightCm;
    private Integer weightKg;
    private Goal goal;
    private ActivityLevel activityLevel;
    private ExperienceLevel experienceLevel;
    private Integer daysPerWeek;
    private Integer sessionMinutes;
    private Set<EquipmentType> equipment;
    private Set<InjuryArea> injuries;
    private List<String> preferences;
    private List<String> contraindications;

    public UserProfile(String fullName, Integer age, String gender, Integer heightCm, Integer weightKg, Goal goal, ActivityLevel activityLevel, ExperienceLevel experienceLevel, Integer daysPerWeek, Integer sessionMinutes, Set<EquipmentType> equipment, Set<InjuryArea> injuries, List<String> preferences, List<String> contraindications) {
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.goal = goal;
        this.activityLevel = activityLevel;
        this.experienceLevel = experienceLevel;
        this.daysPerWeek = daysPerWeek;
        this.sessionMinutes = sessionMinutes;
        this.equipment = equipment;
        this.injuries = injuries;
        this.preferences = preferences;
        this.contraindications = contraindications;
    }

    public UserProfile() {

    }

    //=============================================================
    //getters

    public String getFullName() {
        return fullName;
    }

    public Integer getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public Integer getHeightCm() {
        return heightCm;
    }

    public Integer getWeightKg() {
        return weightKg;
    }

    public Goal getGoal() {
        return goal;
    }

    public ActivityLevel getActivityLevel() {
        return activityLevel;
    }

    public ExperienceLevel getExperienceLevel() {
        return experienceLevel;
    }

    public Integer getDaysPerWeek() {
        return daysPerWeek;
    }

    public Integer getSessionMinutes() {
        return sessionMinutes;
    }

    public Set<EquipmentType> getEquipment() {
        return equipment;
    }

    public Set<InjuryArea> getInjuries() {
        return injuries;
    }

    public List<String> getPreferences() {
        return preferences;
    }

    public List<String> getContraindications() {
        return contraindications;
    }

    //==========================================

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("UserProfile{");
        sb.append("fullName='").append(fullName).append('\'');
        sb.append(", age=").append(age);
        sb.append(", gender='").append(gender).append('\'');
        sb.append(", heightCm=").append(heightCm);
        sb.append(", weightKg=").append(weightKg);
        sb.append(", goal=").append(goal);
        sb.append(", activityLevel=").append(activityLevel);
        sb.append(", experienceLevel=").append(experienceLevel);
        sb.append(", daysPerWeek=").append(daysPerWeek);
        sb.append(", sessionMinutes=").append(sessionMinutes);
        sb.append(", equipment=").append(equipment);
        sb.append(", injuries=").append(injuries);
        sb.append(", preferences=").append(preferences);
        sb.append(", contraindications=").append(contraindications);
        sb.append('}');
        return sb.toString();
    }

    //Setters

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setHeightCm(Integer heightCm) {
        this.heightCm = heightCm;
    }

    public void setWeightKg(Integer weightKg) {
        this.weightKg = weightKg;
    }

    public void setGoal(Goal goal) {
        this.goal = goal;
    }

    public void setActivityLevel(ActivityLevel activityLevel) {
        this.activityLevel = activityLevel;
    }

    public void setExperienceLevel(ExperienceLevel experienceLevel) {
        this.experienceLevel = experienceLevel;
    }

    public void setDaysPerWeek(Integer daysPerWeek) {
        this.daysPerWeek = daysPerWeek;
    }

    public void setSessionMinutes(Integer sessionMinutes) {
        this.sessionMinutes = sessionMinutes;
    }

    public void setEquipment(Set<EquipmentType> equipment) {
        this.equipment = equipment;
    }

    public void setInjuries(Set<InjuryArea> injuries) {
        this.injuries = injuries;
    }

    public void setPreferences(List<String> preferences) {
        this.preferences = preferences;
    }

    public void setContraindications(List<String> contraindications) {
        this.contraindications = contraindications;
    }


    //============================================

    public List<String> validate() {
        List<String> errors = new ArrayList<>();

        if (fullName == null || fullName.isBlank()) {
            errors.add("Full name is required.");
        }
        if (age == 0 || age < 13 || age > 80) {
            errors.add("Age must be between 13 and 80.");
        }
        if (heightCm == 0 || heightCm < 120 || heightCm > 230) {
            errors.add("Height must be between 120 and 230 cm.");
        }
        if (weightKg == 0 || weightKg < 35 || weightKg > 250) {
            errors.add("Weight must be between 35 and 250 kg.");
        }
        if (daysPerWeek < 1 || daysPerWeek > 7) {
            errors.add("Days per week must be between 1 and 7.");
        }
        if (sessionMinutes < 15 || sessionMinutes > 150) {
            errors.add("Session minutes must be between 15 and 150.");
        }
        if (goal == null) {
            errors.add("Goal is required.");
        }
        if (activityLevel == null) {
            errors.add("Activity level is required.");
        }
        if (experienceLevel == null) {
            errors.add("Experience level is required.");
        }

        return errors;
    }

}
