package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.CancellationException;

/* renamed from: wv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8441wv extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ EnumC0710Gv T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8441wv(Context context, EnumC0710Gv enumC0710Gv, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = enumC0710Gv;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8441wv) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8441wv(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C0398Dv c0398Dv = C0398Dv.a;
                Context context = this.S;
                EnumC0710Gv enumC0710Gv = this.T;
                boolean h = C0398Dv.h(context);
                this.R = 1;
                if (c0398Dv.l(context, enumC0710Gv, h, 0L, null, "", this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            File file = W5.a;
            W5.c("CALL speaker NOT on — the attempt itself failed: ".concat(th.getClass().getSimpleName()));
        }
        return C0589Fq2.a;
    }
}
