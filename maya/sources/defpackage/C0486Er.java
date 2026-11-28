package defpackage;

import android.content.Context;

/* renamed from: Er, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0486Er extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0486Er(Context context, int i, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0486Er) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0486Er(this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Context context;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            Context applicationContext = this.T.getApplicationContext();
            if (!IW1.g.d(applicationContext).s()) {
                return "";
            }
            C5496l8 c5496l8 = C5496l8.a;
            this.R = applicationContext;
            this.S = 1;
            Object g = C5496l8.g(this.U, 12, 0L, this, applicationContext, false);
            if (g == enumC7579tT) {
                return enumC7579tT;
            }
            context = applicationContext;
            obj = g;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.R;
            LX2.c(obj);
        }
        IX2 N = C8356wZ2.N(context, (AbstractC3925er2) obj);
        C1317Mr c1317Mr = N instanceof C1317Mr ? (C1317Mr) N : null;
        String str = c1317Mr != null ? c1317Mr.b : null;
        return str == null ? "" : str;
    }
}
