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
        //new KiaCat(...).save(flush: true, failOnError: true)
        //new KiaCat(...).save(flush: true, failOnError: true)
        //KiaCat kiaCat = new KiaCat(...).save(flush: true, failOnError: true)
        //new KiaCat(...).save(flush: true, failOnError: true)
        //new KiaCat(...).save(flush: true, failOnError: true)
        assert false, "TODO: Provide a setupData() implementation for this generated test suite"
        //kiaCat.id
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
        assert false, "TODO: Verify the correct instances are returned"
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
        assert false, "TODO: Provide a valid instance to save"
        KiaCat kiaCat = new KiaCat()
        kiaCatService.save(kiaCat)

        then:
        kiaCat.id != null
    }
}
