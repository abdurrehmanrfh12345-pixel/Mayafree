package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: Cr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0279Cr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C2331Wk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0279Cr0(Context context, C2331Wk1 c2331Wk1, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c2331Wk1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0279Cr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0279Cr0 c0279Cr0 = new C0279Cr0(this.T, this.U, cs);
        c0279Cr0.S = obj;
        return c0279Cr0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                C2331Wk1 c2331Wk1 = this.U;
                C0048Al1 c0048Al1 = C0048Al1.a;
                File file = c2331Wk1.b;
                this.S = interfaceC7329sT;
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.b, new C8653xl1(context, file, MF0.U, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (InterfaceC5404kl1) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        InterfaceC5404kl1 interfaceC5404kl1 = (InterfaceC5404kl1) (rk1 instanceof RK1 ? null : rk1);
        C1080Kj1 c1080Kj1 = C1080Kj1.a;
        C1080Kj1.h(context);
        try {
            C0048Al1 c0048Al12 = C0048Al1.a;
            rk12 = C0048Al1.h(context);
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        H30 h30 = H30.N;
        if (rk12 instanceof RK1) {
            rk12 = h30;
        }
        return new C1727Qp1(interfaceC5404kl1, rk12);
    }
}
