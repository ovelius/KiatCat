package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseSoundA extends IVIMessage {
    public int avc = -1;
    public int balance = -1;
    public int bass = -1;
    public int fader = -1;
    public int hiCut = -1;
    public int loudness = -1;
    public int mid = -1;
    public int mode = -1;
    public int navVol = -1;
    public int phoneVol = -1;
    public int taVol = -1;
    public int treble = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) (this.loudness & 255), (byte) (this.treble & 255), (byte) (this.mid & 255), (byte) (this.bass & 255), (byte) (this.fader & 255), (byte) (this.balance & 255), (byte) (this.hiCut & 255), (byte) (this.navVol & 255), (byte) (this.taVol & 255), (byte) (this.phoneVol & 255), (byte) (this.avc & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_SOUND_A.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.loudness = 0;
        this.treble = 0;
        this.mid = 0;
        this.bass = 0;
        this.fader = 0;
        this.balance = 0;
        this.hiCut = 0;
        this.navVol = 0;
        this.taVol = 0;
        this.phoneVol = 0;
        this.avc = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 12) {
            Log.e("DiagnosticInfoResponseSoundA", "Invalid data size. Expects 12, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.loudness = (bArr[1] >>> 0) & 255;
        this.treble = (bArr[2] >>> 0) & 255;
        this.mid = (bArr[3] >>> 0) & 255;
        this.bass = (bArr[4] >>> 0) & 255;
        this.fader = (bArr[5] >>> 0) & 255;
        this.balance = (bArr[6] >>> 0) & 255;
        this.hiCut = (bArr[7] >>> 0) & 255;
        this.navVol = (bArr[8] >>> 0) & 255;
        this.taVol = (bArr[9] >>> 0) & 255;
        this.phoneVol = (bArr[10] >>> 0) & 255;
        this.avc = (bArr[11] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.loudness = parcel.readInt();
        this.treble = parcel.readInt();
        this.mid = parcel.readInt();
        this.bass = parcel.readInt();
        this.fader = parcel.readInt();
        this.balance = parcel.readInt();
        this.hiCut = parcel.readInt();
        this.navVol = parcel.readInt();
        this.taVol = parcel.readInt();
        this.phoneVol = parcel.readInt();
        this.avc = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseSoundA(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_SOUND_A.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append(", ");
        stringBuffer.append("loudness=");
        stringBuffer.append("0x" + Integer.toHexString(this.loudness));
        stringBuffer.append(", ");
        stringBuffer.append("treble=");
        stringBuffer.append("0x" + Integer.toHexString(this.treble));
        stringBuffer.append(", ");
        stringBuffer.append("mid=");
        stringBuffer.append("0x" + Integer.toHexString(this.mid));
        stringBuffer.append(", ");
        stringBuffer.append("bass=");
        stringBuffer.append("0x" + Integer.toHexString(this.bass));
        stringBuffer.append(", ");
        stringBuffer.append("fader=");
        stringBuffer.append("0x" + Integer.toHexString(this.fader));
        stringBuffer.append(", ");
        stringBuffer.append("balance=");
        stringBuffer.append("0x" + Integer.toHexString(this.balance));
        stringBuffer.append(", ");
        stringBuffer.append("hiCut=");
        stringBuffer.append("0x" + Integer.toHexString(this.hiCut));
        stringBuffer.append(", ");
        stringBuffer.append("navVol=");
        stringBuffer.append("0x" + Integer.toHexString(this.navVol));
        stringBuffer.append(", ");
        stringBuffer.append("taVol=");
        stringBuffer.append("0x" + Integer.toHexString(this.taVol));
        stringBuffer.append(", ");
        stringBuffer.append("phoneVol=");
        stringBuffer.append("0x" + Integer.toHexString(this.phoneVol));
        stringBuffer.append(", ");
        stringBuffer.append("avc=");
        stringBuffer.append("0x" + Integer.toHexString(this.avc));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseSoundA diagnosticInfoResponseSoundA = (DiagnosticInfoResponseSoundA) iVIMessage;
            if (diagnosticInfoResponseSoundA.mode >= 0) {
                this.mode = diagnosticInfoResponseSoundA.mode;
            }
            if (diagnosticInfoResponseSoundA.loudness >= 0) {
                this.loudness = diagnosticInfoResponseSoundA.loudness;
            }
            if (diagnosticInfoResponseSoundA.treble >= 0) {
                this.treble = diagnosticInfoResponseSoundA.treble;
            }
            if (diagnosticInfoResponseSoundA.mid >= 0) {
                this.mid = diagnosticInfoResponseSoundA.mid;
            }
            if (diagnosticInfoResponseSoundA.bass >= 0) {
                this.bass = diagnosticInfoResponseSoundA.bass;
            }
            if (diagnosticInfoResponseSoundA.fader >= 0) {
                this.fader = diagnosticInfoResponseSoundA.fader;
            }
            if (diagnosticInfoResponseSoundA.balance >= 0) {
                this.balance = diagnosticInfoResponseSoundA.balance;
            }
            if (diagnosticInfoResponseSoundA.hiCut >= 0) {
                this.hiCut = diagnosticInfoResponseSoundA.hiCut;
            }
            if (diagnosticInfoResponseSoundA.navVol >= 0) {
                this.navVol = diagnosticInfoResponseSoundA.navVol;
            }
            if (diagnosticInfoResponseSoundA.taVol >= 0) {
                this.taVol = diagnosticInfoResponseSoundA.taVol;
            }
            if (diagnosticInfoResponseSoundA.phoneVol >= 0) {
                this.phoneVol = diagnosticInfoResponseSoundA.phoneVol;
            }
            if (diagnosticInfoResponseSoundA.avc >= 0) {
                this.avc = diagnosticInfoResponseSoundA.avc;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.loudness);
        parcel.writeInt(this.treble);
        parcel.writeInt(this.mid);
        parcel.writeInt(this.bass);
        parcel.writeInt(this.fader);
        parcel.writeInt(this.balance);
        parcel.writeInt(this.hiCut);
        parcel.writeInt(this.navVol);
        parcel.writeInt(this.taVol);
        parcel.writeInt(this.phoneVol);
        parcel.writeInt(this.avc);
    }
}
