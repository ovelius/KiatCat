package com.lge.ivi;

public class OnIVIMessageListener {
    public void onIVIMessage(IVIMessage m) {
    }

    public void onIVIRawMessage(int cmd, byte[] data, int len) {
        IVIMessage m = IVIMessageFactory.parse(cmd, data, len);
        if (m != null) {
            onIVIMessage(m);
        }
    }
}
