# 1. Aşama: Projenin çalışması için Java 17 yüklü bir altyapı seçiyoruz
FROM openjdk:17-jdk-slim

# 2. Aşama: Çalışma klasörünü belirliyoruz
WORKDIR /app

# 3. Aşama: Projemizin derlenmiş halini (jar dosyasını) bu kutunun içine kopyalıyoruz
COPY target/*.jar app.jar

# 4. Aşama: Kutun açıldığında projenin otomatik olarak başlamasını sağlıyoruz
ENTRYPOINT ["java", "-jar", "app.jar"]