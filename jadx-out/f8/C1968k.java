package f8;

/* renamed from: f8.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C1968k {

    /* renamed from: d, reason: collision with root package name */
    public static final f8.C1968k.a f23933d = new f8.C1968k.a(null);

    /* renamed from: a, reason: collision with root package name */
    public final Z7.A f23934a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23935b;

    /* renamed from: c, reason: collision with root package name */
    public final java.lang.String f23936c;

    /* renamed from: f8.k$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f8.C1968k a(java.lang.String statusLine) {
            Z7.A a9;
            int i9;
            java.lang.String str;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(statusLine, "statusLine");
            if (kotlin.text.StringsKt.J(statusLine, "HTTP/1.", false, 2, null)) {
                i9 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new java.net.ProtocolException("Unexpected status line: " + statusLine);
                }
                int charAt = statusLine.charAt(7) - '0';
                if (charAt == 0) {
                    a9 = Z7.A.HTTP_1_0;
                } else {
                    if (charAt != 1) {
                        throw new java.net.ProtocolException("Unexpected status line: " + statusLine);
                    }
                    a9 = Z7.A.HTTP_1_1;
                }
            } else {
                if (!kotlin.text.StringsKt.J(statusLine, "ICY ", false, 2, null)) {
                    throw new java.net.ProtocolException("Unexpected status line: " + statusLine);
                }
                a9 = Z7.A.HTTP_1_0;
                i9 = 4;
            }
            int i10 = i9 + 3;
            if (statusLine.length() < i10) {
                throw new java.net.ProtocolException("Unexpected status line: " + statusLine);
            }
            try {
                java.lang.String substring = statusLine.substring(i9, i10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                int parseInt = java.lang.Integer.parseInt(substring);
                if (statusLine.length() <= i10) {
                    str = "";
                } else {
                    if (statusLine.charAt(i10) != ' ') {
                        throw new java.net.ProtocolException("Unexpected status line: " + statusLine);
                    }
                    str = statusLine.substring(i9 + 4);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).substring(startIndex)");
                }
                return new f8.C1968k(a9, parseInt, str);
            } catch (java.lang.NumberFormatException unused) {
                throw new java.net.ProtocolException("Unexpected status line: " + statusLine);
            }
        }

        private a() {
        }
    }

    public C1968k(Z7.A protocol, int i9, java.lang.String message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocol, "protocol");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        this.f23934a = protocol;
        this.f23935b = i9;
        this.f23936c = message;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (this.f23934a == Z7.A.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.f23935b);
        sb.append(' ');
        sb.append(this.f23936c);
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
