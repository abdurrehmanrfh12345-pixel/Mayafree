package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: dP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3560dP {
    public static final C3356ca2 a = new PD1(C8429ws.k0);
    public static final C3356ca2 b = new PD1(C8429ws.l0);
    public static final C3356ca2 c = new PD1(C8429ws.m0);
    public static final C3356ca2 d = new PD1(C8429ws.n0);
    public static final C3356ca2 e = new PD1(C8429ws.s0);
    public static final C3356ca2 f = new PD1(C8429ws.o0);
    public static final C3356ca2 g = new PD1(C8429ws.p0);
    public static final C3356ca2 h = new PD1(C8429ws.r0);
    public static final C3356ca2 i = new PD1(C8429ws.q0);
    public static final C3356ca2 j = new PD1(C3309cP.P);
    public static final C3356ca2 k = new PD1(C3309cP.Q);
    public static final C3356ca2 l = new PD1(C3309cP.R);
    public static final C3356ca2 m = new PD1(C3309cP.V);
    public static final C3356ca2 n = new PD1(C3309cP.U);
    public static final C3356ca2 o = new PD1(C3309cP.W);
    public static final C3356ca2 p = new PD1(C3309cP.X);
    public static final C3356ca2 q = new PD1(C3309cP.Y);
    public static final C3356ca2 r = new PD1(C3309cP.Z);
    public static final C3356ca2 s = new PD1(C3309cP.S);
    public static final C4061fP t = AbstractC8466x03.c(C3309cP.T);

    public static final void a(InterfaceC1723Qo1 interfaceC1723Qo1, C8115vc c8115vc, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i2) {
        int i3;
        to.d0(874662829);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? to.g(interfaceC1723Qo1) : to.i(interfaceC1723Qo1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? to.g(c8115vc) : to.i(c8115vc) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 147) == 146 && to.F()) {
            to.V();
        } else {
            C4105fa c4105fa = (C4105fa) interfaceC1723Qo1;
            SD1 a2 = a.a(c4105fa.m4x7e922ef5());
            SD1 a3 = b.a(c4105fa.getAutofill());
            SD1 a4 = c.a(c4105fa.getAutofillTree());
            SD1 a5 = d.a(c4105fa.m5x98bdcad());
            SD1 a6 = f.a(c4105fa.getDensity());
            SD1 a7 = g.a(c4105fa.getFocusOwner());
            SD1 a8 = h.a(c4105fa.getFontLoader());
            a8.f = false;
            SD1 a9 = i.a(c4105fa.getFontFamilyResolver());
            a9.f = false;
            AbstractC8466x03.b(new SD1[]{a2, a3, a4, a5, a6, a7, a8, a9, j.a(c4105fa.getHapticFeedBack()), k.a(c4105fa.getInputModeManager()), l.a(c4105fa.getLayoutDirection()), m.a(c4105fa.getTextInputService()), n.a(c4105fa.getSoftwareKeyboardController()), o.a(c4105fa.getTextToolbar()), p.a(c8115vc), q.a(c4105fa.getViewConfiguration()), r.a(c4105fa.getWindowInfo()), s.a(c4105fa.getPointerIconService()), e.a(c4105fa.getGraphicsContext())}, interfaceC0959Jf0, to, ((i3 >> 3) & 112) | 8);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) interfaceC1723Qo1, (Object) c8115vc, (Object) interfaceC0959Jf0, i2, 14);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
