package defpackage;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import androidx.work.impl.foreground.SystemForegroundService;

/* renamed from: Le2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1165Le2 {
    public static void a(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            C7363sb1 m = C7363sb1.m();
            int i3 = SystemForegroundService.S;
            m.getClass();
        } catch (SecurityException unused2) {
            C7363sb1 m2 = C7363sb1.m();
            int i4 = SystemForegroundService.S;
            m2.getClass();
        }
    }
}
