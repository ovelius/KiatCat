package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;
import com.lge.ivi.message.CanCluPe02Evt.TbtDisplayType;

public final class TmuEventCCanDataBMS21 extends IVIMessage {
    private static final String TAG = "TmuEventCCanDataBMS21";
    public int CanID1 = -1;
    public int CanID2 = -1;
    public int CfBmsChgFinishedForOBC = -1;
    public int CfBmsChgSts = -1;
    public int CfBmsFlt = -1;
    public int CfBmsLampReq = -1;
    public int CfBmsMainRlyOnStat = -1;
    public int CfBmsNormalChgForOBC = -1;
    public int CfBmsServiceLamp = -1;
    public int CfBmsStdCha = -1;
    public int CfBmsStdCha_120V = -1;
    public int CfBmsVcrmReq = -1;
    public int CrBmsBatPwrLmt_W = -1;
    public int CrBmsDiagMonitor = -1;
    public int CrBmsInlet_C = -1;
    public int CrBmsObcCmdCurrt_A = -1;
    public int CrBmsScChgRemainedTimeMin = -1;
    public int CrBmsSoc_Pc = -1;
    public byte[] rawData;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS21.getID();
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
        this.CrBmsBatPwrLmt_W = (b[2] >>> 0) & 255;
        this.CfBmsNormalChgForOBC = (b[3] >>> 6) & 3;
        this.CfBmsChgSts = (b[3] >>> 5) & 1;
        this.CfBmsLampReq = (b[3] >>> 4) & 1;
        this.CfBmsStdCha = (b[3] >>> 3) & 1;
        this.CfBmsStdCha_120V = (b[3] >>> 2) & 1;
        this.CfBmsFlt = (b[3] >>> 1) & 1;
        this.CfBmsServiceLamp = (b[3] >>> 0) & 1;
        this.CrBmsSoc_Pc = (b[4] >>> 0) & 255;
        this.CrBmsInlet_C = (b[5] >>> 0) & 255;
        this.CfBmsVcrmReq = (b[6] >>> 6) & 3;
        this.CfBmsMainRlyOnStat = (b[6] >>> 5) & 1;
        this.CfBmsChgFinishedForOBC = (b[6] >>> 4) & 1;
        this.CrBmsDiagMonitor = (b[6] >>> 0) & 15;
        this.CrBmsObcCmdCurrt_A = (b[7] >>> 0) & 255;
        this.CrBmsScChgRemainedTimeMin = ((b[8] >>> 0) & 255) << 0;
        this.CrBmsScChgRemainedTimeMin |= ((b[9] >>> 0) & 255) << 8;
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
        sbuf.append("<TmuEventCCanDataBMS21(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_EVENT_C_CAN_DATA_BMS21.getID()));
        sbuf.append("): CanID1=0x");
        sbuf.append(Integer.toHexString(this.CanID1));
        sbuf.append(", CanID2=0x");
        sbuf.append(Integer.toHexString(this.CanID2));
        sbuf.append(", CrBmsBatPwrLmt_W=0x");
        sbuf.append(Integer.toHexString(this.CrBmsBatPwrLmt_W));
        sbuf.append(", CfBmsNormalChgForOBC=0x");
        sbuf.append(Integer.toHexString(this.CfBmsNormalChgForOBC));
        sbuf.append(", CfBmsChgSts=0x");
        sbuf.append(Integer.toHexString(this.CfBmsChgSts));
        sbuf.append(", CfBmsLampReq=0x");
        sbuf.append(Integer.toHexString(this.CfBmsLampReq));
        sbuf.append(", CfBmsStdCha=0x");
        sbuf.append(Integer.toHexString(this.CfBmsStdCha));
        sbuf.append(", CfBmsStdCha_120V=0x");
        sbuf.append(Integer.toHexString(this.CfBmsStdCha_120V));
        sbuf.append(", CfBmsFlt=0x");
        sbuf.append(Integer.toHexString(this.CfBmsFlt));
        sbuf.append(", CfBmsServiceLamp=0x");
        sbuf.append(Integer.toHexString(this.CfBmsServiceLamp));
        sbuf.append(", CrBmsSoc_Pc=0x");
        sbuf.append(Integer.toHexString(this.CrBmsSoc_Pc));
        sbuf.append(", CrBmsInlet_C=0x");
        sbuf.append(Integer.toHexString(this.CrBmsInlet_C));
        sbuf.append(", CfBmsVcrmReq=0x");
        sbuf.append(Integer.toHexString(this.CfBmsVcrmReq));
        sbuf.append(", CfBmsMainRlyOnStat=0x");
        sbuf.append(Integer.toHexString(this.CfBmsMainRlyOnStat));
        sbuf.append(", CfBmsChgFinishedForOBC=0x");
        sbuf.append(Integer.toHexString(this.CfBmsChgFinishedForOBC));
        sbuf.append(", CrBmsDiagMonitor=0x");
        sbuf.append(Integer.toHexString(this.CrBmsDiagMonitor));
        sbuf.append(", CrBmsObcCmdCurrt_A=0x");
        sbuf.append(Integer.toHexString(this.CrBmsObcCmdCurrt_A));
        sbuf.append(", CrBmsScChgRemainedTimeMin=0x");
        sbuf.append(Integer.toHexString(this.CrBmsScChgRemainedTimeMin));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.CanID1);
        out.writeInt(this.CanID2);
        out.writeInt(this.CrBmsBatPwrLmt_W);
        out.writeInt(this.CfBmsNormalChgForOBC);
        out.writeInt(this.CfBmsChgSts);
        out.writeInt(this.CfBmsLampReq);
        out.writeInt(this.CfBmsStdCha);
        out.writeInt(this.CfBmsStdCha_120V);
        out.writeInt(this.CfBmsFlt);
        out.writeInt(this.CfBmsServiceLamp);
        out.writeInt(this.CrBmsSoc_Pc);
        out.writeInt(this.CrBmsInlet_C);
        out.writeInt(this.CfBmsVcrmReq);
        out.writeInt(this.CfBmsMainRlyOnStat);
        out.writeInt(this.CfBmsChgFinishedForOBC);
        out.writeInt(this.CrBmsDiagMonitor);
        out.writeInt(this.CrBmsObcCmdCurrt_A);
        out.writeInt(this.CrBmsScChgRemainedTimeMin);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.CanID1 = in.readInt();
        this.CanID2 = in.readInt();
        this.CrBmsBatPwrLmt_W = in.readInt();
        this.CfBmsNormalChgForOBC = in.readInt();
        this.CfBmsChgSts = in.readInt();
        this.CfBmsLampReq = in.readInt();
        this.CfBmsStdCha = in.readInt();
        this.CfBmsStdCha_120V = in.readInt();
        this.CfBmsFlt = in.readInt();
        this.CfBmsServiceLamp = in.readInt();
        this.CrBmsSoc_Pc = in.readInt();
        this.CrBmsInlet_C = in.readInt();
        this.CfBmsVcrmReq = in.readInt();
        this.CfBmsMainRlyOnStat = in.readInt();
        this.CfBmsChgFinishedForOBC = in.readInt();
        this.CrBmsDiagMonitor = in.readInt();
        this.CrBmsObcCmdCurrt_A = in.readInt();
        this.CrBmsScChgRemainedTimeMin = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuEventCCanDataBMS21 m = (TmuEventCCanDataBMS21) iviMessage;
            if (m.CanID1 >= 0) {
                this.CanID1 = m.CanID1;
            }
            if (m.CanID2 >= 0) {
                this.CanID2 = m.CanID2;
            }
            if (m.CrBmsBatPwrLmt_W >= 0) {
                this.CrBmsBatPwrLmt_W = m.CrBmsBatPwrLmt_W;
            }
            if (m.CfBmsNormalChgForOBC >= 0) {
                this.CfBmsNormalChgForOBC = m.CfBmsNormalChgForOBC;
            }
            if (m.CfBmsChgSts >= 0) {
                this.CfBmsChgSts = m.CfBmsChgSts;
            }
            if (m.CfBmsLampReq >= 0) {
                this.CfBmsLampReq = m.CfBmsLampReq;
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
            if (m.CrBmsSoc_Pc >= 0) {
                this.CrBmsSoc_Pc = m.CrBmsSoc_Pc;
            }
            if (m.CrBmsInlet_C >= 0) {
                this.CrBmsInlet_C = m.CrBmsInlet_C;
            }
            if (m.CfBmsVcrmReq >= 0) {
                this.CfBmsVcrmReq = m.CfBmsVcrmReq;
            }
            if (m.CfBmsMainRlyOnStat >= 0) {
                this.CfBmsMainRlyOnStat = m.CfBmsMainRlyOnStat;
            }
            if (m.CfBmsChgFinishedForOBC >= 0) {
                this.CfBmsChgFinishedForOBC = m.CfBmsChgFinishedForOBC;
            }
            if (m.CrBmsDiagMonitor >= 0) {
                this.CrBmsDiagMonitor = m.CrBmsDiagMonitor;
            }
            if (m.CrBmsObcCmdCurrt_A >= 0) {
                this.CrBmsObcCmdCurrt_A = m.CrBmsObcCmdCurrt_A;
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
        this.CrBmsBatPwrLmt_W = 0;
        this.CfBmsNormalChgForOBC = 0;
        this.CfBmsChgSts = 0;
        this.CfBmsLampReq = 0;
        this.CfBmsStdCha = 0;
        this.CfBmsStdCha_120V = 0;
        this.CfBmsFlt = 0;
        this.CfBmsServiceLamp = 0;
        this.CrBmsSoc_Pc = 0;
        this.CrBmsInlet_C = 0;
        this.CfBmsVcrmReq = 0;
        this.CfBmsMainRlyOnStat = 0;
        this.CfBmsChgFinishedForOBC = 0;
        this.CrBmsDiagMonitor = 0;
        this.CrBmsObcCmdCurrt_A = 0;
        this.CrBmsScChgRemainedTimeMin = 0;
    }
}
