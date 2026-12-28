package com.beetalk.sdk.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.beetalk.sdk.helper.C0706d;
import com.beetalk.sdk.helper.C0709g;
import com.beetalk.sdk.helper.C0712j;
import com.beetalk.sdk.helper.G;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.E;
import kotlin.collections.F;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import s7.p;
import s7.q;
import s7.u;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements SharedPreferences {

    /* renamed from: g, reason: collision with root package name */
    public static final a f10156g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Context f10157a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10158b;

    /* renamed from: c, reason: collision with root package name */
    private final SharedPreferences f10159c;

    /* renamed from: d, reason: collision with root package name */
    private final String f10160d;

    /* renamed from: e, reason: collision with root package name */
    private final SecretKey f10161e;

    /* renamed from: f, reason: collision with root package name */
    private final SecretKey f10162f;

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized SharedPreferences a(Context context, String str) {
            SharedPreferences b5;
            String c5;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "fileName");
            try {
                c5 = C0712j.f10283a.c();
            } catch (Exception unused) {
                b5 = G.b();
            }
            if (c5.length() == 0) {
                return G.b();
            }
            b5 = new c(context, str, c5, null, 8, null);
            return b5;
        }

        private a() {
        }
    }

    @Metadata
    private final class b implements SharedPreferences.Editor {

        /* renamed from: a, reason: collision with root package name */
        private final SharedPreferences.Editor f10163a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f10164b;

        public b(@NotNull c cVar, SharedPreferences.Editor editor) {
            Intrinsics.checkNotNullParameter(editor, "delegate");
            this.f10164b = cVar;
            this.f10163a = editor;
        }

        private final String a(Object obj) {
            c cVar = this.f10164b;
            return cVar.h(cVar.g(obj));
        }

        private final SharedPreferences.Editor b(String str, Object obj) {
            String i5 = this.f10164b.i(str);
            if (i5 != null) {
                if (obj == null) {
                    this.f10163a.remove(i5);
                    return this;
                }
                String a5 = a(obj);
                if (a5 != null) {
                    this.f10163a.putString(i5, a5);
                    return this;
                }
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.f10163a.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            return this.f10163a.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.f10163a.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z5) {
            return b(str, Boolean.valueOf(z5));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f5) {
            return b(str, Float.valueOf(f5));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i5) {
            return b(str, Integer.valueOf(i5));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j5) {
            return b(str, Long.valueOf(j5));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            return b(str, str2);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set set) {
            return b(str, set);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            String i5 = this.f10164b.i(str);
            if (i5 == null) {
                return this;
            }
            this.f10163a.remove(i5);
            return this;
        }
    }

    private c(Context context, String str, String str2, SharedPreferences sharedPreferences) {
        this.f10157a = context;
        this.f10158b = str;
        this.f10159c = sharedPreferences;
        String V5 = CollectionsKt.V(CollectionsKt.n(new String[]{context.getPackageName(), str2, str, "com.garena.sdk.android.security.CryptoSharedPreferenceV2.v1"}), ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        this.f10160d = V5;
        this.f10161e = C0709g.f10282a.a(V5);
        this.f10162f = C0706d.f10279a.a(V5 + ":keys");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(str, 0);
        Intrinsics.c(sharedPreferences2);
        j(sharedPreferences2);
    }

    private final Object d(String str) {
        LinkedHashSet linkedHashSet = null;
        if (str.length() < 2) {
            return null;
        }
        String substring = str.substring(2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        char charAt = str.charAt(0);
        if (charAt == 'N') {
            return null;
        }
        if (charAt == 's') {
            return substring;
        }
        if (charAt == 'i') {
            return Integer.valueOf(Integer.parseInt(substring));
        }
        if (charAt == 'l') {
            return Long.valueOf(Long.parseLong(substring));
        }
        if (charAt == 'f') {
            return Float.valueOf(Float.parseFloat(substring));
        }
        if (charAt == 'b') {
            return Boolean.valueOf(Boolean.parseBoolean(substring));
        }
        if (charAt == 'S') {
            JSONArray jSONArray = new JSONArray(substring);
            IntRange k5 = kotlin.ranges.d.k(0, jSONArray.length());
            linkedHashSet = new LinkedHashSet();
            E it = k5.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(jSONArray.optString(it.a()));
            }
        }
        return linkedHashSet;
    }

    private final String e(String str) {
        Object b5;
        byte[] b6;
        try {
            p.a aVar = p.b;
            b5 = p.b(Base64.decode(str, 2));
        } catch (Throwable th) {
            p.a aVar2 = p.b;
            b5 = p.b(q.a(th));
        }
        if (p.f(b5)) {
            b5 = null;
        }
        byte[] bArr = (byte[]) b5;
        if (bArr == null || (b6 = C0709g.f10282a.b(this.f10161e, bArr)) == null) {
            return null;
        }
        return new String(b6, Charsets.UTF_8);
    }

    private final String f(String str) {
        Object b5;
        byte[] b6;
        if (str == null) {
            return null;
        }
        try {
            p.a aVar = p.b;
            b5 = p.b(Base64.decode(str, 2));
        } catch (Throwable th) {
            p.a aVar2 = p.b;
            b5 = p.b(q.a(th));
        }
        if (p.f(b5)) {
            b5 = null;
        }
        byte[] bArr = (byte[]) b5;
        if (bArr == null || (b6 = C0706d.f10279a.b(this.f10162f, bArr)) == null) {
            return null;
        }
        return new String(b6, Charsets.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String g(Object obj) {
        if (obj == null) {
            return "N:";
        }
        if (obj instanceof String) {
            return "s:" + obj;
        }
        if (obj instanceof Integer) {
            return "i:" + obj;
        }
        if (obj instanceof Long) {
            return "l:" + obj;
        }
        if (obj instanceof Float) {
            return "f:" + obj;
        }
        if (obj instanceof Boolean) {
            return "b:" + obj;
        }
        if (!(obj instanceof Set)) {
            throw new IllegalArgumentException("Unsupported type: " + obj.getClass());
        }
        JSONArray jSONArray = new JSONArray();
        for (Object obj2 : (Iterable) obj) {
            if (obj2 instanceof String) {
                jSONArray.put(obj2);
            }
        }
        return "S:" + jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String h(String str) {
        C0709g c0709g = C0709g.f10282a;
        SecretKey secretKey = this.f10161e;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] d5 = c0709g.d(secretKey, bytes);
        if (d5 == null) {
            return null;
        }
        return Base64.encodeToString(d5, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String i(String str) {
        if (str == null) {
            return null;
        }
        C0706d c0706d = C0706d.f10279a;
        SecretKey secretKey = this.f10162f;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] c5 = c0706d.c(secretKey, bytes);
        if (c5 != null) {
            return Base64.encodeToString(c5, 2);
        }
        return null;
    }

    private final void j(SharedPreferences sharedPreferences) {
        if (G.a(sharedPreferences, this)) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.apply();
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        String i5 = i(str);
        if (i5 == null) {
            return false;
        }
        return this.f10159c.contains(i5);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor edit = this.f10159c.edit();
        Intrinsics.checkNotNullExpressionValue(edit, "edit(...)");
        return new b(this, edit);
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        Map<String, ?> all = this.f10159c.getAll();
        Set<String> keySet = all.keySet();
        ArrayList arrayList = new ArrayList();
        for (String str : keySet) {
            String f5 = f(str);
            Object obj = null;
            if (f5 != null) {
                Object obj2 = all.get(str);
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 != null) {
                    try {
                        String e5 = e(str2);
                        if (e5 != null) {
                            obj = d(e5);
                        }
                    } catch (Exception unused) {
                    }
                }
                obj = u.a(f5, obj);
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return F.r(arrayList);
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z5) {
        String i5 = i(str);
        Boolean bool = null;
        if (i5 != null) {
            Object obj = this.f10159c.getAll().get(i5);
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                try {
                    String e5 = e(str2);
                    if (e5 != null) {
                        Object d5 = d(e5);
                        if (!(d5 instanceof Boolean)) {
                            d5 = null;
                        }
                        bool = (Boolean) d5;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return bool != null ? bool.booleanValue() : z5;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f5) {
        String i5 = i(str);
        Float f6 = null;
        if (i5 != null) {
            Object obj = this.f10159c.getAll().get(i5);
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                try {
                    String e5 = e(str2);
                    if (e5 != null) {
                        Object d5 = d(e5);
                        if (!(d5 instanceof Float)) {
                            d5 = null;
                        }
                        f6 = (Float) d5;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return f6 != null ? f6.floatValue() : f5;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i5) {
        String i6 = i(str);
        Integer num = null;
        if (i6 != null) {
            Object obj = this.f10159c.getAll().get(i6);
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                try {
                    String e5 = e(str2);
                    if (e5 != null) {
                        Object d5 = d(e5);
                        if (!(d5 instanceof Integer)) {
                            d5 = null;
                        }
                        num = (Integer) d5;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return num != null ? num.intValue() : i5;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j5) {
        String i5 = i(str);
        Long l5 = null;
        if (i5 != null) {
            Object obj = this.f10159c.getAll().get(i5);
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                try {
                    String e5 = e(str2);
                    if (e5 != null) {
                        Object d5 = d(e5);
                        if (!(d5 instanceof Long)) {
                            d5 = null;
                        }
                        l5 = (Long) d5;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return l5 != null ? l5.longValue() : j5;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        String i5 = i(str);
        String str3 = null;
        if (i5 != null) {
            Object obj = this.f10159c.getAll().get(i5);
            String str4 = obj instanceof String ? (String) obj : null;
            if (str4 != null) {
                try {
                    String e5 = e(str4);
                    if (e5 != null) {
                        Object d5 = d(e5);
                        if (!(d5 instanceof String)) {
                            d5 = null;
                        }
                        str3 = (String) d5;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return str3 == null ? str2 : str3;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        String i5 = i(str);
        Set set2 = null;
        if (i5 != null) {
            Object obj = this.f10159c.getAll().get(i5);
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                try {
                    String e5 = e(str2);
                    if (e5 != null) {
                        Object d5 = d(e5);
                        if (!(d5 instanceof Set)) {
                            d5 = null;
                        }
                        set2 = (Set) d5;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return set2 == null ? set : set2;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f10159c.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f10159c.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    /* synthetic */ c(android.content.Context r1, java.lang.String r2, java.lang.String r3, android.content.SharedPreferences r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r5 = r5 & 8
            if (r5 == 0) goto L1f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r5 = "_crypto_v2"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r5 = 0
            android.content.SharedPreferences r4 = r1.getSharedPreferences(r4, r5)
            java.lang.String r5 = "getSharedPreferences(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
        L1f:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.cache.c.<init>(android.content.Context, java.lang.String, java.lang.String, android.content.SharedPreferences, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
