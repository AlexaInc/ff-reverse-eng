package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Card {

    @com.google.gson.annotations.SerializedName("binding_values")
    public final com.twitter.sdk.android.core.models.BindingValues bindingValues;

    @com.google.gson.annotations.SerializedName("name")
    public final java.lang.String name;

    public Card(com.twitter.sdk.android.core.models.BindingValues bindingValues, java.lang.String str) {
        this.bindingValues = bindingValues;
        this.name = str;
    }
}
