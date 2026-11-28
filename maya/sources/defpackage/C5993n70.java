package defpackage;

import android.content.Context;

/* renamed from: n70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5993n70 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6315oP0 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C6458oz V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5993n70(C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, C6458oz c6458oz, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = c6315oP0;
        this.T = interfaceC1367Nd1;
        this.U = context;
        this.V = c6458oz;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5993n70) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5993n70(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            AbstractC2988b70.a.i(null);
            int i2 = AbstractC8992z70.b;
            if (!((Boolean) this.T.getValue()).booleanValue()) {
                this.S.b("android.permission.CAMERA");
            }
            LV lv = AbstractC7349sY.b;
            C5743m70 c5743m70 = new C5743m70(this.U, this.V, null);
            this.R = 1;
            if (KX2.h(lv, c5743m70, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        int i3 = AbstractC8992z70.b;
        this.W.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
