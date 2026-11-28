package defpackage;

/* loaded from: classes.dex */
public final class F70 implements G70 {
    public final A70 a;
    public final H70 b;

    public F70(A70 a70, H70 h70) {
        this.a = a70;
        this.b = h70;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F70)) {
            return false;
        }
        F70 f70 = (F70) obj;
        return TX2.b(this.a, f70.a) && TX2.b(this.b, f70.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Take(face=" + this.a + ", pose=" + this.b + ")";
    }
}
