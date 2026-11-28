package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Y80 {
    public static final P80 a;
    public static final P80 b;
    public static final List c;
    public static final long d;
    public static final M92 e;
    public static final ME1 f;
    public static final AS g;
    public static volatile F82 h;
    public static final M92 i;
    public static final ME1 j;
    public static volatile F82 k;

    static {
        P80 p80 = new P80("yunet_640.tflite", 246892L, "5ed5fc93b91677fd1e796daf6554c313f2ff8d9b3c5321f71a1a1c60d71051f3");
        a = p80;
        P80 p802 = new P80("sface_w8.tflite", 9868712L, "7b1dd90ab90781cc3dc99b68837c09aace20ef281d13f5a2f3c5b7130ee44460");
        b = p802;
        List m = TK.m(p80, p802);
        c = m;
        Iterator it = m.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += ((P80) it.next()).b;
        }
        d = j2;
        S80 s80 = S80.a;
        M92 b2 = AbstractC8066vP2.b(s80);
        e = b2;
        f = new ME1(b2);
        g = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        M92 b3 = AbstractC8066vP2.b(s80);
        i = b3;
        j = new ME1(b3);
    }

    public static void a() {
        F82 f82 = h;
        if (f82 != null) {
            f82.g(null);
        }
        h = null;
        M92 m92 = e;
        if (m92.getValue() instanceof Q80) {
            S80 s80 = S80.a;
            m92.getClass();
            m92.j(null, s80);
        }
    }

    public static void b() {
        F82 f82 = k;
        if (f82 != null) {
            f82.g(null);
        }
        k = null;
        M92 m92 = i;
        if (m92.getValue() instanceof Q80) {
            S80 s80 = S80.a;
            m92.getClass();
            m92.j(null, s80);
        }
    }

    public static void c(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (g(applicationContext)) {
            return;
        }
        F82 f82 = h;
        if (f82 == null || !f82.c()) {
            h = KX2.d(g, null, 0, new W80(applicationContext, null), 3);
        }
    }

    public static void d(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (f(applicationContext)) {
            return;
        }
        F82 f82 = k;
        if (f82 == null || !f82.c()) {
            k = KX2.d(g, null, 0, new X80(applicationContext, null), 3);
        }
    }

    public static File e(Context context, P80 p80) {
        return new File(new File(context.getApplicationContext().getFilesDir(), "face_models"), p80.a);
    }

    public static boolean f(Context context) {
        boolean z = e(context, a).length() == 246892;
        if (z) {
            M92 m92 = i;
            if (!(m92.getValue() instanceof T80)) {
                T80 t80 = T80.a;
                m92.getClass();
                m92.j(null, t80);
            }
        }
        return z;
    }

    public static boolean g(Context context) {
        List list = c;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                P80 p80 = (P80) it.next();
                if (e(context, p80).length() != p80.b) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            M92 m92 = e;
            if (!(m92.getValue() instanceof T80)) {
                T80 t80 = T80.a;
                m92.getClass();
                m92.j(null, t80);
            }
        }
        return z;
    }
}
