package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* renamed from: Lc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1157Lc2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ QG1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1157Lc2(Context context, QG1 qg1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = qg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1157Lc2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1157Lc2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                Context context = this.S;
                this.R = 1;
                obj = C0767Hj0.u(1, 10, 0L, this, context, false);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            return (AbstractC2983b6) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            this.T.N = true;
            return null;
        }
    }
}
