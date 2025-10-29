//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        //Задание 1//
        System.out.println("   ");
        System.out.println("Задание 1!");
        String firstName = "Ivan ";
        String middleName = "Ivanovich ";
        String lastName = "Ivanov ";
        String fullName = lastName + firstName + middleName;

        System.out.println("Ф.И.О сотрудника - " + fullName);

        //Задание 2//
        System.out.println("   ");
        System.out.println("Задание 2!");
        System.out.println("Ф.И.О сотрудника для заполнения отчета - " + fullName.toUpperCase());

        //Задание 3//
        System.out.println("   ");
        System.out.println("Задание 3!");
        fullName = "Иванов Семён Семёнович";
        fullName = fullName.replace('ё', 'е');
        System.out.println(fullName);


    }
}