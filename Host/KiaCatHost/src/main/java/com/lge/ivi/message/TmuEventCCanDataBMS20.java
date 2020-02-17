package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;
import com.lge.ivi.message.CanCluPe02Evt.TbtDisplayType;

public final class TmuEventCCanDataBMS20 extends IVIMessage {
    private static final String TAG = "TmuEventCCanDataBMS20";
    public int CanID1 = -1;
    public int CanID2 = -1;
    public int CrBmsBatMaxCel_V = -1;
    public int CrBmsBatMaxTemp_C = -1;
    public int CrBmsBatMinCel_V = -1;
    public int CrBmsBatMinTemp_C = -1;
    public int CrBmsBatl_A = -1;
    public int CrBmsDiagGroup = -1;
    public int CrBmsFanSpdStp = -1;
    public int CrBmsSubFanSpd = -1;
    public byte[] rawData;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS20.getID();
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
        this.CrBmsBatMinCel_V = (b[2] >>> 0) & 255;
        this.CrBmsBatMaxCel_V = (b[3] >>> 0) & 255;
        this.CrBmsBatl_A = ((b[4] >>> 0) & 255) << 0;
        this.CrBmsBatl_A |= ((b[5] >>> 0) & 255) << 8;
        this.CrBmsBatMinTemp_C = (b[6] >>> 0) & 255;
        this.CrBmsBatMaxTemp_C = (b[7] >>> 0) & 255;
        this.CrBmsSubFanSpd = (b[8] >>> 4) & 15;
        this.CrBmsFanSpdStp = (b[8] >>> 0) & 15;
        this.CrBmsDiagGroup = (b[9] >>> 0) & 255;
        this.rawData = b;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[10];
        r[0] = (byte) (this.CanID1 & 255);
        r[1] = (byte) (this.CanID2 & 255);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuEventCCanDataBMS20(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS20.getID()));
        sbuf.append("): CanID1=0x");
        sbuf.append(Integer.toHexString(this.CanID1));
        sbuf.append(", CanID2=0x");
        sbuf.append(Integer.toHexString(this.CanID2));
        sbuf.append(", CrBmsBatMinCel_V=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatMinCel_V));
        sbuf.append(", CrBmsBatMaxCel_V=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatMaxCel_V));
        sbuf.append(", CrBmsBatl_A=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatl_A));
        sbuf.append(", CrBmsBatMinTemp_C=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatMinTemp_C));
        sbuf.append(", CrBmsBatMaxTemp_C=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatMaxTemp_C));
        sbuf.append(", CrBmsSubFanSpd=0x");
        sbuf.append(Integer.toHexString(this.CrBmsSubFanSpd));
        sbuf.append(", CrBmsFanSpdStp=0x");
        sbuf.append(Integer.toHexString(this.CrBmsFanSpdStp));
        sbuf.append(", CrBmsDiagGroup=0x");
        sbuf.append(Integer.toHexString(this.CrBmsDiagGroup));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.CanID1);
        out.writeInt(this.CanID2);
        out.writeInt(this.CrBmsBatMinCel_V);
        out.writeInt(this.CrBmsBatMaxCel_V);
        out.writeInt(this.CrBmsBatl_A);
        out.writeInt(this.CrBmsBatMinTemp_C);
        out.writeInt(this.CrBmsBatMaxTemp_C);
        out.writeInt(this.CrBmsSubFanSpd);
        out.writeInt(this.CrBmsFanSpdStp);
        out.writeInt(this.CrBmsDiagGroup);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.CanID1 = in.readInt();
        this.CanID2 = in.readInt();
        this.CrBmsBatMinCel_V = in.readInt();
        this.CrBmsBatMaxCel_V = in.readInt();
        this.CrBmsBatl_A = in.readInt();
        this.CrBmsBatMinTemp_C = in.readInt();
        this.CrBmsBatMaxTemp_C = in.readInt();
        this.CrBmsSubFanSpd = in.readInt();
        this.CrBmsFanSpdStp = in.readInt();
        this.CrBmsDiagGroup = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuEventCCanDataBMS20 m = (TmuEventCCanDataBMS20) iviMessage;
            if (m.CanID1 >= 0) {
                this.CanID1 = m.CanID1;
            }
            if (m.CanID2 >= 0) {
                this.CanID2 = m.CanID2;
            }
            if (m.CrBmsBatMinCel_V >= 0) {
                this.CrBmsBatMinCel_V = m.CrBmsBatMinCel_V;
            }
            if (m.CrBmsBatMaxCel_V >= 0) {
                this.CrBmsBatMaxCel_V = m.CrBmsBatMaxCel_V;
            }
            if (m.CrBmsBatl_A >= 0) {
                this.CrBmsBatl_A = m.CrBmsBatl_A;
            }
            if (m.CrBmsBatMinTemp_C >= 0) {
                this.CrBmsBatMinTemp_C = m.CrBmsBatMinTemp_C;
            }
            if (m.CrBmsBatMaxTemp_C >= 0) {
                this.CrBmsBatMaxTemp_C = m.CrBmsBatMaxTemp_C;
            }
            if (m.CrBmsSubFanSpd >= 0) {
                this.CrBmsSubFanSpd = m.CrBmsSubFanSpd;
            }
            if (m.CrBmsFanSpdStp >= 0) {
                this.CrBmsFanSpdStp = m.CrBmsFanSpdStp;
            }
            if (m.CrBmsDiagGroup >= 0) {
                this.CrBmsDiagGroup = m.CrBmsDiagGroup;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.CanID1 = 5;
        this.CanID2 = TbtDisplayType.MAIN_ROAD_ENTRANCE_R;
        this.CrBmsBatMinCel_V = 0;
        this.CrBmsBatMaxCel_V = 0;
        this.CrBmsBatl_A = 0;
        this.CrBmsBatMinTemp_C = 0;
        this.CrBmsBatMaxTemp_C = 0;
        this.CrBmsSubFanSpd = 0;
        this.CrBmsFanSpdStp = 0;
        this.CrBmsDiagGroup = 0;
    }
}
