package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum ToNumberPolicy implements com.google.gson.ToNumberStrategy {
    DOUBLE { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.google.gson.ToNumberStrategy
        public java.lang.Double readNumber(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
            return java.lang.Double.valueOf(jsonReader.nextDouble());
        }
    },
    LAZILY_PARSED_NUMBER { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.google.gson.ToNumberStrategy
        public java.lang.Number readNumber(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
            return new com.google.gson.internal.LazilyParsedNumber(jsonReader.nextString());
        }
    },
    LONG_OR_DOUBLE { // from class: com.google.gson.ToNumberPolicy.3
        private java.lang.Number parseAsDouble(java.lang.String str, com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
            try {
                java.lang.Double valueOf = java.lang.Double.valueOf(str);
                if (!valueOf.isInfinite()) {
                    if (valueOf.isNaN()) {
                    }
                    return valueOf;
                }
                if (!jsonReader.isLenient()) {
                    throw new com.google.gson.stream.MalformedJsonException("JSON forbids NaN and infinities: " + valueOf + "; at path " + jsonReader.getPreviousPath());
                }
                return valueOf;
            } catch (java.lang.NumberFormatException e9) {
                throw new com.google.gson.JsonParseException("Cannot parse " + str + "; at path " + jsonReader.getPreviousPath(), e9);
            }
        }

        @Override // com.google.gson.ToNumberStrategy
        public java.lang.Number readNumber(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException, com.google.gson.JsonParseException {
            java.lang.String nextString = jsonReader.nextString();
            if (nextString.indexOf(46) >= 0) {
                return parseAsDouble(nextString, jsonReader);
            }
            try {
                return java.lang.Long.valueOf(java.lang.Long.parseLong(nextString));
            } catch (java.lang.NumberFormatException unused) {
                return parseAsDouble(nextString, jsonReader);
            }
        }
    },
    BIG_DECIMAL { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.google.gson.ToNumberStrategy
        public java.math.BigDecimal readNumber(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
            java.lang.String nextString = jsonReader.nextString();
            try {
                return com.google.gson.internal.NumberLimits.parseBigDecimal(nextString);
            } catch (java.lang.NumberFormatException e9) {
                throw new com.google.gson.JsonParseException("Cannot parse " + nextString + "; at path " + jsonReader.getPreviousPath(), e9);
            }
        }
    }
}
