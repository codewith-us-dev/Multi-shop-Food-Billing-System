import java.util.Scanner;

public class Kora {
	static final  Scanner sc = new Scanner(System.in);
    static void Shop_1(){
        System.out.println("            🍟  THE CHAT BOX 🍟           ");
        System.out.println();
        System.out.println("================= CHATS 🍟 ===============");
        System.out.println("1. Panipuri                         Rs.50 ");
        System.out.println("2. Dahi puri                        Rs.50 ");
        System.out.println("3. Masala puri                      Rs.50 ");
        System.out.println("4. Sev puri                         Rs.50 ");
        System.out.println("5. Bhel puri                        Rs.50 ");
        System.out.println("6. Samosa chaat                     Rs.60 ");
        System.out.println("7. Samosa ragada                    Rs.60 ");
        System.out.println();
        System.out.println("================ PAV BHAJI 🥖 ============");
        System.out.println("8. Pav bhaji                        Rs.70 ");
        System.out.println("9. Mushroo, pav bhaji               Rs.80 ");
        System.out.println("10.Paneer pav bhaji                 Rs.80 ");
        System.out.println("11.Cheese pav bhaji                 Rs.80 ");
        System.out.println();
        System.out.println("================ SANDWICH 🥪 =============");
        System.out.println("12. Veg sandwich                    Rs.50 ");
        System.out.println("13. Veg grilled sandwich            Rs.60 ");
        System.out.println("14. Jam grilled                     Rs.40 ");
        System.out.println("15. Toast Butter                    Rs.30 ");
        System.out.println("16. Bread Butter                    Rs.25 ");
        System.out.println("17. Cheese sandwich                 Rs.60 ");
        
        String[] items = {
        		"Panipuri", "Dahi puri", "Masala puri", "Sev puri", "Bhel puri", "Samosa chaat", 
        		"Samosa ragada", "Pav bhaji", "Mushroom pav bhaji", "Paneer pav bhaji", "Cheese pav bhaji", 
        		"Veg sandwich", "Veg grilled sandwich", "Jam grilled", "Toast Butter", "Bread Butter", "Cheese sandwich"};
        
        int[] price = {
        		50, 50, 50, 50 ,50 ,60, 60, 70, 80, 80, 80, 50, 60, 40, 30, 25, 60
        };
        generate_bill(items, price, items.length);
    }

    static void Shop_2(){
        System.out.println("       🍵 HYDERABADI IRANI CHAI 🍵        ");
        System.out.println("============== BEVERAGES ☕ ==============");
        System.out.println("1. Hyderabadi Irani Chai            Rs. 15");
        System.out.println("2. Lemon tea                        Rs. 20");
        System.out.println("3. Black Currant Lemon Tea          Rs. 20");
        System.out.println("4. Butterscotch Lemon Tea           Rs. 20");
        System.out.println("5. Green Apple Lemon Tea            Rs. 20");
        System.out.println("6. Orange Lemon Tea                 Rs. 20");
        System.out.println("7. Kiwi Lemon Tea                   Rs. 20");
        System.out.println("8. Strawberry Lemon Tea             Rs. 20");
        System.out.println("9. Litchi Lemon Tea                 Rs. 20");
        System.out.println("10.Badam Milk                       Rs. 20");
        System.out.println("11.Badam Tea                        Rs. 20");
        System.out.println("12.Chocolate Coffee                 Rs. 20");
        System.out.println("13.Caramel Coffee                   Rs. 20");
        System.out.println();
        System.out.println("================ SNACKS 🥨 ===============");
        System.out.println("14.Mirchi Cut Bajji                 Rs. 25");
        System.out.println("15.Mirchi Masala Bajji              Rs. 25");
        System.out.println("16.Gobi Pakoda                      Rs. 25");
        System.out.println("17.Aloo Chop                        Rs. 25");
        System.out.println("18.Punugulu                         Rs. 25");
        System.out.println("19.Paniyaram                        Rs. 25");
        System.out.println("20.Indian Masala Churumuri          Rs. 25");
        System.out.println("21.Onion Samosa                     Rs. 25");
        System.out.println("22.Paneer Samosa                    Rs. 25");
        System.out.println("23.Aloo Samosa                      Rs. 25");
        System.out.println();
        
        String[] items = {
        		"Hyderabadi Irani Chai", "Lemon tea", "Black Currant Lemon Tea", "Butterscotch Lemon Tea",
        		"Green Apple Lemon Tea", "Orange Lemon Tea", "Kiwi Lemon Tea", "Strawberry Lemon Tea", 
        		"Litchi Lemon Tea", "Badam Milk", "Badam Tea", "Chocolate Coffee", "Caramel Coffee", 
        		"Mirchi Cut Bajji", "Mirchi Masala Bajji", "Gobi Pakoda", "Aloo Chop","Punugulu", 
        		"Paniyaram ", "Indian Masala Churumuri", "Onion Samosa", "Paneer Samosa", "Aloo Samosa" 
        };
        
        int[] price = {
        		15, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25 
        };
        generate_bill(items, price, items.length);
    }

    static void Shop_3(){
        System.out.println("                🥖 MILANO 🌯               ");
        System.out.println();
        System.out.println("=============== STARTERS 🍞 ===============");
        System.out.println("1. Garlic Bread                     Rs. 80 ");
        System.out.println("2. Garlic Bread with Cheese         Rs. 100");
        System.out.println("3. Cheese Chilli Toast              Rs. 110");
        System.out.println();
        System.out.println("================= FRIES 🍟 ================");
        System.out.println("4. French Fries                     Rs. 80 ");
        System.out.println("5. Masala Fries                     Rs. 90 ");
        System.out.println("6. Chilli Cheese Fries              Rs. 120");
        System.out.println("7. Chicken Cheese Fries             Rs. 160");
        System.out.println("8. Chilli Garlic Potato Pops        Rs. 110");
        System.out.println();
        System.out.println("================= SALADS 🥗 ===============");
        System.out.println("9. Sizzling Salad - Veg             Rs. 160");
        System.out.println("10.Barbeque Chicken Salad           Rs. 170");
        System.out.println();
        System.out.println("================ SANDWICHES 🥪 ============");
        System.out.println("11. Veg club S/w                    Rs. 100");
        System.out.println("12. Vegetables Cheese Grill S/w     Rs. 120");
        System.out.println("13. Chicken Mayo S/w                Rs. 120");
        System.out.println();
        System.out.println("================= DESSERTS 🍮 ==============");
        System.out.println("14. Choco Brownie                   Rs. 90 ");
        System.out.println("15. Sizzling Brownie                Rs. 150");
        System.out.println("16. Death By Brownie                Rs. 160");
        System.out.println("17. Hot Chocolate Fudge             Rs. 150");
     
        String[] items = {
        		" Garlic Bread ", "Garlic Bread with Cheese", "Cheese Chilli Toast", "French Fries ", "Masala Fries", "Chilli Cheese Fries",
        		"Chicken Cheese Fries ", "Chilli Garlic Potato Pops", "Sizzling Salad - Veg", "Barbeque Chicken Salad", "Veg club S/w ",
        		"Vegetables Cheese Grill S/w", "Chicken Mayo S/w", "Choco Brownie", "Sizzling Brownie", "Death By Brownie ", "Hot Chocolate Fudge "
        };
        
        int[] price = {
        	80, 100, 120, 80, 90, 120, 160, 110, 160, 170, 100, 120, 120, 90, 150, 160, 150
        };
        generate_bill(items, price, items.length);
    }
    static void Shop_4(){
        System.out.println("               🥐 TIBET MOMO 🥐             ");
        System.out.println();
        System.out.println("======== STREAMED AND FRIED MOMO 🥐 ========");
        System.out.println("1. Original Tibet Veg Momos          Rs. 115");
        System.out.println("2. Cheese Corn Momos                 Rs. 145");
        System.out.println("3. Signature Paneer Momos            Rs. 145");
        System.out.println("4. Chicken Schezwan Momos            Rs. 159");
        System.out.println("5. Cheesy Chicken Momos              Rs. 159");
        System.out.println();
        System.out.println("================ MO BURGERS 🍔 ==============");
        System.out.println("6. Signature Paneer Mo Burger        Rs. 149");
        System.out.println("7. Chicken Mo Burger                 Rs. 149");
        System.out.println();
        System.out.println("================= MO ROLLS 🌯 ==============");
        System.out.println("8. Veg Mo Roll                       Rs. 159");
        System.out.println("9. Corny Mo Roll                     Rs. 189");
        System.out.println("10.Jango Chicken Mo Roll             Rs. 209");
        System.out.println();
        System.out.println("================== MOJITOS 🍸 ==============");
        System.out.println("11.Blue Island Mojito                Rs. 99 ");
        System.out.println("12.Virgin Mojito                     Rs. 99 ");
        System.out.println("13.Strawberry Love Mojito            Rs. 99 ");
        System.out.println("14.Litchi Freshers Mojito            Rs. 99 ");
        System.out.println();
        System.out.println("=================== SHAKES 🥤 ==============");
        System.out.println("15.Oreo Shake                        Rs. 129");
        System.out.println("16.Kitkat Shake                      Rs. 129");
        System.out.println("17.Cold Milo Magic Shake             Rs. 129");
        System.out.println();
        System.out.println("============ CHOCOLATE MOMOS 🍫 ============");
        System.out.println("18.Chocolate Fried Momo              Rs. 60 ");
        System.out.println();
        
        String[] items = {
        	"Original Tibet Veg Momos", "Cheese Corn Momos", "Signature Paneer Momos", "Chicken Schezwan Momos", "Cheesy Chicken Momos", "Signature Paneer Mo Burger",
        	"Chicken Mo Burger", "Veg Mo Roll", "Corny Mo Roll ", "Jango Chicken Mo Roll ", "Blue Island Mojito ", "Virgin Mojito", "Strawberry Love Mojito ",
        	"Litchi Freshers Mojito ", "Oreo Shake", ".Kitkat Shake", "Cold Milo Magic Shake", "Chocolate Fried Momo" 
        };
        
        int[] price = {
        	115, 145, 145, 159, 159, 149, 149, 159, 189, 209, 99, 99, 99, 99, 129, 129, 129, 60
        };
        generate_bill(items, price, items.length);
    }
    static void Shop_5(){
    	System.out.println("            🧀 THE CHEESE CAFE 🧀           ");
    	System.out.println("================== PIZZA 🍕 ================");
    	System.out.println("1. Spicy Indian Pizza                Rs. 379");
    	System.out.println("2. Veg Supreme Pizza                 Rs. 379");
    	System.out.println("3. Spicy Paneer Pizza                Rs. 409");
    	System.out.println("4. Spinach Mushroom Cheese Pizza     Rs. 439");
    	System.out.println("5. Golden Corn Pizza                 Rs. 299");
    	System.out.println();
    	System.out.println("================== PASTA 🍝 ================");
    	System.out.println("6. Baked Three Cheese Pasta          Rs. 409");
    	System.out.println("7. Alfredo Pasta                     Rs. 329");
    	System.out.println("8. Exotic Veggies Lasagna            Rs. 409");
    	System.out.println();
    	System.out.println("=============== MAIN COURSE 🥘 =============");
    	System.out.println("9. Paneer Butter Masala              Rs. 309");
    	System.out.println("10.Paneer Tikka Masala               Rs. 269");
    	System.out.println("11.Channa Masala                     Rs. 249");
    	System.out.println();
    	System.out.println("============== INDIAN BREAD 🥖 =============");
    	System.out.println("12.Tandoori Roti                     Rs. 35 ");
    	System.out.println("13.Butter Tandoori Roti              Rs. 40 ");
    	System.out.println("14.Butter Naan                       Rs. 69 ");
    	System.out.println("15.Butter Garlic Naan                Rs. 79 ");
    	System.out.println();
    	System.out.println("================ SNACKS 🥨 =================");
    	System.out.println("16.French Fries                      Rs. 149");
    	System.out.println("17.Over Roasted Garlic Bread         Rs. 149");
    	System.out.println("18.Classic Salted French Fries       Rs. 179");
    	System.out.println("19.Peri Peri French Fries            Rs. 199");
        System.out.println("20.Masala French Fries               Rs. 199");
        System.out.println();
        
        String[] items = {
        		"Spicy Indian Pizza", "Veg Supreme Pizza",  "Spicy Paneer Pizza ",  "Spinach Mushroom Cheese Pizza", "Golden Corn Pizza",
        		"Baked Three Cheese Pasta ", "Alfredo Pasta", " Exotic Veggies Lasagna", "Paneer Butter Masala", "Paneer Tikka Masala", "Channa Masala ",
        		"Tandoori Roti", "Butter Tandoori Roti ", "Butter Naan", "Butter Garlic Naan", "French Fries", "Over Roasted Garlic Bread ",
        		"Classic Salted French Fries", "Peri Peri French Fries", "Masala French Fries "        		
        };
        
        int[] price = {
        	379, 379, 409, 439, 299, 409, 329, 409, 309, 269, 249, 35, 40, 69, 79, 149, 149, 179, 199, 199	
        };
        generate_bill(items, price, items.length);
}
    static void generate_bill(String[] items, int[] price, int count) {    	 
    	 int[] qty = new int[count];
    	 int total = 0;
    	 
    	 System.out.println("Enter item number to order (press 0 to finish)");
    	
    	 while(true) {
    		 System.out.print("Order your dish using number: ");
    		 int itemNo = sc.nextInt();
    		 
    		 if(itemNo == 0)
    			 break;
    		 
    		 if(itemNo < 1 || itemNo > count) {
    			 System.out.println("Invalid item number! Try again.");
    			 continue;
    		 }
    		 System.out.print("Enter quantity: ");
    		 int quantity = sc.nextInt();
    		 
    		 if (quantity <= 0) {
    			 System.out.println("Quantity must be positive! ");
    			 continue;
    		 }
    		 
    		 qty[itemNo-1] += quantity;
    		 }
    	 System.out.println("=================== BILL RECEIPT 🗒️ ==================");
    	 System.out.println("------------------------------------------------------");
    	 System.out.println("Item Name\tQuantity\tPrice\tTotal");
   		 System.out.println("------------------------------------------------------");
   		 for(int i =0; i<count; i++) {
   			 if(qty[i]>0) {
   				 int lineTotal = qty[i]*price[i];
    			 total += lineTotal;
    			 System.out.println(items[i]+"\t"+qty[i]+"\t"+price[i]+"\t"+total);
    		 }
   		 }
    		 
   		 if(total==0) {
   			 System.out.println("No items Ordered");
   		 }else {
   			 double gst = total*0.05;
    		 double grandtotal = total+gst;		 
    		 System.out.println("-----------------------------------------------------");
    		 System.out.println("Subtotal: Rs. "+total);
   			 System.out.println("GST (5%): Rs. "+gst);
   			 System.out.println("Grand Total: Rs. "+ grandtotal);
    	 }
    	System.out.println("======================================================");
    	System.out.println("             ♥️ THANK YOU! VISIT AGAIN ♥️               ");
    		 
    	 
    }
    public static void main(String[] args) {
        
       
        int shop = 0;
        do {
        	System.out.println();
        	System.out.println("------------------------------------------------------");
        	System.out.println("           😋🍽️ WELCOME TO KORA STREET 😁🍽️            ");
        	System.out.println("------------------------------------------------------");
        	System.out.println();
        	System.out.println("1. THE CHAT BOX 🍟 ");
        	System.out.println("2. HYDERABADI IRANI CHAI 🍵 ");
        	System.out.println("3. MILANO 🌯");
        	System.out.println("4. TIBET MOMO 🥐");
        	System.out.println("5. THE CHEESE CAFE 🧀 ");
        	System.out.println("0. Exit!");
        	System.out.println("Pick a shop which u want?");
        	shop = sc.nextInt();
        	
        	switch(shop) {
        	case 1 -> Shop_1();
        	case 2 -> Shop_2();
        	case 3 -> Shop_3();
        	case 4 -> Shop_4();
        	case 5 -> Shop_5();
        	case 0 -> System.out.println("Thanks for Visiting.... 👋");
        	default -> System.out.println("Pick the Shop which is listed above! ");
        	
        	}   	
        	
        }while(shop!=0);
        
        


    }   
}

