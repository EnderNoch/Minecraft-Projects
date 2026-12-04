# Minecraft Projects

Minecraft mods and resource packs by [EnderNoch](https://github.com/EnderNoch), for Minecraft
Java Edition 26.3. Each one does one small thing, stays close to vanilla and is tested in the
game before it goes out.

*[Po polsku niżej.](#user-content-po-polsku)*

## EnderNoch's Mods: all the mods in one

<img src="images/endernochs-mods-icon.png" width="128" alt="EnderNoch's Mods icon">

![The EnderNoch's Mods screen: one tab per mod, here Hotbar Numbers with its on/off switch and settings](screenshots/mods.png)

This repository is also a mod of its own: **EnderNoch's Mods** puts [Centered Loading Bar](https://github.com/EnderNoch/Centered-Loading-Bar), [Hotbar
Numbers](https://github.com/EnderNoch/Hotbar-Numbers), [Options Icon](https://github.com/EnderNoch/Options-Icon), [Pack Tree](https://github.com/EnderNoch/Pack-Tree) and
[Random Teleport](https://github.com/EnderNoch/Random-Teleport-Command) into one jar, so one file in the `mods` folder replaces five. Its settings (the button next to it in
[Mod Menu](https://modrinth.com/mod/modmenu)) have a tab for each mod, like the Create World screen:
at the top of the tab the mod is turned on or off, under it are the mod's own settings, the same
as when it is installed on its own. Turning a mod on or off takes effect when the game starts
again; a Restart Game button is right there.

- **Download:** [Releases](https://github.com/EnderNoch/Minecraft-Projects/releases) of this
  repository. Needs a profile with [Fabric Loader](https://fabricmc.net/use/); Options Icon also
  needs Fabric API and stays off without it.
- **Settings are kept per mod** in the same files as the single mods use
  (`config/hotbar-numbers.json` and so on), and which mods are on in `config/endernoch-mods.json`.
- **Do not install it together with the single mods** it contains: the game says which one to
  remove.
- **Building:** the mod has no copy of the mods' code; it is compiled from their repositories. Clone
  them into a folder `MC Fabric Mods` next to this repository (or set `mods_dir` in
  `gradle.properties`), then run `./gradlew build` with JDK 25. The jar is in `build/libs`.

## Every project on its own

| | Project | What it does |
| :---: | --- | --- |
| <img src="images/centered-loading-bar-icon.png" width="96" alt=""> | **[Centered Loading Bar](https://github.com/EnderNoch/Centered-Loading-Bar)**<br>Fabric mod | Hides the Mojang Studios logo on loading screens and moves the loading bar to the middle of the screen. Client-side, needs only Fabric Loader.<br>[Releases](https://github.com/EnderNoch/Centered-Loading-Bar/releases/latest) |
| <img src="images/centered-loading-bar-icon.png" width="96" alt=""> | Screenshot | <img src="images/centered-loading-bar.png" width="420" alt="Centered Loading Bar"> |
| <img src="images/hotbar-numbers-icon.png" width="96" alt=""> | **[Hotbar Numbers](https://github.com/EnderNoch/Hotbar-Numbers)**<br>Fabric mod | Puts the numbers 1-9 on the hotbar slots, over the items, on the HUD and in every inventory, in the game's font. Client-side, needs only Fabric Loader.<br>[Releases](https://github.com/EnderNoch/Hotbar-Numbers/releases) |
| <img src="images/hotbar-numbers-icon.png" width="96" alt=""> | Screenshot | <img src="images/hotbar-numbers.png" width="420" alt="Hotbar Numbers"> |
| <img src="images/options-icon-icon.png" width="96" alt=""> | **[Options Icon](https://github.com/EnderNoch/Options-Icon)**<br>Fabric mod | Moves Options into the title screen's row of icon buttons and puts Restart Game in its place; the pause menu stays as it is. Client-side, needs Fabric API.<br>[Releases](https://github.com/EnderNoch/Options-Icon/releases) |
| <img src="images/options-icon-icon.png" width="96" alt=""> | Screenshot | <img src="images/options-icon.png" width="420" alt="Options Icon"> |
| <img src="images/pack-tree-icon.png" width="96" alt=""> | **[Pack Tree](https://github.com/EnderNoch/Pack-Tree)**<br>Mod for Fabric, Quilt, NeoForge and Forge | Groups resource packs into folders you open and close on the pack screen, without changing the order the game loads them in. Client-side.<br>[Releases](https://github.com/EnderNoch/Pack-Tree/releases) |
| <img src="images/pack-tree-icon.png" width="96" alt=""> | Screenshot | <img src="images/pack-tree.png" width="420" alt="Pack Tree"> |
| <img src="images/random-teleport-icon.png" width="96" alt=""> | **[Random Teleport](https://github.com/EnderNoch/Random-Teleport-Command)**<br>Fabric mod | Adds `/rtp`: the player who types it lands on a random safe spot on the surface, 500 to 5000 blocks from spawn. For operators like `/tp`, or for every player if the server allows it. Server-side, needs only Fabric Loader.<br>[Releases](https://github.com/EnderNoch/Random-Teleport-Command/releases) |
| <img src="images/random-teleport-icon.png" width="96" alt=""> | Screenshot | <img src="images/random-teleport.png" width="420" alt="Random Teleport"> |
| <img src="images/monocraft-font-icon.png" width="96" alt=""> | **[Monocraft Font](https://github.com/EnderNoch/Monocraft-Font)**<br>Resource pack | Draws all of the game's text in Monocraft, a Minecraft-style monospaced font, pixel-exact on the vanilla grid.<br>[Modrinth](https://modrinth.com/resourcepack/monocraft-font) · [Releases](https://github.com/EnderNoch/Monocraft-Font/releases) |
| <img src="images/monocraft-font-icon.png" width="96" alt=""> | Screenshot | <img src="images/monocraft-font.png" width="420" alt="Monocraft Font"> |
| <img src="images/bedrock-breaking-animation-icon.png" width="96" alt=""> | **[Bedrock Breaking Animation](https://github.com/EnderNoch/Bedrock-Breaking-Animation)**<br>Resource pack | Draws the cracks on a block you are breaking the way Bedrock Edition does: dark cracks that cut into the block, also with Improved Transparency.<br>[Modrinth](https://modrinth.com/resourcepack/bedrock-breaking-animation) · [Releases](https://github.com/EnderNoch/Bedrock-Breaking-Animation/releases) |
| <img src="images/bedrock-breaking-animation-icon.png" width="96" alt=""> | Screenshot | <img src="images/bedrock-breaking-animation.png" width="420" alt="Bedrock Breaking Animation"> |

## Installing

The mods are downloaded from **Releases** in their repositories (the link in the table). The
resource packs are on Modrinth, where the Modrinth App or Prism Launcher installs them by name,
and also under Releases in their repositories. Mods need a profile with
[Fabric Loader](https://fabricmc.net/use/) and go into the `mods` folder; resource packs go,
still zipped, into the `resourcepacks` folder and are turned on in **Options → Resource Packs**.

## License

Each project has its own license, see its repository. EnderNoch's Mods (the code in this
repository) is under the [MIT License](LICENSE).

Not official Minecraft products. Not approved by or associated with Mojang or Microsoft.

---

## Po polsku

*[In English above.](#user-content-minecraft-projects)*

Mody i paczki zasobów od [EnderNoch](https://github.com/EnderNoch) do Minecraft Java Edition 26.3.
Każdy robi jedną małą rzecz, trzyma się wyglądu vanilli i jest sprawdzony w grze, zanim trafi do
sieci.

### EnderNoch's Mods: wszystkie mody w jednym

<img src="images/endernochs-mods-icon.png" width="128" alt="Ikona EnderNoch's Mods">

![Ekran EnderNoch's Mods: zakładka na każdy mod, tu Hotbar Numbers z włącznikiem i ustawieniami](screenshots/mods-pl.png)

To repozytorium jest też osobnym modem: **EnderNoch's Mods** łączy [Centered Loading Bar](https://github.com/EnderNoch/Centered-Loading-Bar), [Hotbar
Numbers](https://github.com/EnderNoch/Hotbar-Numbers), [Options Icon](https://github.com/EnderNoch/Options-Icon), [Pack Tree](https://github.com/EnderNoch/Pack-Tree) i
[Random Teleport](https://github.com/EnderNoch/Random-Teleport-Command) w jednym pliku jar, więc jeden plik w folderze `mods` zastępuje pięć. Jego
ustawienia (przycisk obok niego w [Mod Menu](https://modrinth.com/mod/modmenu)) mają zakładkę dla
każdego moda, jak ekran tworzenia świata: na górze zakładki mod się włącza albo wyłącza, pod spodem
są jego własne ustawienia, takie same jak wtedy, gdy jest zainstalowany osobno. Włączenie albo
wyłączenie moda działa po ponownym uruchomieniu gry; przycisk Zrestartuj grę jest od razu na tym
ekranie.

- **Pobieranie:** [Releases](https://github.com/EnderNoch/Minecraft-Projects/releases) tego
  repozytorium. Wymaga profilu z [Fabric Loaderem](https://fabricmc.net/use/); Options Icon
  potrzebuje też Fabric API i bez niego zostaje wyłączony.
- **Ustawienia zostają osobno dla każdego moda** w tych samych plikach, których używają pojedyncze
  mody (`config/hotbar-numbers.json` i tak dalej), a to, które mody są włączone, w
  `config/endernoch-mods.json`.
- **Nie instaluj go razem z pojedynczymi modami**, które zawiera: gra powie, który usunąć.
- **Budowanie:** mod nie ma kopii kodu tych modów; kompiluje się go z ich repozytoriów. Sklonuj je
  do folderu `MC Fabric Mods` obok tego repozytorium (albo ustaw `mods_dir` w
  `gradle.properties`), a potem uruchom `./gradlew build` na JDK 25. Plik jar jest w `build/libs`.

### Każdy projekt osobno

| | Projekt | Co robi |
| :---: | --- | --- |
| <img src="images/centered-loading-bar-icon.png" width="96" alt=""> | **[Centered Loading Bar](https://github.com/EnderNoch/Centered-Loading-Bar)**<br>mod Fabric | Chowa logo Mojang Studios na ekranach ładowania i przesuwa pasek ładowania na środek ekranu. Działa tylko po stronie klienta, potrzebuje samego Fabric Loadera.<br>[Releases](https://github.com/EnderNoch/Centered-Loading-Bar/releases/latest) |
| <img src="images/centered-loading-bar-icon.png" width="96" alt=""> | Screenshot | <img src="images/centered-loading-bar.png" width="420" alt="Centered Loading Bar"> |
| <img src="images/hotbar-numbers-icon.png" width="96" alt=""> | **[Hotbar Numbers](https://github.com/EnderNoch/Hotbar-Numbers)**<br>mod Fabric | Cyfry 1-9 na slotach paska, nad przedmiotami, na dole ekranu i w każdym oknie z ekwipunkiem, czcionką gry. Działa tylko po stronie klienta, potrzebuje samego Fabric Loadera.<br>[Releases](https://github.com/EnderNoch/Hotbar-Numbers/releases) |
| <img src="images/hotbar-numbers-icon.png" width="96" alt=""> | Screenshot | <img src="images/hotbar-numbers-pl.png" width="420" alt="Hotbar Numbers"> |
| <img src="images/options-icon-icon.png" width="96" alt=""> | **[Options Icon](https://github.com/EnderNoch/Options-Icon)**<br>mod Fabric | Przenosi Ustawienia do paska ikon na ekranie głównym, a na ich miejscu daje Zrestartuj grę; menu pauzy bez zmian. Działa tylko po stronie klienta, potrzebuje Fabric API.<br>[Releases](https://github.com/EnderNoch/Options-Icon/releases) |
| <img src="images/options-icon-icon.png" width="96" alt=""> | Screenshot | <img src="images/options-icon-pl.png" width="420" alt="Options Icon"> |
| <img src="images/pack-tree-icon.png" width="96" alt=""> | **[Pack Tree](https://github.com/EnderNoch/Pack-Tree)**<br>mod Fabric, Quilt, NeoForge i Forge | Grupuje paczki zasobów w foldery, które otwiera się i zamyka na ekranie paczek, bez zmiany kolejności, w jakiej gra je wczytuje. Działa tylko po stronie klienta.<br>[Releases](https://github.com/EnderNoch/Pack-Tree/releases) |
| <img src="images/pack-tree-icon.png" width="96" alt=""> | Screenshot | <img src="images/pack-tree-pl.png" width="420" alt="Pack Tree"> |
| <img src="images/random-teleport-icon.png" width="96" alt=""> | **[Random Teleport](https://github.com/EnderNoch/Random-Teleport-Command)**<br>mod Fabric | Dodaje `/rtp`: gracz, który to wpisze, ląduje w losowym bezpiecznym miejscu na powierzchni, 500–5000 bloków od spawnu. Dla operatorów jak `/tp` albo dla wszystkich graczy, jeśli serwer na to pozwoli. Działa po stronie serwera, potrzebuje samego Fabric Loadera.<br>[Releases](https://github.com/EnderNoch/Random-Teleport-Command/releases) |
| <img src="images/random-teleport-icon.png" width="96" alt=""> | Screenshot | <img src="images/random-teleport-pl.png" width="420" alt="Random Teleport"> |
| <img src="images/monocraft-font-icon.png" width="96" alt=""> | **[Monocraft Font](https://github.com/EnderNoch/Monocraft-Font)**<br>paczka zasobów | Cały tekst w grze rysowany czcionką Monocraft w stylu Minecrafta, co do piksela na siatce vanilli.<br>[Modrinth](https://modrinth.com/resourcepack/monocraft-font) · [Releases](https://github.com/EnderNoch/Monocraft-Font/releases) |
| <img src="images/monocraft-font-icon.png" width="96" alt=""> | Screenshot | <img src="images/monocraft-font.png" width="420" alt="Monocraft Font"> |
| <img src="images/bedrock-breaking-animation-icon.png" width="96" alt=""> | **[Bedrock Breaking Animation](https://github.com/EnderNoch/Bedrock-Breaking-Animation)**<br>paczka zasobów | Pęknięcia na niszczonym bloku rysowane jak w Bedrock Edition: ciemne rysy wcięte w blok, także z opcją Ulepszona przejrzystość.<br>[Modrinth](https://modrinth.com/resourcepack/bedrock-breaking-animation) · [Releases](https://github.com/EnderNoch/Bedrock-Breaking-Animation/releases) |
| <img src="images/bedrock-breaking-animation-icon.png" width="96" alt=""> | Screenshot | <img src="images/bedrock-breaking-animation.png" width="420" alt="Bedrock Breaking Animation"> |

### Instalacja

Mody pobiera się z **Releases** w ich repozytoriach (link w tabeli). Paczki zasobów są na Modrinth,
gdzie Modrinth App albo Prism Launcher instaluje je po nazwie, i też w Releases w ich
repozytoriach. Mody wymagają profilu z [Fabric Loaderem](https://fabricmc.net/use/) i trafiają do
folderu `mods`; paczki zasobów, bez rozpakowywania, do folderu `resourcepacks`, a włącza się je w
**Opcje → Paczki zasobów**.

### Licencja

Każdy projekt ma własną licencję, opisaną w jego repozytorium. EnderNoch's Mods (kod w tym
repozytorium) jest na [licencji MIT](LICENSE).

To nie są oficjalne produkty Minecraft. Nie są zatwierdzone przez Mojang ani Microsoft ani z nimi
powiązane.
