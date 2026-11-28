package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public final class ZI1 implements InterfaceC1619Po1 {
    public final C4105fa N;
    public InterfaceC0959Jf0 O;
    public InterfaceC0439Ef0 P;
    public boolean Q;
    public boolean S;
    public boolean T;
    public C8861yb U;
    public final NX Y;
    public int Z;
    public final C3912eo1 R = new C3912eo1();
    public final CD0 V = new CD0(MF0.d0);
    public final C4205fz W = new C4205fz();
    public long X = C0269Co2.b;

    public ZI1(C4105fa c4105fa, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.N = c4105fa;
        this.O = interfaceC0959Jf0;
        this.P = interfaceC0439Ef0;
        NX xi1 = Build.VERSION.SDK_INT >= 29 ? new XI1() : new VI1(c4105fa);
        xi1.J();
        xi1.x(false);
        this.Y = xi1;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void a(TK1 tk1) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        int i = tk1.N | this.Z;
        int i2 = i & 4096;
        if (i2 != 0) {
            this.X = tk1.a0;
        }
        NX nx = this.Y;
        boolean E = nx.E();
        C3912eo1 c3912eo1 = this.R;
        boolean z = false;
        boolean z2 = E && !(c3912eo1.g ^ true);
        if ((i & 1) != 0) {
            nx.i(tk1.O);
        }
        if ((i & 2) != 0) {
            nx.l(tk1.P);
        }
        if ((i & 4) != 0) {
            nx.e(tk1.Q);
        }
        if ((i & 8) != 0) {
            nx.k(tk1.R);
        }
        if ((i & 16) != 0) {
            nx.h(tk1.S);
        }
        if ((i & 32) != 0) {
            nx.C(tk1.T);
        }
        if ((i & 64) != 0) {
            nx.z(AbstractC5216k03.j(tk1.U));
        }
        if ((i & 128) != 0) {
            nx.I(AbstractC5216k03.j(tk1.V));
        }
        if ((i & 1024) != 0) {
            nx.g(tk1.Y);
        }
        if ((i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            nx.p(tk1.W);
        }
        if ((i & 512) != 0) {
            nx.d(tk1.X);
        }
        if ((i & 2048) != 0) {
            nx.m(tk1.Z);
        }
        if (i2 != 0) {
            nx.w(C0269Co2.b(this.X) * nx.b());
            nx.B(C0269Co2.c(this.X) * nx.a());
        }
        boolean z3 = tk1.c0;
        C2366Wt0 c2366Wt0 = PO2.a;
        boolean z4 = z3 && tk1.b0 != c2366Wt0;
        if ((i & 24576) != 0) {
            nx.G(z4);
            nx.x(tk1.c0 && tk1.b0 == c2366Wt0);
        }
        if ((131072 & i) != 0) {
            nx.f();
        }
        if ((32768 & i) != 0) {
            nx.H(tk1.d0);
        }
        boolean c = this.R.c(tk1.h0, tk1.Q, z4, tk1.T, tk1.e0);
        if (c3912eo1.f) {
            nx.o(c3912eo1.b());
        }
        if (z4 && !(!c3912eo1.g)) {
            z = true;
        }
        C4105fa c4105fa = this.N;
        if (z2 == z && (!z || !c)) {
            BF2.a.a(c4105fa);
        } else if (!this.Q && !this.S) {
            c4105fa.invalidate();
            m(true);
        }
        if (!this.T && nx.L() > 0.0f && (interfaceC0439Ef0 = this.P) != null) {
            interfaceC0439Ef0.a();
        }
        if ((i & 7963) != 0) {
            this.V.c();
        }
        this.Z = tk1.N;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final long b(long j, boolean z) {
        NX nx = this.Y;
        CD0 cd0 = this.V;
        if (!z) {
            return C4329gT0.b(j, cd0.b(nx));
        }
        float[] a = cd0.a(nx);
        if (a != null) {
            return C4329gT0.b(j, a);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void c(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float b = C0269Co2.b(this.X) * i;
        NX nx = this.Y;
        nx.w(b);
        nx.B(C0269Co2.c(this.X) * i2);
        if (nx.y(nx.v(), nx.u(), nx.v() + i, nx.u() + i2)) {
            nx.o(this.R.b());
            if (!this.Q && !this.S) {
                this.N.invalidate();
                m(true);
            }
            this.V.c();
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void d(float[] fArr) {
        C4329gT0.g(fArr, this.V.b(this.Y));
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void e(C0536Fd1 c0536Fd1, boolean z) {
        NX nx = this.Y;
        CD0 cd0 = this.V;
        if (!z) {
            C4329gT0.c(cd0.b(nx), c0536Fd1);
            return;
        }
        float[] a = cd0.a(nx);
        if (a != null) {
            C4329gT0.c(a, c0536Fd1);
            return;
        }
        c0536Fd1.b = 0.0f;
        c0536Fd1.c = 0.0f;
        c0536Fd1.d = 0.0f;
        c0536Fd1.e = 0.0f;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void f(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        m(false);
        this.S = false;
        this.T = false;
        int i = C0269Co2.c;
        this.X = C0269Co2.b;
        this.O = interfaceC0959Jf0;
        this.P = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void g(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0) {
        Canvas canvas = I9.a;
        Canvas canvas2 = ((H9) interfaceC2489Xy).a;
        boolean isHardwareAccelerated = canvas2.isHardwareAccelerated();
        NX nx = this.Y;
        if (isHardwareAccelerated) {
            k();
            boolean z = nx.L() > 0.0f;
            this.T = z;
            if (z) {
                interfaceC2489Xy.u();
            }
            nx.t(canvas2);
            if (this.T) {
                interfaceC2489Xy.q();
                return;
            }
            return;
        }
        float v = nx.v();
        float u = nx.u();
        float D = nx.D();
        float r = nx.r();
        if (nx.c() < 1.0f) {
            C8861yb c8861yb = this.U;
            if (c8861yb == null) {
                c8861yb = OS2.a();
                this.U = c8861yb;
            }
            c8861yb.j(nx.c());
            canvas2.saveLayer(v, u, D, r, (Paint) c8861yb.O);
        } else {
            interfaceC2489Xy.o();
        }
        interfaceC2489Xy.f(v, u);
        interfaceC2489Xy.t(this.V.b(nx));
        if (nx.E() || nx.s()) {
            this.R.a(interfaceC2489Xy);
        }
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.O;
        if (interfaceC0959Jf0 != null) {
            interfaceC0959Jf0.j(interfaceC2489Xy, null);
        }
        interfaceC2489Xy.k();
        m(false);
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void h(float[] fArr) {
        float[] a = this.V.a(this.Y);
        if (a != null) {
            C4329gT0.g(fArr, a);
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void i() {
        NX nx = this.Y;
        if (nx.n()) {
            nx.j();
        }
        this.O = null;
        this.P = null;
        this.S = true;
        m(false);
        C4105fa c4105fa = this.N;
        c4105fa.p0 = true;
        c4105fa.A(this);
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void invalidate() {
        if (this.Q || this.S) {
            return;
        }
        this.N.invalidate();
        m(true);
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void j(long j) {
        NX nx = this.Y;
        int v = nx.v();
        int u = nx.u();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (v == i && u == i2) {
            return;
        }
        if (v != i) {
            nx.q(i - v);
        }
        if (u != i2) {
            nx.F(i2 - u);
        }
        BF2.a.a(this.N);
        this.V.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    @Override // defpackage.InterfaceC1619Po1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        InterfaceC5424kq1 interfaceC5424kq1;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        boolean z = this.Q;
        NX nx = this.Y;
        if (z || !nx.n()) {
            if (nx.E()) {
                C3912eo1 c3912eo1 = this.R;
                if (!(!c3912eo1.g)) {
                    c3912eo1.d();
                    interfaceC5424kq1 = c3912eo1.e;
                    interfaceC0959Jf0 = this.O;
                    if (interfaceC0959Jf0 != null) {
                        nx.A(this.W, interfaceC5424kq1, new C7463t00(interfaceC0959Jf0, 1));
                    }
                    m(false);
                }
            }
            interfaceC5424kq1 = null;
            interfaceC0959Jf0 = this.O;
            if (interfaceC0959Jf0 != null) {
            }
            m(false);
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final boolean l(long j) {
        AbstractC3661do1 abstractC3661do1;
        float e = C7891ui1.e(j);
        float f = C7891ui1.f(j);
        NX nx = this.Y;
        if (nx.s()) {
            return 0.0f <= e && e < ((float) nx.b()) && 0.0f <= f && f < ((float) nx.a());
        }
        if (!nx.E()) {
            return true;
        }
        C3912eo1 c3912eo1 = this.R;
        if (c3912eo1.m && (abstractC3661do1 = c3912eo1.c) != null) {
            return AbstractC7606tZ2.c(abstractC3661do1, C7891ui1.e(j), C7891ui1.f(j), null, null);
        }
        return true;
    }

    public final void m(boolean z) {
        if (z != this.Q) {
            this.Q = z;
            this.N.r(this, z);
        }
    }
}
