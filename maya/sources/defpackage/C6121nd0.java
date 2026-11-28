package defpackage;

/* renamed from: nd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6121nd0 {
    public final C4369gd0 a;
    public final String b;
    public final String c;
    public final String d;

    public C6121nd0(C4369gd0 c4369gd0, String str, String str2, String str3) {
        this.a = c4369gd0;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6121nd0)) {
            return false;
        }
        C6121nd0 c6121nd0 = (C6121nd0) obj;
        return TX2.b(this.a, c6121nd0.a) && TX2.b(this.b, c6121nd0.b) && TX2.b(this.c, c6121nd0.c) && TX2.b(this.d, c6121nd0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(folder=");
        sb.append(this.a);
        sb.append(", personId=");
        sb.append(this.b);
        sb.append(", personName=");
        sb.append(this.c);
        sb.append(", album=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
