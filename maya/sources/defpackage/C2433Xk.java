package defpackage;

/* renamed from: Xk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2433Xk {
    public final C7222s20 a;
    public final C7222s20 b;
    public final int c;
    public final int d;

    public C2433Xk(C7222s20 c7222s20, C7222s20 c7222s202, int i, int i2) {
        this.a = c7222s20;
        this.b = c7222s202;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2433Xk)) {
            return false;
        }
        C2433Xk c2433Xk = (C2433Xk) obj;
        return this.a.equals(c2433Xk.a) && this.b.equals(c2433Xk.b) && this.c == c2433Xk.c && this.d == c2433Xk.d;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Out{imageEdge=");
        sb.append(this.a);
        sb.append(", requestEdge=");
        sb.append(this.b);
        sb.append(", inputFormat=");
        sb.append(this.c);
        sb.append(", outputFormat=");
        return AbstractC5894mj.m(sb, this.d, "}");
    }
}
