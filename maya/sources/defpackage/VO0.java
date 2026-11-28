package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class VO0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public int S;
    public final /* synthetic */ WO0 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VO0(WO0 wo0, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.T = wo0;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VO0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new VO0(this.T, this.U, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [RK1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Map d;
        List q0;
        ArrayList arrayList;
        Object rk1;
        Object rk12;
        Object rk13;
        C1727Qp1 c1727Qp1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            W5.c("MACRO tool-enter save_macro");
            WO0 wo0 = this.T;
            String optString = this.U.optString("param_example");
            List list = WO0.c;
            wo0.getClass();
            d = WO0.d(optString);
            this.R = d;
            this.S = 1;
            if (AbstractC4040fJ2.d(600L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map map = (Map) this.R;
            LX2.c(obj);
            d = map;
        }
        MayaForegroundService mayaForegroundService = this.T.a.a;
        synchronized (mayaForegroundService.s1) {
            if (!mayaForegroundService.t1) {
                C7420sp2 c7420sp2 = mayaForegroundService.y1;
                if (c7420sp2 == null || System.currentTimeMillis() - ((Number) c7420sp2.P).longValue() >= 120000) {
                    TO0 to0 = mayaForegroundService.q1;
                    if (to0 == null) {
                        to0 = null;
                    }
                    RO0 g = to0.g();
                    if (g == null || !(!g.d.isEmpty())) {
                        g = null;
                    }
                    if (g == null) {
                        MayaForegroundService.o2("stop with no active recording and no draft");
                        c1727Qp1 = new C1727Qp1(Boolean.FALSE, "Abhi koi training chal hi nahi rahi thi — kuch seekhna ho to pehle `record_macro` se training shuru karo, phir steps karke dikhane ke baad save karna.");
                    } else {
                        MayaForegroundService.o2("stop → rescued draft '" + g.a + "' (" + g.d.size() + " steps)");
                        mayaForegroundService.u1 = g.a;
                        mayaForegroundService.v1 = g.b;
                        List list2 = g.f;
                        if (!(!list2.isEmpty())) {
                            list2 = TK.n(g.c);
                        }
                        mayaForegroundService.w1 = list2;
                        synchronized (mayaForegroundService.x1) {
                            mayaForegroundService.x1.clear();
                            mayaForegroundService.x1.addAll(g.d);
                        }
                        mayaForegroundService.t1 = true;
                    }
                } else {
                    MayaForegroundService.o2("duplicate stop ignored — '" + c7420sp2.N + "' already saved (" + c7420sp2.O + " steps)");
                    c1727Qp1 = new C1727Qp1(Boolean.TRUE, "Pehle hi save kar diya tha — '" + c7420sp2.N + "' ke " + c7420sp2.O + " steps saved hain. Dobara save karne ki zarurat nahi; user ko bas confirm kar do ki task seekh liya.");
                }
            }
            synchronized (mayaForegroundService.x1) {
                q0 = SK.q0(mayaForegroundService.x1);
            }
            try {
                arrayList = MayaForegroundService.p(mayaForegroundService, q0);
            } catch (Throwable th) {
                arrayList = new RK1(th);
            }
            Throwable a = SK1.a(arrayList);
            if (a == null) {
                q0 = arrayList;
            } else {
                MayaForegroundService.o2("dedupe failed (" + a.getClass().getName() + ": " + a.getMessage() + ") — using raw " + q0.size() + " steps");
            }
            List list3 = q0;
            if (list3.isEmpty()) {
                MayaForegroundService.o2("stop with 0 steps — training kept open");
                c1727Qp1 = new C1727Qp1(Boolean.FALSE, "Abhi tak koi step record nahi hua, isliye training band nahi ki — pehle koi action karke dikhao (main use step bana lungi), phir save karna.");
            } else {
                try {
                    rk1 = MayaForegroundService.m(mayaForegroundService, list3, mayaForegroundService.w1, d);
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
                Throwable a2 = SK1.a(rk1);
                if (a2 != null) {
                    MayaForegroundService.o2("slot substitution failed (" + a2.getClass().getName() + ": " + a2.getMessage() + ") — saving as-is");
                    rk1 = new C5092jW0(list3, H30.N, mayaForegroundService.w1);
                }
                C5092jW0 c5092jW0 = (C5092jW0) rk1;
                List list4 = c5092jW0.a;
                try {
                    TO0 to02 = mayaForegroundService.q1;
                    if (to02 == null) {
                        to02 = null;
                    }
                    rk12 = to02.i(mayaForegroundService.u1, mayaForegroundService.v1, c5092jW0.b, list4);
                } catch (Throwable th3) {
                    rk12 = new RK1(th3);
                }
                if (rk12 instanceof RK1) {
                    Throwable a3 = SK1.a(rk12);
                    MayaForegroundService.o2("SAVE FAILED (" + (a3 != null ? a3.getClass().getName() : null) + ": " + (a3 != null ? a3.getMessage() : null) + ") — training still open");
                    c1727Qp1 = new C1727Qp1(Boolean.FALSE, "Save karte waqt ek dikkat aa gayi, isliye training band nahi ki — " + list4.size() + " step surakshit hain. Boss se bolo aur ek baar 'save karo' bolne pe main phir try karungi.");
                } else {
                    int i2 = 0;
                    mayaForegroundService.t1 = false;
                    mayaForegroundService.z1 = 0L;
                    mayaForegroundService.y1 = new C7420sp2(mayaForegroundService.u1, Integer.valueOf(list4.size()), Long.valueOf(System.currentTimeMillis()));
                    MayaForegroundService.o2("SAVED '" + mayaForegroundService.u1 + "' with " + list4.size() + " steps");
                    try {
                        TO0 to03 = mayaForegroundService.q1;
                        if (to03 == null) {
                            to03 = null;
                        }
                        to03.c();
                    } catch (Throwable unused) {
                    }
                    try {
                        MayaForegroundService.p0(mayaForegroundService, mayaForegroundService.u1, list4.size());
                    } catch (Throwable unused2) {
                    }
                    try {
                        ArrayList arrayList2 = new ArrayList(UK.t(list4, 10));
                        for (Object obj2 : list4) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                TK.s();
                                throw null;
                            }
                            arrayList2.add(i3 + ") " + MayaForegroundService.M1((UO0) obj2));
                            i2 = i3;
                        }
                        rk13 = SK.R(arrayList2, "; ", null, null, null, 62);
                    } catch (Throwable th4) {
                        rk13 = new RK1(th4);
                    }
                    Object obj3 = list4.size() + " steps";
                    if (rk13 instanceof RK1) {
                        rk13 = obj3;
                    }
                    String str = (String) rk13;
                    StringBuilder sb = new StringBuilder();
                    if (!c5092jW0.b.isEmpty()) {
                        sb.append(" Isme har baar main ye poochhungi (fixed nahi rahega): " + SK.R(c5092jW0.b, ", ", null, null, null, 62) + ".");
                    }
                    if (true ^ c5092jW0.c.isEmpty()) {
                        sb.append(" (Dhyan do: " + SK.R(c5092jW0.c, ", ", null, null, null, 62) + " ki value kisi step me nahi mili, wo fixed hi rahega — sahi value bata ke dobara sikha sakte ho.)");
                    }
                    if (c5092jW0.b.isEmpty() && c5092jW0.c.isEmpty()) {
                        sb.append(" Ye task har baar bilkul same chalega (koi badalne wali cheez nahi).");
                    }
                    String sb2 = sb.toString();
                    c1727Qp1 = new C1727Qp1(Boolean.TRUE, "Seekh liya! 💪 '" + mayaForegroundService.u1 + "' ke " + list4.size() + " steps: " + str + "." + sb2 + " Ye steps user ko ek chhoti line me suna do aur poochho sahi seekha na.");
                }
            }
        }
        return AbstractC8195vw.s("success", "message", (String) c1727Qp1.O, ((Boolean) c1727Qp1.N).booleanValue());
    }
}
