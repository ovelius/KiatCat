package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanMkbdHuE02 extends IVIMessage {
    public int mkbdResetCommand = -1;
    public int mkbdSubVolKnob = -1;
    public int mkbdSubVolKnobEnter = -1;
    public int mkbdVolKnob = -1;
    public int mkbdVolKnobEnter = -1;

    public static final class MkbdResetCommand {
        public static final int INVAILD = 3;
        public static final int RESERVED = 2;
        public static final int RESET_OFF = 0;
        public static final int RESET_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "RESET_OFF";
                case 1:
                    return "RESET_ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVAILD";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MkbdSubVolKnob {
        public static final int INVALID = 255;
        public static final int RESERVED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "RESERVED";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MkbdSubVolKnobEnter {
        public static final int INVALID = 3;
        public static final int KEY_OFF = 0;
        public static final int LONG_KEY_ON = 2;
        public static final int SHORT_KEY_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "KEY_OFF";
                case 1:
                    return "SHORT_KEY_ON";
                case 2:
                    return "LONG_KEY_ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MkbdVolKnob {
        public static final int INVALID = 255;
        public static final int RESERVED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "RESERVED";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MkbdVolKnobEnter {
        public static final int INVALID = 3;
        public static final int KEY_OFF = 0;
        public static final int LONG_KEY_ON = 2;
        public static final int SHORT_KEY_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "KEY_OFF";
                case 1:
                    return "SHORT_KEY_ON";
                case 2:
                    return "LONG_KEY_ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.mkbdVolKnob & 255);
        bArr[1] = (byte) ((this.mkbdVolKnobEnter & 3) << 0);
        bArr[2] = (byte) (this.mkbdSubVolKnob & 255);
        bArr[3] = (byte) ((this.mkbdSubVolKnobEnter & 3) << 0);
        bArr[4] = (byte) ((this.mkbdResetCommand & 3) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_MKBD_HU_E_02.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.mkbdVolKnob = 255;
        this.mkbdVolKnobEnter = 3;
        this.mkbdSubVolKnob = 255;
        this.mkbdSubVolKnobEnter = 3;
        this.mkbdResetCommand = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanMkbdHuE02", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.mkbdVolKnob = (bArr[0] >>> 0) & 255;
        this.mkbdVolKnobEnter = (bArr[1] >>> 0) & 3;
        this.mkbdSubVolKnob = (bArr[2] >>> 0) & 255;
        this.mkbdSubVolKnobEnter = (bArr[3] >>> 0) & 3;
        this.mkbdResetCommand = (bArr[4] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mkbdVolKnob = parcel.readInt();
        this.mkbdVolKnobEnter = parcel.readInt();
        this.mkbdSubVolKnob = parcel.readInt();
        this.mkbdSubVolKnobEnter = parcel.readInt();
        this.mkbdResetCommand = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanMkbdHuE02(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_MKBD_HU_E_02.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mkbdVolKnob=");
        stringBuffer.append("0x" + Integer.toHexString(this.mkbdVolKnob));
        stringBuffer.append("(" + MkbdVolKnob.valueToString(this.mkbdVolKnob) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("mkbdVolKnobEnter=");
        stringBuffer.append("0x" + Integer.toHexString(this.mkbdVolKnobEnter));
        stringBuffer.append("(" + MkbdVolKnobEnter.valueToString(this.mkbdVolKnobEnter) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("mkbdSubVolKnob=");
        stringBuffer.append("0x" + Integer.toHexString(this.mkbdSubVolKnob));
        stringBuffer.append("(" + MkbdSubVolKnob.valueToString(this.mkbdSubVolKnob) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("mkbdSubVolKnobEnter=");
        stringBuffer.append("0x" + Integer.toHexString(this.mkbdSubVolKnobEnter));
        stringBuffer.append("(" + MkbdSubVolKnobEnter.valueToString(this.mkbdSubVolKnobEnter) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("mkbdResetCommand=");
        stringBuffer.append("0x" + Integer.toHexString(this.mkbdResetCommand));
        stringBuffer.append("(" + MkbdResetCommand.valueToString(this.mkbdResetCommand) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanMkbdHuE02 canMkbdHuE02 = (CanMkbdHuE02) iVIMessage;
            if (canMkbdHuE02.mkbdVolKnob >= 0) {
                this.mkbdVolKnob = canMkbdHuE02.mkbdVolKnob;
            }
            if (canMkbdHuE02.mkbdVolKnobEnter >= 0) {
                this.mkbdVolKnobEnter = canMkbdHuE02.mkbdVolKnobEnter;
            }
            if (canMkbdHuE02.mkbdSubVolKnob >= 0) {
                this.mkbdSubVolKnob = canMkbdHuE02.mkbdSubVolKnob;
            }
            if (canMkbdHuE02.mkbdSubVolKnobEnter >= 0) {
                this.mkbdSubVolKnobEnter = canMkbdHuE02.mkbdSubVolKnobEnter;
            }
            if (canMkbdHuE02.mkbdResetCommand >= 0) {
                this.mkbdResetCommand = canMkbdHuE02.mkbdResetCommand;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mkbdVolKnob);
        parcel.writeInt(this.mkbdVolKnobEnter);
        parcel.writeInt(this.mkbdSubVolKnob);
        parcel.writeInt(this.mkbdSubVolKnobEnter);
        parcel.writeInt(this.mkbdResetCommand);
    }
}
