package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class ZX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZX1(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ZX1 zx1 = (ZX1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        zx1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new ZX1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        M92 m92 = KB2.a;
        try {
            this.R.getApplicationContext().getSharedPreferences("maya_first_run", 0).edit().putBoolean("welcome_setup_shown", true).apply();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
