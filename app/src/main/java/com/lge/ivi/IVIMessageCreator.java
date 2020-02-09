package com.lge.ivi;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/* renamed from: com.lge.ivi.x */
final class IVIMessageCreator implements Creator {
    IVIMessageCreator() {
    }

    /* renamed from: a */
    public IVIMessage createFromParcel(Parcel parcel) {
        IVIMessage instance = IVIMessageFactory.getInstance(parcel.readInt());
        if (instance != null) {
            instance.readParcel(parcel);
        }
        return instance;
    }

    /* renamed from: a */
    public IVIMessage[] newArray(int i) {
        return new IVIMessage[i];
    }
}
