package com.beetalk.sdk.helper;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class G {

    @kotlin.Metadata
    public static final class a implements android.content.SharedPreferences {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.beetalk.sdk.helper.G.b f13352a;

        a(com.beetalk.sdk.helper.G.b bVar) {
            this.f13352a = bVar;
        }

        @Override // android.content.SharedPreferences
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b edit() {
            return this.f13352a;
        }

        @Override // android.content.SharedPreferences
        public boolean contains(java.lang.String str) {
            return false;
        }

        @Override // android.content.SharedPreferences
        public java.util.Map getAll() {
            return kotlin.collections.F.i();
        }

        @Override // android.content.SharedPreferences
        public boolean getBoolean(java.lang.String str, boolean z9) {
            return z9;
        }

        @Override // android.content.SharedPreferences
        public float getFloat(java.lang.String str, float f9) {
            return f9;
        }

        @Override // android.content.SharedPreferences
        public int getInt(java.lang.String str, int i9) {
            return i9;
        }

        @Override // android.content.SharedPreferences
        public long getLong(java.lang.String str, long j9) {
            return j9;
        }

        @Override // android.content.SharedPreferences
        public java.lang.String getString(java.lang.String str, java.lang.String str2) {
            return str2;
        }

        @Override // android.content.SharedPreferences
        public java.util.Set getStringSet(java.lang.String str, java.util.Set set) {
            return set;
        }

        @Override // android.content.SharedPreferences
        public void registerOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        }

        @Override // android.content.SharedPreferences
        public void unregisterOnSharedPreferenceChangeListener(android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        }
    }

    @kotlin.Metadata
    public static final class b implements android.content.SharedPreferences.Editor {
        b() {
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b clear() {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b putBoolean(java.lang.String str, boolean z9) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b putFloat(java.lang.String str, float f9) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return false;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b putInt(java.lang.String str, int i9) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b putLong(java.lang.String str, long j9) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b putString(java.lang.String str, java.lang.String str2) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b putStringSet(java.lang.String str, java.util.Set set) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public com.beetalk.sdk.helper.G.b remove(java.lang.String str) {
            return this;
        }
    }

    public static final boolean a(android.content.SharedPreferences sharedPreferences, android.content.SharedPreferences target) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(target, "target");
        java.util.Map<java.lang.String, ?> all = sharedPreferences.getAll();
        if (all.isEmpty()) {
            return false;
        }
        android.content.SharedPreferences.Editor edit = target.edit();
        kotlin.jvm.internal.Intrinsics.c(all);
        for (java.util.Map.Entry<java.lang.String, ?> entry : all.entrySet()) {
            java.lang.String key = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (value instanceof java.lang.Integer) {
                edit.putInt(key, ((java.lang.Number) value).intValue());
            } else if (value instanceof java.lang.Boolean) {
                edit.putBoolean(key, ((java.lang.Boolean) value).booleanValue());
            } else if (value instanceof java.lang.String) {
                edit.putString(key, (java.lang.String) value);
            } else if (value instanceof java.lang.Float) {
                edit.putFloat(key, ((java.lang.Number) value).floatValue());
            } else if (value instanceof java.lang.Long) {
                edit.putLong(key, ((java.lang.Number) value).longValue());
            } else if (value instanceof java.util.Set) {
                java.util.Set set = g.x.a(value) ? (java.util.Set) value : null;
                edit.putStringSet(key, set != null ? kotlin.collections.CollectionsKt.p0(set) : null);
            } else if (value == null) {
                edit.putString(key, null);
            }
        }
        return edit.commit();
    }

    public static final android.content.SharedPreferences b() {
        return new com.beetalk.sdk.helper.G.a(new com.beetalk.sdk.helper.G.b());
    }
}
