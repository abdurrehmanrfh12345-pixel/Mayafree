package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.app.KeyguardManager;
import android.graphics.Point;
import android.os.Build;
import android.os.SystemClock;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;

/* renamed from: eg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3881eg2 implements Runnable {
    public final /* synthetic */ C4634hg2 N;
    public final /* synthetic */ float O;
    public final /* synthetic */ float P;

    public /* synthetic */ RunnableC3881eg2(C4634hg2 c4634hg2, float f, float f2) {
        this.N = c4634hg2;
        this.O = f;
        this.P = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object rk1;
        Object obj;
        C4634hg2 c4634hg2 = this.N;
        AccessibilityService accessibilityService = c4634hg2.a;
        try {
            rk1 = Boolean.valueOf(((KeyguardManager) accessibilityService.getSystemService("keyguard")).isKeyguardLocked());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.TRUE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        if (((Boolean) rk1).booleanValue()) {
            return;
        }
        ArrayList arrayList = c4634hg2.c;
        arrayList.add(new C4132fg2(this.O, this.P, SystemClock.uptimeMillis()));
        while (arrayList.size() > 4) {
            arrayList.remove(0);
        }
        C4383gg2 c4383gg2 = c4634hg2.d;
        if (c4383gg2 == null) {
            try {
                WindowManager windowManager = (WindowManager) accessibilityService.getSystemService("window");
                Point p = FU2.p(accessibilityService);
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(p.x, p.y, 2032, 792, -3);
                layoutParams.gravity = 8388659;
                layoutParams.x = 0;
                layoutParams.y = 0;
                layoutParams.setTitle("maya-tap-marker");
                int i = Build.VERSION.SDK_INT;
                if (i >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                if (i >= 30) {
                    layoutParams.setFitInsetsTypes(0);
                }
                C4383gg2 c4383gg22 = new C4383gg2(c4634hg2, accessibilityService);
                windowManager.addView(c4383gg22, layoutParams);
                c4634hg2.d = c4383gg22;
                obj = c4383gg22;
            } catch (Throwable th2) {
                obj = new RK1(th2);
            }
            Throwable a = SK1.a(obj);
            if (a != null) {
                File file = W5.a;
                String simpleName = a.getClass().getSimpleName();
                String message = a.getMessage();
                IB0.l("TAP marker not shown: ", simpleName, " ", message != null ? AbstractC1564Pa2.p0(80, message) : null);
            }
            boolean z = obj instanceof RK1;
            Object obj3 = obj;
            if (z) {
                obj3 = null;
            }
            c4383gg2 = (C4383gg2) obj3;
            if (c4383gg2 == null) {
                return;
            }
        }
        c4383gg2.invalidate();
    }
}
