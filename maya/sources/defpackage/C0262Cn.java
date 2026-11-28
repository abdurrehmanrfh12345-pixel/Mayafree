package defpackage;

/* renamed from: Cn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0262Cn extends AbstractC0112Bb1 implements Z00, InterfaceC4390gi1 {
    public long a0;
    public AbstractC1321Ms b0;
    public float c0;
    public InterfaceC5352kY1 d0;
    public long e0;
    public HD0 f0;
    public AbstractC3661do1 g0;
    public InterfaceC5352kY1 h0;

    @Override // defpackage.InterfaceC4390gi1
    public final void M() {
        this.e0 = 9205357640488583168L;
        this.f0 = null;
        this.g0 = null;
        this.h0 = null;
        AbstractC4044fK2.d(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, UG1] */
    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        InterfaceC5424kq1 interfaceC5424kq1;
        if (this.d0 == PO2.a) {
            if (!ZK.c(this.a0, ZK.h)) {
                InterfaceC2712a10.b0(wd0, this.a0, 0L, 0L, 0.0f, null, 126);
            }
            AbstractC1321Ms abstractC1321Ms = this.b0;
            if (abstractC1321Ms != null) {
                InterfaceC2712a10.u0(wd0, abstractC1321Ms, 0L, 0L, this.c0, null, 118);
            }
        } else {
            ?? obj = new Object();
            if (C5716m02.a(wd0.N.d(), this.e0) && wd0.getLayoutDirection() == this.f0 && TX2.b(this.h0, this.d0)) {
                obj.N = this.g0;
            } else {
                BO2.a(this, new C4224g3((Object) obj, this, wd0, 5));
            }
            this.g0 = (AbstractC3661do1) obj.N;
            this.e0 = wd0.N.d();
            this.f0 = wd0.getLayoutDirection();
            this.h0 = this.d0;
            AbstractC3661do1 abstractC3661do1 = (AbstractC3661do1) obj.N;
            if (!ZK.c(this.a0, ZK.h)) {
                AbstractC7820uQ2.c(wd0, abstractC3661do1, this.a0);
            }
            AbstractC1321Ms abstractC1321Ms2 = this.b0;
            if (abstractC1321Ms2 != null) {
                float f = this.c0;
                C1770Ra0 c1770Ra0 = C1770Ra0.a;
                if (abstractC3661do1 instanceof C3161bo1) {
                    WF1 wf1 = ((C3161bo1) abstractC3661do1).a;
                    wd0.w0(abstractC1321Ms2, HO2.a(wf1.a, wf1.b), KZ2.a(wf1.g(), wf1.d()), f, c1770Ra0, null, 3);
                } else {
                    if (abstractC3661do1 instanceof C3411co1) {
                        C3411co1 c3411co1 = (C3411co1) abstractC3661do1;
                        interfaceC5424kq1 = c3411co1.b;
                        if (interfaceC5424kq1 == null) {
                            C5804mM1 c5804mM1 = c3411co1.a;
                            float b = AbstractC4579hT.b(c5804mM1.h);
                            wd0.e0(abstractC1321Ms2, HO2.a(c5804mM1.a, c5804mM1.b), KZ2.a(c5804mM1.b(), c5804mM1.a()), AbstractC7583tU.a(b, b), f, c1770Ra0, null, 3);
                        }
                    } else {
                        if (!(abstractC3661do1 instanceof C2910ao1)) {
                            throw new RuntimeException();
                        }
                        interfaceC5424kq1 = ((C2910ao1) abstractC3661do1).a;
                    }
                    wd0.R(interfaceC5424kq1, abstractC1321Ms2, f, c1770Ra0, null, 3);
                }
            }
        }
        wd0.b();
    }
}
