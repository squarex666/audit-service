# 🔍 AuditTrack — Система аудита действий пользователей

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue.svg)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Ready-blue.svg)](https://www.docker.com/)

**AuditTrack** — это микросервис для сбора, хранения и анализа событий аудита в enterprise-приложениях.
Позволяет отслеживать действия пользователей (кто, когда, что сделал) для соответствия требованиям безопасности (ФЗ-152).

---

## 📋 Содержание

- [Возможности](#-возможности)
- [Технологический стек](#-технологический-стек)
- [Быстрый старт](#-быстрый-старт)
- [Команды для разработки](#-команды-для-разработки)
- [API Документация](#-api-документация)
- [База данных](#-база-данных)
- [Структура проекта](#-структура-проекта)
- [Конфигурация](#-конфигурация)
- [Тестирование](#-тестирование)
- [Troubleshooting](#-troubleshooting)

---

## ✨ Возможности

| Функция | Описание |
|---------|----------|
| 📝 **Сбор событий** | REST API для отправки событий из любых приложений |
| 🔍 **Поиск и фильтрация** | Поиск по userId, action, дате с пагинацией |
| 📊 **Статистика** | Агрегация событий по типам и периодам |
| 🔐 **Безопасность** | JWT аутентификация (в разработке) |
| 🐳 **Docker** | Полный запуск одной командой |
| 📖 **Swagger** | Интерактивная API документация |

---

## 🛠 Технологический стек

| Категория | Технологии |
|-----------|------------|
| **Язык** | Java 21 |
| **Фреймворк** | Spring Boot 3.2 |
| **База данных** | PostgreSQL 16 |
| **ORM** | Spring Data JPA + Hibernate |
| **Безопасность** | Spring Security + JWT |
| **Контейнеризация** | Docker + Docker Compose |
| **Документация** | OpenAPI 3 (Swagger UI) |
| **Утилиты** | Lombok, MapStruct, Validation |
| **Тестирование** | JUnit 5, Mockito, Testcontainers |

---

## 🚀 Быстрый старт

### Требования

- Java 21+
- Docker и Docker Compose
- Maven 3.8+

### 1. Клонирование репозитория

TO DO


### 2. Запуск приложения

```
docker compose up -d --build
```
🐘 Запускается PostgreSQL контейнер
☕ Собирается и запускается Spring Boot приложение
🔗 Контейнеры подключаются к общей сети

### 3. Запуск приложения

# Смотрим логи
docker logs -f audit-service

# Проверяем статус
docker compose ps