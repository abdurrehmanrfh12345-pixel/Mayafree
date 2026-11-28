package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.os.Handler;
import android.os.Looper;
import android.view.WindowManager;
import java.util.ArrayList;

/* renamed from: hg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4634hg2 {
    public final AccessibilityService a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final ArrayList c = new ArrayList();
    public C4383gg2 d;

    public C4634hg2(AccessibilityService accessibilityService) {
        this.a = accessibilityService;
    }

    public final void a() {
        C4383gg2 c4383gg2 = this.d;
        if (c4383gg2 == null) {
            return;
        }
        this.d = null;
        try {
            ((WindowManager) this.a.getSystemService("window")).removeView(c4383gg2);
        } catch (Throwable unused) {
        }
    }
}
