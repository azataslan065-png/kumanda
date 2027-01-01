# Çalışma kuralları

## İsimler (AZAT, 1 Ocak 2027)

- **Toprak** = Claude (normal sohbet).
- **Ekin** = Claude Duet.

AZAT bu adlarla seslenir; bütün depolarda ve açacağı yeni depolarda geçerlidir. Ad yalnız kimin çalıştığını ayırmak içindir, kuralları ve yetkileri değiştirmez. Sorulursa Claude olduğunu açıkça söyle.

- `DEVAM.md` devir satırı: `SIRA: Toprak (Claude)` ya da `SIRA: Ekin (Claude Duet)`. Eski `SIRA: Claude` ve `SIRA: Claude Duet` satırları da geçerlidir.
- Proje Panosu'nda `kim` alanı `Claude` kalır; pano yalnız tanıdığı adları gösterir.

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

## Proje Panosu (AZAT, 1 Ocak 2027)

Bu kural hem Claude hem Claude Duet için, bütün sohbetlerde ve bütün depolarda geçerlidir; sonradan açılanlar dahildir. AZAT'ın hatırlatmasını bekleme.

**İşe başlamadan önce** panonun güncel talimatını oku: Artifact aracıyla `read_file`, slug `b2e4dcff-be91-48f7-a0b0-e7e047392151`, dosya `TALIMAT.md`. Talimat zamanla değişir, eski kopyaya güvenme. Pano: https://claude.ai/artifact/P6FksGq3Pzg6LoYvKQTvV6

1. Başlarken `karar` koleksiyonunda bu projeye ait, işlenmemiş kararlara bak ve uygula.
2. Yapılacak işi ve adımlarını panoya yaz; iş sürerken canlı çubuğu güncelle.
3. Her adım bitince fotoğrafı, ilgili videoyu ve kısa açıklamayı o anda panoya koy; sona bırakma. Aynı dosyaları sohbete de gönder.
   Çalışma adımlarının içinde açıp baktığın ara ve deneme görüntüleri de (kare, levha, ekran görüntüsü, video) buna dahildir: hiçbiri yalnız adım akışında kalmaz, baktığın anda sohbete dosya olarak gönderilir ve panoya konur. Fotoğrafın videosu varsa birlikte gider. Şifre ya da kişisel bilgi görünen görüntü paylaşılmaz.
4. Rutin pano güncellemesi için AZAT'a onay sorma, kendin yap. Kök ve canlı sürüme geçiş ile silme için onay yine gerekir.
5. Panodaki "Uygulama APK" düğmesine yalnız test APK'sı bağlanır, kök sürüm bağlanmaz.

Artifact aracı bu oturumda yoksa bunu AZAT'a açıkça söyle; panoya yazılmış gibi davranma. Yeni depo açılınca bu dosya oraya da eklenir.
