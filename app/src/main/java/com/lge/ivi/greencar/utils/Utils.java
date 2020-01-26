package com.lge.ivi.greencar.utils;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningTaskInfo;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.lge.ivi.carinfo.CarInfoManager;
import com.lge.ivi.greencar.GreenCarManager;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;

public class Utils {

    public class FuelAscCompare implements Comparator<HistoryInfo> {
        public int compare(HistoryInfo historyInfo, HistoryInfo historyInfo2) {
            if (historyInfo.averageFuel < historyInfo2.averageFuel) {
                return -1;
            }
            return historyInfo.averageFuel > historyInfo2.averageFuel ? 1 : 0;
        }
    }

    public class FuelDescCompare implements Comparator<HistoryInfo> {
        public int compare(HistoryInfo historyInfo, HistoryInfo historyInfo2) {
            if (historyInfo.averageFuel > historyInfo2.averageFuel) {
                return -1;
            }
            return historyInfo.averageFuel < historyInfo2.averageFuel ? 1 : 0;
        }
    }

    public static boolean checkTopActivity(Context context, String str) {
        List runningTasks = ((ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE)).getRunningTasks(1);
        if (runningTasks.size() <= 0) {
            return false;
        }
        return str.equals(((RunningTaskInfo) runningTasks.get(0)).topActivity.getClassName());
    }

    public static void clearGraph(Context context) {
        GreenCarPreference greenCarPreference = new GreenCarPreference(context);
        greenCarPreference.put(Constants.PREFERENCES_HYBRID_FUEL, (String) null);
        greenCarPreference.put(Constants.PREFERENCES_ELECTRIC_MOTOR_FUEL, (String) null);
    }

    public static int convertAvailableDistanceFloor(int i, double d) {
        double d2 = (256.0d * d) / 412.0d;
        Log.d("GreenCar", "GreenCar-- Utils-convertAvailableDistanceFloor() - value : " + d2);
        switch (i) {
            case 1:
                return (int) Math.floor(d);
            case 2:
                return (int) Math.floor(d2);
            default:
                return (int) Math.floor(d);
        }
    }

    public static int convertAvailableDistanceFloor(int i, int i2) {
        double d = (((double) i2) * 256.0d) / 412.0d;
        Log.d("GreenCar", "GreenCar-- Utils-convertAvailableDistanceFloor() - value : " + d);
        switch (i) {
            case 2:
                return (int) Math.floor(d);
            default:
                return i2;
        }
    }

    public static int convertAvailableDistanceRound(int i, int i2) {
        double d = (((double) i2) * 256.0d) / 412.0d;
        Log.d("GreenCar", "GreenCar-- Utils-convertAvailableDistanceRound() - value : " + d);
        switch (i) {
            case 2:
                return (int) Math.round(d);
            default:
                return i2;
        }
    }

    public static String dayIntegerToString(int[] iArr) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < 7; i++) {
            if (iArr[i] == 1) {
                jSONArray.put(true);
            } else {
                jSONArray.put(false);
            }
        }
        return jSONArray.toString();
    }

    public static int[] dayStringToInteger(String str) {
        int[] iArr = new int[7];
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (((Boolean) jSONArray.get(i)).booleanValue()) {
                    iArr[i] = 1;
                } else {
                    iArr[i] = 0;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return iArr;
    }

    public static int getAverageUnitToDistanceUnit(int i) {
        switch (i) {
            case 2:
            case 3:
                return 2;
            default:
                return 1;
        }
    }

    public static int getBatteryWidth(int i, float f) {
        if (i >= 0 && i < 1) {
            return 0;
        }
        if (i >= 1 && i < 6) {
            return (int) (1.0f * f);
        }
        if (i >= 6 && i < 11) {
            return (int) (2.0f * f);
        }
        if (i >= 11 && i < 16) {
            return (int) (3.0f * f);
        }
        if (i >= 16 && i < 21) {
            return (int) (4.0f * f);
        }
        if (i >= 21 && i < 26) {
            return (int) (5.0f * f);
        }
        if (i >= 26 && i < 31) {
            return (int) (6.0f * f);
        }
        if (i >= 31 && i < 36) {
            return (int) (7.0f * f);
        }
        if (i >= 36 && i < 41) {
            return (int) (8.0f * f);
        }
        if (i >= 41 && i < 46) {
            return (int) (9.0f * f);
        }
        if (i >= 46 && i < 51) {
            return (int) (10.0f * f);
        }
        if (i >= 51 && i < 56) {
            return (int) (11.0f * f);
        }
        if (i >= 56 && i < 61) {
            return (int) (12.0f * f);
        }
        if (i >= 61 && i < 66) {
            return (int) (13.0f * f);
        }
        if (i >= 66 && i < 71) {
            return (int) (14.0f * f);
        }
        if (i >= 71 && i < 76) {
            return (int) (15.0f * f);
        }
        if (i >= 76 && i < 81) {
            return (int) (16.0f * f);
        }
        if (i >= 81 && i < 86) {
            return (int) (17.0f * f);
        }
        if (i >= 86 && i < 91) {
            return (int) (18.0f * f);
        }
        if (i >= 91 && i < 96) {
            return (int) (19.0f * f);
        }
        if (i >= 96) {
            return (int) (20.0f * f);
        }
        return 0;
    }

    public static boolean getBootComplete(Context context) {
        String str;
        String str2 = "";
        try {
            Class loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            str = (String) loadClass.getMethod("get", new Class[]{String.class}).invoke(loadClass, new Object[]{"sys.boot_completed"});
        } catch (Exception e) {
            e.printStackTrace();
            str = str2;
        }
        Log.d("GreenCar", "GreenCar-- Utils-getBootComplete() - sys.boot_completed : " + str);
        return str.equals("1");
    }

    public static String getDistanceStr(Context context, int i, int i2) {
        String[] stringArray = context.getResources().getStringArray(i2);
        try {
            return stringArray[i - 1];
        } catch (Exception e) {
            e.printStackTrace();
            return stringArray[0];
        }
    }

    public static String getHistoryListAvgFuel(Context context, float f, int i) {
        if (f == Float.MAX_VALUE) {
            return context.getString(i);
        }
        if (f == Constants.RESERVATION_EMPTY_TEMP || f == 102.3f) {
            return "--.-";
        }
        float round = (float) (((double) Math.round(((double) f) * 10.0d)) / 10.0d);
        String str = "";
        return round > 99.9f ? round > 999.0f ? "999" : String.valueOf((int) round) : String.valueOf(round);
    }

    public static boolean getProperties(String str, Context context, String str2, String str3) {
        try {
            Class loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            Object[] objArr = {new String(str2)};
            String str4 = (String) loadClass.getMethod("get", new Class[]{String.class}).invoke(loadClass, objArr);
            Log.e("GreenCar", str2 + " : " + str4);
            if (str4 == null || str4.length() < 1 || str4.compareTo(str3) == 0) {
                Log.e("GreenCar", str + " : " + str4);
                return false;
            }
            Log.e("GreenCar", str + " : " + str4);
            return true;
        } catch (Exception e) {
            Log.e("GreenCar", str2 + " : Null " + e.getClass().getName());
            return false;
        }
    }

    public static String getProperty(Context context) {
        try {
            Class loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            return (String) loadClass.getMethod("get", new Class[]{String.class}).invoke(loadClass, new Object[]{"persist.sys.ExtResource.path"});
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static float getRandomValue(float f, float f2) {
        return (float) ((Math.random() * ((double) (f - f2))) + ((double) f2));
    }

    public static int getRandomValue(int i, int i2) {
        return (int) ((Math.random() * ((double) (i - i2))) + ((double) i2));
    }

    public static boolean getRandomValue() {
        return new Random().nextBoolean();
    }

    public static String getSystemImagePath(Context context, String str, String str2, String str3) {
        String str4 = "";
        if (str == null || !str.equals("/data/resource/")) {
            return null;
        }
        return str + (str3.equals("HMC") ? "drawable-hyundai/" : "drawable-kia/") + str2;
    }

    public static boolean ignInvalid() {
        String carIF = CarInfoManager.getInstance().getCarIF();
        return (carIF.charAt(14) == '1' || carIF.charAt(10) == '1') ? false : true;
    }

    public static boolean ignInvalid(char c, char c2) {
        return c == '0' && c2 == '0';
    }

    public static boolean ignInvalidDeEv() {
        return CarInfoManager.getInstance().getCarIF().charAt(14) != '1';
    }

    public static boolean isTopActivity(Context context) {
        List runningTasks = ((ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE)).getRunningTasks(1);
        if (runningTasks.size() <= 0) {
            Log.d("GreenCar", "GreenCar-- Utils-isTopActivity() GreenCar not is top Activity 1");
            return false;
        }
        String className = ((RunningTaskInfo) runningTasks.get(0)).topActivity.getClassName();
        if (className.startsWith("com.lge.ivi.GreenCar")) {
            return true;
        }
        Log.d("GreenCar", "GreenCar-- Utils-isTopActivity() GreenCar not is top Activity 2");
        Log.d("GreenCar", "GreenCar-- Utils-isTopActivity() topName: " + className);
        return false;
    }


    public static boolean isValueTimeRange(int i, int i2) {
        if (i != 31 && i2 != 70) {
            return true;
        }
        Log.d("GreenCar", "GreenCar-- Utils-isValueTimeRange() time value invalid  !!!");
        return false;
    }

    public static boolean isVehicleInvalid(Context context, String str) {
        if (context == null) {
            Log.d("GreenCar", "GreenCar-- Utils-isVehicleInvalid() - context == null");
            return false;
        }
        GreenCarManager instance = GreenCarManager.getInstance(context);
        return ignInvalid() || (str.equals("PHEV") && instance.getHcuRdy() == 0) || (str.equals("EV") && instance.getCanCluPe00CfVcuRdy() == 0);
    }

    public static boolean isVehicleInvalidEV(Context context) {
        if (context == null) {
            Log.d("GreenCar", "GreenCar-- Utils-isVehicleInvalidEV() - context == null");
            return false;
        }
        return ignInvalid() || GreenCarManager.getInstance(context).getCanCluPe00CfVcuRdy() == 0;
    }

    public static Bitmap makeBitmap(Context context, String str, String str2, String str3) {
        String systemImagePath = getSystemImagePath(context, str, str2 + ".png", str3);
        File file = null;
        if (systemImagePath != null) {
            file = new File(systemImagePath);
        }
        if (file == null || !file.exists()) {
            Log.d("GreenCar", "GreenCar-- Utils-makeBitmap() - external image not exist, image name : " + str2);
            return BitmapFactory.decodeResource(context.getResources(), context.getResources().getIdentifier(str2, "drawable", context.getPackageName()));
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(getSystemImagePath(context, str, str2 + ".png", str3));
        if (decodeFile == null) {
            Log.d("GreenCar", "GreenCar-- Utils-makeBitmap() - read internal resource image name : " + str2);
            return BitmapFactory.decodeResource(context.getResources(), context.getResources().getIdentifier(str2, "drawable", context.getPackageName()));
        }
        Log.d("GreenCar", "GreenCar-- Utils-makeBitmap() - read external resource image name : " + str2);
        return decodeFile;
    }

    public static void overlengthCheck(Context context, int i, TextView textView, int i2, float f) {
        boolean z = false;
        String string = context.getString(i2);
        Rect rect = new Rect();
        TextPaint paint = textView.getPaint();
        paint.setTextSize(26.0f);
        paint.getTextBounds(string, 0, string.length(), rect);
        if (((float) rect.width()) >= f) {
            z = true;
        }
        if (z) {
            textView.setTextSize(24.0f);
        } else {
            textView.setGravity(i);
        }
    }

    public static void scrollEffect(AbsListView absListView, int i, Adapter adapter, Handler handler) {
        if (i == 0) {
            int lastVisiblePosition = absListView.getLastVisiblePosition();
            int count = adapter.getCount() - 1;
            ListView listView = (ListView) absListView;
            View childAt = absListView.getChildAt(absListView.getChildCount() - 1);
            if (childAt == null || lastVisiblePosition != count || childAt.getTop() >= listView.getHeight() - (childAt.getHeight() / 2)) {
                View childAt2 = absListView.getChildAt(0);
                int firstVisiblePosition = absListView.getFirstVisiblePosition();
                if (childAt2 != null) {
                    if (childAt2.getTop() <= (-(childAt2.getHeight() / 2))) {
                        firstVisiblePosition = absListView.getFirstVisiblePosition() + 1;
                    }
                    Message message = new Message();
                    message.obj = absListView;
                    message.arg1 = firstVisiblePosition;
                    message.arg2 = 0;
                    handler.sendMessage(message);
                    return;
                }
                return;
            }
            Message message2 = new Message();
            message2.obj = absListView;
            message2.arg1 = lastVisiblePosition;
            message2.arg2 = 100;
            handler.sendMessage(message2);
        }
    }

    public static void sendInfoForTele(Context context, boolean z) {
        Intent intent = new Intent("com.lge.ivi.GreenCar.receiver.GreenCarStart");
        if (z) {
            ReservationUtils.sendFrameworkDBTeleHuEvP01(context);
            ReservationUtils.sendFrameworkDBTeleHuEvP02(context);
            ChargeLimitUtils.sendFrameworkDBTeleHuGwE00(context);
            intent.putExtra("greenCarStart", 1);
            // setDBData("greenCarStart", 1);
            context.sendBroadcast(intent);
            Log.d("GreenCar", "GreenCar-- CommonReceiver-sendInfoForTele() greenCarStart : 1");
            return;
        }
        // setDBData("greenCarStart", 0);
        intent.putExtra("greenCarStart", 0);
        context.sendBroadcast(intent);
        Log.d("GreenCar", "GreenCar-- CommonReceiver-sendInfoForTele() greenCarStart : 0");
    }

    public static void setBottomBtLayout_MultiLanguage(int i, String str, Button button) {
        Paint paint = new Paint();
        paint.setTextSize(26.0f);
        if (((int) Math.ceil((double) paint.measureText(str))) > i) {
            paint.setTextSize(24.0f);
            if (((int) Math.ceil((double) paint.measureText(str))) > i) {
                button.setTextSize(22.0f);
                button.setSingleLine(false);
                return;
            }
            button.setTextSize(24.0f);
            button.setSingleLine(true);
            return;
        }
        button.setTextSize(26.0f);
        button.setSingleLine(true);
    }

    public static String setCo2Weight(int i, double d, TextView textView, int i2) {
        double round;
        String str;
        String str2 = "";
        if (i == 1) {
            round = ((double) Math.round(d * 10.0d)) / 10.0d;
            str = " kg";
        } else {
            round = ((double) Math.round((2.204623d * d) * 10.0d)) / 10.0d;
            str = " lb";
        }
        if (i2 < 1) {
            textView.setText("-.-" + str);
            return "-.-" + str;
        }
        textView.setText(round + str);
        return round + str;
    }

    public static void setDayCheck(String str, LinearLayout linearLayout) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                CheckBox checkBox = (CheckBox) linearLayout.getChildAt(i);
                if (((Boolean) jSONArray.get(i)).booleanValue()) {
                    checkBox.setChecked(true);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static String setEvEcoLevelStyle(int i) {
        String carIF = CarInfoManager.getInstance().getCarIF();
        return (i > 8 || i == 0 || (carIF.charAt(14) == '0' && carIF.charAt(10) == '0')) ? "--" : i + "";
    }

    public static void setFuelType(Context context, int i, TextView textView, ImageView imageView, String str, int i2, int[] iArr) {
        try {
            textView.setText(context.getResources().getStringArray(i2)[i]);
            imageView.setBackgroundResource(iArr[i]);
        } catch (Exception e) {
            Log.e("GreenCar", "GreenCar-- Utils-setFuelType error");
        }
    }

    public static void setFuelType(Context context, TextView textView, int i, int i2) {
        textView.setText(context.getResources().getStringArray(i2)[i]);
    }

    public static void setLineSpacing(TextView textView, int i, int i2, int i3, int i4, float f) {
        if (1 < textView.getLineCount()) {
            textView.setLineSpacing(Constants.RESERVATION_EMPTY_TEMP, f);
            textView.setPadding(i, i3, i2, 0);
            return;
        }
        textView.setGravity(i4);
    }

    public static void setMenuLayoutMultiLanguage(String str, Button button) {
        Paint paint = new Paint();
        paint.setTextSize(25.0f);
        if (((int) Math.ceil((double) paint.measureText(str))) > 317) {
            button.setLineSpacing(Constants.RESERVATION_EMPTY_TEMP, 0.7f);
            button.setPadding(18, -10, 18, 0);
            return;
        }
        button.setLineSpacing(Constants.RESERVATION_EMPTY_TEMP, 1.0f);
        button.setPadding(18, 0, 18, 0);
    }

    public static String setZeroToHypen(int i) {
        return i == 0 ? "---" : String.valueOf(i);
    }

    public static String setfuelInfoStyle(float f) {
        char charAt = CarInfoManager.getInstance().getCarIF().charAt(14);
        float round = (float) (((double) Math.round(((double) f) * 100.0d)) / 100.0d);
        String valueOf = String.valueOf(round);
        if (round > 99.9f) {
            valueOf = String.valueOf((int) round);
        }
        return (f == 102.3f || charAt == '0') ? "--.-" : valueOf;
    }
}
