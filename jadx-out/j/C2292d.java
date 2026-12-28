package j;

/* renamed from: j.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2292d extends j.AbstractC2289a {

    /* renamed from: a, reason: collision with root package name */
    public static final j.C2292d.a f25897a = new j.C2292d.a(null);

    /* renamed from: j.d$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // j.AbstractC2289a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public android.content.Intent a(android.content.Context context, androidx.activity.result.IntentSenderRequest input) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        android.content.Intent putExtra = new android.content.Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(putExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        return putExtra;
    }

    @Override // j.AbstractC2289a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public androidx.activity.result.ActivityResult c(int i9, android.content.Intent intent) {
        return new androidx.activity.result.ActivityResult(i9, intent);
    }
}
