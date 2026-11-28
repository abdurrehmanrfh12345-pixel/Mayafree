package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: Yr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2567Yr1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4971j2 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2567Yr1(C4971j2 c4971j2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = c4971j2;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2567Yr1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2567Yr1(this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object g;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String obj2 = AbstractC1564Pa2.s0((String) this.U.getValue()).toString();
            this.R = 1;
            g = this.S.g(obj2, this);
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
        AbstractC2819aR2.d(this.V, false);
        Q1 q1 = (Q1) (g instanceof RK1 ? null : g);
        Context context = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        if (q1 == null) {
            interfaceC1367Nd1.setValue(AbstractC2819aR2.p(g, AbstractC8320wQ2.h(context, R.string.toolsui_pc_couldnt_reach, new Object[0])));
        } else if (q1.a) {
            this.X.setValue(Boolean.TRUE);
            interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(context, R.string.toolsui_pc_code_sent, String.valueOf(q1.b / 60)));
        } else {
            interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(context, R.string.toolsui_pc_reset_not_setup, new Object[0]));
        }
        return C0589Fq2.a;
    }
}
