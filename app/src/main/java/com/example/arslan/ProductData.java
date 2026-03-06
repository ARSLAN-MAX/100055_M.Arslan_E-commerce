package com.example.arslan;

import java.util.ArrayList;
import java.util.List;

public class ProductData {
    public static List<Product> getExtraProducts() {
        List<Product> list = new ArrayList<>();

        // Tech & Electronics
        list.add(createProduct(1001, "Smartphone", 699.99, "Latest flagship model with 5G.", "Tech", "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500"));
        list.add(createProduct(1002, "Laptop", 1200.00, "High performance for work and play.", "Tech", "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=500"));
        list.add(createProduct(1003, "Desktop Computer", 1500.00, "Powerful workstation.", "Tech", "https://images.unsplash.com/photo-1547082299-de196ea013d6?w=500"));
        list.add(createProduct(1004, "Tablet", 450.00, "Perfect for creativity on the go.", "Tech", "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=500"));
        list.add(createProduct(1005, "Smart Watch", 199.00, "Track your fitness and health.", "Tech", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500"));
        list.add(createProduct(1006, "Bluetooth Headphones", 89.99, "Over-ear comfort.", "Tech", "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500"));
        list.add(createProduct(1007, "Wireless Earbuds", 120.00, "Truly wireless experience.", "Tech", "https://images.unsplash.com/photo-1590658268037-6bf12165a8df?w=500"));
        list.add(createProduct(1008, "Power Bank", 25.00, "Charge your devices anywhere.", "Tech", "https://images.unsplash.com/photo-1609091839311-d536801ff1ad?w=500"));
        list.add(createProduct(1009, "Charging Cable", 10.00, "Fast charging support.", "Tech", "https://images.unsplash.com/photo-1583863788434-e58a36330cf0?w=500"));
        list.add(createProduct(1010, "USB Flash Drive", 15.00, "Portable data storage.", "Tech", "https://images.unsplash.com/photo-1585338107529-13afc5f02586?w=500"));
        list.add(createProduct(1011, "External Hard Drive", 80.00, "1TB backup storage.", "Tech", "https://images.unsplash.com/photo-1531492746076-1a1bd9db200c?w=500"));
        list.add(createProduct(1012, "Computer Mouse", 30.00, "Ergonomic wireless mouse.", "Tech", "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=500"));
        list.add(createProduct(1013, "Keyboard", 50.00, "Mechanical typing experience.", "Tech", "https://images.unsplash.com/photo-1511467687858-23d96c32e4ae?w=500"));
        list.add(createProduct(1014, "Monitor", 250.00, "4K resolution display.", "Tech", "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=500"));
        list.add(createProduct(1015, "Printer", 150.00, "Wireless color printing.", "Tech", "https://images.unsplash.com/photo-1612815154858-60aa4c59eaa6?w=500"));
        list.add(createProduct(1016, "Scanner", 120.00, "High-res document scanning.", "Tech", "https://images.unsplash.com/photo-1593642634367-d91a135587b5?w=500"));
        list.add(createProduct(1017, "Webcam", 60.00, "HD video for meetings.", "Tech", "https://images.unsplash.com/photo-1585338107529-13afc5f02586?w=500"));
        list.add(createProduct(1018, "Router", 90.00, "High-speed Wi-Fi 6.", "Tech", "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=500"));
        list.add(createProduct(1019, "Wi-Fi Extender", 40.00, "Eliminate dead zones.", "Tech", "https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=500"));
        list.add(createProduct(1020, "Smart TV", 800.00, "Large OLED smart screen.", "Tech", "https://images.unsplash.com/photo-1593359677879-a4bb92f829d1?w=500"));

        // Home & Furniture
        list.add(createProduct(2001, "Sofa", 500.00, "Comfortable 3-seater.", "Home", "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=500"));
        list.add(createProduct(2002, "Sofa Cover", 30.00, "Washable protection.", "Home", "https://images.unsplash.com/photo-1586023492125-27b2c045efd7?w=500"));
        list.add(createProduct(2003, "Dining Table", 350.00, "Wooden 6-seater.", "Home", "https://images.unsplash.com/photo-1577140917170-285929fb55b7?w=500"));
        list.add(createProduct(2004, "Chair", 45.00, "Modern design chair.", "Home", "https://images.unsplash.com/photo-1503602642458-232111445657?w=500"));
        list.add(createProduct(2005, "Office Chair", 120.00, "Ergonomic workspace.", "Home", "https://images.unsplash.com/photo-1505797149-43b00fe9ee2c?w=500"));
        list.add(createProduct(2006, "Bed", 600.00, "King size wooden bed.", "Home", "https://images.unsplash.com/photo-1505693419173-42b925886275?w=500"));
        list.add(createProduct(2007, "Mattress", 300.00, "Memory foam comfort.", "Home", "https://images.unsplash.com/photo-1505693314120-0d443867891c?w=500"));
        list.add(createProduct(2008, "Pillow", 20.00, "Soft sleeping pillow.", "Home", "https://images.unsplash.com/photo-1520006403909-838d6b92c22e?w=500"));
        list.add(createProduct(2009, "Bedsheet", 25.00, "Cotton double bedsheet.", "Home", "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=500"));
        list.add(createProduct(2010, "Curtain", 40.00, "Blackout window curtains.", "Home", "https://images.unsplash.com/photo-1513519245088-0e12902e5a38?w=500"));
        list.add(createProduct(2011, "Carpet", 150.00, "Large decorative rug.", "Home", "https://images.unsplash.com/photo-1534889156217-d3c8ef4caac2?w=500"));
        list.add(createProduct(2012, "Floor Mat", 15.00, "Non-slip door mat.", "Home", "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=500"));
        list.add(createProduct(2013, "Wall Clock", 25.00, "Modern analog clock.", "Home", "https://images.unsplash.com/photo-1563861826100-9cb868fdbe1c?w=500"));
        list.add(createProduct(2014, "Table Lamp", 35.00, "Bedside reading lamp.", "Home", "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=500"));
        list.add(createProduct(2015, "Study Table", 110.00, "Compact desk for students.", "Home", "https://images.unsplash.com/photo-1518455027359-f3f8164ba6bd?w=500"));

        // Kitchen & Appliances
        list.add(createProduct(3001, "Refrigerator", 900.00, "Double door cooling.", "Kitchen", "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=500"));
        list.add(createProduct(3002, "Washing Machine", 450.00, "Fully automatic front load.", "Kitchen", "https://images.unsplash.com/photo-1582735689369-4fe89db7114c?w=500"));
        list.add(createProduct(3003, "Microwave Oven", 150.00, "Heating and baking.", "Kitchen", "https://images.unsplash.com/photo-1574362848149-11496d93a7c7?w=500"));
        list.add(createProduct(3004, "Electric Kettle", 30.00, "Fast boiling for tea/coffee.", "Kitchen", "https://images.unsplash.com/photo-1594212699903-ec8a3eca50f5?w=500"));
        list.add(createProduct(3005, "Blender", 50.00, "Perfect for smoothies.", "Kitchen", "https://images.unsplash.com/photo-1570275239925-4af0aa93a0dc?w=500"));
        list.add(createProduct(3006, "Juicer", 65.00, "Fresh fruit extraction.", "Kitchen", "https://images.unsplash.com/photo-1610970882799-64a36968bc1a?w=500"));
        list.add(createProduct(3007, "Gas Stove", 120.00, "3-burner glass top.", "Kitchen", "https://images.unsplash.com/photo-1523413363574-c30aa1c2a516?w=500"));
        list.add(createProduct(3008, "Rice Cooker", 45.00, "Automatic keeping warm.", "Kitchen", "https://images.unsplash.com/photo-1544233726-9f1d2b27be8b?w=500"));
        list.add(createProduct(3009, "Pressure Cooker", 40.00, "Fast steam cooking.", "Kitchen", "https://images.unsplash.com/photo-1584269600464-37b1b58a9fe7?w=500"));
        list.add(createProduct(3010, "Frying Pan", 25.00, "Non-stick coating.", "Kitchen", "https://images.unsplash.com/photo-1584990344616-3b9427ae5a1b?w=500"));
        list.add(createProduct(3011, "Cooking Pot", 35.00, "Stainless steel with lid.", "Kitchen", "https://images.unsplash.com/photo-1590794056226-79ef3a8147e1?w=500"));
        list.add(createProduct(3012, "Knife Set", 45.00, "Professional 6-piece set.", "Kitchen", "https://images.unsplash.com/photo-1593618998160-e34014e67546?w=500"));
        list.add(createProduct(3013, "Dinner Set", 80.00, "Ceramic luxury set.", "Kitchen", "https://images.unsplash.com/photo-1516824467205-aff656675e74?w=500"));
        list.add(createProduct(3014, "Water Bottle", 12.00, "Insulated steel bottle.", "Kitchen", "https://images.unsplash.com/photo-1602143303493-014faf70859b?w=500"));
        list.add(createProduct(3015, "Lunch Box", 15.00, "BPA-free storage.", "Kitchen", "https://images.unsplash.com/photo-1539032403651-6ca7a01f0039?w=500"));

        // Fitness & Sports
        list.add(createProduct(4001, "Dumbbell", 40.00, "Pair of 5kg weights.", "Fitness", "https://images.unsplash.com/photo-1583454110551-21f2fa2ec617?w=500"));
        list.add(createProduct(4002, "Barbell", 150.00, "Olympics standard bar.", "Fitness", "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=500"));
        list.add(createProduct(4003, "Treadmill", 700.00, "Folding electric treadmill.", "Fitness", "https://images.unsplash.com/photo-1540497077202-7c8a3999166f?w=500"));
        list.add(createProduct(4004, "Exercise Bike", 250.00, "Indoor stationary bike.", "Fitness", "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=500"));
        list.add(createProduct(4005, "Yoga Mat", 20.00, "Extra thick non-slip.", "Fitness", "https://images.unsplash.com/photo-1592432676556-381ad46ae6e2?w=500"));
        list.add(createProduct(4006, "Resistance Bands", 15.00, "Set of 5 power bands.", "Fitness", "https://images.unsplash.com/photo-1598289431512-b97b0917a63e?w=500"));
        list.add(createProduct(4007, "Skipping Rope", 8.00, "Adjustable speed rope.", "Fitness", "https://images.unsplash.com/photo-1519034455394-582555bd1d10?w=500"));
        list.add(createProduct(4008, "Pull-Up Bar", 30.00, "Adjustable width bar.", "Fitness", "https://images.unsplash.com/photo-1590239068531-291175503b40?w=500"));
        list.add(createProduct(4009, "Gym Gloves", 12.00, "Breathable lifting protection.", "Fitness", "https://images.unsplash.com/photo-1581009146145-b5ef050c2e1e?w=500"));
        list.add(createProduct(4010, "Fitness Tracker", 60.00, "Steps and heart rate monitor.", "Fitness", "https://images.unsplash.com/photo-1510017803434-a899398421b3?w=500"));

        // Fashion & Accessories
        list.add(createProduct(5001, "T-Shirt", 15.00, "100% Cotton casual tee.", "Fashion", "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=500"));
        list.add(createProduct(5002, "Shirt", 30.00, "Formal button-down shirt.", "Fashion", "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=500"));
        list.add(createProduct(5003, "Jeans", 45.00, "Slim fit blue denim.", "Fashion", "https://images.unsplash.com/photo-1542272604-787c3835535d?w=500"));
        list.add(createProduct(5004, "Jacket", 80.00, "Stylish winter jacket.", "Fashion", "https://images.unsplash.com/photo-1551028711-0305df2f9fb3?w=500"));
        list.add(createProduct(5005, "Sweater", 40.00, "Warm wool knit.", "Fashion", "https://images.unsplash.com/photo-1516762689617-e1cffcef479d?w=500"));
        list.add(createProduct(5006, "Shoes", 60.00, "Leather formal shoes.", "Fashion", "https://images.unsplash.com/photo-1549298916-b41d501d3772?w=500"));
        list.add(createProduct(5007, "Sneakers", 70.00, "Trendy urban sneakers.", "Fashion", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500"));
        list.add(createProduct(5008, "Sandals", 25.00, "Comfortable summer wear.", "Fashion", "https://images.unsplash.com/photo-1562273103-91d7416df411?w=500"));
        list.add(createProduct(5009, "Slippers", 15.00, "Soft indoor slippers.", "Fashion", "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=500"));
        list.add(createProduct(5010, "Belt", 20.00, "Genuine leather belt.", "Fashion", "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500"));
        list.add(createProduct(5011, "Wallet", 25.00, "Classic bifold wallet.", "Fashion", "https://images.unsplash.com/photo-1627123424574-724758594e93?w=500"));
        list.add(createProduct(5012, "Handbag", 120.00, "Women luxury handbag.", "Fashion", "https://images.unsplash.com/photo-1584917865442-de89df76afd3?w=500"));
        list.add(createProduct(5013, "Backpack", 50.00, "Waterproof laptop bag.", "Fashion", "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500"));
        list.add(createProduct(5014, "Cap", 12.00, "Sporty baseball cap.", "Fashion", "https://images.unsplash.com/photo-1588850561407-ed78c282e89b?w=500"));
        list.add(createProduct(5015, "Sunglasses", 35.00, "Polarized UV protection.", "Fashion", "https://images.unsplash.com/photo-1511499767390-a73359580ae1?w=500"));

        // Beauty & Care
        list.add(createProduct(6001, "Face Wash", 10.00, "Deep cleaning formula.", "Beauty", "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=500"));
        list.add(createProduct(6002, "Moisturizer", 15.00, "24h skin hydration.", "Beauty", "https://images.unsplash.com/photo-1570172619644-dfd03ed5d881?w=500"));
        list.add(createProduct(6003, "Sunscreen", 18.00, "SPF 50+ protection.", "Beauty", "https://images.unsplash.com/photo-1556228578-8c89e6afe897?w=500"));
        list.add(createProduct(6004, "Shampoo", 12.00, "Anti-dandruff hair care.", "Beauty", "https://images.unsplash.com/photo-1585232351009-aa87416fca90?w=500"));
        list.add(createProduct(6005, "Conditioner", 12.00, "Silk smooth hair finish.", "Beauty", "https://images.unsplash.com/photo-1535585209827-a15fcdbc4c2d?w=500"));
        list.add(createProduct(6006, "Hair Oil", 8.00, "Natural nourishment.", "Beauty", "https://images.unsplash.com/photo-1617059063772-34532796cdb5?w=500"));
        list.add(createProduct(6007, "Hair Dryer", 40.00, "Professional heat styling.", "Beauty", "https://images.unsplash.com/photo-1522338140262-f46f591261c8?w=500"));
        list.add(createProduct(6008, "Trimmer", 35.00, "Cordless beard grooming.", "Beauty", "https://images.unsplash.com/photo-1621607512214-68297480165e?w=500"));
        list.add(createProduct(6009, "Razor", 10.00, "Precision smooth shave.", "Beauty", "https://images.unsplash.com/photo-1616394584738-fc6e612e71b9?w=500"));
        list.add(createProduct(6010, "Perfume", 90.00, "Long lasting fragrance.", "Beauty", "https://images.unsplash.com/photo-1541643600914-78b084683601?w=500"));

        // Baby & Kids
        list.add(createProduct(7001, "Baby Diapers", 25.00, "Ultra soft and dry.", "Baby", "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=500"));
        list.add(createProduct(7002, "Baby Wipes", 5.00, "Alcohol free care.", "Baby", "https://images.unsplash.com/photo-1596461404969-9ae70f2830c1?w=500"));
        list.add(createProduct(7003, "Baby Bottle", 10.00, "Anti-colic feeding.", "Baby", "https://images.unsplash.com/photo-1555252333-9f8e92e65df9?w=500"));
        list.add(createProduct(7004, "Baby Stroller", 180.00, "Lightweight folding design.", "Baby", "https://images.unsplash.com/photo-1591339731639-a1c4afec1d3d?w=500"));
        list.add(createProduct(7005, "Baby Toys", 20.00, "Safe educational fun.", "Baby", "https://images.unsplash.com/photo-1532330393533-443990a51d10?w=500"));

        // Office & Stationery
        list.add(createProduct(8001, "Notebook", 5.00, "A5 spiral hardbound.", "Office", "https://images.unsplash.com/photo-1531346878377-a5be20888e57?w=500"));
        list.add(createProduct(8002, "Pen", 2.00, "Blue gel ink.", "Office", "https://images.unsplash.com/photo-1585338107529-13afc5f02586?w=500"));
        list.add(createProduct(8003, "Pencil", 1.00, "HB graphite set.", "Office", "https://images.unsplash.com/photo-1513542789411-b6a5d4f31634?w=500"));
        list.add(createProduct(8004, "Marker", 3.00, "Permanent ink black.", "Office", "https://images.unsplash.com/photo-1583485088034-697b5bc54ccd?w=500"));
        list.add(createProduct(8005, "Highlighter", 4.00, "Neon bright colors.", "Office", "https://images.unsplash.com/photo-1583485088034-697b5bc54ccd?w=500"));
        list.add(createProduct(8006, "Stapler", 8.00, "Standard office stapler.", "Office", "https://images.unsplash.com/photo-1590247813693-5541d1c609fd?w=500"));
        list.add(createProduct(8007, "Paper File", 3.00, "Document folder organizer.", "Office", "https://images.unsplash.com/photo-1586075010472-246169bb8a9c?w=500"));
        list.add(createProduct(8008, "Calculator", 15.00, "Scientific functions.", "Office", "https://images.unsplash.com/photo-1587145820266-a5951ee6f677?w=500"));
        list.add(createProduct(8009, "Office Organizer", 20.00, "Desk tidy stand.", "Office", "https://images.unsplash.com/photo-1518455027359-f3f8164ba6bd?w=500"));
        list.add(createProduct(8010, "Whiteboard", 45.00, "Magnetic writing surface.", "Office", "https://images.unsplash.com/photo-1531346878377-a5be20888e57?w=500"));

        // Automotive
        list.add(createProduct(9001, "Car Charger", 12.00, "Dual USB fast charging.", "Auto", "https://images.unsplash.com/photo-1583863788434-e58a36330cf0?w=500"));
        list.add(createProduct(9002, "Car Phone Holder", 15.00, "Dashboard suction mount.", "Auto", "https://images.unsplash.com/photo-1586105251261-72a756657dec?w=500"));
        list.add(createProduct(9003, "Bike Helmet", 50.00, "Safety certified protective gear.", "Auto", "https://images.unsplash.com/photo-1558449028-b53a39d100fc?w=500"));
        list.add(createProduct(9004, "Car Vacuum Cleaner", 40.00, "Portable high suction.", "Auto", "https://images.unsplash.com/photo-1558317374-067df5f15430?w=500"));
        list.add(createProduct(9005, "Tool Kit", 65.00, "Essential home/auto repair.", "Auto", "https://images.unsplash.com/photo-1581244277943-fe4a9c777189?w=500"));

        // Miscellaneous
        list.add(createProduct(9101, "Torch Light", 10.00, "LED emergency light.", "Misc", "https://images.unsplash.com/photo-1554734867-bf3c00a49371?w=500"));
        list.add(createProduct(9102, "Extension Cord", 15.00, "Multi-socket power strip.", "Misc", "https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=500"));
        list.add(createProduct(9103, "Electric Iron", 30.00, "Non-stick soleplate.", "Misc", "https://images.unsplash.com/photo-1590794056226-79ef3a8147e1?w=500"));
        list.add(createProduct(9104, "Sewing Machine", 150.00, "Portable electric stitcher.", "Misc", "https://images.unsplash.com/photo-1523293182086-7653a899d693?w=500"));
        list.add(createProduct(9105, "Door Lock", 25.00, "Smart security system.", "Misc", "https://images.unsplash.com/photo-1558002038-1055907df827?w=500"));
        list.add(createProduct(9106, "Air Freshener", 5.00, "Long lasting scent.", "Misc", "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=500"));
        list.add(createProduct(9107, "Vacuum Cleaner", 200.00, "HEPA filter cleaning.", "Misc", "https://images.unsplash.com/photo-1558317374-067df5f15430?w=500"));
        list.add(createProduct(9108, "Water Filter", 120.00, "UV+RO purification.", "Misc", "https://images.unsplash.com/photo-1602143303493-014faf70859b?w=500"));
        list.add(createProduct(9109, "Room Heater", 60.00, "Quick ceramic heating.", "Misc", "https://images.unsplash.com/photo-1591213901123-d60e3e1b771d?w=500"));
        list.add(createProduct(9110, "Air Cooler", 150.00, "Water cooling tower.", "Misc", "https://images.unsplash.com/photo-1591213901123-d60e3e1b771d?w=500"));
        list.add(createProduct(9111, "Air Conditioner", 1200.00, "Split inverter unit.", "Misc", "https://images.unsplash.com/photo-1591213901123-d60e3e1b771d?w=500"));
        list.add(createProduct(9112, "Smart Bulb", 15.00, "RGB Wi-Fi controlled.", "Misc", "https://images.unsplash.com/photo-1550684848-fac1c5b4e853?w=500"));
        list.add(createProduct(9113, "CCTV Camera", 100.00, "Wireless security monitoring.", "Misc", "https://images.unsplash.com/photo-1557597774-9d2739f05a76?w=500"));
        list.add(createProduct(9114, "Home Security Alarm", 80.00, "Motion sensor siren.", "Misc", "https://images.unsplash.com/photo-1558002038-1055907df827?w=500"));
        list.add(createProduct(9115, "Gaming Console", 500.00, "Next-gen gaming experience.", "Misc", "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=500"));

        return list;
    }

    private static Product createProduct(int id, String title, double price, String desc, String category, String image) {
        Product p = new Product();
        p.id = id;
        p.title = title;
        p.price = price;
        p.description = desc;
        p.category = category;
        p.image = image;
        return p;
    }
}
