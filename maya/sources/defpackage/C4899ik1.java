package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* renamed from: ik1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4899ik1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4899ik1(long j, CS cs, Context context, String str) {
        super(2, cs);
        this.S = context;
        this.T = str;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4899ik1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4899ik1(this.U, cs, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        String str = this.T;
        try {
            if (i != 0) {
                try {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                } finally {
                    C5149jk1.c.set(false);
                }
            } else {
                LX2.c(obj);
                C5149jk1 c5149jk1 = C5149jk1.a;
                Context context = this.S;
                long j = this.U;
                this.R = 1;
                if (C5149jk1.a(j, this, context, str) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            C5149jk1 c5149jk12 = C5149jk1.a;
            try {
                W5.c("TTS-LOCAL speed auto (" + str + ") threw " + th.getClass().getSimpleName());
            } catch (Throwable unused) {
            }
        }
        return C0589Fq2.a;
    }
}
