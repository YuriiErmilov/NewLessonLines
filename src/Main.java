//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        System.out.println(" 1 task ");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = firstName + " " + middleName + " " + lastName;
        System.out.println(fullName);

        System.out.println("2 task");

        String fullNameUpperCase =  fullName.toUpperCase();
        System.out.println(fullNameUpperCase);

        System.out.println("3 task");

        String fullName2 = "Иванов Семён Семёнович";
        System.out.println(fullName2.replaceAll("ё", "е"));

    }
}