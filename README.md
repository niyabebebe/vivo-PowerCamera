# PowerCamera for vivo X200 Pro（中国版 OriginOS 6）

vivo X200 Pro（中国版 OriginOS 6）で、電源ボタンのダブル押しから純正カメラを開く小さなAndroidアプリです。root・Shizuku・常駐サービスは不要です。

## 仕組み

OriginOS がウォレット起動時に送る暗黙の Intent `vivo.intent.action.NFC_BUS_SWINGSPLASH` を受け取り、`com.android.camera` を開いて終了します。電源キーを直接監視しません。同じ Intent を使う他の操作もカメラに切り替わる可能性があります。

- ロック中は `STILL_IMAGE_CAMERA_SECURE`、解除中は `STILL_IMAGE_CAMERA` を要求します。
- 起動に失敗した場合はカメラの通常の起動口を試します。ロック中の挙動は端末のカメラアプリに依存します。
- 権限宣言やランチャーアイコンはありません。アプリ自身は撮影や画像の保存を行いません。

## 設定

1. 電源ダブル押しでウォレットを起動できる対応端末にインストールします。
2. ダブル押しでアプリ選択画面が出たら、PowerCamera を選んで「常時」に設定します。ウォレットが直接開く場合は、端末設定からウォレットの既定の起動設定を確認してください。
3. 元に戻すには PowerCamera の既定の設定を解除するか、アンインストールします。

機種やOSによって起動先が固定されている場合は使えません。パッケージ名は `local.powercam` です。

## ビルド

Android SDK 34、JDK 17、Gradle 8.9 を用意し、プロジェクトのルートで `gradle assembleDebug` を実行します。出力先は `build/outputs/apk/debug/` です。署名鍵は含みません。署名が異なる既存版には上書きできません。
