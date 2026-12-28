package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.i0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class SharedPreferencesEditorC0978i0 implements SharedPreferences.Editor {

    /* renamed from: a, reason: collision with root package name */
    boolean f14665a = false;

    /* renamed from: b, reason: collision with root package name */
    final Set f14666b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    final Map f14667c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ SharedPreferencesC0996k0 f14668d;

    /* synthetic */ SharedPreferencesEditorC0978i0(SharedPreferencesC0996k0 sharedPreferencesC0996k0, AbstractC0987j0 abstractC0987j0) {
        this.f14668d = sharedPreferencesC0996k0;
    }

    private final void a(String str, Object obj) {
        if (obj != null) {
            this.f14667c.put(str, obj);
        } else {
            remove(str);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f14665a = true;
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        Map map;
        Set<SharedPreferences.OnSharedPreferenceChangeListener> set;
        Map map2;
        Map map3;
        if (this.f14665a) {
            map3 = this.f14668d.f14692a;
            map3.clear();
        }
        SharedPreferencesC0996k0 sharedPreferencesC0996k0 = this.f14668d;
        map = sharedPreferencesC0996k0.f14692a;
        Set keySet = map.keySet();
        Set set2 = this.f14666b;
        keySet.removeAll(set2);
        Map map4 = this.f14667c;
        for (Map.Entry entry : map4.entrySet()) {
            map2 = sharedPreferencesC0996k0.f14692a;
            map2.put((String) entry.getKey(), entry.getValue());
        }
        set = sharedPreferencesC0996k0.f14693b;
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : set) {
            com.google.common.collect.z it = com.google.common.collect.w.c(set2, map4.keySet()).iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC0996k0, (String) it.next());
            }
        }
        return (!this.f14665a && set2.isEmpty() && map4.isEmpty()) ? false : true;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z5) {
        a(str, Boolean.valueOf(z5));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f5) {
        a(str, Float.valueOf(f5));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i5) {
        a(str, Integer.valueOf(i5));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j5) {
        a(str, Long.valueOf(j5));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        a(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        a(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.f14666b.add(str);
        return this;
    }
}
