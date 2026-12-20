# Лаборатори 15 · Git workflow, PR review ба CI

- **Овог нэр** Бат-Эрдэнэ Дөлгөөн
- **Оюутны код** B242270136
- **Хичээл** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест

## Ажлын орчин

```text
openjdk version "25.0.5.0.3" 2026-10-24
OpenJDK Runtime Environment (build 25.0.5.0.3)
OpenJDK 64-Bit Server VM (build 25.0.5.0.3, mixed mode, sharing)
Apache Maven 3.10.0 (c43a36b8d67be7e0805a411bc0898af1a51f5472)
Maven home: /usr/share/java/maven
Java version: 25.0.5.0.3, vendor: Arch Linux, runtime: /usr/lib/jvm/java-25-openjdk
Default locale: en, platform encoding: UTF-8, time zone: Asia/Ulaanbaatar
OS name: "linux", version: "7.2.14-arch1-1", arch: "amd64", family: "unix"
```

Төслийг Java 17-д зориулж хөрвүүлнэ. Actions-ийн `build` ажил Temurin 17 дээр `mvn -B verify` ажиллуулахаар тохирсон. Локал хувилбаруудыг [versions.txt](results/versions.txt)-д хадгалсан.

## Тооны машины өөрчлөлт

`multiply` хоёр бүхэл тоог үржүүлнэ. `divide` хуваалтын үлдэгдлийг тэг рүү таслах тул −7 / 2 = −3. Хуваагч тэг бол `IllegalArgumentException` шиднэ. `percentOf` бутархай хувийг хадгална. Жишээлбэл, 1 нь 8-ын 12.5% бөгөөд хуваарь тэг үед функц 0 буцаана.

## Локал review

| Олдвор | Checklist-ийн чиглэл | Шийдвэр |
|---|---|---|
| `divide`-ийн тайлбарт сөрөг үр дүнг хэрхэн таслах, тэг хуваагчийг яах нь тодорхойгүй байв. | Зөв байдал, уншигдах байдал | Javadoc-д таслах чиглэл болон exception-ийн нөхцөлийг нэмэв. |
| `divideTruncatesTowardZero` сөрөг хуваагч болон тэг хуваагдагчийг шалгаагүй байв. | Тест | 7 / −2 = −3, −7 / −2 = 3, 0 / 2 = 0 гэсэн баталгааг нэмэв. |

[AI review-ийн зургаан чиглэл, шийдвэрүүд](review-ai.md) · [review хүртэлх 10 тест](results/local-pr1-initial.txt) · [засварын дараах 13 тест](results/local-pr1.txt)

## Гурван хаалганы туршилт

| Салаа, commit | Өөрчлөлт | Ажиглагдсан үр дүн |
|---|---|---|
| `main`, `b5caba5` | Анхны add, subtract | [4 тест тэнцсэн](results/local-start.txt) |
| `feature/percent`, `01fe149` | `Percent_Of`, хаалтгүй if, зайгүй оператор | MethodName, NeedBraces, WhitespaceAround дүрэмд харш код. [verify лог](results/pr2-1-checkstyle.txt)-т Checkstyle plugin татах үед Maven зогссон тул зөрчлийн тоо хэмжигдээгүй. |
| `feature/percent`, `4eae82f` | Нэр, хаалт, операторын зайг зассан. Хувийн тест хараахан байхгүй. | 13 тест тэнцсэн ч [JaCoCo босго дээр унасан](results/pr2-2-coverage.txt). |
| `feature/percent`, `427d03f` | Бутархай хувь, тэг хуваарь, сөрөг утга, их тооны тест нэмсэн. | [17 тест тэнцэж, хамралтын шалгалт давсан](results/pr2-3-green.txt). |

Хамралтын алдааны яг мөр:

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

Ердийн build-д Maven `validate` үед Checkstyle-ийг ажиллуулна. Энэ үе шатанд алдаа гарвал `test` үеийн Surefire болон `verify` үеийн JaCoCo шалгалтад хүрэхгүй. Локал кэшэд Checkstyle 3.3.1 байхгүй учраас дээрх JUnit, JaCoCo хэмжилтүүдийг доорх тусдаа командаар авсан.

## GitHub дахь төлөв

Эхний `b5caba5` commit-ийг GitHub-ийн `main` салаанд push хийсэн. `main`-ийн хамгаалалтын зорилтот тохиргоо нь PR шаардах, ганцаарчилсан хувилбарт 0 approval, заавал амжилттай `build`, шинэчлэгдсэн branch шаардах, force push хориглох, bypass жагсаалтыг хоосон байлгах юм. Хамгаалалт, шууд push-ийн татгалзал, хүний inline review, merged PR, Actions-ийн үр дүн баталгаажаагүй. Хоёр feature салаа болон тайлангийн `docs/report` салаа локал түүхэнд тусдаа хадгалагдсан.

## Дүгнэлт

Сөрөг хуваагчийг шалгалгүй орхисныг diff-ийн review дээр олсон. Эхний арван тест тэнцсэн ч 7 / −2 үйлдэлд ямар утга хүлээхийг тестүүд харуулаагүй байв. Тухайн жишээг нэмэхэд сөрөг тэмдэг, таслалтын дүрэм хоёрыг нэг дор шалгадаг болсон. Хэв маягийг зассан хувилбарт бүх тест тэнцсэн ч JaCoCo хувийн тооцооны гурван мөр ажиллаагүйг илрүүлсэн. Хоёр салааг дууддаг тест нэмэхэд хамралт 70%-аас 100% болсон. Хэв маяг, хамралт, тестийн засварыг жижиг commit-д хуваасан тул ямар өөрчлөлт босгыг давуулсныг логтой тулгахад хялбар байв. Курсын төсөлд энэ дарааллыг ашиглавал reviewer оролтын сонголт, функцийн гэрээнд анхаарч, давтагдах шалгалтыг CI-д өгч болно.


## Давтан шалгах

Бүх хаалгыг ажиллуулах команд:

```bash
mvn -B clean verify
```

Локал кэшээр зөвхөн хөрвүүлэлт, JUnit, JaCoCo-г ажиллуулсан команд:

```bash
mvn -o -B \
  org.jacoco:jacoco-maven-plugin:0.8.12:prepare-agent \
  org.apache.maven.plugins:maven-compiler-plugin:3.16.0:compile \
  org.apache.maven.plugins:maven-compiler-plugin:3.16.0:testCompile \
  org.apache.maven.plugins:maven-surefire-plugin:3.2.5:test \
  org.jacoco:jacoco-maven-plugin:0.8.12:report \
  org.jacoco:jacoco-maven-plugin:0.8.12:check@coverage-check
```

Шинэ clone дээрх [бүрэн build-ийн лог](results/clean-clone-verify.txt) Checkstyle plugin татаж чадаагүйг, [локал тестийн лог](results/clean-clone-local.txt) JUnit болон JaCoCo-ийн үр дүнг харуулна.
