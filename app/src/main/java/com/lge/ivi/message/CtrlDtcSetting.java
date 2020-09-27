package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CtrlDtcSetting extends IVIMessage {
    public int confirmedDtc = -1;
    public int dtcCode = -1;
    public int pendingDtc = -1;
    public int testFailed = -1;
    public int testFailedOperationCycle = -1;
    public int testFailedSinceLastClear = -1;
    public int testNotCompletedSinceLastClear = -1;
    public int testNotCompletedThisOperationCycle = -1;
    public int warningIndicate = -1;

    public static final class TestFailed {
        public static final int FAILED = 1;
        public static final int NO_FAILED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_FAILED";
                case 1:
                    return "FAILED";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = {(byte) ((this.dtcCode >>> 16) & 255), (byte) (((this.dtcCode >>> 8) & 255) << 0), (byte) (((this.dtcCode >>> 0) & 255) << 0), (byte) ((this.testFailed & 1) << 7)};
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.testFailedOperationCycle & 1) << 6)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.pendingDtc & 1) << 5)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.confirmedDtc & 1) << 4)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.testNotCompletedSinceLastClear & 1) << 3)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.testFailedSinceLastClear & 1) << 2)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.testNotCompletedThisOperationCycle & 1) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.warningIndicate & 1) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CTRL_DTC_SETTING.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.dtcCode = 0;
        this.testFailed = 0;
        this.testFailedOperationCycle = 0;
        this.pendingDtc = 0;
        this.confirmedDtc = 0;
        this.testNotCompletedSinceLastClear = 0;
        this.testFailedSinceLastClear = 0;
        this.testNotCompletedThisOperationCycle = 0;
        this.warningIndicate = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 4) {
            Log.e("CtrlDtcSetting", "Invalid data size. Expects 4, but " + bArr.length + " is given");
            return false;
        }
        this.dtcCode = (((bArr[0] >>> 0) & 255) << 16) | (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.testFailed = (bArr[3] >>> 7) & 1;
        this.testFailedOperationCycle = (bArr[3] >>> 6) & 1;
        this.pendingDtc = (bArr[3] >>> 5) & 1;
        this.confirmedDtc = (bArr[3] >>> 4) & 1;
        this.testNotCompletedSinceLastClear = (bArr[3] >>> 3) & 1;
        this.testFailedSinceLastClear = (bArr[3] >>> 2) & 1;
        this.testNotCompletedThisOperationCycle = (bArr[3] >>> 1) & 1;
        this.warningIndicate = (bArr[3] >>> 0) & 1;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.dtcCode = parcel.readInt();
        this.testFailed = parcel.readInt();
        this.testFailedOperationCycle = parcel.readInt();
        this.pendingDtc = parcel.readInt();
        this.confirmedDtc = parcel.readInt();
        this.testNotCompletedSinceLastClear = parcel.readInt();
        this.testFailedSinceLastClear = parcel.readInt();
        this.testNotCompletedThisOperationCycle = parcel.readInt();
        this.warningIndicate = parcel.readInt();
    }

    public CtrlDtcSetting setConfirmedDtc(int i) {
        this.confirmedDtc = i;
        return this;
    }

    public CtrlDtcSetting setDtcCode(int i) {
        this.dtcCode = i;
        return this;
    }

    public CtrlDtcSetting setPendingDtc(int i) {
        this.pendingDtc = i;
        return this;
    }

    public CtrlDtcSetting setTestFailed(int i) {
        this.testFailed = i;
        return this;
    }

    public CtrlDtcSetting setTestFailedOperationCycle(int i) {
        this.testFailedOperationCycle = i;
        return this;
    }

    public CtrlDtcSetting setTestFailedSinceLastClear(int i) {
        this.testFailedSinceLastClear = i;
        return this;
    }

    public CtrlDtcSetting setTestNotCompletedSinceLastClear(int i) {
        this.testNotCompletedSinceLastClear = i;
        return this;
    }

    public CtrlDtcSetting setTestNotCompletedThisOperationCycle(int i) {
        this.testNotCompletedThisOperationCycle = i;
        return this;
    }

    public CtrlDtcSetting setWarningIndicate(int i) {
        this.warningIndicate = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CtrlDtcSetting(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CTRL_DTC_SETTING.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("dtcCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.dtcCode));
        stringBuffer.append(", ");
        stringBuffer.append("testFailed=");
        stringBuffer.append("0x" + Integer.toHexString(this.testFailed));
        stringBuffer.append("(" + TestFailed.valueToString(this.testFailed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("testFailedOperationCycle=");
        stringBuffer.append("0x" + Integer.toHexString(this.testFailedOperationCycle));
        stringBuffer.append(", ");
        stringBuffer.append("pendingDtc=");
        stringBuffer.append("0x" + Integer.toHexString(this.pendingDtc));
        stringBuffer.append(", ");
        stringBuffer.append("confirmedDtc=");
        stringBuffer.append("0x" + Integer.toHexString(this.confirmedDtc));
        stringBuffer.append(", ");
        stringBuffer.append("testNotCompletedSinceLastClear=");
        stringBuffer.append("0x" + Integer.toHexString(this.testNotCompletedSinceLastClear));
        stringBuffer.append(", ");
        stringBuffer.append("testFailedSinceLastClear=");
        stringBuffer.append("0x" + Integer.toHexString(this.testFailedSinceLastClear));
        stringBuffer.append(", ");
        stringBuffer.append("testNotCompletedThisOperationCycle=");
        stringBuffer.append("0x" + Integer.toHexString(this.testNotCompletedThisOperationCycle));
        stringBuffer.append(", ");
        stringBuffer.append("warningIndicate=");
        stringBuffer.append("0x" + Integer.toHexString(this.warningIndicate));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CtrlDtcSetting ctrlDtcSetting = (CtrlDtcSetting) iVIMessage;
            if (ctrlDtcSetting.dtcCode >= 0) {
                this.dtcCode = ctrlDtcSetting.dtcCode;
            }
            if (ctrlDtcSetting.testFailed >= 0) {
                this.testFailed = ctrlDtcSetting.testFailed;
            }
            if (ctrlDtcSetting.testFailedOperationCycle >= 0) {
                this.testFailedOperationCycle = ctrlDtcSetting.testFailedOperationCycle;
            }
            if (ctrlDtcSetting.pendingDtc >= 0) {
                this.pendingDtc = ctrlDtcSetting.pendingDtc;
            }
            if (ctrlDtcSetting.confirmedDtc >= 0) {
                this.confirmedDtc = ctrlDtcSetting.confirmedDtc;
            }
            if (ctrlDtcSetting.testNotCompletedSinceLastClear >= 0) {
                this.testNotCompletedSinceLastClear = ctrlDtcSetting.testNotCompletedSinceLastClear;
            }
            if (ctrlDtcSetting.testFailedSinceLastClear >= 0) {
                this.testFailedSinceLastClear = ctrlDtcSetting.testFailedSinceLastClear;
            }
            if (ctrlDtcSetting.testNotCompletedThisOperationCycle >= 0) {
                this.testNotCompletedThisOperationCycle = ctrlDtcSetting.testNotCompletedThisOperationCycle;
            }
            if (ctrlDtcSetting.warningIndicate >= 0) {
                this.warningIndicate = ctrlDtcSetting.warningIndicate;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.dtcCode);
        parcel.writeInt(this.testFailed);
        parcel.writeInt(this.testFailedOperationCycle);
        parcel.writeInt(this.pendingDtc);
        parcel.writeInt(this.confirmedDtc);
        parcel.writeInt(this.testNotCompletedSinceLastClear);
        parcel.writeInt(this.testFailedSinceLastClear);
        parcel.writeInt(this.testNotCompletedThisOperationCycle);
        parcel.writeInt(this.warningIndicate);
    }
}
