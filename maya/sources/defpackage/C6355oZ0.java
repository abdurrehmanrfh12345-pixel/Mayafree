package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.SystemClock;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Map;

/* renamed from: oZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6355oZ0 implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ MayaForegroundService O;

    public /* synthetic */ C6355oZ0(MayaForegroundService mayaForegroundService, int i) {
        this.N = i;
        this.O = mayaForegroundService;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x00c9  */
    @Override // defpackage.InterfaceC1151Lb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Object obj, CS cs) {
        Object rk1;
        switch (this.N) {
            case 0:
                EnumC5732m41 enumC5732m41 = (EnumC5732m41) obj;
                this.O.N0 = enumC5732m41 == EnumC5732m41.P ? SystemClock.elapsedRealtime() : 0L;
                return C0589Fq2.a;
            default:
                EnumC5425kq2 enumC5425kq2 = (EnumC5425kq2) obj;
                EnumC5425kq2 enumC5425kq22 = this.O.i5;
                if (enumC5425kq22 != null && enumC5425kq22 != enumC5425kq2) {
                    MayaForegroundService mayaForegroundService = this.O;
                    NotificationManager notificationManager = (NotificationManager) mayaForegroundService.getSystemService("notification");
                    for (Map.Entry entry : CP0.f(new C1727Qp1("maya_session", Integer.valueOf(R.string.system_channel_session)), new C1727Qp1("maya_calls", Integer.valueOf(R.string.system_channel_calls)), new C1727Qp1("maya_faces", Integer.valueOf(R.string.system_channel_faces)), new C1727Qp1("maya_coding", Integer.valueOf(R.string.system_channel_coding)), new C1727Qp1("maya_research", Integer.valueOf(R.string.system_channel_research)), new C1727Qp1("maya_video_script", Integer.valueOf(R.string.system_channel_scripts)), new C1727Qp1("maya_market_analysis", Integer.valueOf(R.string.system_channel_analysis)), new C1727Qp1("maya_marketing", Integer.valueOf(R.string.system_channel_marketing)), new C1727Qp1("maya_watches", Integer.valueOf(R.string.system_channel_watches)), new C1727Qp1("maya_price_alerts", Integer.valueOf(R.string.system_channel_alerts)), new C1727Qp1("maya_health", Integer.valueOf(R.string.system_channel_health))).entrySet()) {
                        String str = (String) entry.getKey();
                        int intValue = ((Number) entry.getValue()).intValue();
                        try {
                            rk1 = notificationManager.getNotificationChannel(str);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        NotificationChannel notificationChannel = (NotificationChannel) rk1;
                        if (notificationChannel != null) {
                            try {
                                NotificationChannel notificationChannel2 = new NotificationChannel(str, AbstractC8320wQ2.h(mayaForegroundService, intValue, new Object[0]), notificationChannel.getImportance());
                                notificationChannel2.setDescription(notificationChannel.getDescription());
                                notificationManager.createNotificationChannel(notificationChannel2);
                            } catch (Throwable unused) {
                            }
                        }
                        while (r0.hasNext()) {
                        }
                    }
                    if (mayaForegroundService.h5) {
                        try {
                            mayaForegroundService.z3(mayaForegroundService.j5);
                        } catch (Throwable unused2) {
                        }
                    }
                }
                return C0589Fq2.a;
        }
    }
}
