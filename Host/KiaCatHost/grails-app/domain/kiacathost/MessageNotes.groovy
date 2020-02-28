package kiacathost

class MessageNotes {

    Long messageId
    Boolean notInteresting
    String notes
    static constraints = {
        notes maxSize: 2048
    }

    String toString() {
        return "Note on $messageId: $notes"
    }
}
