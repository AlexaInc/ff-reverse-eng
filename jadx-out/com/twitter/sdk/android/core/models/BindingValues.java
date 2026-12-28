package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class BindingValues {
    private final java.util.Map<java.lang.String, java.lang.Object> bindingValues;

    public BindingValues() {
        this(java.util.Collections.EMPTY_MAP);
    }

    public boolean containsKey(java.lang.String str) {
        return this.bindingValues.containsKey(str);
    }

    public <T> T get(java.lang.String str) {
        try {
            return (T) this.bindingValues.get(str);
        } catch (java.lang.ClassCastException unused) {
            return null;
        }
    }

    public BindingValues(java.util.Map<java.lang.String, java.lang.Object> map) {
        this.bindingValues = j$.util.DesugarCollections.unmodifiableMap(map);
    }
}
