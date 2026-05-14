# SABD Lab 1: XML Obfuscator

Лабораторная работа 1 по дисциплине «Системы анализа больших данных».

Программа работает в двух режимах:

- `obfuscate` — обфускация XML-файла;
- `deobfuscate` — восстановление исходного XML-файла.

## Запуск

Обфускация:

```bash
gradle run --args="obfuscate src/main/resources/input.xml src/main/resources/obfuscated.xml"
```

Деобфускация:

```bash
gradle run --args="deobfuscate src/main/resources/obfuscated.xml src/main/resources/restored.xml"
```

Тесты:

```bash
gradle test
```
