package defpackage;

import android.content.Context;

/* renamed from: nG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6031nG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C4686ht2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6031nG2(Context context, C4686ht2 c4686ht2, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c4686ht2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6031nG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6031nG2 c6031nG2 = new C6031nG2(this.T, this.U, cs);
        c6031nG2.S = obj;
        return c6031nG2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                Context context = this.T;
                C4686ht2 c4686ht2 = this.U;
                G81 m = G81.o.m(context);
                long j = c4686ht2.a;
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.b, new C7497t81(m, j, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (Boolean) obj;
            rk1.getClass();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
