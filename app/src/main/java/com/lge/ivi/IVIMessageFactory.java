package com.lge.ivi;

public class IVIMessageFactory {
    public static IVIMessage getInstance(int i) {
        IVIMessage iVIMessage;
        eIVIMessage eClass = eIVIMessage.getEClass(i);
        if (eClass == null) {
            return null;
        }
        try {
            iVIMessage = (IVIMessage) eClass.f380c.newInstance();
        } catch (IllegalAccessException e) {
            iVIMessage = null;
        } catch (InstantiationException e2) {
            iVIMessage = null;
        }
        return iVIMessage;
    }

    public static IVIMessage parse(int i, byte[] bArr, int i2) {
        IVIMessage instance = getInstance(i);
        if (instance == null || !instance.parse(bArr, i2)) {
            return null;
        }
        return instance;
    }
}
