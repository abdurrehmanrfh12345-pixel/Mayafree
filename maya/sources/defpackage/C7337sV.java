package defpackage;

/* renamed from: sV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7337sV {
    public final long a;
    public final long b;
    public final String c;
    public final EnumC6804qM1 d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final boolean j;
    public final float k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final String o;
    public final String p;
    public final String q;
    public final AT r;

    public C7337sV(long j, long j2, String str, EnumC6804qM1 enumC6804qM1, float f, float f2, float f3, float f4, float f5, boolean z, float f6, int i, boolean z2, boolean z3, String str2, String str3, String str4, AT at) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = enumC6804qM1;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
        this.i = f5;
        this.j = z;
        this.k = f6;
        this.l = i;
        this.m = z2;
        this.n = z3;
        this.o = str2;
        this.p = str3;
        this.q = str4;
        this.r = at;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7337sV)) {
            return false;
        }
        C7337sV c7337sV = (C7337sV) obj;
        return this.a == c7337sV.a && this.b == c7337sV.b && TX2.b(this.c, c7337sV.c) && this.d == c7337sV.d && Float.compare(this.e, c7337sV.e) == 0 && Float.compare(this.f, c7337sV.f) == 0 && Float.compare(this.g, c7337sV.g) == 0 && Float.compare(this.h, c7337sV.h) == 0 && Float.compare(this.i, c7337sV.i) == 0 && this.j == c7337sV.j && Float.compare(this.k, c7337sV.k) == 0 && this.l == c7337sV.l && this.m == c7337sV.m && this.n == c7337sV.n && TX2.b(this.o, c7337sV.o) && TX2.b(this.p, c7337sV.p) && TX2.b(this.q, c7337sV.q) && this.r == c7337sV.r;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.h(IB0.d(this.l, AbstractC3830eU.g(this.k, AbstractC2628Zg2.h(AbstractC3830eU.g(this.i, AbstractC3830eU.g(this.h, AbstractC3830eU.g(this.g, AbstractC3830eU.g(this.f, AbstractC3830eU.g(this.e, (this.d.hashCode() + AbstractC2628Zg2.i(YK1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31)) * 31, 31), 31), 31), 31), 31), 31, this.j), 31), 31), 31, this.m), 31, this.n), this.o, 31), this.p, 31), this.q, 31);
        AT at = this.r;
        return i + (at == null ? 0 : at.hashCode());
    }

    public final String toString() {
        return "DecisionRecord(id=" + this.a + ", tsMs=" + this.b + ", regime=" + this.c + ", action=" + this.d + ", pDirect=" + this.e + ", alpha=" + this.f + ", pFinal=" + this.g + ", tauHigh=" + this.h + ", engagement=" + this.i + ", speakerIsOwner=" + this.j + ", nameScore=" + this.k + ", durationMs=" + this.l + ", hardOpen=" + this.m + ", gistInjected=" + this.n + ", scorerId=" + this.o + ", reason=" + this.p + ", snippet=" + this.q + ", correction=" + this.r + ")";
    }

    public /* synthetic */ C7337sV(long j, long j2, String str, EnumC6804qM1 enumC6804qM1, float f, float f2, float f3, float f4, float f5, boolean z, float f6, int i, boolean z2, boolean z3, String str2, String str3, String str4, int i2) {
        this(j, j2, str, enumC6804qM1, f, f2, f3, f4, f5, z, f6, i, z2, z3, str2, str3, (i2 & 65536) != 0 ? "" : str4, (AT) null);
    }
}
