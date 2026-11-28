package defpackage;

/* renamed from: Yi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2530Yi0 extends JS2 {
    public final String b;
    public final String c;
    public final int d;

    public C2530Yi0(String str, int i, String str2) {
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2530Yi0)) {
            return false;
        }
        C2530Yi0 c2530Yi0 = (C2530Yi0) obj;
        return TX2.b(this.b, c2530Yi0.b) && TX2.b(this.c, c2530Yi0.c) && this.d == c2530Yi0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC2628Zg2.i(this.b.hashCode() * 31, this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Updated(from=");
        sb.append(this.b);
        sb.append(", to=");
        sb.append(this.c);
        sb.append(", files=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
