package defpackage;

/* loaded from: classes.dex */
public final class FI1 {
    public final String a;
    public final String b;
    public final String c;

    public FI1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FI1)) {
            return false;
        }
        FI1 fi1 = (FI1) obj;
        return TX2.b(this.a, fi1.a) && TX2.b(this.b, fi1.b) && TX2.b(this.c, fi1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Told(leftDay=");
        sb.append(this.a);
        sb.append(", upsellDay=");
        sb.append(this.b);
        sb.append(", limitDay=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
