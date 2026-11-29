# iMemoプロジェクト

## 概要
備忘録のアプリケーションです

## 前提条件
- Windowsで稼働させる事
  - Linuxで稼働させる場合はiMemo.batを参考に起動用シェルスクリプトを作成して下さい
- PostgreSQLが稼働している事
- JDK25が導入済みであり、jdkのパスがJAVA_HOMEに設定されている事
  - JDK25が無い場合は[adoptium](https://adoptium.net/ja)等からJDK25をダウンロードして導入して下さい
- PATHに%JAVA_HOME%\binが追加されている事
- Gitが導入済みである事

## 準備
- リポジトリをcloneする<br>
  `git clone https://github.com/mapletree4/i-memo.git`
- i-memoフォルダに移動する<br>
  `cd .\i-memo`
- jreを作成する<br>
  `jlink --module-path jmods --add-modules java.base,java.compiler,java.desktop,java.instrument,java.management,java.net.http,java.prefs,java.rmi,java.scripting,java.security.jgss,java.sql.rowset,jdk.jfr,jdk.unsupported --output .\jre`
- PostgreSQLにデータベースを作成する<br>
  `psql -U postgres -f createIMemoDB.sql`
- jarファイルをビルドする<br>
  `mvnw.cmd clean install -DskipTests=true`

## 稼働
- i-memoフォルダのiMemo.batを実行する<br>
  `.\iMemo.bat`
- ブラウザよりポート番号9080でアクセスする<br>
  `http://localhost:9080`

## ご注意
- セキュリティについての対応はしていません
- 使用により生じる問題については責任を負いません
