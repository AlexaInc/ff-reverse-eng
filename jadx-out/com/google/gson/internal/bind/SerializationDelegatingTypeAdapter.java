package com.google.gson.internal.bind;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class SerializationDelegatingTypeAdapter<T> extends com.google.gson.TypeAdapter<T> {
    public abstract com.google.gson.TypeAdapter<T> getSerializationDelegate();
}
