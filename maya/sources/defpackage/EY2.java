package defpackage;

import android.graphics.Canvas;

/* loaded from: classes.dex */
public abstract class EY2 {
    public static C1854Rv0 a;

    public static final H9 a(C4109fb c4109fb) {
        Canvas canvas = I9.a;
        H9 h9 = new H9();
        h9.a = new Canvas(HS2.i(c4109fb));
        return h9;
    }

    public static final Object b(InterfaceC8341wW interfaceC8341wW, WF1 wf1, CS cs) {
        InterfaceC2149Ur interfaceC2149Ur;
        Object d0;
        boolean z = ((AbstractC0112Bb1) interfaceC8341wW).N.Z;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            return c0589Fq2;
        }
        AbstractC8883yg1 f = AbstractC4793iJ2.f(interfaceC8341wW);
        if (((AbstractC0112Bb1) interfaceC8341wW).N.Z) {
            InterfaceC2149Ur interfaceC2149Ur2 = (InterfaceC2149Ur) RP2.b(interfaceC8341wW, C3425cs.c0);
            if (interfaceC2149Ur2 == null) {
                interfaceC2149Ur2 = new C3675ds(interfaceC8341wW);
            }
            interfaceC2149Ur = interfaceC2149Ur2;
        } else {
            interfaceC2149Ur = null;
        }
        return (interfaceC2149Ur != null && (d0 = interfaceC2149Ur.d0(f, new C5982n41(24, wf1, f), cs)) == EnumC7579tT.N) ? d0 : c0589Fq2;
    }
}
