package defpackage;

/* renamed from: wF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8274wF0 extends AbstractC0112Bb1 implements InterfaceC7081rT1 {
    public InterfaceC0439Ef0 a0;
    public InterfaceC7024rF0 b0;
    public EnumC2135Un1 c0;
    public boolean d0;
    public boolean e0;
    public PP1 f0;
    public final C7774uF0 g0 = new C7774uF0(this, 0);
    public C7774uF0 h0;

    public C8274wF0(VA0 va0, InterfaceC7024rF0 interfaceC7024rF0, EnumC2135Un1 enumC2135Un1, boolean z, boolean z2) {
        this.a0 = va0;
        this.b0 = interfaceC7024rF0;
        this.c0 = enumC2135Un1;
        this.d0 = z;
        this.e0 = z2;
        Q0();
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.InterfaceC7081rT1
    public final void N(C6332oT1 c6332oT1) {
        AbstractC9081zT1.g(c6332oT1);
        c6332oT1.f(C8581xT1.E, this.g0);
        if (this.c0 == EnumC2135Un1.N) {
            PP1 pp1 = this.f0;
            if (pp1 == null) {
                pp1 = null;
            }
            AT1 at1 = C8581xT1.p;
            WA0 wa0 = AbstractC9081zT1.a[11];
            at1.a(c6332oT1, pp1);
        } else {
            PP1 pp12 = this.f0;
            if (pp12 == null) {
                pp12 = null;
            }
            AT1 at12 = C8581xT1.o;
            WA0 wa02 = AbstractC9081zT1.a[10];
            at12.a(c6332oT1, pp12);
        }
        C7774uF0 c7774uF0 = this.h0;
        if (c7774uF0 != null) {
            c6332oT1.f(AbstractC6082nT1.f, new I0(null, c7774uF0));
        }
        c6332oT1.f(AbstractC6082nT1.A, new I0(null, new C7741u7(new C7524tF0(this, 0), 13)));
        RK d = this.b0.d();
        AT1 at13 = C8581xT1.f;
        WA0 wa03 = AbstractC9081zT1.a[20];
        at13.a(c6332oT1, d);
    }

    public final void Q0() {
        this.f0 = new PP1(new C7524tF0(this, 1), new C7524tF0(this, 2), this.e0);
        this.h0 = this.d0 ? new C7774uF0(this, 1) : null;
    }
}
