package com.google.common.collect;

import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class o {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static abstract class a implements X4.c {

        /* renamed from: a, reason: collision with root package name */
        public static final a f18323a = new C0195a("KEY", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final a f18324b = new b("VALUE", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ a[] f18325c = a();

        /* renamed from: com.google.common.collect.o$a$a, reason: collision with other inner class name */
        enum C0195a extends a {
            C0195a(String str, int i5) {
                super(str, i5, null);
            }

            @Override // X4.c
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getKey();
            }
        }

        enum b extends a {
            b(String str, int i5) {
                super(str, i5, null);
            }

            @Override // X4.c
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getValue();
            }
        }

        private a(String str, int i5) {
        }

        private static /* synthetic */ a[] a() {
            return new a[]{f18323a, f18324b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f18325c.clone();
        }

        /* synthetic */ a(String str, int i5, n nVar) {
            this(str, i5);
        }
    }

    static boolean a(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    static String b(Map map) {
        StringBuilder a5 = e.a(map.size());
        a5.append('{');
        boolean z5 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z5) {
                a5.append(", ");
            }
            a5.append(entry.getKey());
            a5.append('=');
            a5.append(entry.getValue());
            z5 = false;
        }
        a5.append('}');
        return a5.toString();
    }

    static X4.c c() {
        return a.f18324b;
    }
}
