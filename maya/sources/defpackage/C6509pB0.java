package defpackage;

import android.app.NotificationManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Map;

/* renamed from: pB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6509pB0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6509pB0(int i, Context context, String str) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str = this.Q;
        Context context = this.P;
        switch (this.O) {
            case 0:
                AS as = AbstractC2102Uf0.a;
                AbstractC2102Uf0.b(context, "KEYGUIDE link from=" + str);
                AbstractC3599dY2.h(context, "https://aistudio.google.com/apikey");
                return c0589Fq2;
            case 1:
                try {
                    Object systemService = context.getSystemService("notification");
                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((str.hashCode() & 1048575) + 61100000);
                    }
                } catch (Throwable unused) {
                }
                C0204By1 n = C0204By1.Y.n(context);
                C2275Vw1 c2275Vw1 = new C2275Vw1(null, str);
                M92 m92 = n.W;
                m92.getClass();
                m92.j(null, c2275Vw1);
                KX2.d(n.w, null, 0, new C6202nx1(n, str, null), 3);
                return c0589Fq2;
            case 2:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.C(context, AbstractC6454oy.g(new StringBuilder(), str, " ka analysis karo"));
                return c0589Fq2;
            case 3:
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                C3160bo0.C(context, AbstractC6454oy.g(new StringBuilder(), str, " pe ek Instagram post likho"));
                return c0589Fq2;
            case 4:
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                C3160bo0.C(context, AbstractC6454oy.g(new StringBuilder(), str, " pe tees second ki reel script banao"));
                return c0589Fq2;
            case 5:
                C3160bo0 c3160bo04 = MayaForegroundService.p5;
                C3160bo0.C(context, AbstractC6454oy.g(new StringBuilder(), str, " pe ek carousel banao"));
                return c0589Fq2;
            case 6:
                C3160bo0 c3160bo05 = MayaForegroundService.p5;
                C3160bo0.C(context, str.length() == 0 ? "mere business ke liye marketing plan banao" : str.concat(" ke liye marketing plan banao"));
                return c0589Fq2;
            case 7:
                Map map = WR0.a;
                try {
                    ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya content", str));
                } catch (Throwable unused2) {
                }
                Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.toolsui_mkt_copied, new Object[0]), 0).show();
                return c0589Fq2;
            default:
                Map map2 = WR0.a;
                try {
                    context.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), AbstractC8320wQ2.h(context, R.string.toolsui_common_share, new Object[0])).addFlags(268435456));
                } catch (Throwable unused3) {
                }
                return c0589Fq2;
        }
    }
}
