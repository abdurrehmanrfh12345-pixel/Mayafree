package defpackage;

import android.content.Context;

/* renamed from: ve1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8125ve1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ AbstractC2054Tt0 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8125ve1(CS cs, AbstractC2054Tt0 abstractC2054Tt0, Context context) {
        super(2, cs);
        this.T = abstractC2054Tt0;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8125ve1) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8125ve1 c8125ve1 = new C8125ve1(cs, this.T, this.U);
        c8125ve1.S = obj;
        return c8125ve1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        RC1 rc1;
        RC1 rc12;
        AbstractC1608Pl2 abstractC1608Pl2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            rc1 = (RC1) this.S;
            AbstractC2054Tt0 abstractC2054Tt0 = this.T;
            if (abstractC2054Tt0 instanceof C1950St0) {
                abstractC1608Pl2 = C1400Nl2.a;
                rc1.setValue(abstractC1608Pl2);
                return C0589Fq2.a;
            }
            if (!(abstractC2054Tt0 instanceof C1846Rt0)) {
                throw new RuntimeException();
            }
            LV lv = AbstractC7349sY.b;
            C7875ue1 c7875ue1 = new C7875ue1(null, abstractC2054Tt0, this.U);
            this.S = rc1;
            this.R = 1;
            Object h = KX2.h(lv, c7875ue1, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            rc12 = rc1;
            obj = h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rc12 = (RC1) this.S;
            LX2.c(obj);
        }
        RC1 rc13 = rc12;
        abstractC1608Pl2 = (AbstractC1608Pl2) obj;
        rc1 = rc13;
        rc1.setValue(abstractC1608Pl2);
        return C0589Fq2.a;
    }
}
