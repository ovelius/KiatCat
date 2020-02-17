package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EventCpuBootTimer extends IVIMessage {
    private static final String TAG = "EventCpuBootTimer";
    public int timer = -1;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.EVENT_CPU_BOOT_TIMER.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
            Log.e(TAG, "Invalid data size. Expects 1, but " + b.length + " is given");
            return false;
        }
        this.timer = (b[0] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.timer & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<EventCpuBootTimer(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.EVENT_CPU_BOOT_TIMER.getID()));
        sbuf.append("): timer=0x");
        sbuf.append(Integer.toHexString(this.timer));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.timer);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.timer = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            EventCpuBootTimer m = (EventCpuBootTimer) iviMessage;
            if (m.timer >= 0) {
                this.timer = m.timer;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.timer = 0;
    }
}
