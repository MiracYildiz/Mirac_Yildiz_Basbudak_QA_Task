# 🧪 Test Otomasyon Projesi 

Bu dokümanda, test case study ve bunlara ek olarak yaptığım çalışmalar yer almaktadır.

1. **Page Object Model (POM):** Sayfa elementleri ve etkileşim metotları ayrı sınıflarda (HomePage.java, CareersPage.java, QAPage.java) tanımlanarak kod tekrarı azaltılmış ve sürdürülebilirlik artırılmıştır.

2. **Test Yönetimi:** tests.InsiderTest sınıfı içinde dört temel senaryo (Anasayfa Doğrulama, Kariyer Sayfası Doğrulama, QA İş İlanlarını Filtreleme ve Başvuru Sayfasına Yönlendirme Kontrolü) koşulmuştur.

3. **Headless Çalıştırma:** Docker ortamında ve istenildiğinde lokalde daha hızlı ve kaynaktan tasarruf ederek çalışmak için Chrome Headless modu ayarlanmıştır.

4. **Cross-Platform Tutarlılık:** Dockerfile kullanılarak testlerin her ortamda aynı şekilde çalışması garanti altına alınmıştır. mvn clean test komutu, Docker içinde çalışacak şekilde yapılandırılmıştır.

5. **Detaylı Hata Raporlaması:** ReportManager.java ile ExtentReports yapısı kurulmuş, testlerin başlangıcı, başarısı ve başarısızlığı otomatik olarak loglanmaktadır.


Case Study:
1. Visit https://useinsider.com/ and check Insider home page is opened or not
2. Select the “Company” menu in the navigation bar, select “Careers” and check Career
   page, its Locations, Teams, and Life at Insider blocks are open or not
3. Go to https://useinsider.com/careers/quality-assurance/, click “See all QA jobs”, filter
   jobs by Location: “Istanbul, Turkey”, and Department: “Quality Assurance”, check the
   presence of the jobs list
4. Check that all jobs’ Position contains “Quality Assurance”, Department contains
   “Quality Assurance”, and Location contains “Istanbul, Turkey”
5. Click the “View Role” button and check that this action redirects us to the Lever
   Application form page