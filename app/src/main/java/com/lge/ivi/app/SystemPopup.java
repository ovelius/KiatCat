package com.lge.ivi.app;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import com.lge.ivi.ModeManager;

public class SystemPopup extends Dialog {
    public static final int FLAG_CLOSE_ACTIVITY_SWITCHING = 16384;
    public static final int FLAG_CLOSE_ALL_EVENT = 786431;
    public static final int FLAG_CLOSE_AV_MODE_CALL = 8192;
    public static final int FLAG_CLOSE_AV_MODE_MEDIA = 4096;
    public static final int FLAG_CLOSE_AV_MODE_OFF = 1024;
    public static final int FLAG_CLOSE_AV_MODE_OFF_ON_MEDIA_ACTIVITY = 262144;
    public static final int FLAG_CLOSE_AV_MODE_POWER_OFF = 2048;
    public static final int FLAG_CLOSE_BT_CALL_RINGING = 32768;
    public static final int FLAG_CLOSE_DMB_KEY_PRESSED = 2;
    public static final int FLAG_CLOSE_HOME_BUTTON_PRESSED = 512;
    public static final int FLAG_CLOSE_INFO_KEY_PRESSED = 64;
    public static final int FLAG_CLOSE_MEDIA_KEY_PRESSED = 4;
    public static final int FLAG_CLOSE_MODE_KEY_PRESSED = 256;
    public static final int FLAG_CLOSE_NAVI_KEY_PRESSED = 8;
    public static final int FLAG_CLOSE_NAVI_MENU_KEY_PRESSED = 16;
    public static final int FLAG_CLOSE_PHONE_APP_LAUNCHED = 131072;
    public static final int FLAG_CLOSE_PHONE_KEY_PRESSED = 32;
    public static final int FLAG_CLOSE_RADIO_KEY_PRESSED = 1;
    public static final int FLAG_CLOSE_RDS_DAB_INFO_POPUP = 524288;
    public static final int FLAG_CLOSE_SETTING_KEY_PRESSED = 128;
    public static final int FLAG_CLOSE_UTILITY_LAUNCHED = 65536;
    public static final int TYPE_ALARM_ANNOUNCEMENT = 104;
    public static final int TYPE_BORDER_CROSSING = 107;
    public static final int TYPE_BT_TRANSFER_POPUP = 105;
    public static final int TYPE_CAR_THEFT_PURSUIT = 103;
    public static final int TYPE_DAB_INFO = 101;
    public static final int TYPE_ECALL = 200;
    public static final int TYPE_FRONT_CAMERA = 5;
    public static final int TYPE_FUEL_WARNING = 7;
    public static final int TYPE_MEDIAGATE = 2;
    public static final int TYPE_OTHER = 1;
    public static final int TYPE_POWER_OFF = 3;
    public static final int TYPE_RDS = 100;
    public static final int TYPE_REBOOT = 4;
    public static final int TYPE_RINGING = 6;
    public static final int TYPE_SD_RELAYOUT = 8;
    public static final int TYPE_TMU_INCIDENT = 102;
    public static final int TYPE_TRAFFIC_ALTERNATIVE_ROUTE = 108;
    public static final int TYPE_TRANSFER_CONFIRM_POPUP = 106;

    /* renamed from: a */
    private ModeManager f173a;

    /* renamed from: b */
    private final int f174b;

    /* renamed from: c */
    private final int f175c;

    public SystemPopup(Context context, int i, int i2, int i3, int i4, int i5) {
        this(context, 1, i, i2, i3, i4, i5);
    }

    public SystemPopup(Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        super(context);
        requestWindowFeature(1);
        setContentView(i2);
        Window window = getWindow();
        LayoutParams attributes = window.getAttributes();
        attributes.width = i3;
        attributes.height = i4;
        attributes.gravity = i5;
        if (i == 3) {
            attributes.type = 2051;
            window.addFlags(1280);
        } else if (i == 4) {
            attributes.type = 2055;
            window.addFlags(1280);
        } else if (i == 200) {
            attributes.type = 2055;
            window.addFlags(-2147482360);
        } else if (i == 5) {
            attributes.type = 2053;
            window.addFlags(1280);
        } else {
            if (i == 6) {
                attributes.type = 2058;
            } else if (i == 7) {
                attributes.type = 2059;
            } else if (i == 8) {
                attributes.type = 2060;
            } else if (i == 100 || i == 101) {
                attributes.type = 2083;
            } else if (i == 102) {
                attributes.type = 2080;
            } else if (i == 103) {
                attributes.type = 2081;
            } else if (i == 104) {
                attributes.type = 2082;
            } else if (i == 105 || i == 106) {
                attributes.type = 2084;
            } else if (i == 107) {
                attributes.type = 2085;
            } else if (i == 108) {
                attributes.type = 2086;
            } else {
                attributes.type = 2003;
            }
            window.addFlags(-2147483640);
            if (i == 2) {
                window.addFlags(FLAG_CLOSE_AV_MODE_POWER_OFF);
            }
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        attributes.setTitle("SystemPopup(" + i + ")");
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(false);
        this.f173a = ModeManager.getInstance(context);
        this.f174b = i;
        this.f175c = i6;
    }

    public void closeOnActivitySwitching(ComponentName componentName) {
        if (!isShowing()) {
            Log.i("SystemPopup", "SystemPopup is not showing.");
        } else {
            this.f173a.closeSystemPopupOnActivitySwitching(this, componentName);
        }
    }

    public void onStart() {
        super.onStart();
        this.f173a.registerSystemPopup(this, this.f174b, this.f175c, SystemClock.uptimeMillis());
    }

    public void onStop() {
        super.onStop();
        this.f173a.unregisterSystemPopup(this);
    }
}
