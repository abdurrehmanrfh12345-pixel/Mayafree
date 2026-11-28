package defpackage;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: dy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3699dy {
    public final Context a;
    public HF1 b;
    public C1237Lx c;
    public EC1 d;
    public String e;
    public boolean f;
    public C1237Lx g;
    public EC1 h;
    public ZB1 i;
    public C3680dt0 j;
    public C0397Du2 k;
    public HF1 l;
    public String m;
    public boolean n;
    public volatile YB1 o;

    public C3699dy(Context context) {
        this.a = context;
    }

    public static final Object a(C3699dy c3699dy, CS cs) {
        Context context = c3699dy.a;
        SM1 sm1 = new SM1(UX2.b(cs));
        try {
            RunnableC3508dC b = EC1.b(context);
            b.a(new RunnableC1549Ox(b, sm1), RQ2.c(context));
        } catch (Throwable unused) {
            sm1.k(null);
        }
        return sm1.a();
    }

    public static final C6204ny b(C3699dy c3699dy, String str) {
        c3699dy.getClass();
        return d(str).equals("front") ? C6204ny.b : C6204ny.c;
    }

    public static final String c(C3699dy c3699dy) {
        c3699dy.getClass();
        return new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Long.valueOf(System.currentTimeMillis()));
    }

    public static String d(String str) {
        return AbstractC2396Xa2.u(str.toLowerCase(Locale.ROOT), "front", false) ? "front" : "back";
    }

    public final void e() {
        HF1 hf1 = this.l;
        if (hf1 != null) {
            try {
                hf1.close();
            } catch (Throwable unused) {
            }
        }
        this.l = null;
        this.o = null;
        try {
            EC1 ec1 = this.h;
            if (ec1 != null) {
                ec1.e();
            }
        } catch (Exception unused2) {
        }
        try {
            C1237Lx c1237Lx = this.g;
            if (c1237Lx != null) {
                c1237Lx.c();
            }
        } catch (Throwable unused3) {
        }
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
    }
}
