package kiacathost

class MessageNotes {

    Long messageId
    String notes
    static constraints = {
    }

    String toString() {
        return "Note on $messageId: $notes"
    }
}
