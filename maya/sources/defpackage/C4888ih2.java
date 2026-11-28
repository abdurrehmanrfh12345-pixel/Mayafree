package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: ih2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4888ih2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C2420Xg2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4888ih2(Context context, C2420Xg2 c2420Xg2, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c2420Xg2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4888ih2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4888ih2 c4888ih2 = new C4888ih2(this.T, this.U, cs);
        c4888ih2.S = obj;
        return c4888ih2;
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
                Context context = this.T;
                C2420Xg2 c2420Xg2 = this.U;
                C2212Vg2 c2212Vg2 = C2212Vg2.a;
                Context applicationContext = context.getApplicationContext();
                UJ0 c = C2212Vg2.c(c2420Xg2);
                this.R = 1;
                if (c2212Vg2.a(this, c, applicationContext) == enumC7579tT) {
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
        Throwable a = SK1.a(rk1);
        if (a != null) {
            File file = W5.a;
            W5.c("TERMINAL history save failed: ".concat(a.getClass().getSimpleName()));
        }
        return c0589Fq2;
    }
}
