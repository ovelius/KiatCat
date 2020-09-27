package com.lge.ivi.message;

import android.os.Parcel;

import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuCtrlActiveCarStatus extends IVIMessage {
    private static final String TAG = "TmuCtrlActiveCarStatus";
    public int status = -1;

    public static final class Status {
        public static final int END = 0;
        public static final int START = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "END";
                case 1:
                    return "START";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public TmuCtrlActiveCarStatus setStatus(int value) {
        this.status = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMU_CTRL_ACTIVE_CAR_STATUS.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
            return false;
        }
        this.status = (b[0] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.status & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuCtrlActiveCarStatus(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_CTRL_ACTIVE_CAR_STATUS.getID()));
        sbuf.append("): status=0x");
        sbuf.append(Integer.toHexString(this.status));
        sbuf.append("(");
        sbuf.append(Status.valueToString(this.status));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.status);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.status = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuCtrlActiveCarStatus m = (TmuCtrlActiveCarStatus) iviMessage;
            if (m.status >= 0) {
                this.status = m.status;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.status = 0;
    }
}
