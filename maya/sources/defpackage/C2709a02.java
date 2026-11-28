package defpackage;

import android.content.Context;

/* renamed from: a02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2709a02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ KZ1 T;
    public final /* synthetic */ JK U;
    public final /* synthetic */ C8105vZ1 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ C2663Zp1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2709a02(Context context, KZ1 kz1, JK jk, C8105vZ1 c8105vZ1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = kz1;
        this.U = jk;
        this.V = c8105vZ1;
        this.W = interfaceC0439Ef0;
        this.X = interfaceC1367Nd1;
        this.Y = interfaceC1367Nd12;
        this.Z = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2709a02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2709a02(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.S;
        if (i == 0) {
            LX2.c(obj);
            String str = this.V.a;
            this.R = 1;
            obj = AbstractC5466l02.l(context, this.T, this.U, str, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C9169zp1 c9169zp1 = AbstractC5466l02.a;
        this.X.setValue(Boolean.FALSE);
        this.Y.setValue(null);
        AbstractC5466l02.g(context, (String) obj);
        this.W.a();
        C2663Zp1 c2663Zp1 = this.Z;
        AbstractC5466l02.f(c2663Zp1.h() + 1, c2663Zp1);
        return C0589Fq2.a;
    }
}
