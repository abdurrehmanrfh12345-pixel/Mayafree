package defpackage;

import android.content.Intent;
import android.content.pm.PackageManager;

/* loaded from: classes.dex */
public final class CG1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ PackageManager S;
    public final /* synthetic */ Intent T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CG1(PackageManager packageManager, Intent intent, CS cs) {
        super(2, cs);
        this.S = packageManager;
        this.T = intent;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((CG1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        CG1 cg1 = new CG1(this.S, this.T, cs);
        cg1.R = obj;
        return cg1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = Boolean.valueOf(this.S.resolveActivity(this.T, 0) != null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? Boolean.FALSE : rk1;
    }
}
