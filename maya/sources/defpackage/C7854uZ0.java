package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: uZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7854uZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7854uZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7854uZ0 c7854uZ0 = (C7854uZ0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7854uZ0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7854uZ0 c7854uZ0 = new C7854uZ0(this.S, cs);
        c7854uZ0.R = obj;
        return c7854uZ0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            Context applicationContext = this.S.getApplicationContext();
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("maya_ops_backfill", 0);
            if (!sharedPreferences.getBoolean("backfilled", false) && CP.T.k(applicationContext).q()) {
                sharedPreferences.edit().putBoolean("backfilled", true).apply();
                try {
                    AbstractC7316sP2.f(applicationContext, 0L, 500);
                } catch (Throwable unused) {
                }
                AbstractC7316sP2.e(applicationContext);
            }
        } catch (Throwable unused2) {
        }
        if (!this.S.L0) {
            try {
                AbstractC7316sP2.h(this.S.getApplicationContext());
            } catch (Throwable unused3) {
            }
        }
        return C0589Fq2.a;
    }
}
