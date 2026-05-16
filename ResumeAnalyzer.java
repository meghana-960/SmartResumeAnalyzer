
import java.io.*;
import java.util.*;

class ResumeAnalyzer {

    List<String> requiredSkills =
            Arrays.asList("Java", "SQL", "DSA", "Spring Boot");

    void analyzeResume(String fileName) {

        List<String> foundSkills = new ArrayList<>();

        try {
            BufferedReader br =
                    new BufferedReader(new FileReader(fileName));

            String line;

            while ((line = br.readLine()) != null) {

                for (String skill : requiredSkills) {

                    if (line.toLowerCase()
                            .contains(skill.toLowerCase())) {

                        foundSkills.add(skill);
                    }
                }
            }

            br.close();

            System.out.println("Skills Found: " + foundSkills);

            List<String> missing = new ArrayList<>(requiredSkills);
            missing.removeAll(foundSkills);

            System.out.println("Missing Skills: " + missing);

            int score =
                    (foundSkills.size() * 100) / requiredSkills.size();

            System.out.println("Resume Score: " + score + "/100");

            if (score >= 75)
                System.out.println("Suggested Role: Java Developer");
            else
                System.out.println("Suggested Role: Trainee");

        } catch (Exception e) {
            System.out.println("File Error");
        }
    }
}
