package defpackage;

import android.content.Context;

/* renamed from: mG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5781mG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ VC1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5781mG2(Context context, VC1 vc1, String str, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = vc1;
        this.U = str;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5781mG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5781mG2(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C5531lG2 c5531lG2 = new C5531lG2(this.S, this.T, this.U, null);
            this.R = 1;
            if (KX2.h(lv, c5531lG2, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        interfaceC1367Nd1.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue() + 1));
        return C0589Fq2.a;
    }
}
