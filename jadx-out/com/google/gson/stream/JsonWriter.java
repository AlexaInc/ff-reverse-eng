package com.google.gson.stream;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JsonWriter implements java.io.Closeable, java.io.Flushable, java.lang.AutoCloseable {
    private static final java.lang.String[] HTML_SAFE_REPLACEMENT_CHARS;
    private java.lang.String deferredName;
    private java.lang.String formattedColon;
    private java.lang.String formattedComma;
    private com.google.gson.FormattingStyle formattingStyle;
    private boolean htmlSafe;
    private final java.io.Writer out;
    private boolean serializeNulls;
    private int[] stack = new int[32];
    private int stackSize = 0;
    private com.google.gson.Strictness strictness;
    private boolean usesEmptyNewlineAndIndent;
    private static final java.util.regex.Pattern VALID_JSON_NUMBER_PATTERN = java.util.regex.Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final java.lang.String[] REPLACEMENT_CHARS = new java.lang.String[128];

    static {
        for (int i9 = 0; i9 <= 31; i9++) {
            REPLACEMENT_CHARS[i9] = java.lang.String.format("\\u%04x", java.lang.Integer.valueOf(i9));
        }
        java.lang.String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        java.lang.String[] strArr2 = (java.lang.String[]) strArr.clone();
        HTML_SAFE_REPLACEMENT_CHARS = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(java.io.Writer writer) {
        push(6);
        this.strictness = com.google.gson.Strictness.LEGACY_STRICT;
        this.serializeNulls = true;
        j$.util.Objects.requireNonNull(writer, "out == null");
        this.out = writer;
        setFormattingStyle(com.google.gson.FormattingStyle.COMPACT);
    }

    private void beforeName() throws java.io.IOException {
        int peek = peek();
        if (peek == 5) {
            this.out.write(this.formattedComma);
        } else if (peek != 3) {
            throw new java.lang.IllegalStateException("Nesting problem.");
        }
        newline();
        replaceTop(4);
    }

    private void beforeValue() throws java.io.IOException {
        int peek = peek();
        if (peek == 1) {
            replaceTop(2);
            newline();
            return;
        }
        if (peek == 2) {
            this.out.append((java.lang.CharSequence) this.formattedComma);
            newline();
        } else {
            if (peek == 4) {
                this.out.append((java.lang.CharSequence) this.formattedColon);
                replaceTop(5);
                return;
            }
            if (peek != 6) {
                if (peek != 7) {
                    throw new java.lang.IllegalStateException("Nesting problem.");
                }
                if (this.strictness != com.google.gson.Strictness.LENIENT) {
                    throw new java.lang.IllegalStateException("JSON must have only one top-level value.");
                }
            }
            replaceTop(7);
        }
    }

    private com.google.gson.stream.JsonWriter closeScope(int i9, int i10, char c9) throws java.io.IOException {
        int peek = peek();
        if (peek != i10 && peek != i9) {
            throw new java.lang.IllegalStateException("Nesting problem.");
        }
        if (this.deferredName != null) {
            throw new java.lang.IllegalStateException("Dangling name: " + this.deferredName);
        }
        this.stackSize--;
        if (peek == i10) {
            newline();
        }
        this.out.write(c9);
        return this;
    }

    private static boolean isTrustedNumberType(java.lang.Class<? extends java.lang.Number> cls) {
        return cls == java.lang.Integer.class || cls == java.lang.Long.class || cls == java.lang.Double.class || cls == java.lang.Float.class || cls == java.lang.Byte.class || cls == java.lang.Short.class || cls == java.math.BigDecimal.class || cls == java.math.BigInteger.class || cls == java.util.concurrent.atomic.AtomicInteger.class || cls == java.util.concurrent.atomic.AtomicLong.class;
    }

    private void newline() throws java.io.IOException {
        if (this.usesEmptyNewlineAndIndent) {
            return;
        }
        this.out.write(this.formattingStyle.getNewline());
        int i9 = this.stackSize;
        for (int i10 = 1; i10 < i9; i10++) {
            this.out.write(this.formattingStyle.getIndent());
        }
    }

    private com.google.gson.stream.JsonWriter openScope(int i9, char c9) throws java.io.IOException {
        beforeValue();
        push(i9);
        this.out.write(c9);
        return this;
    }

    private int peek() {
        int i9 = this.stackSize;
        if (i9 != 0) {
            return this.stack[i9 - 1];
        }
        throw new java.lang.IllegalStateException("JsonWriter is closed.");
    }

    private void push(int i9) {
        int i10 = this.stackSize;
        int[] iArr = this.stack;
        if (i10 == iArr.length) {
            this.stack = java.util.Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = this.stack;
        int i11 = this.stackSize;
        this.stackSize = i11 + 1;
        iArr2[i11] = i9;
    }

    private void replaceTop(int i9) {
        this.stack[this.stackSize - 1] = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void string(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.htmlSafe
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.HTML_SAFE_REPLACEMENT_CHARS
            goto L9
        L7:
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.REPLACEMENT_CHARS
        L9:
            java.io.Writer r1 = r8.out
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.out
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.out
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.out
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.out
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonWriter.string(java.lang.String):void");
    }

    private void writeDeferredName() throws java.io.IOException {
        if (this.deferredName != null) {
            beforeName();
            string(this.deferredName);
            this.deferredName = null;
        }
    }

    public com.google.gson.stream.JsonWriter beginArray() throws java.io.IOException {
        writeDeferredName();
        return openScope(1, '[');
    }

    public com.google.gson.stream.JsonWriter beginObject() throws java.io.IOException {
        writeDeferredName();
        return openScope(3, '{');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.out.close();
        int i9 = this.stackSize;
        if (i9 > 1 || (i9 == 1 && this.stack[i9 - 1] != 7)) {
            throw new java.io.IOException("Incomplete document");
        }
        this.stackSize = 0;
    }

    public com.google.gson.stream.JsonWriter endArray() throws java.io.IOException {
        return closeScope(1, 2, ']');
    }

    public com.google.gson.stream.JsonWriter endObject() throws java.io.IOException {
        return closeScope(3, 5, '}');
    }

    public void flush() throws java.io.IOException {
        if (this.stackSize == 0) {
            throw new java.lang.IllegalStateException("JsonWriter is closed.");
        }
        this.out.flush();
    }

    public final com.google.gson.FormattingStyle getFormattingStyle() {
        return this.formattingStyle;
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    public final com.google.gson.Strictness getStrictness() {
        return this.strictness;
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public boolean isLenient() {
        return this.strictness == com.google.gson.Strictness.LENIENT;
    }

    public com.google.gson.stream.JsonWriter jsonValue(java.lang.String str) throws java.io.IOException {
        if (str == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        this.out.append((java.lang.CharSequence) str);
        return this;
    }

    public com.google.gson.stream.JsonWriter name(java.lang.String str) throws java.io.IOException {
        j$.util.Objects.requireNonNull(str, "name == null");
        if (this.deferredName != null) {
            throw new java.lang.IllegalStateException("Already wrote a name, expecting a value.");
        }
        int peek = peek();
        if (peek != 3 && peek != 5) {
            throw new java.lang.IllegalStateException("Please begin an object before writing a name.");
        }
        this.deferredName = str;
        return this;
    }

    public com.google.gson.stream.JsonWriter nullValue() throws java.io.IOException {
        if (this.deferredName != null) {
            if (!this.serializeNulls) {
                this.deferredName = null;
                return this;
            }
            writeDeferredName();
        }
        beforeValue();
        this.out.write("null");
        return this;
    }

    public final void setFormattingStyle(com.google.gson.FormattingStyle formattingStyle) {
        j$.util.Objects.requireNonNull(formattingStyle);
        this.formattingStyle = formattingStyle;
        this.formattedComma = ",";
        if (formattingStyle.usesSpaceAfterSeparators()) {
            this.formattedColon = ": ";
            if (this.formattingStyle.getNewline().isEmpty()) {
                this.formattedComma = ", ";
            }
        } else {
            this.formattedColon = ":";
        }
        this.usesEmptyNewlineAndIndent = this.formattingStyle.getNewline().isEmpty() && this.formattingStyle.getIndent().isEmpty();
    }

    public final void setHtmlSafe(boolean z9) {
        this.htmlSafe = z9;
    }

    public final void setIndent(java.lang.String str) {
        if (str.isEmpty()) {
            setFormattingStyle(com.google.gson.FormattingStyle.COMPACT);
        } else {
            setFormattingStyle(com.google.gson.FormattingStyle.PRETTY.withIndent(str));
        }
    }

    @java.lang.Deprecated
    public final void setLenient(boolean z9) {
        setStrictness(z9 ? com.google.gson.Strictness.LENIENT : com.google.gson.Strictness.LEGACY_STRICT);
    }

    public final void setSerializeNulls(boolean z9) {
        this.serializeNulls = z9;
    }

    public final void setStrictness(com.google.gson.Strictness strictness) {
        j$.util.Objects.requireNonNull(strictness);
        this.strictness = strictness;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.String str) throws java.io.IOException {
        if (str == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        string(str);
        return this;
    }

    public com.google.gson.stream.JsonWriter value(boolean z9) throws java.io.IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(z9 ? "true" : "false");
        return this;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.Boolean bool) throws java.io.IOException {
        if (bool == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        this.out.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public com.google.gson.stream.JsonWriter value(float f9) throws java.io.IOException {
        writeDeferredName();
        if (this.strictness != com.google.gson.Strictness.LENIENT && (java.lang.Float.isNaN(f9) || java.lang.Float.isInfinite(f9))) {
            throw new java.lang.IllegalArgumentException("Numeric values must be finite, but was " + f9);
        }
        beforeValue();
        this.out.append((java.lang.CharSequence) java.lang.Float.toString(f9));
        return this;
    }

    public com.google.gson.stream.JsonWriter value(double d9) throws java.io.IOException {
        writeDeferredName();
        if (this.strictness != com.google.gson.Strictness.LENIENT && (java.lang.Double.isNaN(d9) || java.lang.Double.isInfinite(d9))) {
            throw new java.lang.IllegalArgumentException("Numeric values must be finite, but was " + d9);
        }
        beforeValue();
        this.out.append((java.lang.CharSequence) java.lang.Double.toString(d9));
        return this;
    }

    public com.google.gson.stream.JsonWriter value(long j9) throws java.io.IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(java.lang.Long.toString(j9));
        return this;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.Number number) throws java.io.IOException {
        if (number == null) {
            return nullValue();
        }
        writeDeferredName();
        java.lang.String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            java.lang.Class<?> cls = number.getClass();
            if (!isTrustedNumberType(cls) && !VALID_JSON_NUMBER_PATTERN.matcher(obj).matches()) {
                throw new java.lang.IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (this.strictness != com.google.gson.Strictness.LENIENT) {
            throw new java.lang.IllegalArgumentException("Numeric values must be finite, but was " + obj);
        }
        beforeValue();
        this.out.append((java.lang.CharSequence) obj);
        return this;
    }
}
