package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;
import java.util.ArrayList;
import java.util.Iterator;

public final class AskDtcReadResponse extends IVIMessage {
    public ArrayList dtcList = new ArrayList();
    public int dtcMode = -1;

    public class Dtc {
        public int dtcCode;
        public int dtcStatus;

        public Dtc() {
        }
    }

    public static final class DtcMode {
        public static final int ALL = 0;
        public static final int AMP = 2;

        /* renamed from: HU */
        public static final int f507HU = 1;
        public static final int IBOX = 3;
        public static final int NO_DTC = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ALL";
                case 1:
                    return "HU";
                case 2:
                    return "AMP";
                case 3:
                    return "IBOX";
                case 255:
                    return "NO_DTC";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[((this.dtcList.size() * 4) + 1)];
        bArr[0] = (byte) (this.dtcMode & 255);
        Iterator it = this.dtcList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Dtc dtc = (Dtc) it.next();
            int i2 = i + 1;
            bArr[i2] = (byte) ((dtc.dtcCode >>> 16) & 255);
            int i3 = i2 + 1;
            bArr[i3] = (byte) ((dtc.dtcCode >>> 8) & 255);
            int i4 = i3 + 1;
            bArr[i4] = (byte) (((dtc.dtcCode >>> 0) & 255) << 0);
            i = i4 + 1;
            bArr[i] = (byte) (dtc.dtcStatus & 255);
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_DTC_READ_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.dtcMode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if ((i - 1) % 4 != 0) {
            Log.e("AskDtcReadResponse", "Invalid data size " + i);
            return false;
        }
        this.dtcMode = (bArr[0] >>> 0) & 255;
        for (int i2 = 1; i2 < i; i2 += 4) {
            Dtc dtc = new Dtc();
            dtc.dtcCode = (((bArr[i2] >>> 0) & 255) << 16) | (((bArr[i2 + 1] >>> 0) & 255) << 8) | (((bArr[i2 + 2] >>> 0) & 255) << 0);
            dtc.dtcStatus = (bArr[i2 + 3] >>> 0) & 255;
            this.dtcList.add(dtc);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.dtcMode = parcel.readInt();
        int readInt = parcel.readInt();
        for (int i = 0; i < readInt; i++) {
            Dtc dtc = new Dtc();
            dtc.dtcCode = parcel.readInt();
            dtc.dtcStatus = parcel.readInt();
            this.dtcList.add(dtc);
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskDtcReadResponse(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_DTC_READ_RESPONSE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("dtcMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.dtcMode));
        stringBuffer.append("(" + DtcMode.valueToString(this.dtcMode) + ")");
        stringBuffer.append(", ");
        Iterator it = this.dtcList.iterator();
        while (it.hasNext()) {
            Dtc dtc = (Dtc) it.next();
            stringBuffer.append("(dtcCode=");
            stringBuffer.append("0x" + Integer.toHexString(dtc.dtcCode));
            stringBuffer.append(", ");
            stringBuffer.append("dtcStatus=");
            stringBuffer.append("0x" + Integer.toHexString(dtc.dtcStatus) + "),");
        }
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskDtcReadResponse askDtcReadResponse = (AskDtcReadResponse) iVIMessage;
            if (askDtcReadResponse.dtcMode >= 0) {
                this.dtcMode = askDtcReadResponse.dtcMode;
            }
            if (askDtcReadResponse.dtcList.size() != 0) {
                this.dtcList = (ArrayList) this.dtcList.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.dtcMode);
        parcel.writeInt(this.dtcList.size());
        Iterator it = this.dtcList.iterator();
        while (it.hasNext()) {
            Dtc dtc = (Dtc) it.next();
            parcel.writeInt(dtc.dtcCode);
            parcel.writeInt(dtc.dtcStatus);
        }
    }
}
