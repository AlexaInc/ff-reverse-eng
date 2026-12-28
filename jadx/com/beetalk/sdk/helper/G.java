package com.beetalk.sdk.helper;

import android.content.SharedPreferences;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G {

    @Metadata
    public static final class a implements SharedPreferences {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f10269a;

        a(b bVar) {
            this.f10269a = bVar;
        }

        @Override // android.content.SharedPreferences
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b edit() {
            return this.f10269a;
        }

        @Override // android.content.SharedPreferences
        public boolean contains(String str) {
            return false;
        }

        @Override // android.content.SharedPreferences
        public Map getAll() {
            return kotlin.collections.F.i();
        }

        @Override // android.content.SharedPreferences
        public boolean getBoolean(String str, boolean z5) {
            return z5;
        }

        @Override // android.content.SharedPreferences
        public float getFloat(String str, float f5) {
            return f5;
        }

        @Override // android.content.SharedPreferences
        public int getInt(String str, int i5) {
            return i5;
        }

        @Override // android.content.SharedPreferences
        public long getLong(String str, long j5) {
            return j5;
        }

        @Override // android.content.SharedPreferences
        public String getString(String str, String str2) {
            return str2;
        }

        @Override // android.content.SharedPreferences
        public Set getStringSet(String str, Set set) {
            return set;
        }

        @Override // android.content.SharedPreferences
        public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        }

        @Override // android.content.SharedPreferences
        public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        }
    }

    @Metadata
    public static final class b implements SharedPreferences.Editor {
        b() {
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b clear() {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b putBoolean(String str, boolean z5) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public b putFloat(String str, float f5) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return false;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b putInt(String str, int i5) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public b putLong(String str, long j5) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public b putString(String str, String str2) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public b putStringSet(String str, Set set) {
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public b remove(String str) {
            return this;
        }
    }

    public static final boolean a(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(sharedPreferences2, "target");
        Map<String, ?> all = sharedPreferences.getAll();
        if (all.isEmpty()) {
            return false;
        }
        SharedPreferences.Editor edit = sharedPreferences2.edit();
        Intrinsics.c(all);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                edit.putInt(key, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                edit.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                edit.putString(key, (String) value);
            } else if (value instanceof Float) {
                edit.putFloat(key, ((Number) value).floatValue());
            } else if (value instanceof Long) {
                edit.putLong(key, ((Number) value).longValue());
            } else if (value instanceof Set) {
                Set set = g.x.a(value) ? (Set) value : null;
                edit.putStringSet(key, set != null ? CollectionsKt.p0(set) : null);
            } else if (value == null) {
                edit.putString(key, null);
            }
        }
        return edit.commit();
    }

    public static final SharedPreferences b() {
        return new a(new b());
    }
}
