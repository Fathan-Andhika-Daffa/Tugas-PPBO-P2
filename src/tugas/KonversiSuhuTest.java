package tugas;
public class KonversiSuhuTest{
    public static void main(String[] args) {
        KonversiSuhu konversi1 = new KonversiSuhu(100, 0);
        System.out.println("------ Konversi Celcius ke Fahrenheit ------");
        System.out.println(konversi1.getCelcius() + " C = " + konversi1.toFahrenheit() + " F");
        KonversiSuhu konversi2 = new KonversiSuhu(45, 0);
        System.out.println(konversi2.getCelcius() + " C = " + konversi2.toFahrenheit() + " F");
        System.out.println();

        KonversiSuhu konversi3 = new KonversiSuhu(0, 212);
        System.out.println("------ Konversi Fahrenheit ke Celcius ------");
        System.out.println(konversi3.getFahrenheit() + " F = " + konversi3.toCelcius() + " C");
        KonversiSuhu konversi4 = new KonversiSuhu(0, 348);
        System.out.println(konversi4.getFahrenheit() + " F = " + konversi4.toCelcius() + " C");
    }
}
