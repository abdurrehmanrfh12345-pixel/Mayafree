package defpackage;

/* renamed from: rK1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7045rK1 {
    public final int a;
    public final C3370ce0 b;
    public final int c;
    public final C3120be0 d;
    public final int e;

    public C7045rK1(int i, C3370ce0 c3370ce0, int i2, C3120be0 c3120be0, int i3) {
        this.a = i;
        this.b = c3370ce0;
        this.c = i2;
        this.d = c3120be0;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7045rK1)) {
            return false;
        }
        C7045rK1 c7045rK1 = (C7045rK1) obj;
        if (this.a != c7045rK1.a) {
            return false;
        }
        if (!TX2.b(this.b, c7045rK1.b)) {
            return false;
        }
        if (C2510Yd0.a(this.c, c7045rK1.c) && TX2.b(this.d, c7045rK1.d)) {
            return AbstractC2819aR2.q(this.e, c7045rK1.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.d.a.hashCode() + IB0.d(this.e, IB0.d(this.c, ((this.a * 31) + this.b.N) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.b + ", style=" + ((Object) C2510Yd0.b(this.c)) + ", loadingStrategy=" + ((Object) AbstractC2819aR2.s(this.e)) + ')';
    }
}
