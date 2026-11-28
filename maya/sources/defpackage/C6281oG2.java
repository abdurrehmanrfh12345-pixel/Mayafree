package defpackage;

import android.content.Context;

/* renamed from: oG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6281oG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C4686ht2 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6281oG2(Context context, C4686ht2 c4686ht2, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = c4686ht2;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6281oG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6281oG2(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C6031nG2 c6031nG2 = new C6031nG2(this.S, this.T, null);
            this.R = 1;
            if (KX2.h(lv, c6031nG2, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        interfaceC1367Nd1.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue() + 1));
        return C0589Fq2.a;
    }
}
