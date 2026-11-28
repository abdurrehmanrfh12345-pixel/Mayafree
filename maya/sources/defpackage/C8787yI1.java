package defpackage;

/* renamed from: yI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8787yI1 extends AI1 {
    public final String a;
    public final String b;
    public final String c;

    public C8787yI1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8787yI1)) {
            return false;
        }
        C8787yI1 c8787yI1 = (C8787yI1) obj;
        return TX2.b(this.a, c8787yI1.a) && TX2.b(this.b, c8787yI1.b) && TX2.b(this.c, c8787yI1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TierRequired(tier=");
        sb.append(this.a);
        sb.append(", need=");
        sb.append(this.b);
        sb.append(", moreUrl=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
