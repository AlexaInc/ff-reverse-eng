package d8;

/* renamed from: d8.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1918b {
    public static final java.lang.String b(long j9) {
        java.lang.String str;
        if (j9 <= -999500000) {
            str = ((j9 - 500000000) / 1000000000) + " s ";
        } else if (j9 <= -999500) {
            str = ((j9 - 500000) / 1000000) + " ms";
        } else if (j9 <= 0) {
            str = ((j9 - 500) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) + " µs";
        } else if (j9 < 999500) {
            str = ((j9 + 500) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) + " µs";
        } else if (j9 < 999500000) {
            str = ((j9 + 500000) / 1000000) + " ms";
        } else {
            str = ((j9 + 500000000) / 1000000000) + " s ";
        }
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("%6s", java.util.Arrays.copyOf(new java.lang.Object[]{str}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(d8.AbstractC1917a abstractC1917a, d8.C1920d c1920d, java.lang.String str) {
        java.util.logging.Logger a9 = d8.e.f23412h.a();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(c1920d.f());
        sb.append(' ');
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format("%-22s", java.util.Arrays.copyOf(new java.lang.Object[]{str}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(abstractC1917a.b());
        a9.fine(sb.toString());
    }
}
