package com.lge.ivi;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public abstract class IVIMessage implements Parcelable {
    public static final Creator CREATOR = new C0230x();

    public class CommandGroup {
        public static final int ASK_STATUS = 2;
        public static final int CAN = 4;
        public static final int CONTROL = 1;
        public static final int ENGINEERING = 5;
        public static final int ERROR_STATUS = 31;
        public static final int EVENT = 3;
        public static final int PERIODIC = 6;
    }

    public static int getCommandGroup(int i) {
        return (i >> 8) & 31;
    }

    public static int getSubGroup(int i) {
        return i & 255;
    }

    public static boolean isCanId(int i) {
        return getCommandGroup(i) == 4;
    }

    public static boolean isRequest(int i) {
        return ((i >> 15) & 1) == 1;
    }

    public abstract byte[] compose();

    public int describeContents() {
        return 0;
    }

    /* renamed from: id */
    public abstract int mo171id();

    public abstract boolean isCan();

    public abstract void loadDefaults();

    public abstract boolean parse(byte[] bArr, int i);

    /* access modifiers changed from: protected */
    public abstract void readParcel(Parcel parcel);

    public abstract IVIMessage update(IVIMessage iVIMessage);

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(mo171id());
    }
}
