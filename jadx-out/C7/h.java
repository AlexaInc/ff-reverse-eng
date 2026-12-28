package C7;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class h extends C7.g {
    public static final java.nio.ByteBuffer a(int i9, java.nio.charset.CharsetEncoder encoder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encoder, "encoder");
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(i9 * ((int) java.lang.Math.ceil(encoder.maxBytesPerChar())));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allocate, "allocate(...)");
        return allocate;
    }

    public static final java.nio.charset.CharsetEncoder b(java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "<this>");
        java.nio.charset.CharsetEncoder newEncoder = charset.newEncoder();
        java.nio.charset.CodingErrorAction codingErrorAction = java.nio.charset.CodingErrorAction.REPLACE;
        return newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    public static final java.lang.String c(java.io.File file, java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
        java.io.InputStreamReader inputStreamReader = new java.io.InputStreamReader(new java.io.FileInputStream(file), charset);
        try {
            java.lang.String h9 = C7.m.h(inputStreamReader);
            C7.b.a(inputStreamReader, null);
            return h9;
        } finally {
        }
    }

    public static /* synthetic */ java.lang.String d(java.io.File file, java.nio.charset.Charset charset, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            charset = kotlin.text.Charsets.UTF_8;
        }
        return c(file, charset);
    }

    public static final void e(java.io.File file, java.lang.String text, java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
        java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file);
        try {
            g(fileOutputStream, text, charset);
            kotlin.Unit unit = kotlin.Unit.f27331a;
            C7.b.a(fileOutputStream, null);
        } finally {
        }
    }

    public static /* synthetic */ void f(java.io.File file, java.lang.String str, java.nio.charset.Charset charset, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            charset = kotlin.text.Charsets.UTF_8;
        }
        e(file, str, charset);
    }

    public static final void g(java.io.OutputStream outputStream, java.lang.String text, java.nio.charset.Charset charset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outputStream, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(text, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charset, "charset");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            outputStream.write(bytes);
            return;
        }
        java.nio.charset.CharsetEncoder b9 = b(charset);
        java.nio.CharBuffer allocate = java.nio.CharBuffer.allocate(8192);
        kotlin.jvm.internal.Intrinsics.c(b9);
        java.nio.ByteBuffer a9 = a(8192, b9);
        int i9 = 0;
        int i10 = 0;
        while (i9 < text.length()) {
            int min = java.lang.Math.min(8192 - i10, text.length() - i9);
            int i11 = i9 + min;
            char[] array = allocate.array();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(array, "array(...)");
            text.getChars(i9, i11, array, i10);
            allocate.limit(min + i10);
            i10 = 1;
            if (!b9.encode(allocate, a9, i11 == text.length()).isUnderflow()) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
            outputStream.write(a9.array(), 0, a9.position());
            if (allocate.position() != allocate.limit()) {
                allocate.put(0, allocate.get());
            } else {
                i10 = 0;
            }
            allocate.clear();
            a9.clear();
            i9 = i11;
        }
    }
}
