package com.lge.ivi.message;

import android.os.Parcel;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;
import java.lang.reflect.Array;
import java.util.Arrays;

public final class CanMkbdHuE01 extends IVIMessage {
    public int[][] mkbdKeyList;

    public static final class MkbdKey {
        public static final int INVALID = 3;
        public static final int KEY_OFF = 0;
        public static final int LONG_KEY_ON = 2;
        public static final int SHORT_KEY_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "KEY_OFF";
                case 1:
                    return "SHORT_KEY_ON";
                case 2:
                    return "LONG_KEY_ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        if (this.mkbdKeyList != null) {
            int i = 0;
            int i2 = 6;
            for (int i3 = 0; i3 < 4; i3++) {
                for (int i4 = 0; i4 < 6; i4++) {
                    bArr[i] = (byte) (bArr[i] | ((byte) ((this.mkbdKeyList[i3][i4] & 3) << i2)));
                    i2 -= 2;
                    if (i2 < 0) {
                        i++;
                        i2 = 6;
                    }
                }
            }
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_MKBD_HU_E_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.mkbdKeyList = null;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v5 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: type inference failed for: r1v13 */
    /* JADX WARNING: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: No candidate types for var: r1v4
      assigns: []
      uses: []
      mth insns count: 41
    	at jadx.core.dex.visitors.typeinference.TypeSearch.fillTypeCandidates(TypeSearch.java:237)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1540)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:53)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runMultiVariableSearch(TypeInferenceVisitor.java:99)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:92)
    	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:27)
    	at jadx.core.dex.visitors.DepthTraversal.lambda$visit$1(DepthTraversal.java:14)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1540)
    	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
    	at jadx.core.ProcessClass.process(ProcessClass.java:30)
    	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:311)
    	at jadx.api.JavaClass.decompile(JavaClass.java:62)
    	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:217)
     */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean parse(byte[] r11, int r12) {
        /*
            r10 = this;
            r9 = 8
            r8 = 6
            r7 = 4
            r2 = 0
            if (r12 == r9) goto L_0x0027
            java.lang.String r0 = "CanMkbdHuE01"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Invalid data size. Expects 8, but "
            java.lang.StringBuilder r1 = r1.append(r3)
            int r3 = r11.length
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = " is given"
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r0, r1)
        L_0x0026:
            return r2
        L_0x0027:
            int[][] r0 = r10.mkbdKeyList
            if (r0 != 0) goto L_0x0039
            int[] r0 = new int[]{r7, r8}
            java.lang.Class r1 = java.lang.Integer.TYPE
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r1, r0)
            int[][] r0 = (int[][]) r0
            r10.mkbdKeyList = r0
        L_0x0039:
            r4 = r2
            r0 = r2
            r1 = r2
        L_0x003c:
            if (r4 >= r7) goto L_0x005a
            r3 = r2
        L_0x003f:
            if (r3 >= r8) goto L_0x0056
            int[][] r5 = r10.mkbdKeyList
            r5 = r5[r4]
            byte r6 = r11[r0]
            int r6 = r6 >>> r1
            r6 = r6 & 3
            r5[r3] = r6
            int r1 = r1 + 2
            if (r1 != r9) goto L_0x0053
            int r0 = r0 + 1
            r1 = r2
        L_0x0053:
            int r3 = r3 + 1
            goto L_0x003f
        L_0x0056:
            int r3 = r4 + 1
            r4 = r3
            goto L_0x003c
        L_0x005a:
            r2 = 1
            goto L_0x0026
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lge.ivi.message.CanMkbdHuE01.parse(byte[], int):boolean");
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        if (this.mkbdKeyList == null) {
            this.mkbdKeyList = (int[][]) Array.newInstance(Integer.TYPE, new int[]{4, 6});
        }
        for (int i = 0; i < 4; i++) {
            parcel.readIntArray(this.mkbdKeyList[i]);
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanMkbdHuE01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_MKBD_HU_E_01.getID()));
        stringBuffer.append("): ");
        if (this.mkbdKeyList != null) {
            for (int i = 0; i < 4; i++) {
                stringBuffer.append("mkbdKeyList[" + i + "]=" + Arrays.toString(this.mkbdKeyList[i]));
            }
        } else {
            stringBuffer.append("mkbdKeyList = null");
        }
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanMkbdHuE01 canMkbdHuE01 = (CanMkbdHuE01) iVIMessage;
            if (canMkbdHuE01.mkbdKeyList != null) {
                this.mkbdKeyList = (int[][]) canMkbdHuE01.mkbdKeyList.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        if (this.mkbdKeyList != null) {
            for (int i2 = 0; i2 < 4; i2++) {
                parcel.writeIntArray(this.mkbdKeyList[i2]);
            }
        }
    }
}
