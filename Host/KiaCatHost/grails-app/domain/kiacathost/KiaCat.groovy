package kiacathost

class KiaCat {

    static constraints = {
        offlineData nullable:true
        chargeDataAge nullable:true
        owner nullable: true
    }

    static mapping = {
        offlineData column: 'offline_data', sqlType: 'longblob'
    }

    Long registered
    Long lastSeen
    String catId
    String owner

    byte[] offlineData
    Date chargeDataAge
}
