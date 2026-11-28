package defpackage;

import android.content.Context;

/* renamed from: lm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5658lm1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C5908mm1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5658lm1(Context context, C5908mm1 c5908mm1, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c5908mm1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5658lm1) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5658lm1 c5658lm1 = new C5658lm1(this.T, this.U, cs);
        c5658lm1.S = obj;
        return c5658lm1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        RC1 rc1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            RC1 rc12 = (RC1) this.S;
            LV lv = AbstractC7349sY.b;
            C5408km1 c5408km1 = new C5408km1(this.T, this.U, null);
            this.S = rc12;
            this.R = 1;
            Object h = KX2.h(lv, c5408km1, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            rc1 = rc12;
            obj = h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rc1 = (RC1) this.S;
            LX2.c(obj);
        }
        rc1.setValue(obj);
        return C0589Fq2.a;
    }
}
