package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Map;

/* renamed from: cq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3417cq extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3417cq(int i, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        F82 f82;
        long t;
        Object rk1;
        switch (this.O) {
            case 0:
                Context context = this.P;
                try {
                    context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)).addFlags(268435456));
                } catch (Throwable unused) {
                }
                this.Q.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 1:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                Context context2 = this.P;
                C3160bo0.E(context2, new Intent(context2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.VOICE_REPLY_SEND"));
                this.Q.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 2:
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                Context context3 = this.P;
                C3160bo0.E(context3, new Intent(context3, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.VOICE_REPLY_CANCEL"));
                this.Q.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 3:
                Context context4 = this.P;
                context4.getSharedPreferences("maya_code_export", 0).edit().remove("export_tree_uri").apply();
                this.Q.setValue(UZ2.b(context4));
                return C0589Fq2.a;
            case 4:
                this.P.getSharedPreferences("maya_faces", 0).edit().putLong("consent_v1", System.currentTimeMillis()).apply();
                this.Q.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 5:
                this.Q.setValue(Boolean.FALSE);
                C0048Al1.a.d(this.P);
                return C0589Fq2.a;
            case 6:
                this.Q.setValue(Boolean.FALSE);
                C0048Al1 c0048Al1 = C0048Al1.a;
                Context context5 = this.P;
                synchronized (c0048Al1) {
                    try {
                        f82 = C0048Al1.h;
                    } catch (Exception e) {
                        C0048Al1.j = null;
                        C0048Al1.k = null;
                        C0048Al1.l = null;
                        M92 m92 = C0048Al1.e;
                        C6404ol1 c6404ol1 = new C6404ol1(t, 1, "cannot watch the network: ".concat(e.getClass().getSimpleName()));
                        m92.getClass();
                        m92.j(null, c6404ol1);
                    } finally {
                    }
                    if ((f82 == null || !f82.c()) && C0048Al1.j == null) {
                        Context applicationContext = context5.getApplicationContext();
                        M92 m922 = C0048Al1.e;
                        InterfaceC7403sl1 interfaceC7403sl1 = (InterfaceC7403sl1) m922.getValue();
                        t = C0048Al1.t(interfaceC7403sl1);
                        Object systemService = applicationContext.getSystemService("connectivity");
                        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                        FX fx = new FX(applicationContext, 3);
                        NetworkRequest build = new NetworkRequest.Builder().addCapability(12).addCapability(11).build();
                        C0048Al1.j = fx;
                        C0048Al1.k = connectivityManager;
                        C0048Al1.l = applicationContext;
                        C0048Al1.m = interfaceC7403sl1;
                        C7153rl1 c7153rl1 = new C7153rl1(t);
                        m922.getClass();
                        m922.j(null, c7153rl1);
                        if (connectivityManager == null) {
                            throw new IllegalStateException("no connectivity service");
                        }
                        connectivityManager.registerNetworkCallback(build, fx);
                        C0048Al1.s("TTS-LOCAL pack " + C0048Al1.b.a + ": waiting for an unmetered network");
                    }
                }
                return C0589Fq2.a;
            case 7:
                Context context6 = this.P;
                C0048Al1 c0048Al12 = C0048Al1.a;
                try {
                    Object systemService2 = context6.getApplicationContext().getSystemService("connectivity");
                    ConnectivityManager connectivityManager2 = systemService2 instanceof ConnectivityManager ? (ConnectivityManager) systemService2 : null;
                    rk1 = Boolean.valueOf(connectivityManager2 != null ? connectivityManager2.isActiveNetworkMetered() : true);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj = Boolean.TRUE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                if (((Boolean) rk1).booleanValue()) {
                    this.Q.setValue(obj);
                } else {
                    C0048Al1.a.d(context6);
                }
                return C0589Fq2.a;
            case 8:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                String obj2 = AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString();
                if (obj2.length() > 0) {
                    C3160bo0 c3160bo03 = MayaForegroundService.p5;
                    C3160bo0.C(this.P, obj2.concat(" ka analysis karo"));
                    interfaceC1367Nd1.setValue("");
                }
                return C0589Fq2.a;
            case 9:
                C3160bo0 c3160bo04 = MayaForegroundService.p5;
                Map map = WR0.a;
                C3160bo0.C(this.P, AbstractC5894mj.j(AbstractC1564Pa2.s0((String) this.Q.getValue()).toString(), " ka SEO audit karo"));
                return C0589Fq2.a;
            case 10:
                C3160bo0 c3160bo05 = MayaForegroundService.p5;
                Map map2 = WR0.a;
                C3160bo0.C(this.P, AbstractC5894mj.s("in competitors ka research karo: ", AbstractC1564Pa2.s0((String) this.Q.getValue()).toString()));
                return C0589Fq2.a;
            case 11:
                C3160bo0 c3160bo06 = MayaForegroundService.p5;
                List list = AbstractC2111Uh1.a;
                C3160bo0.C(this.P, AbstractC5894mj.j((String) this.Q.getValue(), " ka marketing ka hisaab dikhao"));
                return C0589Fq2.a;
            case 12:
                C6327oS0 c = AbstractC6577pS0.c(this.P, AbstractC6577pS0.a);
                List list2 = AbstractC2111Uh1.a;
                this.Q.setValue(c);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                if (!AbstractC4040fJ2.c(this.P)) {
                    this.Q.setValue(Boolean.TRUE);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                List list3 = AbstractC0470En.a;
                if (!AbstractC0470En.b(this.P)) {
                    this.Q.setValue(Boolean.TRUE);
                }
                return C0589Fq2.a;
            case 15:
                if (!AbstractC4040fJ2.c(this.P)) {
                    this.Q.setValue(Boolean.TRUE);
                }
                return C0589Fq2.a;
            case 16:
                AbstractC7820uQ2.b(this.P, this.Q, null);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                this.Q.setValue(OR2.e(this.P));
                return C0589Fq2.a;
            default:
                Intent intent = new Intent("android.intent.action.SET_WALLPAPER");
                Context context7 = this.P;
                this.Q.setValue(Boolean.valueOf(!(AbstractC4040fJ2.f(context7, intent) || AbstractC4040fJ2.f(context7, new Intent("android.service.wallpaper.LIVE_WALLPAPER_CHOOSER")))));
                return C0589Fq2.a;
        }
    }
}
