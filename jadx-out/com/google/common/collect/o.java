package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class o {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static abstract class a implements X4.c {

        /* renamed from: a, reason: collision with root package name */
        public static final com.google.common.collect.o.a f21406a = new com.google.common.collect.o.a.C0263a("KEY", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final com.google.common.collect.o.a f21407b = new com.google.common.collect.o.a.b("VALUE", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ com.google.common.collect.o.a[] f21408c = a();

        /* renamed from: com.google.common.collect.o$a$a, reason: collision with other inner class name */
        enum C0263a extends com.google.common.collect.o.a {
            C0263a(java.lang.String str, int i9) {
                super(str, i9, null);
            }

            @Override // X4.c
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public java.lang.Object apply(java.util.Map.Entry entry) {
                return entry.getKey();
            }
        }

        enum b extends com.google.common.collect.o.a {
            b(java.lang.String str, int i9) {
                super(str, i9, null);
            }

            @Override // X4.c
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public java.lang.Object apply(java.util.Map.Entry entry) {
                return entry.getValue();
            }
        }

        private a(java.lang.String str, int i9) {
        }

        private static /* synthetic */ com.google.common.collect.o.a[] a() {
            return new com.google.common.collect.o.a[]{f21406a, f21407b};
        }

        public static com.google.common.collect.o.a valueOf(java.lang.String str) {
            return (com.google.common.collect.o.a) java.lang.Enum.valueOf(com.google.common.collect.o.a.class, str);
        }

        public static com.google.common.collect.o.a[] values() {
            return (com.google.common.collect.o.a[]) f21408c.clone();
        }

        /* synthetic */ a(java.lang.String str, int i9, com.google.common.collect.n nVar) {
            this(str, i9);
        }
    }

    static boolean a(java.util.Map map, java.lang.Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof java.util.Map) {
            return map.entrySet().equals(((java.util.Map) obj).entrySet());
        }
        return false;
    }

    static java.lang.String b(java.util.Map map) {
        java.lang.StringBuilder a9 = com.google.common.collect.e.a(map.size());
        a9.append('{');
        boolean z9 = true;
        for (java.util.Map.Entry entry : map.entrySet()) {
            if (!z9) {
                a9.append(", ");
            }
            a9.append(entry.getKey());
            a9.append('=');
            a9.append(entry.getValue());
            z9 = false;
        }
        a9.append('}');
        return a9.toString();
    }

    static X4.c c() {
        return com.google.common.collect.o.a.f21407b;
    }
}
