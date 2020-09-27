package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmcCountryCodeDecodeStatus extends IVIMessage {
    public int countryCode = -1;
    public int mode = -1;
    public int status = -1;

    public static final class Mode {
        public static final int AUTO = 1;
        public static final int MANUAL = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "MANUAL";
                case 1:
                    return "AUTO";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Status {

        /* renamed from: NG */
        public static final int f683NG = 0;

        /* renamed from: OK */
        public static final int f684OK = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NG";
                case 1:
                    return "OK";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.countryCode & 255), (byte) (this.status & 255), (byte) (this.mode & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMC_COUNTRY_CODE_DECODE_STATUS.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.countryCode = 0;
        this.status = 0;
        this.mode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 3) {
            Log.e("TmcCountryCodeDecodeStatus", "Invalid data size. Expects 3, but " + bArr.length + " is given");
            return false;
        }
        this.countryCode = (bArr[0] >>> 0) & 255;
        this.status = (bArr[1] >>> 0) & 255;
        this.mode = (bArr[2] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.countryCode = parcel.readInt();
        this.status = parcel.readInt();
        this.mode = parcel.readInt();
    }

    public TmcCountryCodeDecodeStatus setCountryCode(int i) {
        this.countryCode = i;
        return this;
    }

    public TmcCountryCodeDecodeStatus setMode(int i) {
        this.mode = i;
        return this;
    }

    public TmcCountryCodeDecodeStatus setStatus(int i) {
        this.status = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<TmcCountryCodeDecodeStatus(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.TMC_COUNTRY_CODE_DECODE_STATUS.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("countryCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.countryCode));
        stringBuffer.append(", ");
        stringBuffer.append("status=");
        stringBuffer.append("0x" + Integer.toHexString(this.status));
        stringBuffer.append("(" + Status.valueToString(this.status) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            TmcCountryCodeDecodeStatus tmcCountryCodeDecodeStatus = (TmcCountryCodeDecodeStatus) iVIMessage;
            if (tmcCountryCodeDecodeStatus.countryCode >= 0) {
                this.countryCode = tmcCountryCodeDecodeStatus.countryCode;
            }
            if (tmcCountryCodeDecodeStatus.status >= 0) {
                this.status = tmcCountryCodeDecodeStatus.status;
            }
            if (tmcCountryCodeDecodeStatus.mode >= 0) {
                this.mode = tmcCountryCodeDecodeStatus.mode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.countryCode);
        parcel.writeInt(this.status);
        parcel.writeInt(this.mode);
    }
}
