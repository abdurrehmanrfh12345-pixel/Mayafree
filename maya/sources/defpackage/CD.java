package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class CD {
    public final boolean a;
    public final boolean b;
    public final int[] c;
    public final int d;
    public final int e;
    public final int f;
    public final List g;
    public final int h;
    public final int i;
    public final boolean j;
    public final List k;
    public final boolean l;
    public final int m;
    public final C8765yD n;
    public final C9015zD o;
    public final C5770mE p;
    public final List q;
    public final AbstractC8856yZ2 r;
    public final AD s;
    public final long t;
    public final long u;

    public CD(boolean z, boolean z2, int[] iArr, int i, int i2, int i3, List list, int i4, int i5, boolean z3, List list2, boolean z4, int i6, C8765yD c8765yD, C9015zD c9015zD, C5770mE c5770mE, List list3, AbstractC8856yZ2 abstractC8856yZ2, AD ad, long j, long j2) {
        this.a = z;
        this.b = z2;
        this.c = iArr;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.h = i4;
        this.i = i5;
        this.j = z3;
        this.k = list2;
        this.l = z4;
        this.m = i6;
        this.n = c8765yD;
        this.o = c9015zD;
        this.p = c5770mE;
        this.q = list3;
        this.r = abstractC8856yZ2;
        this.s = ad;
        this.t = j;
        this.u = j2;
    }

    public static CD a(CD cd, AbstractC8856yZ2 abstractC8856yZ2, long j) {
        boolean z = cd.a;
        boolean z2 = cd.b;
        int[] iArr = cd.c;
        int i = cd.d;
        int i2 = cd.e;
        int i3 = cd.f;
        List list = cd.g;
        int i4 = cd.h;
        int i5 = cd.i;
        boolean z3 = cd.j;
        List list2 = cd.k;
        boolean z4 = cd.l;
        int i6 = cd.m;
        C8765yD c8765yD = cd.n;
        C9015zD c9015zD = cd.o;
        C5770mE c5770mE = cd.p;
        List list3 = cd.q;
        AD ad = cd.s;
        long j2 = cd.t;
        cd.getClass();
        return new CD(z, z2, iArr, i, i2, i3, list, i4, i5, z3, list2, z4, i6, c8765yD, c9015zD, c5770mE, list3, abstractC8856yZ2, ad, j2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CD)) {
            return false;
        }
        CD cd = (CD) obj;
        return this.a == cd.a && this.b == cd.b && TX2.b(this.c, cd.c) && this.d == cd.d && this.e == cd.e && this.f == cd.f && TX2.b(this.g, cd.g) && this.h == cd.h && this.i == cd.i && this.j == cd.j && TX2.b(this.k, cd.k) && this.l == cd.l && this.m == cd.m && TX2.b(this.n, cd.n) && TX2.b(this.o, cd.o) && TX2.b(this.p, cd.p) && TX2.b(this.q, cd.q) && TX2.b(this.r, cd.r) && TX2.b(this.s, cd.s) && this.t == cd.t && this.u == cd.u;
    }

    public final int hashCode() {
        int d = IB0.d(this.m, AbstractC2628Zg2.h(AbstractC8232w42.d(this.k, AbstractC2628Zg2.h(IB0.d(this.i, AbstractC3637di0.i(this.h, AbstractC8232w42.d(this.g, IB0.d(this.f, IB0.d(this.e, IB0.d(this.d, (Arrays.hashCode(this.c) + AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31), 31), 31), 31), 31), 31), 31, this.j), 31), 31, this.l), 31);
        C8765yD c8765yD = this.n;
        int hashCode = (d + (c8765yD == null ? 0 : c8765yD.hashCode())) * 31;
        C9015zD c9015zD = this.o;
        int hashCode2 = (this.r.hashCode() + AbstractC8232w42.d(this.q, (this.p.hashCode() + ((hashCode + (c9015zD == null ? 0 : c9015zD.hashCode())) * 31)) * 31, 31)) * 31;
        AD ad = this.s;
        return Long.hashCode(this.u) + YK1.b(this.t, (hashCode2 + (ad != null ? ad.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.c);
        StringBuilder sb = new StringBuilder("Snapshot(loaded=");
        sb.append(this.a);
        sb.append(", hasGame=");
        sb.append(this.b);
        sb.append(", board=");
        sb.append(arrays);
        sb.append(", sideToMove=");
        sb.append(this.d);
        sb.append(", userColour=");
        sb.append(this.e);
        sb.append(", herElo=");
        sb.append(this.f);
        sb.append(", moves=");
        sb.append(this.g);
        sb.append(", status=");
        sb.append(AbstractC3830eU.q(this.h));
        sb.append(", winner=");
        sb.append(this.i);
        sb.append(", inCheck=");
        sb.append(this.j);
        sb.append(", legal=");
        sb.append(this.k);
        sb.append(", thinking=");
        sb.append(this.l);
        sb.append(", hint=");
        sb.append(this.m);
        sb.append(", coachNote=");
        sb.append(this.n);
        sb.append(", ended=");
        sb.append(this.o);
        sb.append(", profile=");
        sb.append(this.p);
        sb.append(", history=");
        sb.append(this.q);
        sb.append(", analysis=");
        sb.append(this.r);
        sb.append(", lesson=");
        sb.append(this.s);
        sb.append(", lessonOpenedAt=");
        sb.append(this.t);
        sb.append(", version=");
        return AbstractC5894mj.h(this.u, ")", sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ CD(boolean z, C9015zD c9015zD, C5770mE c5770mE, List list, AbstractC8856yZ2 abstractC8856yZ2, AD ad, long j, long j2, int i) {
        this(r3, false, r5, 0, 0, 200, r13, 1, -1, false, r13, false, 0, null, (i & 16384) != 0 ? null : c9015zD, (32768 & i) != 0 ? new C5770mE() : c5770mE, (65536 & i) != 0 ? r13 : list, (131072 & i) != 0 ? C8265wD.a : abstractC8856yZ2, (262144 & i) != 0 ? null : ad, (524288 & i) != 0 ? 0L : j, (i & 1048576) != 0 ? 0L : j2);
        boolean z2 = (i & 1) != 0 ? false : z;
        int[] iArr = new int[64];
        H30 h30 = H30.N;
    }
}
