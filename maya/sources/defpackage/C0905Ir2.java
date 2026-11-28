package defpackage;

/* renamed from: Ir2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0905Ir2 {
    public final String a;
    public final int b;
    public final boolean c;

    public C0905Ir2(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0905Ir2)) {
            return false;
        }
        C0905Ir2 c0905Ir2 = (C0905Ir2) obj;
        return TX2.b(this.a, c0905Ir2.a) && this.b == c0905Ir2.b && this.c == c0905Ir2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Latest(name=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", mandatory=");
        return YK1.c(sb, this.c, ")");
    }
}
