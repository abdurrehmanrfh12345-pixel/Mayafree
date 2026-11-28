package defpackage;

import android.graphics.Shader;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: dT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3579dT2 {
    public static ArrayList a(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{'|'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            arrayList.add(d((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public static boolean b(String str, String str2, String str3) {
        ArrayList a = a(str);
        if (a.isEmpty()) {
            return false;
        }
        String d = d(str2);
        String d2 = d(str3);
        if (a.isEmpty()) {
            return false;
        }
        Iterator it = a.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            if ((d2.length() > 0 && (AbstractC1564Pa2.x(d2, str4, false) || AbstractC1564Pa2.x(str4, d2, false))) || (d.length() > 0 && AbstractC1564Pa2.x(d, AbstractC2396Xa2.s(str4, " ", "", false), false))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean c(int i, int i2) {
        return i == i2;
    }

    public static String d(String str) {
        if (str == null || AbstractC2396Xa2.p(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(charAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        return AbstractC4244g8.l(sb);
    }

    public static boolean e(String str, String str2) {
        String g = AbstractC1815Rl1.g(" ", d(str2), " ");
        if (AbstractC2396Xa2.p(g)) {
            return false;
        }
        Iterator it = a(str).iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (AbstractC1564Pa2.x(g, " " + str3 + " ", false)) {
                return true;
            }
            List d0 = AbstractC1564Pa2.d0(str3, new char[]{' '}, 0, 6);
            if (d0.size() >= 2) {
                if (!d0.isEmpty()) {
                    Iterator it2 = d0.iterator();
                    while (it2.hasNext()) {
                        if (!AbstractC1564Pa2.x(g, " " + ((String) it2.next()) + " ", false)) {
                            break;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final Shader.TileMode f(int i) {
        if (AbstractC5567lP2.b(i, 0)) {
            return Shader.TileMode.CLAMP;
        }
        if (AbstractC5567lP2.b(i, 1)) {
            return Shader.TileMode.REPEAT;
        }
        if (AbstractC5567lP2.b(i, 2)) {
            return Shader.TileMode.MIRROR;
        }
        if (AbstractC5567lP2.b(i, 3) && Build.VERSION.SDK_INT >= 31) {
            return C2648Zl2.a.b();
        }
        return Shader.TileMode.CLAMP;
    }
}
