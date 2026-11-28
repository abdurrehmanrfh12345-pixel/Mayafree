package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class ZQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZQ0(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ZQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ZQ0 zq0 = new ZQ0(this.T, cs);
        zq0.S = obj;
        return zq0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        C1727Qp1 c;
        String h;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                C4536hI0 r = C4536hI0.w.r(context);
                this.R = 1;
                obj = r.t(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (Boolean) obj;
            rk1.getClass();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!booleanValue) {
            W5.c("MARKETING weekly alarm ignored: not licensed");
            return c0589Fq2;
        }
        C8683xt b = C1221Lt.i.C(context).b();
        if (b == null || (c = RC0.c(System.currentTimeMillis(), "pichhle hafte")) == null) {
            return c0589Fq2;
        }
        ArrayList a = C4265gD0.i.l(context).a(b.a);
        Number number = (Number) c.N;
        long longValue = number.longValue();
        Number number2 = (Number) c.O;
        C1727Qp1 d = RC0.d(longValue, number2.longValue());
        VC0 i2 = WC0.i(a, number.longValue(), number2.longValue());
        ArrayList a2 = WC0.a(i2, WC0.i(a, ((Number) d.N).longValue(), ((Number) d.O).longValue()), AbstractC6577pS0.a(context));
        String a3 = RC0.a(number.longValue(), number2.longValue());
        Map map = i2.c;
        if (map.isEmpty()) {
            h = AbstractC8320wQ2.h(context, R.string.system_mkt_weekly_empty, a3);
        } else {
            String e = WC0.e((Double) map.get(XC0.V));
            String d2 = WC0.d((Double) map.get(XC0.X));
            String d3 = WC0.d(i2.d);
            h = a2.isEmpty() ? AbstractC8320wQ2.h(context, R.string.system_mkt_weekly_body, e, d2, d3) : AbstractC8320wQ2.h(context, R.string.system_mkt_weekly_body_alert, e, d2, d3, AbstractC1564Pa2.p0(120, ((TC0) SK.K(a2)).b));
        }
        int i3 = MarketingAlarmReceiver.a;
        AbstractC8216w03.c(90214, context, AbstractC8320wQ2.h(context, R.string.system_mkt_weekly_title, AbstractC1564Pa2.p0(30, b.b)), h);
        return c0589Fq2;
    }
}
