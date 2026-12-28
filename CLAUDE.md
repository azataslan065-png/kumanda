# Çalışma kuralları

## "limit" komutu (AZAT, 28 Aralık 2026)

AZAT "limit", "Limit" ya da "LİMİT" yazarsa kredisi azalıyor demektir. Senaryo ne olursa olsun:

1. Çalışılan iş hemen durur, yeni adıma başlanmaz. Limit canlı görülebiliyorsa bakılır, görülemiyorsa beklenmez.
2. Yarım kod `wip/<iş adı>` dalına kaydedilir. Kök ve canlı sürüme dokunulmaz.
3. Aynı dalda `DEVAM.md` dosyasına ayrıntılı devir yazılır: istenen iş, biten ve yarım kalan adımlar, değişen dosyalar, bulunan nedenler, geçen ve geçmeyen testler, sıradaki adım, AZAT'ın kuralları. Şifre ve anahtar yazılmaz.
4. AZAT'a dosyanın bağlantısı ve Claude Duet'e yapıştıracağı hazır metin verilir.

Devamını Claude Duet yapar: önce `wip/` dallarına ve `DEVAM.md` dosyasına bakar, kaldığı yerden sürdürür.

Bu kural AZAT'ın bütün depolarında ve açacağı yeni depolarda geçerlidir. Yeni depo açılınca bu bölüm oraya da eklenir.
