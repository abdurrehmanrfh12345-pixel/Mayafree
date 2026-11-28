package defpackage;

/* loaded from: classes.dex */
public final class W12 implements X12 {
    public final C8970z12 a;
    public final C8720y12 b;

    public W12(C8970z12 c8970z12, C8720y12 c8720y12) {
        this.a = c8970z12;
        this.b = c8720y12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W12)) {
            return false;
        }
        W12 w12 = (W12) obj;
        return TX2.b(this.a, w12.a) && TX2.b(this.b, w12.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "One(device=" + this.a + ", channel=" + this.b + ")";
    }
}
