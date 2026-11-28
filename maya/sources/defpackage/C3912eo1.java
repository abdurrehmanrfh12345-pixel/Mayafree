package defpackage;

import android.graphics.Outline;
import android.os.Build;

/* renamed from: eo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3912eo1 {
    public boolean a = true;
    public final Outline b;
    public AbstractC3661do1 c;
    public C0526Fb d;
    public InterfaceC5424kq1 e;
    public boolean f;
    public boolean g;
    public InterfaceC5424kq1 h;
    public C5804mM1 i;
    public float j;
    public long k;
    public long l;
    public boolean m;

    public C3912eo1() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.b = outline;
        this.k = 0L;
        this.l = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (defpackage.AbstractC4579hT.b(r3.e) == r0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(InterfaceC2489Xy interfaceC2489Xy) {
        d();
        InterfaceC5424kq1 interfaceC5424kq1 = this.e;
        if (interfaceC5424kq1 != null) {
            interfaceC2489Xy.d(interfaceC5424kq1, 1);
            return;
        }
        float f = this.j;
        if (f <= 0.0f) {
            interfaceC2489Xy.e(C7891ui1.e(this.k), C7891ui1.f(this.k), C5716m02.d(this.l) + C7891ui1.e(this.k), C5716m02.b(this.l) + C7891ui1.f(this.k), 1);
            return;
        }
        InterfaceC5424kq1 interfaceC5424kq12 = this.h;
        C5804mM1 c5804mM1 = this.i;
        if (interfaceC5424kq12 != null) {
            long j = this.k;
            long j2 = this.l;
            if (c5804mM1 != null && SX2.c(c5804mM1)) {
                if (c5804mM1.a == C7891ui1.e(j)) {
                    if (c5804mM1.b == C7891ui1.f(j)) {
                        if (c5804mM1.c == C5716m02.d(j2) + C7891ui1.e(j)) {
                            if (c5804mM1.d == C5716m02.b(j2) + C7891ui1.f(j)) {
                            }
                        }
                    }
                }
            }
        }
        float e = C7891ui1.e(this.k);
        float f2 = C7891ui1.f(this.k);
        float d = C5716m02.d(this.l) + C7891ui1.e(this.k);
        float b = C5716m02.b(this.l) + C7891ui1.f(this.k);
        float f3 = this.j;
        C5804mM1 a = SX2.a(e, f2, d, b, AbstractC7583tU.a(f3, f3));
        if (interfaceC5424kq12 == null) {
            interfaceC5424kq12 = TS2.a();
        } else {
            ((C0526Fb) interfaceC5424kq12).k();
        }
        InterfaceC5424kq1.c(interfaceC5424kq12, a);
        this.i = a;
        this.h = interfaceC5424kq12;
        interfaceC2489Xy.d(interfaceC5424kq12, 1);
    }

    public final Outline b() {
        d();
        if (this.m && this.a) {
            return this.b;
        }
        return null;
    }

    public final boolean c(AbstractC3661do1 abstractC3661do1, float f, boolean z, float f2, long j) {
        this.b.setAlpha(f);
        boolean z2 = !TX2.b(this.c, abstractC3661do1);
        if (z2) {
            this.c = abstractC3661do1;
            this.f = true;
        }
        this.l = j;
        boolean z3 = abstractC3661do1 != null && (z || f2 > 0.0f);
        if (this.m != z3) {
            this.m = z3;
            this.f = true;
        }
        return z2;
    }

    public final void d() {
        if (this.f) {
            this.k = 0L;
            this.j = 0.0f;
            this.e = null;
            this.f = false;
            this.g = false;
            AbstractC3661do1 abstractC3661do1 = this.c;
            Outline outline = this.b;
            if (abstractC3661do1 == null || !this.m || C5716m02.d(this.l) <= 0.0f || C5716m02.b(this.l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.a = true;
            if (abstractC3661do1 instanceof C3161bo1) {
                WF1 wf1 = ((C3161bo1) abstractC3661do1).a;
                float f = wf1.a;
                float f2 = wf1.b;
                this.k = HO2.a(f, f2);
                this.l = KZ2.a(wf1.g(), wf1.d());
                outline.setRect(Math.round(wf1.a), Math.round(f2), Math.round(wf1.c), Math.round(wf1.d));
                return;
            }
            if (!(abstractC3661do1 instanceof C3411co1)) {
                if (abstractC3661do1 instanceof C2910ao1) {
                    e(((C2910ao1) abstractC3661do1).a);
                    return;
                }
                return;
            }
            C5804mM1 c5804mM1 = ((C3411co1) abstractC3661do1).a;
            float b = AbstractC4579hT.b(c5804mM1.e);
            float f3 = c5804mM1.a;
            float f4 = c5804mM1.b;
            this.k = HO2.a(f3, f4);
            this.l = KZ2.a(c5804mM1.b(), c5804mM1.a());
            if (SX2.c(c5804mM1)) {
                this.b.setRoundRect(Math.round(f3), Math.round(f4), Math.round(c5804mM1.c), Math.round(c5804mM1.d), b);
                this.j = b;
                return;
            }
            C0526Fb c0526Fb = this.d;
            if (c0526Fb == null) {
                c0526Fb = TS2.a();
                this.d = c0526Fb;
            }
            c0526Fb.k();
            InterfaceC5424kq1.c(c0526Fb, c5804mM1);
            e(c0526Fb);
        }
    }

    public final void e(InterfaceC5424kq1 interfaceC5424kq1) {
        int i = Build.VERSION.SDK_INT;
        Outline outline = this.b;
        if (i <= 28 && !((C0526Fb) interfaceC5424kq1).a.isConvex()) {
            this.a = false;
            outline.setEmpty();
            this.g = true;
        } else {
            if (!(interfaceC5424kq1 instanceof C0526Fb)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((C0526Fb) interfaceC5424kq1).a);
            this.g = !outline.canClip();
        }
        this.e = interfaceC5424kq1;
    }
}
