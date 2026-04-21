-- Створення таблиці для відстеження відгуків на вакансії
CREATE TABLE job_applications (
    id BIGSERIAL PRIMARY KEY,
    company_name VARCHAR(255) NOT NULL,
    position VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'APPLIED',
    date_applied DATE,
    notes VARCHAR(1000),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Індекс для швидкого пошуку за статусом
CREATE INDEX idx_job_applications_status ON job_applications(status);

-- Індекс для сортування за датою
CREATE INDEX idx_job_applications_date ON job_applications(date_applied DESC);