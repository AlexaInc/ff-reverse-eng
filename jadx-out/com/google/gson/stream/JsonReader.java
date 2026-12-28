package com.google.gson.stream;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JsonReader implements java.io.Closeable, java.lang.AutoCloseable {
    static final int BUFFER_SIZE = 1024;
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 17;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 15;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 16;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private final java.io.Reader in;
    private int[] pathIndices;
    private java.lang.String[] pathNames;
    private long peekedLong;
    private int peekedNumberLength;
    private java.lang.String peekedString;
    private int[] stack;
    private com.google.gson.Strictness strictness = com.google.gson.Strictness.LEGACY_STRICT;
    private final char[] buffer = new char[BUFFER_SIZE];
    private int pos = 0;
    private int limit = 0;
    private int lineNumber = 0;
    private int lineStart = 0;
    int peeked = 0;
    private int stackSize = 1;

    static {
        com.google.gson.internal.JsonReaderInternalAccess.INSTANCE = new com.google.gson.internal.JsonReaderInternalAccess() { // from class: com.google.gson.stream.JsonReader.1
            @Override // com.google.gson.internal.JsonReaderInternalAccess
            public void promoteNameToValue(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
                if (jsonReader instanceof com.google.gson.internal.bind.JsonTreeReader) {
                    ((com.google.gson.internal.bind.JsonTreeReader) jsonReader).promoteNameToValue();
                    return;
                }
                int i9 = jsonReader.peeked;
                if (i9 == 0) {
                    i9 = jsonReader.doPeek();
                }
                if (i9 == 13) {
                    jsonReader.peeked = 9;
                } else if (i9 == 12) {
                    jsonReader.peeked = 8;
                } else {
                    if (i9 != 14) {
                        throw jsonReader.unexpectedTokenError("a name");
                    }
                    jsonReader.peeked = 10;
                }
            }
        };
    }

    public JsonReader(java.io.Reader reader) {
        int[] iArr = new int[32];
        this.stack = iArr;
        iArr[0] = 6;
        this.pathNames = new java.lang.String[32];
        this.pathIndices = new int[32];
        j$.util.Objects.requireNonNull(reader, "in == null");
        this.in = reader;
    }

    private void checkLenient() throws com.google.gson.stream.MalformedJsonException {
        if (this.strictness != com.google.gson.Strictness.LENIENT) {
            throw syntaxError("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    private void consumeNonExecutePrefix() throws java.io.IOException {
        nextNonWhitespace(true);
        int i9 = this.pos;
        this.pos = i9 - 1;
        if (i9 + 4 <= this.limit || fillBuffer(5)) {
            int i10 = this.pos;
            char[] cArr = this.buffer;
            if (cArr[i10] == ')' && cArr[i10 + 1] == ']' && cArr[i10 + 2] == '}' && cArr[i10 + 3] == '\'' && cArr[i10 + 4] == '\n') {
                this.pos = i10 + 5;
            }
        }
    }

    private boolean fillBuffer(int i9) throws java.io.IOException {
        int i10;
        int i11;
        char[] cArr = this.buffer;
        int i12 = this.lineStart;
        int i13 = this.pos;
        this.lineStart = i12 - i13;
        int i14 = this.limit;
        if (i14 != i13) {
            int i15 = i14 - i13;
            this.limit = i15;
            java.lang.System.arraycopy(cArr, i13, cArr, 0, i15);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            java.io.Reader reader = this.in;
            int i16 = this.limit;
            int read = reader.read(cArr, i16, cArr.length - i16);
            if (read == -1) {
                return false;
            }
            i10 = this.limit + read;
            this.limit = i10;
            if (this.lineNumber == 0 && (i11 = this.lineStart) == 0 && i10 > 0 && cArr[0] == 65279) {
                this.pos++;
                this.lineStart = i11 + 1;
                i9++;
            }
        } while (i10 < i9);
        return true;
    }

    private java.lang.String getPath(boolean z9) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('$');
        int i9 = 0;
        while (true) {
            int i10 = this.stackSize;
            if (i9 >= i10) {
                return sb.toString();
            }
            int i11 = this.stack[i9];
            switch (i11) {
                case 1:
                case 2:
                    int i12 = this.pathIndices[i9];
                    if (z9 && i12 > 0 && i9 == i10 - 1) {
                        i12--;
                    }
                    sb.append('[');
                    sb.append(i12);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
                    java.lang.String str = this.pathNames[i9];
                    if (str == null) {
                        break;
                    } else {
                        sb.append(str);
                        break;
                    }
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new java.lang.AssertionError("Unknown scope value: " + i11);
            }
            i9++;
        }
    }

    private boolean isLiteral(char c9) throws java.io.IOException {
        if (c9 == '\t' || c9 == '\n' || c9 == '\f' || c9 == '\r' || c9 == ' ') {
            return false;
        }
        if (c9 != '#') {
            if (c9 == ',') {
                return false;
            }
            if (c9 != '/' && c9 != '=') {
                if (c9 == '{' || c9 == '}' || c9 == ':') {
                    return false;
                }
                if (c9 != ';') {
                    switch (c9) {
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_RECV_INTERRUPT_AIAGENT_RSP /* 91 */:
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        checkLenient();
        return false;
    }

    private int nextNonWhitespace(boolean z9) throws java.io.IOException {
        char c9;
        char[] cArr = this.buffer;
        int i9 = this.pos;
        int i10 = this.limit;
        while (true) {
            if (i9 == i10) {
                this.pos = i9;
                if (!fillBuffer(1)) {
                    if (!z9) {
                        return -1;
                    }
                    throw new java.io.EOFException("End of input" + locationString());
                }
                i9 = this.pos;
                i10 = this.limit;
            }
            int i11 = i9 + 1;
            c9 = cArr[i9];
            if (c9 == '\n') {
                this.lineNumber++;
                this.lineStart = i11;
            } else if (c9 != ' ' && c9 != '\r' && c9 != '\t') {
                if (c9 == '/') {
                    this.pos = i11;
                    if (i11 == i10) {
                        this.pos = i9;
                        boolean fillBuffer = fillBuffer(2);
                        this.pos++;
                        if (!fillBuffer) {
                            break;
                        }
                    }
                    checkLenient();
                    int i12 = this.pos;
                    char c10 = cArr[i12];
                    if (c10 == '*') {
                        this.pos = i12 + 1;
                        if (!skipTo("*/")) {
                            throw syntaxError("Unterminated comment");
                        }
                        i9 = this.pos + 2;
                        i10 = this.limit;
                    } else {
                        if (c10 != '/') {
                            break;
                        }
                        this.pos = i12 + 1;
                        skipToEndOfLine();
                        i9 = this.pos;
                        i10 = this.limit;
                    }
                } else {
                    if (c9 != '#') {
                        this.pos = i11;
                        return c9;
                    }
                    this.pos = i11;
                    checkLenient();
                    skipToEndOfLine();
                    i9 = this.pos;
                    i10 = this.limit;
                }
            }
            i9 = i11;
        }
        return c9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x006c, code lost:
    
        if (r1 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006e, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r10.pos = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String nextQuotedValue(char r11) throws java.io.IOException {
        /*
            r10 = this;
            char[] r0 = r10.buffer
            r1 = 0
        L3:
            int r2 = r10.pos
            int r3 = r10.limit
        L7:
            r4 = r3
            r3 = r2
        L9:
            r5 = 16
            r6 = 1
            if (r2 >= r4) goto L6c
            int r7 = r2 + 1
            char r2 = r0[r2]
            com.google.gson.Strictness r8 = r10.strictness
            com.google.gson.Strictness r9 = com.google.gson.Strictness.STRICT
            if (r8 != r9) goto L24
            r8 = 32
            if (r2 < r8) goto L1d
            goto L24
        L1d:
            java.lang.String r11 = "Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode"
            com.google.gson.stream.MalformedJsonException r11 = r10.syntaxError(r11)
            throw r11
        L24:
            if (r2 != r11) goto L3a
            r10.pos = r7
            int r7 = r7 - r3
            int r7 = r7 - r6
            if (r1 != 0) goto L32
            java.lang.String r11 = new java.lang.String
            r11.<init>(r0, r3, r7)
            return r11
        L32:
            r1.append(r0, r3, r7)
            java.lang.String r11 = r1.toString()
            return r11
        L3a:
            r8 = 92
            if (r2 != r8) goto L5f
            r10.pos = r7
            int r7 = r7 - r3
            int r2 = r7 + (-1)
            if (r1 != 0) goto L50
            int r7 = r7 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r7, r5)
            r1.<init>(r4)
        L50:
            r1.append(r0, r3, r2)
            char r2 = r10.readEscapeCharacter()
            r1.append(r2)
            int r2 = r10.pos
            int r3 = r10.limit
            goto L7
        L5f:
            r5 = 10
            if (r2 != r5) goto L6a
            int r2 = r10.lineNumber
            int r2 = r2 + r6
            r10.lineNumber = r2
            r10.lineStart = r7
        L6a:
            r2 = r7
            goto L9
        L6c:
            if (r1 != 0) goto L7c
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L7c:
            int r4 = r2 - r3
            r1.append(r0, r3, r4)
            r10.pos = r2
            boolean r2 = r10.fillBuffer(r6)
            if (r2 == 0) goto L8b
            goto L3
        L8b:
            java.lang.String r11 = "Unterminated string"
            com.google.gson.stream.MalformedJsonException r11 = r10.syntaxError(r11)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.nextQuotedValue(char):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        checkLenient();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String nextUnquotedValue() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = 0
        L3:
            int r3 = r6.pos
            int r4 = r3 + r2
            int r5 = r6.limit
            if (r4 >= r5) goto L4e
            char[] r4 = r6.buffer
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.checkLenient()
            goto L5c
        L4e:
            char[] r3 = r6.buffer
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.fillBuffer(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.buffer
            int r4 = r6.pos
            r0.append(r3, r4, r2)
            int r3 = r6.pos
            int r3 = r3 + r2
            r6.pos = r3
            r2 = 1
            boolean r2 = r6.fillBuffer(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.buffer
            int r3 = r6.pos
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.buffer
            int r3 = r6.pos
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.pos
            int r2 = r2 + r1
            r6.pos = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.nextUnquotedValue():java.lang.String");
    }

    private int peekKeyword() throws java.io.IOException {
        java.lang.String str;
        java.lang.String str2;
        int i9;
        char c9 = this.buffer[this.pos];
        if (c9 == 't' || c9 == 'T') {
            str = "true";
            str2 = "TRUE";
            i9 = 5;
        } else if (c9 == 'f' || c9 == 'F') {
            str = "false";
            str2 = "FALSE";
            i9 = 6;
        } else {
            if (c9 != 'n' && c9 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i9 = 7;
        }
        boolean z9 = this.strictness != com.google.gson.Strictness.STRICT;
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (this.pos + i10 >= this.limit && !fillBuffer(i10 + 1)) {
                return 0;
            }
            char c10 = this.buffer[this.pos + i10];
            if (c10 != str.charAt(i10) && (!z9 || c10 != str2.charAt(i10))) {
                return 0;
            }
        }
        if ((this.pos + length < this.limit || fillBuffer(length + 1)) && isLiteral(this.buffer[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.peeked = i9;
        return i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0094, code lost:
    
        if (r9 != 2) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0096, code lost:
    
        if (r10 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x009c, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x009e, code lost:
    
        if (r13 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a2, code lost:
    
        if (r11 != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a4, code lost:
    
        if (r13 != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a6, code lost:
    
        if (r13 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a9, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00aa, code lost:
    
        r19.peekedLong = r11;
        r19.pos += r8;
        r19.peeked = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b5, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b6, code lost:
    
        if (r9 == 2) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b9, code lost:
    
        if (r9 == 4) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bc, code lost:
    
        if (r9 != 7) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bf, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c0, code lost:
    
        r19.peekedNumberLength = r8;
        r19.peeked = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0092, code lost:
    
        if (isLiteral(r14) != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c7, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int peekNumber() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.peekNumber():int");
    }

    private void push(int i9) {
        int i10 = this.stackSize;
        int[] iArr = this.stack;
        if (i10 == iArr.length) {
            int i11 = i10 * 2;
            this.stack = java.util.Arrays.copyOf(iArr, i11);
            this.pathIndices = java.util.Arrays.copyOf(this.pathIndices, i11);
            this.pathNames = (java.lang.String[]) java.util.Arrays.copyOf(this.pathNames, i11);
        }
        int[] iArr2 = this.stack;
        int i12 = this.stackSize;
        this.stackSize = i12 + 1;
        iArr2[i12] = i9;
    }

    private char readEscapeCharacter() throws java.io.IOException {
        int i9;
        if (this.pos == this.limit && !fillBuffer(1)) {
            throw syntaxError("Unterminated escape sequence");
        }
        char[] cArr = this.buffer;
        int i10 = this.pos;
        int i11 = i10 + 1;
        this.pos = i11;
        char c9 = cArr[i10];
        if (c9 != '\n') {
            if (c9 != '\"') {
                if (c9 != '\'') {
                    if (c9 != '/' && c9 != '\\') {
                        if (c9 == 'b') {
                            return '\b';
                        }
                        if (c9 == 'f') {
                            return '\f';
                        }
                        if (c9 == 'n') {
                            return '\n';
                        }
                        if (c9 == 'r') {
                            return '\r';
                        }
                        if (c9 == 't') {
                            return '\t';
                        }
                        if (c9 != 'u') {
                            throw syntaxError("Invalid escape sequence");
                        }
                        if (i10 + 5 > this.limit && !fillBuffer(4)) {
                            throw syntaxError("Unterminated escape sequence");
                        }
                        int i12 = this.pos;
                        int i13 = i12 + 4;
                        int i14 = 0;
                        while (i12 < i13) {
                            char c10 = this.buffer[i12];
                            int i15 = i14 << 4;
                            if (c10 >= '0' && c10 <= '9') {
                                i9 = c10 - '0';
                            } else if (c10 >= 'a' && c10 <= 'f') {
                                i9 = c10 - 'W';
                            } else {
                                if (c10 < 'A' || c10 > 'F') {
                                    throw syntaxError("Malformed Unicode escape \\u" + new java.lang.String(this.buffer, this.pos, 4));
                                }
                                i9 = c10 - '7';
                            }
                            i14 = i15 + i9;
                            i12++;
                        }
                        this.pos += 4;
                        return (char) i14;
                    }
                }
            }
            return c9;
        }
        if (this.strictness == com.google.gson.Strictness.STRICT) {
            throw syntaxError("Cannot escape a newline character in strict mode");
        }
        this.lineNumber++;
        this.lineStart = i11;
        if (this.strictness == com.google.gson.Strictness.STRICT) {
            throw syntaxError("Invalid escaped character \"'\" in strict mode");
        }
        return c9;
    }

    private void skipQuotedValue(char c9) throws java.io.IOException {
        char[] cArr = this.buffer;
        do {
            int i9 = this.pos;
            int i10 = this.limit;
            while (i9 < i10) {
                int i11 = i9 + 1;
                char c10 = cArr[i9];
                if (c10 == c9) {
                    this.pos = i11;
                    return;
                }
                if (c10 == '\\') {
                    this.pos = i11;
                    readEscapeCharacter();
                    i9 = this.pos;
                    i10 = this.limit;
                } else {
                    if (c10 == '\n') {
                        this.lineNumber++;
                        this.lineStart = i11;
                    }
                    i9 = i11;
                }
            }
            this.pos = i9;
        } while (fillBuffer(1));
        throw syntaxError("Unterminated string");
    }

    private boolean skipTo(java.lang.String str) throws java.io.IOException {
        int length = str.length();
        while (true) {
            if (this.pos + length > this.limit && !fillBuffer(length)) {
                return false;
            }
            char[] cArr = this.buffer;
            int i9 = this.pos;
            if (cArr[i9] != '\n') {
                for (int i10 = 0; i10 < length; i10++) {
                    if (this.buffer[this.pos + i10] != str.charAt(i10)) {
                        break;
                    }
                }
                return true;
            }
            this.lineNumber++;
            this.lineStart = i9 + 1;
            this.pos++;
        }
    }

    private void skipToEndOfLine() throws java.io.IOException {
        char c9;
        do {
            if (this.pos >= this.limit && !fillBuffer(1)) {
                return;
            }
            char[] cArr = this.buffer;
            int i9 = this.pos;
            int i10 = i9 + 1;
            this.pos = i10;
            c9 = cArr[i9];
            if (c9 == '\n') {
                this.lineNumber++;
                this.lineStart = i10;
                return;
            }
        } while (c9 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        checkLenient();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void skipUnquotedValue() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.pos
            int r2 = r1 + r0
            int r3 = r4.limit
            if (r2 >= r3) goto L51
            char[] r2 = r4.buffer
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.checkLenient()
        L4b:
            int r1 = r4.pos
            int r1 = r1 + r0
            r4.pos = r1
            return
        L51:
            int r1 = r1 + r0
            r4.pos = r1
            r0 = 1
            boolean r0 = r4.fillBuffer(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonReader.skipUnquotedValue():void");
    }

    private com.google.gson.stream.MalformedJsonException syntaxError(java.lang.String str) throws com.google.gson.stream.MalformedJsonException {
        throw new com.google.gson.stream.MalformedJsonException(str + locationString() + "\nSee " + com.google.gson.internal.TroubleshootingGuide.createUrl("malformed-json"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.IllegalStateException unexpectedTokenError(java.lang.String str) throws java.io.IOException {
        return new java.lang.IllegalStateException("Expected " + str + " but was " + peek() + locationString() + "\nSee " + com.google.gson.internal.TroubleshootingGuide.createUrl(peek() == com.google.gson.stream.JsonToken.NULL ? "adapter-not-null-safe" : "unexpected-json-structure"));
    }

    public void beginArray() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 != 3) {
            throw unexpectedTokenError("BEGIN_ARRAY");
        }
        push(1);
        this.pathIndices[this.stackSize - 1] = 0;
        this.peeked = 0;
    }

    public void beginObject() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 != 1) {
            throw unexpectedTokenError("BEGIN_OBJECT");
        }
        push(3);
        this.peeked = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.peeked = 0;
        this.stack[0] = 8;
        this.stackSize = 1;
        this.in.close();
    }

    int doPeek() throws java.io.IOException {
        int nextNonWhitespace;
        int[] iArr = this.stack;
        int i9 = this.stackSize;
        int i10 = iArr[i9 - 1];
        if (i10 == 1) {
            iArr[i9 - 1] = 2;
        } else if (i10 == 2) {
            int nextNonWhitespace2 = nextNonWhitespace(true);
            if (nextNonWhitespace2 != 44) {
                if (nextNonWhitespace2 != 59) {
                    if (nextNonWhitespace2 != 93) {
                        throw syntaxError("Unterminated array");
                    }
                    this.peeked = 4;
                    return 4;
                }
                checkLenient();
            }
        } else {
            if (i10 == 3 || i10 == 5) {
                iArr[i9 - 1] = 4;
                if (i10 == 5 && (nextNonWhitespace = nextNonWhitespace(true)) != 44) {
                    if (nextNonWhitespace != 59) {
                        if (nextNonWhitespace != 125) {
                            throw syntaxError("Unterminated object");
                        }
                        this.peeked = 2;
                        return 2;
                    }
                    checkLenient();
                }
                int nextNonWhitespace3 = nextNonWhitespace(true);
                if (nextNonWhitespace3 == 34) {
                    this.peeked = 13;
                    return 13;
                }
                if (nextNonWhitespace3 == 39) {
                    checkLenient();
                    this.peeked = 12;
                    return 12;
                }
                if (nextNonWhitespace3 == 125) {
                    if (i10 == 5) {
                        throw syntaxError("Expected name");
                    }
                    this.peeked = 2;
                    return 2;
                }
                checkLenient();
                this.pos--;
                if (!isLiteral((char) nextNonWhitespace3)) {
                    throw syntaxError("Expected name");
                }
                this.peeked = 14;
                return 14;
            }
            if (i10 == 4) {
                iArr[i9 - 1] = 5;
                int nextNonWhitespace4 = nextNonWhitespace(true);
                if (nextNonWhitespace4 != 58) {
                    if (nextNonWhitespace4 != 61) {
                        throw syntaxError("Expected ':'");
                    }
                    checkLenient();
                    if (this.pos < this.limit || fillBuffer(1)) {
                        char[] cArr = this.buffer;
                        int i11 = this.pos;
                        if (cArr[i11] == '>') {
                            this.pos = i11 + 1;
                        }
                    }
                }
            } else if (i10 == 6) {
                if (this.strictness == com.google.gson.Strictness.LENIENT) {
                    consumeNonExecutePrefix();
                }
                this.stack[this.stackSize - 1] = 7;
            } else if (i10 == 7) {
                if (nextNonWhitespace(false) == -1) {
                    this.peeked = 17;
                    return 17;
                }
                checkLenient();
                this.pos--;
            } else if (i10 == 8) {
                throw new java.lang.IllegalStateException("JsonReader is closed");
            }
        }
        int nextNonWhitespace5 = nextNonWhitespace(true);
        if (nextNonWhitespace5 == 34) {
            this.peeked = 9;
            return 9;
        }
        if (nextNonWhitespace5 == 39) {
            checkLenient();
            this.peeked = 8;
            return 8;
        }
        if (nextNonWhitespace5 != 44 && nextNonWhitespace5 != 59) {
            if (nextNonWhitespace5 == 91) {
                this.peeked = 3;
                return 3;
            }
            if (nextNonWhitespace5 != 93) {
                if (nextNonWhitespace5 == 123) {
                    this.peeked = 1;
                    return 1;
                }
                this.pos--;
                int peekKeyword = peekKeyword();
                if (peekKeyword != 0) {
                    return peekKeyword;
                }
                int peekNumber = peekNumber();
                if (peekNumber != 0) {
                    return peekNumber;
                }
                if (!isLiteral(this.buffer[this.pos])) {
                    throw syntaxError("Expected value");
                }
                checkLenient();
                this.peeked = 10;
                return 10;
            }
            if (i10 == 1) {
                this.peeked = 4;
                return 4;
            }
        }
        if (i10 != 1 && i10 != 2) {
            throw syntaxError("Unexpected value");
        }
        checkLenient();
        this.pos--;
        this.peeked = 7;
        return 7;
    }

    public void endArray() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 != 4) {
            throw unexpectedTokenError("END_ARRAY");
        }
        int i10 = this.stackSize;
        this.stackSize = i10 - 1;
        int[] iArr = this.pathIndices;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.peeked = 0;
    }

    public void endObject() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 != 2) {
            throw unexpectedTokenError("END_OBJECT");
        }
        int i10 = this.stackSize;
        int i11 = i10 - 1;
        this.stackSize = i11;
        this.pathNames[i11] = null;
        int[] iArr = this.pathIndices;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.peeked = 0;
    }

    public java.lang.String getPreviousPath() {
        return getPath(true);
    }

    public final com.google.gson.Strictness getStrictness() {
        return this.strictness;
    }

    public boolean hasNext() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        return (i9 == 2 || i9 == 4 || i9 == 17) ? false : true;
    }

    public final boolean isLenient() {
        return this.strictness == com.google.gson.Strictness.LENIENT;
    }

    java.lang.String locationString() {
        return " at line " + (this.lineNumber + 1) + " column " + ((this.pos - this.lineStart) + 1) + " path " + getPath();
    }

    public boolean nextBoolean() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i10 = this.stackSize - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (i9 != 6) {
            throw unexpectedTokenError("a boolean");
        }
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i11 = this.stackSize - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return false;
    }

    public double nextDouble() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i10 = this.stackSize - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.peekedLong;
        }
        if (i9 == 16) {
            this.peekedString = new java.lang.String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else if (i9 == 8 || i9 == 9) {
            this.peekedString = nextQuotedValue(i9 == 8 ? '\'' : '\"');
        } else if (i9 == 10) {
            this.peekedString = nextUnquotedValue();
        } else if (i9 != 11) {
            throw unexpectedTokenError("a double");
        }
        this.peeked = 11;
        double parseDouble = java.lang.Double.parseDouble(this.peekedString);
        if (this.strictness != com.google.gson.Strictness.LENIENT && (java.lang.Double.isNaN(parseDouble) || java.lang.Double.isInfinite(parseDouble))) {
            throw syntaxError("JSON forbids NaN and infinities: " + parseDouble);
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i11 = this.stackSize - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return parseDouble;
    }

    public int nextInt() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 == 15) {
            long j9 = this.peekedLong;
            int i10 = (int) j9;
            if (j9 == i10) {
                this.peeked = 0;
                int[] iArr = this.pathIndices;
                int i11 = this.stackSize - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new java.lang.NumberFormatException("Expected an int but was " + this.peekedLong + locationString());
        }
        if (i9 == 16) {
            this.peekedString = new java.lang.String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (i9 != 8 && i9 != 9 && i9 != 10) {
                throw unexpectedTokenError("an int");
            }
            if (i9 == 10) {
                this.peekedString = nextUnquotedValue();
            } else {
                this.peekedString = nextQuotedValue(i9 == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = java.lang.Integer.parseInt(this.peekedString);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i12 = this.stackSize - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return parseInt;
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        this.peeked = 11;
        double parseDouble = java.lang.Double.parseDouble(this.peekedString);
        int i13 = (int) parseDouble;
        if (i13 != parseDouble) {
            throw new java.lang.NumberFormatException("Expected an int but was " + this.peekedString + locationString());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr3 = this.pathIndices;
        int i14 = this.stackSize - 1;
        iArr3[i14] = iArr3[i14] + 1;
        return i13;
    }

    public long nextLong() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i10 = this.stackSize - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.peekedLong;
        }
        if (i9 == 16) {
            this.peekedString = new java.lang.String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (i9 != 8 && i9 != 9 && i9 != 10) {
                throw unexpectedTokenError("a long");
            }
            if (i9 == 10) {
                this.peekedString = nextUnquotedValue();
            } else {
                this.peekedString = nextQuotedValue(i9 == 8 ? '\'' : '\"');
            }
            try {
                long parseLong = java.lang.Long.parseLong(this.peekedString);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i11 = this.stackSize - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return parseLong;
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        this.peeked = 11;
        double parseDouble = java.lang.Double.parseDouble(this.peekedString);
        long j9 = (long) parseDouble;
        if (j9 != parseDouble) {
            throw new java.lang.NumberFormatException("Expected a long but was " + this.peekedString + locationString());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr3 = this.pathIndices;
        int i12 = this.stackSize - 1;
        iArr3[i12] = iArr3[i12] + 1;
        return j9;
    }

    public java.lang.String nextName() throws java.io.IOException {
        java.lang.String nextQuotedValue;
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 == 14) {
            nextQuotedValue = nextUnquotedValue();
        } else if (i9 == 12) {
            nextQuotedValue = nextQuotedValue('\'');
        } else {
            if (i9 != 13) {
                throw unexpectedTokenError("a name");
            }
            nextQuotedValue = nextQuotedValue('\"');
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = nextQuotedValue;
        return nextQuotedValue;
    }

    public void nextNull() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 != 7) {
            throw unexpectedTokenError("null");
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i10 = this.stackSize - 1;
        iArr[i10] = iArr[i10] + 1;
    }

    public java.lang.String nextString() throws java.io.IOException {
        java.lang.String str;
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        if (i9 == 10) {
            str = nextUnquotedValue();
        } else if (i9 == 8) {
            str = nextQuotedValue('\'');
        } else if (i9 == 9) {
            str = nextQuotedValue('\"');
        } else if (i9 == 11) {
            str = this.peekedString;
            this.peekedString = null;
        } else if (i9 == 15) {
            str = java.lang.Long.toString(this.peekedLong);
        } else {
            if (i9 != 16) {
                throw unexpectedTokenError("a string");
            }
            str = new java.lang.String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i10 = this.stackSize - 1;
        iArr[i10] = iArr[i10] + 1;
        return str;
    }

    public com.google.gson.stream.JsonToken peek() throws java.io.IOException {
        int i9 = this.peeked;
        if (i9 == 0) {
            i9 = doPeek();
        }
        switch (i9) {
            case 1:
                return com.google.gson.stream.JsonToken.BEGIN_OBJECT;
            case 2:
                return com.google.gson.stream.JsonToken.END_OBJECT;
            case 3:
                return com.google.gson.stream.JsonToken.BEGIN_ARRAY;
            case 4:
                return com.google.gson.stream.JsonToken.END_ARRAY;
            case 5:
            case 6:
                return com.google.gson.stream.JsonToken.BOOLEAN;
            case 7:
                return com.google.gson.stream.JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return com.google.gson.stream.JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return com.google.gson.stream.JsonToken.NAME;
            case 15:
            case 16:
                return com.google.gson.stream.JsonToken.NUMBER;
            case 17:
                return com.google.gson.stream.JsonToken.END_DOCUMENT;
            default:
                throw new java.lang.AssertionError();
        }
    }

    @java.lang.Deprecated
    public final void setLenient(boolean z9) {
        setStrictness(z9 ? com.google.gson.Strictness.LENIENT : com.google.gson.Strictness.LEGACY_STRICT);
    }

    public final void setStrictness(com.google.gson.Strictness strictness) {
        j$.util.Objects.requireNonNull(strictness);
        this.strictness = strictness;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void skipValue() throws java.io.IOException {
        int i9 = 0;
        do {
            int i10 = this.peeked;
            if (i10 == 0) {
                i10 = doPeek();
            }
            switch (i10) {
                case 1:
                    push(3);
                    i9++;
                    this.peeked = 0;
                    break;
                case 2:
                    if (i9 == 0) {
                        this.pathNames[this.stackSize - 1] = null;
                    }
                    this.stackSize--;
                    i9--;
                    this.peeked = 0;
                    break;
                case 3:
                    push(1);
                    i9++;
                    this.peeked = 0;
                    break;
                case 4:
                    this.stackSize--;
                    i9--;
                    this.peeked = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.peeked = 0;
                    break;
                case 8:
                    skipQuotedValue('\'');
                    this.peeked = 0;
                    break;
                case 9:
                    skipQuotedValue('\"');
                    this.peeked = 0;
                    break;
                case 10:
                    skipUnquotedValue();
                    this.peeked = 0;
                    break;
                case 12:
                    skipQuotedValue('\'');
                    if (i9 == 0) {
                        this.pathNames[this.stackSize - 1] = "<skipped>";
                    }
                    this.peeked = 0;
                    break;
                case 13:
                    skipQuotedValue('\"');
                    if (i9 == 0) {
                        this.pathNames[this.stackSize - 1] = "<skipped>";
                    }
                    this.peeked = 0;
                    break;
                case 14:
                    skipUnquotedValue();
                    if (i9 == 0) {
                        this.pathNames[this.stackSize - 1] = "<skipped>";
                    }
                    this.peeked = 0;
                    break;
                case 16:
                    this.pos += this.peekedNumberLength;
                    this.peeked = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i9 > 0);
        int[] iArr = this.pathIndices;
        int i11 = this.stackSize - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    public java.lang.String toString() {
        return getClass().getSimpleName() + locationString();
    }

    public java.lang.String getPath() {
        return getPath(false);
    }
}
