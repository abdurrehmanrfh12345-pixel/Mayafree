package com.google.crypto.tink.internal;

import defpackage.AA0;
import defpackage.AbstractC1105Kp2;
import defpackage.AbstractC5894mj;
import defpackage.AbstractC8504xA0;
import defpackage.C7254sA0;
import defpackage.C9004zA0;
import defpackage.CA0;
import defpackage.DA0;
import defpackage.EA0;
import defpackage.KA0;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
public final class JsonParser {
    private static final JsonElementTypeAdapter JSON_ELEMENT = new JsonElementTypeAdapter(null);

    /* renamed from: com.google.crypto.tink.internal.JsonParser$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[EA0.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[5] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[6] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[7] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[8] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class JsonElementTypeAdapter extends AbstractC1105Kp2 {
        private static final int RECURSION_LIMIT = 100;

        private JsonElementTypeAdapter() {
        }

        private AbstractC8504xA0 readTerminal(DA0 da0, EA0 ea0) {
            int ordinal = ea0.ordinal();
            if (ordinal == 5) {
                String g0 = da0.g0();
                if (JsonParser.isValidString(g0)) {
                    return new CA0(g0);
                }
                throw new IOException("illegal characters in string");
            }
            if (ordinal == 6) {
                return new CA0(new LazilyParsedNumber(da0.g0()));
            }
            if (ordinal == 7) {
                return new CA0(Boolean.valueOf(da0.P()));
            }
            if (ordinal == 8) {
                da0.c0();
                return C9004zA0.N;
            }
            throw new IllegalStateException("Unexpected token: " + ea0);
        }

        @Nullable
        private AbstractC8504xA0 tryBeginNesting(DA0 da0, EA0 ea0) {
            int ordinal = ea0.ordinal();
            if (ordinal == 0) {
                da0.c();
                return new C7254sA0();
            }
            if (ordinal != 2) {
                return null;
            }
            da0.d();
            return new AA0();
        }

        public /* synthetic */ JsonElementTypeAdapter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // defpackage.AbstractC1105Kp2
        public AbstractC8504xA0 read(DA0 da0) {
            String str;
            EA0 s0 = da0.s0();
            AbstractC8504xA0 tryBeginNesting = tryBeginNesting(da0, s0);
            if (tryBeginNesting == null) {
                return readTerminal(da0, s0);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (da0.G()) {
                    if (tryBeginNesting instanceof AA0) {
                        str = da0.V();
                        if (!JsonParser.isValidString(str)) {
                            throw new IOException("illegal characters in string");
                        }
                    } else {
                        str = null;
                    }
                    EA0 s02 = da0.s0();
                    AbstractC8504xA0 tryBeginNesting2 = tryBeginNesting(da0, s02);
                    boolean z = tryBeginNesting2 != null;
                    if (tryBeginNesting2 == null) {
                        tryBeginNesting2 = readTerminal(da0, s02);
                    }
                    if (tryBeginNesting instanceof C7254sA0) {
                        ((C7254sA0) tryBeginNesting).m(tryBeginNesting2);
                    } else {
                        AA0 aa0 = (AA0) tryBeginNesting;
                        if (!aa0.N.containsKey(str)) {
                            aa0.m(str, tryBeginNesting2);
                        } else {
                            throw new IOException(AbstractC5894mj.s("duplicate key: ", str));
                        }
                    }
                    if (z) {
                        arrayDeque.addLast(tryBeginNesting);
                        if (arrayDeque.size() > RECURSION_LIMIT) {
                            throw new IOException("too many recursions");
                        }
                        tryBeginNesting = tryBeginNesting2;
                    } else {
                        continue;
                    }
                } else {
                    if (tryBeginNesting instanceof C7254sA0) {
                        da0.w();
                    } else {
                        da0.y();
                    }
                    if (arrayDeque.isEmpty()) {
                        return tryBeginNesting;
                    }
                    tryBeginNesting = (AbstractC8504xA0) arrayDeque.removeLast();
                }
            }
        }

        @Override // defpackage.AbstractC1105Kp2
        public void write(KA0 ka0, AbstractC8504xA0 abstractC8504xA0) {
            throw new UnsupportedOperationException("write is not supported");
        }
    }

    /* loaded from: classes2.dex */
    public static final class LazilyParsedNumber extends Number {
        private final String value;

        public LazilyParsedNumber(String str) {
            this.value = str;
        }

        private void readObject(ObjectInputStream objectInputStream) {
            throw new NotSerializableException("serialization is not supported");
        }

        private Object writeReplace() {
            throw new NotSerializableException("serialization is not supported");
        }

        @Override // java.lang.Number
        public double doubleValue() {
            return Double.parseDouble(this.value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LazilyParsedNumber) {
                return this.value.equals(((LazilyParsedNumber) obj).value);
            }
            return false;
        }

        @Override // java.lang.Number
        public float floatValue() {
            return Float.parseFloat(this.value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @Override // java.lang.Number
        public int intValue() {
            try {
                try {
                    return Integer.parseInt(this.value);
                } catch (NumberFormatException unused) {
                    return (int) Long.parseLong(this.value);
                }
            } catch (NumberFormatException unused2) {
                return new BigDecimal(this.value).intValue();
            }
        }

        @Override // java.lang.Number
        public long longValue() {
            try {
                return Long.parseLong(this.value);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.value).longValue();
            }
        }

        public String toString() {
            return this.value;
        }
    }

    private JsonParser() {
    }

    public static long getParsedNumberAsLongOrThrow(AbstractC8504xA0 abstractC8504xA0) {
        if (abstractC8504xA0.k() instanceof LazilyParsedNumber) {
            return Long.parseLong(abstractC8504xA0.k().toString());
        }
        throw new IllegalArgumentException("does not contain a parsed number.");
    }

    public static boolean isValidString(String str) {
        int length = str.length();
        int i = 0;
        while (i != length) {
            char charAt = str.charAt(i);
            int i2 = i + 1;
            if (!Character.isSurrogate(charAt)) {
                i = i2;
            } else {
                if (Character.isLowSurrogate(charAt) || i2 == length || !Character.isLowSurrogate(str.charAt(i2))) {
                    return false;
                }
                i += 2;
            }
        }
        return true;
    }

    public static AbstractC8504xA0 parse(String str) {
        try {
            DA0 da0 = new DA0(new StringReader(str));
            da0.O = false;
            return JSON_ELEMENT.read(da0);
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }
}
