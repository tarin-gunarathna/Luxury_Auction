package lk.jiat.ee.ejb.bean;

import jakarta.ejb.Stateless;
import lk.jiat.ee.core.model.Auction;
import lk.jiat.ee.ejb.remote.AuctionService;

import javax.swing.*;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class AuctionSessionBean implements AuctionService, Serializable {

    private static final List<Auction> auctions = new ArrayList<Auction>();

    static {
        System.out.println("Initializing ProductSessionBean static data");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        try {
            auctions.add(new Auction(1, "Rolex Submariner Date", "Rolex",
                    "https://www.reedsmayfaire.com/pub/media/wysiwyg/rolex/model/top/m126618ln-0002_drp-upright-bba-with-shadow.png",
                    9500.00, sdf.parse("2025-06-01 09:00:00"), sdf.parse("2025-06-04 17:00:00"),
                    "The Rolex Submariner Date is an iconic diver's watch, celebrated for its robustness and timeless design. Featuring a rotatable bezel and luminescent markers."
            ));

            auctions.add(new Auction(2, "Jacob & Co Astronomia", "Astronomia",
                    "https://maddalonijewelers.com/cdn/shop/files/1697469532-as310-40-sp-zk-a.webp?v=1713875817",
                    450000.00, sdf.parse("2025-06-02 10:30:00"), sdf.parse("2025-06-05 18:30:00"),
                    "The Jacob & Co Astronomia redefines haute horology with its mesmerizing 3D celestial complications. Showcasing a rotating globe and dazzling diamonds."
            ));

            auctions.add(new Auction(3, "Patek Philippe Nautilus", "Nautilus",
                    "https://images-cdn.ubuy.co.in/64ef8a25e9f8f0655f07cda6-patek-philippe-5711-1a-010-automatic.jpg",
                    120000.00, sdf.parse("2025-06-03 08:00:00"), sdf.parse("2025-06-06 20:00:00"),
                    "The Patek Philippe Nautilus stands out with its unique porthole-inspired case and integrated bracelet design. Combining sporty flair with exquisite craftsmanship."
            ));

            auctions.add(new Auction(4, "Audemars Piguet Royal Oak", "Royal Oak",
                    "https://www.kronos360.com/33911/audemars-piguet-royal-oak-skeleton-41mm-15407stoo1220st01-000-eur-6929000-eur.jpg",
                    110000.00, sdf.parse("2025-06-04 09:15:00"), sdf.parse("2025-06-07 19:45:00"),
                    "The Audemars Piguet Royal Oak features a distinctive octagonal bezel with exposed screws and a beautifully skeletonized dial."
            ));

            auctions.add(new Auction(5, "Richard Mille RM 11-03", "RM 11-03",
                    "https://wristaficionado.com/cdn/shop/files/richard-mille-rm-004-v3-asia-edition-carbon-tpt-rose-gold-limited-of-15-pieces-2020-richard-mille-40286527586548.jpg?v=1706857913",
                    450000.00, sdf.parse("2025-06-05 11:00:00"), sdf.parse("2025-06-08 21:00:00"),
                    "The Richard Mille RM 11-03 is a marvel of modern engineering, combining avant-garde design with lightweight carbon materials."
            ));

            auctions.add(new Auction(6, "Cartier Santos de Cartier", "Santos",
                    "https://cdn.shopify.com/s/files/1/0610/8538/4886/files/3bde336380345054afd0f92e1c6aefb0-removebg-preview_480x480.png?v=1702599886",
                    7200.00, sdf.parse("2025-06-06 10:45:00"), sdf.parse("2025-06-09 10:45:00"),
                    "The Cartier Santos is a timeless design first introduced in 1904. Blending elegance and heritage, this piece is perfect for those who appreciate aviation history and luxury."));

            auctions.add(new Auction(7, "Omega Speedmaster", "Speedmaster",
                    "https://timeavenue.com/wp-content/uploads/2024/07/25-2-removebg-preview.png",
                    6500.00, sdf.parse("2025-06-07 15:30:00"), sdf.parse("2025-06-10 15:30:00"),
                    "Known as the 'Moonwatch', the Omega Speedmaster is the first watch worn on the moon. Its precision and legacy make it an essential for space and watch enthusiasts."));

            auctions.add(new Auction(8, "TAG Heuer Monaco", "Monaco",
                    "https://www.spechtandsohne.com/wp-content/uploads/2024/08/TAG-Heuer-Monaco-Split-Second-Chronograph-titanium-blue-watch-1-removebg-preview.png",
                    5800.00, sdf.parse("2025-06-08 12:00:00"), sdf.parse("2025-06-11 12:00:00"),
                    "The TAG Heuer Monaco, made famous by Steve McQueen, is an icon of motor racing. Its square case and retro charm make it a stylish and bold statement."));

            auctions.add(new Auction(9, "Breitling Navitimer B01", "Navitimer",
                    "https://www.horando.de/cdn/shop/files/Bildschirmfoto_2024-08-30_um_11.11.49-removebg.png?v=1725009151",
                    8200.00, sdf.parse("2025-06-09 09:00:00"), sdf.parse("2025-06-12 09:00:00"),
                    "The Breitling Navitimer B01 is a pilot’s best friend, featuring a circular slide rule and chronograph. It’s a technical marvel with classic aesthetics."));

            auctions.add(new Auction(10, "Jacob & Co Billionaire III", "Billionaire",
                    "https://www.watchesworld.com/wp-content/uploads/2022/08/cde2d3af46ab2fc0611661948608493-1.png",
                    1200000.00, sdf.parse("2025-06-10 16:00:00"), sdf.parse("2025-06-13 16:00:00"),
                    "This breathtaking timepiece is drenched in diamonds and represents the pinnacle of opulence. The Billionaire III is more than a watch—it’s wearable art."));

            auctions.add(new Auction(11, "Hublot Big Bang Unico", "Big Bang",
                    "https://www.hublot.com/sites/default/files/styles/global_mobile_1x/public/2025-03/Big-Bang-Unico-Petrol-Blue-Ceramic-42-mm-Soldier.png?itok=4z96LnyK",
                    14200.00, sdf.parse("2025-06-11 11:30:00"), sdf.parse("2025-06-14 11:30:00"),
                    "Bold and futuristic, the Big Bang Unico fuses innovative materials with mechanical precision. A standout watch that reflects energy and innovation."));

            auctions.add(new Auction(12, "Zenith Defy El Primero", "Defy",
                    "https://www.watchisit.com/wp-content/uploads/2020/06/ZENITH_DEFY_EL_PRIMERO_21_Titanium_Leather_Blue-removebg-preview-min.png",
                    9800.00, sdf.parse("2025-06-12 13:00:00"), sdf.parse("2025-06-15 13:00:00"),
                    "The Defy El Primero is Zenith’s iconic high-frequency chronograph. Its skeletonized dial and lightweight case deliver both function and flair."));

            auctions.add(new Auction(13, "Grand Seiko Snowflake", "Snowflake",
                    "https://watchbox-cdn.imgix.net/posted-product-images/638816132423315463_seik962214_5008112_40-1.jpg?auto=format,compress&bg-remove=true&w=1480&h=1480&fit=fill&fill=solid&q=100",
                    6300.00, sdf.parse("2025-06-13 10:00:00"), sdf.parse("2025-06-16 10:00:00"),
                    "Celebrated for its textured 'snowflake' dial, this Grand Seiko combines Japanese artistry with high-precision Spring Drive movement. Understated elegance at its best."));

            auctions.add(new Auction(14, "Piaget Polo Skeleton", "Polo",
                    "https://watchbox-cdn.imgix.net/posted-product-images/638466294027584039_piag301152_4948048_100725_42-1.jpg?auto=format,compress&bg-remove=true&w=1700&h=1700&fit=fill&fill=solid&q=100",
                    27000.00, sdf.parse("2025-06-14 14:15:00"), sdf.parse("2025-06-17 14:15:00"),
                    "The Piaget Polo Skeleton boasts ultra-thin design and openworked craftsmanship. A luxurious blend of sophistication and innovation, perfect for modern collectors."));

            auctions.add(new Auction(15, "Breguet Classique 5177", "Classique",
                    "https://www.breguet.com/sites/default/files/images/5177BR159V6_Soldat.png?im=Resize,width=800",
                    21000.00, sdf.parse("2025-06-15 13:45:00"), sdf.parse("2025-06-18 13:45:00"),
                    "With classic guilloché dials and elegant Roman numerals, the Breguet Classique 5177 embodies timeless horological elegance and refined mechanical mastery."));

            auctions.add(new Auction(16, "IWC Portugieser", "Portugieser",
                    "https://www.watchisit.com/wp-content/uploads/2021/03/IWC-Portugieser-Chronograph-18K-Gold-White-Dial-removebg-preview-min.webp",
                    7900.00, sdf.parse("2025-06-16 15:30:00"), sdf.parse("2025-06-19 15:30:00"),
                    "The IWC Portugieser is beloved for its precision and timeless design. Originally created for Portuguese navigators, it’s now a favorite among stylish professionals."));

            auctions.add(new Auction(17, "Ulysse Nardin Freak X", "Freak X",
                    "https://watchbox-cdn.imgix.net/posted-product-images/638555964620178149_ulyn305292_4922613_99839_43-21.jpg?auto=format,compress&bg-remove=true&w=1700&h=1700&fit=fill&fill=solid&q=100",
                    21500.00, sdf.parse("2025-06-17 12:00:00"), sdf.parse("2025-06-20 12:00:00"),
                    "A bold and unconventional piece, the Freak X has no traditional hands or crown. With a rotating movement as the dial, it’s a futuristic timekeeping wonder."));

            auctions.add(new Auction(18, "Panerai Luminor Marina", "Luminor",
                    "https://firstclasse.com.my/wp-content/uploads/2023/12/PAM02319_day-removebg-preview.png",
                    8700.00, sdf.parse("2025-06-18 10:30:00"), sdf.parse("2025-06-21 10:30:00"),
                    "Built for the Italian Navy, the Panerai Luminor Marina features luminous hands and robust construction. A powerful design for lovers of bold timepieces."));

            auctions.add(new Auction(19, "Bell & Ross BR 05", "BR 05",
                    "https://www.bellross.com/image/catalog/product/0NEW/2023/BR05-SKELETON-GOLDEN/BR05-Sketelon-Golden-Rubber-SOLDAT.png",
                    6200.00, sdf.parse("2025-06-19 14:30:00"), sdf.parse("2025-06-22 14:30:00"),
                    "The Bell & Ross BR 05 is a modern urban watch with a strong, angular case and skeleton dial. A perfect blend of sport and luxury for city dwellers."));

            auctions.add(new Auction(20, "Chopard Alpine Eagle", "Alpine",
                    "https://www.horando.de/cdn/shop/files/Bildschirmfoto_2024-05-16_um_11.00.59-removebg.png?v=1715850082&width=1080",
                    11800.00, sdf.parse("2025-06-20 13:00:00"), sdf.parse("2025-06-23 13:00:00"),
                    "Inspired by the Alps, the Chopard Alpine Eagle combines natural elegance with high-end engineering. Its textured dial evokes icy ridges, capturing the spirit of mountain majesty."));

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Added " + auctions.size() + " luxury watch products");
    }

    @Override
    public Auction getActionById(int id) {
        return auctions.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Auction> getAllActions() {
        return new ArrayList<>(auctions);
    }

}
