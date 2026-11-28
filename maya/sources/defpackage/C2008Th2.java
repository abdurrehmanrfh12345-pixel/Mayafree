package defpackage;

import android.content.Context;

/* renamed from: Th2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2008Th2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2008Th2(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2008Th2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2008Th2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Context context = this.R;
        LX2.c(obj);
        boolean z = false;
        try {
            context.getPackageManager().getPackageInfo("com.termux", 0);
            rk1 = Boolean.TRUE;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        if (((Boolean) rk1).booleanValue()) {
            if (context.checkSelfPermission("com.termux.permission.RUN_COMMAND") == 0) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
