package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MentionEntity extends com.twitter.sdk.android.core.models.Entity {

    @com.google.gson.annotations.SerializedName("id")
    public final long id;

    @com.google.gson.annotations.SerializedName("id_str")
    public final java.lang.String idStr;

    @com.google.gson.annotations.SerializedName("name")
    public final java.lang.String name;

    @com.google.gson.annotations.SerializedName("screen_name")
    public final java.lang.String screenName;

    public MentionEntity(long j9, java.lang.String str, java.lang.String str2, java.lang.String str3, int i9, int i10) {
        super(i9, i10);
        this.id = j9;
        this.idStr = str;
        this.name = str2;
        this.screenName = str3;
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
