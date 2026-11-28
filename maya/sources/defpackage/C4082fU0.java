package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* renamed from: fU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4082fU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ J92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4082fU0(boolean z, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.R = z;
        this.S = context;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4082fU0 c4082fU0 = (C4082fU0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4082fU0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4082fU0(this.R, this.S, (InterfaceC1367Nd1) this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        char c = C0.a;
        if (C0.a((C8962z0) this.T.getValue(), this.R)) {
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            Context context = this.S;
            C8962z0 c8962z0 = (C8962z0) MayaForegroundService.M6.getValue();
            try {
                rk1 = Boolean.valueOf(C4536hI0.w.r(context.getApplicationContext()).s());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (C0.a(c8962z0, ((Boolean) rk1).booleanValue()) && MayaForegroundService.M6.h(c8962z0, C8962z0.d)) {
                File file = W5.a;
                W5.c("ACCESS block dropped kind=" + c8962z0.a + " reason=licence-verified-since");
            }
        }
        return C0589Fq2.a;
    }
}
