package defpackage;

import android.content.Context;

/* renamed from: f80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3994f80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ C6315oP0 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ QL0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3994f80(C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, QL0 ql0, CS cs) {
        super(2, cs);
        this.T = c6315oP0;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = context;
        this.X = ql0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3994f80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3994f80(this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            int i2 = AbstractC6996r80.b;
            boolean booleanValue = ((Boolean) this.U.getValue()).booleanValue();
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            if (!booleanValue) {
                interfaceC1367Nd12.setValue(MB1.P);
                this.T.b("android.permission.CAMERA");
                return c0589Fq2;
            }
            LV lv = AbstractC7349sY.b;
            C3743e80 c3743e80 = new C3743e80(this.W, this.X, null);
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(lv, c3743e80, this);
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
        int i3 = AbstractC6996r80.b;
        interfaceC1367Nd1.setValue((MB1) obj);
        return c0589Fq2;
    }
}
