package studyplanner

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.telegram.telegrambots.bots.TelegramLongPollingBot
import org.telegram.telegrambots.meta.api.methods.send.SendMessage
import org.telegram.telegrambots.meta.api.objects.Update

@Service
class StudyPlannerBot : TelegramLongPollingBot() {

    @Value("\${telegram.botName}")
    private lateinit var botName: String

    @Value("\${telegram.token}")
    private lateinit var token: String

    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    override fun getBotUsername(): String = botName

    override fun getBotToken(): String = token

    override fun onUpdateReceived(update: Update?) {
        if (update == null || !update.hasMessage() || !update.message.hasText()) return

        val message = update.message
        val chatId = message.chatId.toString()
        val text = message.text.trim()

        println(">>> UPDATE ALINDI chatId=$chatId text='$text'")

        val response = handleCommand(text)
        sendText(chatId, response)
    }

    private fun handleCommand(text: String): String {
        return when {
            text == "/start" -> """
            Здравствуйте! Я — ваш бот-планировщик учебных задач.
            Используйте команду /add <задача>, чтобы добавить новую задачу,
            и /list, чтобы посмотреть список всех задач.
        """.trimIndent()

            text == "/help" -> """
            Доступные команды:
/add <задача> — добавить новую задачу
/list — показать все задачи
/done <id> — отметить задачу как выполненную
/delete <id> — удалить задачу
/clear — удалить все задачи
        """.trimIndent()


            text == "/add" -> "Пожалуйста, укажите текст задачи после команды /add."

            // /add + metin
            text.startsWith("/add ") -> {
                val taskText = text.removePrefix("/add ").trim()
                if (taskText.isEmpty()) {
                    "Пожалуйста, укажите текст задачи после команды /add."
                } else {
                    val task = Task(nextId++, taskText)
                    tasks.add(task)
                    "Задача №${task.id} добавлена: ${task.text}"
                }
            }

            text == "/list" -> {
                if (tasks.isEmpty()) {
                    "У вас пока нет задач. Используйте команду /add, чтобы добавить первую задачу."
                } else {
                    val lines = tasks.map { t ->
                        val status = if (t.done) "[x]" else "[ ]"
                        "${t.id}. $status ${t.text}"
                    }
                    "Ваши задачи:\n" + lines.joinToString("\n")
                }
            }

            text.startsWith("/done ") -> {
                val idStr = text.removePrefix("/done ").trim()
                val id = idStr.toIntOrNull()
                if (id == null) {
                    "Пожалуйста, укажите корректный номер задачи после команды /done."
                } else {
                    val task = tasks.find { it.id == id }
                    if (task == null) {
                        "Неверный идентификатор задачи."
                    } else {
                        task.done = true
                        "Задача №$id отмечена как выполненная."
                    }
                }
            }

            text.startsWith("/delete ") -> {
                val idStr = text.removePrefix("/delete ").trim()
                val id = idStr.toIntOrNull()
                if (id == null) {
                    "Пожалуйста, укажите корректный номер задачи после команды /delete."
                } else {
                    val removed = tasks.removeIf { it.id == id }
                    if (removed) {
                        "Задача №$id удалена."
                    } else {
                        "Неверный идентификатор задачи."
                    }
                }
            }

            text == "/clear" -> {
                tasks.clear()
                "Все задачи удалены."
            }

            else -> {
                "Неизвестная команда. Используйте /help, чтобы посмотреть список доступных команд."
            }
        }
    }

    private fun sendText(chatId: String, text: String) {
        val message = SendMessage(chatId, text)
        execute(message)
    }
}
