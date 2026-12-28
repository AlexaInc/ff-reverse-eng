package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.E f21520a;

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.E f21521b;

    private static final class b extends com.google.crypto.tink.shaded.protobuf.E {

        /* renamed from: c, reason: collision with root package name */
        private static final java.lang.Class f21522c = j$.util.DesugarCollections.unmodifiableList(java.util.Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        static java.util.List f(java.lang.Object obj, long j9) {
            return (java.util.List) com.google.crypto.tink.shaded.protobuf.o0.C(obj, j9);
        }

        private static java.util.List g(java.lang.Object obj, long j9, int i9) {
            java.util.List f9 = f(obj, j9);
            if (f9.isEmpty()) {
                java.util.List c9 = f9 instanceof com.google.crypto.tink.shaded.protobuf.D ? new com.google.crypto.tink.shaded.protobuf.C(i9) : ((f9 instanceof com.google.crypto.tink.shaded.protobuf.Y) && (f9 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d)) ? ((com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d) f9).mutableCopyWithCapacity(i9) : new java.util.ArrayList(i9);
                com.google.crypto.tink.shaded.protobuf.o0.R(obj, j9, c9);
                return c9;
            }
            if (f21522c.isAssignableFrom(f9.getClass())) {
                java.util.ArrayList arrayList = new java.util.ArrayList(f9.size() + i9);
                arrayList.addAll(f9);
                com.google.crypto.tink.shaded.protobuf.o0.R(obj, j9, arrayList);
                return arrayList;
            }
            if (f9 instanceof com.google.crypto.tink.shaded.protobuf.n0) {
                com.google.crypto.tink.shaded.protobuf.C c10 = new com.google.crypto.tink.shaded.protobuf.C(f9.size() + i9);
                c10.addAll((com.google.crypto.tink.shaded.protobuf.n0) f9);
                com.google.crypto.tink.shaded.protobuf.o0.R(obj, j9, c10);
                return c10;
            }
            if ((f9 instanceof com.google.crypto.tink.shaded.protobuf.Y) && (f9 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d)) {
                com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d dVar = (com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d) f9;
                if (!dVar.isModifiable()) {
                    com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d mutableCopyWithCapacity = dVar.mutableCopyWithCapacity(f9.size() + i9);
                    com.google.crypto.tink.shaded.protobuf.o0.R(obj, j9, mutableCopyWithCapacity);
                    return mutableCopyWithCapacity;
                }
            }
            return f9;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.E
        void c(java.lang.Object obj, long j9) {
            java.lang.Object unmodifiableList;
            java.util.List list = (java.util.List) com.google.crypto.tink.shaded.protobuf.o0.C(obj, j9);
            if (list instanceof com.google.crypto.tink.shaded.protobuf.D) {
                unmodifiableList = ((com.google.crypto.tink.shaded.protobuf.D) list).getUnmodifiableView();
            } else {
                if (f21522c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof com.google.crypto.tink.shaded.protobuf.Y) && (list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d)) {
                    com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d dVar = (com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d) list;
                    if (dVar.isModifiable()) {
                        dVar.makeImmutable();
                        return;
                    }
                    return;
                }
                unmodifiableList = j$.util.DesugarCollections.unmodifiableList(list);
            }
            com.google.crypto.tink.shaded.protobuf.o0.R(obj, j9, unmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.E
        void d(java.lang.Object obj, java.lang.Object obj2, long j9) {
            java.util.List f9 = f(obj2, j9);
            java.util.List g9 = g(obj, j9, f9.size());
            int size = g9.size();
            int size2 = f9.size();
            if (size > 0 && size2 > 0) {
                g9.addAll(f9);
            }
            if (size > 0) {
                f9 = g9;
            }
            com.google.crypto.tink.shaded.protobuf.o0.R(obj, j9, f9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.E
        java.util.List e(java.lang.Object obj, long j9) {
            return g(obj, j9, 10);
        }
    }

    private static final class c extends com.google.crypto.tink.shaded.protobuf.E {
        private c() {
            super();
        }

        static com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d f(java.lang.Object obj, long j9) {
            return (com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d) com.google.crypto.tink.shaded.protobuf.o0.C(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.E
        void c(java.lang.Object obj, long j9) {
            f(obj, j9).makeImmutable();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.E
        void d(java.lang.Object obj, java.lang.Object obj2, long j9) {
            com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d f9 = f(obj, j9);
            com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d f10 = f(obj2, j9);
            int size = f9.size();
            int size2 = f10.size();
            if (size > 0 && size2 > 0) {
                if (!f9.isModifiable()) {
                    f9 = f9.mutableCopyWithCapacity(size2 + size);
                }
                f9.addAll(f10);
            }
            if (size > 0) {
                f10 = f9;
            }
            com.google.crypto.tink.shaded.protobuf.o0.R(obj, j9, f10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.E
        java.util.List e(java.lang.Object obj, long j9) {
            com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d f9 = f(obj, j9);
            if (f9.isModifiable()) {
                return f9;
            }
            int size = f9.size();
            com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d mutableCopyWithCapacity = f9.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            com.google.crypto.tink.shaded.protobuf.o0.R(obj, j9, mutableCopyWithCapacity);
            return mutableCopyWithCapacity;
        }
    }

    static {
        f21520a = new com.google.crypto.tink.shaded.protobuf.E.b();
        f21521b = new com.google.crypto.tink.shaded.protobuf.E.c();
    }

    static com.google.crypto.tink.shaded.protobuf.E a() {
        return f21520a;
    }

    static com.google.crypto.tink.shaded.protobuf.E b() {
        return f21521b;
    }

    abstract void c(java.lang.Object obj, long j9);

    abstract void d(java.lang.Object obj, java.lang.Object obj2, long j9);

    abstract java.util.List e(java.lang.Object obj, long j9);

    private E() {
    }
}
