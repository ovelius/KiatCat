package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcCameraPowerControl extends IVIMessage {
    public int cameraPower = -1;

    public static final class CameraPower {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f636ON = 1;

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

    public byte[] compose() {
        return new byte[]{(byte) (this.cameraPower & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_CAMERA_POWER_CONTROL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.cameraPower = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcCameraPowerControl", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.cameraPower = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cameraPower = parcel.readInt();
    }

    public EtcCameraPowerControl setCameraPower(int i) {
        this.cameraPower = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcCameraPowerControl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_CAMERA_POWER_CONTROL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cameraPower=");
        stringBuffer.append("0x" + Integer.toHexString(this.cameraPower));
        stringBuffer.append("(" + CameraPower.valueToString(this.cameraPower) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcCameraPowerControl etcCameraPowerControl = (EtcCameraPowerControl) iVIMessage;
            if (etcCameraPowerControl.cameraPower >= 0) {
                this.cameraPower = etcCameraPowerControl.cameraPower;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cameraPower);
    }
}
