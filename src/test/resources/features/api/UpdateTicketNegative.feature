#language:ru
@test
Функционал: Тестирование Helpdesk
  - Создание нового тикета со статусом "Закрыт" POST запросом с телом из json файла, значения которого заполняем сгенерированным значениями
  - После создания нового тикета, PUT запросом изменениям статуса тикета на "Открыт" и проверяем, что статус код 422

  Сценарий: Негативная проверка: перевода статуса тикета из "Закрыт" в "Открыт"

    # Первая часть теста - Создание тикета со статусом "Закрыт"
    # Статус - 4 (CLOSED)
    # Приоритет - 2 (High)
    * сгенерировать переменные
      | id              | 0                   |
      | title           | EEEEEEEE            |
      | submitter_email | EEEEEEEE@EEEDDD.EE  |
      | status          | 4                   |
      | description     | EEEEEEEEEEDDD EEEEE |
      | priority        | 2                   |
      | queue           | 1                   |

    * создать запрос
      | method | path         | body        |
      | POST   | /api/tickets | ticket.json |
    * добавить header
      | Content-Type | application/json |
    * отправить запрос
    * статус код 201
    * извлечь данные
      | id | $.id |
    * сравнить значения
      | ${id} | != | null |

    # Вторая часть теста - изменение статуса тикета на "Открыт"
    # Статус - 1 (OPEN)
    * сгенерировать переменные
      | status | 1 |

    * создать запрос
      | method | path               | body        |
      | PUT    | /api/tickets/${id} | ticket.json |
    * добавить header
      | Content-Type  | application/json                               |
      | Authorization | Token ad9e96f7199e808dffc307832da5c3ee0a7351a2 |
    * отправить запрос
    * статус код 422
    * извлечь данные
      | message | $.message |
    * сравнить значения
      | ${message } | != | null |