package com.lge.ivi.message;

import com.lge.ivi.IVIMessage;
import android.os.Parcel;
import com.lge.ivi.eIVIMessage;

public final class TmuCtrlSleepTimerReset extends IVIMessage {
    private static final String TAG = "TmuCtrlSleepTimerReset";
    public int timer = -1;

    public TmuCtrlSleepTimerReset setTimer(int value) {
        this.timer = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMU_CTRL_SLEEP_TIMER_RESET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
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
        sbuf.append("<TmuCtrlSleepTimerReset(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_CTRL_SLEEP_TIMER_RESET.getID()));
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
            TmuCtrlSleepTimerReset m = (TmuCtrlSleepTimerReset) iviMessage;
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
