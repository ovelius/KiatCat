package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class TmuCtrlObcWakeUp extends IVIMessage {
    private static final String TAG = "TmuCtrlObcWakeUp";
    public int obcWakeUp = -1;

    public static final class ObcWakeUp {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f340ON = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return MetaInfo.EXTRA_DISP_TYPE_OFF;
                case 1:
                    return MetaInfo.EXTRA_DISP_TYPE_ON;
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public TmuCtrlObcWakeUp setObcWakeUp(int value) {
        this.obcWakeUp = value;
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_CTRL_OBC_WAKE_UP.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len == 1) {
            return true;
        }
        Log.e(TAG, "Invalid data size. Expects 3, but " + len + " is given");
        return false;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[0] = (byte) (this.obcWakeUp & 255);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuCtrlObcWakeUp(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_CTRL_OBC_WAKE_UP.getID()));
        sbuf.append("): ObcWakeUp=0x");
        sbuf.append(Integer.toHexString(this.obcWakeUp));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.obcWakeUp);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.obcWakeUp = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuCtrlObcWakeUp m = (TmuCtrlObcWakeUp) iviMessage;
            if (m.obcWakeUp >= 0) {
                this.obcWakeUp = m.obcWakeUp;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.obcWakeUp = 7;
    }
}
