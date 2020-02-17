package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmuCtrlCCanDataTMU11 extends IVIMessage {
    private static final String TAG = "TmuCtrlCCanDataTMU11";
    public int CanID1 = -1;
    public int CanID2 = -1;
    public int CfTmuAirconCtr = -1;
    public int CfTmuAirconCtrCancel = -1;
    public int CfTmuAliveCnt1 = -1;
    public int CfTmuBfslp = -1;
    public int CfTmuCharCancel = -1;
    public int CfTmuChargeCtr = -1;
    public int CfTmuDefrostCtr = -1;
    public int CfTmuFailConfirmed = -1;
    public int CfTmuIG3Rly = -1;
    public int CfTmuImmeCharMode = -1;
    public int CfTmuRdy = -1;
    public int CfTmuReqRepCnd = -1;
    public int CfTmuSepzoneDi = -1;
    public int CfTmuTempMd = -1;
    public int CfTmuTempSet = -1;
    public int CfTmuVehImmo = -1;
    public int CfTmuVehSld = -1;
    public int CrTmuImmeCharData = -1;

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_CTRL_C_CAN_DATA_TMU11.getID();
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
        this.CfTmuTempSet = ((b[4] >>> 0) & 63) << 10;
        this.CfTmuTempSet |= ((b[3] >>> 0) & 255) << 2;
        this.CfTmuTempSet |= ((b[2] >>> 6) & 3) << 0;
        this.CfTmuTempMd = (b[2] >>> 5) & 1;
        this.CfTmuAirconCtr = (b[2] >>> 4) & 1;
        this.CfTmuReqRepCnd = (b[2] >>> 2) & 3;
        this.CfTmuVehImmo = (b[2] >>> 1) & 1;
        this.CfTmuVehSld = (b[2] >>> 0) & 1;
        this.CfTmuChargeCtr = (b[4] >>> 7) & 1;
        this.CfTmuDefrostCtr = (b[4] >>> 6) & 1;
        this.CrTmuImmeCharData = (b[5] >>> 2) & 63;
        this.CfTmuImmeCharMode = (b[5] >>> 0) & 3;
        this.CfTmuAirconCtrCancel = (b[6] >>> 6) & 1;
        this.CfTmuFailConfirmed = (b[6] >>> 5) & 1;
        this.CfTmuCharCancel = (b[6] >>> 4) & 1;
        this.CfTmuBfslp = (b[6] >>> 3) & 1;
        this.CfTmuRdy = (b[6] >>> 2) & 1;
        this.CfTmuIG3Rly = (b[6] >>> 0) & 3;
        this.CfTmuSepzoneDi = (b[7] >>> 0) & 1;
        this.CfTmuAliveCnt1 = (b[9] >>> 0) & 15;
        return true;
    }

    public byte[] compose() {
        byte[] r = new byte[10];
        r[0] = (byte) (this.CanID1 & 255);
        r[1] = (byte) (this.CanID2 & 255);
        r[2] = (byte) ((this.CfTmuTempSet & 3) << 6);
        r[2] = (byte) (r[2] | ((byte) ((this.CfTmuTempMd & 1) << 5)));
        r[2] = (byte) (r[2] | ((byte) ((this.CfTmuAirconCtr & 1) << 4)));
        r[2] = (byte) (r[2] | ((byte) ((this.CfTmuReqRepCnd & 3) << 2)));
        r[2] = (byte) (r[2] | ((byte) ((this.CfTmuVehImmo & 1) << 1)));
        r[2] = (byte) (r[2] | ((byte) ((this.CfTmuVehSld & 1) << 0)));
        r[3] = (byte) (((this.CfTmuTempSet >>> 2) & 255) << 0);
        r[4] = (byte) ((this.CfTmuChargeCtr & 1) << 7);
        r[4] = (byte) (r[4] | ((byte) ((this.CfTmuDefrostCtr & 1) << 6)));
        r[4] = (byte) (r[4] | ((byte) (((this.CfTmuTempSet >>> 10) & 63) << 0)));
        r[5] = (byte) ((this.CrTmuImmeCharData & 63) << 2);
        r[5] = (byte) (r[5] | ((byte) ((this.CfTmuImmeCharMode & 3) << 0)));
        r[6] = (byte) ((this.CfTmuAirconCtrCancel & 1) << 6);
        r[6] = (byte) (r[6] | ((byte) ((this.CfTmuFailConfirmed & 1) << 5)));
        r[6] = (byte) (r[6] | ((byte) ((this.CfTmuCharCancel & 1) << 4)));
        r[6] = (byte) (r[6] | ((byte) ((this.CfTmuBfslp & 1) << 3)));
        r[6] = (byte) (r[6] | ((byte) ((this.CfTmuRdy & 1) << 2)));
        r[6] = (byte) (r[6] | ((byte) ((this.CfTmuIG3Rly & 3) << 0)));
        r[7] = (byte) ((this.CfTmuSepzoneDi & 1) << 0);
        r[9] = (byte) ((this.CfTmuAliveCnt1 & 15) << 0);
        return r;
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuCtrlCCanDataTMU11(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_CTRL_C_CAN_DATA_TMU11.getID()));
        sbuf.append("): CanID1=0x");
        sbuf.append(Integer.toHexString(this.CanID1));
        sbuf.append(", CanID2=0x");
        sbuf.append(Integer.toHexString(this.CanID2));
        sbuf.append(", CfTmuTempSet=0x");
        sbuf.append(Integer.toHexString(this.CfTmuTempSet));
        sbuf.append(", CfTmuTempMd=0x");
        sbuf.append(Integer.toHexString(this.CfTmuTempMd));
        sbuf.append(", CfTmuAirconCtr=0x");
        sbuf.append(Integer.toHexString(this.CfTmuAirconCtr));
        sbuf.append(", CfTmuReqRepCnd=0x");
        sbuf.append(Integer.toHexString(this.CfTmuReqRepCnd));
        sbuf.append(", CfTmuVehImmo=0x");
        sbuf.append(Integer.toHexString(this.CfTmuVehImmo));
        sbuf.append(", CfTmuVehSld=0x");
        sbuf.append(Integer.toHexString(this.CfTmuVehSld));
        sbuf.append(", CfTmuChargeCtr=0x");
        sbuf.append(Integer.toHexString(this.CfTmuChargeCtr));
        sbuf.append(", CfTmuDefrostCtr=0x");
        sbuf.append(Integer.toHexString(this.CfTmuDefrostCtr));
        sbuf.append(", CrTmuImmeCharData=0x");
        sbuf.append(Integer.toHexString(this.CrTmuImmeCharData));
        sbuf.append(", CfTmuImmeCharMode=0x");
        sbuf.append(Integer.toHexString(this.CfTmuImmeCharMode));
        sbuf.append(", CfTmuAirconCtrCancel=0x");
        sbuf.append(Integer.toHexString(this.CfTmuAirconCtrCancel));
        sbuf.append(", CfTmuFailConfirmed=0x");
        sbuf.append(Integer.toHexString(this.CfTmuFailConfirmed));
        sbuf.append(", CfTmuCharCancel=0x");
        sbuf.append(Integer.toHexString(this.CfTmuCharCancel));
        sbuf.append(", CfTmuBfslp=0x");
        sbuf.append(Integer.toHexString(this.CfTmuBfslp));
        sbuf.append(", CfTmuRdy=0x");
        sbuf.append(Integer.toHexString(this.CfTmuRdy));
        sbuf.append(", CfTmuIG3Rly=0x");
        sbuf.append(Integer.toHexString(this.CfTmuIG3Rly));
        sbuf.append(", CfTmuSepzoneDi=0x");
        sbuf.append(Integer.toHexString(this.CfTmuSepzoneDi));
        sbuf.append(", CfTmuAliveCnt1=0x");
        sbuf.append(Integer.toHexString(this.CfTmuAliveCnt1));
        sbuf.append(">");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.CanID1);
        out.writeInt(this.CanID2);
        out.writeInt(this.CfTmuVehSld);
        out.writeInt(this.CfTmuVehImmo);
        out.writeInt(this.CfTmuAirconCtr);
        out.writeInt(this.CfTmuReqRepCnd);
        out.writeInt(this.CfTmuTempMd);
        out.writeInt(this.CfTmuTempSet);
        out.writeInt(this.CfTmuDefrostCtr);
        out.writeInt(this.CfTmuChargeCtr);
        out.writeInt(this.CfTmuImmeCharMode);
        out.writeInt(this.CrTmuImmeCharData);
        out.writeInt(this.CfTmuIG3Rly);
        out.writeInt(this.CfTmuRdy);
        out.writeInt(this.CfTmuBfslp);
        out.writeInt(this.CfTmuCharCancel);
        out.writeInt(this.CfTmuFailConfirmed);
        out.writeInt(this.CfTmuAirconCtrCancel);
        out.writeInt(this.CfTmuSepzoneDi);
        out.writeInt(this.CfTmuAliveCnt1);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.CanID1 = in.readInt();
        this.CanID2 = in.readInt();
        this.CfTmuVehSld = in.readInt();
        this.CfTmuVehImmo = in.readInt();
        this.CfTmuAirconCtr = in.readInt();
        this.CfTmuReqRepCnd = in.readInt();
        this.CfTmuTempMd = in.readInt();
        this.CfTmuTempSet = in.readInt();
        this.CfTmuDefrostCtr = in.readInt();
        this.CfTmuChargeCtr = in.readInt();
        this.CfTmuImmeCharMode = in.readInt();
        this.CrTmuImmeCharData = in.readInt();
        this.CfTmuIG3Rly = in.readInt();
        this.CfTmuRdy = in.readInt();
        this.CfTmuBfslp = in.readInt();
        this.CfTmuCharCancel = in.readInt();
        this.CfTmuFailConfirmed = in.readInt();
        this.CfTmuAirconCtrCancel = in.readInt();
        this.CfTmuSepzoneDi = in.readInt();
        this.CfTmuAliveCnt1 = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuCtrlCCanDataTMU11 m = (TmuCtrlCCanDataTMU11) iviMessage;
            if (m.CanID1 >= 0) {
                this.CanID1 = m.CanID1;
            }
            if (m.CanID2 >= 0) {
                this.CanID2 = m.CanID2;
            }
            if (m.CfTmuVehSld >= 0) {
                this.CfTmuVehSld = m.CfTmuVehSld;
            }
            if (m.CfTmuVehImmo >= 0) {
                this.CfTmuVehImmo = m.CfTmuVehImmo;
            }
            if (m.CfTmuAirconCtr >= 0) {
                this.CfTmuAirconCtr = m.CfTmuAirconCtr;
            }
            if (m.CfTmuReqRepCnd >= 0) {
                this.CfTmuReqRepCnd = m.CfTmuReqRepCnd;
            }
            if (m.CfTmuTempMd >= 0) {
                this.CfTmuTempMd = m.CfTmuTempMd;
            }
            if (m.CfTmuTempSet >= 0) {
                this.CfTmuTempSet = m.CfTmuTempSet;
            }
            if (m.CfTmuDefrostCtr >= 0) {
                this.CfTmuDefrostCtr = m.CfTmuDefrostCtr;
            }
            if (m.CfTmuChargeCtr >= 0) {
                this.CfTmuChargeCtr = m.CfTmuChargeCtr;
            }
            if (m.CfTmuImmeCharMode >= 0) {
                this.CfTmuImmeCharMode = m.CfTmuImmeCharMode;
            }
            if (m.CrTmuImmeCharData >= 0) {
                this.CrTmuImmeCharData = m.CrTmuImmeCharData;
            }
            if (m.CfTmuIG3Rly >= 0) {
                this.CfTmuIG3Rly = m.CfTmuIG3Rly;
            }
            if (m.CfTmuRdy >= 0) {
                this.CfTmuRdy = m.CfTmuRdy;
            }
            if (m.CfTmuBfslp >= 0) {
                this.CfTmuBfslp = m.CfTmuBfslp;
            }
            if (m.CfTmuCharCancel >= 0) {
                this.CfTmuCharCancel = m.CfTmuCharCancel;
            }
            if (m.CfTmuFailConfirmed >= 0) {
                this.CfTmuFailConfirmed = m.CfTmuFailConfirmed;
            }
            if (m.CfTmuAirconCtrCancel >= 0) {
                this.CfTmuAirconCtrCancel = m.CfTmuAirconCtrCancel;
            }
            if (m.CfTmuSepzoneDi >= 0) {
                this.CfTmuSepzoneDi = m.CfTmuSepzoneDi;
            }
            if (m.CfTmuAliveCnt1 >= 0) {
                this.CfTmuAliveCnt1 = m.CfTmuAliveCnt1;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.CanID1 = 5;
        this.CanID2 = 135;
        this.CfTmuVehSld = 0;
        this.CfTmuVehImmo = 0;
        this.CfTmuAirconCtr = 0;
        this.CfTmuReqRepCnd = 0;
        this.CfTmuTempMd = 0;
        this.CfTmuTempSet = 0;
        this.CfTmuDefrostCtr = 0;
        this.CfTmuChargeCtr = 0;
        this.CfTmuImmeCharMode = 0;
        this.CrTmuImmeCharData = 0;
        this.CfTmuIG3Rly = 0;
        this.CfTmuRdy = 0;
        this.CfTmuBfslp = 0;
        this.CfTmuCharCancel = 0;
        this.CfTmuFailConfirmed = 0;
        this.CfTmuAirconCtrCancel = 0;
        this.CfTmuSepzoneDi = 0;
        this.CfTmuAliveCnt1 = 0;
    }
}
