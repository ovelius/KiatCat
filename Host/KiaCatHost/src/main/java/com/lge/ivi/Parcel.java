package com.lge.ivi;

public interface Parcel {
    int readInt();
    void writeInt(int i);
    byte[] createByteArray();
    void writeByteArray(byte[] b);
    int[] createIntArray();
    void writeIntArray(int[] i);
    void readIntArray(int[] i);
}
