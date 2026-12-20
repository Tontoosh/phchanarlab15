# Лаборатори 15 · Git workflow, PR review ба CI

- **Овог нэр** Бат-Эрдэнэ Дөлгөөн
- **Оюутны код** B242270136
- **Хичээл** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест

## Ажлын орчин

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.15 (98b2cdbfdb5f1ac8781f537ea9acccaed7922349)
Maven home: /usr/share/apache-maven-3.9.15
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: /usr/lib/jvm/temurin-17-jdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "7.0.0-1024-azure", arch: "amd64", family: "unix"
```

Төслийг Java 17-д зориулж хөрвүүлнэ. Actions-ийн `build` ажил Temurin 17 дээр `mvn -B verify` ажиллуулахаар тохирсон. Хэмжилт хийсэн runner-ийн хувилбаруудыг [versions.txt](results/versions.txt)-д хадгалсан.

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
| `feature/percent`, `01fe149` | `Percent_Of`, хаалтгүй if, зайгүй оператор | [Checkstyle лог](results/pr2-1-checkstyle.txt) MethodName, NeedBraces, WhitespaceAround зөрчлүүдийг илрүүлсэн. |
| `feature/percent`, `4eae82f` | Нэр, хаалт, операторын зайг зассан. Хувийн тест хараахан байхгүй. | 13 тест тэнцсэн ч [JaCoCo босго дээр унасан](results/pr2-2-coverage.txt). |
| `feature/percent`, `427d03f` | Бутархай хувь, тэг хуваарь, сөрөг утга, их тооны тест нэмсэн. | [17 тест тэнцэж, хамралтын шалгалт давсан](results/pr2-3-green.txt). |

Checkstyle-ийн гаралт:

```text
[ERROR] /tmp/tmp.7KUhvYvtU8/src/main/java/mn/edu/must/sqat/Calculator.java:32:19: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'. [MethodName]
[ERROR] /tmp/tmp.7KUhvYvtU8/src/main/java/mn/edu/must/sqat/Calculator.java:33:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] /tmp/tmp.7KUhvYvtU8/src/main/java/mn/edu/must/sqat/Calculator.java:34:17: '*' is not followed by whitespace. [WhitespaceAround]
[ERROR] /tmp/tmp.7KUhvYvtU8/src/main/java/mn/edu/must/sqat/Calculator.java:34:17: '*' is not preceded with whitespace. [WhitespaceAround]
[ERROR] /tmp/tmp.7KUhvYvtU8/src/main/java/mn/edu/must/sqat/Calculator.java:34:23: '/' is not followed by whitespace. [WhitespaceAround]
[ERROR] /tmp/tmp.7KUhvYvtU8/src/main/java/mn/edu/must/sqat/Calculator.java:34:23: '/' is not preceded with whitespace. [WhitespaceAround]
```

Хамралтын алдааны яг мөр:

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

Ердийн build-д Maven `validate` үед Checkstyle-ийг ажиллуулна. Энэ үе шатанд алдаа гарвал `test` үеийн Surefire болон `verify` үеийн JaCoCo шалгалтад хүрэхгүй.

## GitHub дахь төлөв

GitHub-ийн идэвхтэй main ruleset нь PR, шинэчлэгдсэн салаа болон амжилттай build шаардана. Force push хориотой. [Шууд push-ийн татгалзал](results/direct-push-rejected.txt).

Код main-д өмнө нь орсон. Дараах салааны merged PR болон түүний checks түүхийг баталгаажуулж чадаагүй: feature/multiply-divide, feature/percent.

## Дүгнэлт

Сөрөг хуваагчийг шалгалгүй орхисныг diff-ийн review дээр олсон. Эхний арван тест тэнцсэн ч 7 / −2 үйлдэлд ямар утга хүлээхийг тестүүд харуулаагүй байв. Тухайн жишээг нэмэхэд сөрөг тэмдэг, таслалтын дүрэм хоёрыг нэг дор шалгадаг болсон. Хэв маягийг зассан хувилбарт бүх тест тэнцсэн ч JaCoCo хувийн тооцооны гурван мөр ажиллаагүйг илрүүлсэн. Хоёр салааг дууддаг тест нэмэхэд хамралт 70%-аас 100% болсон. Хэв маяг, хамралт, тестийн засварыг жижиг commit-д хуваасан тул ямар өөрчлөлт босгыг давуулсныг логтой тулгахад хялбар байв. Курсын төсөлд энэ дарааллыг ашиглавал reviewer оролтын сонголт, функцийн гэрээнд анхаарч, давтагдах шалгалтыг CI-д өгч болно.


## Давтан шалгах

Бүх хаалгыг ажиллуулах команд:

```bash
mvn -B clean verify
```

[Java 17 дээр шинэ clone-д ажиллуулсан бүрэн шалгалтын лог](results/clean-clone-verify.txt).
