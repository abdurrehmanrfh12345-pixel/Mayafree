package defpackage;

/* renamed from: Fx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0615Fx0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C0615Fx0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0615Fx0)) {
            return false;
        }
        C0615Fx0 c0615Fx0 = (C0615Fx0) obj;
        return this.a == c0615Fx0.a && this.b == c0615Fx0.b && this.c == c0615Fx0.c && this.d == c0615Fx0.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC5894mj.l(sb, this.d, ')');
    }
}
