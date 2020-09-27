package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuGwE00 extends IVIMessage {
    private static final String TAG = "HuGwE00";
    public int HuTgSocQcChgSet = -1;
    public int HuTgSocScChgSet = -1;
    public int huEvWinterMode = -1;
    public int huTgSocGpsChgSet = -1;

    public HuGwE00 setHuEvWinterMode(int value) {
        this.huEvWinterMode = value;
        return this;
    }

    public HuGwE00 setHuTgSocScChgSet(int value) {
        this.HuTgSocScChgSet = value;
        return this;
    }

    public HuGwE00 setHuTgSocQcChgSet(int value) {
        this.HuTgSocQcChgSet = value;
        return this;
    }

    public HuGwE00 setHuTgSocGpsChgSet(int value) {
        this.huTgSocGpsChgSet = value;
        return this;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_GW_E_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 8) {
            Log.e(TAG, "Invalid data size. Expects 8, but " + len + " is given");
            return false;
        }
        this.huEvWinterMode = (b[2] >>> 0) & 3;
        this.HuTgSocScChgSet = (b[4] >>> 0) & 255;
        this.HuTgSocQcChgSet = (b[5] >>> 0) & 255;
        this.huTgSocGpsChgSet = (b[6] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[8];
        r[2] = (byte) ((this.huEvWinterMode & 3) << 0);
        r[4] = (byte) ((this.HuTgSocScChgSet & 255) << 0);
        r[5] = (byte) ((this.HuTgSocQcChgSet & 255) << 0);
        r[6] = (byte) ((this.huTgSocGpsChgSet & 255) << 0);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<HuGwE00(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.HU_GW_E_00.getID()));
        sbuf.append("): huEvWinterMode=0x");
        sbuf.append(Integer.toHexString(this.huEvWinterMode));
        sbuf.append("): HuTgSocScChgSet=0x");
        sbuf.append(Integer.toHexString(this.HuTgSocScChgSet));
        sbuf.append("), HuTgSocQcChgSet=0x");
        sbuf.append(Integer.toHexString(this.HuTgSocQcChgSet));
        sbuf.append("), huTgSocGpsChgSet=0x");
        sbuf.append(Integer.toHexString(this.huTgSocGpsChgSet));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.huEvWinterMode);
        out.writeInt(this.HuTgSocScChgSet);
        out.writeInt(this.HuTgSocQcChgSet);
        out.writeInt(this.huTgSocGpsChgSet);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.huEvWinterMode = in.readInt();
        this.HuTgSocScChgSet = in.readInt();
        this.HuTgSocQcChgSet = in.readInt();
        this.huTgSocGpsChgSet = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            HuGwE00 m = (HuGwE00) iviMessage;
            if (m.huEvWinterMode >= 0) {
                this.huEvWinterMode = m.huEvWinterMode;
            }
            if (m.HuTgSocScChgSet >= 0) {
                this.HuTgSocScChgSet = m.HuTgSocScChgSet;
            }
            if (m.HuTgSocQcChgSet >= 0) {
                this.HuTgSocQcChgSet = m.HuTgSocQcChgSet;
            }
            if (m.huTgSocGpsChgSet >= 0) {
                this.huTgSocGpsChgSet = m.huTgSocGpsChgSet;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.huEvWinterMode = 0;
        this.HuTgSocScChgSet = 0;
        this.HuTgSocQcChgSet = 0;
        this.huTgSocGpsChgSet = 0;
    }
}
