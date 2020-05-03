package kiacathost

class PendingMessage implements Serializable {
    String catId
    byte[] messageData
    Integer transactionId

    static mapping = {
        id composite: ['catId', 'transactionId']
    }

    static constraints = {
        catId blank:false
        messageData size: 1..3000, blank: false
    }

    @Override
    int hashCode() {
        return catId.hashCode() + transactionId.hashCode()
    }

    @Override
    boolean equals(Object obj) {
        if (obj instanceof PendingMessage) {
            return obj.catId == this.catId && obj.transactionId == this.transactionId
        }
        return false
    }
}
