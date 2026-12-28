package androidx.lifecycle;

import androidx.fragment.app.AbstractActivityC0504h;
import androidx.lifecycle.X;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class Z {
    public static X a(AbstractActivityC0504h abstractActivityC0504h) {
        return new X(abstractActivityC0504h);
    }

    public static X b(AbstractActivityC0504h abstractActivityC0504h, X.c cVar) {
        if (cVar == null) {
            cVar = abstractActivityC0504h.f();
        }
        return new X(abstractActivityC0504h.m(), cVar);
    }
}
