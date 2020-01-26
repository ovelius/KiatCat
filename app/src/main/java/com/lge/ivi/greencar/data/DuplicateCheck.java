package com.lge.ivi.greencar.data;

import android.text.format.Time;

public class DuplicateCheck {
    public int amMax;
    public int amMin;
    public int pmMax;
    public int pmMin;

    public DuplicateCheck() {
        Time time = new Time();
        time.hour = 23;
        time.minute = 30;
        this.pmMin = (int) time.toMillis(false);
        Time time2 = new Time();
        time2.hour = 23;
        time2.minute = 59;
        this.pmMax = (int) time2.toMillis(false);
        Time time3 = new Time();
        time3.hour = 0;
        time3.minute = 0;
        this.amMin = (int) time3.toMillis(false);
        Time time4 = new Time();
        time4.hour = 0;
        time4.minute = 30;
        this.amMax = (int) time4.toMillis(false);
    }
}
