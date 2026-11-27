import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Participant> participants = new ArrayList<>();
        System.out.println("Въведете броя на участниците: ");
        int n = Integer.parseInt(sc.nextLine());

        for(int i = 0; i < n; i++){
            System.out.printf("Въведете участник %d (две имена; имейл; възраст; курс): ", i+1);
            String input = sc.nextLine();

            String[] parts = input.split(";");

            if(parts.length != 4){
                System.out.println("Трябва да въведете 4 неща!");
                continue;
            }

            String name = parts[0].trim();
            String email = parts[1].trim();
            String ageStr = parts[2].trim();
            String course = parts[3].trim();

            boolean validName = name.matches("[\\p{L}]+\\s+[\\p{L}]+");
            boolean validEmail = email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
            boolean validAge = ageStr.matches("[0-9]+");

            if (!validName || !validEmail || !validAge) {
                System.out.println("Записът е невалиден!");
                continue;
            }

            int age = Integer.parseInt(ageStr);

            if(age < 15 || age > 19){
                System.out.println("Възрастта трябва да е между 15 и 19!");
                continue;
            }

            if(!course.equals("Java") && !course.equals("Python") && !course.equals("SQL")){
                System.out.println("Курсът може да е само от посочените: Java, Python, SQL");
                continue;
            }

            Participant p = new Participant(name, email, age, course);
            participants.add(p);
        }

        int totalAge = 0;
        System.out.println("Приети участници");
        for(Participant p : participants){
            p.printParticipantInfo();
            totalAge += p.getAge();
        }
        System.out.println();

        System.out.println("Брой на приетите участници: " + participants.size());
        System.out.println();

        System.out.println("Участници, записани за курс Java");
        for(Participant p : participants){
            if(p.getCourse().equals("Java")) {
                p.printParticipantInfo();
            }
        }
        System.out.println();

        double avgAge = (double)totalAge / participants.size();
        System.out.println("Средната възраст на приетите участници е: " + avgAge + "год.");
        System.out.println();

        System.out.println("Въведете име за търсене: ");
        String searchName = sc.nextLine();

        boolean found = false;
        System.out.println("Резултат от търсенето: ");
        for(Participant p : participants){
            if(p.getName().toLowerCase().contains(searchName.toLowerCase())){
                System.out.println("Има намерено съвпадение!");
                p.printParticipantInfo();
                found = true;
            }
        }
        if(!found){
            System.out.println("Няма намерени резултати!");
        }
    }
}
