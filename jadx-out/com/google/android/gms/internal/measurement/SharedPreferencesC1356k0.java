package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SharedPreferencesC1356k0 implements android.content.SharedPreferences {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f17775a = new java.util.HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Set f17776b = new java.util.HashSet();

    private final java.lang.Object c(java.lang.String str, java.lang.Object obj) {
        java.lang.Object obj2 = this.f17775a.get(str);
        return obj2 != null ? obj2 : obj;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(java.lang.String str) {
        return this.f17775a.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public final android.content.SharedPreferences.Editor edit() {
        return new com.google.android.gms.internal.measurement.SharedPreferencesEditorC1338i0(this, null);
    }

    @Override // android.content.SharedPreferences
    public final java.util.Map getAll() {
        return this.f17775a;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(java.lang.String str, boolean z9) {
        return ((java.lang.Boolean) c(str, java.lang.Boolean.valueOf(z9))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(java.lang.String str, float f9) {
        return ((java.lang.Float) c(str, java.lang.Float.valueOf(f9))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(java.lang.String str, int i9) {
        return ((java.lang.Integer) c(str, java.lang.Integer.valueOf(i9))).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(java.lang.String str, long j9) {
        return ((java.lang.Long) c(str, java.lang.Long.valueOf(j9))).longValue();
    }

    @Override // android.content.SharedPreferences
    public final java.lang.String getString(java.lang.String str, java.lang.String str2) {
        return (java.lang.String) c(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final java.util.Set getStringSet(java.lang.String str, java.util.Set set) {
        return (java.util.Set) c(str, set);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f17776b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f17776b.remove(onSharedPreferenceChangeListener);
    }
}
