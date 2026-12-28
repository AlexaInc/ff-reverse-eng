package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class HashtagEntity extends com.twitter.sdk.android.core.models.Entity {

    @com.google.gson.annotations.SerializedName("text")
    public final java.lang.String text;

    public HashtagEntity(java.lang.String str, int i9, int i10) {
        super(i9, i10);
        this.text = str;
    }

    @Override // com.twitter.sdk.android.core.models.Entity
    public /* bridge */ /* synthetic */ int getEnd() {
        return super.getEnd();
    }

    @Override // com.twitter.sdk.android.core.models.Entity
    public /* bridge */ /* synthetic */ int getStart() {
        return super.getStart();
    }
}
