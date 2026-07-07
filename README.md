# Test Automation Homework

Java 21, Selenium WebDriver, REST Assured, Nginx ve Apache JMeter kullanılarak hazırlanmış UI, API ve performans testi projesidir.

## Gereksinimler

- Java 21
- Maven 3.9+
- Docker ve Docker Compose
- Selenium testi için Google Chrome

## 1. Nginx mock API'yi başlatma

```bash
docker compose up -d nginx
curl http://localhost:8080/api/health
```

Beklenen yanıt: `{"status":"UP","service":"nginx-mock-api"}`

## 2. API testlerini çalıştırma

```bash
mvn -Dtest=api.ApiTest test
```

Testler GET ve POST isteklerinde durum kodunu, 2 saniyelik yanıt süresi sınırını ve JSON gövde alanlarını doğrular.

## 3. Selenium UI testlerini çalıştırma

```bash
mvn -Dtest=ui.LoginTest test
```

Testler SauceDemo üzerinde başarılı ve başarısız giriş senaryolarını headless Chrome ile doğrular.

## 4. JMeter stres testini çalıştırma

```bash
docker compose --profile performance run --rm jmeter
```

Plan 10 saniyede 50 eş zamanlı kullanıcıya çıkar ve testi 30 saniye sürdürür. Sonuçlar `reports/results.jtl`, HTML raporu ise `reports/html/index.html` altında oluşur.

Gerçek yük testinde `View Results Tree` kullanılmamalıdır; kaynak tüketimini artırır. Teslim ekran görüntüsü için HTML rapordaki Dashboard, Statistics ve Response Time bölümleri kullanılabilir.

## 5. Tüm servisleri durdurma

```bash
docker compose down
```

## 6. Teorik cevaplar — en son tamamlanacak

UI Test Automation, kullanıcı arayüzündeki tekrarlanabilir senaryoların araçlarla otomatik doğrulanmasıdır ve regresyon hatalarını erken yakalayarak hızlı geri bildirim sağlar. Selenium WebDriver, tarayıcıya özgü sürücüler ve W3C WebDriver protokolü üzerinden gerçek kullanıcı etkileşimlerini programlı olarak gerçekleştirir. Locator'lar, sayfadaki alan ve düğme gibi elementleri ID, CSS Selector veya XPath kullanarak bulmayı sağlayan adresleme yöntemleridir; testin doğru elementle güvenilir biçimde çalışması için kritiktir.
