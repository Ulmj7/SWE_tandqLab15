# Лаб 15 — Git workflow, PR review, CI

- **Оюутан** — Г. Үлэмж
- **Оюутны код** — B232270805

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

### Java болон Maven хувилбар

Гаралтын эх файл [results/versions.txt](results/versions.txt).

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.10.0 (c43a36b8d67be7e0805a411bc0898af1a51f5472)
Maven home: /usr/share/java/maven
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: /tmp/lab15-jdk.4OUXgw0U/jdk
Default locale: en, platform encoding: UTF-8, time zone: Asia/Ulaanbaatar
OS name: "linux", version: "7.3.8-arch1-1", arch: "amd64", family: "unix"
```

## CI-ийн хаалганууд (`mvn -B verify`)

1. **Checkstyle** — кодын хэв маяг (`checkstyle.xml`), зөрчил байвал шууд улаан
2. **Surefire** — нэгжийн тестүүд, нэг ч тест унавал улаан
3. **JaCoCo** — шугамын хамралт **80%-иас доош** бол улаан

## Локал ажиллуулах

```bash
mvn verify
```

## Ажлын урсгал

Шууд `main`-д push хийхгүй! Feature branch -> PR -> review -> CI ногоон -> merge.
Дэлгэрэнгүйг лабораторийн удирдамжаас харна уу.

## Review

PR бүрийг `review-checklist.md`-ээр шалгана.

## Хэсэг 1 — Хамгаалагдсан `main`

[Protect main](https://github.com/Ulmj7/SWE_tandqLab15/rules/29804480) ruleset идэвхтэй бөгөөд `refs/heads/main`-д үйлчилнэ.

- Өөрчлөлт бүр PR-аар орно. Ганцаарчилсан горимд шаардах approval-ийн тоо `0`.
- GitHub Actions-ийн `build` шалгалт заавал амжилттай болж, PR салбар `main`-ийн сүүлийн өөрчлөлтийг агуулсан байна.
- Force push хориглосон, bypass жагсаалт хоосон.

Шууд push хийх үед [татгалзсан лог](results/direct-push-rejected.txt)-т дараах мөрүүд бүртгэгдсэн.

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## Хэсэг 2–3 — Үржүүлэх, хуваах үйлдэл ба review

[PR #1](https://github.com/Ulmj7/SWE_tandqLab15/pull/1)-ээр `multiply`, `divide` болон зургаан тестийг нэгтгэсэн. `divide(-7, 2)` нь `-3` буцаадаг бөгөөд тэгээр хуваахад `IllegalArgumentException` шиддэг. Локал build-д Checkstyle-ийн 0 зөрчил, 10 амжилттай тест, 7/7 шугамын хамралт бүртгэгдсэн. [Локал лог](results/mvn-verify-pr1.txt) · [GitHub Actions](https://github.com/Ulmj7/SWE_tandqLab15/actions/runs/50303985802)

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
| --- | --- | --- |
| [`multiply`-ийн `int` хэтрэлтийн зан төлөвийг тайлбарлах санал](https://github.com/Ulmj7/SWE_tandqLab15/pull/1#discussion_r4977945275) | Зөв байдал (AI) | [Зөвшөөрсөн](https://github.com/Ulmj7/SWE_tandqLab15/pull/1#discussion_r4988974848). Java-ийн одоогийн зан төлөвийг хадгалж, Javadoc-д тайлбарлав. |
| [`-1` ба `1` хуваарийг тестлэх санал](https://github.com/Ulmj7/SWE_tandqLab15/pull/1#discussion_r4977945287) | Тестүүд (AI) | [Зөвшөөрсөн](https://github.com/Ulmj7/SWE_tandqLab15/pull/1#discussion_r4988975047). Тэгийн хоёр хөрш утгыг тус бүрд нь тестлэв. |
| [`Integer.MIN_VALUE / -1` нь сөрөг утга буцаах асуудал](https://github.com/Ulmj7/SWE_tandqLab15/pull/1#discussion_r4988971499) | Зөв байдал (хүний review) | Хүлээгдэж буй эерэг утга `int` мужид багтахгүй тул Java-ийн зан төлөвийг хадгалсан. Үр дүнг Javadoc болон тестээр тодорхойлсон. |
| [Хоёр сөрөг тооны үржвэрийг тестлэх санал](https://github.com/Ulmj7/SWE_tandqLab15/pull/1#discussion_r4988971500) | Тестүүд (хүний review) | Зөвшөөрсөн. `multiply(-3, -7)` нь `21` буцаахыг тестээр баталгаажуулсан. |

Cindy AI-ийн олдворуудыг [`review-ai.md`](review-ai.md)-д хадгалсан. PR #1-ийг ердийн merge commit-ээр нэгтгэсэн. Оюутны бичсэн хоёр inline олдвор болон AI-д өгсөн хариуг нэгтгэлээс хойш нийтэлсэн. Тэдгээрийн дагуу хийсэн засварууд [PR #3](https://github.com/Ulmj7/SWE_tandqLab15/pull/3)-т байна.

## Хэсэг 4 — CI-ийн улаан ба ногоон үр дүн

[`percentOf`-ийн PR #2](https://github.com/Ulmj7/SWE_tandqLab15/pull/2) дараах гурван commit-ийг тус тусад нь шалгуулсан.

| Commit | Локал үр дүн ба лог | GitHub Actions |
| --- | --- | --- |
| `11f4ac8` | `You have 6 Checkstyle violations.` `MethodName` × 1, `NeedBraces` × 1, `WhitespaceAround` × 4. [Лог](https://github.com/Ulmj7/SWE_tandqLab15/blob/11f4ac8bbcc714f7ae20a41a83dd64d74551aff4/results/pr2-1-checkstyle.txt) | [Checkstyle унасан](https://github.com/Ulmj7/SWE_tandqLab15/actions/runs/50512378670) |
| `60a27da` | Checkstyle-ийн 0 зөрчил, 10 тест тэнцсэн. `lines covered ratio is 0.70, but expected minimum is 0.80`. [Лог](https://github.com/Ulmj7/SWE_tandqLab15/blob/60a27daa2603ba9c12a72f47c53dc2a0ef945e89/results/pr2-2-coverage.txt) | [JaCoCo унасан](https://github.com/Ulmj7/SWE_tandqLab15/actions/runs/50512489290) |
| `9a6cbd9` | `Tests run: 12, Failures: 0, Errors: 0, Skipped: 0` · `All coverage checks have been met.` · `BUILD SUCCESS`. [Лог](https://github.com/Ulmj7/SWE_tandqLab15/blob/9a6cbd96cae26197f0d1f3b01f79e0f91fc560dd/results/pr2-3-green.txt) | [Ногоон build](https://github.com/Ulmj7/SWE_tandqLab15/actions/runs/50512562768) |

Checkstyle Maven-ийн `validate` шатанд ажилладаг. Эхний commit-д энэ шатанд build зогссон тул `test` шатны Surefire болон `verify` шатны JaCoCo тайлан, хамралтын шалгалт ажиллаагүй. Хэв маягийг зассан commit-д Maven `verify` хүртэл явж, JaCoCo шинэ аргын тестгүй гурван мөрийг хэмжсэн. Бутархай хувь болон тэг хуваарийг шалгах хоёр тест нэмсний дараа локал шугамын хамралт 10/10 болсон.

PR #2-ыг нэгтгэсний дараа оюутны [хүний review](https://github.com/Ulmj7/SWE_tandqLab15/pull/2#pullrequestreview-6425058060)-г GitHub-д нийтэлсэн. [PR #3](https://github.com/Ulmj7/SWE_tandqLab15/pull/3)-аар `percentOf` яагаад тэг хуваарьт `0.0` буцаахыг Javadoc-д тайлбарлаж, `percentOf(0, 8)` болон `percentOf(-1, 8)` тестийг нэмсэн. Хоёр review-ийн дагуух засваруудыг нэгтгэхээс өмнө Temurin 17 дээр 18 тест, Checkstyle, JaCoCo шалгалтыг ажиллуулсан.

## Дүгнэлт

Хүний review-ээр `divide`-ийн `int` мужийн хязгаар болон хоёр сөрөг тооны үржвэрийг тусад нь шалгах хэрэгтэйг олсон. `divide` ба `percentOf` тэг хуваарьт яагаад өөр өөр үр дүнтэйг тайлбарлах санал мөн хүний review-ээс гарсан. Checkstyle нэршил, хаалт, операторын зайны зургаан зөрчлийг нэг ажиллуулалтаар илрүүлсэн. JaCoCo бүх тест тэнцсэн хоёр дахь commit-д хамралт 80 хувийн босгоос доогуур байсныг тогтоосон. Жижиг commit бүр ганц төрлийн өөрчлөлт агуулсан учраас аль шалгалт яагаад унасныг түүхээс шууд харах боломжтой. Энэ дараалал нь Лекц 15-ын жижиг PR, түргэн эргэлтийн зарчмыг бодитоор харуулсан. Курсын төслүүдэд жижиг PR, checklist review, заавал давах CI-г хамтад нь хэрэглэх нь өөрчлөлт бүрийг хянах, дахин шалгахад хялбар болгоно.
