package defpackage;

/* renamed from: Lw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1235Lw1 {
    public final C0716Gw1 a;
    public final C0196Bw1 b;

    public C1235Lw1(C0716Gw1 c0716Gw1, C0196Bw1 c0196Bw1) {
        this.a = c0716Gw1;
        this.b = c0196Bw1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1235Lw1)) {
            return false;
        }
        C1235Lw1 c1235Lw1 = (C1235Lw1) obj;
        return TX2.b(this.b, c1235Lw1.b) && TX2.b(this.a, c1235Lw1.a);
    }

    public final int hashCode() {
        C0716Gw1 c0716Gw1 = this.a;
        int hashCode = (c0716Gw1 != null ? c0716Gw1.hashCode() : 0) * 31;
        C0196Bw1 c0196Bw1 = this.b;
        return hashCode + (c0196Bw1 != null ? c0196Bw1.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ')';
    }
}
