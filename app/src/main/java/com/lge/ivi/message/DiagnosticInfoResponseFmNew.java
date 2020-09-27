package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseFmNew extends IVIMessage {
    public int af1 = -1;
    public int af1Fs = -1;
    public int af1Mp = -1;
    public int af1Q = -1;
    public int af1Usn = -1;
    public int af2 = -1;
    public int af2Fs = -1;
    public int af2Mp = -1;
    public int af2Q = -1;
    public int af2Usn = -1;
    public int af3 = -1;
    public int af3Fs = -1;
    public int af3Mp = -1;
    public int af3Q = -1;
    public int af3Usn = -1;
    public int af4 = -1;
    public int af4Fs = -1;
    public int af4Mp = -1;
    public int af4Q = -1;
    public int af4Usn = -1;
    public int af5 = -1;
    public int af5Fs = -1;
    public int af5Mp = -1;
    public int af5Q = -1;
    public int af5Usn = -1;

    /* renamed from: fs */
    public int f622fs = -1;
    public int mode = -1;

    /* renamed from: mp */
    public int f623mp = -1;
    public int nowpll = -1;
    public int pacs = -1;
    public int piCode = -1;
    public byte[] psName;
    public int pty = -1;

    /* renamed from: q */
    public int f624q = -1;
    public int rds = -1;
    public int usn = -1;

    public byte[] compose() {
        byte[] bArr = new byte[44];
        bArr[0] = (byte) (this.mode & 255);
        if (this.psName != null) {
            System.arraycopy(this.psName, 0, bArr, 1, 8);
        }
        bArr[9] = (byte) ((this.piCode >>> 8) & 255);
        bArr[10] = (byte) (((this.piCode >>> 0) & 255) << 0);
        bArr[11] = (byte) (this.nowpll & 255);
        bArr[12] = (byte) (this.f622fs & 255);
        bArr[13] = (byte) (this.f623mp & 255);
        bArr[14] = (byte) (this.usn & 255);
        bArr[15] = (byte) (this.rds & 255);
        bArr[16] = (byte) (this.pacs & 255);
        bArr[17] = (byte) (this.pty & 255);
        bArr[18] = (byte) (this.f624q & 255);
        bArr[19] = (byte) (this.af1 & 255);
        bArr[20] = (byte) (this.af1Q & 255);
        bArr[21] = (byte) (this.af1Fs & 255);
        bArr[22] = (byte) (this.af1Mp & 255);
        bArr[23] = (byte) (this.af1Usn & 255);
        bArr[24] = (byte) (this.af2 & 255);
        bArr[25] = (byte) (this.af2Q & 255);
        bArr[26] = (byte) (this.af2Fs & 255);
        bArr[27] = (byte) (this.af2Mp & 255);
        bArr[28] = (byte) (this.af2Usn & 255);
        bArr[29] = (byte) (this.af3 & 255);
        bArr[30] = (byte) (this.af3Q & 255);
        bArr[31] = (byte) (this.af3Fs & 255);
        bArr[32] = (byte) (this.af3Mp & 255);
        bArr[33] = (byte) (this.af3Usn & 255);
        bArr[34] = (byte) (this.af4 & 255);
        bArr[35] = (byte) (this.af4Q & 255);
        bArr[36] = (byte) (this.af4Fs & 255);
        bArr[37] = (byte) (this.af4Mp & 255);
        bArr[38] = (byte) (this.af4Usn & 255);
        bArr[39] = (byte) (this.af5 & 255);
        bArr[40] = (byte) (this.af5Q & 255);
        bArr[41] = (byte) (this.af5Fs & 255);
        bArr[42] = (byte) (this.af5Mp & 255);
        bArr[43] = (byte) (this.af5Usn & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_FM_NEW.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.psName = null;
        this.piCode = 0;
        this.nowpll = 0;
        this.f622fs = 0;
        this.f623mp = 0;
        this.usn = 0;
        this.rds = 0;
        this.pacs = 0;
        this.pty = 0;
        this.f624q = 0;
        this.af1 = 0;
        this.af1Q = 0;
        this.af1Fs = 0;
        this.af1Mp = 0;
        this.af1Usn = 0;
        this.af2 = 0;
        this.af2Q = 0;
        this.af2Fs = 0;
        this.af2Mp = 0;
        this.af2Usn = 0;
        this.af3 = 0;
        this.af3Q = 0;
        this.af3Fs = 0;
        this.af3Mp = 0;
        this.af3Usn = 0;
        this.af4 = 0;
        this.af4Q = 0;
        this.af4Fs = 0;
        this.af4Mp = 0;
        this.af4Usn = 0;
        this.af5 = 0;
        this.af5Q = 0;
        this.af5Fs = 0;
        this.af5Mp = 0;
        this.af5Usn = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 44) {
            Log.e("DiagnosticInfoResponseFmNew", "Invalid data size. Expects 44, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.psName = new byte[8];
        System.arraycopy(bArr, 1, this.psName, 0, 8);
        this.piCode = (((bArr[9] >>> 0) & 255) << 8) | (((bArr[10] >>> 0) & 255) << 0);
        this.nowpll = (bArr[11] >>> 0) & 255;
        this.f622fs = (bArr[12] >>> 0) & 255;
        this.f623mp = (bArr[13] >>> 0) & 255;
        this.usn = (bArr[14] >>> 0) & 255;
        this.rds = (bArr[15] >>> 0) & 255;
        this.pacs = (bArr[16] >>> 0) & 255;
        this.pty = (bArr[17] >>> 0) & 255;
        this.f624q = (bArr[18] >>> 0) & 255;
        this.af1 = (bArr[19] >>> 0) & 255;
        this.af1Q = (bArr[20] >>> 0) & 255;
        this.af1Fs = (bArr[21] >>> 0) & 255;
        this.af1Mp = (bArr[22] >>> 0) & 255;
        this.af1Usn = (bArr[23] >>> 0) & 255;
        this.af2 = (bArr[24] >>> 0) & 255;
        this.af2Q = (bArr[25] >>> 0) & 255;
        this.af2Fs = (bArr[26] >>> 0) & 255;
        this.af2Mp = (bArr[27] >>> 0) & 255;
        this.af2Usn = (bArr[28] >>> 0) & 255;
        this.af3 = (bArr[29] >>> 0) & 255;
        this.af3Q = (bArr[30] >>> 0) & 255;
        this.af3Fs = (bArr[31] >>> 0) & 255;
        this.af3Mp = (bArr[32] >>> 0) & 255;
        this.af3Usn = (bArr[33] >>> 0) & 255;
        this.af4 = (bArr[34] >>> 0) & 255;
        this.af4Q = (bArr[35] >>> 0) & 255;
        this.af4Fs = (bArr[36] >>> 0) & 255;
        this.af4Mp = (bArr[37] >>> 0) & 255;
        this.af4Usn = (bArr[38] >>> 0) & 255;
        this.af5 = (bArr[39] >>> 0) & 255;
        this.af5Q = (bArr[40] >>> 0) & 255;
        this.af5Fs = (bArr[41] >>> 0) & 255;
        this.af5Mp = (bArr[42] >>> 0) & 255;
        this.af5Usn = (bArr[43] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.psName = parcel.createByteArray();
        this.piCode = parcel.readInt();
        this.nowpll = parcel.readInt();
        this.f622fs = parcel.readInt();
        this.f623mp = parcel.readInt();
        this.usn = parcel.readInt();
        this.rds = parcel.readInt();
        this.pacs = parcel.readInt();
        this.pty = parcel.readInt();
        this.f624q = parcel.readInt();
        this.af1 = parcel.readInt();
        this.af1Q = parcel.readInt();
        this.af1Fs = parcel.readInt();
        this.af1Mp = parcel.readInt();
        this.af1Usn = parcel.readInt();
        this.af2 = parcel.readInt();
        this.af2Q = parcel.readInt();
        this.af2Fs = parcel.readInt();
        this.af2Mp = parcel.readInt();
        this.af2Usn = parcel.readInt();
        this.af3 = parcel.readInt();
        this.af3Q = parcel.readInt();
        this.af3Fs = parcel.readInt();
        this.af3Mp = parcel.readInt();
        this.af3Usn = parcel.readInt();
        this.af4 = parcel.readInt();
        this.af4Q = parcel.readInt();
        this.af4Fs = parcel.readInt();
        this.af4Mp = parcel.readInt();
        this.af4Usn = parcel.readInt();
        this.af5 = parcel.readInt();
        this.af5Q = parcel.readInt();
        this.af5Fs = parcel.readInt();
        this.af5Mp = parcel.readInt();
        this.af5Usn = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseFmNew(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_FM_NEW.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append(", ");
        stringBuffer.append("piCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.piCode));
        stringBuffer.append(", ");
        stringBuffer.append("nowpll=");
        stringBuffer.append("0x" + Integer.toHexString(this.nowpll));
        stringBuffer.append(", ");
        stringBuffer.append("fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.f622fs));
        stringBuffer.append(", ");
        stringBuffer.append("mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.f623mp));
        stringBuffer.append(", ");
        stringBuffer.append("usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.usn));
        stringBuffer.append(", ");
        stringBuffer.append("rds=");
        stringBuffer.append("0x" + Integer.toHexString(this.rds));
        stringBuffer.append(", ");
        stringBuffer.append("pacs=");
        stringBuffer.append("0x" + Integer.toHexString(this.pacs));
        stringBuffer.append(", ");
        stringBuffer.append("pty=");
        stringBuffer.append("0x" + Integer.toHexString(this.pty));
        stringBuffer.append(", ");
        stringBuffer.append("q=");
        stringBuffer.append("0x" + Integer.toHexString(this.f624q));
        stringBuffer.append(", ");
        stringBuffer.append("af1=");
        stringBuffer.append("0x" + Integer.toHexString(this.af1));
        stringBuffer.append(", ");
        stringBuffer.append("af1Q=");
        stringBuffer.append("0x" + Integer.toHexString(this.af1Q));
        stringBuffer.append(", ");
        stringBuffer.append("af1Fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.af1Fs));
        stringBuffer.append(", ");
        stringBuffer.append("af1Mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.af1Mp));
        stringBuffer.append(", ");
        stringBuffer.append("af1Usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.af1Usn));
        stringBuffer.append(", ");
        stringBuffer.append("af2=");
        stringBuffer.append("0x" + Integer.toHexString(this.af2));
        stringBuffer.append(", ");
        stringBuffer.append("af2Q=");
        stringBuffer.append("0x" + Integer.toHexString(this.af2Q));
        stringBuffer.append(", ");
        stringBuffer.append("af2Fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.af2Fs));
        stringBuffer.append(", ");
        stringBuffer.append("af2Mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.af2Mp));
        stringBuffer.append(", ");
        stringBuffer.append("af2Usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.af2Usn));
        stringBuffer.append(", ");
        stringBuffer.append("af3=");
        stringBuffer.append("0x" + Integer.toHexString(this.af3));
        stringBuffer.append(", ");
        stringBuffer.append("af3Q=");
        stringBuffer.append("0x" + Integer.toHexString(this.af3Q));
        stringBuffer.append(", ");
        stringBuffer.append("af3Fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.af3Fs));
        stringBuffer.append(", ");
        stringBuffer.append("af3Mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.af3Mp));
        stringBuffer.append(", ");
        stringBuffer.append("af3Usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.af3Usn));
        stringBuffer.append(", ");
        stringBuffer.append("af4=");
        stringBuffer.append("0x" + Integer.toHexString(this.af4));
        stringBuffer.append(", ");
        stringBuffer.append("af4Q=");
        stringBuffer.append("0x" + Integer.toHexString(this.af4Q));
        stringBuffer.append(", ");
        stringBuffer.append("af4Fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.af4Fs));
        stringBuffer.append(", ");
        stringBuffer.append("af4Mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.af4Mp));
        stringBuffer.append(", ");
        stringBuffer.append("af4Usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.af4Usn));
        stringBuffer.append(", ");
        stringBuffer.append("af5=");
        stringBuffer.append("0x" + Integer.toHexString(this.af5));
        stringBuffer.append(", ");
        stringBuffer.append("af5Q=");
        stringBuffer.append("0x" + Integer.toHexString(this.af5Q));
        stringBuffer.append(", ");
        stringBuffer.append("af5Fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.af5Fs));
        stringBuffer.append(", ");
        stringBuffer.append("af5Mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.af5Mp));
        stringBuffer.append(", ");
        stringBuffer.append("af5Usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.af5Usn));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseFmNew diagnosticInfoResponseFmNew = (DiagnosticInfoResponseFmNew) iVIMessage;
            if (diagnosticInfoResponseFmNew.mode >= 0) {
                this.mode = diagnosticInfoResponseFmNew.mode;
            }
            if (diagnosticInfoResponseFmNew.psName != null) {
                if (diagnosticInfoResponseFmNew.psName.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg psName. Expected size is 8, but " + diagnosticInfoResponseFmNew.psName.length + " is given");
                }
                this.psName = (byte[]) diagnosticInfoResponseFmNew.psName.clone();
            }
            if (diagnosticInfoResponseFmNew.piCode >= 0) {
                this.piCode = diagnosticInfoResponseFmNew.piCode;
            }
            if (diagnosticInfoResponseFmNew.nowpll >= 0) {
                this.nowpll = diagnosticInfoResponseFmNew.nowpll;
            }
            if (diagnosticInfoResponseFmNew.f622fs >= 0) {
                this.f622fs = diagnosticInfoResponseFmNew.f622fs;
            }
            if (diagnosticInfoResponseFmNew.f623mp >= 0) {
                this.f623mp = diagnosticInfoResponseFmNew.f623mp;
            }
            if (diagnosticInfoResponseFmNew.usn >= 0) {
                this.usn = diagnosticInfoResponseFmNew.usn;
            }
            if (diagnosticInfoResponseFmNew.rds >= 0) {
                this.rds = diagnosticInfoResponseFmNew.rds;
            }
            if (diagnosticInfoResponseFmNew.pacs >= 0) {
                this.pacs = diagnosticInfoResponseFmNew.pacs;
            }
            if (diagnosticInfoResponseFmNew.pty >= 0) {
                this.pty = diagnosticInfoResponseFmNew.pty;
            }
            if (diagnosticInfoResponseFmNew.f624q >= 0) {
                this.f624q = diagnosticInfoResponseFmNew.f624q;
            }
            if (diagnosticInfoResponseFmNew.af1 >= 0) {
                this.af1 = diagnosticInfoResponseFmNew.af1;
            }
            if (diagnosticInfoResponseFmNew.af1Q >= 0) {
                this.af1Q = diagnosticInfoResponseFmNew.af1Q;
            }
            if (diagnosticInfoResponseFmNew.af1Fs >= 0) {
                this.af1Fs = diagnosticInfoResponseFmNew.af1Fs;
            }
            if (diagnosticInfoResponseFmNew.af1Mp >= 0) {
                this.af1Mp = diagnosticInfoResponseFmNew.af1Mp;
            }
            if (diagnosticInfoResponseFmNew.af1Usn >= 0) {
                this.af1Usn = diagnosticInfoResponseFmNew.af1Usn;
            }
            if (diagnosticInfoResponseFmNew.af2 >= 0) {
                this.af2 = diagnosticInfoResponseFmNew.af2;
            }
            if (diagnosticInfoResponseFmNew.af2Q >= 0) {
                this.af2Q = diagnosticInfoResponseFmNew.af2Q;
            }
            if (diagnosticInfoResponseFmNew.af2Fs >= 0) {
                this.af2Fs = diagnosticInfoResponseFmNew.af2Fs;
            }
            if (diagnosticInfoResponseFmNew.af2Mp >= 0) {
                this.af2Mp = diagnosticInfoResponseFmNew.af2Mp;
            }
            if (diagnosticInfoResponseFmNew.af2Usn >= 0) {
                this.af2Usn = diagnosticInfoResponseFmNew.af2Usn;
            }
            if (diagnosticInfoResponseFmNew.af3 >= 0) {
                this.af3 = diagnosticInfoResponseFmNew.af3;
            }
            if (diagnosticInfoResponseFmNew.af3Q >= 0) {
                this.af3Q = diagnosticInfoResponseFmNew.af3Q;
            }
            if (diagnosticInfoResponseFmNew.af3Fs >= 0) {
                this.af3Fs = diagnosticInfoResponseFmNew.af3Fs;
            }
            if (diagnosticInfoResponseFmNew.af3Mp >= 0) {
                this.af3Mp = diagnosticInfoResponseFmNew.af3Mp;
            }
            if (diagnosticInfoResponseFmNew.af3Usn >= 0) {
                this.af3Usn = diagnosticInfoResponseFmNew.af3Usn;
            }
            if (diagnosticInfoResponseFmNew.af4 >= 0) {
                this.af4 = diagnosticInfoResponseFmNew.af4;
            }
            if (diagnosticInfoResponseFmNew.af4Q >= 0) {
                this.af4Q = diagnosticInfoResponseFmNew.af4Q;
            }
            if (diagnosticInfoResponseFmNew.af4Fs >= 0) {
                this.af4Fs = diagnosticInfoResponseFmNew.af4Fs;
            }
            if (diagnosticInfoResponseFmNew.af4Mp >= 0) {
                this.af4Mp = diagnosticInfoResponseFmNew.af4Mp;
            }
            if (diagnosticInfoResponseFmNew.af4Usn >= 0) {
                this.af4Usn = diagnosticInfoResponseFmNew.af4Usn;
            }
            if (diagnosticInfoResponseFmNew.af5 >= 0) {
                this.af5 = diagnosticInfoResponseFmNew.af5;
            }
            if (diagnosticInfoResponseFmNew.af5Q >= 0) {
                this.af5Q = diagnosticInfoResponseFmNew.af5Q;
            }
            if (diagnosticInfoResponseFmNew.af5Fs >= 0) {
                this.af5Fs = diagnosticInfoResponseFmNew.af5Fs;
            }
            if (diagnosticInfoResponseFmNew.af5Mp >= 0) {
                this.af5Mp = diagnosticInfoResponseFmNew.af5Mp;
            }
            if (diagnosticInfoResponseFmNew.af5Usn >= 0) {
                this.af5Usn = diagnosticInfoResponseFmNew.af5Usn;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeByteArray(this.psName);
        parcel.writeInt(this.piCode);
        parcel.writeInt(this.nowpll);
        parcel.writeInt(this.f622fs);
        parcel.writeInt(this.f623mp);
        parcel.writeInt(this.usn);
        parcel.writeInt(this.rds);
        parcel.writeInt(this.pacs);
        parcel.writeInt(this.pty);
        parcel.writeInt(this.f624q);
        parcel.writeInt(this.af1);
        parcel.writeInt(this.af1Q);
        parcel.writeInt(this.af1Fs);
        parcel.writeInt(this.af1Mp);
        parcel.writeInt(this.af1Usn);
        parcel.writeInt(this.af2);
        parcel.writeInt(this.af2Q);
        parcel.writeInt(this.af2Fs);
        parcel.writeInt(this.af2Mp);
        parcel.writeInt(this.af2Usn);
        parcel.writeInt(this.af3);
        parcel.writeInt(this.af3Q);
        parcel.writeInt(this.af3Fs);
        parcel.writeInt(this.af3Mp);
        parcel.writeInt(this.af3Usn);
        parcel.writeInt(this.af4);
        parcel.writeInt(this.af4Q);
        parcel.writeInt(this.af4Fs);
        parcel.writeInt(this.af4Mp);
        parcel.writeInt(this.af4Usn);
        parcel.writeInt(this.af5);
        parcel.writeInt(this.af5Q);
        parcel.writeInt(this.af5Fs);
        parcel.writeInt(this.af5Mp);
        parcel.writeInt(this.af5Usn);
    }
}
