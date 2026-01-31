import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class JobOfferFactory {
    public static JobOffer createFromString(String s) {
        //"https://www.karriere.at/jobs/5965765;X;Junior Backend Software Developer;XXXLdigital;2;2342.0;;WEB,DB"
        s = s.replace("https://www.karriere.at/jobs/", "");
        String[] parts = s.split(";");

        int id = Integer.parseInt(parts[0].strip());
        String company = parts[3].strip();
        String description = parts[2].strip();
        double payMin = Double.parseDouble(parts[5].strip());
        double payMax;
        try {
            payMax = Double.parseDouble(parts[6].strip());
        } catch (NumberFormatException e) {
            payMax = 0;
        }
        HashSet<Skill> requiredSkills = new HashSet<>();
        String[] skillsRaw = parts[7].strip().split(",");
        for (String skill : skillsRaw) {
            requiredSkills.add(Skill.valueOf(skill.strip()));
        }

        boolean isPremium = Objects.equals(parts[1], "X");

        JobOffer newJobOffer = new JobOffer(id, description, company, payMin, payMax, requiredSkills, isPremium);

        return newJobOffer;

    }
}
