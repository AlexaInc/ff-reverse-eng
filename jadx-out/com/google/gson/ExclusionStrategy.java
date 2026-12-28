package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface ExclusionStrategy {
    boolean shouldSkipClass(java.lang.Class<?> cls);

    boolean shouldSkipField(com.google.gson.FieldAttributes fieldAttributes);
}
