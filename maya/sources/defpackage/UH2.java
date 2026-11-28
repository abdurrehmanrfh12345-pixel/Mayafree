package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class UH2 extends AbstractC0039Aj0 {
    public static final C6527pF2 i = new C6527pF2("ClientTelemetry.API", new C6035nH2(2), new C7363sb1(18, 0));
    public static final C6527pF2 j = new C6527pF2("ModuleInstall.API", new C6035nH2(3), new C7363sb1(18, 0));

    public C2966b13 c(InterfaceC6412on1... interfaceC6412on1Arr) {
        AbstractC8082vT2.g("Please provide at least one OptionalModuleApi.", interfaceC6412on1Arr.length > 0);
        for (InterfaceC6412on1 interfaceC6412on1 : interfaceC6412on1Arr) {
            AbstractC8082vT2.l(interfaceC6412on1, "Requested API must not be null.");
        }
        C6124ne a = C6124ne.a(Arrays.asList(interfaceC6412on1Arr), false);
        if (a.N.isEmpty()) {
            C0944Jb1 c0944Jb1 = new C0944Jb1(true, 0);
            C2966b13 c2966b13 = new C2966b13();
            c2966b13.h(c0944Jb1);
            return c2966b13;
        }
        C8909yn c8909yn = new C8909yn();
        c8909yn.R = new C3605da0[]{AbstractC3567dQ2.a};
        c8909yn.P = 27301;
        c8909yn.O = false;
        c8909yn.Q = new TH2(this, a, 0);
        return b(0, c8909yn.c());
    }

    public C2966b13 d(C0133Bg2 c0133Bg2) {
        C8909yn c8909yn = new C8909yn();
        c8909yn.P = 0;
        c8909yn.R = new C3605da0[]{AbstractC3066bQ2.a};
        c8909yn.O = false;
        c8909yn.Q = new C9126ze2(c0133Bg2, 12);
        return b(2, c8909yn.c());
    }
}
