package defpackage;

/* renamed from: bj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3139bj {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public C3139bj(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3139bj)) {
            return false;
        }
        C3139bj c3139bj = (C3139bj) obj;
        return this.a == c3139bj.a && this.b == c3139bj.b && this.c == c3139bj.c && this.d == c3139bj.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Available(bluetooth=");
        sb.append(this.a);
        sb.append(", wired=");
        sb.append(this.b);
        sb.append(", speaker=");
        sb.append(this.c);
        sb.append(", earpiece=");
        return YK1.c(sb, this.d, ")");
    }
}
