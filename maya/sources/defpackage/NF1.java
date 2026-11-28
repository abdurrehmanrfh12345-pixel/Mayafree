package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class NF1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NF1(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context2, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = context2;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NF1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new NF1(this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object g;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C4971j2 t = C4971j2.f.t(this.S);
            String str = (String) this.T.getValue();
            this.R = 1;
            g = t.g(str, this);
            if (g == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            g = ((SK1) obj).N;
        }
        TU2.c(this.U, false);
        boolean z = !(g instanceof RK1);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.X;
        Context context = this.V;
        if (z) {
            this.W.setValue(Boolean.TRUE);
            interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(context, ((Q1) g).a ? R.string.settings_safety_applock_rec_code_sent : R.string.settings_safety_applock_rec_code_no_mail, new Object[0]));
        }
        if (SK1.a(g) != null) {
            interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_rec_offline, new Object[0]));
        }
        return C0589Fq2.a;
    }
}
