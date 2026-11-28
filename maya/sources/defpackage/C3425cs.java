package defpackage;

/* renamed from: cs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3425cs extends AbstractC0112Bb1 implements InterfaceC2149Ur, ED0, InterfaceC2915ap2 {
    public static final q13 c0 = new Object();
    public C7321sR a0;
    public boolean b0;

    public static final WF1 Q0(C3425cs c3425cs, GD0 gd0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        WF1 wf1;
        if (!c3425cs.Z || !c3425cs.b0) {
            return null;
        }
        AbstractC8883yg1 f = AbstractC4793iJ2.f(c3425cs);
        if (!gd0.I()) {
            gd0 = null;
        }
        if (gd0 == null || (wf1 = (WF1) interfaceC0439Ef0.a()) == null) {
            return null;
        }
        return wf1.l(f.N(gd0, false).f());
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.InterfaceC2149Ur
    public final Object d0(AbstractC8883yg1 abstractC8883yg1, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        Object c = AbstractC5815mP0.c(new C3175bs(this, abstractC8883yg1, interfaceC0439Ef0, new C4224g3((Object) this, (Object) abstractC8883yg1, interfaceC0439Ef0, 6), null), cs);
        return c == EnumC7579tT.N ? c : C0589Fq2.a;
    }

    @Override // defpackage.ED0
    public final void p(GD0 gd0) {
        this.b0 = true;
    }

    @Override // defpackage.InterfaceC2915ap2
    public final Object q() {
        return c0;
    }
}
