package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* renamed from: Ke0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1059Ke0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1059Ke0(CS cs, Context context, String str) {
        super(2, cs);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1059Ke0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1059Ke0(cs, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C1994Te0 c1994Te0 = C1994Te0.a;
                Context context = this.S;
                String str = this.T;
                this.R = 1;
                if (C1994Te0.a(this, context, str) == enumC7579tT) {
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
            C1994Te0 c1994Te02 = C1994Te0.a;
            C1994Te0.e("AVATAR free fetch error ".concat(th.getClass().getSimpleName()));
        }
        return C0589Fq2.a;
    }
}
