package defpackage;

/* renamed from: Oi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1490Oi0 extends DS2 {
    public final C3390cj0 a;
    public final int b;
    public final int c;

    public C1490Oi0(C3390cj0 c3390cj0, int i, int i2) {
        this.a = c3390cj0;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1490Oi0)) {
            return false;
        }
        C1490Oi0 c1490Oi0 = (C1490Oi0) obj;
        return TX2.b(this.a, c1490Oi0.a) && this.b == c1490Oi0.b && this.c == c1490Oi0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(state=");
        sb.append(this.a);
        sb.append(", files=");
        sb.append(this.b);
        sb.append(", skipped=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
