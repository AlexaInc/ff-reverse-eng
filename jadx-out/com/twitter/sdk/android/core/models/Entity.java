package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
class Entity implements java.io.Serializable {
    private static final int END_INDEX = 1;
    private static final int START_INDEX = 0;

    @com.google.gson.annotations.SerializedName("indices")
    public final java.util.List<java.lang.Integer> indices;

    Entity(int i9, int i10) {
        java.util.ArrayList arrayList = new java.util.ArrayList(2);
        arrayList.add(0, java.lang.Integer.valueOf(i9));
        arrayList.add(1, java.lang.Integer.valueOf(i10));
        this.indices = j$.util.DesugarCollections.unmodifiableList(arrayList);
    }

    public int getEnd() {
        return this.indices.get(1).intValue();
    }

    public int getStart() {
        return this.indices.get(0).intValue();
    }
}
