import java.util.Scanner;

public class banka {

	public static void main(String[] args) {

		String islemler =
			    "1 - Bakiye Görüntüleme\n" +
			    "2 - Para Çekme\n" +
			    "3 - Para Gönderme\n" +
			    "4 - Çıkış";
		
		Scanner scanner = new Scanner(System.in);

		double bakiye1 = 9000;
		String iban1 = "TR12 2345 6789 0123 1234 567";
		String kullanici1 = "Kullanici1";
		String sifre1 = "123";

		double bakiye2 = 1400;
		String iban2 = "TR13 3456 7652 1762 8961 124";
		String kullanici2 = "Kullanici2";
		String sifre2 = "456";

		System.out.println("Hoşgeldiniz");
		System.out.println("Lütfen bilgilerinizi giriniz :");

		System.out.println("Kullanıcı Adı :");
		String kullaniciAdi = scanner.nextLine().trim();

		System.out.print("Şifre :");
		String sifre = scanner.nextLine().trim();

		if (kullaniciAdi.equals(kullanici1) && sifre.equals(sifre1)) {
			System.out.println("Kullanici1'in hesabına giriş yapıldı...");
			boolean devam = true;
			while (devam) {
				System.out.println(islemler);
				System.out.print("Lütfen bir seçim yapınız : ");
				String secim = scanner.nextLine();

				switch (secim) {
				case "1":
					System.out.println("Bakiyeniz :" + bakiye1);
					break;
				case "2":
					System.out.print("Tutar bilgisi giriniz :");
					int cekilecekTutar = scanner.nextInt();
					scanner.nextLine();
					if (bakiye1 >= cekilecekTutar) {
						bakiye1 -= cekilecekTutar;
						System.out.println("Para hesabınızdan çekildi");
						System.out.println("Kalan bakiye :" + bakiye1);
					} else {
						System.out.println("Bakiye yetersiz!");
					}
					break;
				case "3":
					System.out.println("Göndereceğiniz tutarı giriniz :");
					int yatirilacakTutar = scanner.nextInt();
					scanner.nextLine();
					if (yatirilacakTutar <= bakiye1) {
						System.out.println("İban adresini giriniz :");
						String yatirilacakIban = scanner.nextLine();
						if (yatirilacakIban.equals(iban2)) {
							System.out.println("Para Kullanici2 adlı kullanıcıya gönderildi.");
							bakiye1 -= yatirilacakTutar;
							bakiye2 += yatirilacakTutar;
							System.out.println(
									"Güncel bakiyeler : \n" + "Bakiye1 = " + bakiye1 + "\n" + "Bakiye2 = " + bakiye2);
						} else {
							System.out.println("Geçersiz IBAN!");
						}
					} else {
						System.out.println("Bakiye yetersiz!");
					}
					break;
				case "4":
					System.out.println("Çıkış yapılıyor...");
					devam = false;
					break;
				default:
					System.out.println("Geçersiz seçim!");
				}
			}

		} else if (kullaniciAdi.equals(kullanici2) && sifre.equals(sifre2)) {
			System.out.println("Kullanici2'nin hesabına giriş yapıldı...");
			boolean devam = true;
			while (devam) {
				System.out.println(islemler);
				System.out.print("Lütfen bir seçim yapınız : ");
				String secim = scanner.nextLine();

				switch (secim) {
				case "1":
					System.out.println("Bakiyeniz :" + bakiye2);
					break;
				case "2":
					System.out.print("Tutar bilgisi giriniz :");
					int cekilecekTutar = scanner.nextInt();
					scanner.nextLine();
					if (bakiye2 >= cekilecekTutar) {
						bakiye2 -= cekilecekTutar;
						System.out.println("Para hesabınızdan çekildi");
						System.out.println("Kalan bakiye :" + bakiye2);
					} else {
						System.out.println("Bakiye yetersiz!");
					}
					break;
				case "3":
					System.out.println("Göndereceğiniz tutarı giriniz :");
					int yatirilacakTutar = scanner.nextInt();
					scanner.nextLine();
					if (yatirilacakTutar <= bakiye2) {
						System.out.println("İban adresini giriniz :");
						String yatirilacakIban = scanner.nextLine();
						if (yatirilacakIban.equals(iban1)) {
							System.out.println("Para Kullanici1 adlı kullanıcıya gönderildi.");
							bakiye2 -= yatirilacakTutar;
							bakiye1 += yatirilacakTutar;
							System.out.println(
									"Güncel bakiyeler : \n" + "Bakiye1 = " + bakiye1 + "\n" + "Bakiye2 = " + bakiye2);
						} else {
							System.out.println("Geçersiz IBAN!");
						}
					} else {
						System.out.println("Bakiye yetersiz!");
					}
					break;
				case "4":
					System.out.println("Çıkış yapılıyor...");
					devam = false;
					break;
				default:
					System.out.println("Geçersiz seçim!");
				}
			}
		} else {
			System.out.println("Kullanıcı adı veya şifre yanlış!");
		}

		scanner.close();
	}
}
