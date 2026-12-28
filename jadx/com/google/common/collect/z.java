package com.google.common.collect;

import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class z implements Iterator {
    protected z() {
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
