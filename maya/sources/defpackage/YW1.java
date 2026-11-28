package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class YW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YW1(Context context, String str, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = str;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((YW1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new YW1(this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            XW1 xw1 = new XW1(null, this.T, this.U);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(lv, xw1, this);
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
        float f = AbstractC2842aX1.a;
        interfaceC1367Nd1.setValue((List) obj);
        return C0589Fq2.a;
    }
}
