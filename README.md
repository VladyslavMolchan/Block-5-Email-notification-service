📧 Email Notifications Service
📌 Overview

Email Notifications Service — це Java-based мікросервіс, відповідальний за асинхронну відправку email-повідомлень.
Сервіс отримує повідомлення через RabbitMQ, зберігає їх у ElasticSearch та намагається доставити через SMTP.

🏗️ Architecture

Spring Boot

RabbitMQ — message broker

ElasticSearch — зберігання повідомлень

Kibana — перегляд статусів

JavaMailSender — SMTP

Docker & Docker Compose

🔄 Email Processing Flow

Повідомлення надходить у RabbitMQ

Сервіс зчитує його через @RabbitListener

Повідомлення зберігається в ElasticSearch зі статусом NEW

Виконується спроба відправки email

Статус оновлюється:

SENT — успіх

FAILED — помилка + errorMessage

Фоновий job кожні 5 хвилин повторно намагається відправити FAILED повідомлення

⏱ Retry Mechanism

Реалізований через @Scheduled

Інтервал: 5 хвилин

Повідомлення з FAILED статусом повторно обробляються

Кількість спроб та час останньої спроби зберігаються

🧪 Testing

Інтеграційні тести з @SpringBootTest

JavaMailSender замоканий через @MockBean

Покриті кейси:

успішна відправка

помилка SMTP

retry-механізм

---
## Запуск
### 1. Запускаємо Сутність 1 та 2  BookService https://github.com/VladyslavMolchan/Tasks-of-Module-2-Spring-Boot-and-REST-API/tree/main
Порядок виконання портібен щоб не було конфліктів у портів

### 2. Завантажити книги в bookService (наприклад через Swagger http://localhost:8080/swagger-ui/index.html, додати їх з upload.json, який знаходиться на одному рівні з файлом README.

🐳 Running with Docker
### 3. Запускаємо в EmailService  
docker compose up --build

Доступні сервіси:

Email Service: http://localhost:8082

RabbitMQ UI: http://localhost:15672
(guest / guest)

Kibana: http://localhost:5601

ElasticSearch: http://localhost:9200

Якщо всі контейнери працюють через bookService та EmailService, то після додавання книги( наприклад через Swagger) надійде сповіщення на email о доданій книзі.

🔐 Environment Variables

Всі SMTP та інші параметри винесені в .env файл.