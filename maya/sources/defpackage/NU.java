package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class NU implements InterfaceC1151Lb0 {
    public static final NU O = new NU(0);
    public static final NU P = new NU(1);
    public final /* synthetic */ int N;

    public /* synthetic */ NU(int i) {
        this.N = i;
    }

    @Override // defpackage.InterfaceC1151Lb0
    public final Object n(Object obj, CS cs) {
        Object rk1;
        Object rk12;
        Object rk13;
        Object rk14;
        Object rk15;
        Object rk16;
        Object rk17;
        Object rk18;
        switch (this.N) {
            case 0:
                return C0589Fq2.a;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    C7780uG2 c7780uG2 = C7780uG2.a;
                    Set set = C7780uG2.b;
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    if (SK.D(set, mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null)) {
                        c7780uG2.b();
                    }
                } else {
                    synchronized (C7780uG2.a) {
                        F82 f82 = C7780uG2.d;
                        if (f82 != null) {
                            C7780uG2.d = null;
                            f82.g(null);
                            W5.c("YT ad skipper stopped: Maya is off");
                        }
                    }
                }
                return C0589Fq2.a;
            case 2:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                C3299cM1 c3299cM1 = (C3299cM1) c1727Qp1.N;
                String str = (String) c1727Qp1.O;
                M92 m92 = CA.h;
                if (c3299cM1 != null && TX2.b(c3299cM1.b, "carrom") && str != null && str.length() != 0) {
                    try {
                        rk1 = AbstractC2851aZ2.c(c3299cM1, str);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    r6 = (ZA) (rk1 instanceof RK1 ? null : rk1);
                }
                m92.i(r6);
                return C0589Fq2.a;
            case 3:
                C4950ix1 c4950ix1 = (C4950ix1) obj;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                try {
                    CA.a(c4950ix1);
                    rk12 = c0589Fq2;
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Throwable a = SK1.a(rk12);
                if (a != null) {
                    CA ca = CA.a;
                    CA.m("event failed ".concat(a.getClass().getSimpleName()));
                }
                return c0589Fq2;
            case 4:
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
                C3299cM1 c3299cM12 = (C3299cM1) c1727Qp12.N;
                String str2 = (String) c1727Qp12.O;
                M92 m922 = KE.j;
                if (c3299cM12 != null && TX2.b(c3299cM12.b, "chess") && str2 != null && str2.length() != 0) {
                    try {
                        rk13 = EZ2.b(c3299cM12, str2);
                    } catch (Throwable th3) {
                        rk13 = new RK1(th3);
                    }
                    r6 = (PE) (rk13 instanceof RK1 ? null : rk13);
                }
                m922.i(r6);
                return C0589Fq2.a;
            case 5:
                C4950ix1 c4950ix12 = (C4950ix1) obj;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                try {
                    KE.b(c4950ix12);
                    rk14 = c0589Fq22;
                } catch (Throwable th4) {
                    rk14 = new RK1(th4);
                }
                Throwable a2 = SK1.a(rk14);
                if (a2 != null) {
                    KE ke = KE.a;
                    KE.p("event failed ".concat(a2.getClass().getSimpleName()));
                }
                return c0589Fq22;
            case 6:
                try {
                    KE.a((List) obj);
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            case 7:
                C1727Qp1 c1727Qp13 = (C1727Qp1) obj;
                C3299cM1 c3299cM13 = (C3299cM1) c1727Qp13.N;
                String str3 = (String) c1727Qp13.O;
                M92 m923 = KN0.g;
                if (c3299cM13 != null && TX2.b(c3299cM13.b, "ludo") && str3 != null && str3.length() != 0) {
                    try {
                        rk15 = AbstractC5717m03.j(c3299cM13, str3);
                    } catch (Throwable th5) {
                        rk15 = new RK1(th5);
                    }
                    r6 = (C3306cO0) (rk15 instanceof RK1 ? null : rk15);
                }
                m923.i(r6);
                return C0589Fq2.a;
            case 8:
                C4950ix1 c4950ix13 = (C4950ix1) obj;
                C0589Fq2 c0589Fq23 = C0589Fq2.a;
                try {
                    KN0.a(c4950ix13);
                    rk16 = c0589Fq23;
                } catch (Throwable th6) {
                    rk16 = new RK1(th6);
                }
                Throwable a3 = SK1.a(rk16);
                if (a3 != null) {
                    KN0 kn0 = KN0.a;
                    KN0.p("event failed ".concat(a3.getClass().getSimpleName()));
                }
                return c0589Fq23;
            case 9:
                C1727Qp1 c1727Qp14 = (C1727Qp1) obj;
                C3299cM1 c3299cM14 = (C3299cM1) c1727Qp14.N;
                String str4 = (String) c1727Qp14.O;
                M92 m924 = C3479d42.f;
                if (c3299cM14 != null && TX2.b(c3299cM14.b, "snakes") && str4 != null && str4.length() != 0) {
                    try {
                        rk17 = AbstractC4214g03.d(c3299cM14, str4);
                    } catch (Throwable th7) {
                        rk17 = new RK1(th7);
                    }
                    r6 = (C7482t42) (rk17 instanceof RK1 ? null : rk17);
                }
                m924.i(r6);
                return C0589Fq2.a;
            default:
                C4950ix1 c4950ix14 = (C4950ix1) obj;
                C0589Fq2 c0589Fq24 = C0589Fq2.a;
                try {
                    C3479d42.a(c4950ix14);
                    rk18 = c0589Fq24;
                } catch (Throwable th8) {
                    rk18 = new RK1(th8);
                }
                Throwable a4 = SK1.a(rk18);
                if (a4 != null) {
                    C3479d42 c3479d42 = C3479d42.a;
                    C3479d42.l("event failed ".concat(a4.getClass().getSimpleName()));
                }
                return c0589Fq24;
        }
    }
}
