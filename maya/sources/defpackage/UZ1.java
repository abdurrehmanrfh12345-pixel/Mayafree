package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class UZ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ KZ1 U;
    public final /* synthetic */ C8105vZ1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UZ1(Context context, KZ1 kz1, C8105vZ1 c8105vZ1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = kz1;
        this.V = c8105vZ1;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((UZ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new UZ1(this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C6606pZ1 c6606pZ1 = C6606pZ1.a;
            C9169zp1 c9169zp1 = AbstractC5466l02.a;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            interfaceC1367Nd12.setValue(c6606pZ1);
            String str = this.V.a;
            C5856mZ1 c5856mZ1 = (C5856mZ1) this.X.getValue();
            String str2 = c5856mZ1 != null ? c5856mZ1.a : null;
            if (str2 == null) {
                str2 = "";
            }
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = AbstractC5466l02.j(this.T, this.U, str, str2, "", this);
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
        C9169zp1 c9169zp12 = AbstractC5466l02.a;
        interfaceC1367Nd1.setValue((InterfaceC7355sZ1) obj);
        return C0589Fq2.a;
    }
}
