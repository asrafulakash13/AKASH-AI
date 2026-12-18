
name: AKASH AI APK Build

on:
  workflow_dispatch:

jobs:
  build:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout
        uses: actions/checkout@v4

      - name: Setup JDK
        uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'

      - name: Setup Gradle
        uses: gradle/actions/setup-gradle@v4

      - name: Extract Project
        run: |
          mkdir source
          unzip -q AKASH_AI_Free_Starter_Fixed.zip -d source
          find source -name settings.gradle.kts

      - name: Build APK
        run: |
          PROJECT_DIR=$(dirname "$(find source -name settings.gradle.kts | head -n 1)")
          echo "Project directory: $PROJECT_DIR"
          test -d "$PROJECT_DIR/app"
          cd "$PROJECT_DIR"
          gradle assembleDebug

      - name: Upload APK
        uses: actions/upload-artifact@v4
        with:
          name: AKASH-AI-APK
          path: source/**/app/build/outputs/apk/debug/*.apk
