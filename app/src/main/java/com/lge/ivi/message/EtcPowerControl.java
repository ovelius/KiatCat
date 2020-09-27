package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcPowerControl extends IVIMessage {

    /* renamed from: on */
    public int f644on = -1;

    /* renamed from: com.lge.ivi.message.EtcPowerControl$On */
    public static final class C0167On {
        public static final int AV_OFF = 2;
        public static final int LCD_OFF_LOCK = 241;
        public static final int LCD_OFF_UNLOCK = 240;
        public static final int LOGIC_POWER_OFF = 16;
        public static final int LOGIC_POWER_ON = 17;
        public static final int NORMAL_POWER_OFF = 0;
        public static final int NORMAL_POWER_ON = 1;
        public static final int POWER_KEY_LOCK = 161;
        public static final int POWER_KEY_UNLOCK = 160;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL_POWER_OFF";
                case 1:
                    return "NORMAL_POWER_ON";
                case 2:
                    return "AV_OFF";
                case 16:
                    return "LOGIC_POWER_OFF";
                case 17:
                    return "LOGIC_POWER_ON";
                case 160:
                    return "POWER_KEY_UNLOCK";
                case 161:
                    return "POWER_KEY_LOCK";
                case 240:
                    return "LCD_OFF_UNLOCK";
                case 241:
                    return "LCD_OFF_LOCK";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.f644on & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_POWER_CONTROL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.f644on = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcPowerControl", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.f644on = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.f644on = parcel.readInt();
    }

    public EtcPowerControl setOn(int i) {
        this.f644on = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcPowerControl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_POWER_CONTROL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("on=");
        stringBuffer.append("0x" + Integer.toHexString(this.f644on));
        stringBuffer.append("(" + C0167On.valueToString(this.f644on) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcPowerControl etcPowerControl = (EtcPowerControl) iVIMessage;
            if (etcPowerControl.f644on >= 0) {
                this.f644on = etcPowerControl.f644on;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f644on);
    }
}
