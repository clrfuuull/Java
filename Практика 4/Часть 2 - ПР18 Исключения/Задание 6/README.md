# Задание 6 — перехват исключения в вызывающем методе

`getDetails()` выбрасывает `NullPointerException`, если ключ равен `null`. Метод `printMessage()` вызывает `getDetails()` внутри `try` и обрабатывает исключение в `catch`, поэтому приложение не завершается аварийно.

## Запуск
```bash
javac -encoding UTF-8 ThrowsDemoCaller.java
java ThrowsDemoCaller student
java ThrowsDemoCaller null
```

Это отличается от задания 5 местом обработки: там исключение перехватывается внутри `getDetails()`, здесь — в вызывающем `printMessage()`.
