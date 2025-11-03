public class nomor4 {
    public static void main(String[] args) {
        String[] [] Angka = {{"1","3","5"}, {"14","19","20"}, {"20","27","29"}};

        for (int x = 0; x < Angka.length; x++) {
            for (int y = 0; y < Angka[x].length; y++) {
                System.out.print(Angka[x][y] + " ");
            }
            System.out.println();
        }
    }
}