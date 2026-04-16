# Simulace chytré domácnosti

Projekt v Javě zaměřený na návrhové vzory. Aplikace simuluje obyvatele domácnosti, spotřebiče a senzory a jejich vzájemnou interakci. 

## Princip fungování

- Senzory a zařízení generují události (např. nízká teplota, málo jídla v lednici) 
- Osoby a spotřebiče na generované události reagují
- Osoby pravidelně konzumují jídlo
- Pokud osoba zrovna nereaguje na žádnou událost tak sportuje nebo využívá spotřebič
- Spotřebiče mají spotřebu elektřiny a vody, která je měřena
- Spotřebiče mají životnost, která používáním klesá a zařízení se může rozbít a musí být opraveno

## Funkce

- Ukládání a načítání konfigurace domu do json souboru
- Generování reportů o průběhu simulace

## Reporty

- ActivityAndUsageReport - Jaká zařízení a sportovní vybavené použil každý obyvatel domu.
- ConsumptionReport - shrnutí kolik každé zařízení spotřebovalo elektřiny a vody
- EventReport - souhrn všech událostí, každá událost má zdroj a cíl, který na událost reaguje
- HouseConfigurationReport - konfigurace domu, výpis zařízení, senzor a obyvatel

### Návrhové vzory (Design patterns)

- Decorator - zařízení je rozšířeno o měření spotřeby elektřiny a vody
- Observer - spotřebiče/senzory vytváří události (publisher)  a osoby/zařízení na ně reagují (observer)
- Factory - vytváření částí domu při načítání ze souboru
- Iterator - procházení zařízení, senzorů, sportovního náčiní v domě
- Visitor - postupné navštěvování částí domu při vytváření reportů

## Použité technologie

- Java
- knihovny:
  - gson - serializace dat do 
  - org.json - načítání dat z JSONu

## Spuštění projektu

1. Naklonujte repozitář:
```
git clone https://github.com/jonondrej12/SmartHome.git
```

2. Otevřete složku `SmartHome`

3. Vytvořte soubor s názvy všech tříd
```
dir /s /b src\*.java > sources.txt
```

4. Zkompilujte projekt s knihovnami
```
javac -cp "libs/*" -d out @sources.txt
```

5. Spusťte
```
java -cp "out;libs/*" Main
```
