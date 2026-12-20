INSERT INTO club_group (name) VALUES ('Alpha Team'), ('Beta Team');

INSERT INTO club_member (code, name, direction, course, department, skill, prog_language, extra1, extra2, membership_fee, join_date, group_id) VALUES
('P001','Aruuke','Programming',2,'Programming','Java','Java','AI','aruuke123',500.00,'2024-09-01',1),
('P002','Aida','WebDeveloper',1,'WebDeveloper','HTML','JavaScript','Figma','3',300.00,'2025-02-15',2),
('P003','Meerim','Cybersecurity',2,'Cybersecurity','Network','Python','Nmap','Certificate',450.50,'2024-10-20',1),
('P004','Adilet','Programming',3,'Programming','Python','Python','Backend','adilet123',400.00,'2025-09-01',2),
('P005','Nurai','WebDeveloper',2,'WebDeveloper','CSS','JavaScript','Figma','5',350.00,'2025-09-10',NULL),
('P006','Bektur','Cybersecurity',3,'Cybersecurity','Network','Python','Wireshark','Security',420.00,'2025-10-01',1),
('P007','Aibek','Programming',1,'Programming','Java','Java','AI','aibek123',300.00,'2026-09-05',NULL);

INSERT INTO club_project (name, deadline, description, number_of_tasks) VALUES
('Club Website','2027-03-01','Public website of the IT club',8),
('Security Audit','2027-05-15','Audit of the university network',5),
('Old Hackathon','2026-06-01','Expired project (demo of the deadline rule)',3);

INSERT INTO member_project (member_id, project_id) VALUES (1,1),(2,1),(3,2);

INSERT INTO join_request (applicant_name, course, direction, skill, prog_language, priority) VALUES
('Test Student',1,'Programming','Java','Java',1),
('Senior Student',4,'Cybersecurity','Linux','Python',2);
