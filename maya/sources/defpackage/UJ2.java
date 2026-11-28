package defpackage;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class UJ2 {
    public static final C5519lD2 a = new C5519lD2(0.31006f, 0.31616f);
    public static final C5519lD2 b = new C5519lD2(0.34567f, 0.3585f);
    public static final C5519lD2 c = new C5519lD2(0.32168f, 0.33767f);
    public static final C5519lD2 d = new C5519lD2(0.31271f, 0.32902f);
    public static final float[] e = {0.964212f, 1.0f, 0.825188f};

    public static final void a(int i, TO to) {
        to.d0(-463418859);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(928703571);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = new C2848aZ(context);
                to.l0(Q);
            }
            C2848aZ c2848aZ = (C2848aZ) Q;
            Object k = AbstractC2628Zg2.k(928705484, to, false);
            if (k == c0767Hj0) {
                k = AbstractC5717m03.i(0);
                to.l0(k);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k;
            to.r(false);
            int h = c2663Zp1.h();
            to.b0(928707133);
            boolean e2 = to.e(h);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (e2 || Q2 == c0767Hj0) {
                Q2 = AbstractC6217o03.g(SK.k0(c2848aZ.k(), new IT(8)), c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k2 = AbstractC2628Zg2.k(928709395, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(928711507, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(430256095, to, new C8475x3(interfaceC1367Nd1, context, c2848aZ, interfaceC1367Nd12, (InterfaceC1367Nd1) k3, c2663Zp1, 4)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 19);
        }
    }

    public static String b(String str) {
        return str != null ? "android-app://androidx.navigation/".concat(str) : "";
    }

    public static String c(Context context, int i) {
        if (i <= 16777215) {
            return String.valueOf(i);
        }
        try {
            return context.getResources().getResourceName(i);
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }

    public static String d(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : AbstractC1564Pa2.d0(str, new char[]{'/'}, 0, 6)) {
            if (str2.length() != 0 && !str2.equals(".")) {
                if (!str2.equals("..")) {
                    arrayList.add(str2);
                } else if (!arrayList.isEmpty()) {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        return "/".concat(SK.R(arrayList, "/", null, null, null, 62));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(String str) {
        String obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', '\'')).toString();
        if (obj.length() == 0) {
            return d("/data/data/com.termux/files/home/.maya");
        }
        if (!obj.equals("~") && !obj.equals("~/")) {
            if (AbstractC2396Xa2.u(obj, "~/", false)) {
                obj = "/data/data/com.termux/files/home/".concat(AbstractC1564Pa2.X("~/", obj));
            } else if (!obj.equals("$HOME") && !obj.equals("${HOME}")) {
                if (AbstractC2396Xa2.u(obj, "$HOME/", false)) {
                    obj = "/data/data/com.termux/files/home/".concat(AbstractC1564Pa2.X("$HOME/", obj));
                } else if (AbstractC2396Xa2.u(obj, "${HOME}/", false)) {
                    obj = "/data/data/com.termux/files/home/".concat(AbstractC1564Pa2.X("${HOME}/", obj));
                }
            }
            if (!AbstractC2396Xa2.u(obj, "/", false)) {
                obj = "/data/data/com.termux/files/home/.maya/".concat(obj);
            }
            return d(obj);
        }
        obj = "/data/data/com.termux/files/home";
        if (!AbstractC2396Xa2.u(obj, "/", false)) {
        }
        return d(obj);
    }
}
