package defpackage;

/* renamed from: iE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4772iE1 {
    public final C1854Rv0 a;
    public final int b;
    public final String c;

    public C4772iE1(int i, C1854Rv0 c1854Rv0, String str) {
        this.a = c1854Rv0;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4772iE1)) {
            return false;
        }
        C4772iE1 c4772iE1 = (C4772iE1) obj;
        return TX2.b(this.a, c4772iE1.a) && this.b == c4772iE1.b && TX2.b(this.c, c4772iE1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuickAction(icon=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", command=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
