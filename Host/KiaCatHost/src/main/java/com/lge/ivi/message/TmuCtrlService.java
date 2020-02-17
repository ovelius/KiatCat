package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.config.ConfigurationManager;
import com.lge.ivi.eIVIMessage;
import com.lge.ivi.tms.TelematicsManager;

public final class TmuCtrlService extends IVIMessage {
    private static final String TAG = "TmuCtrlService";
    public int TmuService = -1;
    public int flag = -1;

    public static final class Flag {
        public static final int END = 0;
        public static final int START = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return ConfigurationManager.EXTRA_SETUP_INITIALIZE_END;
                case 1:
                    return ConfigurationManager.EXTRA_SETUP_INITIALIZE_START;
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public static final class TMUService {
        public static final int ACN = 0;
        public static final int ACN_CALL = 6;
        public static final int REAR_SEAT_REMIND = 7;
        public static final int REMOTE_START = 5;
        public static final int SOS = 1;
        public static final int SVR = 3;
        public static final int VAN = 2;

        /* renamed from: VI */
        public static final int f341VI = 4;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return TelematicsManager.KEY_ACN;
                case 1:
                    return TelematicsManager.KEY_SOS;
                case 2:
                    return "VAN";
                case 3:
                    return TelematicsManager.KEY_SVR;
                case 4:
                    return "VI";
                case 5:
                    return "REMOTE_START";
                case 6:
                    return "ACN_CALL";
                case 7:
                    return "REAR_SEAT_REMIND";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    public TmuCtrlService setTMUService(int value) {
        this.TmuService = value;
        return this;
    }

    public TmuCtrlService setFlag(int value) {
        this.flag = value;
        return this;
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.TMU_CTRL_SERVICE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 2) {
            Log.e(TAG, "Invalid data size. Expects 2, but " + b.length + " is given");
            return false;
        }
        this.TmuService = (b[0] >>> 0) & 255;
        this.flag = (b[1] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.TmuService & 255), (byte) (this.flag & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<TmuCtrlService(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.TMU_CTRL_SERVICE.getID()));
        sbuf.append("): TMU Service=0x");
        sbuf.append(Integer.toHexString(this.TmuService));
        sbuf.append("(");
        sbuf.append(TMUService.valueToString(this.TmuService));
        sbuf.append("), Flag=0x");
        sbuf.append(Integer.toHexString(this.flag));
        sbuf.append("(");
        sbuf.append(Flag.valueToString(this.flag));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.TmuService);
        out.writeInt(this.flag);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.TmuService = in.readInt();
        this.flag = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            TmuCtrlService m = (TmuCtrlService) iviMessage;
            if (m.TmuService >= 0) {
                this.TmuService = m.TmuService;
            }
            if (m.flag >= 0) {
                this.flag = m.flag;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.TmuService = 0;
        this.flag = 0;
    }
}
