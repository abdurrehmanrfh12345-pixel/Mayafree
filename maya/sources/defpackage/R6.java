package defpackage;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class R6 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C8741y7 T;
    public final /* synthetic */ C5738m6 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R6(C8741y7 c8741y7, C5738m6 c5738m6, CS cs) {
        super(2, cs);
        this.T = c8741y7;
        this.U = c5738m6;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((R6) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        R6 r6 = new R6(this.T, this.U, cs);
        r6.S = obj;
        return r6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19, types: [O7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v25, types: [O7] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        O7 o7;
        String str;
        Object obj2;
        JSONArray g;
        J7 j7;
        ?? r3;
        Object a;
        Object j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
            r3 = i;
        }
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            C0070Ar c0070Ar = this.T.a;
            this.S = interfaceC7329sT;
            this.R = 1;
            a = c0070Ar.a(this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r32 = (O7) this.S;
                LX2.c(obj);
                j = obj;
                i = r32;
                rk1 = (String) j;
                r3 = i;
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                str = (String) rk1;
                o7 = r3;
                this.U.k = str;
                this.U.n = true;
                String str2 = (String) this.T.u.a();
                C8741y7 c8741y7 = this.T;
                obj2 = c8741y7.C;
                C5738m6 c5738m6 = this.U;
                synchronized (obj2) {
                    if (o7 != null) {
                        try {
                            if (c8741y7.Y == c5738m6 && !c8741y7.t0 && c5738m6.f.a.get() != 2) {
                                ArrayList arrayList = new ArrayList(c8741y7.H);
                                String obj3 = AbstractC1564Pa2.s0(c8741y7.c0.toString()).toString();
                                if (obj3.length() > 0) {
                                    arrayList.add(c8741y7.b.a("meanwhile", new C1727Qp1("said", obj3)));
                                }
                                String R = SK.R(AbstractC6140ni.v(new String[]{c8741y7.c0(c5738m6.a, true, false), null, c8741y7.I0(c5738m6.a, false)}), "\n\n", null, null, null, 62);
                                if (R.length() == 0) {
                                    R = null;
                                }
                                c5738m6.j = R;
                                c5738m6.k = str;
                                String R2 = SK.R(AbstractC6140ni.v(new String[]{c5738m6.j, str, str2}), "\n\n", null, null, null, 62);
                                g = c8741y7.D.g(arrayList, c5738m6.a, C8741y7.S(c8741y7), c8741y7.o, R2.length() == 0 ? null : R2);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    g = null;
                }
                if (o7 == null || g == null) {
                    C8741y7 c8741y72 = this.T;
                    Object obj4 = c8741y72.C;
                    C5738m6 c5738m62 = this.U;
                    synchronized (obj4) {
                        if (c8741y72.Y == c5738m62) {
                            c8741y72.Y = null;
                        }
                    }
                    this.T.d0(this.U, o7 == null ? "error" : "late", "");
                    return C0589Fq2.a;
                }
                this.U.g = o7.b;
                this.U.h = System.currentTimeMillis();
                this.U.i = str2;
                this.U.o = g;
                try {
                    try {
                        JSONArray d = this.T.R.d();
                        C5738m6 c5738m63 = this.U;
                        j7 = O7.j(o7, g, d, (OL) c5738m63.d, 0, true, new O6(c5738m63, 1), new O6(c5738m63, 2), 8);
                    } finally {
                        this.U.d.g(null);
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th3) {
                    H7 h7 = new H7(EnumC5044jK0.W, "exception: ".concat(th3.getClass().getSimpleName()), null, 0, null, null, 60);
                    this.U.d.g(null);
                    j7 = h7;
                }
                if ((j7 instanceof H7) && this.U.f.a.get() == 0) {
                    C8741y7 c8741y73 = this.T;
                    Object obj5 = c8741y73.C;
                    C5738m6 c5738m64 = this.U;
                    synchronized (obj5) {
                        if (c8741y73.Y == c5738m64) {
                            c8741y73.Y = null;
                        }
                    }
                    H7 h72 = (H7) j7;
                    this.T.d0(this.U, h72.a == EnumC5044jK0.e0 ? "busy" : "error", h72.b);
                }
                this.U.f.e.h0(j7);
                return C0589Fq2.a;
            }
            LX2.c(obj);
            a = obj;
        }
        ?? r33 = (O7) a;
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.T.v;
        if (interfaceC0959Jf0 != null) {
            String str3 = this.U.a;
            this.S = r33;
            this.R = 2;
            j = interfaceC0959Jf0.j(str3, this);
            i = r33;
            if (j == enumC7579tT) {
                return enumC7579tT;
            }
            rk1 = (String) j;
            r3 = i;
            if (rk1 instanceof RK1) {
            }
            str = (String) rk1;
            o7 = r3;
            this.U.k = str;
            this.U.n = true;
            String str22 = (String) this.T.u.a();
            C8741y7 c8741y74 = this.T;
            obj2 = c8741y74.C;
            C5738m6 c5738m65 = this.U;
            synchronized (obj2) {
            }
        } else {
            o7 = r33;
            str = null;
            this.U.k = str;
            this.U.n = true;
            String str222 = (String) this.T.u.a();
            C8741y7 c8741y742 = this.T;
            obj2 = c8741y742.C;
            C5738m6 c5738m652 = this.U;
            synchronized (obj2) {
            }
        }
    }
}
