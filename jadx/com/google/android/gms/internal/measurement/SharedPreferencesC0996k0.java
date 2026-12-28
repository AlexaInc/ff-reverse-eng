package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SharedPreferencesC0996k0 implements SharedPreferences {

    /* renamed from: a, reason: collision with root package name */
    private final Map f14692a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Set f14693b = new HashSet();

    private final Object c(String str, Object obj) {
        Object obj2 = this.f14692a.get(str);
        return obj2 != null ? obj2 : obj;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.f14692a.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC0978i0(this, null);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        return this.f14692a;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z5) {
        return ((Boolean) c(str, Boolean.valueOf(z5))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f5) {
        return ((Float) c(str, Float.valueOf(f5))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i5) {
        return ((Integer) c(str, Integer.valueOf(i5))).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j5) {
        return ((Long) c(str, Long.valueOf(j5))).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return (String) c(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        return (Set) c(str, set);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f14693b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f14693b.remove(onSharedPreferenceChangeListener);
    }
}
