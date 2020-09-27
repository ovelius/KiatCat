package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseFm extends IVIMessage {

    /* renamed from: af */
    public int f619af = -1;
    public int af1 = -1;
    public int af2 = -1;
    public int af3 = -1;
    public int af4 = -1;
    public int af5 = -1;

    /* renamed from: bw */
    public int f620bw = -1;
    public int eonPi = -1;
    public int info = -1;
    public int level = -1;
    public int levelThreshold = -1;
    public int mode = -1;

    /* renamed from: mp */
    public int f621mp = -1;
    public int offset = -1;
    public int piCode = -1;
    public byte[] psName;
    public int pty = -1;
    public int quality = -1;
    public int rds = -1;
    public int usn = -1;

    public byte[] compose() {
        byte[] bArr = new byte[34];
        bArr[0] = (byte) (this.mode & 255);
        if (this.psName != null) {
            System.arraycopy(this.psName, 0, bArr, 1, 8);
        }
        bArr[9] = (byte) ((this.piCode >>> 8) & 255);
        bArr[10] = (byte) (((this.piCode >>> 0) & 255) << 0);
        bArr[11] = (byte) (this.f619af & 255);
        bArr[12] = (byte) (this.level & 255);
        bArr[13] = (byte) (this.f621mp & 255);
        bArr[14] = (byte) (this.usn & 255);
        bArr[15] = (byte) (this.rds & 255);
        bArr[16] = (byte) (this.f620bw & 255);
        bArr[17] = (byte) (this.pty & 255);
        bArr[18] = (byte) (this.info & 255);
        bArr[19] = (byte) ((this.eonPi >>> 8) & 255);
        bArr[20] = (byte) (((this.eonPi >>> 0) & 255) << 0);
        bArr[21] = (byte) (this.quality & 255);
        bArr[22] = (byte) (this.offset & 255);
        bArr[23] = (byte) ((this.af1 >>> 8) & 255);
        bArr[24] = (byte) (((this.af1 >>> 0) & 255) << 0);
        bArr[25] = (byte) ((this.af2 >>> 8) & 255);
        bArr[26] = (byte) (((this.af2 >>> 0) & 255) << 0);
        bArr[27] = (byte) ((this.af3 >>> 8) & 255);
        bArr[28] = (byte) (((this.af3 >>> 0) & 255) << 0);
        bArr[29] = (byte) ((this.af4 >>> 8) & 255);
        bArr[30] = (byte) (((this.af4 >>> 0) & 255) << 0);
        bArr[31] = (byte) ((this.af5 >>> 8) & 255);
        bArr[32] = (byte) (((this.af5 >>> 0) & 255) << 0);
        bArr[33] = (byte) (this.levelThreshold & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_FM.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.psName = null;
        this.piCode = 0;
        this.f619af = 0;
        this.level = 0;
        this.f621mp = 0;
        this.usn = 0;
        this.rds = 0;
        this.f620bw = 0;
        this.pty = 0;
        this.info = 0;
        this.eonPi = 0;
        this.quality = 0;
        this.offset = 0;
        this.af1 = 0;
        this.af2 = 0;
        this.af3 = 0;
        this.af4 = 0;
        this.af5 = 0;
        this.levelThreshold = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 34) {
            Log.e("DiagnosticInfoResponseFm", "Invalid data size. Expects 34, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.psName = new byte[8];
        System.arraycopy(bArr, 1, this.psName, 0, 8);
        this.piCode = (((bArr[9] >>> 0) & 255) << 8) | (((bArr[10] >>> 0) & 255) << 0);
        this.f619af = (bArr[11] >>> 0) & 255;
        this.level = (bArr[12] >>> 0) & 255;
        this.f621mp = (bArr[13] >>> 0) & 255;
        this.usn = (bArr[14] >>> 0) & 255;
        this.rds = (bArr[15] >>> 0) & 255;
        this.f620bw = (bArr[16] >>> 0) & 255;
        this.pty = (bArr[17] >>> 0) & 255;
        this.info = (bArr[18] >>> 0) & 255;
        this.eonPi = (((bArr[19] >>> 0) & 255) << 8) | (((bArr[20] >>> 0) & 255) << 0);
        this.quality = (bArr[21] >>> 0) & 255;
        this.offset = (bArr[22] >>> 0) & 255;
        this.af1 = (((bArr[23] >>> 0) & 255) << 8) | (((bArr[24] >>> 0) & 255) << 0);
        this.af2 = (((bArr[25] >>> 0) & 255) << 8) | (((bArr[26] >>> 0) & 255) << 0);
        this.af3 = (((bArr[27] >>> 0) & 255) << 8) | (((bArr[28] >>> 0) & 255) << 0);
        this.af4 = (((bArr[29] >>> 0) & 255) << 8) | (((bArr[30] >>> 0) & 255) << 0);
        this.af5 = (((bArr[31] >>> 0) & 255) << 8) | (((bArr[32] >>> 0) & 255) << 0);
        this.levelThreshold = (bArr[33] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.psName = parcel.createByteArray();
        this.piCode = parcel.readInt();
        this.f619af = parcel.readInt();
        this.level = parcel.readInt();
        this.f621mp = parcel.readInt();
        this.usn = parcel.readInt();
        this.rds = parcel.readInt();
        this.f620bw = parcel.readInt();
        this.pty = parcel.readInt();
        this.info = parcel.readInt();
        this.eonPi = parcel.readInt();
        this.quality = parcel.readInt();
        this.offset = parcel.readInt();
        this.af1 = parcel.readInt();
        this.af2 = parcel.readInt();
        this.af3 = parcel.readInt();
        this.af4 = parcel.readInt();
        this.af5 = parcel.readInt();
        this.levelThreshold = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseFm(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_FM.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append(", ");
        stringBuffer.append("piCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.piCode));
        stringBuffer.append(", ");
        stringBuffer.append("af=");
        stringBuffer.append("0x" + Integer.toHexString(this.f619af));
        stringBuffer.append(", ");
        stringBuffer.append("level=");
        stringBuffer.append("0x" + Integer.toHexString(this.level));
        stringBuffer.append(", ");
        stringBuffer.append("mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.f621mp));
        stringBuffer.append(", ");
        stringBuffer.append("usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.usn));
        stringBuffer.append(", ");
        stringBuffer.append("rds=");
        stringBuffer.append("0x" + Integer.toHexString(this.rds));
        stringBuffer.append(", ");
        stringBuffer.append("bw=");
        stringBuffer.append("0x" + Integer.toHexString(this.f620bw));
        stringBuffer.append(", ");
        stringBuffer.append("pty=");
        stringBuffer.append("0x" + Integer.toHexString(this.pty));
        stringBuffer.append(", ");
        stringBuffer.append("info=");
        stringBuffer.append("0x" + Integer.toHexString(this.info));
        stringBuffer.append(", ");
        stringBuffer.append("eonPi=");
        stringBuffer.append("0x" + Integer.toHexString(this.eonPi));
        stringBuffer.append(", ");
        stringBuffer.append("quality=");
        stringBuffer.append("0x" + Integer.toHexString(this.quality));
        stringBuffer.append(", ");
        stringBuffer.append("offset=");
        stringBuffer.append("0x" + Integer.toHexString(this.offset));
        stringBuffer.append(", ");
        stringBuffer.append("af1=");
        stringBuffer.append("0x" + Integer.toHexString(this.af1));
        stringBuffer.append(", ");
        stringBuffer.append("af2=");
        stringBuffer.append("0x" + Integer.toHexString(this.af2));
        stringBuffer.append(", ");
        stringBuffer.append("af3=");
        stringBuffer.append("0x" + Integer.toHexString(this.af3));
        stringBuffer.append(", ");
        stringBuffer.append("af4=");
        stringBuffer.append("0x" + Integer.toHexString(this.af4));
        stringBuffer.append(", ");
        stringBuffer.append("af5=");
        stringBuffer.append("0x" + Integer.toHexString(this.af5));
        stringBuffer.append(", ");
        stringBuffer.append("levelThreshold=");
        stringBuffer.append("0x" + Integer.toHexString(this.levelThreshold));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseFm diagnosticInfoResponseFm = (DiagnosticInfoResponseFm) iVIMessage;
            if (diagnosticInfoResponseFm.mode >= 0) {
                this.mode = diagnosticInfoResponseFm.mode;
            }
            if (diagnosticInfoResponseFm.psName != null) {
                if (diagnosticInfoResponseFm.psName.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg psName. Expected size is 8, but " + diagnosticInfoResponseFm.psName.length + " is given");
                }
                this.psName = (byte[]) diagnosticInfoResponseFm.psName.clone();
            }
            if (diagnosticInfoResponseFm.piCode >= 0) {
                this.piCode = diagnosticInfoResponseFm.piCode;
            }
            if (diagnosticInfoResponseFm.f619af >= 0) {
                this.f619af = diagnosticInfoResponseFm.f619af;
            }
            if (diagnosticInfoResponseFm.level >= 0) {
                this.level = diagnosticInfoResponseFm.level;
            }
            if (diagnosticInfoResponseFm.f621mp >= 0) {
                this.f621mp = diagnosticInfoResponseFm.f621mp;
            }
            if (diagnosticInfoResponseFm.usn >= 0) {
                this.usn = diagnosticInfoResponseFm.usn;
            }
            if (diagnosticInfoResponseFm.rds >= 0) {
                this.rds = diagnosticInfoResponseFm.rds;
            }
            if (diagnosticInfoResponseFm.f620bw >= 0) {
                this.f620bw = diagnosticInfoResponseFm.f620bw;
            }
            if (diagnosticInfoResponseFm.pty >= 0) {
                this.pty = diagnosticInfoResponseFm.pty;
            }
            if (diagnosticInfoResponseFm.info >= 0) {
                this.info = diagnosticInfoResponseFm.info;
            }
            if (diagnosticInfoResponseFm.eonPi >= 0) {
                this.eonPi = diagnosticInfoResponseFm.eonPi;
            }
            if (diagnosticInfoResponseFm.quality >= 0) {
                this.quality = diagnosticInfoResponseFm.quality;
            }
            if (diagnosticInfoResponseFm.offset >= 0) {
                this.offset = diagnosticInfoResponseFm.offset;
            }
            if (diagnosticInfoResponseFm.af1 >= 0) {
                this.af1 = diagnosticInfoResponseFm.af1;
            }
            if (diagnosticInfoResponseFm.af2 >= 0) {
                this.af2 = diagnosticInfoResponseFm.af2;
            }
            if (diagnosticInfoResponseFm.af3 >= 0) {
                this.af3 = diagnosticInfoResponseFm.af3;
            }
            if (diagnosticInfoResponseFm.af4 >= 0) {
                this.af4 = diagnosticInfoResponseFm.af4;
            }
            if (diagnosticInfoResponseFm.af5 >= 0) {
                this.af5 = diagnosticInfoResponseFm.af5;
            }
            if (diagnosticInfoResponseFm.levelThreshold >= 0) {
                this.levelThreshold = diagnosticInfoResponseFm.levelThreshold;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeByteArray(this.psName);
        parcel.writeInt(this.piCode);
        parcel.writeInt(this.f619af);
        parcel.writeInt(this.level);
        parcel.writeInt(this.f621mp);
        parcel.writeInt(this.usn);
        parcel.writeInt(this.rds);
        parcel.writeInt(this.f620bw);
        parcel.writeInt(this.pty);
        parcel.writeInt(this.info);
        parcel.writeInt(this.eonPi);
        parcel.writeInt(this.quality);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.af1);
        parcel.writeInt(this.af2);
        parcel.writeInt(this.af3);
        parcel.writeInt(this.af4);
        parcel.writeInt(this.af5);
        parcel.writeInt(this.levelThreshold);
    }
}
