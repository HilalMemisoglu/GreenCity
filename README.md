# 🌱 Green City Project

Bu proje, kamu binaları için **enerji tasarruflu ve çevre dostu
cihazların seçimini** optimize eden bir Java uygulamasıdır.\
Amaç, sınırlı bütçe ile **en yüksek sürdürülebilirlik etkisini**
sağlayacak cihaz kombinasyonunu seçmektir.

------------------------------------------------------------------------

##  Problem Tanımı

Enerji tüketimi ve çevresel etkiler günümüzde giderek önem
kazanmaktadır.\
Belediyeler gibi kamu kurumlarının, **bütçe kısıtları altında en verimli
cihazları seçmesi** gerekir.

Bu projede cihazlar şu kriterlere göre değerlendirilmiştir:
- **Maliyet (TRY)**
- **Yıllık Enerji Tasarrufu (kWh)**
- **Sürdürülebilirlik Puanı (1--5)**

------------------------------------------------------------------------

##  Hesaplama Mantığı

Bu problem, **0-1 Knapsack Algoritması** ile modellenmiştir.

-   Her cihaz **ya seçilir (1) ya da seçilmez (0)**.
-   **Amaç fonksiyonu:**

$$
\text{Maksimize} \quad \sum (Enerji\ Tasarrufu \times Sürdürülebilirlik\ Puanı)
$$

-   **Bütçe kısıtı:**

$$
\sum_{i=1}^{n} x_i \times C_i \leq B
$$

Burada:  
- \(x_i\): cihaz seçilip seçilmediğini belirten ikili değişken (0 veya 1)  
- \(E_i\): cihazın yıllık enerji tasarrufu (kWh)  
- \(S_i\): cihazın sürdürülebilirlik puanı (1–5)  
- \(C_i\): cihazın maliyeti (TRY)  
- \(B\): toplam bütçe

 Bu model, yalnızca enerji tasarrufuna değil aynı zamanda cihazların
çevresel katkısına da öncelik verir.

------------------------------------------------------------------------

##  Sürdürülebilirlik Puanı Nasıl Belirlendi?

Projede her cihaza 1--5 arasında bir **sürdürülebilirlik puanı**
verilmiştir.\
Bu puan, cihazların sadece enerji verimliliğini değil aynı zamanda:
- **Üretim malzemelerinin çevresel etkisini**
- **Atık yönetimi ve geri dönüştürülebilirlik özelliklerini**
- **Uzun vadeli çevresel faydalarını**

yansıtacak şekilde belirlenmiştir.

Örneğin:
- **Eco-Friendly LED Indoor Lighting (Puan: 5.0)**
→ Geleneksel lambalara göre çok daha az enerji tüketir, uzun ömürlüdür
ve atık miktarını azaltır.
- **Greywater Recycling System (Puan: 5.0)**
→ Yüksek maliyetine rağmen, su ve enerji kullanımını ciddi şekilde
azaltır.
- **Smart Power Strip (Puan: 4.0)**
→ Bekleme konumundaki cihazların enerji tüketimini engeller, ancak
üretim sürecinde kullanılan malzemeler nedeniyle 5 üzerinden 4 puan
almıştır.

Bu sayede seçimler, yalnızca kısa vadeli enerji tasarrufu değil, **uzun
vadeli çevresel katkı** göz önünde bulundurularak yapılmıştır.

------------------------------------------------------------------------

##  Teknolojiler

-   **Java** (algoritma implementasyonu)
-   **0-1 Knapsack Algoritması** (optimizasyon modeli)

------------------------------------------------------------------------

##  Kurulum ve Çalıştırma

1.  Projeyi klonlayın:

    ``` bash
    git clone https://github.com/kullanici_adi/green-city-project.git
    cd green-city-project
    ```

2.  Java dosyalarını derleyin:

    ``` bash
    javac Main.java
    ```

3.  Programı çalıştırın:

    ``` bash
    java Main
    ```

4.  Program sizden **bütçe bilgisini** isteyecek ve seçilen cihazları,
    toplam maliyet, enerji tasarrufu ve katkı değerini gösterecektir.

------------------------------------------------------------------------

##  Örnek Kullanım

    Bütçe Giriniz: 15000
    Seçilen Cihazlar:
    - Eco-Friendly LED Lighting
    - Nest Learning Thermostat
    - Smart Power Strip

    Toplam Maliyet: 14950
    Toplam Enerji Tasarrufu: 820 kWh
    Toplam Katkı: 3725

------------------------------------------------------------------------

##  Sürdürülebilirlik Katkısı

Bu yaklaşım, yalnızca kısa vadeli enerji tasarrufu değil, **uzun vadeli
ekolojik fayda** da sağlar.\
Belediyeler ve kamu kurumları bu sistem ile kaynaklarını verimli
kullanabilir ve çevreye daha büyük katkı sunabilir.

------------------------------------------------------------------------
