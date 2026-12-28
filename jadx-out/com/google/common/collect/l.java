package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class l {

    class a extends com.google.common.collect.z {

        /* renamed from: a, reason: collision with root package name */
        boolean f21404a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f21405b;

        a(java.lang.Object obj) {
            this.f21405b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f21404a;
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            if (this.f21404a) {
                throw new java.util.NoSuchElementException();
            }
            this.f21404a = true;
            return this.f21405b;
        }
    }

    public static boolean a(java.util.Iterator it, java.util.Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !X4.f.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static com.google.common.collect.z b(java.lang.Object obj) {
        return new com.google.common.collect.l.a(obj);
    }
}
