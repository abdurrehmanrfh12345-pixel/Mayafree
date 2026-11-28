package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.ScreenCapturePermissionActivity;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: Co0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0267Co0 {
    public volatile boolean a;
    public final Object b;

    public C0267Co0() {
        this.b = new HashMap();
    }

    public synchronized void a() {
        this.a = false;
        ((HashMap) this.b).clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0089, code lost:
    
        if (r0 == null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String b(Float f) {
        XO xo;
        MediaProjection mediaProjection;
        XO xo2;
        int round;
        Object rk1;
        String str;
        XO xo3 = ((MayaForegroundService) this.b).Q;
        Object obj = null;
        if (xo3 != null && xo3.g()) {
            return null;
        }
        boolean z = this.a;
        EnumC8267wD1 enumC8267wD1 = EnumC8267wD1.O;
        EnumC8267wD1 enumC8267wD12 = EnumC8267wD1.P;
        if (z) {
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            if (MayaForegroundService.Z6 == null) {
                BD1 bd1 = BD1.a;
                C8517xD1 c8517xD1 = BD1.b;
                long currentTimeMillis = System.currentTimeMillis();
                EnumC8267wD1 enumC8267wD13 = c8517xD1.a;
                if (enumC8267wD13 == enumC8267wD12) {
                    return "Permission ka dialog pehle se khula hai — 'Start now' pe tap kar do.";
                }
                if (enumC8267wD13 == enumC8267wD1 && currentTimeMillis - c8517xD1.b < 4000) {
                    return "Permission ka dialog pehle se khula hai — 'Start now' pe tap kar do.";
                }
            }
        }
        this.a = false;
        C3160bo0 c3160bo02 = MayaForegroundService.p5;
        Intent intent = MayaForegroundService.Z6;
        if (intent == null) {
            Intent addFlags = new Intent(((MayaForegroundService) this.b).getApplicationContext(), (Class<?>) ScreenCapturePermissionActivity.class).addFlags(268435456);
            BD1 bd12 = BD1.a;
            long currentTimeMillis2 = System.currentTimeMillis();
            BD1.b = new C8517xD1(enumC8267wD1, currentTimeMillis2, currentTimeMillis2);
            C3707e c3707e = C3707e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
            Object obj2 = C0589Fq2.a;
            if (mayaAccessibilityService2 != null) {
                try {
                    mayaAccessibilityService2.startActivity(addFlags);
                    rk1 = obj2;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                str = (rk1 instanceof RK1) ^ true ? "a11y" : null;
            }
            try {
                ((MayaForegroundService) this.b).startActivity(addFlags);
            } catch (Throwable th2) {
                obj2 = new RK1(th2);
            }
            str = (obj2 instanceof RK1) ^ true ? "service" : null;
            File file = W5.a;
            W5.c("SCREEN consent asked via=".concat(str == null ? "refused" : str));
            if (str == null) {
                BD1.a.c(System.currentTimeMillis(), EnumC8267wD1.S, enumC8267wD1, enumC8267wD12);
            }
            this.a = true;
            MayaForegroundService mayaForegroundService = (MayaForegroundService) this.b;
            KX2.d(mayaForegroundService.N, null, 0, new C6470p11(this, mayaForegroundService, null), 3);
            return "Ek sec, screen dekhne ki permission maang rahi hoon — 'Start now' pe tap kar do.";
        }
        MayaForegroundService.Z6 = null;
        try {
            MayaForegroundService.d3((MayaForegroundService) this.b, true, false, 0, 14);
            Context applicationContext = ((MayaForegroundService) this.b).getApplicationContext();
            MayaForegroundService mayaForegroundService2 = (MayaForegroundService) this.b;
            XO xo4 = new XO(applicationContext, new LW0(mayaForegroundService2, 15), new C6343oW0(mayaForegroundService2, 13));
            ((MayaForegroundService) this.b).Q = xo4;
            boolean z2 = BD1.c.get() > 0;
            float floatValue = f != null ? f.floatValue() : ((MayaForegroundService) this.b).U;
            int i = ((MayaForegroundService) this.b).V;
            if (!xo4.g()) {
                try {
                    mediaProjection = ((MediaProjectionManager) applicationContext.getSystemService("media_projection")).getMediaProjection(-1, intent);
                } catch (Exception unused) {
                    xo = xo4;
                }
                if (mediaProjection == null) {
                    ((MayaForegroundService) this.b).Q = null;
                    return "Screen capture start nahi ho paya — phir se 'Start now' pe tap karne ke liye permission maang rahi hoon.";
                }
                xo4.e = mediaProjection;
                mediaProjection.registerCallback((SO1) xo4.i, new Handler(Looper.getMainLooper()));
                DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
                Point p = FU2.p(applicationContext);
                int i2 = p.x;
                int i3 = p.y;
                double d = 768;
                int max = Math.max(i2, i3);
                if (max < 1) {
                    max = 1;
                }
                double d2 = d / max;
                int round2 = i2 >= Math.max(i2, i3) ? 768 : (int) Math.round(i2 * d2);
                if (round2 < 2) {
                    round2 = 2;
                }
                int i4 = (round2 / 2) * 2;
                if (i3 >= Math.max(i2, i3)) {
                    xo2 = xo4;
                    round = 768;
                } else {
                    xo2 = xo4;
                    try {
                        round = (int) Math.round(i3 * d2);
                    } catch (Exception unused2) {
                        xo = xo2;
                        xo.m();
                        ((MayaForegroundService) this.b).Q = null;
                        return "Screen capture start nahi ho paya — phir se 'Start now' pe tap karne ke liye permission maang rahi hoon.";
                    }
                }
                if (round < 2) {
                    round = 2;
                }
                int i5 = (round / 2) * 2;
                XO.j = i4;
                XO.k = i5;
                ImageReader newInstance = ImageReader.newInstance(i4, i5, 1, 2);
                xo = xo2;
                try {
                    xo.g = newInstance;
                    xo.f = mediaProjection.createVirtualDisplay("maya-screen", i4, i5, displayMetrics.densityDpi, 16, newInstance.getSurface(), null, null);
                    float k = BU2.k(floatValue, 0.25f, 2.0f);
                    XO.l = true;
                    AS as = (AS) xo.d;
                    TO1 to1 = new TO1(xo, newInstance, i4, i5, i, k, null);
                    obj = null;
                    xo.h = KX2.d(as, null, 0, to1, 3);
                } catch (Exception unused3) {
                    xo.m();
                    ((MayaForegroundService) this.b).Q = null;
                    return "Screen capture start nahi ho paya — phir se 'Start now' pe tap karne ke liye permission maang rahi hoon.";
                }
            }
            M92 m92 = MayaForegroundService.n6;
            Boolean bool = Boolean.TRUE;
            m92.getClass();
            m92.j(obj, bool);
            if (!z2) {
                T03.b(((MayaForegroundService) this.b).F3, "start_screen_share", new JSONObject(), true, null, null, 112);
            }
            return null;
        } catch (Exception e) {
            File file2 = W5.a;
            YK1.d("SERVICE projection foreground promotion failed: ", e.getMessage());
            return "Screen share start nahi ho paya — Maya ko background me chalne ki permission chahiye. Settings me se allow kar do.";
        }
    }

    public void c() {
        XO xo = ((MayaForegroundService) this.b).Q;
        if (xo != null) {
            xo.m();
        }
        MayaForegroundService mayaForegroundService = (MayaForegroundService) this.b;
        mayaForegroundService.Q = null;
        mayaForegroundService.R = null;
        M92 m92 = MayaForegroundService.n6;
        Boolean bool = Boolean.FALSE;
        m92.getClass();
        m92.j(null, bool);
        ((MayaForegroundService) this.b).W = false;
        if (((MayaForegroundService) this.b).f1) {
            ((MayaForegroundService) this.b).l3();
        }
    }

    public C0267Co0(MayaForegroundService mayaForegroundService) {
        this.b = mayaForegroundService;
    }
}
