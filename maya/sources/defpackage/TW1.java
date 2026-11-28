package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class TW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ SU1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TW1(SU1 su1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.T = su1;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TW1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new TW1(this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Object obj2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            SU1 su1 = this.T;
            if (su1 == null) {
                return c0589Fq2;
            }
            float f = AbstractC2842aX1.a;
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.U;
            boolean p = AbstractC2396Xa2.p((String) interfaceC1367Nd13.getValue());
            interfaceC1367Nd1 = this.V;
            if (p) {
                obj2 = H30.N;
                float f2 = AbstractC2842aX1.a;
                interfaceC1367Nd1.setValue(obj2);
                return c0589Fq2;
            }
            RV rv = AbstractC7349sY.a;
            SW1 sw1 = new SW1(su1, interfaceC1367Nd13, null);
            this.R = interfaceC1367Nd1;
            this.S = 1;
            obj = KX2.h(rv, sw1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd12 = interfaceC1367Nd1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd12 = this.R;
            LX2.c(obj);
        }
        obj2 = (List) obj;
        interfaceC1367Nd1 = interfaceC1367Nd12;
        float f22 = AbstractC2842aX1.a;
        interfaceC1367Nd1.setValue(obj2);
        return c0589Fq2;
    }
}
