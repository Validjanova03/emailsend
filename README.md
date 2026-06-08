# OAuth2 Google Login + Email Notification

Google akkount orqali avtorizatsiyadan o'tgandan so'ng, foydalanuvchi emailiga avtomatik xabar yuboradi:

> **"Ushbu akkount Company Management System tizimdan avtorizatsiyadan o'tdi"**

## Tech Stack
- Java 17
- Spring Boot 3.2
- Spring Security OAuth2 Client
- Spring Mail (JavaMailSender)
- Lombok

---

## Sozlash

### 1. Google Cloud Console
1. https://console.cloud.google.com/ ga kiring
2. Yangi loyiha yarating yoki mavjudini tanlang
3. **APIs & Services → Credentials → Create Credentials → OAuth 2.0 Client IDs**
4. Application type: **Web application**
5. **Authorized redirect URIs** ga qo'shing:
   ```
   http://localhost:8080/login/oauth2/code/google
   ```
6. **Client ID** va **Client Secret** ni oling

### 2. Gmail App Password
1. https://myaccount.google.com/security ga kiring
2. **2-Step Verification** ni yoqing (agar yoqilmagan bo'lsa)
3. **App passwords** → Select app: **Mail** → Generate
4. 16 belgili parolni nusxa oling: `abcd efgh ijkl mnop`

### 3. application.properties ni to'ldiring
```properties
spring.security.oauth2.client.registration.google.client-id=YOUR_CLIENT_ID
spring.security.oauth2.client.registration.google.client-secret=YOUR_CLIENT_SECRET

spring.mail.username=your@gmail.com
spring.mail.password=abcdefghijklmnop
```

---

## Ishga tushirish

```bash
mvn spring-boot:run
```

## Qanday ishlashini tekshirish

1. Brauzerni oching: `http://localhost:8080/`
2. `/oauth2/authorization/google` linkiga o'ting
3. Google akkountingiz bilan kiring
4. Tizim avtomatik emailingizga xabar yuboradi
5. `/success` sahifasiga redirect bo'ladi

---

## Loyiha tuzilmasi

```
src/main/java/com/company/oauth2email/
├── OAuth2EmailApplication.java       # Main class (@EnableAsync)
├── config/
│   └── SecurityConfig.java           # OAuth2 login sozlamalari
├── controller/
│   └── MainController.java           # / va /success endpointlari
├── email/
│   ├── EmailService.java             # Interface
│   └── EmailServiceImpl.java         # JavaMailSender orqali email yuboradi
└── oauth2/
    └── OAuth2LoginSuccessHandler.java # Google login bo'lganda ishga tushadi
```

## Oqim (Flow)

```
Foydalanuvchi → /oauth2/authorization/google
     ↓
Google login sahifasi
     ↓
Muvaffaqiyatli kirish
     ↓
OAuth2LoginSuccessHandler
     ↓
emailService.sendLoginNotification(email, name)   ← ASOSIY VAZIFA
     ↓
/success sahifasiga redirect
```
