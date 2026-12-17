# タスク管理アプリ

Spring Bootで作った、タスク(課題)を管理するWebアプリです。

## 機能

- タスクの一覧表示
- タスクの詳細表示
- タスクの作成・編集・削除(削除時は確認ダイアログ)
- タスク名(部分一致)とステータスでの検索
- 作成順・期限順の並び替え
- 期限切れ(期限が昨日以前かつ未完了)のタスクを強調表示


## 使用技術

- Java 25
- Spring Boot / Spring MVC
- Thymeleaf
- MyBatis(XML)
- H2 Database(インメモリ)
- Gradle

## 画面・URL

| URL | メソッド | 内容 |
|---|---|---|
| `/` | GET | トップページ(一覧へのリンク) |
| `/tasks` | GET | 一覧(検索・並び替え) |
| `/tasks/{id}` | GET | 詳細 |
| `/tasks/new` | GET | 作成画面 |
| `/tasks` | POST | 作成 |
| `/tasks/{id}/edit` | GET | 編集画面 |
| `/tasks/{id}/edit` | POST | 更新 |
| `/tasks/{id}/delete` | POST | 削除 |

## 起動方法

1. 次のコマンドで起動する
   ```bash
   ./gradlew bootRun
   ```
2. ブラウザで http://localhost:8080 を開く(一覧は http://localhost:8080/tasks )

- テーブル定義: `src/main/resources/schema.sql`(起動時に自動実行)
- サンプルデータ: `src/main/resources/data.sql`(起動時に自動投入)
- H2 はインメモリDBのため、停止するとデータは消え、再起動すると `data.sql` の内容に戻ります

## H2 コンソール

http://localhost:8080/h2-console で DB の中身を確認できます。

- JDBC URL: `jdbc:h2:mem:task_app`
- User Name: `sa`
- Password: (空)

## DB(tasks テーブル)

| カラム | 型 | 説明 |
|---|---|---|
| id | INT (PK, AUTO_INCREMENT) | ID |
| title | VARCHAR(100) | タスク名 |
| description | VARCHAR(100) | 説明 |
| status | VARCHAR(20) | 進捗(TODO/DOING/DONE) |
| due_date | DATE | 期限 |
| created_at | DATETIME | 作成日時 |

## ディレクトリ構成

```
com.example.task_app
├── web/task      Controller, Form
└── domain/task   Service, Mapper, Entity
```