# Задание 5 — генерация собственного исключительного случая

Метод `getDetails()` проверяет ключ и при `null` явно выбрасывает `NullPointerException` оператором `throw new`. По первому шагу методички демонстрируется некорректный аргумент; по второму шагу исключение перехватывается непосредственно внутри `getDetails()`.

## Запуск
```bash
javac -encoding UTF-8 ThrowsDemo.java
java ThrowsDemo null
java ThrowsDemo student
```

Первый запуск выводит сообщение об обработанном исключении, второй — `data for student`.
