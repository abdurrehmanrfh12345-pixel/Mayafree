package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.scheduled.TaskWakeActivity;
import java.io.File;
import java.util.Locale;
import java.util.Map;

/* renamed from: tJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7542tJ2 {
    public static final C5697lw0 a = new C5697lw0(false);
    public static C1854Rv0 b;

    public static boolean a(Context context) {
        Object rk1;
        try {
            C8139vi c8139vi = C8139vi.a;
            rk1 = Boolean.valueOf(C8139vi.b(context));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static void b(Context context, C8811yO1 c8811yO1, String str) {
        C9061zO1 w = C9061zO1.e.w(context);
        long currentTimeMillis = System.currentTimeMillis();
        long j = c8811yO1.j;
        Long valueOf = Long.valueOf(j);
        if (j <= 0) {
            valueOf = null;
        }
        long longValue = valueOf != null ? valueOf.longValue() : c8811yO1.d;
        C2383Wx1 c2383Wx1 = new C2383Wx1(currentTimeMillis, 1, str);
        long j2 = c8811yO1.a;
        w.h(j2, c2383Wx1);
        File file = W5.a;
        EnumC8561xO1 enumC8561xO1 = c8811yO1.b;
        AbstractC8195vw.z(AbstractC8195vw.m("TASK deferred id=", j2, " kind=", enumC8561xO1.N), " why=", str);
        if (enumC8561xO1 != EnumC8561xO1.Q) {
            AbstractC8292wJ2.b(context, c8811yO1, longValue);
            return;
        }
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        if (C3160bo0.F(j2, context, "voice")) {
            return;
        }
        AbstractC8292wJ2.e(context, c8811yO1.a, AbstractC8320wQ2.h(context, R.string.system_wakeup_title, new Object[0]), AbstractC8320wQ2.h(context, R.string.system_wakeup_text, AbstractC8292wJ2.a(longValue)), false);
    }

    public static void c(Context context, C8811yO1 c8811yO1) {
        Map map = AbstractC8311wO1.a;
        int i = Build.VERSION.SDK_INT;
        int e = AbstractC8311wO1.e(i, c8811yO1.b, false, false, false, a(context), d(context));
        File file = W5.a;
        String str = c8811yO1.b.N;
        String lowerCase = YK1.g(e).toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder("TASK fired id=");
        long j = c8811yO1.a;
        sb.append(j);
        sb.append(" kind=");
        sb.append(str);
        sb.append(" mode=cold path=");
        sb.append(lowerCase);
        sb.append(" sdk=");
        sb.append(i);
        W5.c(sb.toString());
        int C = AbstractC8195vw.C(e);
        if (C == 0 || C == 1) {
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            if (C3160bo0.F(j, context, "alarm")) {
                return;
            }
            b(context, c8811yO1, "start refused");
            return;
        }
        if (C != 2) {
            if (C != 3) {
                return;
            }
            b(context, c8811yO1, "mic not allowed from background");
        } else {
            if (g(j, context)) {
                return;
            }
            b(context, c8811yO1, "front refused");
        }
    }

    public static boolean d(Context context) {
        Object rk1;
        C3707e c3707e = C3707e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
        if (MayaAccessibilityService.U == null) {
            try {
                rk1 = Boolean.valueOf(Settings.canDrawOverlays(context));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            if (!((Boolean) rk1).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final C1854Rv0 e() {
        C1854Rv0 c1854Rv0 = b;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Description", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz a2 = AbstractC6454oy.a(14.59f, 2.59f);
        a2.g(-0.38f, -0.38f, -0.89f, -0.59f, -1.42f, -0.59f);
        a2.j(6.0f, 2.0f);
        a2.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        a2.r(16.0f);
        a2.g(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        a2.j(18.0f, 22.0f);
        a2.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        a2.j(20.0f, 8.83f);
        a2.g(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        a2.k(-4.82f, -4.83f);
        a2.e();
        a2.l(15.0f, 18.0f);
        a2.j(9.0f, 18.0f);
        a2.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        a2.n(0.45f, -1.0f, 1.0f, -1.0f);
        a2.i(6.0f);
        a2.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        a2.n(-0.45f, 1.0f, -1.0f, 1.0f);
        IB0.j(a2, 15.0f, 14.0f, 9.0f, 14.0f);
        a2.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        a2.n(0.45f, -1.0f, 1.0f, -1.0f);
        a2.i(6.0f);
        a2.g(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        a2.n(-0.45f, 1.0f, -1.0f, 1.0f);
        IB0.j(a2, 13.0f, 8.0f, 13.0f, 3.5f);
        a2.j(18.5f, 9.0f);
        a2.j(14.0f, 9.0f);
        a2.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        a2.e();
        C1750Qv0.a(c1750Qv0, a2.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        b = b2;
        return b2;
    }

    public static final InterfaceC1359Nb1 f(InterfaceC5580lT interfaceC5580lT) {
        InterfaceC1359Nb1 interfaceC1359Nb1 = (InterfaceC1359Nb1) interfaceC5580lT.P(C3841eW2.U);
        if (interfaceC1359Nb1 != null) {
            return interfaceC1359Nb1;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005a, code lost:
    
        r9 = com.getmaya.android.scheduled.TaskWakeActivity.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
    
        if (com.getmaya.android.scheduled.TaskWakeActivity.N != r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0063, code lost:
    
        java.lang.Thread.sleep(200);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0069, code lost:
    
        r9 = defpackage.W5.a;
        defpackage.W5.c("TASK front id=" + r7 + " not shown in 6s: the start was dropped");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0081, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0039, code lost:
    
        if ((!(r5 instanceof defpackage.RK1)) == true) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0049, code lost:
    
        if ((!(r3 instanceof defpackage.RK1)) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x004b, code lost:
    
        r0 = android.os.SystemClock.elapsedRealtime() + 6000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0058, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() >= r0) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean g(long j, Context context) {
        Object rk1;
        int i = TaskWakeActivity.O;
        Intent addFlags = new Intent(context, (Class<?>) TaskWakeActivity.class).putExtra("task_id", j).putExtra("task_tap", false).addFlags(276889600);
        TaskWakeActivity.N = 0L;
        C3707e c3707e = C3707e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
        Object obj = C0589Fq2.a;
        if (mayaAccessibilityService2 != null) {
            try {
                mayaAccessibilityService2.startActivity(addFlags);
                rk1 = obj;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
        }
        try {
            context.startActivity(addFlags);
        } catch (Throwable th2) {
            obj = new RK1(th2);
        }
    }

    public static final Object h(InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        return f(cs.h()).z(new C3683du(7, interfaceC0543Ff0), cs);
    }
}
