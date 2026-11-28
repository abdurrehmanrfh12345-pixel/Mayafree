package defpackage;

import android.content.Context;

/* renamed from: xR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8573xR1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C7567tQ R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ IW1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8573xR1(CS cs, IW1 iw1, Context context) {
        super(2, cs);
        this.U = context;
        this.V = iw1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8573xR1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8573xR1 c8573xR1 = new C8573xR1(cs, this.V, this.U);
        c8573xR1.T = obj;
        return c8573xR1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C7567tQ c7567tQ;
        EnumC4457gz0 enumC4457gz0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                Context context = this.U;
                IW1 iw1 = this.V;
                C7567tQ r = C7567tQ.f.r(context);
                EnumC4457gz0 enumC4457gz02 = EnumC4457gz0.P;
                this.T = enumC4457gz02;
                this.R = r;
                this.S = 1;
                Object k = iw1.k(this);
                if (k == enumC7579tT) {
                    return enumC7579tT;
                }
                c7567tQ = r;
                obj = k;
                enumC4457gz0 = enumC4457gz02;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7567tQ = this.R;
                enumC4457gz0 = (EnumC4457gz0) this.T;
                LX2.c(obj);
            }
            c7567tQ.d(enumC4457gz0, (String) obj, false, false, "revoke");
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
