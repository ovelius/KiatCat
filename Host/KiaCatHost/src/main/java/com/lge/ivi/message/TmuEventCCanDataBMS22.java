package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuEventCCanDataBMS22 extends IVIMessage {
    private static final String TAG = "TmuEventCCanDataBMS22";
    public int CanID1 = -1;
    public int CanID2 = -1;
    public int CrBmsBatTotV_V = -1;
    public int CrBmsSwVersion = -1;
    public byte[] rawData;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS22.getID();
    }

    public boolean isCan() {
        return true;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 10) {
            Log.e(TAG, "Invalid data size. Expects 10, but " + b.length + " is given");
            return false;
        }
        this.CanID1 = (b[0] >>> 0) & 255;
        this.CanID2 = (b[1] >>> 0) & 255;
        this.CrBmsSwVersion = ((b[3] >>> 0) & 255) << 8;
        this.CrBmsSwVersion |= ((b[2] >>> 0) & 255) << 0;
        this.CrBmsBatTotV_V = ((b[4] >>> 0) & 255) << 8;
        this.CrBmsBatTotV_V |= ((b[5] >>> 0) & 255) << 0;
        this.rawData = b;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[10];
        r[0] = (byte) (this.CanID1 & 255);
        r[1] = (byte) (this.CanID2 & 255);
        r[2] = (byte) (((this.CrBmsSwVersion >>> 8) & 255) << 0);
        r[3] = (byte) ((this.CrBmsSwVersion & 255) << 0);
        r[4] = (byte) (((this.CrBmsBatTotV_V >>> 8) & 255) << 0);
        r[5] = (byte) ((this.CrBmsBatTotV_V & 255) << 0);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuEventCCanDataBMS22(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS22.getID()));
        sbuf.append("): CanID1=0x");
        sbuf.append(Integer.toHexString(this.CanID1));
        sbuf.append(", CanID2=0x");
        sbuf.append(Integer.toHexString(this.CanID2));
        sbuf.append(", CrBmsSwVersion=0x");
        sbuf.append(Integer.toHexString(this.CrBmsSwVersion));
        sbuf.append(", CrBmsBatTotV_V=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatTotV_V));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.CanID1);
        out.writeInt(this.CanID2);
        out.writeInt(this.CrBmsSwVersion);
        out.writeInt(this.CrBmsBatTotV_V);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.CanID1 = in.readInt();
        this.CanID2 = in.readInt();
        this.CrBmsSwVersion = in.readInt();
        this.CrBmsBatTotV_V = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuEventCCanDataBMS22 m = (TmuEventCCanDataBMS22) iviMessage;
            if (m.CanID1 >= 0) {
                this.CanID1 = m.CanID1;
            }
            if (m.CanID2 >= 0) {
                this.CanID2 = m.CanID2;
            }
            if (m.CrBmsSwVersion >= 0) {
                this.CrBmsSwVersion = m.CrBmsSwVersion;
            }
            if (m.CrBmsBatTotV_V >= 0) {
                this.CrBmsBatTotV_V = m.CrBmsBatTotV_V;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.CanID1 = 5;
        this.CanID2 = 241;
        this.CrBmsSwVersion = 0;
        this.CrBmsBatTotV_V = 0;
    }
}
