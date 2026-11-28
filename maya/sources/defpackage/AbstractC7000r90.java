package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: r90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7000r90 {
    public static volatile int c;
    public static volatile C6751q90 d;
    public static volatile long e;
    public static final C1265Me a = new C1265Me(4, 2, 1);
    public static volatile String b = "";
    public static volatile String f = "";

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if ((r12 - (r1 != null ? r1.a : 0)) > 4000) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6751q90 a(Context context, Bitmap bitmap, String str) {
        D70 b2;
        Object rk1;
        C5751m90 c5751m90 = C5751m90.a;
        C5751m90.e(context);
        Float f2 = null;
        if (C5751m90.f() || (b2 = D70.m.b(context)) == null) {
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            rk1 = D70.b(b2, bitmap, C5751m90.c());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a2 = SK1.a(rk1);
        if (a2 != null) {
            File file = W5.a;
            String simpleName = a2.getClass().getSimpleName();
            String message = a2.getMessage();
            IB0.l("FACE analyse failed ", simpleName, ": ", message != null ? AbstractC1564Pa2.p0(120, message) : null);
            return null;
        }
        List list = (List) rk1;
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (str.equals(b)) {
            C6751q90 c6751q90 = d;
        }
        C1265Me c1265Me = a;
        synchronized (c1265Me) {
            ((C3886ei) c1265Me.P).clear();
        }
        b = str;
        c = list.isEmpty() ? c + 1 : 0;
        if (c >= 2) {
            C1265Me c1265Me2 = a;
            synchronized (c1265Me2) {
                ((C3886ei) c1265Me2.P).clear();
            }
        }
        C1265Me c1265Me3 = a;
        c1265Me3.c(list);
        boolean z = c1265Me3.d() >= c1265Me3.O || c >= 2;
        C6751q90 c6751q902 = new C6751q90(elapsedRealtime2, str, list, z ? c1265Me3.h() : H30.N, z);
        d = c6751q902;
        long j = elapsedRealtime2 - elapsedRealtime;
        String f3 = PP2.f(list);
        if (!f3.equals(f) || elapsedRealtime2 - e >= 10000) {
            f = f3;
            e = elapsedRealtime2;
            Map n = VS2.n(new C6354oZ(list, 1));
            Iterator it = list.iterator();
            if (it.hasNext()) {
                float f4 = ((C70) it.next()).b.c;
                while (it.hasNext()) {
                    f4 = Math.max(f4, ((C70) it.next()).b.c);
                }
                f2 = Float.valueOf(f4);
            }
            float floatValue = f2 != null ? f2.floatValue() : 0.0f;
            File file2 = W5.a;
            String str2 = c6751q902.b;
            int size = c6751q902.c.size();
            Integer num = (Integer) n.get(M80.N);
            int intValue = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) n.get(M80.O);
            int intValue2 = num2 != null ? num2.intValue() : 0;
            Integer num3 = (Integer) n.get(M80.P);
            int intValue3 = num3 != null ? num3.intValue() : 0;
            Integer num4 = (Integer) n.get(M80.Q);
            int intValue4 = num4 != null ? num4.intValue() : 0;
            String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(floatValue)}, 1));
            StringBuilder q = AbstractC5894mj.q("FACE scan lens=", size, str2, " n=", " id=");
            AbstractC8195vw.x(q, intValue, " unsure=", intValue2, " unk=");
            AbstractC8195vw.x(q, intValue3, " small=", intValue4, " best=");
            q.append(format);
            q.append(" ms=");
            q.append(j);
            W5.c(q.toString());
        }
        return c6751q902;
    }
}
