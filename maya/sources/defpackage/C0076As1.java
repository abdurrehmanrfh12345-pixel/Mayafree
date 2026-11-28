package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: As1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0076As1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ C3534dI1 T;
    public final /* synthetic */ C3677ds1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0076As1(C3534dI1 c3534dI1, C3677ds1 c3677ds1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c3534dI1;
        this.U = c3677ds1;
        this.V = context;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0076As1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0076As1(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        String h;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            String str = this.U.a;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = this.T.h(str, 20000L, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        AbstractC3173br1 abstractC3173br1 = (AbstractC3173br1) obj;
        boolean z = abstractC3173br1 instanceof C2563Yq1 ? true : abstractC3173br1 instanceof C2667Zq1;
        Context context = this.V;
        if (z) {
            h = AbstractC8320wQ2.h(context, R.string.toolsui_pcwork_job_stop_sent, new Object[0]);
        } else if (abstractC3173br1 instanceof C2459Xq1) {
            h = AbstractC8320wQ2.h(context, R.string.toolsui_pcwork_job_stop_not_running, new Object[0]);
        } else if (TX2.b(abstractC3173br1, C2922ar1.b)) {
            h = AbstractC8320wQ2.h(context, R.string.toolsui_pcwork_job_stop_unreachable, new Object[0]);
        } else {
            if (!TX2.b(abstractC3173br1, C2922ar1.a)) {
                throw new RuntimeException();
            }
            h = AbstractC8320wQ2.h(context, R.string.toolsui_pcwork_job_stop_timeout, new Object[0]);
        }
        interfaceC1367Nd1.setValue(h);
        return C0589Fq2.a;
    }
}
