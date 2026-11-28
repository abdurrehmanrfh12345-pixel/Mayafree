package defpackage;

/* renamed from: vE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8019vE {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final AbstractC9106zZ2 e;
    public final long f;

    public C8019vE(boolean z, boolean z2, int i, int i2, AbstractC9106zZ2 abstractC9106zZ2, long j) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
        this.e = abstractC9106zZ2;
        this.f = j;
    }

    public static C8019vE a(C8019vE c8019vE, boolean z, boolean z2, int i, int i2, AbstractC9106zZ2 abstractC9106zZ2, long j, int i3) {
        boolean z3 = (i3 & 1) != 0 ? c8019vE.a : z;
        boolean z4 = (i3 & 2) != 0 ? c8019vE.b : z2;
        int i4 = (i3 & 4) != 0 ? c8019vE.c : i;
        int i5 = (i3 & 8) != 0 ? c8019vE.d : i2;
        AbstractC9106zZ2 abstractC9106zZ22 = (i3 & 16) != 0 ? c8019vE.e : abstractC9106zZ2;
        long j2 = (i3 & 32) != 0 ? c8019vE.f : j;
        c8019vE.getClass();
        return new C8019vE(z3, z4, i4, i5, abstractC9106zZ22, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8019vE)) {
            return false;
        }
        C8019vE c8019vE = (C8019vE) obj;
        return this.a == c8019vE.a && this.b == c8019vE.b && this.c == c8019vE.c && this.d == c8019vE.d && TX2.b(this.e, c8019vE.e) && this.f == c8019vE.f;
    }

    public final int hashCode() {
        int d = IB0.d(this.d, IB0.d(this.c, AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31);
        AbstractC9106zZ2 abstractC9106zZ2 = this.e;
        return Long.hashCode(this.f) + ((d + (abstractC9106zZ2 == null ? 0 : abstractC9106zZ2.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ui(sending=");
        sb.append(this.a);
        sb.append(", thinking=");
        sb.append(this.b);
        sb.append(", suggestion=");
        sb.append(this.c);
        sb.append(", suggestionAt=");
        sb.append(this.d);
        sb.append(", error=");
        sb.append(this.e);
        sb.append(", errorAt=");
        return AbstractC5894mj.h(this.f, ")", sb);
    }
}
