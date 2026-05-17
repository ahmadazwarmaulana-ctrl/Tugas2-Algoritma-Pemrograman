import java.util.Scanner;
public class Tugas2_Algotitma_Pemrograman{
	public static void main(String[] args) {
		
		
		//Membuat input objek
		Scanner input = new Scanner(System.in);
		
		//Deklarasi variabel 
		String golongan ;
		int jamLembur;
		double gajiPokok =0;
		double gajiLembur =0;
		double totalGaji;
		
		//input golongan
		System.out.print("Masukan Golongan Karyawan (A/B/C): ");
		golongan = input.nextLine();
		
		//input jam Lembur 
		System.out.print("Masukan Jumlah Jam Lembur");
		jamLembur = input.nextInt();
		
		
		//menentukan gaji pokok karyawan berdasarkan golongan 
		if (golongan.equalsIgnoreCase("A")) {
			gajiPokok = 500000;
		}
		else if (golongan.equalsIgnoreCase("B")) {
			gajiPokok = 6500000;
		}
		else if (golongan.equalsIgnoreCase("C")) {
			gajiPokok = 9500000;
		}
		else {
			System.out.print("Golongan Tidak Valid");
			return;
		}
		
		// Menghitung Gaji Lembur
		if (jamLembur == 1) {
			gajiLembur = 0.30 * gajiPokok;
		}
		else if (jamLembur == 2) {
			gajiLembur = 0.32 * gajiPokok;
		}
		else if (jamLembur == 3) {
			gajiLembur = 0.34 * gajiPokok;
		}
		else if (jamLembur == 4) {
			gajiLembur = 0.36 * gajiPokok;
		}
		else if (jamLembur >= 5) {
			gajiLembur = 0.38 * gajiPokok;
		}
		
		//menghitung total gaji
		totalGaji = gajiPokok + gajiLembur;
		
		
		//menampilkan output 
		System.out.println("\n==== HASIL PERHITUNGAN====");
		System.out.println("Gaji Pokok : Rp" + gajiPokok);
		System.out.println("Gaji Lembur : Rp" + gajiLembur);
		System.out.println("Total Gaji : Rp" + totalGaji);
		
		
		//menutup scanner 
		input.close();
		
	}
}