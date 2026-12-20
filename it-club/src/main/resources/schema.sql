DROP TABLE IF EXISTS member_project;
DROP TABLE IF EXISTS join_request;
DROP TABLE IF EXISTS club_member;
DROP TABLE IF EXISTS club_project;
DROP TABLE IF EXISTS club_group;

CREATE TABLE club_group (
    id   INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE club_member (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    code           VARCHAR(10) NOT NULL UNIQUE,
    name           VARCHAR(50) NOT NULL,
    direction      VARCHAR(20) NOT NULL,
    course         INT NOT NULL,
    department     VARCHAR(50) NOT NULL,
    skill          VARCHAR(50),
    prog_language  VARCHAR(50),
    extra1         VARCHAR(50),
    extra2         VARCHAR(50),
    membership_fee DECIMAL(10,2) DEFAULT 0.00 NOT NULL,
    join_date      DATE NOT NULL,
    group_id       INT,
    FOREIGN KEY (group_id) REFERENCES club_group(id) ON DELETE SET NULL
);

CREATE TABLE club_project (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(80) NOT NULL UNIQUE,
    deadline        DATE NOT NULL,
    description     VARCHAR(255),
    number_of_tasks INT NOT NULL DEFAULT 0
);

CREATE TABLE member_project (
    member_id  INT NOT NULL,
    project_id INT NOT NULL,
    PRIMARY KEY (member_id, project_id),
    FOREIGN KEY (member_id)  REFERENCES club_member(id)  ON DELETE CASCADE,
    FOREIGN KEY (project_id) REFERENCES club_project(id) ON DELETE CASCADE
);

CREATE TABLE join_request (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    applicant_name VARCHAR(50) NOT NULL,
    course         INT NOT NULL,
    direction      VARCHAR(20) NOT NULL,
    skill          VARCHAR(50),
    prog_language  VARCHAR(50),
    priority       INT NOT NULL DEFAULT 1,
    status         VARCHAR(10) NOT NULL DEFAULT 'PENDING',
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
