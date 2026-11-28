package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class VQ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VQ(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = context;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VQ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        Context context = this.V;
        return new VQ(cs, this.T, this.U, this.W, context);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
        if (i == 0) {
            LX2.c(obj);
            if (!((Boolean) this.T.getValue()).booleanValue()) {
                return c0589Fq2;
            }
            interfaceC1367Nd12.setValue(Boolean.TRUE);
            LV lv = AbstractC7349sY.b;
            UQ uq = new UQ(this.V, null);
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.W;
            this.R = interfaceC1367Nd13;
            this.S = 1;
            obj = KX2.h(lv, uq, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd13;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((List) obj);
        interfaceC1367Nd12.setValue(Boolean.FALSE);
        return c0589Fq2;
    }
}
