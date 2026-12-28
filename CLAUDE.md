# Çalışma kuralları

## "limit" komutu (AZAT, 28 Aralık 2026)

Bu kural hem Claude hem Claude Duet için aynıdır. AZAT'ın mesajı **yalnızca tek kelime** olarak "limit", "Limit" ya da "LİMİT" ise, o an çalışanın kredisi azalıyor demektir. Kelime bir cümlenin içinde geçiyorsa komut değildir.

Komutu alan, senaryo ne olursa olsun:

1. İşi hemen durdurur, yeni adıma başlamaz. Limiti canlı görebiliyorsa bakar, göremiyorsa beklemez.
2. Yarım kodu `wip/<iş adı>` dalına kaydeder. Kök ve canlı sürüme dokunmaz.
3. Aynı dalda `DEVAM.md` dosyasına ayrıntılı devir yazar: istenen iş, biten ve yarım kalan adımlar, değişen dosyalar, bulunan nedenler, geçen ve geçmeyen testler, sıradaki adım, AZAT'ın kuralları. Şifre ve anahtar yazmaz.
4. Dosyanın en üstüne şu satırı koyar: `SIRA: Claude Duet` ya da `SIRA: Claude` (işi kim devralacaksa), yanına tarih ve saat.
5. AZAT'a dosyanın bağlantısını ve devralana yapıştıracağı hazır metni verir.

**Devir iki yönlüdür:** Claude durursa iş Claude Duet'e, Claude Duet durursa iş Claude'a geçer. Gerektiği kadar gidip gelebilir.

Devralan önce `wip/` dallarına, son kayıtlara ve `DEVAM.md` dosyasına bakar, en baştan başlamaz, kaldığı yerden sürdürür. `SIRA` satırında kendi adı yoksa işe başlamadan AZAT'a sorar; böylece ikisi aynı anda aynı işe dokunmaz.

Bu kural AZAT'ın bütün depolarında ve açacağı yeni depolarda geçerlidir. Yeni depo açılınca bu dosya oraya da eklenir.
