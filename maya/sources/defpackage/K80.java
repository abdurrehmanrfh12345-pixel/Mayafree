package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class K80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ C2663Zp1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K80(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = c2663Zp1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((K80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2663Zp1 c2663Zp1 = this.V;
        return new K80(cs, this.U, this.W, c2663Zp1, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C2663Zp1 c2663Zp1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        Context context = this.T;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            I80 i80 = new I80(context, null);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(lv, i80, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2663Zp1 = (C2663Zp1) this.R;
                LX2.c(obj);
                c2663Zp1.i(((Number) obj).intValue());
                this.W.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((EnumC2211Vg1) obj);
        LV lv2 = AbstractC7349sY.b;
        J80 j80 = new J80(context, null);
        C2663Zp1 c2663Zp12 = this.V;
        this.R = c2663Zp12;
        this.S = 2;
        obj = KX2.h(lv2, j80, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        c2663Zp1 = c2663Zp12;
        c2663Zp1.i(((Number) obj).intValue());
        this.W.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
