package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.Settings;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* loaded from: classes.dex */
public final class E0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E0(C7797uL c7797uL, Context context, int i) {
        super(0);
        this.O = i;
        this.P = context;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        Object rk12;
        int i = 0;
        switch (this.O) {
            case 0:
                AbstractC3599dY2.h(this.P, "https://getmaya.online/contact");
                return C0589Fq2.a;
            case 1:
                AbstractC4040fJ2.c(this.P);
                return C0589Fq2.a;
            case 2:
                C3707e c3707e = C3707e.a;
                C3707e.i(this.P);
                return C0589Fq2.a;
            case 3:
                AbstractC4040fJ2.a(this.P);
                return C0589Fq2.a;
            case 4:
                C3722e3 c3722e3 = C3722e3.a;
                C3722e3.e.execute(new RunnableC2971b3(this.P.getApplicationContext(), i));
                return C0589Fq2.a;
            case 5:
                C3722e3 c3722e32 = C3722e3.a;
                C3722e3.e.execute(new RunnableC2971b3(this.P.getApplicationContext(), i));
                return C0589Fq2.a;
            case 6:
                List list = AbstractC0470En.a;
                AbstractC0470En.b(this.P);
                return C0589Fq2.a;
            case 7:
                Object obj = C0589Fq2.a;
                Context context = this.P;
                try {
                    context.startActivity(new Intent("android.service.wallpaper.CHANGE_LIVE_WALLPAPER").putExtra("android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT", new ComponentName(context, (Class<?>) MayaWallpaperService.class)).addFlags(268435456));
                    rk1 = obj;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (!(!(rk1 instanceof RK1))) {
                    try {
                        context.startActivity(new Intent("android.service.wallpaper.LIVE_WALLPAPER_CHOOSER").addFlags(268435456));
                    } catch (Throwable unused) {
                    }
                }
                return obj;
            case 8:
                return Long.valueOf(this.P.getApplicationContext().getSharedPreferences("maya_agentic", 0).getLong("llm_stand_in_at", 0L));
            case 9:
                return OR2.d(this.P);
            case 10:
                C5496l8 c5496l8 = C5496l8.a;
                Context context2 = this.P;
                long currentTimeMillis = System.currentTimeMillis();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    rk12 = Integer.valueOf(Settings.Global.getInt(context2.getContentResolver(), "boot_count", -1));
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                if (rk12 instanceof RK1) {
                    rk12 = -1;
                }
                return new C2252Vq2(((Number) rk12).intValue(), currentTimeMillis, elapsedRealtime);
            case 11:
                AbstractC3599dY2.h(this.P, "https://aistudio.google.com/apikey");
                return C0589Fq2.a;
            case 12:
                C6965r02 e = B02.g.i(this.P).e("web-design");
                if (e == null) {
                    return null;
                }
                if (!e.f) {
                    e = null;
                }
                if (e != null) {
                    return e.c;
                }
                return null;
            case TYPE_UINT32_VALUE:
                return IW1.g.d(this.P).e();
            case TYPE_ENUM_VALUE:
                return IW1.g.d(this.P).g();
            case 15:
                return IW1.g.d(this.P).p();
            case 16:
                AbstractC3599dY2.h(this.P, "https://console.deepgram.com/signup");
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                Context context3 = this.P;
                try {
                    context3.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context3.getPackageName(), null)).addFlags(268435456));
                } catch (Throwable unused2) {
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                P80 p80 = Y80.a;
                Y80.c(this.P);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Context context4 = this.P;
                try {
                    context4.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context4.getPackageName())).addFlags(268435456));
                } catch (Throwable unused3) {
                }
                return C0589Fq2.a;
            case 20:
                WatchmanActivity watchmanActivity = WatchmanActivity.p0;
                Context context5 = this.P;
                context5.startActivity(new Intent(context5, (Class<?>) WatchmanActivity.class).addFlags(268435456).putExtra("names", false));
                return C0589Fq2.a;
            case 21:
                C6383og0 c6383og0 = C6383og0.a;
                C6383og0.f(this.P, C5501l90.p0);
                return C0589Fq2.a;
            case 22:
                C3707e c3707e2 = C3707e.a;
                C3707e.j(this.P);
                return C0589Fq2.a;
            case 23:
                P80 p802 = Y80.a;
                Y80.c(this.P);
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                P80 p803 = Y80.a;
                Y80.c(this.P);
                return C0589Fq2.a;
            case 25:
                C2210Vg0 c2210Vg0 = C6887qh0.a;
                try {
                    C6887qh0.b(this.P);
                } catch (Throwable unused4) {
                }
                return C0589Fq2.a;
            case 26:
                return new C3891ej0(this.P);
            case 27:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.C(this.P, "mere leads ki Excel bana do");
                return C0589Fq2.a;
            case 28:
                AbstractC3599dY2.h(this.P, C4536hI0.y);
                return C0589Fq2.a;
            default:
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                C3160bo0.C(this.P, "meri watchlist scan karo");
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E0(Context context, int i) {
        super(0);
        this.O = i;
        this.P = context;
    }
}
