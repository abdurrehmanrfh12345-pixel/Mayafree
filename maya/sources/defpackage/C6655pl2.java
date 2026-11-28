package defpackage;

/* renamed from: pl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6655pl2 {
    public static final C6655pl2 d = new C6655pl2(0, 0, null, null, 0, null, 0, 0, null, 16777215);
    public final C7494t72 a;
    public final C2351Wp1 b;
    public final C1235Lw1 c;

    public C6655pl2(C7494t72 c7494t72, C2351Wp1 c2351Wp1, C1235Lw1 c1235Lw1) {
        this.a = c7494t72;
        this.b = c2351Wp1;
        this.c = c1235Lw1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [c10] */
    public static C6655pl2 a(C6655pl2 c6655pl2, long j, long j2, C3370ce0 c3370ce0, C2510Yd0 c2510Yd0, AbstractC0223Cd0 abstractC0223Cd0, String str, long j3, C2500Ya2 c2500Ya2, int i, long j4, C1235Lw1 c1235Lw1, LI0 li0, int i2) {
        long j5;
        long j6;
        InterfaceC0981Jk2 c6548pL;
        long a = (i2 & 1) != 0 ? c6655pl2.a.a.a() : j;
        long j7 = (i2 & 2) != 0 ? c6655pl2.a.b : j2;
        C3370ce0 c3370ce02 = (i2 & 4) != 0 ? c6655pl2.a.c : c3370ce0;
        C2510Yd0 c2510Yd02 = (i2 & 8) != 0 ? c6655pl2.a.d : c2510Yd0;
        C7494t72 c7494t72 = c6655pl2.a;
        C2614Zd0 c2614Zd0 = c7494t72.e;
        AbstractC0223Cd0 abstractC0223Cd02 = (i2 & 32) != 0 ? c7494t72.f : abstractC0223Cd0;
        String str2 = (i2 & 64) != 0 ? c7494t72.g : str;
        long j8 = (i2 & 128) != 0 ? c7494t72.h : j3;
        C8663xo c8663xo = c7494t72.i;
        C1085Kk2 c1085Kk2 = c7494t72.j;
        C8298wL0 c8298wL0 = c7494t72.k;
        String str3 = str2;
        long j9 = j8;
        long j10 = c7494t72.l;
        C2224Vj2 c2224Vj2 = c7494t72.m;
        C4601hY1 c4601hY1 = c7494t72.n;
        C2500Ya2 c2500Ya22 = (i2 & 16384) != 0 ? c7494t72.p : c2500Ya2;
        int i3 = (32768 & i2) != 0 ? c6655pl2.b.a : i;
        C2351Wp1 c2351Wp1 = c6655pl2.b;
        int i4 = c2351Wp1.b;
        if ((i2 & 131072) != 0) {
            j5 = j10;
            j6 = c2351Wp1.c;
        } else {
            j5 = j10;
            j6 = j4;
        }
        C1189Lk2 c1189Lk2 = c2351Wp1.d;
        C1235Lw1 c1235Lw12 = (524288 & i2) != 0 ? c6655pl2.c : c1235Lw1;
        LI0 li02 = (i2 & 1048576) != 0 ? c2351Wp1.f : li0;
        int i5 = c2351Wp1.g;
        LI0 li03 = li02;
        int i6 = c2351Wp1.h;
        C3901el2 c3901el2 = c2351Wp1.i;
        if (ZK.c(a, c7494t72.a.a())) {
            c6548pL = c7494t72.a;
        } else {
            c6548pL = a != 16 ? new C6548pL(a) : C0877Ik2.a;
        }
        return new C6655pl2(new C7494t72(c6548pL, j7, c3370ce02, c2510Yd02, c2614Zd0, abstractC0223Cd02, str3, j9, c8663xo, c1085Kk2, c8298wL0, j5, c2224Vj2, c4601hY1, c1235Lw12 != null ? c1235Lw12.a : null, c2500Ya22), new C2351Wp1(i3, i4, j6, c1189Lk2, c1235Lw12 != null ? c1235Lw12.b : null, li03, i5, i6, c3901el2), c1235Lw12);
    }

    public static C6655pl2 e(C6655pl2 c6655pl2, long j, long j2, C3370ce0 c3370ce0, C2510Yd0 c2510Yd0, AbstractC0223Cd0 abstractC0223Cd0, long j3, C2224Vj2 c2224Vj2, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? C7404sl2.c : j2;
        C3370ce0 c3370ce02 = (i2 & 4) != 0 ? null : c3370ce0;
        C2510Yd0 c2510Yd02 = (i2 & 8) != 0 ? null : c2510Yd0;
        AbstractC0223Cd0 abstractC0223Cd02 = (i2 & 32) != 0 ? null : abstractC0223Cd0;
        long j6 = (i2 & 128) != 0 ? C7404sl2.c : j3;
        long j7 = ZK.h;
        C2224Vj2 c2224Vj22 = (i2 & 4096) != 0 ? null : c2224Vj2;
        int i3 = (32768 & i2) != 0 ? Integer.MIN_VALUE : i;
        long j8 = (i2 & 131072) != 0 ? C7404sl2.c : j4;
        C7494t72 a = AbstractC7744u72.a(c6655pl2.a, j, null, Float.NaN, j5, c3370ce02, c2510Yd02, null, abstractC0223Cd02, null, j6, null, null, null, j7, c2224Vj22, null, null, null);
        C2351Wp1 a2 = AbstractC2455Xp1.a(c6655pl2.b, i3, Integer.MIN_VALUE, j8, null, null, null, 0, Integer.MIN_VALUE, null);
        return (c6655pl2.a == a && c6655pl2.b == a2) ? c6655pl2 : new C6655pl2(a, a2);
    }

    public final long b() {
        return this.a.a.a();
    }

    public final boolean c(C6655pl2 c6655pl2) {
        if (this != c6655pl2) {
            if (!TX2.b(this.b, c6655pl2.b) || !this.a.a(c6655pl2.a)) {
                return false;
            }
        }
        return true;
    }

    public final C6655pl2 d(C6655pl2 c6655pl2) {
        return (c6655pl2 == null || c6655pl2.equals(d)) ? this : new C6655pl2(this.a.c(c6655pl2.a), this.b.a(c6655pl2.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6655pl2)) {
            return false;
        }
        C6655pl2 c6655pl2 = (C6655pl2) obj;
        return TX2.b(this.a, c6655pl2.a) && TX2.b(this.b, c6655pl2.b) && TX2.b(this.c, c6655pl2.c);
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        C1235Lw1 c1235Lw1 = this.c;
        return hashCode + (c1235Lw1 != null ? c1235Lw1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) ZK.i(b()));
        sb.append(", brush=");
        C7494t72 c7494t72 = this.a;
        sb.append(c7494t72.a.b());
        sb.append(", alpha=");
        sb.append(c7494t72.a.c());
        sb.append(", fontSize=");
        sb.append((Object) C7404sl2.d(c7494t72.b));
        sb.append(", fontWeight=");
        sb.append(c7494t72.c);
        sb.append(", fontStyle=");
        sb.append(c7494t72.d);
        sb.append(", fontSynthesis=");
        sb.append(c7494t72.e);
        sb.append(", fontFamily=");
        sb.append(c7494t72.f);
        sb.append(", fontFeatureSettings=");
        sb.append(c7494t72.g);
        sb.append(", letterSpacing=");
        sb.append((Object) C7404sl2.d(c7494t72.h));
        sb.append(", baselineShift=");
        sb.append(c7494t72.i);
        sb.append(", textGeometricTransform=");
        sb.append(c7494t72.j);
        sb.append(", localeList=");
        sb.append(c7494t72.k);
        sb.append(", background=");
        AbstractC1815Rl1.j(c7494t72.l, ", textDecoration=", sb);
        sb.append(c7494t72.m);
        sb.append(", shadow=");
        sb.append(c7494t72.n);
        sb.append(", drawStyle=");
        sb.append(c7494t72.p);
        sb.append(", textAlign=");
        C2351Wp1 c2351Wp1 = this.b;
        sb.append((Object) C1496Oj2.c(c2351Wp1.a));
        sb.append(", textDirection=");
        sb.append((Object) C2536Yj2.b(c2351Wp1.b));
        sb.append(", lineHeight=");
        sb.append((Object) C7404sl2.d(c2351Wp1.c));
        sb.append(", textIndent=");
        sb.append(c2351Wp1.d);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(c2351Wp1.f);
        sb.append(", lineBreak=");
        sb.append((Object) II0.a(c2351Wp1.g));
        sb.append(", hyphens=");
        sb.append((Object) C8180vs0.b(c2351Wp1.h));
        sb.append(", textMotion=");
        sb.append(c2351Wp1.i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6655pl2(C7494t72 c7494t72, C2351Wp1 c2351Wp1) {
        this(c7494t72, c2351Wp1, (r0 == null && r1 == null) ? null : new C1235Lw1(r0, r1));
        C0716Gw1 c0716Gw1 = c7494t72.o;
        C0196Bw1 c0196Bw1 = c2351Wp1.e;
    }

    public C6655pl2(long j, long j2, C3370ce0 c3370ce0, AbstractC0223Cd0 abstractC0223Cd0, long j3, C4601hY1 c4601hY1, int i, long j4, LI0 li0, int i2) {
        this(new C7494t72((i2 & 1) != 0 ? ZK.h : j, (i2 & 2) != 0 ? C7404sl2.c : j2, (i2 & 4) != 0 ? null : c3370ce0, (C2510Yd0) null, (C2614Zd0) null, (i2 & 32) != 0 ? null : abstractC0223Cd0, (String) null, (i2 & 128) != 0 ? C7404sl2.c : j3, (C8663xo) null, (C1085Kk2) null, (C8298wL0) null, ZK.h, (C2224Vj2) null, (i2 & 8192) != 0 ? null : c4601hY1, (C0716Gw1) null, (AbstractC3213c10) null), new C2351Wp1((32768 & i2) != 0 ? Integer.MIN_VALUE : i, Integer.MIN_VALUE, (131072 & i2) != 0 ? C7404sl2.c : j4, null, null, (i2 & 1048576) != 0 ? null : li0, 0, Integer.MIN_VALUE, null), null);
    }
}
