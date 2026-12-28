package K6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class i extends java.lang.Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i9, java.lang.String detailMessage) {
        super("Server returned httpStatusCode=" + i9 + " with body: " + detailMessage);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
    }
}
