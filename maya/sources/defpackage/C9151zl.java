package defpackage;

/* renamed from: zl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9151zl {
    public final C7222s20 a;
    public final int b;
    public final int c;

    public C9151zl(C7222s20 c7222s20, int i, int i2) {
        this.a = c7222s20;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9151zl)) {
            return false;
        }
        C9151zl c9151zl = (C9151zl) obj;
        return this.a.equals(c9151zl.a) && this.b == c9151zl.b && this.c == c9151zl.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{edge=");
        sb.append(this.a);
        sb.append(", inputFormat=");
        sb.append(this.b);
        sb.append(", outputFormat=");
        return AbstractC5894mj.m(sb, this.c, "}");
    }
}
