package defpackage;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* renamed from: Je2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0957Je2 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Notification O;
    public final /* synthetic */ int P;
    public final /* synthetic */ SystemForegroundService Q;

    public RunnableC0957Je2(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.Q = systemForegroundService;
        this.N = i;
        this.O = notification;
        this.P = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = Build.VERSION.SDK_INT;
        int i2 = this.P;
        Notification notification = this.O;
        int i3 = this.N;
        SystemForegroundService systemForegroundService = this.Q;
        if (i >= 31) {
            AbstractC1165Le2.a(systemForegroundService, i3, notification, i2);
        } else if (i >= 29) {
            AbstractC1061Ke2.a(systemForegroundService, i3, notification, i2);
        } else {
            systemForegroundService.startForeground(i3, notification);
        }
    }
}
