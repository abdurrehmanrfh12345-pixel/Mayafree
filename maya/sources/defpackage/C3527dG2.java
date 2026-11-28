package defpackage;

import android.content.Context;

/* renamed from: dG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3527dG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ QO0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3527dG2(Context context, QO0 qo0, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = qo0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3527dG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3527dG2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C3276cG2 c3276cG2 = new C3276cG2(this.S, this.T, null);
            this.R = 1;
            if (KX2.h(lv, c3276cG2, this) == enumC7579tT) {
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
