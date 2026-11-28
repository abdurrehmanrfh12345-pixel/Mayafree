package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: Vg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2212Vg2 {
    public static final C2212Vg2 a = new Object();
    public static final C4625he1 b = SN2.a();
    public static final M92 c;
    public static final M92 d;
    public static volatile boolean e;
    public static boolean f;

    /* JADX WARN: Type inference failed for: r0v0, types: [Vg2, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(H30.N);
        c = b2;
        d = b2;
    }

    public static UJ0 c(C2420Xg2 c2420Xg2) {
        UJ0 uj0;
        synchronized (c2420Xg2) {
            try {
                C0549Fg2 i = c2420Xg2.k.i(SystemClock.elapsedRealtime() - c2420Xg2.j);
                long j = c2420Xg2.i;
                String str = c2420Xg2.c.N;
                String str2 = c2420Xg2.x;
                List list = (List) c2420Xg2.A.getValue();
                String b2 = AbstractC8232w42.b(c2420Xg2.B);
                String lowerCase = AbstractC2628Zg2.m(c2420Xg2.C).toLowerCase(Locale.ROOT);
                Integer num = c2420Xg2.m;
                Long l = c2420Xg2.n;
                long j2 = c2420Xg2.i;
                C9204zy0 v = BU2.v(0, i.a());
                ArrayList arrayList = new ArrayList(UK.t(v, 10));
                C8954yy0 it = v.iterator();
                while (it.P) {
                    arrayList.add(i.c(it.a()));
                }
                uj0 = new UJ0(j, str, str2, list, b2, lowerCase, num, l, j2, arrayList, (List) ((C1727Qp1) c2420Xg2.z.getValue()).O, i.e);
            } catch (Throwable th) {
                throw th;
            }
        }
        return uj0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r2 == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d A[Catch: all -> 0x00b0, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:26:0x006f, B:32:0x007d), top: B:25:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r11v0, types: [UJ0] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [ee1] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CS cs, UJ0 uj0, Context context) {
        C1796Rg2 c1796Rg2;
        EnumC7579tT enumC7579tT;
        int i;
        C4625he1 c4625he1;
        UJ0 uj02;
        Object h;
        Context context2;
        UJ0 uj03;
        InterfaceC3872ee1 interfaceC3872ee1;
        LV lv;
        C1900Sg2 c1900Sg2;
        try {
            try {
                if (cs instanceof C1796Rg2) {
                    c1796Rg2 = (C1796Rg2) cs;
                    int i2 = c1796Rg2.V;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c1796Rg2.V = i2 - Integer.MIN_VALUE;
                        Object obj = c1796Rg2.T;
                        enumC7579tT = EnumC7579tT.N;
                        i = c1796Rg2.V;
                        C0589Fq2 c0589Fq2 = C0589Fq2.a;
                        if (i != 0) {
                            LX2.c(obj);
                            c4625he1 = b;
                            c1796Rg2.Q = context;
                            c1796Rg2.R = uj0;
                            c1796Rg2.S = c4625he1;
                            c1796Rg2.V = 1;
                            uj02 = uj0;
                            if (c4625he1.d(c1796Rg2, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    interfaceC3872ee1 = (InterfaceC3872ee1) c1796Rg2.Q;
                                    LX2.c(obj);
                                    ((C4625he1) interfaceC3872ee1).f(null);
                                    return c0589Fq2;
                                }
                                interfaceC3872ee1 = c1796Rg2.S;
                                uj03 = c1796Rg2.R;
                                context2 = (Context) c1796Rg2.Q;
                                LX2.c(obj);
                                lv = AbstractC7349sY.b;
                                c1900Sg2 = new C1900Sg2(null, uj03, context2);
                                c1796Rg2.Q = interfaceC3872ee1;
                                c1796Rg2.R = null;
                                c1796Rg2.S = null;
                                c1796Rg2.V = 3;
                                if (KX2.h(lv, c1900Sg2, c1796Rg2) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c0589Fq2;
                            }
                            ?? r11 = c1796Rg2.S;
                            UJ0 uj04 = c1796Rg2.R;
                            Context context3 = (Context) c1796Rg2.Q;
                            LX2.c(obj);
                            c4625he1 = r11;
                            uj02 = uj04;
                            context = context3;
                        }
                        c1796Rg2.Q = context;
                        c1796Rg2.R = uj02;
                        c1796Rg2.S = c4625he1;
                        c1796Rg2.V = 2;
                        if (!e) {
                            h = KX2.h(AbstractC7349sY.b, new C2108Ug2(context, null), c1796Rg2);
                        }
                        h = c0589Fq2;
                        if (h != enumC7579tT) {
                            return enumC7579tT;
                        }
                        context2 = context;
                        uj03 = uj02;
                        interfaceC3872ee1 = c4625he1;
                        lv = AbstractC7349sY.b;
                        c1900Sg2 = new C1900Sg2(null, uj03, context2);
                        c1796Rg2.Q = interfaceC3872ee1;
                        c1796Rg2.R = null;
                        c1796Rg2.S = null;
                        c1796Rg2.V = 3;
                        if (KX2.h(lv, c1900Sg2, c1796Rg2) == enumC7579tT) {
                        }
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return c0589Fq2;
                    }
                }
                c1796Rg2.Q = context;
                c1796Rg2.R = uj02;
                c1796Rg2.S = c4625he1;
                c1796Rg2.V = 2;
                if (!e) {
                }
                h = c0589Fq2;
                if (h != enumC7579tT) {
                }
            } catch (Throwable th) {
                uj0 = c4625he1;
                th = th;
                ((C4625he1) uj0).f(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        c1796Rg2 = new C1796Rg2(this, cs);
        Object obj2 = c1796Rg2.T;
        enumC7579tT = EnumC7579tT.N;
        i = c1796Rg2.V;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        if (r9 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:24:0x0059, B:30:0x0065), top: B:23:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, CS cs) {
        C2004Tg2 c2004Tg2;
        EnumC7579tT enumC7579tT;
        int i;
        C4625he1 c4625he1;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        Object h;
        try {
            if (cs instanceof C2004Tg2) {
                c2004Tg2 = (C2004Tg2) cs;
                int i2 = c2004Tg2.U;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c2004Tg2.U = i2 - Integer.MIN_VALUE;
                    Object obj = c2004Tg2.S;
                    enumC7579tT = EnumC7579tT.N;
                    i = c2004Tg2.U;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i != 0) {
                        LX2.c(obj);
                        c4625he1 = b;
                        c2004Tg2.Q = context;
                        c2004Tg2.R = c4625he1;
                        c2004Tg2.U = 1;
                        if (c4625he1.d(c2004Tg2, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c2004Tg2.Q;
                            try {
                                LX2.c(obj);
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c0589Fq2;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = c2004Tg2.R;
                        Context context2 = (Context) c2004Tg2.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                        context = context2;
                    }
                    c2004Tg2.Q = c4625he1;
                    c2004Tg2.R = null;
                    c2004Tg2.U = 2;
                    if (!e) {
                        h = KX2.h(AbstractC7349sY.b, new C2108Ug2(context, null), c2004Tg2);
                    }
                    h = c0589Fq2;
                    if (h != enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC3872ee1 = c4625he1;
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return c0589Fq2;
                }
            }
            c2004Tg2.Q = c4625he1;
            c2004Tg2.R = null;
            c2004Tg2.U = 2;
            if (!e) {
            }
            h = c0589Fq2;
            if (h != enumC7579tT) {
            }
        } catch (Throwable th3) {
            C4625he1 c4625he13 = c4625he1;
            th = th3;
            interfaceC3872ee1 = c4625he13;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c2004Tg2 = new C2004Tg2(this, cs);
        Object obj2 = c2004Tg2.S;
        enumC7579tT = EnumC7579tT.N;
        i = c2004Tg2.U;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
    }
}
