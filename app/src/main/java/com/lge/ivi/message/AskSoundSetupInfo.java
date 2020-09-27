package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskSoundSetupInfo extends IVIMessage {
    public int auxBass = -1;
    public int auxMid = -1;
    public int auxTreble = -1;
    public int balance = -1;
    public int bass = -1;
    public int beep = -1;
    public int fader = -1;
    public int mid = -1;
    public int sdvc = -1;
    public int surround = -1;
    public int treble = -1;
    public int variableEq = -1;

    public byte[] compose() {
        byte[] bArr = new byte[18];
        bArr[0] = (byte) (this.bass & 255);
        bArr[1] = (byte) (this.mid & 255);
        bArr[2] = (byte) (this.treble & 255);
        bArr[3] = (byte) (this.balance & 255);
        bArr[4] = (byte) (this.fader & 255);
        bArr[5] = (byte) (this.variableEq & 255);
        bArr[6] = (byte) (this.sdvc & 255);
        bArr[7] = (byte) (this.surround & 255);
        bArr[8] = (byte) (this.beep & 255);
        bArr[9] = (byte) (this.auxBass & 255);
        bArr[10] = (byte) (this.auxMid & 255);
        bArr[11] = (byte) (this.auxTreble & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_SOUND_SETUP_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.bass = 0;
        this.mid = 0;
        this.treble = 0;
        this.balance = 0;
        this.fader = 0;
        this.variableEq = 0;
        this.sdvc = 0;
        this.surround = 0;
        this.beep = 0;
        this.auxBass = 0;
        this.auxMid = 0;
        this.auxTreble = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 18) {
            Log.e("AskSoundSetupInfo", "Invalid data size. Expects 18, but " + bArr.length + " is given");
            return false;
        }
        this.bass = (bArr[0] >>> 0) & 255;
        this.mid = (bArr[1] >>> 0) & 255;
        this.treble = (bArr[2] >>> 0) & 255;
        this.balance = (bArr[3] >>> 0) & 255;
        this.fader = (bArr[4] >>> 0) & 255;
        this.variableEq = (bArr[5] >>> 0) & 255;
        this.sdvc = (bArr[6] >>> 0) & 255;
        this.surround = (bArr[7] >>> 0) & 255;
        this.beep = (bArr[8] >>> 0) & 255;
        this.auxBass = (bArr[9] >>> 0) & 255;
        this.auxMid = (bArr[10] >>> 0) & 255;
        this.auxTreble = (bArr[11] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.bass = parcel.readInt();
        this.mid = parcel.readInt();
        this.treble = parcel.readInt();
        this.balance = parcel.readInt();
        this.fader = parcel.readInt();
        this.variableEq = parcel.readInt();
        this.sdvc = parcel.readInt();
        this.surround = parcel.readInt();
        this.beep = parcel.readInt();
        this.auxBass = parcel.readInt();
        this.auxMid = parcel.readInt();
        this.auxTreble = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskSoundSetupInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_SOUND_SETUP_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("bass=");
        stringBuffer.append("0x" + Integer.toHexString(this.bass));
        stringBuffer.append(", ");
        stringBuffer.append("mid=");
        stringBuffer.append("0x" + Integer.toHexString(this.mid));
        stringBuffer.append(", ");
        stringBuffer.append("treble=");
        stringBuffer.append("0x" + Integer.toHexString(this.treble));
        stringBuffer.append(", ");
        stringBuffer.append("balance=");
        stringBuffer.append("0x" + Integer.toHexString(this.balance));
        stringBuffer.append(", ");
        stringBuffer.append("fader=");
        stringBuffer.append("0x" + Integer.toHexString(this.fader));
        stringBuffer.append(", ");
        stringBuffer.append("variableEq=");
        stringBuffer.append("0x" + Integer.toHexString(this.variableEq));
        stringBuffer.append(", ");
        stringBuffer.append("sdvc=");
        stringBuffer.append("0x" + Integer.toHexString(this.sdvc));
        stringBuffer.append(", ");
        stringBuffer.append("surround=");
        stringBuffer.append("0x" + Integer.toHexString(this.surround));
        stringBuffer.append(", ");
        stringBuffer.append("beep=");
        stringBuffer.append("0x" + Integer.toHexString(this.beep));
        stringBuffer.append(", ");
        stringBuffer.append("auxBass=");
        stringBuffer.append("0x" + Integer.toHexString(this.auxBass));
        stringBuffer.append(", ");
        stringBuffer.append("auxMid=");
        stringBuffer.append("0x" + Integer.toHexString(this.auxMid));
        stringBuffer.append(", ");
        stringBuffer.append("auxTreble=");
        stringBuffer.append("0x" + Integer.toHexString(this.auxTreble));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskSoundSetupInfo askSoundSetupInfo = (AskSoundSetupInfo) iVIMessage;
            if (askSoundSetupInfo.bass >= 0) {
                this.bass = askSoundSetupInfo.bass;
            }
            if (askSoundSetupInfo.mid >= 0) {
                this.mid = askSoundSetupInfo.mid;
            }
            if (askSoundSetupInfo.treble >= 0) {
                this.treble = askSoundSetupInfo.treble;
            }
            if (askSoundSetupInfo.balance >= 0) {
                this.balance = askSoundSetupInfo.balance;
            }
            if (askSoundSetupInfo.fader >= 0) {
                this.fader = askSoundSetupInfo.fader;
            }
            if (askSoundSetupInfo.variableEq >= 0) {
                this.variableEq = askSoundSetupInfo.variableEq;
            }
            if (askSoundSetupInfo.sdvc >= 0) {
                this.sdvc = askSoundSetupInfo.sdvc;
            }
            if (askSoundSetupInfo.surround >= 0) {
                this.surround = askSoundSetupInfo.surround;
            }
            if (askSoundSetupInfo.beep >= 0) {
                this.beep = askSoundSetupInfo.beep;
            }
            if (askSoundSetupInfo.auxBass >= 0) {
                this.auxBass = askSoundSetupInfo.auxBass;
            }
            if (askSoundSetupInfo.auxMid >= 0) {
                this.auxMid = askSoundSetupInfo.auxMid;
            }
            if (askSoundSetupInfo.auxTreble >= 0) {
                this.auxTreble = askSoundSetupInfo.auxTreble;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.bass);
        parcel.writeInt(this.mid);
        parcel.writeInt(this.treble);
        parcel.writeInt(this.balance);
        parcel.writeInt(this.fader);
        parcel.writeInt(this.variableEq);
        parcel.writeInt(this.sdvc);
        parcel.writeInt(this.surround);
        parcel.writeInt(this.beep);
        parcel.writeInt(this.auxBass);
        parcel.writeInt(this.auxMid);
        parcel.writeInt(this.auxTreble);
    }
}
