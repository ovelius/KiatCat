package kiacathost

class KiaCat {

    static constraints = {
        lastChargeData nullable:true
        chargeDataAge nullable:true
        owner nullable: true
    }

    Long registered
    Long lastSeen
    String catId
    String owner

    byte[] lastChargeData
    Date chargeDataAge
}
