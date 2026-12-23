# BPR 251 Ödev 3 – Kitaplığım (Room, DataStore, Open Library)
- Ders Kodu: BPR 251
- Ders Adı: Mobil Uygulama Geliştirme
- Dönem: 2026-2027 Güz
- Öğretim Elemanı: Öğr. Gör. Hüseyin Umut Yüksel
- Ödev No: 3
- Ödev Adı: Kitaplığım (Room, DataStore, Open Library)
- Öğrenci Adı Soyadı: Mehmet Cem Erkan
- Öğrenci No: 250053439
- Program: Bilgisayar Programcılığı
- GitHub Kullanıcı Adı: MehmetCem007
- GitHub Repo Linki: https://github.com/MehmetCem007/bpr251-odev3-250053439-Kitaplik-V3

## Proje Hakkında ve Çalıştırma Talimatları
Bu proje, BPR 251 Mobil Uygulama Geliştirme dersi 3. Ödevi kapsamında kalıcı veri saklama (Room 3 SQLite Veritabanı & DataStore Preferences) ve internet üzerinden kitap arama (Retrofit + Kotlinx Serialization ile Open Library API) mimarisi kullanılarak geliştirilmiş Android uygulamasıdır.

### Öne Çıkan Özellikler:
- **Room 3 Veritabanı:** Kitap verileri `KitapKaydi` tablosunda kalıcı saklanır. Uygulama kapatılıp açılsa da kaybolmaz.
- **DataStore:** Son seçilen tür tercihi DataStore ile telefon hafızasında korunur.
- **Open Library Entegrasyonu:** "Kitap Bul" ekranından internet üzerinden kitap aranabilir, bulunan kitaplar sayfa sayısı girilerek kitaplığa eklenebilir.
- **Çoklu Yerelleştirme:** Türkçe ve İngilizce dil desteği.

### Projeyi Çalıştırma:
1. Projeyi Android Studio'da açın.
2. Gradle senkronizasyonunun tamamlanmasını bekleyin.
3. Bir Android Emülatörü veya fiziksel cihaz seçerek `Run 'app'` düğmesine basın.
