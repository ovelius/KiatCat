package kiacathost

import grails.gorm.transactions.Transactional
import groovy.transform.CompileStatic
import groovy.util.logging.Slf4j
import org.springframework.scheduling.annotation.Scheduled

@Slf4j
@CompileStatic
class ConnectionService {
    static lazyInit = false

    CatService catService

    // Ping every 3 minutes.
    @Scheduled(fixedDelay = 180000L, initialDelay = 180000L)
    void threeMinutePing() {
        log.info "Running"
        CatServerSocket socket = catService.getServer()
        try {
            socket.allConnections.each {
                try {
                    socket.sendPing(it.key)
                } catch (Exception e) {
                    log.error("Failed to ping connection", e)
                }
            }
        } catch (Exception e) {
            log.error("Failed to get connections", e)
        }
    }
}
