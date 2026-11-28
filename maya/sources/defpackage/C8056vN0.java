package defpackage;

/* renamed from: vN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8056vN0 {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final long f;
    public final AbstractC4716i03 g;
    public final long h;

    public C8056vN0(boolean z, boolean z2, int i, int i2, String str, long j, AbstractC4716i03 abstractC4716i03, long j2) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
        this.e = str;
        this.f = j;
        this.g = abstractC4716i03;
        this.h = j2;
    }

    public static C8056vN0 a(C8056vN0 c8056vN0, boolean z, boolean z2, int i, int i2, String str, long j, AbstractC4716i03 abstractC4716i03, long j2, int i3) {
        boolean z3 = (i3 & 1) != 0 ? c8056vN0.a : z;
        boolean z4 = (i3 & 2) != 0 ? c8056vN0.b : z2;
        int i4 = (i3 & 4) != 0 ? c8056vN0.c : i;
        int i5 = (i3 & 8) != 0 ? c8056vN0.d : i2;
        String str2 = (i3 & 16) != 0 ? c8056vN0.e : str;
        long j3 = (i3 & 32) != 0 ? c8056vN0.f : j;
        AbstractC4716i03 abstractC4716i032 = (i3 & 64) != 0 ? c8056vN0.g : abstractC4716i03;
        long j4 = (i3 & 128) != 0 ? c8056vN0.h : j2;
        c8056vN0.getClass();
        return new C8056vN0(z3, z4, i4, i5, str2, j3, abstractC4716i032, j4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8056vN0)) {
            return false;
        }
        C8056vN0 c8056vN0 = (C8056vN0) obj;
        return this.a == c8056vN0.a && this.b == c8056vN0.b && this.c == c8056vN0.c && this.d == c8056vN0.d && TX2.b(this.e, c8056vN0.e) && this.f == c8056vN0.f && TX2.b(this.g, c8056vN0.g) && this.h == c8056vN0.h;
    }

    public final int hashCode() {
        int b = YK1.b(this.f, AbstractC2628Zg2.i(IB0.d(this.d, IB0.d(this.c, AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31), this.e, 31), 31);
        AbstractC4716i03 abstractC4716i03 = this.g;
        return Long.hashCode(this.h) + ((b + (abstractC4716i03 == null ? 0 : abstractC4716i03.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ui(rolling=");
        sb.append(this.a);
        sb.append(", sending=");
        sb.append(this.b);
        sb.append(", roll=");
        sb.append(this.c);
        sb.append(", rollSeq=");
        sb.append(this.d);
        sb.append(", rollRoom=");
        sb.append(this.e);
        sb.append(", diceId=");
        sb.append(this.f);
        sb.append(", error=");
        sb.append(this.g);
        sb.append(", errorAt=");
        return AbstractC5894mj.h(this.h, ")", sb);
    }
}
