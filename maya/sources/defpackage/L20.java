package defpackage;

import java.time.format.DateTimeFormatter;

/* loaded from: classes.dex */
public final class L20 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;

    public L20(int i, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = str5;
    }

    public final String a() {
        String str = this.c;
        if (!AbstractC2396Xa2.p(str)) {
            return str;
        }
        String str2 = this.a;
        return AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(str2, '@', str2).replace('.', ' ')).toString();
    }

    public final boolean b() {
        DateTimeFormatter dateTimeFormatter = V91.a;
        return V91.d(this.a) && (AbstractC2396Xa2.p(this.b) ^ true) && (AbstractC2396Xa2.p(c()) ^ true);
    }

    public final String c() {
        String str = this.d;
        if (!AbstractC2396Xa2.p(str)) {
            return str;
        }
        K20 d = AbstractC5313kO2.d(this.a);
        String str2 = d != null ? d.a : null;
        return str2 == null ? "" : str2;
    }

    public final int d() {
        int i = this.e;
        if (i > 0) {
            return i;
        }
        K20 d = AbstractC5313kO2.d(this.a);
        if (d != null) {
            return d.b;
        }
        return 465;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L20)) {
            return false;
        }
        L20 l20 = (L20) obj;
        return TX2.b(this.a, l20.a) && TX2.b(this.b, l20.b) && TX2.b(this.c, l20.c) && TX2.b(this.d, l20.d) && this.e == l20.e && TX2.b(this.f, l20.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + IB0.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmailAccount(address=");
        sb.append(this.a);
        sb.append(", password=");
        sb.append(this.b);
        sb.append(", senderName=");
        sb.append(this.c);
        sb.append(", host=");
        sb.append(this.d);
        sb.append(", port=");
        sb.append(this.e);
        sb.append(", signature=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
