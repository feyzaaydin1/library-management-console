# Kütüphane Yönetim Sistemi

Java konsol tabanlı bir kütüphane yönetim uygulaması. Bu proje, kullanıcıların kitap ödünç alıp geri verebileceği ve yöneticilerin kullanıcı ve kitap yönetimi yapabileceği bir sistem sunar.

## Özellikler

### Kullanıcı Özellikleri
- Kullanıcı girişi ve çıkışı
- Profil görüntüleme ve güncelleme
- Kitap arama ve ödünç alma
- Ödünç alınan kitapları görüntüleme ve iade etme

### Yönetici Özellikleri
- Yönetici girişi
- Kullanıcı yönetimi (oluşturma, düzenleme, silme, arama)
- Kitap yönetimi (oluşturma, düzenleme, silme, arama)
- Kullanıcı ve kitap listelerini görüntüleme

## Gereksinimler

- Java 17 veya üzeri
- Maven 3.6 veya üzeri
- Lombok (otomatik olarak Maven ile yüklenir)

## Kurulum

1. Projeyi klonlayın:
```bash
git clone <repository-url>
cd FeyzaAydinLibrary
```

2. Maven bağımlılıklarını yükleyin:
```bash
mvn clean install
```

3. Projeyi derleyin:
```bash
mvn compile
```

## Çalıştırma

Projeyi çalıştırmak için:

```bash
mvn exec:java -Dexec.mainClass="io.feyzaaydin.project.library.LibraryApp"
```

veya IntelliJ IDEA gibi bir IDE'de `LibraryApp` sınıfının `main` metodunu çalıştırın.

## Proje Klasör Yapısı

```
src/main/java/io/feyzaaydin/project/library/
├── LibraryApp.java                    # Ana uygulama sınıfı
├── exceptions/
│   └── UserLogInException.java       # Giriş hata sınıfı
├── system/
│   └── SystemContext.java            # Sistem durumu yönetimi
├── repo/
│   ├── book/
│   │   ├── Book.java                 # Kitap modeli
│   │   └── BookRepository.java       # Kitap veri erişim katmanı
│   └── user/
│       ├── SystemUser.java           # Temel kullanıcı modeli
│       ├── AdminUser.java            # Yönetici kullanıcı modeli
│       ├── Customer.java             # Müşteri kullanıcı modeli
│       └── UserRepository.java       # Kullanıcı veri erişim katmanı
├── service/
│   ├── BookService.java              # Kitap servis arayüzü
│   ├── BookServiceImpl.java          # Kitap servis implementasyonu
│   ├── UserService.java              # Kullanıcı servis arayüzü
│   ├── UserServiceImpl.java          # Kullanıcı servis implementasyonu
│   ├── MailService.java              # E-posta servis arayüzü
│   └── MailServiceImpl.java         # E-posta servis implementasyonu
└── menu/
    ├── generic/
    │   ├── Menu.java                  # Temel menü sınıfı
    │   ├── MenuName.java             # Menü adları enum'u
    │   ├── MenuOption.java           # Menü seçeneği kaydı
    │   ├── MenuOptionHandler.java    # Menü seçenek işleyici arayüzü
    │   ├── ConsoleReader.java        # Konsol okuma yardımcı sınıfı
    │   ├── BookMenu.java             # Kitap menü temel sınıfı
    │   └── UserMenu.java             # Kullanıcı menü temel sınıfı
    ├── login/
    │   ├── MainLoginMenu.java        # Ana giriş menüsü
    │   ├── UserLoginMenu.java        # Kullanıcı giriş menüsü
    │   └── AdminLoginMenu.java       # Yönetici giriş menüsü
    ├── admin/
    │   ├── AdminMainMenu.java        # Yönetici ana menü
    │   ├── user/
    │   │   ├── CreateUserMenu.java   # Kullanıcı oluşturma menüsü
    │   │   ├── EditUserMenu.java     # Kullanıcı düzenleme menüsü
    │   │   ├── DeleteUserMenu.java   # Kullanıcı silme menüsü
    │   │   ├── SearchUsersMenu.java  # Kullanıcı arama menüsü
    │   │   └── ViewUserMenu.java     # Kullanıcı görüntüleme menüsü
    │   └── book/
    │       ├── CreateBookMenu.java   # Kitap oluşturma menüsü
    │       ├── EditBookMenu.java     # Kitap düzenleme menüsü
    │       ├── DeleteBookMenu.java   # Kitap silme menüsü
    │       ├── SearchBooksMenu.java  # Kitap arama menüsü
    │       └── ViewBookMenu.java     # Kitap görüntüleme menüsü
    └── customer/
        ├── UserMainMenu.java         # Kullanıcı ana menü
        ├── profile/
        │   ├── MyProfileMenu.java    # Profil menüsü
        │   ├── SeeMyProfileMenu.java # Profil görüntüleme menüsü
        │   └── UpdateMyProfileMenu.java # Profil güncelleme menüsü
        └── book/
            ├── BorrowBooksMenu.java  # Kitap ödünç alma menüsü
            └── ReturnBooksMenu.java  # Kitap iade menüsü
```

## Örnek Kullanım

### Başlangıç

Uygulama başlatıldığında ana giriş menüsü görüntülenir:

```
=============== Login menu ===============
(U) - User Login
(A) - Admin Login
(X) - Exit
-------------------------------------------
Enter your choice:
```

### Kullanıcı Girişi

Varsayılan test kullanıcıları:
- **Kullanıcı 1:** 
  - Kullanıcı adı: `tester1`
  - Şifre: `12345`
- **Kullanıcı 2:**
  - Kullanıcı adı: `tester2`
  - Şifre: `12345`

### Yönetici Girişi

Varsayılan yönetici:
- **Kullanıcı adı:** `admin1`
- **Şifre:** `12345`

### Kullanıcı İşlemleri

1. Kullanıcı olarak giriş yapın
2. Ana menüden seçenekleri kullanın:
   - `P` - Profilimi görüntüle/güncelle
   - `B` - Kitap ödünç al
   - `R` - Kitap iade et
   - `O` - Çıkış yap

### Yönetici İşlemleri

1. Yönetici olarak giriş yapın
2. Ana menüden seçenekleri kullanın:
   - `S` - Kullanıcı ara
   - `C` - Kullanıcı oluştur
   - `B` - Kitap ara
   - `K` - Kitap oluştur
   - `O` - Çıkış yap

## Teknik Detaylar

- **Mimari:** Katmanlı mimari (Repository, Service, Menu)
- **Veri Depolama:** Bellek içi HashMap kullanımı
- **Kullanıcı Yönetimi:** Admin ve Customer rolleri
- **Kitap Yönetimi:** Ödünç alma/iade takibi

## Notlar

- Uygulama şu anda verileri bellekte tutmaktadır. Uygulama kapatıldığında tüm veriler kaybolur.
- Test amaçlı bazı kullanıcılar ve kitaplar uygulama başlatıldığında otomatik olarak oluşturulur.

