package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanHuCluTpRx extends IVIMessage {
    public static final int TP_MAX_SIZE = 256;
    public int canTpId = -1;
    public byte[] tpData;

    public static final class CanTpId {
        public static final int ID_ANDAUTO_CLU = 1268;
        public static final int ID_BTSONG_CLU = 1270;
        public static final int ID_CARPLAY_CLU = 1266;
        public static final int ID_CD_CLU = 1165;
        public static final int ID_DAB_CLU = 1207;
        public static final int ID_DMB_CLU = 1204;
        public static final int ID_FM_CLU = 1256;
        public static final int ID_HFNAMNE_CLU = 1272;
        public static final int ID_HF_CLU = 1157;
        public static final int ID_IPOD_CLU = 1167;
        public static final int ID_NAVI_CLU = 1179;
        public static final int ID_TBT_CLU = 1211;
        public static final int ID_USB_CLU = 1168;

        public static String valueToString(int i) {
            switch (i) {
                case ID_HF_CLU /*1157*/:
                    return "ID_HF_CLU";
                case ID_CD_CLU /*1165*/:
                    return "ID_CD_CLU";
                case ID_IPOD_CLU /*1167*/:
                    return "ID_IPOD_CLU";
                case ID_USB_CLU /*1168*/:
                    return "ID_USB_CLU";
                case ID_NAVI_CLU /*1179*/:
                    return "ID_NAVI_CLU";
                case ID_DMB_CLU /*1204*/:
                    return "ID_DMB_CLU";
                case ID_DAB_CLU /*1207*/:
                    return "ID_DAB_CLU";
                case ID_TBT_CLU /*1211*/:
                    return "ID_TBT_CLU";
                case ID_FM_CLU /*1256*/:
                    return "ID_FM_CLU";
                case ID_CARPLAY_CLU /*1266*/:
                    return "ID_CARPLAY_CLU";
                case ID_ANDAUTO_CLU /*1268*/:
                    return "ID_ANDAUTO_CLU";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[((this.tpData != null ? this.tpData.length : 0) + 2)];
        bArr[0] = (byte) ((this.canTpId >>> 8) & 255);
        bArr[1] = (byte) (((this.canTpId >>> 0) & 255) << 0);
        if (this.tpData != null) {
            System.arraycopy(this.tpData, 0, bArr, 2, this.tpData.length);
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_HU_CLU_TP_RX.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.canTpId = 0;
        this.tpData = null;
    }

    public boolean parse(byte[] bArr, int i) {
        int i2 = (((bArr[0] >>> 0) & 255) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        int i3 = i - 2;
        if (i3 > 256) {
            Log.e("CanHuCluTpRx", "Invalid data size. Expects " + CanTpId.valueToString(i2) + "(Max " + 256 + "), but " + i3 + " is given");
            return false;
        }
        this.canTpId = i2;
        this.tpData = new byte[i3];
        System.arraycopy(bArr, 3, this.tpData, 0, i3);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.canTpId = parcel.readInt();
        this.tpData = parcel.createByteArray();
    }

    public CanHuCluTpRx setCanTpId(int i) {
        this.canTpId = i;
        return this;
    }

    public CanHuCluTpRx setTpData(byte[] bArr) {
        if (bArr.length > 256) {
            throw new IllegalArgumentException("Length of given arg for tpData is invalid. Expected " + CanTpId.valueToString(this.canTpId) + "(Max " + 256 + "), given " + bArr.length);
        }
        this.tpData = (byte[]) bArr.clone();
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanHuCluTpRx(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_HU_CLU_TP_RX.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("canTpId=");
        stringBuffer.append("0x" + Integer.toHexString(this.canTpId));
        stringBuffer.append(", ");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanHuCluTpRx canHuCluTpRx = (CanHuCluTpRx) iVIMessage;
            if (canHuCluTpRx.canTpId >= 0) {
                this.canTpId = canHuCluTpRx.canTpId;
            }
            if (canHuCluTpRx.tpData != null) {
                if (canHuCluTpRx.tpData.length > 256) {
                    throw new IllegalArgumentException("Given message has invalid arg data. Expected size is max 256, but " + canHuCluTpRx.tpData.length + " is given");
                }
                this.tpData = (byte[]) canHuCluTpRx.tpData.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.canTpId);
        parcel.writeByteArray(this.tpData);
    }
}
