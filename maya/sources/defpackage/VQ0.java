package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class VQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VQ0(Context context, long j, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        VQ0 vq0 = new VQ0(this.T, this.U, cs);
        vq0.S = obj;
        return vq0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.T;
        try {
            try {
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
        } catch (Throwable unused) {
        }
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            C4536hI0 r = C4536hI0.w.r(context);
            this.S = interfaceC7329sT;
            this.R = 1;
            obj = r.t(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        rk1 = (Boolean) obj;
        rk1.getClass();
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        if (!((Boolean) rk1).booleanValue()) {
            W5.c("MARKETING follow-up alarm ignored: not licensed");
            return c0589Fq2;
        }
        List b = C6029nG0.i.u(context).b();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : b) {
            VF0 vf0 = (VF0) obj3;
            if (!vf0.k.a()) {
                long j = vf0.p;
                if (1 <= j && j <= this.U) {
                    arrayList.add(obj3);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            File file = W5.a;
            W5.c("MARKETING follow-ups due: " + arrayList.size());
            int i2 = MarketingAlarmReceiver.a;
            AbstractC8216w03.c(90213, context, AbstractC8320wQ2.g(context, R.plurals.system_mkt_followups_title, arrayList.size(), String.valueOf(arrayList.size())), AbstractC8320wQ2.h(context, R.string.system_mkt_followups_body, AbstractC5894mj.j(SK.R(SK.l0(arrayList, 3), ", ", null, null, YG0.o0, 30), arrayList.size() > 3 ? AbstractC4244g8.j(" +", arrayList.size() - 3) : "")));
        }
        AS as = AbstractC9072zR0.a;
        this.S = null;
        this.R = 2;
        if (AbstractC9072zR0.c(context, this) == enumC7579tT) {
            return enumC7579tT;
        }
        return c0589Fq2;
    }
}
