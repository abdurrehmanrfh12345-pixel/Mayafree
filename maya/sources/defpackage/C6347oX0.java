package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* renamed from: oX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6347oX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6347oX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6347oX0 c6347oX0 = (C6347oX0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6347oX0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6347oX0 c6347oX0 = new C6347oX0(this.S, cs);
        c6347oX0.R = obj;
        return c6347oX0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        boolean z = this.S.X;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            try {
                MayaForegroundService.d3(this.S, false, true, 0, 13);
                rk1 = c0589Fq2;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Throwable a = SK1.a(rk1);
            if (a != null) {
                File file = W5.a;
                YK1.d("SERVICE camera foreground promotion failed: ", a.getMessage());
            }
        }
        return c0589Fq2;
    }
}
