package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;
import com.lge.ivi.message.CanCluPe02Evt.TbtDisplayType;

public final class TmuEventCCanDataBMS9 extends IVIMessage {
    private static final String TAG = "TmuEventCCanDataBMS9";
    public int CanID1 = -1;
    public int CanID2 = -1;
    public int CfBmsChgFinishedForOBC = -1;
    public int CfBmsChgSts = -1;
    public int CfBmsFlt = -1;
    public int CfBmsMilReq = -1;
    public int CfBmsNormalChgForOBC = -1;
    public int CfBmsServiceLamp = -1;
    public int CfBmsStdCha = -1;
    public int CfBmsStdCha_120V = -1;
    public int CrBmsDiagMonitor = -1;
    public int CrBmsInletC = -1;
    public int CrBmsObcCmdCurrtA = -1;
    public int CrBmsScChgRemainedTimeMin = -1;
    public int CrBmsSocPc = -1;
    public byte[] rawData;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS9.getID();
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
        this.CfBmsNormalChgForOBC = (b[3] >>> 6) & 3;
        this.CfBmsChgSts = (b[3] >>> 5) & 1;
        this.CfBmsMilReq = (b[3] >>> 4) & 1;
        this.CfBmsStdCha = (b[3] >>> 3) & 1;
        this.CfBmsStdCha_120V = (b[3] >>> 2) & 1;
        this.CfBmsFlt = (b[3] >>> 1) & 1;
        this.CfBmsServiceLamp = (b[3] >>> 0) & 1;
        this.CrBmsSocPc = (b[4] >>> 0) & 255;
        this.CrBmsInletC = (b[5] >>> 0) & 255;
        this.CfBmsChgFinishedForOBC = (b[6] >>> 4) & 1;
        this.CrBmsDiagMonitor = (b[6] >>> 0) & 15;
        this.CrBmsObcCmdCurrtA = (b[7] >>> 0) & 255;
        this.CrBmsScChgRemainedTimeMin = ((b[9] >>> 0) & 255) << 8;
        this.CrBmsScChgRemainedTimeMin |= ((b[8] >>> 0) & 255) << 0;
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
        sbuf.append("<TmuEventCCanDataBMS9(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS9.getID()));
        sbuf.append("): CanID1=0x");
        sbuf.append(Integer.toHexString(this.CanID1));
        sbuf.append(", CanID2=0x");
        sbuf.append(Integer.toHexString(this.CanID2));
        sbuf.append(", CfBmsNormalChgForOBC=0x");
        sbuf.append(Integer.toHexString(this.CfBmsNormalChgForOBC));
        sbuf.append(", CfBmsChgSts=0x");
        sbuf.append(Integer.toHexString(this.CfBmsChgSts));
        sbuf.append(", CfBmsMilReq=0x");
        sbuf.append(Integer.toHexString(this.CfBmsMilReq));
        sbuf.append(", CfBmsStdCha=0x");
        sbuf.append(Integer.toHexString(this.CfBmsStdCha));
        sbuf.append(", CfBmsStdCha_120V=0x");
        sbuf.append(Integer.toHexString(this.CfBmsStdCha_120V));
        sbuf.append(", CfBmsFlt=0x");
        sbuf.append(Integer.toHexString(this.CfBmsFlt));
        sbuf.append(", CfBmsServiceLamp=0x");
        sbuf.append(Integer.toHexString(this.CfBmsServiceLamp));
        sbuf.append(", CrBmsSocPc=0x");
        sbuf.append(Integer.toHexString(this.CrBmsSocPc));
        sbuf.append(", CrBmsInletC=0x");
        sbuf.append(Integer.toHexString(this.CrBmsInletC));
        sbuf.append(", CfBmsChgFinishedForOBC=0x");
        sbuf.append(Integer.toHexString(this.CfBmsChgFinishedForOBC));
        sbuf.append(", CrBmsDiagMonitor=0x");
        sbuf.append(Integer.toHexString(this.CrBmsDiagMonitor));
        sbuf.append(", CrBmsObcCmdCurrtA=0x");
        sbuf.append(Integer.toHexString(this.CrBmsObcCmdCurrtA));
        sbuf.append(", CrBmsScChgRemainedTimeMin=0x");
        sbuf.append(Integer.toHexString(this.CrBmsScChgRemainedTimeMin));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.CanID1);
        out.writeInt(this.CanID2);
        out.writeInt(this.CfBmsNormalChgForOBC);
        out.writeInt(this.CfBmsChgSts);
        out.writeInt(this.CfBmsMilReq);
        out.writeInt(this.CfBmsStdCha);
        out.writeInt(this.CfBmsStdCha_120V);
        out.writeInt(this.CfBmsFlt);
        out.writeInt(this.CfBmsServiceLamp);
        out.writeInt(this.CrBmsSocPc);
        out.writeInt(this.CrBmsInletC);
        out.writeInt(this.CfBmsChgFinishedForOBC);
        out.writeInt(this.CrBmsDiagMonitor);
        out.writeInt(this.CrBmsObcCmdCurrtA);
        out.writeInt(this.CrBmsScChgRemainedTimeMin);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.CanID1 = in.readInt();
        this.CanID2 = in.readInt();
        this.CfBmsNormalChgForOBC = in.readInt();
        this.CfBmsChgSts = in.readInt();
        this.CfBmsMilReq = in.readInt();
        this.CfBmsStdCha = in.readInt();
        this.CfBmsStdCha_120V = in.readInt();
        this.CfBmsFlt = in.readInt();
        this.CfBmsServiceLamp = in.readInt();
        this.CrBmsSocPc = in.readInt();
        this.CrBmsInletC = in.readInt();
        this.CfBmsChgFinishedForOBC = in.readInt();
        this.CrBmsDiagMonitor = in.readInt();
        this.CrBmsObcCmdCurrtA = in.readInt();
        this.CrBmsScChgRemainedTimeMin = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuEventCCanDataBMS9 m = (TmuEventCCanDataBMS9) iviMessage;
            if (m.CanID1 >= 0) {
                this.CanID1 = m.CanID1;
            }
            if (m.CanID2 >= 0) {
                this.CanID2 = m.CanID2;
            }
            if (m.CfBmsNormalChgForOBC >= 0) {
                this.CfBmsNormalChgForOBC = m.CfBmsNormalChgForOBC;
            }
            if (m.CfBmsChgSts >= 0) {
                this.CfBmsChgSts = m.CfBmsChgSts;
            }
            if (m.CfBmsMilReq >= 0) {
                this.CfBmsMilReq = m.CfBmsMilReq;
            }
            if (m.CfBmsStdCha >= 0) {
                this.CfBmsStdCha = m.CfBmsStdCha;
            }
            if (m.CfBmsStdCha_120V >= 0) {
                this.CfBmsStdCha_120V = m.CfBmsStdCha_120V;
            }
            if (m.CfBmsFlt >= 0) {
                this.CfBmsFlt = m.CfBmsFlt;
            }
            if (m.CfBmsServiceLamp >= 0) {
                this.CfBmsServiceLamp = m.CfBmsServiceLamp;
            }
            if (m.CrBmsSocPc >= 0) {
                this.CrBmsSocPc = m.CrBmsSocPc;
            }
            if (m.CrBmsInletC >= 0) {
                this.CrBmsInletC = m.CrBmsInletC;
            }
            if (m.CfBmsChgFinishedForOBC >= 0) {
                this.CfBmsChgFinishedForOBC = m.CfBmsChgFinishedForOBC;
            }
            if (m.CrBmsDiagMonitor >= 0) {
                this.CrBmsDiagMonitor = m.CrBmsDiagMonitor;
            }
            if (m.CrBmsObcCmdCurrtA >= 0) {
                this.CrBmsObcCmdCurrtA = m.CrBmsObcCmdCurrtA;
            }
            if (m.CrBmsScChgRemainedTimeMin >= 0) {
                this.CrBmsScChgRemainedTimeMin = m.CrBmsScChgRemainedTimeMin;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.CanID1 = 5;
        this.CanID2 = TbtDisplayType.MAIN_ROAD_ENTRANCE_L;
        this.CfBmsNormalChgForOBC = 0;
        this.CfBmsChgSts = 0;
        this.CfBmsMilReq = 0;
        this.CfBmsStdCha = 0;
        this.CfBmsStdCha_120V = 0;
        this.CfBmsFlt = 0;
        this.CfBmsServiceLamp = 0;
        this.CrBmsSocPc = 0;
        this.CrBmsInletC = 0;
        this.CfBmsChgFinishedForOBC = 0;
        this.CrBmsDiagMonitor = 0;
        this.CrBmsObcCmdCurrtA = 0;
        this.CrBmsScChgRemainedTimeMin = 0;
    }
}
