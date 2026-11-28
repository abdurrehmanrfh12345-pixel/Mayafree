package defpackage;

/* loaded from: classes.dex */
public final class A82 {
    public final float a;
    public final boolean b;
    public final boolean c;

    public A82(float f, boolean z, boolean z2) {
        this.a = f;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A82)) {
            return false;
        }
        A82 a82 = (A82) obj;
        return Float.compare(this.a, a82.a) == 0 && this.b == a82.b && this.c == a82.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.h(Float.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(score=");
        sb.append(this.a);
        sb.append(", accept=");
        sb.append(this.b);
        sb.append(", block=");
        return YK1.c(sb, this.c, ")");
    }
}
