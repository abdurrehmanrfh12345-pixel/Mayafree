package defpackage;

/* loaded from: classes.dex */
public final class OM0 {
    public final int a;
    public final int b;
    public final int c;
    public final C8060vO0 d;
    public final C5807mN0 e;

    public OM0(int i, int i2, int i3, C8060vO0 c8060vO0, C5807mN0 c5807mN0) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = c8060vO0;
        this.e = c5807mN0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OM0)) {
            return false;
        }
        OM0 om0 = (OM0) obj;
        return this.a == om0.a && this.b == om0.b && this.c == om0.c && TX2.b(this.d, om0.d) && TX2.b(this.e, om0.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "Option(token=" + this.a + ", from=" + this.b + ", to=" + this.c + ", after=" + this.d + ", played=" + this.e + ")";
    }
}
