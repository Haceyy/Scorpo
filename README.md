<p align="center">
  <img src="src/main/resources/assets/modid/icon.png" width="128" alt="Scorpo Translator icoon">
</p>

<h1 align="center">Scorpo Translator</h1>

<p align="center">
  Een Fabric-mod die de runentekst van het roleplay-karakter <b>Scorpo</b> in de Minecraft-chat meteen voor je vertaalt naar het Nederlands.
</p>

---

## Waar is het voor?

Op de server speelt een roleplay-karakter genaamd **Scorpo**. Hij praat in runentekst, zoals:

```
ᛁᚳ ᛋᛁᛖ ᛄᚢᛚᛚᛁᛖ ᚠᚪᚾᚪᚠᚩᚾᛞ ᛒᛁᛄ ᚻᛖᛏ ᚳᚪᛋᛏᛖᛖᛚ
```

Normaal moet je zulke berichten met de hand omzetten. Met deze mod gaat dat met één klik of door met je muis over een knop te bewegen.

## Wat doet de mod?

- **Vertaalknop achter het bericht.** Elk runenbericht dat de server naar je chat stuurt, krijgt automatisch een aqua-kleurige **[Vertaal]** erachter.
- **Hover voor de vertaling.** Beweeg je muis over **[Vertaal]** en je ziet alleen de vertaalde tekst, in dezelfde kleur als de knop. Daaronder staat in het wit "Klik om te kopiëren".
- **Klik om te kopiëren.** Een klik op **[Vertaal]** zet de vertaling op je klembord.
- **Knop in het chatscherm.** Rechtsonder in het chatscherm staat een knop **Vertaal**. Die toont de laatste 3 runenberichten vertaald in je chat. Alleen jij ziet dat.
- **Werkt voor elke afzender.** De mod kijkt naar de runen zelf, niet naar wie het bericht stuurt of wat ervoor staat. Dat werkt dus ook bij `Local`, `Global` of andere chats.

Voorbeeld:

| Wat je ziet in de chat | Vertaling |
|---|---|
| `ᛁᚳ ᛋᛁᛖ ᛄᚢᛚᛚᛁᛖ ᛋᚾᛖᛚ` | Ik zie jullie snel |
| `ᛄᚢᛚᛚᛁᛖ ᛗᚩᛖᛏᛖᚾ ᚠᚪᚾᚪᚠᚩᚾᛞ ᚱᚩᚾᛞᛏᚱᛖᚳᚳᛖᚾ` | Jullie moeten vanavond rondtrekken |

## Hoe werkt het?

De runen komen als gewone Unicode-tekens in de chat binnen. De mod zet ze letter voor letter om naar gewone letters. Scorpo schrijft fonetisch (bijvoorbeeld "foor" in plaats van "voor"), dus daarna loopt de mod een woordenlijst langs die zulke woorden corrigeert (`foor` wordt `voor`, `sie` wordt `zie`, `alfast` wordt `alvast`).

Er is geen internet of AI nodig. Alles gebeurt lokaal op jouw computer.

## Downloaden

1. Klik rechts op deze pagina op **Releases**, of ga naar het tabblad **Releases** van deze repo.
2. Kies de nieuwste versie bovenaan.
3. Klik onder **Assets** op `scorpo-translator-1.0.0.jar` om het bestand te downloaden.

Download alleen de `.jar`. De bestanden "Source code (zip)" en "Source code (tar.gz)" heb je niet nodig.

## Wat heb je nodig?

- Minecraft **Java Edition** (versie **26.2**)
- [Fabric Loader](https://fabricmc.net/use/installer/)
- [Fabric API](https://modrinth.com/mod/fabric-api) (bij Lunar Client zit die al in de Fabric-add-on)
- Java **25**

## Installeren

1. Download de jar via **Releases** (zie hierboven).
2. Zet de jar in een **Fabric**-profiel:
   - **Modrinth App:** profiel openen, tabblad **Content**, **Add content → Add from file**.
   - **Lunar Client:** Fabric-add-on kiezen, tandwiel, jar in het venster slepen.
   - **Standaard launcher:** jar in `%appdata%\.minecraft\mods` zetten.
3. Start het spel en open een chat waarin runen staan.

> De mod werkt alleen aan jouw kant (client). De server hoeft niets te installeren en andere spelers zien je vertalingen niet.

## Beperkingen

- De **[Vertaal]**-knop achter het bericht verschijnt alleen bij berichten die de server zelf in je chat zet. Berichten van gewone spelers kan de mod niet aanpassen. Voor die berichten gebruik je de knop **Vertaal** rechtsonder in het chatscherm.
- De vertaling is letterlijk. Woorden die niet in de woordenlijst staan, blijven fonetisch (bijvoorbeeld "beskermen" in plaats van "beschermen").
- Onbekende runen worden als `?` getoond.

## Licentie

Gebaseerd op de [Fabric-voorbeeldmod](https://github.com/FabricMC/fabric-example-mod), die onder CC0 valt. Zie het bestand `LICENSE` in deze repo.
