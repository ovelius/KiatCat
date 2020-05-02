package kiacathost

class PendingMessage {
    String catId
    byte[] messageData
    Integer transactionId

    static mapping = {
        id name: 'transactionId'
    }

    static constraints = {
        catId blank:false
        messageData size: 1..3000, blank: false
    }
}
