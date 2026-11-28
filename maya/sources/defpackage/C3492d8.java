package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: d8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3492d8 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public Context S;
    public int T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3492d8(Context context, CS cs) {
        super(2, cs);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3492d8) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3492d8(this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        Context context;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            c4625he1 = C5496l8.h;
            Context context2 = this.U;
            this.R = c4625he1;
            this.S = context2;
            this.T = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            context = context2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            if (!C5496l8.s && (C5496l8.b.getValue() instanceof C2923ar2)) {
                C5496l8.s = true;
                try {
                    C5496l8 c5496l8 = C5496l8.a;
                    C5496l8.h(context).d();
                } catch (Exception e) {
                    File file = W5.a;
                    W5.c("AGENTIC unlock start: reading the sealed copy threw ".concat(e.getClass().getSimpleName()));
                }
            }
            c4625he1.f(null);
            return C0589Fq2.a;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
    }
}
