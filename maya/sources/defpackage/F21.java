package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class F21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ TG1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F21(MayaForegroundService mayaForegroundService, TG1 tg1, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = tg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((F21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new F21(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        ExecutorService executorService = AbstractC4957iz0.a;
        long j = this.S.N;
        long currentTimeMillis = System.currentTimeMillis();
        Context applicationContext = this.R.getApplicationContext();
        try {
            C4911in1.g.f(applicationContext).a(new C3658dn1(currentTimeMillis, "intimacy", "SAFETY_HOLD", Boolean.TRUE, Collections.singletonMap("since", String.valueOf(j)), 16));
        } catch (Throwable unused) {
        }
        boolean z = false;
        try {
            rk1 = applicationContext.getSharedPreferences("maya_intimacy", 0);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) rk1;
        if (sharedPreferences != null) {
            long j2 = sharedPreferences.getLong("hold_reminded_at", 0L);
            if (j2 <= 0 || currentTimeMillis < j2 || currentTimeMillis - j2 >= 72000000) {
                try {
                    sharedPreferences.edit().putLong("hold_reminded_at", currentTimeMillis).apply();
                } catch (Throwable unused2) {
                }
            }
            return Boolean.valueOf(z);
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
