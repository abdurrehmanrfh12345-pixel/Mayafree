package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* renamed from: xU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8583xU {
    public Context a;

    public C8583xU(Context context, int i) {
        switch (i) {
            case 2:
                this.a = context.getApplicationContext();
                return;
            default:
                this.a = context;
                return;
        }
    }

    public static final C0144Bj1 a(C8583xU c8583xU, InterfaceC8645xj1 interfaceC8645xj1) {
        c8583xU.getClass();
        return new C0144Bj1(interfaceC8645xj1.a().c, interfaceC8645xj1.b());
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, yU] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, ol] */
    public C8833yU b() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        ?? obj = new Object();
        obj.N = BZ.a(HJ2.a);
        C2711a1 c2711a1 = new C2711a1(context);
        obj.O = c2711a1;
        obj.P = BZ.a(new C4275gF2(11, c2711a1, new MT(c2711a1, 0)));
        TD1 a = BZ.a(new JM1(new MT(obj.O, 1)));
        obj.Q = a;
        C0123Be0 c0123Be0 = new C0123Be0(26);
        C2711a1 c2711a12 = obj.O;
        JM1 jm1 = new JM1(c2711a12, a, c0123Be0);
        TD1 td1 = obj.N;
        TD1 td12 = obj.P;
        TV tv = new TV(td1, td12, jm1, a, a);
        C1310Mp0 c1310Mp0 = UP2.a;
        ?? obj2 = new Object();
        obj2.N = c2711a12;
        obj2.O = td12;
        obj2.P = a;
        obj2.Q = jm1;
        obj2.R = td1;
        obj2.S = a;
        obj2.T = c1310Mp0;
        obj.R = BZ.a(new TV(tv, obj2, new JM1(td1, a, jm1, a)));
        return obj;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(35:1|(2:2|3)|(4:93|(1:95)|96|(32:98|6|(1:8)|9|10|11|12|(1:14)|15|16|17|18|(1:20)|21|22|23|24|(1:26)|27|(1:29)(1:83)|(2:31|(9:33|34|35|(3:37|(3:43|(3:46|(2:48|49)(1:50)|44)|51)(1:41)|42)(0)|52|53|(1:55)|56|(2:77|78)(4:62|(3:64|(1:66)(2:71|(1:73)(2:74|75))|67)(1:76)|68|69)))|82|34|35|(0)(0)|52|53|(0)|56|(0)|77|78))|5|6|(0)|9|10|11|12|(0)|15|16|17|18|(0)|21|22|23|24|(0)|27|(0)(0)|(0)|82|34|35|(0)(0)|52|53|(0)|56|(0)|77|78) */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00f1, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0086, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0087, code lost:
    
        r5 = new defpackage.RK1(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0065, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0066, code lost:
    
        r3 = new defpackage.RK1(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x004a, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x004b, code lost:
    
        r3 = new defpackage.RK1(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0 A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00ae, B:37:0x00c0, B:39:0x00c6, B:43:0x00cd, B:44:0x00d1, B:46:0x00d7, B:52:0x00eb), top: B:34:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0106 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC0040Aj1 c() {
        Object rk1;
        EnumC2336Wl2 enumC2336Wl2;
        Object rk12;
        boolean booleanValue;
        Object rk13;
        boolean z;
        Object rk14;
        String j;
        String str;
        Context context;
        HQ1 hq1;
        boolean z2 = true;
        try {
            C1080Kj1 c1080Kj1 = C1080Kj1.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (C1080Kj1.c(this.a).length() != 0) {
            if (!C1080Kj1.b) {
                C1080Kj1.h(this.a);
            }
            C5654ll1 e = C1080Kj1.e(this.a);
            if (e != null) {
                rk1 = new H40(e.a, e.b);
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                J40 j40 = (J40) rk1;
                Object rk15 = C4536hI0.w.r(this.a).u();
                enumC2336Wl2 = (EnumC2336Wl2) (rk15 instanceof RK1 ? null : rk15);
                rk12 = Boolean.valueOf(AbstractC3211c03.a(this.a));
                Object obj = Boolean.TRUE;
                if (rk12 instanceof RK1) {
                    rk12 = obj;
                }
                booleanValue = ((Boolean) rk12).booleanValue();
                rk13 = Boolean.valueOf(SO2.f(this.a) instanceof C0564Fk1);
                Object obj2 = Boolean.TRUE;
                if (rk13 instanceof RK1) {
                    rk13 = obj2;
                }
                boolean booleanValue2 = ((Boolean) rk13).booleanValue();
                boolean z3 = j40 == null;
                if (enumC2336Wl2 != null) {
                    Set set = AbstractC1508Om2.a;
                    if (!AbstractC1508Om2.a(enumC2336Wl2, EnumC8263wC1.S)) {
                        z = true;
                        C0048Al1 c0048Al1 = C0048Al1.a;
                        context = this.a;
                        hq1 = C0048Al1.b;
                        if (!(C0048Al1.j(C0048Al1.p(context, hq1), hq1) instanceof C2643Zk1)) {
                            List<HQ1> list = C0048Al1.c;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                for (HQ1 hq12 : list) {
                                    if (C0048Al1.j(C0048Al1.p(context, hq12), hq12) instanceof C2643Zk1) {
                                        break;
                                    }
                                }
                            }
                            z2 = false;
                        }
                        rk14 = Boolean.valueOf(z2);
                        Object obj3 = Boolean.FALSE;
                        if (rk14 instanceof RK1) {
                            rk14 = obj3;
                        }
                        boolean booleanValue3 = ((Boolean) rk14).booleanValue();
                        if (!booleanValue || booleanValue2 || (!z3 && (z || !booleanValue3))) {
                            return C9145zj1.a;
                        }
                        if (j40 != null) {
                            String b = j40.b();
                            if (j40 instanceof I40) {
                                str = ((I40) j40).a.h;
                            } else {
                                if (!(j40 instanceof H40)) {
                                    throw new RuntimeException();
                                }
                                C0920Iv1 c0920Iv1 = ((H40) j40).a;
                                str = "plain-" + c0920Iv1.g + "-" + c0920Iv1.c.size();
                            }
                            j = AbstractC3830eU.k("own:", b, ":", str);
                        } else {
                            C1080Kj1 c1080Kj12 = C1080Kj1.a;
                            C0048Al1 c0048Al12 = C0048Al1.a;
                            HQ1 g = C0048Al1.g();
                            j = AbstractC3830eU.j(g.a, ":", g.h);
                        }
                        return new C8895yj1(j);
                    }
                }
                z = false;
                C0048Al1 c0048Al13 = C0048Al1.a;
                context = this.a;
                hq1 = C0048Al1.b;
                if (!(C0048Al1.j(C0048Al1.p(context, hq1), hq1) instanceof C2643Zk1)) {
                }
                rk14 = Boolean.valueOf(z2);
                Object obj32 = Boolean.FALSE;
                if (rk14 instanceof RK1) {
                }
                boolean booleanValue32 = ((Boolean) rk14).booleanValue();
                if (booleanValue) {
                }
                return C9145zj1.a;
            }
        }
        rk1 = null;
        if (rk1 instanceof RK1) {
        }
        J40 j402 = (J40) rk1;
        Object rk152 = C4536hI0.w.r(this.a).u();
        enumC2336Wl2 = (EnumC2336Wl2) (rk152 instanceof RK1 ? null : rk152);
        rk12 = Boolean.valueOf(AbstractC3211c03.a(this.a));
        Object obj4 = Boolean.TRUE;
        if (rk12 instanceof RK1) {
        }
        booleanValue = ((Boolean) rk12).booleanValue();
        rk13 = Boolean.valueOf(SO2.f(this.a) instanceof C0564Fk1);
        Object obj22 = Boolean.TRUE;
        if (rk13 instanceof RK1) {
        }
        boolean booleanValue22 = ((Boolean) rk13).booleanValue();
        if (j402 == null) {
        }
        if (enumC2336Wl2 != null) {
        }
        z = false;
        C0048Al1 c0048Al132 = C0048Al1.a;
        context = this.a;
        hq1 = C0048Al1.b;
        if (!(C0048Al1.j(C0048Al1.p(context, hq1), hq1) instanceof C2643Zk1)) {
        }
        rk14 = Boolean.valueOf(z2);
        Object obj322 = Boolean.FALSE;
        if (rk14 instanceof RK1) {
        }
        boolean booleanValue322 = ((Boolean) rk14).booleanValue();
        if (booleanValue) {
        }
        return C9145zj1.a;
    }
}
