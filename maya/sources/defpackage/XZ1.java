package defpackage;

import android.content.Context;
import android.widget.Toast;

/* loaded from: classes.dex */
public final class XZ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ KZ1 T;
    public final /* synthetic */ C8105vZ1 U;
    public final /* synthetic */ C5856mZ1 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ C2663Zp1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XZ1(Context context, KZ1 kz1, C8105vZ1 c8105vZ1, C5856mZ1 c5856mZ1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = kz1;
        this.U = c8105vZ1;
        this.V = c5856mZ1;
        this.W = interfaceC0439Ef0;
        this.X = interfaceC1367Nd1;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC1367Nd13;
        this.a0 = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XZ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XZ1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.S;
        if (i == 0) {
            LX2.c(obj);
            String str = this.U.a;
            String str2 = this.V.a;
            this.R = 1;
            obj = AbstractC5466l02.h(context, this.T, str, str2, this);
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
        boolean booleanValue = ((Boolean) c1727Qp1.N).booleanValue();
        String str3 = (String) c1727Qp1.O;
        C9169zp1 c9169zp1 = AbstractC5466l02.a;
        this.X.setValue(Boolean.FALSE);
        this.Y.setValue(null);
        Toast.makeText(context, str3, 0).show();
        if (booleanValue) {
            this.Z.setValue(null);
            AbstractC4244g8.o(1, this.a0);
            this.W.a();
        }
        return C0589Fq2.a;
    }
}
