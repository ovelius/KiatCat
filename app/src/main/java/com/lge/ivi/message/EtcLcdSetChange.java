package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcLcdSetChange extends IVIMessage {
    public int mode = -1;
    public int pwmDuty = -1;
    public int status = -1;
    public int step = -1;

    public static final class Mode {
        public static final int AUTO = 2;
        public static final int DAY = 1;
        public static final int NIGHT = 0;
        public static final int STEP = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NIGHT";
                case 1:
                    return "DAY";
                case 2:
                    return "AUTO";
                case 255:
                    return "STEP";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PwmDuty {
        public static final int SET_MODE = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "SET_MODE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Status {
        public static final int AUTO_OFF = 2;
        public static final int DAY = 1;
        public static final int NIGHT = 0;
        public static final int SET_MODE = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NIGHT";
                case 1:
                    return "DAY";
                case 2:
                    return "AUTO_OFF";
                case 255:
                    return "SET_MODE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Step {
        public static final int SET_MODE = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "SET_MODE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) (this.status & 255), (byte) (this.step & 255), (byte) (this.pwmDuty & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_LCD_SET_CHANGE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.status = 0;
        this.step = 0;
        this.pwmDuty = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 4) {
            Log.e("EtcLcdSetChange", "Invalid data size. Expects 4, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.status = (bArr[1] >>> 0) & 255;
        this.step = (bArr[2] >>> 0) & 255;
        this.pwmDuty = (bArr[3] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.status = parcel.readInt();
        this.step = parcel.readInt();
        this.pwmDuty = parcel.readInt();
    }

    public EtcLcdSetChange setMode(int i) {
        this.mode = i;
        return this;
    }

    public EtcLcdSetChange setPwmDuty(int i) {
        this.pwmDuty = i;
        return this;
    }

    public EtcLcdSetChange setStatus(int i) {
        this.status = i;
        return this;
    }

    public EtcLcdSetChange setStep(int i) {
        this.step = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcLcdSetChange(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_LCD_SET_CHANGE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("status=");
        stringBuffer.append("0x" + Integer.toHexString(this.status));
        stringBuffer.append("(" + Status.valueToString(this.status) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("step=");
        stringBuffer.append("0x" + Integer.toHexString(this.step));
        stringBuffer.append("(" + Step.valueToString(this.step) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("pwmDuty=");
        stringBuffer.append("0x" + Integer.toHexString(this.pwmDuty));
        stringBuffer.append("(" + PwmDuty.valueToString(this.pwmDuty) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcLcdSetChange etcLcdSetChange = (EtcLcdSetChange) iVIMessage;
            if (etcLcdSetChange.mode >= 0) {
                this.mode = etcLcdSetChange.mode;
            }
            if (etcLcdSetChange.status >= 0) {
                this.status = etcLcdSetChange.status;
            }
            if (etcLcdSetChange.step >= 0) {
                this.step = etcLcdSetChange.step;
            }
            if (etcLcdSetChange.pwmDuty >= 0) {
                this.pwmDuty = etcLcdSetChange.pwmDuty;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.status);
        parcel.writeInt(this.step);
        parcel.writeInt(this.pwmDuty);
    }
}
