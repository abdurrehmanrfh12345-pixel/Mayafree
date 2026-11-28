package defpackage;

import android.graphics.Outline;
import android.os.Build;

/* renamed from: Lj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1183Lj0 {
    public final InterfaceC1286Mj0 a;
    public Outline e;
    public float i;
    public AbstractC3661do1 j;
    public InterfaceC5424kq1 k;
    public C0526Fb l;
    public boolean m;
    public C8861yb n;
    public int o;
    public boolean q;
    public long r;
    public long s;
    public long t;
    public PW b = AbstractC6293oJ2.a;
    public HD0 c = HD0.N;
    public InterfaceC0543Ff0 d = C0551Fh0.Z;
    public boolean f = true;
    public long g = 0;
    public long h = 9205357640488583168L;
    public final C7567tQ p = new Object();

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, tQ] */
    public C1183Lj0(InterfaceC1286Mj0 interfaceC1286Mj0) {
        this.a = interfaceC1286Mj0;
        interfaceC1286Mj0.z(false);
        this.r = 0L;
        this.s = 0L;
        this.t = 9205357640488583168L;
    }

    public final void a() {
        if (this.f) {
            InterfaceC1286Mj0 interfaceC1286Mj0 = this.a;
            Outline outline = null;
            if (interfaceC1286Mj0.a() || interfaceC1286Mj0.G() > 0.0f) {
                InterfaceC5424kq1 interfaceC5424kq1 = this.k;
                if (interfaceC5424kq1 != null) {
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || ((C0526Fb) interfaceC5424kq1).a.isConvex()) {
                        outline = this.e;
                        if (outline == null) {
                            outline = new Outline();
                            this.e = outline;
                        }
                        if (i >= 30) {
                            C4163fo1.a.a(outline, interfaceC5424kq1);
                        } else {
                            if (!(interfaceC5424kq1 instanceof C0526Fb)) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setConvexPath(((C0526Fb) interfaceC5424kq1).a);
                        }
                        this.m = !outline.canClip();
                    } else {
                        Outline outline2 = this.e;
                        if (outline2 != null) {
                            outline2.setEmpty();
                        }
                        this.m = true;
                    }
                    this.k = interfaceC5424kq1;
                    f(interfaceC1286Mj0.c());
                    interfaceC1286Mj0.o(outline);
                } else {
                    Outline outline3 = this.e;
                    if (outline3 == null) {
                        outline3 = new Outline();
                        this.e = outline3;
                    }
                    long c = OX2.c(this.s);
                    long j = this.g;
                    long j2 = this.h;
                    if (j2 != 9205357640488583168L) {
                        c = j2;
                    }
                    outline3.setRoundRect(Math.round(C7891ui1.e(j)), Math.round(C7891ui1.f(j)), Math.round(C5716m02.d(c) + C7891ui1.e(j)), Math.round(C5716m02.b(c) + C7891ui1.f(j)), this.i);
                    outline3.setAlpha(interfaceC1286Mj0.c());
                    interfaceC1286Mj0.o(outline3);
                }
            } else {
                interfaceC1286Mj0.o(null);
            }
        }
        this.f = false;
    }

    public final void b() {
        if (this.q && this.o == 0) {
            C7567tQ c7567tQ = this.p;
            C1183Lj0 c1183Lj0 = (C1183Lj0) c7567tQ.b;
            if (c1183Lj0 != null) {
                c1183Lj0.d();
                c7567tQ.b = null;
            }
            C1056Kd1 c1056Kd1 = (C1056Kd1) c7567tQ.d;
            if (c1056Kd1 != null) {
                Object[] objArr = c1056Kd1.b;
                long[] jArr = c1056Kd1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ((C1183Lj0) objArr[(i << 3) + i3]).d();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                c1056Kd1.b();
            }
            this.a.j();
        }
    }

    public final AbstractC3661do1 c() {
        AbstractC3661do1 abstractC3661do1 = this.j;
        InterfaceC5424kq1 interfaceC5424kq1 = this.k;
        if (abstractC3661do1 != null) {
            return abstractC3661do1;
        }
        if (interfaceC5424kq1 != null) {
            C2910ao1 c2910ao1 = new C2910ao1(interfaceC5424kq1);
            this.j = c2910ao1;
            return c2910ao1;
        }
        long c = OX2.c(this.s);
        long j = this.g;
        long j2 = this.h;
        if (j2 != 9205357640488583168L) {
            c = j2;
        }
        float e = C7891ui1.e(j);
        float f = C7891ui1.f(j);
        float d = C5716m02.d(c) + e;
        float b = C5716m02.b(c) + f;
        float f2 = this.i;
        AbstractC3661do1 c3411co1 = f2 > 0.0f ? new C3411co1(SX2.a(e, f, d, b, AbstractC7583tU.a(f2, f2))) : new C3161bo1(new WF1(e, f, d, b));
        this.j = c3411co1;
        return c3411co1;
    }

    public final void d() {
        this.o--;
        b();
    }

    public final void e() {
        C7567tQ c7567tQ = this.p;
        c7567tQ.c = (C1183Lj0) c7567tQ.b;
        C1056Kd1 c1056Kd1 = (C1056Kd1) c7567tQ.d;
        if (c1056Kd1 != null && c1056Kd1.h()) {
            C1056Kd1 c1056Kd12 = (C1056Kd1) c7567tQ.e;
            if (c1056Kd12 == null) {
                int i = XN1.a;
                c1056Kd12 = new C1056Kd1();
                c7567tQ.e = c1056Kd12;
            }
            c1056Kd12.i(c1056Kd1);
            c1056Kd1.b();
        }
        c7567tQ.a = true;
        this.a.x(this.b, this.c, this, this.d);
        c7567tQ.a = false;
        C1183Lj0 c1183Lj0 = (C1183Lj0) c7567tQ.c;
        if (c1183Lj0 != null) {
            c1183Lj0.d();
        }
        C1056Kd1 c1056Kd13 = (C1056Kd1) c7567tQ.e;
        if (c1056Kd13 == null || !c1056Kd13.h()) {
            return;
        }
        Object[] objArr = c1056Kd13.b;
        long[] jArr = c1056Kd13.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            ((C1183Lj0) objArr[(i2 << 3) + i4]).d();
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i2 == length) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        c1056Kd13.b();
    }

    public final void f(float f) {
        InterfaceC1286Mj0 interfaceC1286Mj0 = this.a;
        if (interfaceC1286Mj0.c() == f) {
            return;
        }
        interfaceC1286Mj0.e(f);
    }

    public final void g(float f, long j, long j2) {
        if (C7891ui1.c(this.g, j) && C5716m02.a(this.h, j2) && this.i == f && this.k == null) {
            return;
        }
        this.j = null;
        this.k = null;
        this.f = true;
        this.m = false;
        this.g = j;
        this.h = j2;
        this.i = f;
        a();
    }
}
