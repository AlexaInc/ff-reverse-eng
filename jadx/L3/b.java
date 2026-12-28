package L3;

import android.os.Bundle;
import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b implements a {

    /* renamed from: a, reason: collision with root package name */
    private final String f1251a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f1252b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f1253c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1254d;

    protected b(String str, int i5) {
        this.f1251a = (String) AbstractC2546k.m(str, "fieldName");
        this.f1252b = Collections.singleton(str);
        this.f1253c = Collections.EMPTY_SET;
        this.f1254d = i5;
    }

    @Override // L3.a
    public final Object a(Bundle bundle) {
        AbstractC2546k.m(bundle, "bundle");
        if (bundle.get(this.f1251a) != null) {
            return b(bundle);
        }
        return null;
    }

    protected abstract Object b(Bundle bundle);

    @Override // L3.a
    public final String getName() {
        return this.f1251a;
    }

    public String toString() {
        return this.f1251a;
    }

    protected b(String str, Collection collection, Collection collection2, int i5) {
        this.f1251a = (String) AbstractC2546k.m(str, "fieldName");
        this.f1252b = DesugarCollections.unmodifiableSet(new HashSet(collection));
        this.f1253c = DesugarCollections.unmodifiableSet(new HashSet(collection2));
        this.f1254d = i5;
    }
}
