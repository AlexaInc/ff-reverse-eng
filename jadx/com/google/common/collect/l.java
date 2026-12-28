package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l {

    class a extends z {

        /* renamed from: a, reason: collision with root package name */
        boolean f18321a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f18322b;

        a(Object obj) {
            this.f18322b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f18321a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f18321a) {
                throw new NoSuchElementException();
            }
            this.f18321a = true;
            return this.f18322b;
        }
    }

    public static boolean a(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !X4.f.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static z b(Object obj) {
        return new a(obj);
    }
}
