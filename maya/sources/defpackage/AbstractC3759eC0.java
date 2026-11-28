package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: eC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3759eC0 {
    public static final AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final M92 b;
    public static final ME1 c;
    public static volatile String d;
    public static volatile C5008jB0 e;
    public static volatile int f;
    public static volatile String g;

    static {
        M92 b2 = AbstractC8066vP2.b(null);
        b = b2;
        c = new ME1(b2);
        g = "";
    }

    public static void a(String str) {
        d = str;
        M92 m92 = b;
        m92.getClass();
        m92.j(null, str);
    }

    public static void b(Context context, int i) {
        AbstractC8195vw.e(0, context, "maya_key_standing").putString("server_key", AbstractC3637di0.d(i)).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int[]] */
    public static int c(Context context) {
        Object rk1;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_key_standing", 0);
        String string = sharedPreferences.getString("server_key", null);
        if (string != null) {
            ?? D = AbstractC8195vw.D(4);
            int length = D.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ?? r5 = D[i];
                if (AbstractC3637di0.d(r5).equals(string)) {
                    z = r5;
                    break;
                }
                i++;
            }
            if (z) {
                return z ? 1 : 0;
            }
            return 1;
        }
        try {
            ArrayList f2 = OC.k.v(context.getApplicationContext()).f();
            if (!f2.isEmpty()) {
                Iterator it = f2.iterator();
                loop1: while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List list = ((FS) it.next()).c;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (!((PC) it2.next()).a) {
                                z = true;
                                break loop1;
                            }
                        }
                    }
                }
            }
            rk1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Boolean bool = Boolean.FALSE;
        boolean z2 = rk1 instanceof RK1;
        Object obj = rk1;
        if (z2) {
            obj = bool;
        }
        int i2 = ((Boolean) obj).booleanValue() ? 3 : 1;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String d2 = AbstractC3637di0.d(i2);
        edit.putString("server_key", d2).apply();
        AS as = AbstractC2102Uf0.a;
        AbstractC2102Uf0.b(context, "KEYGATE standing seeded ".concat(d2));
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r1) == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC5759mB0 d(Context context) {
        Object rk1;
        boolean z;
        try {
            Context applicationContext = context.getApplicationContext();
            IW1 d2 = IW1.g.d(applicationContext);
            C5744m71 c5744m71 = C2586Yw0.a;
            boolean a2 = C2586Yw0.a();
            String r = d2.r();
            if (!a2) {
                if (!AbstractC2396Xa2.p(d2.g())) {
                    z = true;
                }
                z = false;
            }
            String E = d2.E("gemini_api_key_hint");
            if (E == null) {
                E = "";
            }
            rk1 = AbstractC6353oY2.a(z, !AbstractC2396Xa2.p(E), c(applicationContext), a2, !a2 && d2.u(), e, AbstractC6353oY2.c(r), System.currentTimeMillis());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = C5509lB0.a;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return (AbstractC5759mB0) rk1;
    }
}
