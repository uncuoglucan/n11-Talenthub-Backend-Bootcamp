# 👉 Yeni Ödeme Yöntemi Entegrasyonu

## 🎯 Amaç

- Mevcut ödeme sistemini değiştirmeden genişletmek
- Yeni ödeme yöntemlerini kolayca eklenebilir hale getirmek
- Temel **SOLID prensiplerini** uygulamak

---

## 🧠 Kullanılan SOLID Prensipleri

### 🔹 Open/Closed Principle (OCP)
Sistem mevcut kodu değiştirmeden yeni ödeme yöntemleri eklenebilir şekilde tasarlanmıştır.

### 🔹 Single Responsibility Principle (SRP)
Her ödeme yöntemi yalnızca kendi ödeme davranışından sorumludur.

---

## 💳 Yapı

Sistem şu bileşenlerden oluşmaktadır:

- `PaymentMethod` (Abstract class)
- `DebitCard` (Mevcut ödeme yöntemi)
- `PayPal` (Yeni eklenen ödeme yöntemi)
- `Transfer` (Ek ödeme yöntemi)

---

## ⚙️ Çalışma Mantığı

1. Kullanıcı ödeme yöntemini seçer
2. Tutar girilir
3. Sistem seçilen yöntemin `pay()` metodunu çağırır
4. Her yöntem kendi davranışına göre işlem yapar (polymorphism)

---

## 🔁 Genişletilebilirlik

Yeni bir ödeme yöntemi eklemek için:
- `PaymentMethod` sınıfından türetmek yeterlidir
- Mevcut kodda değişiklik yapılmaz (OCP)

---

## 📌 Sonuç

Bu proje, Java Swing kullanılarak geliştirilmiş basit bir ödeme ekranıdır ve **SOLID prensiplerine uygun şekilde genişletilebilir bir yapı** hedeflenmiştir.