package defpackage;

import android.content.Context;

/* renamed from: bG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3026bG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ VC1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3026bG2(Context context, VC1 vc1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = vc1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3026bG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3026bG2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C2775aG2 c2775aG2 = new C2775aG2(this.S, this.T, null);
            this.R = 1;
            if (KX2.h(lv, c2775aG2, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
