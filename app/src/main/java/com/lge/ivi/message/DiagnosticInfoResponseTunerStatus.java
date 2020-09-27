package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseTunerStatus extends IVIMessage {

    /* renamed from: fs */
    public int f630fs = -1;
    public int mode = -1;

    /* renamed from: mp */
    public int f631mp = -1;
    public int nowpll = -1;
    public int piCode = -1;
    public byte[] psName;

    /* renamed from: q */
    public int f632q = -1;
    public int subMode = -1;
    public int subModeFreq = -1;
    public int subModeFs = -1;
    public int subModeMp = -1;
    public int subModePiCode = -1;
    public byte[] subModePsName;
    public int subModeQ = -1;
    public int subModeUsn = -1;
    public int usn = -1;

    public byte[] compose() {
        byte[] bArr = new byte[32];
        bArr[0] = (byte) (this.mode & 255);
        if (this.psName != null) {
            System.arraycopy(this.psName, 0, bArr, 1, 8);
        }
        bArr[9] = (byte) ((this.piCode >>> 8) & 255);
        bArr[10] = (byte) (((this.piCode >>> 0) & 255) << 0);
        bArr[11] = (byte) (this.nowpll & 255);
        bArr[12] = (byte) (this.f632q & 255);
        bArr[13] = (byte) (this.f630fs & 255);
        bArr[14] = (byte) (this.f631mp & 255);
        bArr[15] = (byte) (this.usn & 255);
        bArr[16] = (byte) (this.subMode & 255);
        if (this.subModePsName != null) {
            System.arraycopy(this.subModePsName, 0, bArr, 17, 8);
        }
        bArr[25] = (byte) ((this.subModePiCode >>> 8) & 255);
        bArr[26] = (byte) (((this.subModePiCode >>> 0) & 255) << 0);
        bArr[27] = (byte) (this.subModeFreq & 255);
        bArr[28] = (byte) (this.subModeQ & 255);
        bArr[29] = (byte) (this.subModeFs & 255);
        bArr[30] = (byte) (this.subModeMp & 255);
        bArr[31] = (byte) (this.subModeUsn & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_TUNER_STATUS.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.psName = null;
        this.piCode = 0;
        this.nowpll = 0;
        this.f632q = 0;
        this.f630fs = 0;
        this.f631mp = 0;
        this.usn = 0;
        this.subMode = 0;
        this.subModePsName = null;
        this.subModePiCode = 0;
        this.subModeFreq = 0;
        this.subModeQ = 0;
        this.subModeFs = 0;
        this.subModeMp = 0;
        this.subModeUsn = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 32) {
            Log.e("DiagnosticInfoResponseTunerStatus", "Invalid data size. Expects 32, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.psName = new byte[8];
        System.arraycopy(bArr, 1, this.psName, 0, 8);
        this.piCode = (((bArr[9] >>> 0) & 255) << 8) | (((bArr[10] >>> 0) & 255) << 0);
        this.nowpll = (bArr[11] >>> 0) & 255;
        this.f632q = (bArr[12] >>> 0) & 255;
        this.f630fs = (bArr[13] >>> 0) & 255;
        this.f631mp = (bArr[14] >>> 0) & 255;
        this.usn = (bArr[15] >>> 0) & 255;
        this.subMode = (bArr[16] >>> 0) & 255;
        this.subModePsName = new byte[8];
        System.arraycopy(bArr, 17, this.subModePsName, 0, 8);
        this.subModePiCode = (((bArr[25] >>> 0) & 255) << 8) | (((bArr[26] >>> 0) & 255) << 0);
        this.subModeFreq = (bArr[27] >>> 0) & 255;
        this.subModeQ = (bArr[28] >>> 0) & 255;
        this.subModeFs = (bArr[29] >>> 0) & 255;
        this.subModeMp = (bArr[30] >>> 0) & 255;
        this.subModeUsn = (bArr[31] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.psName = parcel.createByteArray();
        this.piCode = parcel.readInt();
        this.nowpll = parcel.readInt();
        this.f632q = parcel.readInt();
        this.f630fs = parcel.readInt();
        this.f631mp = parcel.readInt();
        this.usn = parcel.readInt();
        this.subMode = parcel.readInt();
        this.subModePsName = parcel.createByteArray();
        this.subModePiCode = parcel.readInt();
        this.subModeFreq = parcel.readInt();
        this.subModeQ = parcel.readInt();
        this.subModeFs = parcel.readInt();
        this.subModeMp = parcel.readInt();
        this.subModeUsn = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseTunerStatus(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_TUNER_STATUS.getID()));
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
        stringBuffer.append("q=");
        stringBuffer.append("0x" + Integer.toHexString(this.f632q));
        stringBuffer.append(", ");
        stringBuffer.append("fs=");
        stringBuffer.append("0x" + Integer.toHexString(this.f630fs));
        stringBuffer.append(", ");
        stringBuffer.append("mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.f631mp));
        stringBuffer.append(", ");
        stringBuffer.append("usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.usn));
        stringBuffer.append(", ");
        stringBuffer.append("subMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.subMode));
        stringBuffer.append(", ");
        stringBuffer.append("subModePiCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.subModePiCode));
        stringBuffer.append(", ");
        stringBuffer.append("subModeFreq=");
        stringBuffer.append("0x" + Integer.toHexString(this.subModeFreq));
        stringBuffer.append(", ");
        stringBuffer.append("subModeQ=");
        stringBuffer.append("0x" + Integer.toHexString(this.subModeQ));
        stringBuffer.append(", ");
        stringBuffer.append("subModeFs=");
        stringBuffer.append("0x" + Integer.toHexString(this.subModeFs));
        stringBuffer.append(", ");
        stringBuffer.append("subModeMp=");
        stringBuffer.append("0x" + Integer.toHexString(this.subModeMp));
        stringBuffer.append(", ");
        stringBuffer.append("subModeUsn=");
        stringBuffer.append("0x" + Integer.toHexString(this.subModeUsn));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseTunerStatus diagnosticInfoResponseTunerStatus = (DiagnosticInfoResponseTunerStatus) iVIMessage;
            if (diagnosticInfoResponseTunerStatus.mode >= 0) {
                this.mode = diagnosticInfoResponseTunerStatus.mode;
            }
            if (diagnosticInfoResponseTunerStatus.psName != null) {
                if (diagnosticInfoResponseTunerStatus.psName.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg psName. Expected size is 8, but " + diagnosticInfoResponseTunerStatus.psName.length + " is given");
                }
                this.psName = (byte[]) diagnosticInfoResponseTunerStatus.psName.clone();
            }
            if (diagnosticInfoResponseTunerStatus.piCode >= 0) {
                this.piCode = diagnosticInfoResponseTunerStatus.piCode;
            }
            if (diagnosticInfoResponseTunerStatus.nowpll >= 0) {
                this.nowpll = diagnosticInfoResponseTunerStatus.nowpll;
            }
            if (diagnosticInfoResponseTunerStatus.f632q >= 0) {
                this.f632q = diagnosticInfoResponseTunerStatus.f632q;
            }
            if (diagnosticInfoResponseTunerStatus.f630fs >= 0) {
                this.f630fs = diagnosticInfoResponseTunerStatus.f630fs;
            }
            if (diagnosticInfoResponseTunerStatus.f631mp >= 0) {
                this.f631mp = diagnosticInfoResponseTunerStatus.f631mp;
            }
            if (diagnosticInfoResponseTunerStatus.usn >= 0) {
                this.usn = diagnosticInfoResponseTunerStatus.usn;
            }
            if (diagnosticInfoResponseTunerStatus.subMode >= 0) {
                this.subMode = diagnosticInfoResponseTunerStatus.subMode;
            }
            if (diagnosticInfoResponseTunerStatus.subModePsName != null) {
                if (diagnosticInfoResponseTunerStatus.subModePsName.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg subModePsName. Expected size is 8, but " + diagnosticInfoResponseTunerStatus.subModePsName.length + " is given");
                }
                this.subModePsName = (byte[]) diagnosticInfoResponseTunerStatus.subModePsName.clone();
            }
            if (diagnosticInfoResponseTunerStatus.subModePiCode >= 0) {
                this.subModePiCode = diagnosticInfoResponseTunerStatus.subModePiCode;
            }
            if (diagnosticInfoResponseTunerStatus.subModeFreq >= 0) {
                this.subModeFreq = diagnosticInfoResponseTunerStatus.subModeFreq;
            }
            if (diagnosticInfoResponseTunerStatus.subModeQ >= 0) {
                this.subModeQ = diagnosticInfoResponseTunerStatus.subModeQ;
            }
            if (diagnosticInfoResponseTunerStatus.subModeFs >= 0) {
                this.subModeFs = diagnosticInfoResponseTunerStatus.subModeFs;
            }
            if (diagnosticInfoResponseTunerStatus.subModeMp >= 0) {
                this.subModeMp = diagnosticInfoResponseTunerStatus.subModeMp;
            }
            if (diagnosticInfoResponseTunerStatus.subModeUsn >= 0) {
                this.subModeUsn = diagnosticInfoResponseTunerStatus.subModeUsn;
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
        parcel.writeInt(this.f632q);
        parcel.writeInt(this.f630fs);
        parcel.writeInt(this.f631mp);
        parcel.writeInt(this.usn);
        parcel.writeInt(this.subMode);
        parcel.writeByteArray(this.subModePsName);
        parcel.writeInt(this.subModePiCode);
        parcel.writeInt(this.subModeFreq);
        parcel.writeInt(this.subModeQ);
        parcel.writeInt(this.subModeFs);
        parcel.writeInt(this.subModeMp);
        parcel.writeInt(this.subModeUsn);
    }
}
