# Pepper-Sjukhus-App

## Om appen
En Android-app för Pepper-roboten som informerar patienter om vad som händer vid en röntgenundersökning. Appen visar 11 sidor med bilder och spelar upp svenska ljudfiler medan Pepper utför passande armrörelser.

## Funktioner
- 11 sidor med bilder från röntgenpostern
- Svenska ljudfiler (Mac TTS - Alva)
- Unika armrörelser anpassade till varje sida
- Nästa/Avsluta-knappar

## Sidor
| Sida | Text | Animation |
|------|------|-----------|
| 1 | Det här händer vid en röntgenundersökning | attract_r02 |
| 2 | Hej och välkommen till röntgen | attract_r02 |
| 3 | Vi visar dig till väntrummet | pointfrontr_01 |
| 4 | Sjuksköterskan hämtar dig | attract_l01 |
| 5 | Visar undersökningsrummet | attract_l03 |
| 6 | Ta av kläder | show_hand_both_01 |
| 7 | Ställer in kameran | show_hand_right_01 |
| 8 | Går ut för att ta bilder | pointfrontl_01 |
| 9 | Frågar läkaren | pointmediumr_01 |
| 10 | Röntgenläkaren tittar | show_hand_left_01 |
| 11 | Nu är undersökningen klar. Hej då! | attract_r07 |

## Tech stack
| Verktyg | Version |
|---------|---------|
| Android Studio | Panda 2 – 2025.3.2 |
| QiSDK | 1.7.5 |
| Gradle | 8.9 |
| Kotlin | 1.9.20 |
| Robot | SoftBank Pepper (NAOqi 2.3.2) |

## Hur man kör
```bash
adb connect 192.168.0.183:5555
export JAVA_HOME="/Library/Java/JavaVirtualMachines/zulu-17.jdk/Contents/Home"
./gradlew assembleDebug
adb -s 192.168.0.183:5555 install -r app/build/outputs/apk/debug/app-debug.apk
adb -s 192.168.0.183:5555 shell am start -n com.example.peppertabletapp/.MainActivity
```
