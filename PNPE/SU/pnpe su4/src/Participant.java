public class Participant {
    private String name;
    private String email;
    private int age;
    private String course;

    Participant(String name, String email, int age, String course){
        this.name = name;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public void printParticipantInfo(){
        System.out.println("Име: " + name + "; Имейл: " + email + "; Възраст: " + age + "; Курс: " + course);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }
}
