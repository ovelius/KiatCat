package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcRearCamDetect extends IVIMessage {
    public int rearCamera = -1;

    public static final class RearCamera {
        public static final int REAR_CAMERA_OFF = 0;
        public static final int REAR_CAMERA_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "REAR_CAMERA_OFF";
                case 1:
                    return "REAR_CAMERA_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.rearCamera & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_REAR_CAM_DETECT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.rearCamera = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcRearCamDetect", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.rearCamera = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.rearCamera = parcel.readInt();
    }

    public EtcRearCamDetect setRearCamera(int i) {
        this.rearCamera = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcRearCamDetect(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_REAR_CAM_DETECT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("rearCamera=");
        stringBuffer.append("0x" + Integer.toHexString(this.rearCamera));
        stringBuffer.append("(" + RearCamera.valueToString(this.rearCamera) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcRearCamDetect etcRearCamDetect = (EtcRearCamDetect) iVIMessage;
            if (etcRearCamDetect.rearCamera >= 0) {
                this.rearCamera = etcRearCamDetect.rearCamera;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.rearCamera);
    }
}
