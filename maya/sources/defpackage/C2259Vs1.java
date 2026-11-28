package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.service.notification.NotificationListenerService;
import com.getmaya.android.automation.MayaNotificationListener;

/* renamed from: Vs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2259Vs1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ C2663Zp1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2259Vs1(Context context, C2663Zp1 c2663Zp1, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                Context context = this.P;
                ComponentName componentName = new ComponentName(context.getApplicationContext(), (Class<?>) MayaNotificationListener.class);
                try {
                    PackageManager packageManager = context.getPackageManager();
                    packageManager.setComponentEnabledSetting(componentName, 2, 1);
                    packageManager.setComponentEnabledSetting(componentName, 1, 1);
                } catch (Throwable unused) {
                }
                try {
                    NotificationListenerService.requestRebind(componentName);
                } catch (Throwable unused2) {
                }
                C2663Zp1 c2663Zp1 = this.Q;
                AbstractC7074rR2.s(c2663Zp1.h() + 1, c2663Zp1);
                return C0589Fq2.a;
            case 1:
                C3707e c3707e = C3707e.a;
                C3707e.j(this.P);
                C2663Zp1 c2663Zp12 = this.Q;
                AbstractC7074rR2.s(c2663Zp12.h() + 1, c2663Zp12);
                return C0589Fq2.a;
            default:
                C8139vi.a.a(this.P, "permissions");
                C2663Zp1 c2663Zp13 = this.Q;
                AbstractC7074rR2.s(c2663Zp13.h() + 1, c2663Zp13);
                return C0589Fq2.a;
        }
    }
}
