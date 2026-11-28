package defpackage;

/* renamed from: Xo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2449Xo implements O8 {
    public final float a;

    public C2449Xo(float f) {
        this.a = f;
    }

    @Override // defpackage.O8
    public final int a(int i, int i2, HD0 hd0) {
        float f = (i2 - i) / 2.0f;
        HD0 hd02 = HD0.N;
        float f2 = this.a;
        if (hd0 != hd02) {
            f2 *= -1;
        }
        return Math.round((1 + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2449Xo) && Float.compare(this.a, ((C2449Xo) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC4244g8.m(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}
