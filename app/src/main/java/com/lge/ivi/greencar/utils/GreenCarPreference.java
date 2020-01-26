package com.lge.ivi.greencar.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.preference.PreferenceManager;

public class GreenCarPreference {

    /* renamed from: zJ */
    private final SharedPreferences f3137zJ;

    /* renamed from: zK */
    private final Editor f3138zK;

    public GreenCarPreference(Context context) {
        this.f3137zJ = PreferenceManager.getDefaultSharedPreferences(context);
        this.f3138zK = f3137zJ.edit();
    }

    public int get(String str, int i) {
        try {
            return this.f3137zJ.getInt(str, i);
        } catch (Exception e) {
            return i;
        }
    }

    public Long get(String str, long j) {
        try {
            return Long.valueOf(this.f3137zJ.getLong(str, j));
        } catch (Exception e) {
            return Long.valueOf(j);
        }
    }

    public String get(String str, String str2) {
        try {
            return this.f3137zJ.getString(str, str2);
        } catch (Exception e) {
            return str2;
        }
    }

    public boolean get(String str, boolean z) {
        try {
            return this.f3137zJ.getBoolean(str, z);
        } catch (Exception e) {
            return z;
        }
    }

    public void put(String str, int i) {
        this.f3138zK.putInt(str, i);
        this.f3138zK.commit();
    }

    public void put(String str, long j) {
        this.f3138zK.putLong(str, j);
        this.f3138zK.commit();
    }

    public void put(String str, String str2) {
        this.f3138zK.putString(str, str2);
        this.f3138zK.commit();
    }

    public void put(String str, boolean z) {
        this.f3138zK.putBoolean(str, z);
        this.f3138zK.commit();
    }

    public void remove(String str) {
        try {
            this.f3138zK.remove(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
