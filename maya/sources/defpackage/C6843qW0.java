package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: qW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6843qW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6843qW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6843qW0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6843qW0 c6843qW0 = new C6843qW0(this.S, cs);
        c6843qW0.R = obj;
        return c6843qW0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        boolean z;
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.S;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (C7752u92.a.g(mayaForegroundService.getApplicationContext())) {
            Object obj2 = C6425oq2.a;
            EnumC5425kq2 c = C6425oq2.c(mayaForegroundService.getApplicationContext());
            if (c == EnumC5425kq2.Q || c == EnumC5425kq2.S || c == EnumC5425kq2.R) {
                z = true;
                rk1 = Boolean.valueOf(z);
                return !(rk1 instanceof RK1) ? Boolean.FALSE : rk1;
            }
        }
        z = false;
        rk1 = Boolean.valueOf(z);
        if (!(rk1 instanceof RK1)) {
        }
    }
}
