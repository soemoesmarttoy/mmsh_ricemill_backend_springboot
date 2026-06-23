package com.mmsh.ricemill.backend.config;

import com.mmsh.ricemill.backend.customer.CustomerService;
import com.mmsh.ricemill.backend.product.Product;
import com.mmsh.ricemill.backend.product.ProductRepository;
import com.mmsh.ricemill.backend.customer.Customer;
import com.mmsh.ricemill.backend.customer.CustomerRepository; // Adjust to your actual path
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.UUID;

@Configuration
public class DatabaseSeeder {
      @Bean
    CommandLineRunner seedDatabaseForProduct(ProductRepository productRepository) {
        return args -> {
             // Only seed data if the customer table is currently empty
            if (productRepository.count() > 0) {
                return;
            }

            UUID mockCompanyId = UUID.fromString("79059baf-a8e3-427f-83d8-13b048da7b40"); 
            String[] names = { "ဗျော့", "ဆင်း", "နှံ"};
            String[] cat1s = { "ဆန်သစ်", "ဆန်ဟောင်း", "ဆန်လတ်သစ်", "ဆန်လတ်ဟောင်း"};
            String[] cat2s = { "ရိုးရိုး", "ရှယ်"};
            String[] cat3s = { "vs" };
            String[] cat4s = { "30", "28.5", "29"};
            for(String name: names){
                for(String cat1: cat1s){
                    for(String cat2: cat2s){
                        for(String cat3: cat3s){
                            for(String cat4: cat4s){
                                Product p = new Product(name, cat1, cat2, cat3, cat4, mockCompanyId);
                                productRepository.save(p);                                
                            }
                        }
                    }
                }
            } 
            System.out.println("🎉 Successfully seeded some diverse products!");

        };
    }

    @Bean
    CommandLineRunner seedDatabase(CustomerRepository customerRepository) {
        return args -> {
            // Only seed data if the customer table is currently empty
            if (customerRepository.count() > 0) {
                return;
            }

            UUID mockCompanyId = UUID.fromString("79059baf-a8e3-427f-83d8-13b048da7b40"); // Fallback company binding block

            String[] burmeseNames = {
                "အောင်အောင်", "စိုးမိုး", "သန်းသန်းဝင်း", "မောင်မောင်", "ဇော်ဝင်း",
                "ကျော်ကျော်", "လှလှ", "အေးအေးမြင့်", "ဝင်းမောင်", "တင်တင်",
                "စိုးမိုးသိန်း", "ဝေဖြိုးအောင်", "ဖြူဖြူသင်း", "ကျော်ဇေယျ", "ထွန်းထွန်း",
                "စန္ဒာဝင်း", "မျိုးမင်း", "သက်သက်ခိုင်", "မင်းမင်း", "ကြည်ကြည်ဌေး",
                "နီနီဝင်း", "ရဲမင်းထွန်း", "သီတာထွန်း", "စိုးဝင်း", "ညွန့်ညွန့်စိန်",
                "ခင်မောင်ညွန့်", "စုစုလှိုင်", "သန်းထွန်း", "အုန်းမြင့်", "ဝင်းနိုင်",
                "ဇော်မင်းထက်", "အေးမြတ်မွန်", "ထက်အောင်", "မေသူဇော်", "ကျော်သူအောင်",
                "နန္ဒာလှိုင်", "မျိုးညွန့်", "ယမင်းသူ", "ကောင်းထက်", "သူဇာဝင်း",
                "ကျော်မင်းဦး", "ခင်သန်းနွယ်", "စိုင်းစိုင်း", "နန်းဆိုင်း", "မောင်အေး",
                "သီရိမောင်", "စိုးစိုး", "မင်းသူအောင်", "ဇင်မာဝင်း", "ထွန်းလင်း",
                "မိုးမိုး", "အောင်ကျော်ဦး", "မိုးဒီ", "လှမောင်", "စိန်ဝင်း",
                "မြတ်မြတ်မွန်", "နေလင်းအောင်", "ပိုပို", "ထက်ထက်ထွန်း", "ကျော်စွာ",
                "ခင်စန်းဝင်း", "ဝေဝေနိုင်", "ထွန်းနောင်", "ဆုပြည့်စုံ", "သူရဇော်",
                "အေးအေးခိုင်", "ဟိန်းထက်အောင်", "ဖြိုးဝေဦး", "သဇင်ဦး", "မင်းခန့်",
                "နှင်းနုဝေ", "ဇော်လင်း", "နဒီဝင်း", "ကျော်စိုးဦး", "ချိုချိုထွန်း",
                "အောင်ဆန်းဦး", "လွင်မောင်", "သင်းသင်းခိုင်", "ကျော်ဇင်လတ်", "အေးသီတာ",
                "အောင်ကိုကို", "စုမွန်ဦး", "ကျော်လင်းထွန်း", "ဇာခြည်ဝင်း", "ဟန်ဝင်းအောင်",
                "ဖွေးဖွေး", "မျိုးသန့်", "ယုယုဝေ", "ဝင်းမင်းထွန်း", "ချစ်ကိုကို",
                "မေသန်းနု", "ဇော်မျိုးဦး", "နန်းခင်ဇေယျ", "သက်နိုင်ဦး", "အေးအေးမူ",
                "စိုးသူ", "အေးမိစံ", "ကျော်ထက်အောင်", "ခင်မာလာ", "ကျော်သက်ဦး"
            };

            String[] englishNames = {
                "Aung Kyaw", "Soe Lin", "Mya Mya", "Tin Maung Oo", "Zaw Myo",
                "Thant Zin", "Khin Lay", "Kyaw Min Tun", "Nyein Chan", "San San Oo",
                "Wai Yan", "Phyo Min", "Hsu Hlaing", "Thet Naing", "Ei Ei Phyo",
                "Min Thura", "Hla Hla Win", "Zayar Oo", "Thein Tun", "Cho Cho",
                "Ye Htut", "Thida Win", "Kaung Myat", "Nay Lin", "Su Myat",
                "Win Htein", "Khin Maung", "Yamin Oo", "Kyaw Swar", "Nilar",
                "Hein Khant", "Phyu Phyu", "Thura Aung", "Chit Oo", "Aye Myat",
                "Myo Thant", "Hnin Wai", "Sai Lon", "Nang Kham", "Htein Lin",
                "Kyaw Thu", "May Zin", "Zin Min", "Than Than", "Aung Ko",
                "Yati Oo", "Lin Htet", "Swe Swe", "Myat Noe", "Tun Tun Oo",
                "Pyae Sone", "Khine Khine", "Yan Naing", "Soe Thura", "Wint Wah",
                "Han Lin", "Moe Ma Ma", "Sithu", "Thinn Thinn", "Htet Wai",
                "Khin Thandar", "Kyaw Zeyar", "Phoo Ngon", "Nyi Nyi", "Sandar",
                "Wai Phyo", "Ei Thandar", "Min Khant", "Tin Tin Win", "Zon Chit",
                "Aung Myo", "Hsu Myat Noe", "Kyaw Lin", "May Thu", "Zin Mar",
                "Ye Win", "Thae Nu", "Bo Bo", "Khin Cho", "Myo Min Tun",
                "Naw Htee", "Saw Chit", "Aung San", "Kyi Kyi", "Thet Htar",
                "Hein Htet", "Phyo Wai", "Su Mon", "Kyaw Soe", "Nandar",
                "Htin Kyaw", "Yu Yu", "Min Hein", "Mu Mu", "Lwin Lwin"
            };

            // Loop and process Burmese names
            for (String name : burmeseNames) {
                Customer c = new Customer(name, null, "09-1234567", "Yangon", mockCompanyId);
                customerRepository.save(c);
            }

            // Loop and process English names
            for (String name : englishNames) {
                Customer c = new Customer(name, null, "09-7654321", "Mandalay", mockCompanyId);
                customerRepository.save(c);
            }

            System.out.println("🎉 Successfully seeded 200 diverse customers with auto-generated localized initials!");
        };
    }
}