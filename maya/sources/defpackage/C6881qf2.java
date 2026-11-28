package defpackage;

import java.util.Locale;

/* renamed from: qf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6881qf2 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public C6881qf2(int i, int i2, String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.US);
        this.g = AbstractC1564Pa2.x(upperCase, "INT", false) ? 3 : (AbstractC1564Pa2.x(upperCase, "CHAR", false) || AbstractC1564Pa2.x(upperCase, "CLOB", false) || AbstractC1564Pa2.x(upperCase, "TEXT", false)) ? 2 : AbstractC1564Pa2.x(upperCase, "BLOB", false) ? 5 : (AbstractC1564Pa2.x(upperCase, "REAL", false) || AbstractC1564Pa2.x(upperCase, "FLOA", false) || AbstractC1564Pa2.x(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6881qf2)) {
            return false;
        }
        C6881qf2 c6881qf2 = (C6881qf2) obj;
        if (this.d != c6881qf2.d) {
            return false;
        }
        if (!TX2.b(this.a, c6881qf2.a) || this.c != c6881qf2.c) {
            return false;
        }
        int i = c6881qf2.f;
        String str = c6881qf2.e;
        String str2 = this.e;
        int i2 = this.f;
        if (i2 == 1 && i == 2 && str2 != null && !AbstractC5042jJ2.b(str2, str)) {
            return false;
        }
        if (i2 != 2 || i != 1 || str == null || AbstractC5042jJ2.b(str, str2)) {
            return (i2 == 0 || i2 != i || (str2 == null ? str == null : AbstractC5042jJ2.b(str2, str))) && this.g == c6881qf2.g;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.a);
        sb.append("', type='");
        sb.append(this.b);
        sb.append("', affinity='");
        sb.append(this.g);
        sb.append("', notNull=");
        sb.append(this.c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.d);
        sb.append(", defaultValue='");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        return AbstractC6454oy.g(sb, str, "'}");
    }
}
