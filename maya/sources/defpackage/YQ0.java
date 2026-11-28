package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class YQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C8683xt R;
    public IW1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YQ0(Context context, int i, CS cs) {
        super(2, cs);
        this.V = context;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((YQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        YQ0 yq0 = new YQ0(this.V, this.W, cs);
        yq0.U = obj;
        return yq0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Object t;
        Object rk1;
        Object i;
        C8683xt c8683xt;
        IW1 iw1;
        InterfaceC7329sT interfaceC7329sT2;
        Object e;
        C1727Qp1 c1727Qp1;
        List list;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.V;
        if (i2 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT3 = (InterfaceC7329sT) this.U;
            try {
                C4536hI0 r = C4536hI0.w.r(context);
                this.U = interfaceC7329sT3;
                this.T = 1;
                t = r.t(this);
                if (t == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC7329sT = interfaceC7329sT3;
            } catch (Throwable th) {
                th = th;
                interfaceC7329sT = interfaceC7329sT3;
                rk1 = new RK1(th);
                Object obj2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                }
                if (!((Boolean) rk1).booleanValue()) {
                }
            }
        } else if (i2 == 1) {
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            try {
                LX2.c(obj);
                t = obj;
            } catch (Throwable th2) {
                th = th2;
                rk1 = new RK1(th);
                Object obj22 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                }
                if (!((Boolean) rk1).booleanValue()) {
                }
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) this.U;
                    LX2.c(obj);
                    AbstractC8195vw.e(0, context, "maya_marketing").putInt("trends_last_day", this.W).apply();
                    int i3 = MarketingAlarmReceiver.a;
                    AbstractC8216w03.c(90212, context, AbstractC8320wQ2.g(context, R.plurals.system_mkt_ideas_title, list.size(), String.valueOf(list.size())), AbstractC8320wQ2.h(context, R.string.system_mkt_ideas_body, SK.R(SK.l0(list, 3), " • ", null, null, YG0.p0, 30)));
                    return c0589Fq2;
                }
                C8683xt c8683xt2 = this.R;
                LX2.c(obj);
                c8683xt = c8683xt2;
                e = obj;
                c1727Qp1 = (C1727Qp1) e;
                if (c1727Qp1 == null) {
                    W5.c("MARKETING trends timed out");
                    return c0589Fq2;
                }
                TP0 tp0 = (TP0) c1727Qp1.N;
                list = (List) c1727Qp1.O;
                if (!tp0.a || list.isEmpty()) {
                    File file = W5.a;
                    AbstractC8195vw.v("MARKETING trends: nothing today (", AbstractC1564Pa2.p0(80, tp0.c), ")");
                    return c0589Fq2;
                }
                C5671lp2 y = C5671lp2.g.y(context);
                long j = c8683xt.a;
                this.U = list;
                this.R = null;
                this.T = 4;
                if (KX2.h(AbstractC7349sY.b, new C4419gp2(list, y, j, null), this) == enumC7579tT) {
                    return enumC7579tT;
                }
                AbstractC8195vw.e(0, context, "maya_marketing").putInt("trends_last_day", this.W).apply();
                int i32 = MarketingAlarmReceiver.a;
                AbstractC8216w03.c(90212, context, AbstractC8320wQ2.g(context, R.plurals.system_mkt_ideas_title, list.size(), String.valueOf(list.size())), AbstractC8320wQ2.h(context, R.string.system_mkt_ideas_body, SK.R(SK.l0(list, 3), " • ", null, null, YG0.p0, 30)));
                return c0589Fq2;
            }
            iw1 = this.S;
            C8683xt c8683xt3 = this.R;
            InterfaceC7329sT interfaceC7329sT4 = (InterfaceC7329sT) this.U;
            LX2.c(obj);
            interfaceC7329sT2 = interfaceC7329sT4;
            c8683xt = c8683xt3;
            i = obj;
            V41 v41 = (V41) i;
            C9114zb2 c9114zb2 = new C9114zb2(iw1.g(), iw1.e());
            HashMap hashMap = YQ1.b;
            XQ0 xq0 = new XQ0(new C5068jQ0(c9114zb2, C5435kt0.n(v41.D, v41.E, v41.F, v41.G), YG0.e0), c8683xt, null);
            this.U = interfaceC7329sT2;
            this.R = c8683xt;
            this.S = null;
            this.T = 3;
            e = AbstractC6067nP2.e(120000L, xq0, this);
            if (e == enumC7579tT) {
                return enumC7579tT;
            }
            c1727Qp1 = (C1727Qp1) e;
            if (c1727Qp1 == null) {
            }
        }
        rk1 = (Boolean) t;
        rk1.getClass();
        Object obj222 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj222;
        }
        if (!((Boolean) rk1).booleanValue()) {
            W5.c("MARKETING trends alarm ignored: not licensed");
            return c0589Fq2;
        }
        C8683xt b = C1221Lt.i.C(context).b();
        if (b == null) {
            W5.c("MARKETING trends: no active business");
            return c0589Fq2;
        }
        IW1 d = IW1.g.d(context);
        this.U = interfaceC7329sT;
        this.R = b;
        this.S = d;
        this.T = 2;
        i = AbstractC7070rQ2.i(d.f, this);
        if (i == enumC7579tT) {
            return enumC7579tT;
        }
        InterfaceC7329sT interfaceC7329sT5 = interfaceC7329sT;
        c8683xt = b;
        iw1 = d;
        interfaceC7329sT2 = interfaceC7329sT5;
        V41 v412 = (V41) i;
        C9114zb2 c9114zb22 = new C9114zb2(iw1.g(), iw1.e());
        HashMap hashMap2 = YQ1.b;
        XQ0 xq02 = new XQ0(new C5068jQ0(c9114zb22, C5435kt0.n(v412.D, v412.E, v412.F, v412.G), YG0.e0), c8683xt, null);
        this.U = interfaceC7329sT2;
        this.R = c8683xt;
        this.S = null;
        this.T = 3;
        e = AbstractC6067nP2.e(120000L, xq02, this);
        if (e == enumC7579tT) {
        }
        c1727Qp1 = (C1727Qp1) e;
        if (c1727Qp1 == null) {
        }
    }
}
