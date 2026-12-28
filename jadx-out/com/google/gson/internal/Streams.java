package com.google.gson.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Streams {
    private Streams() {
        throw new java.lang.UnsupportedOperationException();
    }

    public static com.google.gson.JsonElement parse(com.google.gson.stream.JsonReader jsonReader) throws com.google.gson.JsonParseException {
        boolean z9;
        try {
            try {
                jsonReader.peek();
                z9 = false;
            } catch (java.io.EOFException e9) {
                e = e9;
                z9 = true;
            }
            try {
                return com.google.gson.internal.bind.TypeAdapters.JSON_ELEMENT.read2(jsonReader);
            } catch (java.io.EOFException e10) {
                e = e10;
                if (z9) {
                    return com.google.gson.JsonNull.INSTANCE;
                }
                throw new com.google.gson.JsonSyntaxException(e);
            }
        } catch (com.google.gson.stream.MalformedJsonException e11) {
            throw new com.google.gson.JsonSyntaxException(e11);
        } catch (java.io.IOException e12) {
            throw new com.google.gson.JsonIOException(e12);
        } catch (java.lang.NumberFormatException e13) {
            throw new com.google.gson.JsonSyntaxException(e13);
        }
    }

    public static void write(com.google.gson.JsonElement jsonElement, com.google.gson.stream.JsonWriter jsonWriter) throws java.io.IOException {
        com.google.gson.internal.bind.TypeAdapters.JSON_ELEMENT.write(jsonWriter, jsonElement);
    }

    public static java.io.Writer writerForAppendable(java.lang.Appendable appendable) {
        return appendable instanceof java.io.Writer ? (java.io.Writer) appendable : new com.google.gson.internal.Streams.AppendableWriter(appendable);
    }

    private static final class AppendableWriter extends java.io.Writer implements java.lang.AutoCloseable {
        private final java.lang.Appendable appendable;
        private final com.google.gson.internal.Streams.AppendableWriter.CurrentWrite currentWrite = new com.google.gson.internal.Streams.AppendableWriter.CurrentWrite();

        private static class CurrentWrite implements java.lang.CharSequence {
            private java.lang.String cachedString;
            private char[] chars;

            private CurrentWrite() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i9) {
                return this.chars[i9];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.chars.length;
            }

            void setChars(char[] cArr) {
                this.chars = cArr;
                this.cachedString = null;
            }

            @Override // java.lang.CharSequence
            public java.lang.CharSequence subSequence(int i9, int i10) {
                return new java.lang.String(this.chars, i9, i10 - i9);
            }

            @Override // java.lang.CharSequence
            public java.lang.String toString() {
                if (this.cachedString == null) {
                    this.cachedString = new java.lang.String(this.chars);
                }
                return this.cachedString;
            }
        }

        AppendableWriter(java.lang.Appendable appendable) {
            this.appendable = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i9, int i10) throws java.io.IOException {
            this.currentWrite.setChars(cArr);
            this.appendable.append(this.currentWrite, i9, i10 + i9);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public java.io.Writer append(java.lang.CharSequence charSequence) throws java.io.IOException {
            this.appendable.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i9) throws java.io.IOException {
            this.appendable.append((char) i9);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public java.io.Writer append(java.lang.CharSequence charSequence, int i9, int i10) throws java.io.IOException {
            this.appendable.append(charSequence, i9, i10);
            return this;
        }

        @Override // java.io.Writer
        public void write(java.lang.String str, int i9, int i10) throws java.io.IOException {
            j$.util.Objects.requireNonNull(str);
            this.appendable.append(str, i9, i10 + i9);
        }
    }
}
