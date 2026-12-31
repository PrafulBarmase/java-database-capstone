# MySQL Database Schema Design

## 1. `admin` Table
- `id` (BIGINT, Primary Key, Auto Increment)
- `username` (VARCHAR(50), Unique, Not Null)
- `password` (VARCHAR(255), Not Null)

## 2. `doctor` Table
- `id` (BIGINT, Primary Key, Auto Increment)
- `name` (VARCHAR(100), Not Null)
- `email` (VARCHAR(100), Unique, Not Null)
- `password` (VARCHAR(255), Not Null)
- `phone` (VARCHAR(20), Not Null)
- `specialty` (VARCHAR(100), Not Null)

## 3. `doctor_available_times` Table
- `doctor_id` (BIGINT, Foreign Key -> `doctor(id)`)
- `available_times` (VARCHAR(50))

## 4. `patient` Table
- `id` (BIGINT, Primary Key, Auto Increment)
- `name` (VARCHAR(100), Not Null)
- `email` (VARCHAR(100), Unique, Not Null)
- `password` (VARCHAR(255), Not Null)
- `phone` (VARCHAR(20), Not Null)
- `address` (VARCHAR(255))

## 5. `appointment` Table
- `id` (BIGINT, Primary Key, Auto Increment)
- `doctor_id` (BIGINT, Foreign Key -> `doctor(id)`, Not Null)
- `patient_id` (BIGINT, Foreign Key -> `patient(id)`, Not Null)
- `appointment_time` (DATETIME, Not Null)
- `status` (INT, Default 0)

## 6. `prescription` Collection (MongoDB)
- `id` (String / ObjectId, Primary Key)
- `patient_name` (String, Not Null)
- `appointment_id` (Long, Not Null)
- `medication` (String, Not Null)
- `dosage` (String, Not Null)
- `doctor_notes` (String)
