package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: t72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7494t72 {
    public final InterfaceC0981Jk2 a;
    public final long b;
    public final C3370ce0 c;
    public final C2510Yd0 d;
    public final C2614Zd0 e;
    public final AbstractC0223Cd0 f;
    public final String g;
    public final long h;
    public final C8663xo i;
    public final C1085Kk2 j;
    public final C8298wL0 k;
    public final long l;
    public final C2224Vj2 m;
    public final C4601hY1 n;
    public final C0716Gw1 o;
    public final AbstractC3213c10 p;

    public C7494t72(long j, long j2, C3370ce0 c3370ce0, C2510Yd0 c2510Yd0, C2614Zd0 c2614Zd0, AbstractC0223Cd0 abstractC0223Cd0, String str, long j3, C8663xo c8663xo, C1085Kk2 c1085Kk2, C8298wL0 c8298wL0, long j4, C2224Vj2 c2224Vj2, C4601hY1 c4601hY1, C0716Gw1 c0716Gw1, AbstractC3213c10 abstractC3213c10) {
        this(j != 16 ? new C6548pL(j) : C0877Ik2.a, j2, c3370ce0, c2510Yd0, c2614Zd0, abstractC0223Cd0, str, j3, c8663xo, c1085Kk2, c8298wL0, j4, c2224Vj2, c4601hY1, c0716Gw1, abstractC3213c10);
    }

    public final boolean a(C7494t72 c7494t72) {
        if (this == c7494t72) {
            return true;
        }
        return C7404sl2.a(this.b, c7494t72.b) && TX2.b(this.c, c7494t72.c) && TX2.b(this.d, c7494t72.d) && TX2.b(this.e, c7494t72.e) && TX2.b(this.f, c7494t72.f) && TX2.b(this.g, c7494t72.g) && C7404sl2.a(this.h, c7494t72.h) && TX2.b(this.i, c7494t72.i) && TX2.b(this.j, c7494t72.j) && TX2.b(this.k, c7494t72.k) && ZK.c(this.l, c7494t72.l) && TX2.b(this.o, c7494t72.o);
    }

    public final boolean b(C7494t72 c7494t72) {
        return TX2.b(this.a, c7494t72.a) && TX2.b(this.m, c7494t72.m) && TX2.b(this.n, c7494t72.n) && TX2.b(this.p, c7494t72.p);
    }

    public final C7494t72 c(C7494t72 c7494t72) {
        if (c7494t72 == null) {
            return this;
        }
        InterfaceC0981Jk2 interfaceC0981Jk2 = c7494t72.a;
        return AbstractC7744u72.a(this, interfaceC0981Jk2.a(), interfaceC0981Jk2.b(), interfaceC0981Jk2.c(), c7494t72.b, c7494t72.c, c7494t72.d, c7494t72.e, c7494t72.f, c7494t72.g, c7494t72.h, c7494t72.i, c7494t72.j, c7494t72.k, c7494t72.l, c7494t72.m, c7494t72.n, c7494t72.o, c7494t72.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7494t72)) {
            return false;
        }
        C7494t72 c7494t72 = (C7494t72) obj;
        return a(c7494t72) && b(c7494t72);
    }

    public final int hashCode() {
        InterfaceC0981Jk2 interfaceC0981Jk2 = this.a;
        long a = interfaceC0981Jk2.a();
        int i = ZK.i;
        int hashCode = Long.hashCode(a) * 31;
        AbstractC1321Ms b = interfaceC0981Jk2.b();
        int hashCode2 = (Float.hashCode(interfaceC0981Jk2.c()) + ((hashCode + (b != null ? b.hashCode() : 0)) * 31)) * 31;
        C7654tl2[] c7654tl2Arr = C7404sl2.b;
        int b2 = YK1.b(this.b, hashCode2, 31);
        C3370ce0 c3370ce0 = this.c;
        int i2 = (b2 + (c3370ce0 != null ? c3370ce0.N : 0)) * 31;
        C2510Yd0 c2510Yd0 = this.d;
        int hashCode3 = (i2 + (c2510Yd0 != null ? Integer.hashCode(c2510Yd0.a) : 0)) * 31;
        C2614Zd0 c2614Zd0 = this.e;
        int hashCode4 = (hashCode3 + (c2614Zd0 != null ? Integer.hashCode(c2614Zd0.a) : 0)) * 31;
        AbstractC0223Cd0 abstractC0223Cd0 = this.f;
        int hashCode5 = (hashCode4 + (abstractC0223Cd0 != null ? abstractC0223Cd0.hashCode() : 0)) * 31;
        String str = this.g;
        int b3 = YK1.b(this.h, (hashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        C8663xo c8663xo = this.i;
        int hashCode6 = (b3 + (c8663xo != null ? Float.hashCode(c8663xo.a) : 0)) * 31;
        C1085Kk2 c1085Kk2 = this.j;
        int hashCode7 = (hashCode6 + (c1085Kk2 != null ? c1085Kk2.hashCode() : 0)) * 31;
        C8298wL0 c8298wL0 = this.k;
        int b4 = YK1.b(this.l, (hashCode7 + (c8298wL0 != null ? c8298wL0.N.hashCode() : 0)) * 31, 31);
        C2224Vj2 c2224Vj2 = this.m;
        int i3 = (b4 + (c2224Vj2 != null ? c2224Vj2.a : 0)) * 31;
        C4601hY1 c4601hY1 = this.n;
        int hashCode8 = (i3 + (c4601hY1 != null ? c4601hY1.hashCode() : 0)) * 31;
        C0716Gw1 c0716Gw1 = this.o;
        int hashCode9 = (hashCode8 + (c0716Gw1 != null ? c0716Gw1.hashCode() : 0)) * 31;
        AbstractC3213c10 abstractC3213c10 = this.p;
        return hashCode9 + (abstractC3213c10 != null ? abstractC3213c10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        InterfaceC0981Jk2 interfaceC0981Jk2 = this.a;
        sb.append((Object) ZK.i(interfaceC0981Jk2.a()));
        sb.append(", brush=");
        sb.append(interfaceC0981Jk2.b());
        sb.append(", alpha=");
        sb.append(interfaceC0981Jk2.c());
        sb.append(", fontSize=");
        sb.append((Object) C7404sl2.d(this.b));
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.g);
        sb.append(", letterSpacing=");
        sb.append((Object) C7404sl2.d(this.h));
        sb.append(", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        AbstractC1815Rl1.j(this.l, ", textDecoration=", sb);
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(')');
        return sb.toString();
    }

    public C7494t72(InterfaceC0981Jk2 interfaceC0981Jk2, long j, C3370ce0 c3370ce0, C2510Yd0 c2510Yd0, C2614Zd0 c2614Zd0, AbstractC0223Cd0 abstractC0223Cd0, String str, long j2, C8663xo c8663xo, C1085Kk2 c1085Kk2, C8298wL0 c8298wL0, long j3, C2224Vj2 c2224Vj2, C4601hY1 c4601hY1, C0716Gw1 c0716Gw1, AbstractC3213c10 abstractC3213c10) {
        this.a = interfaceC0981Jk2;
        this.b = j;
        this.c = c3370ce0;
        this.d = c2510Yd0;
        this.e = c2614Zd0;
        this.f = abstractC0223Cd0;
        this.g = str;
        this.h = j2;
        this.i = c8663xo;
        this.j = c1085Kk2;
        this.k = c8298wL0;
        this.l = j3;
        this.m = c2224Vj2;
        this.n = c4601hY1;
        this.o = c0716Gw1;
        this.p = abstractC3213c10;
    }

    public C7494t72(long j, long j2, C3370ce0 c3370ce0, C2510Yd0 c2510Yd0, C2614Zd0 c2614Zd0, AbstractC0223Cd0 abstractC0223Cd0, String str, long j3, C8663xo c8663xo, C1085Kk2 c1085Kk2, C8298wL0 c8298wL0, long j4, C2224Vj2 c2224Vj2, C4601hY1 c4601hY1, int i) {
        this((i & 1) != 0 ? ZK.h : j, (i & 2) != 0 ? C7404sl2.c : j2, (i & 4) != 0 ? null : c3370ce0, (i & 8) != 0 ? null : c2510Yd0, (i & 16) != 0 ? null : c2614Zd0, (i & 32) != 0 ? null : abstractC0223Cd0, (i & 64) != 0 ? null : str, (i & 128) != 0 ? C7404sl2.c : j3, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : c8663xo, (i & 512) != 0 ? null : c1085Kk2, (i & 1024) != 0 ? null : c8298wL0, (i & 2048) != 0 ? ZK.h : j4, (i & 4096) != 0 ? null : c2224Vj2, (i & 8192) != 0 ? null : c4601hY1, (C0716Gw1) null, (AbstractC3213c10) null);
    }
}
