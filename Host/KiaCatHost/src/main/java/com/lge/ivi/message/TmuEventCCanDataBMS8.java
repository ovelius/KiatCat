package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;
import com.lge.ivi.message.CanCluPe02Evt.TbtDisplayType;

public final class TmuEventCCanDataBMS8 extends IVIMessage {
    private static final String TAG = "TmuEventCCanDataBMS8";
    public int CanID1 = -1;
    public int CanID2 = -1;
    public int CrBmsBatIA = -1;
    public int CrBmsBatMaxCelV = -1;
    public int CrBmsBatMaxTempC = -1;
    public int CrBmsBatMinCelV = -1;
    public int CrBmsBatMinTempC = -1;
    public int CrBmsDiagGroup = -1;
    public int CrBmsFanSpdStp = -1;
    public int CrBmsSubFanSpd = -1;
    public byte[] rawData;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS8.getID();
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
        this.CrBmsBatMinCelV = (b[2] >>> 0) & 255;
        this.CrBmsBatMaxCelV = (b[3] >>> 0) & 255;
        this.CrBmsBatIA = ((b[5] >>> 0) & 255) << 8;
        this.CrBmsBatIA |= ((b[4] >>> 0) & 255) << 0;
        this.CrBmsBatMinTempC = (b[6] >>> 0) & 255;
        this.CrBmsBatMaxTempC = (b[7] >>> 0) & 255;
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
        r[2] = (byte) (this.CrBmsBatMinCelV & 255);
        r[3] = (byte) (this.CrBmsBatMaxCelV & 255);
        r[4] = (byte) ((this.CrBmsBatIA >>> 0) & 255);
        r[5] = (byte) ((this.CrBmsBatIA >>> 8) & 255);
        r[6] = (byte) (this.CrBmsBatMinTempC & 255);
        r[7] = (byte) (this.CrBmsBatMaxTempC & 255);
        r[8] = (byte) ((this.CrBmsSubFanSpd & 15) << 4);
        r[8] = (byte) (r[8] | ((byte) ((this.CrBmsFanSpdStp & 15) << 0)));
        r[9] = (byte) (this.CrBmsDiagGroup & 255);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuEventCCanDataBMS8(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS8.getID()));
        sbuf.append("): CanID1=0x");
        sbuf.append(Integer.toHexString(this.CanID1));
        sbuf.append(", CanID2=0x");
        sbuf.append(Integer.toHexString(this.CanID2));
        sbuf.append(", CrBmsBatMinCelV=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatMinCelV));
        sbuf.append(", CrBmsBatMaxCelV=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatMaxCelV));
        sbuf.append(", CrBmsBatIA=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatIA));
        sbuf.append(", CrBmsBatMinTempC=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatMinTempC));
        sbuf.append(", CrBmsBatMaxTempC=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatMaxTempC));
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
        out.writeInt(this.CrBmsBatMinCelV);
        out.writeInt(this.CrBmsBatMaxCelV);
        out.writeInt(this.CrBmsBatIA);
        out.writeInt(this.CrBmsBatMinTempC);
        out.writeInt(this.CrBmsBatMaxTempC);
        out.writeInt(this.CrBmsSubFanSpd);
        out.writeInt(this.CrBmsFanSpdStp);
        out.writeInt(this.CrBmsDiagGroup);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.CanID1 = in.readInt();
        this.CanID2 = in.readInt();
        this.CrBmsBatMinCelV = in.readInt();
        this.CrBmsBatMaxCelV = in.readInt();
        this.CrBmsBatIA = in.readInt();
        this.CrBmsBatMinTempC = in.readInt();
        this.CrBmsBatMaxTempC = in.readInt();
        this.CrBmsSubFanSpd = in.readInt();
        this.CrBmsFanSpdStp = in.readInt();
        this.CrBmsDiagGroup = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuEventCCanDataBMS8 m = (TmuEventCCanDataBMS8) iviMessage;
            if (m.CanID1 >= 0) {
                this.CanID1 = m.CanID1;
            }
            if (m.CanID2 >= 0) {
                this.CanID2 = m.CanID2;
            }
            if (m.CrBmsBatMinCelV >= 0) {
                this.CrBmsBatMinCelV = m.CrBmsBatMinCelV;
            }
            if (m.CrBmsBatMaxCelV >= 0) {
                this.CrBmsBatMaxCelV = m.CrBmsBatMaxCelV;
            }
            if (m.CrBmsBatIA >= 0) {
                this.CrBmsBatIA = m.CrBmsBatIA;
            }
            if (m.CrBmsBatMinTempC >= 0) {
                this.CrBmsBatMinTempC = m.CrBmsBatMinTempC;
            }
            if (m.CrBmsBatMaxTempC >= 0) {
                this.CrBmsBatMaxTempC = m.CrBmsBatMaxTempC;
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
        this.CrBmsBatMinCelV = 0;
        this.CrBmsBatMaxCelV = 0;
        this.CrBmsBatIA = 0;
        this.CrBmsBatMinTempC = 0;
        this.CrBmsBatMaxTempC = 0;
        this.CrBmsSubFanSpd = 0;
        this.CrBmsFanSpdStp = 0;
        this.CrBmsDiagGroup = 0;
    }
}
