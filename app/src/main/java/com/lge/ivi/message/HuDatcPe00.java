package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuDatcPe00 extends IVIMessage {
    public int blowerNoiseControl = -1;
    public int datcAqsLevelChg = -1;
    public int datcAqsMode = -1;
    public int huGraphResetInfo = -1;
    public int huPhoneActivity = -1;
    public int huVrActivity = -1;
    public int rseLockOnOff = -1;

    public static final class BlowerNoiseControl {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f649ON = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcAqsLevelChg {
        public static final int INVALID = 15;
        public static final int LEVEL_0 = 1;
        public static final int LEVEL_1 = 2;
        public static final int LEVEL_2 = 3;
        public static final int LEVEL_3 = 4;
        public static final int LEVEL_4 = 5;
        public static final int LEVEL_5 = 6;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LEVEL_0";
                case 2:
                    return "LEVEL_1";
                case 3:
                    return "LEVEL_2";
                case 4:
                    return "LEVEL_3";
                case 5:
                    return "LEVEL_4";
                case 6:
                    return "LEVEL_5";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcAqsMode {
        public static final int ACTIVE = 1;
        public static final int INVALID = 3;
        public static final int NOT_ACTIVE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_ACTIVE";
                case 1:
                    return "ACTIVE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuGraphResetInfo {
        public static final int CLEAR_REQUEST = 1;
        public static final int INVALID = 3;
        public static final int NO_ACTION = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_ACTION";
                case 1:
                    return "CLEAR_REQUEST";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuPhoneActivity {
        public static final int ACTIVATED = 1;
        public static final int DEACTIVATED = 0;
        public static final int INVALID = 3;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVATED";
                case 1:
                    return "ACTIVATED";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuVrActivity {
        public static final int ACTIVATED = 1;
        public static final int DEACTIVATED = 0;
        public static final int INVALID = 3;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEACTIVATED";
                case 1:
                    return "ACTIVATED";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RseLockOnOff {
        public static final int INVALID = 3;
        public static final int LOCK_ON = 1;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LOCK_ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.rseLockOnOff & 3) << 6);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.datcAqsLevelChg & 15) << 0)));
        bArr[1] = (byte) ((this.datcAqsMode & 3) << 0);
        bArr[2] = (byte) ((this.huGraphResetInfo & 3) << 0);
        bArr[4] = (byte) ((this.blowerNoiseControl & 3) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.huPhoneActivity & 3) << 2)));
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.huVrActivity & 3) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_DATC_PE_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.rseLockOnOff = 3;
        this.datcAqsLevelChg = 15;
        this.datcAqsMode = 3;
        this.huGraphResetInfo = 3;
        this.blowerNoiseControl = 3;
        this.huPhoneActivity = 3;
        this.huVrActivity = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuDatcPe00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.rseLockOnOff = (bArr[0] >>> 6) & 3;
        this.datcAqsLevelChg = (bArr[0] >>> 0) & 15;
        this.datcAqsMode = (bArr[1] >>> 0) & 3;
        this.huGraphResetInfo = (bArr[2] >>> 0) & 3;
        this.blowerNoiseControl = (bArr[4] >>> 4) & 3;
        this.huPhoneActivity = (bArr[4] >>> 2) & 3;
        this.huVrActivity = (bArr[4] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.rseLockOnOff = parcel.readInt();
        this.datcAqsLevelChg = parcel.readInt();
        this.datcAqsMode = parcel.readInt();
        this.huGraphResetInfo = parcel.readInt();
        this.blowerNoiseControl = parcel.readInt();
        this.huPhoneActivity = parcel.readInt();
        this.huVrActivity = parcel.readInt();
    }

    public HuDatcPe00 setBlowerNoiseControl(int i) {
        this.blowerNoiseControl = i;
        return this;
    }

    public HuDatcPe00 setDatcAqsLevelChg(int i) {
        this.datcAqsLevelChg = i;
        return this;
    }

    public HuDatcPe00 setDatcAqsMode(int i) {
        this.datcAqsMode = i;
        return this;
    }

    public HuDatcPe00 setHuGraphResetInfo(int i) {
        this.huGraphResetInfo = i;
        return this;
    }

    public HuDatcPe00 setHuPhoneActivity(int i) {
        this.huPhoneActivity = i;
        return this;
    }

    public HuDatcPe00 setHuVrActivity(int i) {
        this.huVrActivity = i;
        return this;
    }

    public HuDatcPe00 setRseLockOnOff(int i) {
        this.rseLockOnOff = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuDatcPe00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_DATC_PE_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("rseLockOnOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.rseLockOnOff));
        stringBuffer.append("(" + RseLockOnOff.valueToString(this.rseLockOnOff) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAqsLevelChg=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAqsLevelChg));
        stringBuffer.append("(" + DatcAqsLevelChg.valueToString(this.datcAqsLevelChg) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAqsMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAqsMode));
        stringBuffer.append("(" + DatcAqsMode.valueToString(this.datcAqsMode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huGraphResetInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.huGraphResetInfo));
        stringBuffer.append("(" + HuGraphResetInfo.valueToString(this.huGraphResetInfo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("blowerNoiseControl=");
        stringBuffer.append("0x" + Integer.toHexString(this.blowerNoiseControl));
        stringBuffer.append("(" + BlowerNoiseControl.valueToString(this.blowerNoiseControl) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huPhoneActivity=");
        stringBuffer.append("0x" + Integer.toHexString(this.huPhoneActivity));
        stringBuffer.append("(" + HuPhoneActivity.valueToString(this.huPhoneActivity) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huVrActivity=");
        stringBuffer.append("0x" + Integer.toHexString(this.huVrActivity));
        stringBuffer.append("(" + HuVrActivity.valueToString(this.huVrActivity) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuDatcPe00 huDatcPe00 = (HuDatcPe00) iVIMessage;
            if (huDatcPe00.rseLockOnOff >= 0) {
                this.rseLockOnOff = huDatcPe00.rseLockOnOff;
            }
            if (huDatcPe00.datcAqsLevelChg >= 0) {
                this.datcAqsLevelChg = huDatcPe00.datcAqsLevelChg;
            }
            if (huDatcPe00.datcAqsMode >= 0) {
                this.datcAqsMode = huDatcPe00.datcAqsMode;
            }
            if (huDatcPe00.huGraphResetInfo >= 0) {
                this.huGraphResetInfo = huDatcPe00.huGraphResetInfo;
            }
            if (huDatcPe00.blowerNoiseControl >= 0) {
                this.blowerNoiseControl = huDatcPe00.blowerNoiseControl;
            }
            if (huDatcPe00.huPhoneActivity >= 0) {
                this.huPhoneActivity = huDatcPe00.huPhoneActivity;
            }
            if (huDatcPe00.huVrActivity >= 0) {
                this.huVrActivity = huDatcPe00.huVrActivity;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.rseLockOnOff);
        parcel.writeInt(this.datcAqsLevelChg);
        parcel.writeInt(this.datcAqsMode);
        parcel.writeInt(this.huGraphResetInfo);
        parcel.writeInt(this.blowerNoiseControl);
        parcel.writeInt(this.huPhoneActivity);
        parcel.writeInt(this.huVrActivity);
    }
}
