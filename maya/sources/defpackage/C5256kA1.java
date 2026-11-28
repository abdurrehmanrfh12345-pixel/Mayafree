package defpackage;

/* renamed from: kA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5256kA1 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;

    public C5256kA1(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5256kA1)) {
            return false;
        }
        C5256kA1 c5256kA1 = (C5256kA1) obj;
        return this.a == c5256kA1.a && TX2.b(this.b, c5256kA1.b) && TX2.b(this.c, c5256kA1.c) && this.d == c5256kA1.d && this.e == c5256kA1.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + IB0.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Played(move=");
        sb.append(this.a);
        sb.append(", san=");
        sb.append(this.b);
        sb.append(", uci=");
        sb.append(this.c);
        sb.append(", captured=");
        sb.append(this.d);
        sb.append(", mover=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
