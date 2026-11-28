package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class ON1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Bitmap S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ON1(Bitmap bitmap, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = bitmap;
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ON1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ON1 on1 = new ON1(this.S, this.T, this.U, cs);
        on1.R = obj;
        return on1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        String str;
        String str2;
        LX2.c(obj);
        Bitmap bitmap = this.S;
        Context context = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        try {
            try {
                C1265Me c1265Me = AbstractC7000r90.a;
                rk1 = AbstractC7000r90.a(context.getApplicationContext(), bitmap, (String) interfaceC1367Nd1.getValue());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            C6751q90 c6751q90 = (C6751q90) rk1;
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
            int i = (mayaForegroundService == null || (str2 = mayaForegroundService.V2) == null || str2.length() <= 0) ? 768 : 1280;
            MayaForegroundService mayaForegroundService2 = MayaForegroundService.V5;
            rk12 = new C7420sp2(AbstractC5853mY2.f(bitmap, i, (mayaForegroundService2 == null || (str = mayaForegroundService2.V2) == null || str.length() <= 0) ? 70 : 82), AbstractC5853mY2.e(bitmap), c6751q90);
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            return null;
        }
        return rk12;
    }
}
