package defpackage;

import android.content.Context;
import java.util.Map;
import java.util.Set;

/* renamed from: s4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7229s4 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7229s4(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7229s4) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7229s4(cs, this.T, this.U, this.V, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C6979r4 c6979r4 = new C6979r4(null, this.T, this.S);
            this.R = 1;
            obj = KX2.h(lv, c6979r4, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
        Map map = (Map) c1727Qp1.N;
        Set set = (Set) c1727Qp1.O;
        this.U.setValue(map);
        this.V.setValue(set);
        return C0589Fq2.a;
    }
}
