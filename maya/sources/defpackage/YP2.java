package defpackage;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class YP2 {
    public static final long[] a = {400, 1200};
    public static C1854Rv0 b;

    public static final boolean a(Context context) {
        Object rk1;
        Object rk12;
        int i = Build.VERSION.SDK_INT;
        try {
            rk1 = Boolean.valueOf(AbstractC3211c03.a(context));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.TRUE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        try {
            rk12 = Boolean.valueOf(AbstractC4088fV2.f(context).b());
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Object obj2 = Boolean.TRUE;
        if (rk12 instanceof RK1) {
            rk12 = obj2;
        }
        return i >= 33 && !booleanValue && ((Boolean) rk12).booleanValue();
    }

    public static final boolean b(Context context) {
        Object rk1;
        Object rk12;
        try {
            rk1 = Boolean.valueOf(AbstractC3211c03.a(context));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.TRUE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        if (!((Boolean) rk1).booleanValue()) {
            try {
                rk12 = Boolean.valueOf(AbstractC4088fV2.f(context).b());
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            Object obj2 = Boolean.TRUE;
            if (rk12 instanceof RK1) {
                rk12 = obj2;
            }
            if (((Boolean) rk12).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final C7358sa0 c(File file) {
        int length;
        List list;
        int K;
        String path = file.getPath();
        char c = File.separatorChar;
        int K2 = AbstractC1564Pa2.K(path, c, 0, false, 4);
        if (K2 != 0) {
            length = (K2 <= 0 || path.charAt(K2 + (-1)) != ':') ? (K2 == -1 && AbstractC1564Pa2.C(path, ':')) ? path.length() : 0 : K2 + 1;
        } else if (path.length() <= 1 || path.charAt(1) != c || (K = AbstractC1564Pa2.K(path, c, 2, false, 4)) < 0) {
            length = 1;
        } else {
            int K3 = AbstractC1564Pa2.K(path, c, K + 1, false, 4);
            length = K3 >= 0 ? K3 + 1 : path.length();
        }
        String substring = path.substring(0, length);
        String substring2 = path.substring(length);
        if (substring2.length() == 0) {
            list = H30.N;
        } else {
            List d0 = AbstractC1564Pa2.d0(substring2, new char[]{c}, 0, 6);
            ArrayList arrayList = new ArrayList(UK.t(d0, 10));
            Iterator it = d0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new C7358sa0(new File(substring), list);
    }
}
