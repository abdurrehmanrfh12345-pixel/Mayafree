package defpackage;

import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: lJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5543lJ2 {
    public static final Class[] a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static C1854Rv0 b;

    public static final boolean a(Object obj) {
        if (obj instanceof InterfaceC3984f52) {
            InterfaceC3984f52 interfaceC3984f52 = (InterfaceC3984f52) obj;
            if (interfaceC3984f52.b() != UG.Y && interfaceC3984f52.b() != C7562tO2.d0 && interfaceC3984f52.b() != C8356wZ2.a0) {
                return false;
            }
            Object value = interfaceC3984f52.getValue();
            if (value == null) {
                return true;
            }
            return a(value);
        }
        if ((obj instanceof InterfaceC0751Hf0) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = a;
        for (int i = 0; i < 7; i++) {
            if (clsArr[i].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static int b(C1937Sq c1937Sq, C2177Uy c2177Uy) {
        int i = c2177Uy.g ? 100 : 0;
        if (!c2177Uy.c().equals("(no label)")) {
            i += 50;
        }
        String str = c2177Uy.d;
        if (str != null) {
            i += 20;
        }
        if (c2177Uy.f) {
            i += 10;
        }
        int f = c1937Sq.f();
        C1937Sq c1937Sq2 = c2177Uy.e;
        if (f > 0 && c1937Sq2.e() > c1937Sq.f() * 0.8d) {
            i += 35;
        }
        if (!c2177Uy.h) {
            i -= 40;
        }
        if (c2177Uy.c().equals("(no label)") && str == null) {
            i -= 25;
        }
        return (c1937Sq.c() <= 0 || ((double) c1937Sq2.c()) <= ((double) c1937Sq.c()) * 0.5d) ? i : i - 30;
    }

    public static String c(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (AbstractC5857mZ2.c(charAt)) {
                z = sb.length() > 0;
            } else {
                if (z) {
                    sb.append(' ');
                    z = false;
                }
                if (charAt == 8216 || charAt == 8217) {
                    sb.append('\'');
                } else if (charAt == 8220 || charAt == 8221) {
                    sb.append('\"');
                } else if (charAt != 8230) {
                    sb.append(Character.toLowerCase(charAt));
                } else {
                    sb.append("...");
                }
            }
        }
        return sb.toString();
    }

    public static List d(String str, ArrayList arrayList) {
        C2498Ya0 f = XT1.f(new C0893Io2(new C6390oi(arrayList, 1), new K22(str, 5)), C7002r92.g0);
        KL a2 = AbstractC6467p03.a(C7002r92.h0, C7002r92.i0, C7002r92.j0, C7002r92.k0, C7002r92.l0, C7002r92.m0);
        List n = XT1.n(f);
        XK.v(n, a2);
        Iterator it = ((ArrayList) n).iterator();
        if (!it.hasNext()) {
            return H30.N;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(next);
        while (it.hasNext()) {
            arrayList2.add(it.next());
        }
        return arrayList2;
    }
}
