package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: rH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7032rH0 {
    public C2432Xj2 a;
    public final C5276kF1 b;
    public final I62 c;
    public final C6510pB1 d;
    public C1708Qk2 e;
    public final C3419cq1 f;
    public final C3419cq1 g;
    public GD0 h;
    public final C3419cq1 i;
    public C9119zd j;
    public final C3419cq1 k;
    public final C3419cq1 l;
    public final C3419cq1 m;
    public final C3419cq1 n;
    public final C3419cq1 o;
    public boolean p;
    public final C3419cq1 q;
    public final C5263kC0 r;
    public InterfaceC0543Ff0 s;
    public final US t;
    public final US u;
    public final C8861yb v;
    public long w;
    public final C3419cq1 x;
    public final C3419cq1 y;

    public C7032rH0(C2432Xj2 c2432Xj2, C5276kF1 c5276kF1, I62 i62) {
        this.a = c2432Xj2;
        this.b = c5276kF1;
        this.c = i62;
        C6510pB1 c6510pB1 = new C6510pB1(6);
        C9119zd c9119zd = AbstractC0014Ad.a;
        long j = C4904il2.b;
        C0669Gk2 c0669Gk2 = new C0669Gk2(c9119zd, j, (C4904il2) null);
        c6510pB1.O = c0669Gk2;
        c6510pB1.P = new C20(c9119zd, c0669Gk2.b);
        this.d = c6510pB1;
        Boolean bool = Boolean.FALSE;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.f = AbstractC6217o03.g(bool, c7562tO2);
        this.g = AbstractC6217o03.g(new LZ(0), c7562tO2);
        this.i = AbstractC6217o03.g(null, c7562tO2);
        this.k = AbstractC6217o03.g(EnumC2438Xl0.N, c7562tO2);
        this.l = AbstractC6217o03.g(bool, c7562tO2);
        this.m = AbstractC6217o03.g(bool, c7562tO2);
        this.n = AbstractC6217o03.g(bool, c7562tO2);
        this.o = AbstractC6217o03.g(bool, c7562tO2);
        this.p = true;
        this.q = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
        this.r = new C5263kC0(i62);
        this.s = YG0.Q;
        this.t = new US(this, 5);
        this.u = new US(this, 4);
        this.v = OS2.a();
        this.w = ZK.h;
        this.x = AbstractC6217o03.g(new C4904il2(j), c7562tO2);
        this.y = AbstractC6217o03.g(new C4904il2(j), c7562tO2);
    }

    public final EnumC2438Xl0 a() {
        return (EnumC2438Xl0) this.k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final GD0 c() {
        GD0 gd0 = this.h;
        if (gd0 == null || !gd0.I()) {
            return null;
        }
        return gd0;
    }

    public final C2436Xk2 d() {
        return (C2436Xk2) this.i.getValue();
    }

    public final boolean e() {
        return (C4904il2.b(((C4904il2) this.x.getValue()).a) && C4904il2.b(((C4904il2) this.y.getValue()).a)) ? false : true;
    }

    public final void f(long j) {
        this.y.setValue(new C4904il2(j));
    }

    public final void g(long j) {
        this.x.setValue(new C4904il2(j));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (r1.h != r18) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(C9119zd c9119zd, C9119zd c9119zd2, C6655pl2 c6655pl2, boolean z, PW pw, InterfaceC0119Bd0 interfaceC0119Bd0, InterfaceC0543Ff0 interfaceC0543Ff0, C5513lC0 c5513lC0, InterfaceC0843Ic0 interfaceC0843Ic0, long j) {
        this.s = interfaceC0543Ff0;
        this.w = j;
        C5263kC0 c5263kC0 = this.r;
        c5263kC0.b = c5513lC0;
        c5263kC0.c = interfaceC0843Ic0;
        this.j = c9119zd;
        C2432Xj2 c2432Xj2 = this.a;
        H30 h30 = H30.N;
        if (TX2.b(c2432Xj2.a, c9119zd2) && TX2.b(c2432Xj2.b, c6655pl2)) {
            if (c2432Xj2.e == z && EO2.a(c2432Xj2.f, 1) && c2432Xj2.c == Integer.MAX_VALUE && c2432Xj2.d == 1) {
                if (TX2.b(c2432Xj2.g, pw) && TX2.b(c2432Xj2.i, h30)) {
                }
                c2432Xj2 = new C2432Xj2(c9119zd2, c6655pl2, Reader.READ_DONE, 1, z, 1, pw, interfaceC0119Bd0, h30);
                if (this.a != c2432Xj2) {
                    this.p = true;
                }
                this.a = c2432Xj2;
            }
            c2432Xj2 = new C2432Xj2(c9119zd2, c6655pl2, Reader.READ_DONE, 1, z, 1, pw, interfaceC0119Bd0, h30);
            if (this.a != c2432Xj2) {
            }
            this.a = c2432Xj2;
        }
        c2432Xj2 = new C2432Xj2(c9119zd2, c6655pl2, Reader.READ_DONE, 1, z, 1, pw, interfaceC0119Bd0, h30);
        if (this.a != c2432Xj2) {
        }
        this.a = c2432Xj2;
    }
}
