package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuEventCCanDataBMS5 extends IVIMessage {
    private static final String TAG = "TmuEventCCanDataBMS5";
    public int CanID1 = -1;
    public int CanID2 = -1;
    public int CrBmsBatTotVV = -1;
    public int CrBmsDisplaySoc = -1;
    public int CrBmsScChgRemainedTime_120V = -1;
    public int CrBmsScChgRemainedTime_240V = -1;
    public int CrBmsSubInlet = -1;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS5.getID();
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
        this.CrBmsBatTotVV = ((b[3] >>> 0) & 255) << 8;
        this.CrBmsBatTotVV |= ((b[2] >>> 0) & 255) << 0;
        this.CrBmsSubInlet = (b[4] >>> 0) & 255;
        this.CrBmsScChgRemainedTime_120V = ((b[6] >>> 0) & 255) << 8;
        this.CrBmsScChgRemainedTime_120V |= ((b[5] >>> 0) & 255) << 0;
        this.CrBmsDisplaySoc = (b[7] >>> 0) & 255;
        this.CrBmsScChgRemainedTime_240V = ((b[9] >>> 0) & 255) << 8;
        this.CrBmsScChgRemainedTime_240V |= ((b[8] >>> 0) & 255) << 0;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[10];
        r[0] = (byte) (this.CanID1 & 255);
        r[1] = (byte) (this.CanID2 & 255);
        r[2] = (byte) ((this.CrBmsBatTotVV >>> 0) & 255);
        r[3] = (byte) ((this.CrBmsBatTotVV >>> 8) & 255);
        r[4] = (byte) (this.CrBmsSubInlet & 255);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuEventCCanDataBMS5(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS5.getID()));
        sbuf.append("): CanID1=0x");
        sbuf.append(Integer.toHexString(this.CanID1));
        sbuf.append(", CanID2=0x");
        sbuf.append(Integer.toHexString(this.CanID2));
        sbuf.append(", CrBmsBatTotVV=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatTotVV));
        sbuf.append(", CrBmsSubInlet=0x");
        sbuf.append(Integer.toHexString(this.CrBmsSubInlet));
        sbuf.append(", CrBmsScChgRemainedTime_120V=0x");
        sbuf.append(Integer.toHexString(this.CrBmsScChgRemainedTime_120V));
        sbuf.append(", CrBmsDisplaySoc=0x");
        sbuf.append(Integer.toHexString(this.CrBmsDisplaySoc));
        sbuf.append(", CrBmsScChgRemainedTime_240V=0x");
        sbuf.append(Integer.toHexString(this.CrBmsScChgRemainedTime_240V));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.CanID1);
        out.writeInt(this.CanID2);
        out.writeInt(this.CrBmsBatTotVV);
        out.writeInt(this.CrBmsSubInlet);
        out.writeInt(this.CrBmsScChgRemainedTime_120V);
        out.writeInt(this.CrBmsDisplaySoc);
        out.writeInt(this.CrBmsScChgRemainedTime_240V);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.CanID1 = in.readInt();
        this.CanID2 = in.readInt();
        this.CrBmsBatTotVV = in.readInt();
        this.CrBmsSubInlet = in.readInt();
        this.CrBmsScChgRemainedTime_120V = in.readInt();
        this.CrBmsDisplaySoc = in.readInt();
        this.CrBmsScChgRemainedTime_240V = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuEventCCanDataBMS5 m = (TmuEventCCanDataBMS5) iviMessage;
            if (m.CanID1 >= 0) {
                this.CanID1 = m.CanID1;
            }
            if (m.CanID2 >= 0) {
                this.CanID2 = m.CanID2;
            }
            if (m.CrBmsBatTotVV >= 0) {
                this.CrBmsBatTotVV = m.CrBmsBatTotVV;
            }
            if (m.CrBmsSubInlet >= 0) {
                this.CrBmsSubInlet = m.CrBmsSubInlet;
            }
            if (m.CrBmsScChgRemainedTime_120V >= 0) {
                this.CrBmsScChgRemainedTime_120V = m.CrBmsScChgRemainedTime_120V;
            }
            if (m.CrBmsDisplaySoc >= 0) {
                this.CrBmsDisplaySoc = m.CrBmsDisplaySoc;
            }
            if (m.CrBmsScChgRemainedTime_240V >= 0) {
                this.CrBmsScChgRemainedTime_240V = m.CrBmsScChgRemainedTime_240V;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.CanID1 = 5;
        this.CanID2 = 136;
        this.CrBmsBatTotVV = 0;
        this.CrBmsSubInlet = 0;
        this.CrBmsScChgRemainedTime_120V = 0;
        this.CrBmsDisplaySoc = 0;
        this.CrBmsScChgRemainedTime_240V = 0;
    }
}
