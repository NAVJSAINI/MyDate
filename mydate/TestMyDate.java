public class TestMyDate {
    public static void main(String[] args) {
        MyDate date1 = new MyDate(); // current date
        MyDate date2 = new MyDate(34355555133101L); // specific elapsed time

        System.out.println("Date 1: " + date1.getYear() + "-" + date1.getMonth() + "-" + date1.getDay());
        System.out.println("Date 2: " + date2.getYear() + "-" + date2.getMonth() + "-" + date2.getDay());
    }
}

