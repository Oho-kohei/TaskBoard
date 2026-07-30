# Task Board

Spring Bootを使用して開発したタスク管理アプリケーションです。

## 概要

タスクの登録・編集・削除・検索・完了管理ができるWebアプリケーションです。
Spring Boot、MyBatis、PostgreSQLを使用し、Docker環境でも動作します。

---

## 使用技術

- Java 21
- Spring Boot
- Thymeleaf
- MyBatis
- PostgreSQL
- Maven
- Docker / Docker Compose
- HTML
- CSS

---

## 主な機能

- タスク一覧表示
- タスク登録
- タスク編集
- タスク削除
- タスク詳細表示
- タスク完了
- キーワード検索
- 状態検索
- カテゴリ検索
- ページング
- カテゴリ管理
- バリデーション
- REST API
- グローバル例外処理

---

## 画面

- タスク一覧
- タスク登録
- タスク編集
- タスク詳細
- カテゴリ管理

---

## 起動方法

### Docker

```bash
docker compose up --build
```

ブラウザで以下へアクセスします。

```
http://localhost:8080/tasks
```

---

## REST API

| メソッド | URL | 内容 |
|---------|------|------|
| GET | /api/tasks | 一覧取得 |
| GET | /api/tasks/{id} | 詳細取得 |
| POST | /api/tasks | 登録 |
| PUT | /api/tasks/{id} | 更新 |
| DELETE | /api/tasks/{id} | 削除 |

---

## 作成者

Portfolio Project