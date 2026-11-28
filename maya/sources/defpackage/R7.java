package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class R7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R7(int i, long j, CS cs, Context context, boolean z) {
        super(2, cs);
        this.T = context;
        this.U = i;
        this.V = j;
        this.W = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((R7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        long j = this.V;
        boolean z = this.W;
        return new R7(this.U, j, cs, this.T, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0070  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Context applicationContext;
        Context context;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            applicationContext = this.T.getApplicationContext();
            if (C0767Hj0.S(applicationContext)) {
                C5496l8 c5496l8 = C5496l8.a;
                this.R = applicationContext;
                this.S = 1;
                if (C5496l8.g(this.U, 4, this.V, this, applicationContext, false) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            str = OR2.e(applicationContext).h;
            if (!str.equals("hunter_local")) {
            }
            C1080Kj1 c1080Kj1 = C1080Kj1.a;
            C1080Kj1.h(applicationContext);
            return C0767Hj0.s(4, applicationContext, this.W);
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.R;
            LX2.c(obj);
            applicationContext = context;
            str = OR2.e(applicationContext).h;
            if (!str.equals("hunter_local") || str.equals("hunter")) {
                C1080Kj1 c1080Kj12 = C1080Kj1.a;
                C1080Kj1.h(applicationContext);
            }
            return C0767Hj0.s(4, applicationContext, this.W);
        }
        Context context2 = this.R;
        LX2.c(obj);
        applicationContext = context2;
        if (OR2.f(applicationContext)) {
            C1543Ov1 c1543Ov1 = C1543Ov1.a;
            this.R = applicationContext;
            this.S = 2;
            if (KX2.h(AbstractC7349sY.b, new C1335Mv1(applicationContext, null), this) == enumC7579tT) {
                return enumC7579tT;
            }
            context = applicationContext;
            applicationContext = context;
        }
        str = OR2.e(applicationContext).h;
        if (!str.equals("hunter_local")) {
        }
        C1080Kj1 c1080Kj122 = C1080Kj1.a;
        C1080Kj1.h(applicationContext);
        return C0767Hj0.s(4, applicationContext, this.W);
    }
}
