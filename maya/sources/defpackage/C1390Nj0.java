package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: Nj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1390Nj0 implements InterfaceC1619Po1 {
    public C1183Lj0 N;
    public final InterfaceC1079Kj0 O;
    public final C4105fa P;
    public InterfaceC0959Jf0 Q;
    public InterfaceC0439Ef0 R;
    public boolean T;
    public float[] V;
    public boolean W;
    public int a0;
    public AbstractC3661do1 c0;
    public C0526Fb d0;
    public C8861yb e0;
    public boolean f0;
    public long S = OX2.a(Reader.READ_DONE, Reader.READ_DONE);
    public final float[] U = C4329gT0.a();
    public PW X = AbstractC6793qJ2.a();
    public HD0 Y = HD0.N;
    public final C3954ez Z = new C3954ez();
    public long b0 = C0269Co2.b;
    public final I g0 = new I(this, 29);

    public C1390Nj0(C1183Lj0 c1183Lj0, InterfaceC1079Kj0 interfaceC1079Kj0, C4105fa c4105fa, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.N = c1183Lj0;
        this.O = interfaceC1079Kj0;
        this.P = c4105fa;
        this.Q = interfaceC0959Jf0;
        this.R = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void a(TK1 tk1) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        int i;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i2 = tk1.N | this.a0;
        this.Y = tk1.g0;
        this.X = tk1.f0;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            this.b0 = tk1.a0;
        }
        if ((i2 & 1) != 0) {
            C1183Lj0 c1183Lj0 = this.N;
            float f = tk1.O;
            InterfaceC1286Mj0 interfaceC1286Mj0 = c1183Lj0.a;
            if (interfaceC1286Mj0.b() != f) {
                interfaceC1286Mj0.i(f);
            }
        }
        if ((i2 & 2) != 0) {
            C1183Lj0 c1183Lj02 = this.N;
            float f2 = tk1.P;
            InterfaceC1286Mj0 interfaceC1286Mj02 = c1183Lj02.a;
            if (interfaceC1286Mj02.H() != f2) {
                interfaceC1286Mj02.l(f2);
            }
        }
        if ((i2 & 4) != 0) {
            this.N.f(tk1.Q);
        }
        if ((i2 & 8) != 0) {
            C1183Lj0 c1183Lj03 = this.N;
            float f3 = tk1.R;
            InterfaceC1286Mj0 interfaceC1286Mj03 = c1183Lj03.a;
            if (interfaceC1286Mj03.w() != f3) {
                interfaceC1286Mj03.k(f3);
            }
        }
        if ((i2 & 16) != 0) {
            C1183Lj0 c1183Lj04 = this.N;
            float f4 = tk1.S;
            InterfaceC1286Mj0 interfaceC1286Mj04 = c1183Lj04.a;
            if (interfaceC1286Mj04.r() != f4) {
                interfaceC1286Mj04.h(f4);
            }
        }
        boolean z = false;
        if ((i2 & 32) != 0) {
            C1183Lj0 c1183Lj05 = this.N;
            float f5 = tk1.T;
            InterfaceC1286Mj0 interfaceC1286Mj05 = c1183Lj05.a;
            if (interfaceC1286Mj05.G() != f5) {
                interfaceC1286Mj05.q(f5);
                interfaceC1286Mj05.z(interfaceC1286Mj05.a() || f5 > 0.0f);
                c1183Lj05.f = true;
                c1183Lj05.a();
            }
            if (tk1.T > 0.0f && !this.f0 && (interfaceC0439Ef02 = this.R) != null) {
                interfaceC0439Ef02.a();
            }
        }
        if ((i2 & 64) != 0) {
            C1183Lj0 c1183Lj06 = this.N;
            long j = tk1.U;
            InterfaceC1286Mj0 interfaceC1286Mj06 = c1183Lj06.a;
            if (!ZK.c(j, interfaceC1286Mj06.L())) {
                interfaceC1286Mj06.t(j);
            }
        }
        if ((i2 & 128) != 0) {
            C1183Lj0 c1183Lj07 = this.N;
            long j2 = tk1.V;
            InterfaceC1286Mj0 interfaceC1286Mj07 = c1183Lj07.a;
            if (!ZK.c(j2, interfaceC1286Mj07.s())) {
                interfaceC1286Mj07.D(j2);
            }
        }
        if ((i2 & 1024) != 0) {
            C1183Lj0 c1183Lj08 = this.N;
            float f6 = tk1.Y;
            InterfaceC1286Mj0 interfaceC1286Mj08 = c1183Lj08.a;
            if (interfaceC1286Mj08.I() != f6) {
                interfaceC1286Mj08.g(f6);
            }
        }
        if ((i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            C1183Lj0 c1183Lj09 = this.N;
            float f7 = tk1.W;
            InterfaceC1286Mj0 interfaceC1286Mj09 = c1183Lj09.a;
            if (interfaceC1286Mj09.B() != f7) {
                interfaceC1286Mj09.p(f7);
            }
        }
        if ((i2 & 512) != 0) {
            C1183Lj0 c1183Lj010 = this.N;
            float f8 = tk1.X;
            InterfaceC1286Mj0 interfaceC1286Mj010 = c1183Lj010.a;
            if (interfaceC1286Mj010.F() != f8) {
                interfaceC1286Mj010.d(f8);
            }
        }
        if ((i2 & 2048) != 0) {
            C1183Lj0 c1183Lj011 = this.N;
            float f9 = tk1.Z;
            InterfaceC1286Mj0 interfaceC1286Mj011 = c1183Lj011.a;
            if (interfaceC1286Mj011.u() != f9) {
                interfaceC1286Mj011.m(f9);
            }
        }
        if (i3 != 0) {
            if (C0269Co2.a(this.b0, C0269Co2.b)) {
                C1183Lj0 c1183Lj012 = this.N;
                if (!C7891ui1.c(c1183Lj012.t, 9205357640488583168L)) {
                    c1183Lj012.t = 9205357640488583168L;
                    c1183Lj012.a.K(9205357640488583168L);
                }
            } else {
                C1183Lj0 c1183Lj013 = this.N;
                long a = HO2.a(C0269Co2.b(this.b0) * ((int) (this.S >> 32)), C0269Co2.c(this.b0) * ((int) (this.S & 4294967295L)));
                if (!C7891ui1.c(c1183Lj013.t, a)) {
                    c1183Lj013.t = a;
                    c1183Lj013.a.K(a);
                }
            }
        }
        if ((i2 & 16384) != 0) {
            C1183Lj0 c1183Lj014 = this.N;
            boolean z2 = tk1.c0;
            InterfaceC1286Mj0 interfaceC1286Mj012 = c1183Lj014.a;
            if (interfaceC1286Mj012.a() != z2) {
                interfaceC1286Mj012.z(z2);
                c1183Lj014.f = true;
                c1183Lj014.a();
            }
        }
        if ((131072 & i2) != 0) {
            InterfaceC1286Mj0 interfaceC1286Mj013 = this.N.a;
            interfaceC1286Mj013.getClass();
            if (!TX2.b(null, null)) {
                interfaceC1286Mj013.f();
            }
        }
        if ((32768 & i2) != 0) {
            C1183Lj0 c1183Lj015 = this.N;
            int i4 = tk1.d0;
            if (C8499x9.p(i4, 0)) {
                i = 0;
            } else if (C8499x9.p(i4, 1)) {
                i = 1;
            } else {
                i = 2;
                if (!C8499x9.p(i4, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            InterfaceC1286Mj0 interfaceC1286Mj014 = c1183Lj015.a;
            if (!AbstractC7966v03.i(interfaceC1286Mj014.A(), i)) {
                interfaceC1286Mj014.C(i);
            }
        }
        if (!TX2.b(this.c0, tk1.h0)) {
            AbstractC3661do1 abstractC3661do1 = tk1.h0;
            this.c0 = abstractC3661do1;
            if (abstractC3661do1 != null) {
                C1183Lj0 c1183Lj016 = this.N;
                if (abstractC3661do1 instanceof C3161bo1) {
                    WF1 wf1 = ((C3161bo1) abstractC3661do1).a;
                    c1183Lj016.g(0.0f, HO2.a(wf1.a, wf1.b), KZ2.a(wf1.g(), wf1.d()));
                } else if (abstractC3661do1 instanceof C2910ao1) {
                    c1183Lj016.j = null;
                    c1183Lj016.h = 9205357640488583168L;
                    c1183Lj016.g = 0L;
                    c1183Lj016.i = 0.0f;
                    c1183Lj016.f = true;
                    c1183Lj016.m = false;
                    c1183Lj016.k = ((C2910ao1) abstractC3661do1).a;
                    c1183Lj016.a();
                } else if (abstractC3661do1 instanceof C3411co1) {
                    C3411co1 c3411co1 = (C3411co1) abstractC3661do1;
                    C0526Fb c0526Fb = c3411co1.b;
                    if (c0526Fb != null) {
                        c1183Lj016.j = null;
                        c1183Lj016.h = 9205357640488583168L;
                        c1183Lj016.g = 0L;
                        c1183Lj016.i = 0.0f;
                        c1183Lj016.f = true;
                        c1183Lj016.m = false;
                        c1183Lj016.k = c0526Fb;
                        c1183Lj016.a();
                    } else {
                        C5804mM1 c5804mM1 = c3411co1.a;
                        c1183Lj016.g(AbstractC4579hT.b(c5804mM1.h), HO2.a(c5804mM1.a, c5804mM1.b), KZ2.a(c5804mM1.b(), c5804mM1.a()));
                    }
                }
                if ((abstractC3661do1 instanceof C2910ao1) && Build.VERSION.SDK_INT < 33 && (interfaceC0439Ef0 = this.R) != null) {
                    interfaceC0439Ef0.a();
                }
            }
            z = true;
        }
        this.a0 = tk1.N;
        if (i2 != 0 || z) {
            BF2.a.a(this.P);
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final long b(long j, boolean z) {
        if (!z) {
            return C4329gT0.b(j, n());
        }
        float[] m = m();
        if (m != null) {
            return C4329gT0.b(j, m);
        }
        return 9187343241974906880L;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void c(long j) {
        if (C0411Dy0.a(j, this.S)) {
            return;
        }
        this.S = j;
        if (this.W || this.T) {
            return;
        }
        C4105fa c4105fa = this.P;
        c4105fa.invalidate();
        if (true != this.W) {
            this.W = true;
            c4105fa.r(this, true);
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void d(float[] fArr) {
        C4329gT0.g(fArr, n());
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void e(C0536Fd1 c0536Fd1, boolean z) {
        if (!z) {
            C4329gT0.c(n(), c0536Fd1);
            return;
        }
        float[] m = m();
        if (m != null) {
            C4329gT0.c(m, c0536Fd1);
            return;
        }
        c0536Fd1.b = 0.0f;
        c0536Fd1.c = 0.0f;
        c0536Fd1.d = 0.0f;
        c0536Fd1.e = 0.0f;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void f(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        InterfaceC1079Kj0 interfaceC1079Kj0 = this.O;
        if (interfaceC1079Kj0 == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle".toString());
        }
        if (!this.N.q) {
            throw new IllegalArgumentException("layer should have been released before reuse".toString());
        }
        this.N = interfaceC1079Kj0.b();
        this.T = false;
        this.Q = interfaceC0959Jf0;
        this.R = interfaceC0439Ef0;
        int i = C0269Co2.c;
        this.b0 = C0269Co2.b;
        this.f0 = false;
        this.S = OX2.a(Reader.READ_DONE, Reader.READ_DONE);
        this.c0 = null;
        this.a0 = 0;
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void g(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0) {
        boolean z;
        C1183Lj0 c1183Lj02;
        int i;
        boolean z2;
        Canvas canvas = I9.a;
        Canvas canvas2 = ((H9) interfaceC2489Xy).a;
        if (!canvas2.isHardwareAccelerated()) {
            C1183Lj0 c1183Lj03 = this.N;
            long j = c1183Lj03.r;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            long j2 = this.S;
            float f3 = f + ((int) (j2 >> 32));
            float f4 = f2 + ((int) (4294967295L & j2));
            if (c1183Lj03.a.c() < 1.0f) {
                C8861yb c8861yb = this.e0;
                if (c8861yb == null) {
                    c8861yb = OS2.a();
                    this.e0 = c8861yb;
                }
                c8861yb.j(this.N.a.c());
                canvas2.saveLayer(f, f2, f3, f4, (Paint) c8861yb.O);
            } else {
                interfaceC2489Xy.o();
            }
            interfaceC2489Xy.f(f, f2);
            interfaceC2489Xy.t(n());
            if (this.N.a.a() && this.N.a.a()) {
                AbstractC3661do1 c = this.N.c();
                if (c instanceof C3161bo1) {
                    InterfaceC2489Xy.n(interfaceC2489Xy, ((C3161bo1) c).a);
                } else if (c instanceof C3411co1) {
                    C0526Fb c0526Fb = this.d0;
                    if (c0526Fb == null) {
                        c0526Fb = TS2.a();
                        this.d0 = c0526Fb;
                    }
                    c0526Fb.k();
                    InterfaceC5424kq1.c(c0526Fb, ((C3411co1) c).a);
                    interfaceC2489Xy.d(c0526Fb, 1);
                } else if (c instanceof C2910ao1) {
                    interfaceC2489Xy.d(((C2910ao1) c).a, 1);
                }
            }
            InterfaceC0959Jf0 interfaceC0959Jf0 = this.Q;
            if (interfaceC0959Jf0 != null) {
                interfaceC0959Jf0.j(interfaceC2489Xy, null);
            }
            interfaceC2489Xy.k();
            return;
        }
        k();
        this.f0 = this.N.a.G() > 0.0f;
        C3954ez c3954ez = this.Z;
        C4526hF2 c4526hF2 = c3954ez.O;
        c4526hF2.Q(interfaceC2489Xy);
        c4526hF2.P = c1183Lj0;
        C1183Lj0 c1183Lj04 = this.N;
        InterfaceC2489Xy t = c3954ez.F().t();
        C1183Lj0 c1183Lj05 = (C1183Lj0) c3954ez.F().P;
        if (c1183Lj04.q) {
            return;
        }
        InterfaceC1286Mj0 interfaceC1286Mj0 = c1183Lj04.a;
        if (!interfaceC1286Mj0.n()) {
            try {
                c1183Lj04.e();
            } catch (Throwable unused) {
            }
        }
        c1183Lj04.a();
        boolean z3 = interfaceC1286Mj0.G() > 0.0f;
        if (z3) {
            t.u();
        }
        Canvas canvas3 = I9.a;
        Canvas canvas4 = ((H9) t).a;
        boolean z4 = !canvas4.isHardwareAccelerated();
        if (z4) {
            canvas4.save();
            long j3 = c1183Lj04.r;
            z = z3;
            float f5 = (int) (j3 >> 32);
            float f6 = (int) (j3 & 4294967295L);
            long j4 = c1183Lj04.s;
            c1183Lj02 = c1183Lj05;
            float f7 = f5 + ((int) (j4 >> 32));
            float f8 = f6 + ((int) (4294967295L & j4));
            float c2 = interfaceC1286Mj0.c();
            int J = interfaceC1286Mj0.J();
            if (c2 < 1.0f || !AbstractC7348sX2.a(J, 3) || AbstractC7966v03.i(interfaceC1286Mj0.A(), 1)) {
                C8861yb c8861yb2 = c1183Lj04.n;
                if (c8861yb2 == null) {
                    c8861yb2 = OS2.a();
                    c1183Lj04.n = c8861yb2;
                }
                c8861yb2.j(c2);
                c8861yb2.k(J);
                c8861yb2.m(null);
                canvas4.saveLayer(f5, f6, f7, f8, (Paint) c8861yb2.O);
            } else {
                canvas4.save();
            }
            canvas4.translate(f5, f6);
            canvas4.concat(interfaceC1286Mj0.E());
        } else {
            z = z3;
            c1183Lj02 = c1183Lj05;
        }
        boolean z5 = c1183Lj04.m || (z4 && interfaceC1286Mj0.a());
        if (z5) {
            t.o();
            AbstractC3661do1 c3 = c1183Lj04.c();
            if (c3 instanceof C3161bo1) {
                InterfaceC2489Xy.n(t, c3.a());
            } else if (c3 instanceof C3411co1) {
                C0526Fb c0526Fb2 = c1183Lj04.l;
                if (c0526Fb2 != null) {
                    c0526Fb2.a.rewind();
                } else {
                    c0526Fb2 = TS2.a();
                    c1183Lj04.l = c0526Fb2;
                }
                InterfaceC5424kq1.c(c0526Fb2, ((C3411co1) c3).a);
                t.d(c0526Fb2, 1);
            } else if (c3 instanceof C2910ao1) {
                t.d(((C2910ao1) c3).a, 1);
            }
        }
        if (c1183Lj02 != null) {
            C7567tQ c7567tQ = c1183Lj02.p;
            if (!c7567tQ.a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            C1056Kd1 c1056Kd1 = (C1056Kd1) c7567tQ.d;
            if (c1056Kd1 != null) {
                c1056Kd1.a(c1183Lj04);
            } else if (((C1183Lj0) c7567tQ.b) != null) {
                int i2 = XN1.a;
                C1056Kd1 c1056Kd12 = new C1056Kd1();
                c1056Kd12.a((C1183Lj0) c7567tQ.b);
                c1056Kd12.a(c1183Lj04);
                c7567tQ.d = c1056Kd12;
                c7567tQ.b = null;
            } else {
                c7567tQ.b = c1183Lj04;
            }
            C1056Kd1 c1056Kd13 = (C1056Kd1) c7567tQ.e;
            if (c1056Kd13 != null) {
                boolean j5 = c1056Kd13.j(c1183Lj04);
                i = 1;
                z2 = !j5;
            } else {
                i = 1;
                if (((C1183Lj0) c7567tQ.c) != c1183Lj04) {
                    z2 = true;
                } else {
                    c7567tQ.c = null;
                    z2 = false;
                }
            }
            if (z2) {
                c1183Lj04.o += i;
            }
        }
        interfaceC1286Mj0.y(t);
        if (z5) {
            t.k();
        }
        if (z) {
            t.q();
        }
        if (z4) {
            canvas4.restore();
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void h(float[] fArr) {
        float[] m = m();
        if (m != null) {
            C4329gT0.g(fArr, m);
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void i() {
        this.Q = null;
        this.R = null;
        this.T = true;
        boolean z = this.W;
        C4105fa c4105fa = this.P;
        if (z) {
            this.W = false;
            c4105fa.r(this, false);
        }
        InterfaceC1079Kj0 interfaceC1079Kj0 = this.O;
        if (interfaceC1079Kj0 != null) {
            interfaceC1079Kj0.a(this.N);
            c4105fa.A(this);
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void invalidate() {
        if (this.W || this.T) {
            return;
        }
        C4105fa c4105fa = this.P;
        c4105fa.invalidate();
        if (true != this.W) {
            this.W = true;
            c4105fa.r(this, true);
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void j(long j) {
        C1183Lj0 c1183Lj0 = this.N;
        if (!C8454wy0.a(c1183Lj0.r, j)) {
            c1183Lj0.r = j;
            c1183Lj0.a.v(c1183Lj0.s, (int) (j >> 32), (int) (j & 4294967295L));
        }
        BF2.a.a(this.P);
    }

    @Override // defpackage.InterfaceC1619Po1
    public final void k() {
        if (this.W) {
            if (!C0269Co2.a(this.b0, C0269Co2.b) && !C0411Dy0.a(this.N.s, this.S)) {
                C1183Lj0 c1183Lj0 = this.N;
                long a = HO2.a(C0269Co2.b(this.b0) * ((int) (this.S >> 32)), C0269Co2.c(this.b0) * ((int) (this.S & 4294967295L)));
                if (!C7891ui1.c(c1183Lj0.t, a)) {
                    c1183Lj0.t = a;
                    c1183Lj0.a.K(a);
                }
            }
            C1183Lj0 c1183Lj02 = this.N;
            PW pw = this.X;
            HD0 hd0 = this.Y;
            long j = this.S;
            boolean a2 = C0411Dy0.a(c1183Lj02.s, j);
            InterfaceC1286Mj0 interfaceC1286Mj0 = c1183Lj02.a;
            if (!a2) {
                c1183Lj02.s = j;
                long j2 = c1183Lj02.r;
                interfaceC1286Mj0.v(j, (int) (j2 >> 32), (int) (4294967295L & j2));
                if (c1183Lj02.h == 9205357640488583168L) {
                    c1183Lj02.f = true;
                    c1183Lj02.a();
                }
            }
            c1183Lj02.b = pw;
            c1183Lj02.c = hd0;
            c1183Lj02.d = this.g0;
            interfaceC1286Mj0.getClass();
            c1183Lj02.e();
            if (this.W) {
                this.W = false;
                this.P.r(this, false);
            }
        }
    }

    @Override // defpackage.InterfaceC1619Po1
    public final boolean l(long j) {
        float e = C7891ui1.e(j);
        float f = C7891ui1.f(j);
        if (this.N.a.a()) {
            return AbstractC7606tZ2.c(this.N.c(), e, f, null, null);
        }
        return true;
    }

    public final float[] m() {
        float[] n = n();
        float[] fArr = this.V;
        if (fArr == null) {
            fArr = C4329gT0.a();
            this.V = fArr;
        }
        if (WX2.h(n, fArr)) {
            return fArr;
        }
        return null;
    }

    public final float[] n() {
        C1183Lj0 c1183Lj0 = this.N;
        long f = HO2.g(c1183Lj0.t) ? KZ2.f(OX2.c(this.S)) : c1183Lj0.t;
        float[] fArr = this.U;
        C4329gT0.d(fArr);
        float[] a = C4329gT0.a();
        C4329gT0.h(-C7891ui1.e(f), -C7891ui1.f(f), 0.0f, a);
        C4329gT0.g(fArr, a);
        float[] a2 = C4329gT0.a();
        InterfaceC1286Mj0 interfaceC1286Mj0 = c1183Lj0.a;
        C4329gT0.h(interfaceC1286Mj0.w(), interfaceC1286Mj0.r(), 0.0f, a2);
        double B = (interfaceC1286Mj0.B() * 3.141592653589793d) / 180.0d;
        float cos = (float) Math.cos(B);
        float sin = (float) Math.sin(B);
        float f2 = a2[1];
        float f3 = a2[2];
        float f4 = a2[5];
        float f5 = a2[6];
        float f6 = a2[9];
        float f7 = a2[10];
        float f8 = a2[13];
        float f9 = a2[14];
        a2[1] = (f2 * cos) - (f3 * sin);
        a2[2] = (f3 * cos) + (f2 * sin);
        a2[5] = (f4 * cos) - (f5 * sin);
        a2[6] = (f5 * cos) + (f4 * sin);
        a2[9] = (f6 * cos) - (f7 * sin);
        a2[10] = (f7 * cos) + (f6 * sin);
        a2[13] = (f8 * cos) - (f9 * sin);
        a2[14] = (f9 * cos) + (f8 * sin);
        double F = (interfaceC1286Mj0.F() * 3.141592653589793d) / 180.0d;
        float cos2 = (float) Math.cos(F);
        float sin2 = (float) Math.sin(F);
        float f10 = a2[0];
        float f11 = a2[2];
        float f12 = a2[4];
        float f13 = a2[6];
        float f14 = (f13 * sin2) + (f12 * cos2);
        float f15 = (f13 * cos2) + ((-f12) * sin2);
        float f16 = a2[8];
        float f17 = a2[10];
        float f18 = a2[12];
        float f19 = a2[14];
        a2[0] = (f11 * sin2) + (f10 * cos2);
        a2[2] = (f11 * cos2) + ((-f10) * sin2);
        a2[4] = f14;
        a2[6] = f15;
        a2[8] = (f17 * sin2) + (f16 * cos2);
        a2[10] = (f17 * cos2) + ((-f16) * sin2);
        a2[12] = (f19 * sin2) + (f18 * cos2);
        a2[14] = (f19 * cos2) + ((-f18) * sin2);
        C4329gT0.e(a2, interfaceC1286Mj0.I());
        C4329gT0.f(interfaceC1286Mj0.b(), interfaceC1286Mj0.H(), 1.0f, a2);
        C4329gT0.g(fArr, a2);
        float[] a3 = C4329gT0.a();
        C4329gT0.h(C7891ui1.e(f), C7891ui1.f(f), 0.0f, a3);
        C4329gT0.g(fArr, a3);
        return fArr;
    }
}
