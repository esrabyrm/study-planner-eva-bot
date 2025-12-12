package studyplanner

import jakarta.annotation.PostConstruct
import org.springframework.stereotype.Component
import org.telegram.telegrambots.meta.TelegramBotsApi
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession

@Component
class TelegramBotInitializer(
    private val studyPlannerBot: StudyPlannerBot
) {

    @PostConstruct
    fun init() {
        println(">>> TelegramBotInitializer: bot kaydı başlatılıyor...")
        val botsApi = TelegramBotsApi(DefaultBotSession::class.java)
        botsApi.registerBot(studyPlannerBot)
        println(">>> TelegramBotInitializer: bot kaydı TAMAMLANDI.")
    }
}
