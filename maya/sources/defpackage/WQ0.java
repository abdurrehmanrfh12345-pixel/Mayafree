package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class WQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQ0(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        WQ0 wq0 = new WQ0(this.T, cs);
        wq0.S = obj;
        return wq0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        int i;
        Object obj2;
        Context context;
        String h;
        Context context2;
        Object t;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        char c = 2;
        Context context3 = this.T;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i2 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            C4536hI0 r = C4536hI0.w.r(context3);
            this.S = interfaceC7329sT;
            this.R = 1;
            t = r.t(this);
            if (t == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return c0589Fq2;
            }
            LX2.c(obj);
            t = obj;
        }
        rk1 = (Boolean) t;
        rk1.getClass();
        Object obj3 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj3;
        }
        if (!((Boolean) rk1).booleanValue()) {
            W5.c("MARKETING calendar alarm ignored: not licensed");
            return c0589Fq2;
        }
        int i3 = MarketingAlarmReceiver.a;
        C3572dS s = C3572dS.h.s(context3);
        long currentTimeMillis = System.currentTimeMillis();
        List b = s.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : b) {
            C7571tR c7571tR = (C7571tR) obj4;
            if (c7571tR.n == UR.T) {
                long j = c7571tR.o;
                if (j > 0) {
                    if (j > currentTimeMillis) {
                        context2 = context3;
                    } else {
                        context2 = context3;
                        c = c7571tR.s >= j ? (char) 5 : currentTimeMillis - j > 7200000 ? (char) 4 : (char) 3;
                    }
                    if (c != 3 || c == 4) {
                        arrayList.add(obj4);
                    }
                    context3 = context2;
                    c = 2;
                }
            }
            context2 = context3;
            c = 1;
            if (c != 3) {
            }
            arrayList.add(obj4);
            context3 = context2;
            c = 2;
        }
        Context context4 = context3;
        List<C7571tR> k0 = SK.k0(arrayList, new C6108na(26));
        if (k0.isEmpty()) {
            obj2 = null;
            context = context4;
        } else {
            Iterator it = k0.iterator();
            while (it.hasNext()) {
                s.i(C7571tR.a((C7571tR) it.next(), 0L, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, currentTimeMillis, null, 786431));
            }
            if (k0.isEmpty()) {
                i = 0;
            } else {
                i = 0;
                for (C7571tR c7571tR2 : k0) {
                    if (c7571tR2.n == UR.T) {
                        long j2 = c7571tR2.o;
                        if (j2 > 0 && j2 <= currentTimeMillis && c7571tR2.s < j2 && currentTimeMillis - j2 > 7200000) {
                            i++;
                            if (i < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                }
            }
            obj2 = null;
            C7571tR c7571tR3 = (C7571tR) SK.K(k0);
            if (k0.size() == 1 && i == 1) {
                context = context4;
                h = AbstractC8320wQ2.h(context, R.string.system_mkt_due_late, new Object[0]);
            } else {
                context = context4;
                h = k0.size() == 1 ? AbstractC8320wQ2.h(context, R.string.system_mkt_due_today, new Object[0]) : AbstractC8320wQ2.h(context, R.string.system_mkt_due_many, String.valueOf(k0.size()));
            }
            String l = AbstractC3830eU.l(c7571tR3.d.O, " ", c7571tR3.c.O.toLowerCase(Locale.ROOT), ": ", c7571tR3.b());
            if (k0.size() > 1) {
                l = AbstractC8320wQ2.h(context, R.string.system_mkt_due_more, l, String.valueOf(k0.size() - 1));
            }
            String h2 = AbstractC8320wQ2.h(context, R.string.system_mkt_due_body, l);
            File file = W5.a;
            W5.c("MARKETING due announced: " + k0.size() + " item(s), " + i + " overdue");
            AbstractC8216w03.c(90211, context, h, h2);
        }
        AS as = AbstractC9072zR0.a;
        this.S = obj2;
        this.R = 2;
        if (AbstractC9072zR0.c(context, this) == enumC7579tT) {
            return enumC7579tT;
        }
        return c0589Fq2;
    }
}
