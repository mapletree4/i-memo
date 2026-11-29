# iMemoプロジェクト

## 概要
情報システム「〇〇」の簡単な説明をここに書く。

## 機能
- 機能1
- 機能2

## 技術スタック
- 言語 / フレームワーク
- データベース
- その他

## ビルド
### JDK準備
- [adoptium](https://adoptium.net/ja)等からJava21のモジュールをダウンロードし、JDKを展開
- 展開したJDKのパスを環境変数JAVA_HOMEとして指定
### JDK準備

## 実行前準備
WindowsでC:\i-memoフォルダに作成する事を。
### JRE作成
- コマンドプロンプトを起動
- JAVA_HOMEへ移動
- 以下を実行してjreを作成
`.\bin\jlink --module-path .\jmods --add-modules java.base --output C:\i-memo\jre`


# 依存関係のインストール例
npm install
# または
pip install -r requirements.txt