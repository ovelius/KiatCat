package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class EtcModuleBootComplete extends IVIMessage {
    public int module = -1;

    public static final class Module {
        public static final int BT_MODULE = 5;
        public static final int CD_MODULE = 1;
        public static final int NAVI = 3;
        public static final int REAR_GEAR_MODULE = 2;
        public static final int RECORDING = 4;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "CD_MODULE";
                case 2:
                    return "REAR_GEAR_MODULE";
                case 3:
                    return MetaInfo.EXTRA_APP_TYPE_NAVI;
                case 4:
                    return "RECORDING";
                case 5:
                    return "BT_MODULE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.module & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_MODULE_BOOT_COMPLETE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.module = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcModuleBootComplete", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.module = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.module = parcel.readInt();
    }

    public EtcModuleBootComplete setModule(int i) {
        this.module = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcModuleBootComplete(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_MODULE_BOOT_COMPLETE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("module=");
        stringBuffer.append("0x" + Integer.toHexString(this.module));
        stringBuffer.append("(" + Module.valueToString(this.module) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcModuleBootComplete etcModuleBootComplete = (EtcModuleBootComplete) iVIMessage;
            if (etcModuleBootComplete.module >= 0) {
                this.module = etcModuleBootComplete.module;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.module);
    }
}
