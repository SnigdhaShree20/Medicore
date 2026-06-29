-- USERS
INSERT INTO users(username,password)
VALUES
    ('aarav','pass'),
    ('diya','pass'),
    ('dishant','pass'),
    ('neha','pass'),
    ('kabir','pass'),
    ('rakesh.mehta','pass'),
    ('sneha.kapoor','pass'),
    ('arjun.nair','pass');

-- PATIENTS
INSERT INTO patient
(user_id, name, gender, birth_date, email, blood_group, created_at)
VALUES
    (1,'Aarav Sharma','MALE','1990-05-10','aarav.sharma@example.com','O_POSITIVE',NOW()),
    (2,'Diya Patel','FEMALE','1995-08-20','diya.patel@example.com','A_POSITIVE',NOW()),
    (3,'Dishant Verma','MALE','1988-03-15','dishant.verma@example.com','A_POSITIVE',NOW()),
    (4,'Neha Iyer','FEMALE','1992-12-01','neha.iyer@example.com','AB_POSITIVE',NOW()),
    (5,'Kabir Singh','MALE','1993-07-11','kabir.singh@example.com','O_POSITIVE',NOW());

-- DOCTORS
INSERT INTO doctor
(user_id, name, specialization, email)
VALUES
    (6,'Dr. Rakesh Mehta','Cardiology','rakesh.mehta@example.com'),
    (7,'Dr. Sneha Kapoor','Dermatology','sneha.kapoor@example.com'),
    (8,'Dr. Arjun Nair','Orthopedics','arjun.nair@example.com');

-- APPOINTMENTS
INSERT INTO appointment
(appointment_time, reason, doctor_id, patient_id)
VALUES
    ('2025-07-01 10:30:00', 'General Checkup', 6, 2),
    ('2025-07-02 11:00:00', 'Skin Rash', 7, 2),
    ('2025-07-03 09:45:00', 'Knee Pain', 8, 3),
    ('2025-07-04 14:00:00', 'Follow-up Visit', 6, 1),
    ('2025-07-05 16:15:00', 'Consultation', 6, 4),
    ('2025-07-06 08:30:00', 'Allergy Treatment', 7, 5);