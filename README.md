# Recruits No Float (NeoForge 1.21.1) - v3

ทำให้ Recruit ที่สวมใส่ `create:copper_diving_boots` หรือ `create:netherite_diving_boots`:
- **ไม่กลัวน้ำเลย** (แก้ที่ `RecruitsPathNodeEvaluator` โดยตรง ให้คืนค่า `WATER` / `WATER_BORDER` เป็น `WALKABLE` และ `malus = 0.0F`)
- **ไม่ลอย/ไม่โดดในน้ำตลอดเวลา** (ดักทั้ง `RecruitFloatGoal`, `FloatGoal` วานิลลา และ `JumpControl` ของ `Mob` ตอนอยู่ในน้ำ)
- ปรับ `PathType.WATER` และ `PathType.WATER_BORDER` เป็น `0.0F` ใน `tick` และปิด `setCanFloat(false)` บน `PathNavigation`

## วิธีนำไปคอมไพล์
1. วางไฟล์ `.jar` ของ Recruits (1.21.1 NeoForge) ไว้ใน `libs/`
2. อัปโหลดขึ้น GitHub แล้วรัน Actions หรือรัน `gradle build --no-daemon`
3. ไฟล์ `.jar` อยู่ที่ `build/libs/recruitsnofloat-1.21.1-1.0.0.jar`
