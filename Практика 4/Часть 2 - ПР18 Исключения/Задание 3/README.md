# Задание 3 — общий обработчик `Exception`

К решению задания 2 добавлен общий `catch (Exception e)`. Частные исключения `NumberFormatException` и `ArithmeticException` обрабатываются отдельно, общий обработчик расположен последним.

## Запуск
```bash
javac -encoding UTF-8 ExceptionCatchHierarchy.java
java ExceptionCatchHierarchy
```

**Важно о порядке `catch`:** в тексте методички предлагается добавить общий `Exception` в начало списка. В Java так нельзя, если ниже стоят более конкретные обработчики: компилятор сообщит, что они недостижимы, потому что `Exception` уже перехватывает их. Поэтому общий `catch` должен идти после частных.
