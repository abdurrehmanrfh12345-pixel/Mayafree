package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class L3 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 3;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L3(C7032rH0 c7032rH0, boolean z, MD2 md2, C8900yk2 c8900yk2, C0669Gk2 c0669Gk2, InterfaceC8641xi1 interfaceC8641xi1) {
        super(1);
        this.Q = c7032rH0;
        this.P = z;
        this.R = md2;
        this.S = c8900yk2;
        this.T = c0669Gk2;
        this.U = interfaceC8641xi1;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C1708Qk2 c1708Qk2;
        GD0 gd0;
        GD0 gd02;
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                ((InterfaceC1367Nd1) this.S).setValue(bool);
                boolean z = this.P;
                if (z) {
                    ((InterfaceC1367Nd1) this.T).setValue(bool);
                }
                KX2.d((InterfaceC7329sT) this.Q, null, 0, new K3((IW1) this.U, booleanValue, z, null), 3);
                if (booleanValue) {
                    Context context = (Context) this.R;
                    if (!Settings.canDrawOverlays(context)) {
                        try {
                            context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                        } catch (Throwable unused) {
                        }
                    }
                }
                return C0589Fq2.a;
            case 1:
                GD0 gd03 = (GD0) obj;
                C7032rH0 c7032rH0 = (C7032rH0) this.Q;
                c7032rH0.h = gd03;
                C2436Xk2 d = c7032rH0.d();
                if (d != null) {
                    d.b = gd03;
                }
                if (this.P) {
                    EnumC2438Xl0 a = c7032rH0.a();
                    EnumC2438Xl0 enumC2438Xl0 = EnumC2438Xl0.O;
                    C3419cq1 c3419cq1 = c7032rH0.o;
                    C0669Gk2 c0669Gk2 = (C0669Gk2) this.T;
                    C8900yk2 c8900yk2 = (C8900yk2) this.S;
                    if (a == enumC2438Xl0) {
                        if (((Boolean) c7032rH0.l.getValue()).booleanValue() && ((ND2) ((MD2) this.R)).a()) {
                            c8900yk2.t();
                        } else {
                            c8900yk2.m();
                        }
                        c7032rH0.m.setValue(Boolean.valueOf(AbstractC6063nO2.b(c8900yk2, true)));
                        c7032rH0.n.setValue(Boolean.valueOf(AbstractC6063nO2.b(c8900yk2, false)));
                        c3419cq1.setValue(Boolean.valueOf(C4904il2.b(c0669Gk2.b)));
                    } else if (c7032rH0.a() == EnumC2438Xl0.P) {
                        c3419cq1.setValue(Boolean.valueOf(AbstractC6063nO2.b(c8900yk2, true)));
                    }
                    AbstractC1417Nq.j(c7032rH0, c0669Gk2, (InterfaceC8641xi1) this.U);
                    C2436Xk2 d2 = c7032rH0.d();
                    if (d2 != null && (c1708Qk2 = c7032rH0.e) != null && c7032rH0.b() && (gd0 = d2.b) != null && gd0.I() && (gd02 = d2.c) != null) {
                        C0121Bd2 c0121Bd2 = new C0121Bd2(gd0, 3);
                        WF1 i = AbstractC3312cP2.i(gd0);
                        WF1 N = gd0.N(gd02, false);
                        if (TX2.b((C1708Qk2) c1708Qk2.a.b.get(), c1708Qk2)) {
                            c1708Qk2.b.h((C0669Gk2) this.T, (InterfaceC8641xi1) this.U, d2.a, c0121Bd2, i, N);
                        }
                    }
                }
                return C0589Fq2.a;
            case 2:
                C9099zY c9099zY = (C9099zY) obj;
                final ?? obj2 = new Object();
                final ZB1 e = new C1322Ms0(2).e();
                C1322Ms0 c1322Ms0 = new C1322Ms0(0);
                c1322Ms0.f();
                c1322Ms0.g();
                final C1634Ps0 c = c1322Ms0.c();
                if (this.P) {
                    Context context2 = (Context) this.R;
                    final RunnableC3508dC b = EC1.b(context2);
                    final ExecutorService executorService = (ExecutorService) this.S;
                    final C1 c1 = (C1) ((InterfaceC0543Ff0) this.U);
                    final C6264oC1 c6264oC1 = (C6264oC1) this.Q;
                    final InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) this.T;
                    b.a(new Runnable() { // from class: p80
                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = b;
                            UG1 ug1 = obj2;
                            ZB1 zb1 = e;
                            C6264oC1 c6264oC12 = c6264oC1;
                            C1634Ps0 c1634Ps0 = c;
                            ExecutorService executorService2 = executorService;
                            InterfaceC9036zI0 interfaceC9036zI02 = interfaceC9036zI0;
                            InterfaceC0543Ff0 interfaceC0543Ff0 = c1;
                            try {
                                EC1 ec1 = (EC1) interfaceFutureC8790yJ0.get();
                                ug1.N = ec1;
                                zb1.E(c6264oC12.getSurfaceProvider());
                                c1634Ps0.F(executorService2, new C3990f70((C1) interfaceC0543Ff0, 1));
                                ec1.d(zb1, c1634Ps0);
                                ec1.a(interfaceC9036zI02, C6204ny.b, zb1, c1634Ps0);
                            } catch (Exception e2) {
                                File file = W5.a;
                                String simpleName = e2.getClass().getSimpleName();
                                String message = e2.getMessage();
                                IB0.l("FACELOCK bind failed ", simpleName, ": ", message != null ? AbstractC1564Pa2.p0(120, message) : null);
                            }
                        }
                    }, RQ2.c(context2));
                }
                return new C4241g70(c, c9099zY, obj2, e, 1);
            default:
                C9024zF0 c9024zF0 = (C9024zF0) obj;
                for (Z40 z40 : (List) this.Q) {
                    boolean z2 = z40 instanceof Y40;
                    C6655pl2 c6655pl2 = (C6655pl2) this.T;
                    if (z2) {
                        C9024zF0.o(c9024zF0, AbstractC4244g8.j("m", ((Y40) z40).b.a), new C5802mM(new C3726e4(28, (Y40) z40, c6655pl2), true, 1229645131), 2);
                    } else if (z40 instanceof X40) {
                        C3134bh2 c3134bh2 = ((X40) z40).b;
                        boolean b2 = TX2.b(((Map) this.S).get(Integer.valueOf(c3134bh2.a)), Boolean.TRUE);
                        StringBuilder sb = new StringBuilder("h");
                        int i2 = c3134bh2.a;
                        sb.append(i2);
                        C9024zF0.o(c9024zF0, sb.toString(), new C5802mM(new C8131vg((HashMap) this.U, c3134bh2, c6655pl2, 23), true, -1732725324), 2);
                        if (!b2) {
                            int i3 = 0;
                            for (Object obj3 : c3134bh2.m) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    TK.s();
                                    throw null;
                                }
                                C9024zF0.o(c9024zF0, AbstractC3637di0.k(i2, i3, "e", ":"), new C5802mM(new C1276Mg2((TJ0) obj3, this.P, 1), true, -611279713), 2);
                                i3 = i4;
                            }
                            C0549Fg2 c0549Fg2 = c3134bh2.i;
                            if (c0549Fg2.e > 0) {
                                C9024zF0.o(c9024zF0, AbstractC4244g8.j("d", i2), new C5802mM(new C8388wh2(c3134bh2, 0), true, 406284842), 2);
                            }
                            if (c3134bh2.j > 0) {
                                C9024zF0.o(c9024zF0, AbstractC4244g8.j("s", i2), new C5802mM(new C8388wh2(c3134bh2, 1), true, 1512350881), 2);
                            }
                            int a2 = c0549Fg2.a();
                            C9024zF0.q(c9024zF0, a2, new C0121Bd2(c3134bh2, 1), new C5802mM(new C8638xh2(c3134bh2, c6655pl2, (!AbstractC1073Kh2.p(c3134bh2) || a2 <= 0) ? -1 : c0549Fg2.b + c0549Fg2.d), true, -218465000), 4);
                            if (AbstractC1073Kh2.p(c3134bh2) && a2 == 0) {
                                C9024zF0.o(c9024zF0, AbstractC4244g8.j("c", i2), new C5802mM(new C8888yh2(c6655pl2, 0), true, -1292047710), 2);
                            }
                            if (c3134bh2.k) {
                                C9024zF0.o(c9024zF0, AbstractC4244g8.j("n", i2), AbstractC4057fO.a, 2);
                            }
                        }
                        C9024zF0.o(c9024zF0, AbstractC4244g8.j("f", i2), new C5802mM(new C3726e4(29, c3134bh2, (Context) this.R), true, 61744043), 2);
                    } else {
                        continue;
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L3(List list, LinkedHashMap linkedHashMap, C6655pl2 c6655pl2, HashMap hashMap, boolean z, Context context) {
        super(1);
        this.Q = list;
        this.S = linkedHashMap;
        this.T = c6655pl2;
        this.U = hashMap;
        this.P = z;
        this.R = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L3(boolean z, AS as, Context context, C7797uL c7797uL, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1) {
        super(1);
        this.P = z;
        this.Q = as;
        this.R = context;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = iw1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L3(boolean z, Context context, C6264oC1 c6264oC1, ExecutorService executorService, InterfaceC9036zI0 interfaceC9036zI0, C1 c1) {
        super(1);
        this.P = z;
        this.R = context;
        this.Q = c6264oC1;
        this.S = executorService;
        this.T = interfaceC9036zI0;
        this.U = c1;
    }
}
