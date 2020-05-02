package kiacathost

import grails.testing.mixin.integration.Integration
import grails.gorm.transactions.Rollback
import spock.lang.Specification
import org.hibernate.SessionFactory

@Integration
@Rollback
class KiaCatServiceSpec extends Specification {

    KiaCatService kiaCatService
    SessionFactory sessionFactory

    private Long setupData() {
        // TODO: Populate valid domain instances and return a valid ID
        new KiaCat(catId: "a", registered: 123, lastSeen: 456).save(flush: true, failOnError: true)
        new KiaCat(catId: "b", registered: 123, lastSeen: 456).save(flush: true, failOnError: true)
        KiaCat kiaCat = new KiaCat(catId: "c", registered: 123, lastSeen: 456).save(flush: true, failOnError: true)
        new KiaCat(catId: "d", registered: 123, lastSeen: 456).save(flush: true, failOnError: true)
        new KiaCat(catId: "e", registered: 123, lastSeen: 456).save(flush: true, failOnError: true)
        kiaCat.id
    }

    void "test get"() {
        setupData()

        expect:
        kiaCatService.get(1) != null
    }

    void "test list"() {
        setupData()

        when:
        List<KiaCat> kiaCatList = kiaCatService.list(max: 2, offset: 2)

        then:
        kiaCatList.size() == 2
    }

    void "test count"() {
        setupData()

        expect:
        kiaCatService.count() == 5
    }

    void "test delete"() {
        Long kiaCatId = setupData()

        expect:
        kiaCatService.count() == 5

        when:
        kiaCatService.delete(kiaCatId)
        sessionFactory.currentSession.flush()

        then:
        kiaCatService.count() == 4
    }

    void "test save"() {
        when:
        KiaCat kiaCat = new KiaCat()
        kiaCat.catId = "a"
        kiaCat.registered = 123
        kiaCat.lastSeen = 456
        kiaCatService.save(kiaCat)

        then:
        kiaCat.id != null
    }
}
