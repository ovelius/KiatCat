package com.lge.ivi.message;

import android.os.Parcel;

import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuCtrlActiveCarStatusResponse extends IVIMessage {
    private static final String TAG = "TmuCtrlActiveCarStatusResponse";
    public int ack = -1;

    public static final class Ack {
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

    public TmuCtrlActiveCarStatusResponse setAck(int value) {
        this.ack = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMU_CTRL_ACTIVE_CAR_STATUS_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
            return false;
        }
        this.ack = (b[0] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.ack & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuCtrlActiveCarStatusResponse(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_CTRL_ACTIVE_CAR_STATUS_RESPONSE.getID()));
        sbuf.append("): ack=0x");
        sbuf.append(Integer.toHexString(this.ack));
        sbuf.append("(");
        sbuf.append(Ack.valueToString(this.ack));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.ack);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.ack = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuCtrlActiveCarStatusResponse m = (TmuCtrlActiveCarStatusResponse) iviMessage;
            if (m.ack >= 0) {
                this.ack = m.ack;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.ack = 0;
    }
}
