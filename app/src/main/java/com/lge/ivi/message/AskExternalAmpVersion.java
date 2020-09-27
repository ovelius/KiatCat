package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskExternalAmpVersion extends IVIMessage {
    public int fisrt = -1;
    public int majorVersion = -1;
    public int makerId = -1;
    public int minorVersion = -1;
    public int tunningMajorVersion = -1;
    public int tunningMinorVersion = -1;

    public static final class MakerId {
        public static final int DIMENSION = 0;
        public static final int JBL = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DIMENSION";
                case 1:
                    return "JBL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.makerId & 255), (byte) (this.fisrt & 255), (byte) (this.majorVersion & 255), (byte) (this.minorVersion & 255), (byte) (this.tunningMajorVersion & 255), (byte) (this.tunningMinorVersion & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_EXTERNAL_AMP_VERSION.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.makerId = 0;
        this.fisrt = 0;
        this.majorVersion = 0;
        this.minorVersion = 0;
        this.tunningMajorVersion = 0;
        this.tunningMinorVersion = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 6) {
            Log.e("AskExternalAmpVersion", "Invalid data size. Expects 6, but " + bArr.length + " is given");
            return false;
        }
        this.makerId = (bArr[0] >>> 0) & 255;
        this.fisrt = (bArr[1] >>> 0) & 255;
        this.majorVersion = (bArr[2] >>> 0) & 255;
        this.minorVersion = (bArr[3] >>> 0) & 255;
        this.tunningMajorVersion = (bArr[4] >>> 0) & 255;
        this.tunningMinorVersion = (bArr[5] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.makerId = parcel.readInt();
        this.fisrt = parcel.readInt();
        this.majorVersion = parcel.readInt();
        this.minorVersion = parcel.readInt();
        this.tunningMajorVersion = parcel.readInt();
        this.tunningMinorVersion = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskExternalAmpVersion(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_EXTERNAL_AMP_VERSION.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("makerId=");
        stringBuffer.append("0x" + Integer.toHexString(this.makerId));
        stringBuffer.append("(" + MakerId.valueToString(this.makerId) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("fisrt=");
        stringBuffer.append("0x" + Integer.toHexString(this.fisrt));
        stringBuffer.append(", ");
        stringBuffer.append("majorVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.majorVersion));
        stringBuffer.append(", ");
        stringBuffer.append("minorVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.minorVersion));
        stringBuffer.append(", ");
        stringBuffer.append("tunningMajorVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.tunningMajorVersion));
        stringBuffer.append(", ");
        stringBuffer.append("tunningMinorVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.tunningMinorVersion));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskExternalAmpVersion askExternalAmpVersion = (AskExternalAmpVersion) iVIMessage;
            if (askExternalAmpVersion.makerId >= 0) {
                this.makerId = askExternalAmpVersion.makerId;
            }
            if (askExternalAmpVersion.fisrt >= 0) {
                this.fisrt = askExternalAmpVersion.fisrt;
            }
            if (askExternalAmpVersion.majorVersion >= 0) {
                this.majorVersion = askExternalAmpVersion.majorVersion;
            }
            if (askExternalAmpVersion.minorVersion >= 0) {
                this.minorVersion = askExternalAmpVersion.minorVersion;
            }
            if (askExternalAmpVersion.tunningMajorVersion >= 0) {
                this.tunningMajorVersion = askExternalAmpVersion.tunningMajorVersion;
            }
            if (askExternalAmpVersion.tunningMinorVersion >= 0) {
                this.tunningMinorVersion = askExternalAmpVersion.tunningMinorVersion;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.makerId);
        parcel.writeInt(this.fisrt);
        parcel.writeInt(this.majorVersion);
        parcel.writeInt(this.minorVersion);
        parcel.writeInt(this.tunningMajorVersion);
        parcel.writeInt(this.tunningMinorVersion);
    }
}
