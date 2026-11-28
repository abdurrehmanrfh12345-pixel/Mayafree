package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class HW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ IW1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HW1(IW1 iw1, CS cs) {
        super(2, cs);
        this.T = iw1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HW1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        HW1 hw1 = new HW1(this.T, cs);
        hw1.S = obj;
        return hw1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                IW1 iw1 = this.T;
                C0868Ii1 c0868Ii1 = AbstractC6814qP.a;
                Context context = iw1.a;
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.b, new C6564pP(context, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            ((Boolean) obj).getClass();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
