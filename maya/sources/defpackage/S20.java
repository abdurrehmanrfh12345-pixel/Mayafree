package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class S20 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ N20 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S20(N20 n20, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = n20;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((S20) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new S20(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1727Qp1 c1727Qp1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C2258Vs0 c2258Vs0 = new C2258Vs0(this.S.a(), 19);
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.b, new C4978j32(c2258Vs0, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC4478h32 abstractC4478h32 = (AbstractC4478h32) obj;
        if (abstractC4478h32 instanceof C4227g32) {
            c1727Qp1 = new C1727Qp1(Boolean.TRUE, AbstractC8320wQ2.h(this.T, R.string.settings_safety_email_check_ok, new Object[0]));
        } else {
            if (!(abstractC4478h32 instanceof C3976f32)) {
                throw new RuntimeException();
            }
            c1727Qp1 = new C1727Qp1(Boolean.FALSE, ((C3976f32) abstractC4478h32).a);
        }
        this.U.setValue(c1727Qp1);
        this.V.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
