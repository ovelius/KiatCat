package kiacathost

import org.junit.Assert

fun waitFor(millis : Long, condition : () -> Boolean) {
    val giveUpTime = System.currentTimeMillis() + millis
    while (true) {
        if (condition()) {
            break
        }
        Thread.sleep(5)
        if (System.currentTimeMillis() > giveUpTime) {
            Assert.assertTrue("Failed to wait for $condition in $millis", false)
            break
        }
    }
}