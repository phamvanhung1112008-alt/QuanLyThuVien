package main;

public class Main {
    public static void main(String[] args) {
        Book sach = new Book(
            "B001",
            "Lap trinh Java",
            "Nguyen Van A"
        );

        sach.hienThi();
    }

    private static class Book {

        public Book(String b001, String lap_trinh_Java, String nguyen_Van_A) {
        }

        private void hienThi() {
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    }
}
