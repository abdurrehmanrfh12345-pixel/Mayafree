package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: rU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7084rU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7084rU0(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7084rU0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7084rU0(cs, this.T, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C8139vi c8139vi = C8139vi.a;
            Context context = this.S;
            synchronized (c8139vi) {
                long currentTimeMillis = System.currentTimeMillis();
                C8389wi e = C8139vi.e(context);
                long j = e.g;
                if (j == 0 || currentTimeMillis - j >= 86400000 || j - currentTimeMillis > 86400000) {
                    C8139vi.f(context, C8389wi.a(e, 0, 0L, 0L, 0, 0, 0L, currentTimeMillis, 0L, 0L, 447));
                    File file = W5.a;
                    W5.c("ASSISTANT nudge shown via=card count=" + e.a);
                }
            }
            this.R = 1;
            if (AbstractC4040fJ2.d(8000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        this.T.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
