package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuCtrlTeleAppBootComplete extends IVIMessage {
    private static final String TAG = "TmuCtrlTeleAppBC";
    public int BootComplete = -1;

    public static final class BOOTComplete {
        public static final int NONE = 0;
        public static final int VCRM_BOOT_COMPLETE = 2;
        public static final int VRM_BOOT_COMPLETE = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "NONE";
                case 1:
                    return "VRM_BOOT_COMPLETE";
                case 2:
                    return "VCRM_BOOT_COMPLETE";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public TmuCtrlTeleAppBootComplete setBootComplete(int value) {
        this.BootComplete = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMU_CTRL_TELE_APP_BOOT_COMPLETE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
            Log.e(TAG, "Invalid data size. Expects 1, but " + b.length + " is given");
            return false;
        }
        this.BootComplete = (b[0] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[2];
        r[0] = (byte) (this.BootComplete & 255);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuCtrlTeleAppBootComplete(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_CTRL_TELE_APP_BOOT_COMPLETE.getID()));
        sbuf.append("): TMU Service=0x");
        sbuf.append(Integer.toHexString(this.BootComplete));
        sbuf.append("(");
        sbuf.append(BOOTComplete.valueToString(this.BootComplete));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.BootComplete);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.BootComplete = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuCtrlTeleAppBootComplete m = (TmuCtrlTeleAppBootComplete) iviMessage;
            if (m.BootComplete >= 0) {
                this.BootComplete = m.BootComplete;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.BootComplete = 0;
    }
}
