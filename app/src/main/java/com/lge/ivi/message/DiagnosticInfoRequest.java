package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoRequest extends IVIMessage {
    public int enalbe = -1;
    public int mode = -1;

    public static final class Enalbe {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f613ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Mode {
        public static final int AF_FREQ_TRACE = 6;

        /* renamed from: AM */
        public static final int f614AM = 0;
        public static final int DAB_ANT_STATUS = 9;

        /* renamed from: FM */
        public static final int f615FM = 1;
        public static final int FM_NEW = 7;
        public static final int RDS_AF_LOG = 5;
        public static final int SOUND_A = 3;
        public static final int SOUND_B = 4;
        public static final int TMC = 2;
        public static final int TUNER_STATUS = 8;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "AM";
                case 1:
                    return "FM";
                case 2:
                    return "TMC";
                case 3:
                    return "SOUND_A";
                case 4:
                    return "SOUND_B";
                case 5:
                    return "RDS_AF_LOG";
                case 6:
                    return "AF_FREQ_TRACE";
                case 7:
                    return "FM_NEW";
                case 8:
                    return "TUNER_STATUS";
                case 9:
                    return "DAB_ANT_STATUS";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) (this.enalbe & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_REQUEST.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.enalbe = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("DiagnosticInfoRequest", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.enalbe = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.enalbe = parcel.readInt();
    }

    public DiagnosticInfoRequest setEnalbe(int i) {
        this.enalbe = i;
        return this;
    }

    public DiagnosticInfoRequest setMode(int i) {
        this.mode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoRequest(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_REQUEST.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("enalbe=");
        stringBuffer.append("0x" + Integer.toHexString(this.enalbe));
        stringBuffer.append("(" + Enalbe.valueToString(this.enalbe) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoRequest diagnosticInfoRequest = (DiagnosticInfoRequest) iVIMessage;
            if (diagnosticInfoRequest.mode >= 0) {
                this.mode = diagnosticInfoRequest.mode;
            }
            if (diagnosticInfoRequest.enalbe >= 0) {
                this.enalbe = diagnosticInfoRequest.enalbe;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.enalbe);
    }
}
