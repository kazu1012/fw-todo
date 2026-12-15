# ToDo管理アプリ DB設計書

## 1. 設計の目的と範囲

本書は、handout_app_spec.md および requirements.md
をもとに、ToDo管理アプリのデータベースを設計するものである。

使用するデータベースはMySQLとする。
作成するテーブルは todos の1つだけとする。

画面の構成やデザインは本書では扱わない。

## 2. テーブル一覧

| テーブル名 | 内容 |
|---|---|
| todos | 1件ごとのやることを保存する |

## 3. todos テーブルの設計

1件のやることを1レコード（1行）として保存する。

### 3-1. カラム一覧

| No. | カラム名 | データ型 | NULL | 初期値・制約 | 内容 |
|---|---|---|---|---|---|
| 1 | id | BIGINT | 不可 | AUTO_INCREMENT・PRIMARY KEY | 識別番号 |
| 2 | title | VARCHAR(255) | 不可 | なし | やること |
| 3 | detail | VARCHAR(255) | 可 | NULL | メモ |
| 4 | category | VARCHAR(255) | 不可 | なし | ジャンル |
| 5 | priority | INT | 不可 | DEFAULT 2 | 優先度 |
| 6 | due_date | DATE | 可 | NULL | 期限 |
| 7 | completed | BOOLEAN | 不可 | DEFAULT FALSE | 完了状態 |
| 8 | created_at | DATETIME | 不可 | CURRENT_TIMESTAMP | 登録日時 |
| 9 | updated_at | DATETIME | 不可 | CURRENT_TIMESTAMP・自動更新 | 更新日時 |

### 3-2. カラムの詳細

**id**

- 1件のデータを識別するための番号。
- 主キー（PRIMARY KEY）とする。
- 登録時にMySQLが自動採番する。

**title**

- やることの名前を保存する。
- 最大255文字。
- 必須項目とする。

**detail**

- やることの補足メモを保存する。
- 最大255文字。
- 未入力を許可する。

**category**

- ジャンルを保存する。
- 次の5種類から選択する。
  - デザイン
  - マーケティング
  - プログラミング
  - 資格
  - 就職活動

**priority**

- 優先度を整数で保存する。
  - 1：高
  - 2：中
  - 3：低
- 初期値は2（中）とする。

**due_date**

- やることの期限を保存する。
- DATE型（日付）。
- 未入力を許可する。

**completed**

- 完了したかどうかを保存する。
  - TRUE（1）：完了
  - FALSE（0）：未完了
- 初期値はFALSEとする。

**created_at**

- 登録した日時を保存する。
- MySQLが自動で日時を設定する。

**updated_at**

- 最後に更新した日時を保存する。
- MySQLが登録時と更新時に自動で日時を設定する。

## 4. 要件とカラムの対応

| 要件 | 対応するカラム | 対応内容 |
|---|---|---|
| やることを登録する | title | 名前を保存する |
| メモを登録する | detail | 補足を保存する |
| ジャンルを選ぶ | category | 5種類のジャンルを保存する |
| 優先度を設定する | priority | 1・2・3で保存する |
| 期限を設定する | due_date | 日付を保存する |
| 完了状態を変更する | completed | 完了・未完了を保存する |
| 1件を識別する | id | 一意の番号で識別する |
| 登録日時を管理する | created_at | 登録日時を保存する |
| 更新日時を管理する | updated_at | 最終更新日時を保存する |
| 名前で検索する | title | 名前の一部を検索する |
| ジャンルで絞り込む | category | ジャンルを比較する |
| 期限で並び替える | due_date | 期限の順に並べる |

## 5. 自動設定・入力に関する決まり

### 5-1. 自動設定するカラム

以下の3つは利用者が入力しない。

- id：MySQLが自動採番する。
- created_at：MySQLが登録日時を設定する。
- updated_at：MySQLが登録・更新日時を設定する。

### 5-2. NULLを許可するカラム

以下の2つは未入力を許可する。

- detail
- due_date

それ以外のカラムはNULLを許可しない。

### 5-3. 初期値

- priority：2（中）
- completed：FALSE（未完了）

## 6. CREATE TABLE文（DDL）

DDLとは、データベースにテーブルを作成するためのSQL文である。

```sql
CREATE TABLE todos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    detail VARCHAR(255) NULL,
    category VARCHAR(255) NOT NULL,
    priority INT NOT NULL DEFAULT 2,
    due_date DATE NULL,
    completed BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
);
```
