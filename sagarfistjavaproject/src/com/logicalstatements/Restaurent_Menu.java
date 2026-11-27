package com.logicalstatements;

import java.util.Scanner;

public class Restaurent_Menu {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";
		double total_price = 0;

		do {
			System.out.println("enter category like : veg/non-veg/starters/drinks");
			String ctag = sc.nextLine();
			switch (ctag) {

			case "veg" -> {
				String vyn = "";
				double veg_totalprice = 0;
				do {
					System.out.println("enter vegitem :");
					String vegitem = sc.nextLine();

					switch (vegitem) {

					case "pbm" -> {
						System.out.println("pbm = paneer butter masala price is - 250");
						double pbm_price = 250;
						veg_totalprice += pbm_price;
					}
					case "dal" -> {
						System.out.println("dal = dal tadka price is - 200");
						double pbm_price = 200;
						veg_totalprice += pbm_price;
					}
					case "pulao" -> {
						System.out.println("pulao = veg pulao price is - 180");
						double pulao_price = 180;
						veg_totalprice += pulao_price;
					}

					case "palak" -> {
						System.out.println("palak = palak paneer price is - 220");
						double palak_price = 220;
						veg_totalprice += palak_price;
					}

					case "chole" -> {
						System.out.println("chole = chole masala price is - 190");
						double chole_price = 190;
						veg_totalprice += chole_price;
					}

					case "kadai" -> {
						System.out.println("kadai = kadai paneer price is - 240");
						double kadai_price = 240;
						veg_totalprice += kadai_price;
					}

					case "mushroom" -> {
						System.out.println("mushroom = mushroom masala price is - 210");
						double mushroom_price = 210;
						veg_totalprice += mushroom_price;
					}

					case "mixveg" -> {
						System.out.println("mixveg = mix veg curry price is - 180");
						double mixveg_price = 180;
						veg_totalprice += mixveg_price;
					}

					case "shahi" -> {
						System.out.println("shahi = shahi paneer price is - 260");
						double shahi_price = 260;
						veg_totalprice += shahi_price;
					}

					case "Aloopulao" -> {
						System.out.println("pulao = Aloo pulao price is - 230");
						double pulao_price = 230;
						veg_totalprice += pulao_price;
					}
					default -> System.out.println("entered item not available");
					}
					System.out.println("do you want to continue with veg items enter 'y' for yes 'n' for no");
					vyn = sc.nextLine();
				}

				while (vyn.equalsIgnoreCase("y"));
				System.out.println("total veg items price =" + veg_totalprice);
				total_price += veg_totalprice;
			}
			case "non-veg" -> {
				String non_vegitem = "";
				String nyn = "";

				double non_vegitem_price = 0;

				do {
					System.out.println("enter non-veg item :");
					non_vegitem = sc.nextLine();

					switch (non_vegitem) {

					case "mdb" -> {
						System.out.println("mdb :mutton dum biryani price :500");

						double mdb_price = 500;
						non_vegitem_price += mdb_price;
					}

					case "cb" -> {
						System.out.println("cb : chicken biryani price : 250");
						double cb_price = 250;
						non_vegitem_price += cb_price;
					}

					case "mb" -> {
						System.out.println("mb : mutton biryani price : 350");
						double mb_price = 350;
						non_vegitem_price += mb_price;
					}

					case "fry" -> {
						System.out.println("fry : chicken fry price : 200");
						double fry_price = 200;
						non_vegitem_price += fry_price;
					}

					case "c65" -> {
						System.out.println("c65 : chicken 65 price : 180");
						double c65_price = 180;
						non_vegitem_price += c65_price;
					}

					case "tka" -> {
						System.out.println("tka : tandoori chicken price : 300");
						double tka_price = 300;
						non_vegitem_price += tka_price;
					}

					case "fb" -> {
						System.out.println("fb : fish biryani price : 280");
						double fb_price = 280;
						non_vegitem_price += fb_price;
					}

					case "prawn" -> {
						System.out.println("prawn : prawn fry price : 320");
						double prawn_price = 320;
						non_vegitem_price += prawn_price;
					}

					case "chilli" -> {
						System.out.println("chilli : chilli chicken price : 220");
						double chilli_price = 220;
						non_vegitem_price += chilli_price;
					}

					case "egg" -> {
						System.out.println("egg : egg biryani price : 180");
						double egg_price = 180;
						non_vegitem_price += egg_price;
					}

					case "fish" -> {
						System.out.println("fish : fish fry price : 250");
						double fish_price = 250;
						non_vegitem_price += fish_price;
					}
					default -> System.out.println("entered item is not available");
					}
					System.out.println("do you want to continue with non veg items click 'y' for yes 'n' for no");
					nyn = sc.nextLine();
				}

				while (nyn.equalsIgnoreCase("y"));
				System.out.println("total non_vegitems price :" + non_vegitem_price);
				total_price += non_vegitem_price;

			}
			case "starters" -> {
				String starters = "";
				double s_price = 0;
				String syn = "";
				do {

					System.out.println("enter starter item");
					starters = sc.nextLine();

					switch (starters) {

					case "pt" -> {
						System.out.println("pt :paneer tikka ,price: 150");
						double pt_price = 150;
						s_price += pt_price;
					}
					case "gobi" -> {
						System.out.println("gobi : gobi manchurian, price: 150");
						double gobi_price = 150;
						s_price += gobi_price;
					}

					case "fc" -> {
						System.out.println("fc : french fries, price: 120");
						double fc_price = 120;
						s_price += fc_price;
					}

					case "cc" -> {
						System.out.println("cc : crispy corn, price: 180");
						double cc_price = 180;
						s_price += cc_price;
					}

					case "vm" -> {
						System.out.println("vm : veg manchurian, price: 160");
						double vm_price = 160;
						s_price += vm_price;
					}

					case "on" -> {
						System.out.println("on : onion rings, price: 100");
						double on_price = 100;
						s_price += on_price;
					}

					case "mc" -> {
						System.out.println("mc : mushroom chilli, price: 200");
						double mc_price = 200;
						s_price += mc_price;
					}

					case "sp" -> {
						System.out.println("sp : spring rolls, price: 130");
						double sp_price = 130;
						s_price += sp_price;
					}

					case "hc" -> {
						System.out.println("hc : honey chilli potato, price: 170");
						double hc_price = 170;
						s_price += hc_price;
					}

					case "vc" -> {
						System.out.println("vc : veg cutlet, price: 100");
						double vc_price = 100;
						s_price += vc_price;
					}

					case "bp" -> {
						System.out.println("bp : baby corn pepper fry, price: 180");
						double bp_price = 180;
						s_price += bp_price;
					}
					default -> System.out.println("entered starter item is not available");
					}
					System.out.println("do you want to continue with starters press 'y' for yes 'n' for no");
					syn = sc.nextLine();

				} while (syn.equalsIgnoreCase("y"));
				System.out.println("total starters price :" + s_price);
				total_price += s_price;
			}

			case "drinks" -> {
				String dr = "";
				double dr_price = 0;
				String dyn = "";

				do {
					System.out.println("enter drinks item");
					dr = sc.nextLine();

					switch (dr) {

					case "tu" -> {
						System.out.println("tb : thumbs up , price : 50");
						double tu = 50;
						dr_price += tu;
					}
					case "coffee" -> {
						System.out.println("coffee : hot coffee, price: 40");
						double coffee = 40;
						dr_price += coffee;
					}

					case "tea" -> {
						System.out.println("tea : special tea, price: 25");
						double tea = 25;
						dr_price += tea;
					}

					case "milkshake" -> {
						System.out.println("milkshake : chocolate milkshake, price: 100");
						double milkshake = 100;
						dr_price += milkshake;
					}

					case "lassi" -> {
						System.out.println("lassi : sweet lassi, price: 60");
						double lassi = 60;
						dr_price += lassi;
					}

					case "buttermilk" -> {
						System.out.println("buttermilk : masala buttermilk, price: 30");
						double buttermilk = 30;
						dr_price += buttermilk;
					}

					case "lemonjuice" -> {
						System.out.println("lemonjuice : fresh lemon juice, price: 40");
						double lemonjuice = 40;
						dr_price += lemonjuice;
					}

					case "orangejuice" -> {
						System.out.println("orangejuice : fresh orange juice, price: 70");
						double orangejuice = 70;
						dr_price += orangejuice;
					}

					case "badammilk" -> {
						System.out.println("badammilk : badam milk, price: 60");
						double badammilk = 60;
						dr_price += badammilk;
					}

					case "jaljeera" -> {
						System.out.println("jaljeera : masala jaljeera, price: 35");
						double jaljeera = 35;
						dr_price += jaljeera;
					}

					case "coldcoffee" -> {
						System.out.println("coldcoffee : cold coffee, price: 80");
						double coldcoffee = 80;
						dr_price += coldcoffee;
					}
					default -> System.out.println("entered drink is not available");
					}
					System.out.println("do you want to continue with drinks press 'y' for yes 'n' for no");
					dyn = sc.nextLine();
				} while (dyn.equalsIgnoreCase("y"));
				System.out.println("total drinks price :" + dr_price);
				total_price += dr_price;

			}

			default -> System.out.println("category not available");

			}
			System.out.println("do you want to continue with categories enter 'y' for yes 'n' for no");
			yn = sc.nextLine();

		}

		while (yn.equalsIgnoreCase("y"));
		System.out.println("total price :" + total_price);

		System.out.println("Thankyou for ordering");
	}
}
