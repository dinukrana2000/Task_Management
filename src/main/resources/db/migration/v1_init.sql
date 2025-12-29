--initial schema

CREATE TABLE IF NOT EXISTS users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       role ENUM('ADMIN','PM','DEVELOPER','TESTER') NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS teams (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       description VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS user_teams (
                        user_id BIGINT NOT NULL,
                        team_id BIGINT NOT NULL,
                        PRIMARY KEY(user_id, team_id),
                        CONSTRAINT fk_ut_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
                        CONSTRAINT fk_ut_team FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS projects (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          description TEXT,
                          status ENUM('PLANNING','IN_PROGRESS','COMPLETED','ON_HOLD') DEFAULT 'PLANNING',
                          start_date DATE,
                          end_date DATE
);

CREATE TABLE IF NOT EXISTS project_teams (
                            project_id BIGINT NOT NULL,
                            team_id BIGINT NOT NULL,
                            PRIMARY KEY(project_id, team_id),
                            CONSTRAINT fk_pt_project FOREIGN KEY (project_id) REFERENCES projects(id) ON DELETE CASCADE,
                            CONSTRAINT fk_pt_team FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE

);

CREATE TABLE IF NOT EXISTS tasks (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            project_id BIGINT NOT NULL,
                            assigned_user_id BIGINT,
                            title VARCHAR(150) NOT NULL,
                            description TEXT,
                            status ENUM('TODO','IN_PROGRESS','REVIEW','DONE') DEFAULT 'TODO',
                            priority ENUM('LOW','MEDIUM','HIGH','CRITICAL') DEFAULT 'MEDIUM',
                            due_date DATE,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            CONSTRAINT fk_task_project FOREIGN KEY (project_id) REFERENCES projects(id) ON DELETE CASCADE,
                            CONSTRAINT fk_task_user FOREIGN KEY (assigned_user_id) REFERENCES users(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS comments (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            task_id BIGINT NOT NULL,
                            user_id BIGINT NOT NULL,
                            comment TEXT NOT NULL,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            CONSTRAINT fk_comment_task FOREIGN KEY (task_id) REFERENCES tasks(id) ON DELETE CASCADE,
                            CONSTRAINT fk_comment_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);