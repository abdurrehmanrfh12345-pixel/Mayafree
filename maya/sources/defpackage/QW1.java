package defpackage;

import android.content.Context;
import java.util.Map;

/* loaded from: classes.dex */
public final class QW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QW1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(2, cs);
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((QW1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        QW1 qw1 = new QW1(cs, this.V, this.W, this.U);
        qw1.T = obj;
        return qw1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        Context context = this.U;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
            interfaceC1367Nd12 = this.V;
            this.T = interfaceC7329sT;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(AbstractC7349sY.b, new LX1(context, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1367Nd1 = (InterfaceC1367Nd1) this.T;
                LX2.c(obj);
                float f = AbstractC2842aX1.a;
                interfaceC1367Nd1.setValue((Map) obj);
                return C0589Fq2.a;
            }
            interfaceC1367Nd12 = this.R;
            LX2.c(obj);
        }
        float f2 = AbstractC2842aX1.a;
        interfaceC1367Nd12.setValue((Map) obj);
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.W;
        AS as = FX1.a;
        this.T = interfaceC1367Nd13;
        this.R = null;
        this.S = 2;
        Object h = KX2.h(AbstractC7349sY.b, new CX1(context, null), this);
        if (h == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd1 = interfaceC1367Nd13;
        obj = h;
        float f3 = AbstractC2842aX1.a;
        interfaceC1367Nd1.setValue((Map) obj);
        return C0589Fq2.a;
    }
}
