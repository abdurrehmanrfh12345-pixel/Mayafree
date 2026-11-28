package defpackage;

import java.math.BigDecimal;

/* renamed from: mE0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5771mE0 extends Number {
    public final String N;

    public C5771mE0(String str) {
        this.N = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.N);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5771mE0)) {
            return false;
        }
        Object obj2 = ((C5771mE0) obj).N;
        String str = this.N;
        return str == obj2 || str.equals(obj2);
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.N);
    }

    public final int hashCode() {
        return this.N.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.N;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.N;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return new BigDecimal(str).longValue();
        }
    }

    public final String toString() {
        return this.N;
    }
}
