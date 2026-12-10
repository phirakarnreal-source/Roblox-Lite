# Roblox Lite Companion v1.0.0

แอป Android แบบ Companion สำหรับเปิด Roblox ตัวทางการและแสดงข้อมูลพื้นฐานของเครื่อง

## สิ่งที่ทำได้
- เปิดแอป Roblox ทางการ (`com.roblox.client`)
- ถ้ายังไม่มี Roblox จะแสดงทางไป Google Play
- แสดง RAM รวม/ว่างโดยประมาณของเครื่อง
- แสดงพื้นที่จัดเก็บที่ว่าง
- มีคู่มือปรับ Graphics และทางลัดไปยัง Settings

## ข้อจำกัด
- ไม่ใช่ Roblox Player และไม่ใช่ Roblox Lite client
- ไม่ได้แก้ไขไฟล์เกมหรือเชื่อมต่อเซิร์ฟเวอร์ Roblox ด้วยตัวเอง
- ไม่สามารถเพิ่ม FPS หรือเปลี่ยน Graphics Quality ในเกมอัตโนมัติ
- RAM ที่แสดงเป็นข้อมูลของทั้งอุปกรณ์ ไม่ใช่ RAM ที่ Roblox ใช้เพียงแอปเดียว

## วิธีเปิดโปรเจกต์บนมือถือ
แนะนำ Code on the Go (CoGo) ซึ่งเป็น IDE สำหรับสร้างแอป Android บนมือถือ:
https://appdevforall.org/code-on-the-go/

AndroidIDE รุ่นเดิมถูกเก็บเข้าคลังและไม่ได้รับการดูแลแล้ว จึงไม่แนะนำให้เริ่มโปรเจกต์ใหม่ด้วยรุ่นนั้น

1. ติดตั้ง Code on the Go จากเว็บไซต์โครงการหรือแหล่งทางการที่โครงการระบุ
2. ดาวน์โหลด/นำเข้า ZIP โปรเจกต์นี้ใน IDE
3. เปิดโฟลเดอร์ `RobloxLiteCompanion`
4. ให้ IDE ติดตั้ง Android SDK/Build Tools ที่ต้องการ
5. ใช้ JDK 17 และ Gradle 8.9 กับ Android Gradle Plugin 8.7.3
6. สั่ง Sync/Build Project
7. เลือก Build APK (debug) และ Export APK
8. ติดตั้ง APK ที่ได้ โดยอนุญาตการติดตั้งจากแหล่งนี้เฉพาะเมื่อคุณเป็นผู้เริ่มติดตั้งและเชื่อถือไฟล์แล้ว

หาก IDE รุ่นที่ติดตั้งใช้ Gradle/AGP ชุดอื่น ให้ทำตามเวอร์ชันที่ IDE รองรับและอัปเดตคู่เวอร์ชันอย่างเหมาะสม

## โครงสร้างไฟล์
- `settings.gradle`
- `build.gradle`
- `gradle.properties`
- `app/build.gradle`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/phi/robloxlite/MainActivity.java`

## Package
`com.phi.robloxlite`

## Roblox ทางการ
https://play.google.com/store/apps/details?id=com.roblox.client
