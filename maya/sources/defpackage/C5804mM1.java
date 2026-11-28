package defpackage;

/* renamed from: mM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5804mM1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        int i = AbstractC4579hT.b;
        SX2.a(0.0f, 0.0f, 0.0f, 0.0f, AbstractC4579hT.a);
    }

    public C5804mM1(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5804mM1)) {
            return false;
        }
        C5804mM1 c5804mM1 = (C5804mM1) obj;
        return Float.compare(this.a, c5804mM1.a) == 0 && Float.compare(this.b, c5804mM1.b) == 0 && Float.compare(this.c, c5804mM1.c) == 0 && Float.compare(this.d, c5804mM1.d) == 0 && AbstractC4579hT.a(this.e, c5804mM1.e) && AbstractC4579hT.a(this.f, c5804mM1.f) && AbstractC4579hT.a(this.g, c5804mM1.g) && AbstractC4579hT.a(this.h, c5804mM1.h);
    }

    public final int hashCode() {
        int g = AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        int i = AbstractC4579hT.b;
        return Long.hashCode(this.h) + YK1.b(this.g, YK1.b(this.f, YK1.b(this.e, g, 31), 31), 31);
    }

    public final String toString() {
        String str = AbstractC8078vS2.e(this.a) + ", " + AbstractC8078vS2.e(this.b) + ", " + AbstractC8078vS2.e(this.c) + ", " + AbstractC8078vS2.e(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean a = AbstractC4579hT.a(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (!a || !AbstractC4579hT.a(j2, j3) || !AbstractC4579hT.a(j3, j4)) {
            StringBuilder g = AbstractC8232w42.g("RoundRect(rect=", str, ", topLeft=");
            g.append((Object) AbstractC4579hT.d(j));
            g.append(", topRight=");
            g.append((Object) AbstractC4579hT.d(j2));
            g.append(", bottomRight=");
            g.append((Object) AbstractC4579hT.d(j3));
            g.append(", bottomLeft=");
            g.append((Object) AbstractC4579hT.d(j4));
            g.append(')');
            return g.toString();
        }
        if (AbstractC4579hT.b(j) == AbstractC4579hT.c(j)) {
            StringBuilder g2 = AbstractC8232w42.g("RoundRect(rect=", str, ", radius=");
            g2.append(AbstractC8078vS2.e(AbstractC4579hT.b(j)));
            g2.append(')');
            return g2.toString();
        }
        StringBuilder g3 = AbstractC8232w42.g("RoundRect(rect=", str, ", x=");
        g3.append(AbstractC8078vS2.e(AbstractC4579hT.b(j)));
        g3.append(", y=");
        g3.append(AbstractC8078vS2.e(AbstractC4579hT.c(j)));
        g3.append(')');
        return g3.toString();
    }
}
