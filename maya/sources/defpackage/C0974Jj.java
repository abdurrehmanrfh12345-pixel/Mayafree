package defpackage;

import android.content.Context;

/* renamed from: Jj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0974Jj extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ MC2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0974Jj(Context context, MC2 mc2, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = mc2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0974Jj) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0974Jj c0974Jj = new C0974Jj(this.T, this.U, cs);
        c0974Jj.S = obj;
        return c0974Jj;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        try {
            if (i == 0) {
                LX2.c(obj);
                MC2 mc2 = this.U;
                C1493Oj c1493Oj = C1493Oj.a;
                Context context = this.T;
                this.R = 1;
                if (C1493Oj.b(context, mc2, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = c0589Fq2;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        SK1.a(rk1);
        return c0589Fq2;
    }
}
