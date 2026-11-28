package defpackage;

/* renamed from: vI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8035vI {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public C8035vI(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8035vI)) {
            return false;
        }
        C8035vI c8035vI = (C8035vI) obj;
        return TX2.b(this.a, c8035vI.a) && TX2.b(this.b, c8035vI.b) && this.c == c8035vI.c && this.d == c8035vI.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(path=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", parts=");
        sb.append(this.c);
        sb.append(", noGain=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
