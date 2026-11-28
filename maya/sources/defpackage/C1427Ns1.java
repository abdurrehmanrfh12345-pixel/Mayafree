package defpackage;

/* renamed from: Ns1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1427Ns1 {
    public final int a;
    public final String b;
    public final int c;

    public C1427Ns1(int i, String str, int i2) {
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1427Ns1)) {
            return false;
        }
        C1427Ns1 c1427Ns1 = (C1427Ns1) obj;
        return this.a == c1427Ns1.a && TX2.b(this.b, c1427Ns1.b) && this.c == c1427Ns1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingRoll(seq=");
        sb.append(this.a);
        sb.append(", seat=");
        sb.append(this.b);
        sb.append(", value=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
