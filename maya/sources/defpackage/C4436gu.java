package defpackage;

/* renamed from: gu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4436gu {
    public final C2228Vk2 a;

    public C4436gu(C2228Vk2 c2228Vk2) {
        this.a = c2228Vk2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4436gu)) {
            return false;
        }
        C2228Vk2 c2228Vk2 = this.a;
        C4436gu c4436gu = (C4436gu) obj;
        if (!TX2.b(c2228Vk2.a, c4436gu.a.a)) {
            return false;
        }
        if (!c2228Vk2.b.c(c4436gu.a.b)) {
            return false;
        }
        if (!TX2.b(c2228Vk2.c, c4436gu.a.c)) {
            return false;
        }
        C2228Vk2 c2228Vk22 = c4436gu.a;
        if (c2228Vk2.d != c2228Vk22.d) {
            return false;
        }
        if (c2228Vk2.e != c2228Vk22.e) {
            return false;
        }
        if (!EO2.a(c2228Vk2.f, c2228Vk22.f)) {
            return false;
        }
        if (!TX2.b(c2228Vk2.g, c4436gu.a.g)) {
            return false;
        }
        C2228Vk2 c2228Vk23 = c4436gu.a;
        if (c2228Vk2.h != c2228Vk23.h) {
            return false;
        }
        if (c2228Vk2.i != c2228Vk23.i) {
            return false;
        }
        long j = c2228Vk2.j;
        return JQ.i(j) == JQ.i(c4436gu.a.j) && JQ.h(j) == JQ.h(c4436gu.a.j);
    }

    public final int hashCode() {
        C2228Vk2 c2228Vk2 = this.a;
        int hashCode = c2228Vk2.a.hashCode() * 31;
        C6655pl2 c6655pl2 = c2228Vk2.b;
        C7494t72 c7494t72 = c6655pl2.a;
        c7494t72.getClass();
        C7654tl2[] c7654tl2Arr = C7404sl2.b;
        int hashCode2 = Long.hashCode(c7494t72.b) * 31;
        C3370ce0 c3370ce0 = c7494t72.c;
        int i = (hashCode2 + (c3370ce0 != null ? c3370ce0.N : 0)) * 31;
        C2510Yd0 c2510Yd0 = c7494t72.d;
        int hashCode3 = (i + (c2510Yd0 != null ? Integer.hashCode(c2510Yd0.a) : 0)) * 31;
        C2614Zd0 c2614Zd0 = c7494t72.e;
        int hashCode4 = (hashCode3 + (c2614Zd0 != null ? Integer.hashCode(c2614Zd0.a) : 0)) * 31;
        AbstractC0223Cd0 abstractC0223Cd0 = c7494t72.f;
        int hashCode5 = (hashCode4 + (abstractC0223Cd0 != null ? abstractC0223Cd0.hashCode() : 0)) * 31;
        String str = c7494t72.g;
        int b = YK1.b(c7494t72.h, (hashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        C8663xo c8663xo = c7494t72.i;
        int hashCode6 = (b + (c8663xo != null ? Float.hashCode(c8663xo.a) : 0)) * 31;
        C1085Kk2 c1085Kk2 = c7494t72.j;
        int hashCode7 = (hashCode6 + (c1085Kk2 != null ? c1085Kk2.hashCode() : 0)) * 31;
        C8298wL0 c8298wL0 = c7494t72.k;
        int hashCode8 = (hashCode7 + (c8298wL0 != null ? c8298wL0.N.hashCode() : 0)) * 31;
        int i2 = ZK.i;
        int b2 = YK1.b(c7494t72.l, hashCode8, 31);
        C0716Gw1 c0716Gw1 = c7494t72.o;
        int hashCode9 = (c6655pl2.b.hashCode() + ((b2 + (c0716Gw1 != null ? c0716Gw1.hashCode() : 0)) * 31)) * 31;
        C1235Lw1 c1235Lw1 = c6655pl2.c;
        int hashCode10 = (c2228Vk2.i.hashCode() + ((c2228Vk2.h.hashCode() + ((c2228Vk2.g.hashCode() + IB0.d(c2228Vk2.f, AbstractC2628Zg2.h((AbstractC8232w42.d(c2228Vk2.c, (hashCode9 + (c1235Lw1 != null ? c1235Lw1.hashCode() : 0) + hashCode) * 31, 31) + c2228Vk2.d) * 31, 31, c2228Vk2.e), 31)) * 31)) * 31)) * 31;
        long j = c2228Vk2.j;
        return Integer.hashCode(JQ.h(j)) + ((Integer.hashCode(JQ.i(j)) + hashCode10) * 31);
    }
}
