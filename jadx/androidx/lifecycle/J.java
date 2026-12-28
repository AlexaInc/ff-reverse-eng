package androidx.lifecycle;

import F0.d;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J {

    /* renamed from: f, reason: collision with root package name */
    public static final a f7271f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final Class[] f7272g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    private final Map f7273a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f7274b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f7275c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f7276d;

    /* renamed from: e, reason: collision with root package name */
    private final d.c f7277e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final J a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new J();
                }
                HashMap hashMap = new HashMap();
                for (String str : bundle2.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str, "key");
                    hashMap.put(str, bundle2.get(str));
                }
                return new J(hashMap);
            }
            ClassLoader classLoader = J.class.getClassLoader();
            Intrinsics.c(classLoader);
            bundle.setClassLoader(classLoader);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                Object obj = parcelableArrayList.get(i5);
                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i5));
            }
            return new J(linkedHashMap);
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : J.f7272g) {
                Intrinsics.c(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public J(Map map) {
        Intrinsics.checkNotNullParameter(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f7273a = linkedHashMap;
        this.f7274b = new LinkedHashMap();
        this.f7275c = new LinkedHashMap();
        this.f7276d = new LinkedHashMap();
        this.f7277e = new d.c() { // from class: androidx.lifecycle.I
            @Override // F0.d.c
            public final Bundle a() {
                Bundle d5;
                d5 = J.d(J.this);
                return d5;
            }
        };
        linkedHashMap.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(J j5) {
        Intrinsics.checkNotNullParameter(j5, "this$0");
        for (Map.Entry entry : kotlin.collections.F.t(j5.f7274b).entrySet()) {
            j5.e((String) entry.getKey(), ((d.c) entry.getValue()).a());
        }
        Set<String> keySet = j5.f7273a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(j5.f7273a.get(str));
        }
        return R.c.a(s7.u.a("keys", arrayList), s7.u.a("values", arrayList2));
    }

    public final d.c c() {
        return this.f7277e;
    }

    public final void e(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (!f7271f.b(obj)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't put value with type ");
            Intrinsics.c(obj);
            sb.append(obj.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(sb.toString());
        }
        Object obj2 = this.f7275c.get(str);
        A a5 = obj2 instanceof A ? (A) obj2 : null;
        if (a5 != null) {
            a5.o(obj);
        } else {
            this.f7273a.put(str, obj);
        }
        R7.r rVar = (R7.r) this.f7276d.get(str);
        if (rVar == null) {
            return;
        }
        rVar.setValue(obj);
    }

    public J() {
        this.f7273a = new LinkedHashMap();
        this.f7274b = new LinkedHashMap();
        this.f7275c = new LinkedHashMap();
        this.f7276d = new LinkedHashMap();
        this.f7277e = new d.c() { // from class: androidx.lifecycle.I
            @Override // F0.d.c
            public final Bundle a() {
                Bundle d5;
                d5 = J.d(J.this);
                return d5;
            }
        };
    }
}
