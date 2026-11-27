# UML-диаграмма класса StopWatch

```text
+--------------------------------------+
|               StopWatch              |
+--------------------------------------+
| - startTime: long                     |
| - endTime: long                       |
+--------------------------------------+
| + StopWatch()                         |
| + getStartTime(): long                |
| + getEndTime(): long                  |
| + start(): void                       |
| + stop(): void                        |
| + getElapsedTime(): long              |
+--------------------------------------+
```

Поля `startTime` и `endTime` закрытые. Конструктор задаёт начальное время.
Метод `start()` начинает новый замер, `stop()` фиксирует его окончание,
а `getElapsedTime()` возвращает длительность в миллисекундах.
