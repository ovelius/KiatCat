package kiacathost

import grails.gorm.services.Service

@Service(KiaCat)
interface KiaCatService {

    KiaCat get(Serializable id)

    List<KiaCat> list(Map args)

    Long count()

    void delete(Serializable id)

    KiaCat save(KiaCat kiaCat)

}