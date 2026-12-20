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

## PR #4 – multiply, divide ба AI review

[PR #4](https://github.com/Tontoosh/phchanarlab15/pull/4) main руу squash merge хийгдсэн. AI review-ийн хоёр inline олдвор, хариу болон d6e702f засварын commit тэнд хадгалагдсан. [Анхны ногоон CI](https://github.com/Tontoosh/phchanarlab15/actions/runs/50585244036), [13 тест бүхий засварын CI](https://github.com/Tontoosh/phchanarlab15/actions/runs/50611946324), [лог](results/ci-multiply-divide-review.txt).
 
| Олдвор | Checklist-ийн чиглэл | Шийдвэр |
|---|---|---|
| `divide`-ийн тайлбарт сөрөг үр дүнг хэрхэн таслах, тэг хуваагчийг яах нь тодорхойгүй байв. | Зөв байдал, уншигдах байдал | [Inline олдвор](https://github.com/Tontoosh/phchanarlab15/pull/4#discussion_r4992448390), [хариу](https://github.com/Tontoosh/phchanarlab15/pull/4#discussion_r4992450381). Javadoc-д таслах чиглэл болон exception-ийн нөхцөлийг нэмэв. |
| `divideTruncatesTowardZero` сөрөг хуваагч болон тэг хуваагдагчийг шалгаагүй байв. | Тест | [Inline олдвор](https://github.com/Tontoosh/phchanarlab15/pull/4#discussion_r4992448394), [хариу](https://github.com/Tontoosh/phchanarlab15/pull/4#discussion_r4992450477). 7 / −2 = −3, −7 / −2 = 3, 0 / 2 = 0 гэсэн баталгааг нэмэв. |

[AI review-ийн зургаан чиглэл, шийдвэрүүд](review-ai.md) · [review хүртэлх 10 тест](results/local-pr1-initial.txt) · [засварын дараах 13 тест](results/local-pr1.txt)

## PR #6 – гурван хаалганы туршилт

[PR #6](https://github.com/Tontoosh/phchanarlab15/pull/6) дээр гурван commit тус бүрд GitHub Actions тусдаа build ажиллуулсан. Эцсийн build ногоон болж, AI review-ийн дараа main руу squash merge хийсэн.

| Commit | Өөрчлөлт | GitHub Actions | Бүрэн CI лог |
|---|---|---|---|
| e056e0c | Percent_Of, хаалтгүй if, зайгүй оператор | [Улаан – Checkstyle 6 зөрчил](https://github.com/Tontoosh/phchanarlab15/actions/runs/50612136642) | [ci-pr2-1-checkstyle.txt](results/ci-pr2-1-checkstyle.txt) |
| a77c3b3 | Нэр, хаалт, операторын зайг зассан. Тест нэмээгүй. | [Улаан – 13 тест амжилттай, JaCoCo 70%](https://github.com/Tontoosh/phchanarlab15/actions/runs/50612228989) | [ci-pr2-2-coverage.txt](results/ci-pr2-2-coverage.txt) |
| b2e97c5 | Бутархай хувь, тэг хуваарь, сөрөг утга, их тооны тест нэмсэн. | [Ногоон – 17 тест тэнцсэн](https://github.com/Tontoosh/phchanarlab15/actions/runs/50612301880) | [ci-pr2-3-green.txt](results/ci-pr2-3-green.txt) |

Анхны хэмжилтийн файлуудыг мөн хадгалсан. [Checkstyle](results/pr2-1-checkstyle.txt), [JaCoCo](results/pr2-2-coverage.txt), [ногоон build](results/pr2-3-green.txt).

Checkstyle-ийн логийн гол мөрүүд

~~~
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[32,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[33,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[34,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
~~~

JaCoCo-гийн логийн гол мөр

~~~
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
~~~

Эцсийн ногоон build

~~~
[INFO] Tests run: 17, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
~~~

Maven lifecycle-ийн validate үе шатанд Checkstyle ажиллана. Энэ үед алдаа гарвал Maven test үеийн Surefire болон verify үеийн JaCoCo шалгалтад хүрэлгүй зогсдог. Иймээс эхний улаан CI логт JaCoCo-гийн шалгалт гараагүй.

## Main-ийн хамгаалалт

[Main-ийн дүрэм](https://github.com/Tontoosh/phchanarlab15/rules?ref=refs%2Fheads%2Fmain) идэвхтэй.

- Pull request заавал шаардана. Required approvals = 0 (ганцаарчилсан хувилбар).
- Require status checks to pass – build.
- Require branches to be up to date – идэвхтэй.
- Block force pushes – идэвхтэй.
- Bypass list – хоосон.

[Шууд push татгалзсан бүтэн лог](results/direct-push-rejected.txt) дахь мөрүүд

~~~
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
~~~

Өмнөх main-д функцүүд аль хэдийн орсон байсан тул [PR #5](https://github.com/Tontoosh/phchanarlab15/pull/5)-аар starter кодыг сэргээж, [4 тесттэй ногоон CI](https://github.com/Tontoosh/phchanarlab15/actions/runs/50611950701)-г баталгаажуулсан. [Бүрэн лог](results/ci-starter-build.txt). Үүний дараа функцийг PR #4, PR #6-аар хамгаалагдсан main руу дарааллаар нь дахин нэгтгэсэн. Өмнөх commit болон CI түүхийг хадгалсан.

## Дүгнэлт

Сөрөг хуваагчийг шалгалгүй орхисныг diff-ийн review дээр олсон. Эхний арван тест тэнцсэн ч 7 / −2 үйлдэлд ямар утга хүлээхийг тестүүд харуулаагүй байв. Тухайн жишээг нэмэхэд сөрөг тэмдэг, таслалтын дүрэм хоёрыг нэг дор шалгадаг болсон. Хэв маягийг зассан хувилбарт бүх тест тэнцсэн ч JaCoCo хувийн тооцооны гурван мөр ажиллаагүйг илрүүлсэн. Хоёр салааг дууддаг тест нэмэхэд хамралт 70%-аас 100% болсон. Хэв маяг, хамралт, тестийн засварыг жижиг commit-д хуваасан тул ямар өөрчлөлт босгыг давуулсныг логтой тулгахад хялбар байв. Курсын төсөлд энэ дарааллыг ашиглавал reviewer оролтын сонголт, функцийн гэрээнд анхаарч, давтагдах шалгалтыг CI-д өгч болно.


## Давтан шалгах

Бүх хаалгыг ажиллуулах команд:

```bash
mvn -B clean verify
```

[Java 17 дээр шинэ clone-д ажиллуулсан бүрэн шалгалтын лог](results/clean-clone-verify.txt).
