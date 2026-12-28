package com.google.gson.internal.bind;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class JsonTreeReader extends com.google.gson.stream.JsonReader {
    private int[] pathIndices;
    private java.lang.String[] pathNames;
    private java.lang.Object[] stack;
    private int stackSize;
    private static final java.io.Reader UNREADABLE_READER = new java.io.Reader() { // from class: com.google.gson.internal.bind.JsonTreeReader.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new java.lang.AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i9, int i10) {
            throw new java.lang.AssertionError();
        }
    };
    private static final java.lang.Object SENTINEL_CLOSED = new java.lang.Object();

    /* renamed from: com.google.gson.internal.bind.JsonTreeReader$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[com.google.gson.stream.JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[com.google.gson.stream.JsonToken.NAME.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.END_DOCUMENT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    public JsonTreeReader(com.google.gson.JsonElement jsonElement) {
        super(UNREADABLE_READER);
        this.stack = new java.lang.Object[32];
        this.stackSize = 0;
        this.pathNames = new java.lang.String[32];
        this.pathIndices = new int[32];
        push(jsonElement);
    }

    private void expect(com.google.gson.stream.JsonToken jsonToken) throws java.io.IOException {
        if (peek() == jsonToken) {
            return;
        }
        throw new java.lang.IllegalStateException("Expected " + jsonToken + " but was " + peek() + locationString());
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
            java.lang.Object[] objArr = this.stack;
            java.lang.Object obj = objArr[i9];
            if (obj instanceof com.google.gson.JsonArray) {
                i9++;
                if (i9 < i10 && (objArr[i9] instanceof java.util.Iterator)) {
                    int i11 = this.pathIndices[i9];
                    if (z9 && i11 > 0 && (i9 == i10 - 1 || i9 == i10 - 2)) {
                        i11--;
                    }
                    sb.append('[');
                    sb.append(i11);
                    sb.append(']');
                }
            } else if ((obj instanceof com.google.gson.JsonObject) && (i9 = i9 + 1) < i10 && (objArr[i9] instanceof java.util.Iterator)) {
                sb.append(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
                java.lang.String str = this.pathNames[i9];
                if (str != null) {
                    sb.append(str);
                }
            }
            i9++;
        }
    }

    private java.lang.String locationString() {
        return " at path " + getPath();
    }

    private java.lang.String nextName(boolean z9) throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.NAME);
        java.util.Map.Entry entry = (java.util.Map.Entry) ((java.util.Iterator) peekStack()).next();
        java.lang.String str = (java.lang.String) entry.getKey();
        this.pathNames[this.stackSize - 1] = z9 ? "<skipped>" : str;
        push(entry.getValue());
        return str;
    }

    private java.lang.Object peekStack() {
        return this.stack[this.stackSize - 1];
    }

    private java.lang.Object popStack() {
        java.lang.Object[] objArr = this.stack;
        int i9 = this.stackSize - 1;
        this.stackSize = i9;
        java.lang.Object obj = objArr[i9];
        objArr[i9] = null;
        return obj;
    }

    private void push(java.lang.Object obj) {
        int i9 = this.stackSize;
        java.lang.Object[] objArr = this.stack;
        if (i9 == objArr.length) {
            int i10 = i9 * 2;
            this.stack = java.util.Arrays.copyOf(objArr, i10);
            this.pathIndices = java.util.Arrays.copyOf(this.pathIndices, i10);
            this.pathNames = (java.lang.String[]) java.util.Arrays.copyOf(this.pathNames, i10);
        }
        java.lang.Object[] objArr2 = this.stack;
        int i11 = this.stackSize;
        this.stackSize = i11 + 1;
        objArr2[i11] = obj;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginArray() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.BEGIN_ARRAY);
        push(((com.google.gson.JsonArray) peekStack()).iterator());
        this.pathIndices[this.stackSize - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginObject() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.BEGIN_OBJECT);
        push(((com.google.gson.JsonObject) peekStack()).entrySet().iterator());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.stack = new java.lang.Object[]{SENTINEL_CLOSED};
        this.stackSize = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    public void endArray() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.END_ARRAY);
        popStack();
        popStack();
        int i9 = this.stackSize;
        if (i9 > 0) {
            int[] iArr = this.pathIndices;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public void endObject() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.END_OBJECT);
        this.pathNames[this.stackSize - 1] = null;
        popStack();
        popStack();
        int i9 = this.stackSize;
        if (i9 > 0) {
            int[] iArr = this.pathIndices;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String getPreviousPath() {
        return getPath(true);
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean hasNext() throws java.io.IOException {
        com.google.gson.stream.JsonToken peek = peek();
        return (peek == com.google.gson.stream.JsonToken.END_OBJECT || peek == com.google.gson.stream.JsonToken.END_ARRAY || peek == com.google.gson.stream.JsonToken.END_DOCUMENT) ? false : true;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean nextBoolean() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.BOOLEAN);
        boolean asBoolean = ((com.google.gson.JsonPrimitive) popStack()).getAsBoolean();
        int i9 = this.stackSize;
        if (i9 > 0) {
            int[] iArr = this.pathIndices;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return asBoolean;
    }

    @Override // com.google.gson.stream.JsonReader
    public double nextDouble() throws java.io.IOException {
        com.google.gson.stream.JsonToken peek = peek();
        com.google.gson.stream.JsonToken jsonToken = com.google.gson.stream.JsonToken.NUMBER;
        if (peek != jsonToken && peek != com.google.gson.stream.JsonToken.STRING) {
            throw new java.lang.IllegalStateException("Expected " + jsonToken + " but was " + peek + locationString());
        }
        double asDouble = ((com.google.gson.JsonPrimitive) peekStack()).getAsDouble();
        if (!isLenient() && (java.lang.Double.isNaN(asDouble) || java.lang.Double.isInfinite(asDouble))) {
            throw new com.google.gson.stream.MalformedJsonException("JSON forbids NaN and infinities: " + asDouble);
        }
        popStack();
        int i9 = this.stackSize;
        if (i9 > 0) {
            int[] iArr = this.pathIndices;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return asDouble;
    }

    @Override // com.google.gson.stream.JsonReader
    public int nextInt() throws java.io.IOException {
        com.google.gson.stream.JsonToken peek = peek();
        com.google.gson.stream.JsonToken jsonToken = com.google.gson.stream.JsonToken.NUMBER;
        if (peek != jsonToken && peek != com.google.gson.stream.JsonToken.STRING) {
            throw new java.lang.IllegalStateException("Expected " + jsonToken + " but was " + peek + locationString());
        }
        int asInt = ((com.google.gson.JsonPrimitive) peekStack()).getAsInt();
        popStack();
        int i9 = this.stackSize;
        if (i9 > 0) {
            int[] iArr = this.pathIndices;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return asInt;
    }

    com.google.gson.JsonElement nextJsonElement() throws java.io.IOException {
        com.google.gson.stream.JsonToken peek = peek();
        if (peek != com.google.gson.stream.JsonToken.NAME && peek != com.google.gson.stream.JsonToken.END_ARRAY && peek != com.google.gson.stream.JsonToken.END_OBJECT && peek != com.google.gson.stream.JsonToken.END_DOCUMENT) {
            com.google.gson.JsonElement jsonElement = (com.google.gson.JsonElement) peekStack();
            skipValue();
            return jsonElement;
        }
        throw new java.lang.IllegalStateException("Unexpected " + peek + " when reading a JsonElement.");
    }

    @Override // com.google.gson.stream.JsonReader
    public long nextLong() throws java.io.IOException {
        com.google.gson.stream.JsonToken peek = peek();
        com.google.gson.stream.JsonToken jsonToken = com.google.gson.stream.JsonToken.NUMBER;
        if (peek != jsonToken && peek != com.google.gson.stream.JsonToken.STRING) {
            throw new java.lang.IllegalStateException("Expected " + jsonToken + " but was " + peek + locationString());
        }
        long asLong = ((com.google.gson.JsonPrimitive) peekStack()).getAsLong();
        popStack();
        int i9 = this.stackSize;
        if (i9 > 0) {
            int[] iArr = this.pathIndices;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
        return asLong;
    }

    @Override // com.google.gson.stream.JsonReader
    public void nextNull() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.NULL);
        popStack();
        int i9 = this.stackSize;
        if (i9 > 0) {
            int[] iArr = this.pathIndices;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String nextString() throws java.io.IOException {
        com.google.gson.stream.JsonToken peek = peek();
        com.google.gson.stream.JsonToken jsonToken = com.google.gson.stream.JsonToken.STRING;
        if (peek == jsonToken || peek == com.google.gson.stream.JsonToken.NUMBER) {
            java.lang.String asString = ((com.google.gson.JsonPrimitive) popStack()).getAsString();
            int i9 = this.stackSize;
            if (i9 > 0) {
                int[] iArr = this.pathIndices;
                int i10 = i9 - 1;
                iArr[i10] = iArr[i10] + 1;
            }
            return asString;
        }
        throw new java.lang.IllegalStateException("Expected " + jsonToken + " but was " + peek + locationString());
    }

    @Override // com.google.gson.stream.JsonReader
    public com.google.gson.stream.JsonToken peek() throws java.io.IOException {
        if (this.stackSize == 0) {
            return com.google.gson.stream.JsonToken.END_DOCUMENT;
        }
        java.lang.Object peekStack = peekStack();
        if (peekStack instanceof java.util.Iterator) {
            boolean z9 = this.stack[this.stackSize - 2] instanceof com.google.gson.JsonObject;
            java.util.Iterator it = (java.util.Iterator) peekStack;
            if (!it.hasNext()) {
                return z9 ? com.google.gson.stream.JsonToken.END_OBJECT : com.google.gson.stream.JsonToken.END_ARRAY;
            }
            if (z9) {
                return com.google.gson.stream.JsonToken.NAME;
            }
            push(it.next());
            return peek();
        }
        if (peekStack instanceof com.google.gson.JsonObject) {
            return com.google.gson.stream.JsonToken.BEGIN_OBJECT;
        }
        if (peekStack instanceof com.google.gson.JsonArray) {
            return com.google.gson.stream.JsonToken.BEGIN_ARRAY;
        }
        if (peekStack instanceof com.google.gson.JsonPrimitive) {
            com.google.gson.JsonPrimitive jsonPrimitive = (com.google.gson.JsonPrimitive) peekStack;
            if (jsonPrimitive.isString()) {
                return com.google.gson.stream.JsonToken.STRING;
            }
            if (jsonPrimitive.isBoolean()) {
                return com.google.gson.stream.JsonToken.BOOLEAN;
            }
            if (jsonPrimitive.isNumber()) {
                return com.google.gson.stream.JsonToken.NUMBER;
            }
            throw new java.lang.AssertionError();
        }
        if (peekStack instanceof com.google.gson.JsonNull) {
            return com.google.gson.stream.JsonToken.NULL;
        }
        if (peekStack == SENTINEL_CLOSED) {
            throw new java.lang.IllegalStateException("JsonReader is closed");
        }
        throw new com.google.gson.stream.MalformedJsonException("Custom JsonElement subclass " + peekStack.getClass().getName() + " is not supported");
    }

    public void promoteNameToValue() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.NAME);
        java.util.Map.Entry entry = (java.util.Map.Entry) ((java.util.Iterator) peekStack()).next();
        push(entry.getValue());
        push(new com.google.gson.JsonPrimitive((java.lang.String) entry.getKey()));
    }

    @Override // com.google.gson.stream.JsonReader
    public void skipValue() throws java.io.IOException {
        int i9 = com.google.gson.internal.bind.JsonTreeReader.AnonymousClass2.$SwitchMap$com$google$gson$stream$JsonToken[peek().ordinal()];
        if (i9 == 1) {
            nextName(true);
            return;
        }
        if (i9 == 2) {
            endArray();
            return;
        }
        if (i9 == 3) {
            endObject();
            return;
        }
        if (i9 != 4) {
            popStack();
            int i10 = this.stackSize;
            if (i10 > 0) {
                int[] iArr = this.pathIndices;
                int i11 = i10 - 1;
                iArr[i11] = iArr[i11] + 1;
            }
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String toString() {
        return com.google.gson.internal.bind.JsonTreeReader.class.getSimpleName() + locationString();
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String nextName() throws java.io.IOException {
        return nextName(false);
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String getPath() {
        return getPath(false);
    }
}
