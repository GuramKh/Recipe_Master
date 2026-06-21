# RecipeMaster

**RecipeMaster** არის Android-ის მობილური აპლიკაცია კულინარიული რეცეპტებისთვის, შესრულებული Kotlin-სა და Jetpack Compose-ში. პროექტი მომზადებულია ციფრული ტრანსფორმაციის კურსის ფინალური გამოცდისთვის (BTU).

## აპლიკაციის აღწერა

აპლიკაცია საშუალებას აძლევს მომხმარებელს:

- დაათვალიეროს კერძების კატეგორიები (Dessert, Seafood, Vegetarian და სხვ.) და თითოეულის რეცეპტების სია;
- მოძებნოს კონკრეტული რეცეპტი სახელით;
- გახსნას რეცეპტის დეტალური გვერდი — სურათი, ინგრედიენტები (ზომებთან ერთად) და მომზადების ინსტრუქცია;
- **მოუსმინოს მომზადების ინსტრუქციას ხმოვანი სინთეზის (Text-to-Speech) საშუალებით** — ეს არის კურსზე აქამდე გამოუყენებელი ფუნქციონალი;
- დაამატოს/წაშალოს რეცეპტი **ფავორიტებში**, რომელიც ინახება ლოკალურად მოწყობილობაზე (Room) და ხელმისაწვდომია ინტერნეტის გარეშეც;
- გვერდითი მენიუს (Navigation Drawer) მეშვეობით გადაინაცვლოს „რეცეპტები“, „ფავორიტები“ და „შესახებ“ გვერდებს შორის.

## ტექნიკური დეტალები

| მოთხოვნა | რეალიზაცია |
|---|---|
| მენიუ | `ModalNavigationDrawer` — გვერდითი მენიუ 3 პუნქტით (რეცეპტები, ფავორიტები, შესახებ) |
| სია | `LazyColumn` რეცეპტების სიისთვის, `LazyRow` კატეგორიების ჩიფებისთვის |
| MVVM არქიტექტურა | იხ. ქვემოთ |
| ბაზასთან კავშირი | **Retrofit** (დისტანციური REST API — TheMealDB) + **Room** (ლოკალური SQLite ბაზა ფავორიტებისთვის) |
| ახალი ფუნქციონალი | **Text-to-Speech** (`android.speech.tts.TextToSpeech`) — რეცეპტის ინსტრუქციის ხმოვანი წაკითხვა |
| UI ტექნოლოგია | **Jetpack Compose** — 100%, `findViewById` და XML განლაგებები საერთოდ არ გამოიყენება |

### არქიტექტურა (MVVM)

```
ui/screens/*           → View          (Composable ფუნქციები)
ui/screens/*ViewModel  → ViewModel     (StateFlow-ზე დაფუძნებული UI state)
data/repository        → Repository    (ერთადერთი წყარო ViewModel-ებისთვის)
data/remote            → Model (remote) (Retrofit სერვისი + DTO-ები — TheMealDB API)
data/local             → Model (local)  (Room Entity + DAO + Database — ფავორიტები)
data/model             → დომენის მოდელი (Recipe), რომელსაც UI და ViewModel-ები იყენებენ
```

`RecipeRepository` ერთდროულად მუშაობს ორივე წყაროსთან:
- **Retrofit** იღებს რეცეპტებს TheMealDB-ის უფასო საჯარო API-დან (API key არ სჭირდება) — საძიებო, კატეგორიების და დეტალური მონაცემები.
- **Room** ინახავს მომხმარებლის მიერ მონიშნულ ფავორიტ რეცეპტებს ლოკალურად, `Flow`-ის საშუალებით რეაქტიულად ანახლებს UI-ს.

ViewModel-ები (`HomeViewModel`, `FavoritesViewModel`, `RecipeDetailViewModel`) არასდროს მიმართავენ პირდაპირ Retrofit-ს ან Room-ს — მხოლოდ `RecipeRepository`-ის მეშვეობით, რაც სუფთა ცალმხრივ დამოკიდებულებას ქმნის View → ViewModel → Repository → Model.

### გამოყენებული ბიბლიოთეკები

- Kotlin Coroutines + `StateFlow` — ასინქრონული ოპერაციები და reactive UI state
- Jetpack Compose + Material 3 — დეკლარატიული UI
- Navigation Compose — ეკრანებს შორის ნავიგაცია
- Retrofit 2 + Gson — REST API კავშირი
- Room (KSP) — ლოკალური ბაზა
- Coil — სურათების ჩატვირთვა ქსელიდან
- `android.speech.tts.TextToSpeech` — ხმოვანი სინთეზი (ახალი ფუნქციონალი)

### გამოყენებული API

[TheMealDB](https://www.themealdb.com/api.php) — საჯარო, უფასო, key-ის გარეშე ხელმისაწვდომი REST API კულინარიული რეცეპტებისთვის.

- `search.php?s=...` — რეცეპტის ძებნა სახელით
- `filter.php?c=...` — რეცეპტები კატეგორიის მიხედვით
- `lookup.php?i=...` — რეცეპტის სრული დეტალები
- `categories.php` — ხელმისაწვდომი კატეგორიების სია

## პროექტის გაშვება

1. გახსენით პროექტის root დირექტორია Android Studio-ში (Hedgehog ან უფრო ახალი ვერსია).
2. დაელოდეთ Gradle-ის სინქრონიზაციას (საჭიროა ინტერნეტ კავშირი დამოკიდებულებების ჩამოსატვირთად).
3. გაუშვით `app` კონფიგურაცია ემულატორზე ან რეალურ მოწყობილობაზე (`minSdk 24`).
4. აპლიკაციას სჭირდება ინტერნეტი რეცეპტების ჩასატვირთად; ფავორიტები ხელმისაწვდომია ოფლაინაც.

## პროექტის სტრუქტურა

```
app/src/main/java/ge/btu/recipemaster/
├── MainActivity.kt              # მენიუ + Scaffold + ნავიგაციის root
├── RecipeMasterApp.kt           # Application კლასი (Room + Retrofit ინიციალიზაცია)
├── data/
│   ├── model/Recipe.kt          # დომენის მოდელი
│   ├── local/                   # Room: Entity, DAO, Database
│   ├── remote/                  # Retrofit: API სერვისი, DTO-ები
│   └── repository/              # RecipeRepository
└── ui/
    ├── navigation/               # NavGraph, Screen routes
    ├── theme/                    # Compose თემა (ფერები, ტიპოგრაფია)
    ├── util/                     # ViewModel factory, TextToSpeechHelper
    └── screens/
        ├── home/                 # მთავარი სია + ძებნა + კატეგორიები
        ├── favorites/             # ფავორიტი რეცეპტები (Room)
        ├── detail/                # რეცეპტის დეტალები + TTS
        └── about/                 # აპლიკაციის შესახებ
```

## ავტორი

BTU — ციფრული ტრანსფორმაციის კურსის ფინალური გამოცდის პროექტი.
