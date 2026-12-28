package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.i0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class SharedPreferencesEditorC1338i0 implements android.content.SharedPreferences.Editor {

    /* renamed from: a, reason: collision with root package name */
    boolean f17748a = false;

    /* renamed from: b, reason: collision with root package name */
    final java.util.Set f17749b = new java.util.HashSet();

    /* renamed from: c, reason: collision with root package name */
    final java.util.Map f17750c = new java.util.HashMap();

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.SharedPreferencesC1356k0 f17751d;

    /* synthetic */ SharedPreferencesEditorC1338i0(com.google.android.gms.internal.measurement.SharedPreferencesC1356k0 sharedPreferencesC1356k0, com.google.android.gms.internal.measurement.AbstractC1347j0 abstractC1347j0) {
        this.f17751d = sharedPreferencesC1356k0;
    }

    private final void a(java.lang.String str, java.lang.Object obj) {
        if (obj != null) {
            this.f17750c.put(str, obj);
        } else {
            remove(str);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final android.content.SharedPreferences.Editor clear() {
        this.f17748a = true;
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        java.util.Map map;
        java.util.Set<android.content.SharedPreferences.OnSharedPreferenceChangeListener> set;
        java.util.Map map2;
        java.util.Map map3;
        if (this.f17748a) {
            map3 = this.f17751d.f17775a;
            map3.clear();
        }
        com.google.android.gms.internal.measurement.SharedPreferencesC1356k0 sharedPreferencesC1356k0 = this.f17751d;
        map = sharedPreferencesC1356k0.f17775a;
        java.util.Set keySet = map.keySet();
        java.util.Set set2 = this.f17749b;
        keySet.removeAll(set2);
        java.util.Map map4 = this.f17750c;
        for (java.util.Map.Entry entry : map4.entrySet()) {
            map2 = sharedPreferencesC1356k0.f17775a;
            map2.put((java.lang.String) entry.getKey(), entry.getValue());
        }
        set = sharedPreferencesC1356k0.f17776b;
        for (android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : set) {
            com.google.common.collect.z it = com.google.common.collect.w.c(set2, map4.keySet()).iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC1356k0, (java.lang.String) it.next());
            }
        }
        return (!this.f17748a && set2.isEmpty() && map4.isEmpty()) ? false : true;
    }

    @Override // android.content.SharedPreferences.Editor
    public final android.content.SharedPreferences.Editor putBoolean(java.lang.String str, boolean z9) {
        a(str, java.lang.Boolean.valueOf(z9));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final android.content.SharedPreferences.Editor putFloat(java.lang.String str, float f9) {
        a(str, java.lang.Float.valueOf(f9));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final android.content.SharedPreferences.Editor putInt(java.lang.String str, int i9) {
        a(str, java.lang.Integer.valueOf(i9));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final android.content.SharedPreferences.Editor putLong(java.lang.String str, long j9) {
        a(str, java.lang.Long.valueOf(j9));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final android.content.SharedPreferences.Editor putString(java.lang.String str, java.lang.String str2) {
        a(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final android.content.SharedPreferences.Editor putStringSet(java.lang.String str, java.util.Set set) {
        a(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final android.content.SharedPreferences.Editor remove(java.lang.String str) {
        this.f17749b.add(str);
        return this;
    }
}
