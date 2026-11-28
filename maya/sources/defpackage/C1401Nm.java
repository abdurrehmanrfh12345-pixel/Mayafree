package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.nio.charset.Charset;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: Nm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1401Nm {
    public static final C0021Ae2 a = new C0021Ae2(C7711u.q0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v7, types: [RK1] */
    public static PJ1 a(Context context, C6906qm c6906qm, String str) {
        Object rk1;
        String str2;
        String rk12;
        try {
            rk1 = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str3 = (String) rk1;
        str2 = "";
        if (str3 == null) {
            str3 = "";
        }
        String valueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
        String i = AT0.i("GET:", c6906qm.a, "/", str, ".mp4");
        OJ1 oj1 = new OJ1();
        oj1.f(AbstractC5894mj.n(AbstractC1815Rl1.i(YO2.g("V+VWCrcycZx2shj3IZvkM1D/ThOqbQ=="), "/api/android/avatar/"), c6906qm.a, "/", str, ".mp4"));
        oj1.c.p("X-Maya-Device", str3);
        oj1.c.p("X-Maya-Ts", valueOf);
        String g = YO2.g("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
        if (g.length() != 0) {
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                Charset charset = GC.a;
                mac.init(new SecretKeySpec(g.getBytes(charset), "HmacSHA256"));
                mac.update(valueOf.getBytes(charset));
                mac.update((byte) 46);
                mac.update(i.getBytes(charset));
                rk12 = AbstractC6140ni.y(mac.doFinal(), "", null, null, C2085Ub.s0, 30);
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            str2 = rk12 instanceof RK1 ? "" : rk12;
        }
        oj1.c.p("X-Maya-Sig", str2);
        return oj1.a();
    }
}
