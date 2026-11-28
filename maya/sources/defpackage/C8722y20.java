package defpackage;

/* renamed from: y20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8722y20 extends PN2 {
    public final String c;
    public final int d;
    public final int e;
    public final int f;

    public C8722y20(int i, int i2, int i3, String str) {
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8722y20)) {
            return false;
        }
        C8722y20 c8722y20 = (C8722y20) obj;
        return TX2.b(this.c, c8722y20.c) && this.d == c8722y20.d && this.e == c8722y20.e && this.f == c8722y20.f;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.f) + IB0.d(this.e, IB0.d(this.d, this.c.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Applied(text=");
        sb.append(this.c);
        sb.append(", hits=");
        sb.append(this.d);
        sb.append(", line=");
        sb.append(this.e);
        sb.append(", how=");
        int i = this.f;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "UNESCAPED" : "WHITESPACE" : "EXACT");
        sb.append(")");
        return sb.toString();
    }
}
