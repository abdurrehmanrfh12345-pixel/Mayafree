package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* renamed from: uQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7820uQ2 {
    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1227321729);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            PU2.a(false, interfaceC0439Ef0, to, (i2 << 3) & 112, 1);
            to.b0(-527243512);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Object obj = C6425oq2.a;
                C3180bt0 c3180bt0 = EnumC5425kq2.O;
                String a = C6425oq2.a(context);
                c3180bt0.getClass();
                Q = AbstractC6217o03.g(C3180bt0.h(a), C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-527241190, to, false);
            if (k == c0767Hj0) {
                Object obj2 = C6425oq2.a;
                k = C6425oq2.e(context);
                to.l0(k);
            }
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(164522359, to, new C8225w3(interfaceC0439Ef0, (EnumC5425kq2) k, interfaceC1367Nd1, context, 22)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 21, interfaceC0439Ef0);
        }
    }

    public static final void b(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, EnumC5425kq2 enumC5425kq2) {
        Object rk1;
        interfaceC1367Nd1.setValue(enumC5425kq2);
        Object obj = C6425oq2.a;
        synchronized (C6425oq2.a) {
            C6425oq2.d(context);
            try {
                SharedPreferences.Editor edit = C6425oq2.g(context).edit();
                if (enumC5425kq2 == null) {
                    edit.remove("ui_choice");
                } else {
                    edit.putString("ui_choice", enumC5425kq2.N);
                }
                edit.apply();
            } catch (Throwable unused) {
            }
            Object obj2 = C6425oq2.a;
            try {
                rk1 = C6425oq2.g(context).getString("conversation_language", null);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            String str = (String) rk1;
            M92 m92 = C6425oq2.d;
            Object obj3 = C6425oq2.a;
            EnumC5425kq2 h = C6425oq2.h(enumC5425kq2 != null ? enumC5425kq2.N : null, str);
            m92.getClass();
            m92.j(null, h);
        }
    }

    public static void c(InterfaceC2712a10 interfaceC2712a10, AbstractC3661do1 abstractC3661do1, long j) {
        InterfaceC5424kq1 interfaceC5424kq1;
        C1770Ra0 c1770Ra0 = C1770Ra0.a;
        if (abstractC3661do1 instanceof C3161bo1) {
            WF1 wf1 = ((C3161bo1) abstractC3661do1).a;
            interfaceC2712a10.S(j, HO2.a(wf1.a, wf1.b), KZ2.a(wf1.g(), wf1.d()), 1.0f, c1770Ra0, null, 3);
            return;
        }
        if (abstractC3661do1 instanceof C3411co1) {
            C3411co1 c3411co1 = (C3411co1) abstractC3661do1;
            interfaceC5424kq1 = c3411co1.b;
            if (interfaceC5424kq1 == null) {
                C5804mM1 c5804mM1 = c3411co1.a;
                float b = AbstractC4579hT.b(c5804mM1.h);
                interfaceC2712a10.P(j, HO2.a(c5804mM1.a, c5804mM1.b), KZ2.a(c5804mM1.b(), c5804mM1.a()), AbstractC7583tU.a(b, b), c1770Ra0, 1.0f, null, 3);
                return;
            }
        } else {
            if (!(abstractC3661do1 instanceof C2910ao1)) {
                throw new RuntimeException();
            }
            interfaceC5424kq1 = ((C2910ao1) abstractC3661do1).a;
        }
        interfaceC2712a10.g0(interfaceC5424kq1, j, 1.0f, c1770Ra0, null, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x002f, B:14:0x0058, B:19:0x006d, B:21:0x0075, B:32:0x0047, B:35:0x0052), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r0v2, types: [Sb0, CS] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r10v11, types: [at] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r2v1, types: [Lb0] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v5, types: [jF1] */
    /* JADX WARN: Type inference failed for: r8v7, types: [jF1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0087 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(InterfaceC1151Lb0 interfaceC1151Lb0, SC1 sc1, boolean z, CS cs) {
        ?? r0;
        int i;
        SC1 sc12;
        C2928at c2928at;
        ?? r2;
        ?? r10;
        Object b;
        try {
            if (cs instanceof C1878Sb0) {
                C1878Sb0 c1878Sb0 = (C1878Sb0) cs;
                int i2 = c1878Sb0.V;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c1878Sb0.V = i2 - Integer.MIN_VALUE;
                    r0 = c1878Sb0;
                    Object obj = r0.U;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = r0.V;
                    if (i != 0) {
                        LX2.c(obj);
                        if (interfaceC1151Lb0 instanceof C1089Kl2) {
                            throw ((C1089Kl2) interfaceC1151Lb0).N;
                        }
                        C2928at it = sc1.Q.iterator();
                        sc1 = sc1;
                        r10 = it;
                        r0.Q = interfaceC1151Lb0;
                        r0.R = sc1;
                        r0.S = r10;
                        r0.T = z;
                        r0.V = 1;
                        b = r10.b(r0);
                        if (b == enumC7579tT) {
                        }
                    } else if (i == 1) {
                        z = r0.T;
                        c2928at = r0.S;
                        ?? r8 = r0.R;
                        InterfaceC1151Lb0 interfaceC1151Lb02 = r0.Q;
                        LX2.c(obj);
                        r2 = interfaceC1151Lb02;
                        sc12 = r8;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = r0.T;
                        c2928at = r0.S;
                        ?? r82 = r0.R;
                        InterfaceC1151Lb0 interfaceC1151Lb03 = r0.Q;
                        LX2.c(obj);
                        InterfaceC1151Lb0 interfaceC1151Lb04 = interfaceC1151Lb03;
                        SC1 sc13 = r82;
                        r10 = c2928at;
                        interfaceC1151Lb0 = interfaceC1151Lb04;
                        sc1 = sc13;
                        r0.Q = interfaceC1151Lb0;
                        r0.R = sc1;
                        r0.S = r10;
                        r0.T = z;
                        r0.V = 1;
                        b = r10.b(r0);
                        if (b == enumC7579tT) {
                            return enumC7579tT;
                        }
                        r2 = interfaceC1151Lb0;
                        c2928at = r10;
                        obj = b;
                        sc12 = sc1;
                        if (((Boolean) obj).booleanValue()) {
                            if (z) {
                                sc12.g(null);
                            }
                            return C0589Fq2.a;
                        }
                        Object c = c2928at.c();
                        r0.Q = r2;
                        r0.R = sc12;
                        r0.S = c2928at;
                        r0.T = z;
                        r0.V = 2;
                        Object n = r2.n(c, r0);
                        interfaceC1151Lb04 = r2;
                        sc13 = sc12;
                        if (n == enumC7579tT) {
                            return enumC7579tT;
                        }
                        r10 = c2928at;
                        interfaceC1151Lb0 = interfaceC1151Lb04;
                        sc1 = sc13;
                        r0.Q = interfaceC1151Lb0;
                        r0.R = sc1;
                        r0.S = r10;
                        r0.T = z;
                        r0.V = 1;
                        b = r10.b(r0);
                        if (b == enumC7579tT) {
                        }
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    sc1.g(cancellationException);
                }
                throw th2;
            }
        }
        r0 = new DS(cs);
        Object obj2 = r0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = r0.V;
    }

    public static final String g(EnumC5425kq2 enumC5425kq2) {
        String str;
        Object obj;
        String str2;
        int ordinal = enumC5425kq2.ordinal();
        if (ordinal == 0) {
            return "Hinglish";
        }
        if (ordinal == 1) {
            str = "en";
        } else if (ordinal == 2) {
            str = "hi";
        } else if (ordinal == 3) {
            str = "bn";
        } else if (ordinal == 4) {
            str = "ur";
        } else {
            if (ordinal != 5) {
                throw new RuntimeException();
            }
            str = "ne";
        }
        IW1.g.getClass();
        Iterator it = IW1.T0.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C7266sD0) obj).a, str)) {
                break;
            }
        }
        C7266sD0 c7266sD0 = (C7266sD0) obj;
        return (c7266sD0 == null || (str2 = c7266sD0.b) == null) ? enumC5425kq2.name() : str2;
    }

    public Object e(Class cls) {
        UD1 f = f(cls);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    public abstract UD1 f(Class cls);

    public Set h(Class cls) {
        return (Set) i(cls).get();
    }

    public abstract UD1 i(Class cls);
}
