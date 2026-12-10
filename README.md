# Domače naloge

Aplikacija za zapisovanje domačih nalog. 1. naloga pri predmetu Mobilne aplikacije (MOA).
Narejena v Android Studiu z Javo in XML.

## Zasloni

- **MainActivity** – seznam nalog, gumb za novo nalogo, meni.
- **AddHomeworkActivity** – obrazec za novo nalogo.
- **DetailActivity** – podrobnosti naloge, e-pošta, splet, deljenje, opomnik, brisanje.

## Kaj je uporabljeno iz lekcij

| Lekcija | Kje |
|---|---|
| Aktivnosti in življenjski cikel | 3 aktivnosti, `Log.d` v `onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy` |
| Stanje aktivnosti | `onSaveInstanceState` ohrani izbrani datum ob obratu zaslona |
| Eksplicitni Intenti | Odpiranje `AddHomeworkActivity` in `DetailActivity` (pošljemo `position` s `putExtra`) |
| Implicitni Intenti, URI, `<queries>` | E-pošta (`ACTION_SENDTO`), splet (`ACTION_VIEW`), deljenje (`ACTION_SEND`) |
| Layouts | `LinearLayout`, `FrameLayout`, `layout-land` za ležeči obrazec |
| Text and scrolling views | `TextView`, `EditText`, `ScrollView` |
| Buttons and clickable images | Gumbi, klikljiva slika knjige (Toast z motivacijo) |
| Input controls | `EditText`, `Spinner`, `RadioButton`, `CheckBox` |
| Alerts and pickers | `AlertDialog` (brisanje, počisti, o aplikaciji), `DatePickerDialog` |
| Menus in navigacija | Meni v `Toolbar`, puščica nazaj (`parentActivityName`) |
| RecyclerView in Adapter | `HomeworkAdapter` |
| Toast in Stringi | Besedila v `strings.xml`, Toast sporočila |
| Notifications | Kanal, dovoljenje za Android 13+, obvestilo z gumbom "Opomni me" |
| OnSwipeTouchListener | Poteg levo/desno v podrobnostih |
| Glow effect | `EdgeGlowView` zasije, ko nalogo označiš kot opravljeno |
| Ikona aplikacije | Lastna ikona (zvezek s kljukico) |

Naloge so shranjene v seznamu `MainActivity.homeworks`, zato se po zaprtju aplikacije izbrišejo.
