package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class ResponseBody {
    private final java.lang.String contentType;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String string;

    public ResponseBody(@org.jetbrains.annotations.NotNull java.lang.String string, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(string, "string");
        this.string = string;
        this.contentType = str;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.network.http.ResponseBody)) {
            return false;
        }
        com.vk.id.network.http.ResponseBody responseBody = (com.vk.id.network.http.ResponseBody) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.string, responseBody.string) && kotlin.jvm.internal.Intrinsics.a(this.contentType, responseBody.contentType);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getString() {
        return this.string;
    }

    public int hashCode() {
        int hashCode = this.string.hashCode() * 31;
        java.lang.String str = this.contentType;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "ResponseBody(string='" + this.string + "', contentType=" + this.contentType + ")";
    }
}
