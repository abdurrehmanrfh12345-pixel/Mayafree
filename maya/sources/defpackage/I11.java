package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class I11 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaForegroundService P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I11(MayaForegroundService mayaForegroundService, int i) {
        super(3);
        this.O = i;
        this.P = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String r2;
        String r22;
        Object obj4;
        switch (this.O) {
            case 0:
                MayaForegroundService mayaForegroundService = this.P;
                KX2.d(mayaForegroundService.N, null, 0, new C5605lZ0(mayaForegroundService, ((Boolean) obj).booleanValue(), (FI) obj2, (String) obj3, null), 3);
                return C0589Fq2.a;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str = (String) obj2;
                String str2 = (String) obj3;
                MayaForegroundService mayaForegroundService2 = this.P;
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                mayaForegroundService2.getClass();
                if (booleanValue && mayaForegroundService2.K1) {
                    try {
                        mayaForegroundService2.L3.t(str2, false);
                    } catch (Exception e) {
                        File file = W5.a;
                        W5.c("RESEARCH board render failed: " + e);
                    }
                }
                if (booleanValue) {
                    KX2.d(mayaForegroundService2.N, AbstractC7349sY.b, 0, new KZ0(mayaForegroundService2, str, str2, null), 2);
                    try {
                        NotificationManager notificationManager = (NotificationManager) mayaForegroundService2.getSystemService("notification");
                        notificationManager.createNotificationChannel(new NotificationChannel("maya_research", AbstractC8320wQ2.h(mayaForegroundService2, R.string.system_channel_research, new Object[0]), 3));
                        PendingIntent activity = PendingIntent.getActivity(mayaForegroundService2, 7, new Intent(mayaForegroundService2, (Class<?>) MainActivity.class), 67108864);
                        C6888qh1 c6888qh1 = new C6888qh1(mayaForegroundService2, "maya_research");
                        c6888qh1.v.icon = android.R.drawable.ic_menu_search;
                        c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(mayaForegroundService2, R.string.system_research_done, new Object[0]));
                        c6888qh1.f = C6888qh1.c(AbstractC1564Pa2.p0(80, str));
                        C6510pB1 c6510pB1 = new C6510pB1(12);
                        c6510pB1.P = C6888qh1.c(str);
                        c6888qh1.e(c6510pB1);
                        c6888qh1.g = activity;
                        c6888qh1.d(16);
                        HT2.d(mayaForegroundService2, c6888qh1, "maya_research");
                        notificationManager.notify(9, c6888qh1.b());
                    } catch (Exception e2) {
                        File file2 = W5.a;
                        YK1.d("RESEARCH notify failed: ", e2.getMessage());
                    }
                }
                String r23 = MayaForegroundService.r2("serviceResearchReport", new C1727Qp1("outcome", booleanValue ? "poori ho gayi" : "nahi ho paayi"), new C1727Qp1("topic", str), new C1727Qp1("gist", MayaForegroundService.b2(str2)), new C1727Qp1("lang", mayaForegroundService2.q3()));
                if (r23 != null) {
                    mayaForegroundService2.L1(r23);
                }
                KX2.d(mayaForegroundService2.N, null, 0, new LZ0((T5) MayaForegroundService.p6.getValue(), null), 3);
                return C0589Fq2.a;
            case 2:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                String str3 = (String) obj2;
                C2315Wg1 c2315Wg1 = (C2315Wg1) obj3;
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                MayaForegroundService mayaForegroundService3 = this.P;
                mayaForegroundService3.getClass();
                boolean z = !AbstractC2396Xa2.p(C7562tO2.a0);
                AS as = mayaForegroundService3.N;
                if (z) {
                    KX2.d(as, AbstractC7349sY.b, 0, new RZ0(null, mayaForegroundService3, str3), 2);
                    try {
                        NotificationManager notificationManager2 = (NotificationManager) mayaForegroundService3.getSystemService("notification");
                        notificationManager2.createNotificationChannel(new NotificationChannel("maya_video_script", AbstractC8320wQ2.h(mayaForegroundService3, R.string.system_channel_scripts, new Object[0]), 3));
                        PendingIntent activity2 = PendingIntent.getActivity(mayaForegroundService3, 12, new Intent(mayaForegroundService3, (Class<?>) MainActivity.class), 67108864);
                        String h = (c2315Wg1 == null || !c2315Wg1.a) ? AbstractC8320wQ2.h(mayaForegroundService3, R.string.system_script_not_saved, str3) : AbstractC8320wQ2.h(mayaForegroundService3, R.string.system_script_saved, str3, c2315Wg1.b);
                        C6888qh1 c6888qh12 = new C6888qh1(mayaForegroundService3, "maya_video_script");
                        c6888qh12.v.icon = android.R.drawable.ic_menu_edit;
                        c6888qh12.e = C6888qh1.c(AbstractC8320wQ2.h(mayaForegroundService3, R.string.system_script_ready, new Object[0]));
                        c6888qh12.f = C6888qh1.c(AbstractC1564Pa2.p0(80, h));
                        C6510pB1 c6510pB12 = new C6510pB1(12);
                        c6510pB12.P = C6888qh1.c(h);
                        c6888qh12.e(c6510pB12);
                        c6888qh12.g = activity2;
                        c6888qh12.d(16);
                        HT2.d(mayaForegroundService3, c6888qh12, "maya_video_script");
                        notificationManager2.notify(22, c6888qh12.b());
                    } catch (Exception e3) {
                        File file3 = W5.a;
                        YK1.d("SCRIPT notify failed: ", e3.getMessage());
                    }
                }
                if (!AbstractC2396Xa2.p(C7562tO2.a0)) {
                    String r24 = MayaForegroundService.r2("serviceScriptReady", new C1727Qp1("title", str3), new C1727Qp1("words", String.valueOf(C7562tO2.t())));
                    if (r24 == null) {
                        r24 = "";
                    }
                    if ((c2315Wg1 == null || (r22 = c2315Wg1.d) == null) && (r22 = MayaForegroundService.r2("serviceScriptNotSaved", new C1727Qp1[0])) == null) {
                        r22 = "";
                    }
                    r2 = r24.concat(r22);
                } else {
                    r2 = MayaForegroundService.r2("serviceScriptFailed", new C1727Qp1("title", str3));
                    if (r2 == null) {
                        r2 = "";
                    }
                }
                String r25 = MayaForegroundService.r2(!(AbstractC2396Xa2.p(C7562tO2.a0) ^ true) ? "serviceScriptTailFailed" : booleanValue2 ? "serviceScriptTailDone" : "serviceScriptTailNotes", new C1727Qp1[0]);
                String r26 = MayaForegroundService.r2("serviceScriptReport", new C1727Qp1("head", r2), new C1727Qp1("tail", r25 != null ? r25 : ""));
                if (r26 != null) {
                    mayaForegroundService3.L1(r26);
                }
                KX2.d(as, null, 0, new SZ0((T5) MayaForegroundService.p6.getValue(), null), 3);
                return C0589Fq2.a;
            case 3:
                MayaForegroundService mayaForegroundService4 = this.P;
                KX2.d(mayaForegroundService4.N, null, 0, new C5605lZ0(mayaForegroundService4, ((Boolean) obj).booleanValue(), (FI) obj2, (String) obj3, null), 3);
                return C0589Fq2.a;
            default:
                boolean booleanValue3 = ((Boolean) obj).booleanValue();
                String str4 = (String) obj2;
                String str5 = (String) obj3;
                MayaForegroundService mayaForegroundService5 = this.P;
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                mayaForegroundService5.getClass();
                if (booleanValue3 && mayaForegroundService5.L1) {
                    try {
                        mayaForegroundService5.L3.t(str5, false);
                    } catch (Exception e4) {
                        File file4 = W5.a;
                        W5.c("ANALYSIS board render failed: " + e4);
                    }
                }
                if (booleanValue3) {
                    obj4 = "nahi ho paayi";
                    KX2.d(mayaForegroundService5.N, AbstractC7349sY.b, 0, new C4353gZ0(mayaForegroundService5, str4, str5, null), 2);
                    try {
                        NotificationManager notificationManager3 = (NotificationManager) mayaForegroundService5.getSystemService("notification");
                        notificationManager3.createNotificationChannel(new NotificationChannel("maya_market_analysis", AbstractC8320wQ2.h(mayaForegroundService5, R.string.system_channel_analysis, new Object[0]), 3));
                        PendingIntent activity3 = PendingIntent.getActivity(mayaForegroundService5, 11, new Intent(mayaForegroundService5, (Class<?>) MainActivity.class), 67108864);
                        C6888qh1 c6888qh13 = new C6888qh1(mayaForegroundService5, "maya_market_analysis");
                        c6888qh13.v.icon = android.R.drawable.ic_menu_sort_by_size;
                        c6888qh13.e = C6888qh1.c(AbstractC8320wQ2.h(mayaForegroundService5, R.string.system_analysis_ready, new Object[0]));
                        c6888qh13.f = C6888qh1.c(AbstractC1564Pa2.p0(80, str4));
                        C6510pB1 c6510pB13 = new C6510pB1(12);
                        c6510pB13.P = C6888qh1.c(str4);
                        c6888qh13.e(c6510pB13);
                        c6888qh13.g = activity3;
                        c6888qh13.d(16);
                        HT2.d(mayaForegroundService5, c6888qh13, "maya_market_analysis");
                        notificationManager3.notify(11, c6888qh13.b());
                    } catch (Exception e5) {
                        File file5 = W5.a;
                        YK1.d("ANALYSIS notify failed: ", e5.getMessage());
                    }
                } else {
                    obj4 = "nahi ho paayi";
                }
                String r27 = MayaForegroundService.r2("serviceMarketReport", new C1727Qp1("outcome", booleanValue3 ? "poori ho gayi" : obj4), new C1727Qp1("title", str4), new C1727Qp1("gist", MayaForegroundService.b2(str5)), new C1727Qp1("lang", mayaForegroundService5.q3()));
                if (r27 != null) {
                    mayaForegroundService5.L1(r27);
                }
                KX2.d(mayaForegroundService5.N, null, 0, new C4604hZ0((T5) MayaForegroundService.p6.getValue(), null), 3);
                return C0589Fq2.a;
        }
    }
}
