package defpackage;

import android.content.Context;
import java.io.File;
import java.security.MessageDigest;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class VA1 {
    public final String a;
    public final Context b;
    public final C0868Ii1 c;
    public final C0021Ae2 d;
    public volatile String e;

    public VA1(Context context, String str) {
        this.a = str;
        this.b = context.getApplicationContext();
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(15L, timeUnit);
        c0764Hi1.d(120L, timeUnit);
        c0764Hi1.a(150L, timeUnit);
        c0764Hi1.h = true;
        this.c = new C0868Ii1(c0764Hi1);
        this.d = new C0021Ae2(new C7450sx0(this, 27));
    }

    public static /* synthetic */ byte[] c(VA1 va1, String str) {
        return va1.b(1024, 1024, 0, str);
    }

    public final File a(int i, int i2, int i3, String str) {
        return new File((File) this.d.getValue(), AbstractC6140ni.y(MessageDigest.getInstance("SHA-1").digest((str + "|" + i + "|" + i2 + "|" + i3 + "|flux").getBytes(GC.a)), "", null, null, C5690lu1.k0, 30).concat(".img"));
    }

    public final byte[] b(int i, int i2, int i3, String str) {
        Object rk1;
        File a = a(i, i2, i3, str);
        if (!a.exists() || a.length() <= 2048) {
            return null;
        }
        try {
            rk1 = AbstractC1250Ma0.i(a);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (byte[]) (rk1 instanceof RK1 ? null : rk1);
    }
}
