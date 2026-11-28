package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* renamed from: i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4711i extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4711i(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4711i) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4711i c4711i = new C4711i(this.S, cs);
        c4711i.R = obj;
        return c4711i;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        Context context = this.S;
        LX2.c(obj);
        try {
            Process exec = Runtime.getRuntime().exec(new String[]{"su", "-c", "pm grant " + context.getPackageName() + " android.permission.WRITE_SECURE_SETTINGS"});
            try {
                rk1 = Boolean.valueOf(exec.waitFor(25L, TimeUnit.SECONDS));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (!((Boolean) rk1).booleanValue()) {
                try {
                    exec.destroy();
                } catch (Throwable unused) {
                }
                W5.c("A11Y root grant: timed out");
                return EnumC4460h.Q;
            }
            boolean z = context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0;
            File file = W5.a;
            try {
                rk12 = new Integer(exec.exitValue());
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            Integer num = new Integer(-1);
            if (rk12 instanceof RK1) {
                rk12 = num;
            }
            W5.c("A11Y root grant: exit=" + rk12 + " granted=" + z);
            return z ? EnumC4460h.N : EnumC4460h.P;
        } catch (Exception unused2) {
            W5.c("A11Y root grant: no su");
            return EnumC4460h.O;
        }
    }
}
