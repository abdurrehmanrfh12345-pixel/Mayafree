package defpackage;

/* renamed from: ob0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6363ob0 {
    public final C7013rC1 a;
    public final double b;

    public C6363ob0(C7013rC1 c7013rC1, double d) {
        this.a = c7013rC1;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6363ob0)) {
            return false;
        }
        C6363ob0 c6363ob0 = (C6363ob0) obj;
        return TX2.b(this.a, c6363ob0.a) && Double.compare(this.b, c6363ob0.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FiredAlert(alert=" + this.a + ", price=" + this.b + ")";
    }
}
