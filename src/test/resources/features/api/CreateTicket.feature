#language:ru
@test
Функционал: Тестирование Helpdesk
  - Создание нового тикета с высоким приоритетом POST запросом с телом из json файла, значения которого заполняем сгенерированным значениями
  - После создания нового тикета, GET запросом запрашиваем данный тикет и проверяем, что его данные соответствует данными из тела запроса

  Сценарий: Создание тикета с высоким приоритетом

    # Первая часть теста - Создание тикета с высоким приоритетом
    # Статус - 1 (OPEN)
    # Приоритет - 2 (High)
    * сгенерировать переменные
      | id              | 0                   |
      | title           | EEEEEEEE            |
      | submitter_email | EEEEEEEE@EEEDDD.EE  |
      | status          | 1                  |
      | description     | EEEEEEEEEEDDD EEEEE |
      | priority        | 2                   |
      | queue           | 1                   |

    * создать запрос
      | method | path         | body              |
      | POST   | /api/tickets | ticket.json |
    * добавить header
      | Content-Type | application/json |
    * отправить запрос
    * статус код 201
    * извлечь данные
      | id | $.id |
    * сравнить значения
      | ${id} | != | null |

    # Вторая часть теста - запрос тикета и проверка его данных
    * создать запрос
      | method | path               |
      | GET    | /api/tickets/${id} |
    * добавить header
      | accept        | application/json                               |
      | Authorization | Token ad9e96f7199e808dffc307832da5c3ee0a7351a2 |

    * отправить запрос
    * статус код 200
    * извлечь данные
      | resp_title           | $.title           |
      | resp_submitter_email | $.submitter_email |

    * сравнить значения
      | ${title}           | == | ${resp_title}           |
      | ${submitter_email} | == | ${resp_submitter_email} |