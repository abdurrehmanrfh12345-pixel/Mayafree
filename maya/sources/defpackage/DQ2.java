package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class DQ2 {
    public static final void a(String str, C6819qQ0 c6819qQ0, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, String str3, String str4, List list, String str5, TO to, int i) {
        to.d0(2126628425);
        if ((i & 14) == 0) {
            to.g(str);
        }
        if ((i & 112) == 0) {
            to.i(c6819qQ0);
        }
        if ((i & 896) == 0) {
            to.g(str2);
        }
        if ((i & 7168) == 0) {
            to.i(interfaceC0439Ef0);
        }
        if ((57344 & i) == 0) {
            to.i(interfaceC0439Ef02);
        }
        if ((458752 & i) == 0) {
            to.g(str3);
        }
        if ((3670016 & i) == 0) {
            to.g(str4);
        }
        if ((234881024 & i) == 0) {
            to.g(str5);
        }
        if (AbstractC2396Xa2.p(str)) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new D0(str, c6819qQ0, str2, interfaceC0439Ef0, interfaceC0439Ef02, str3, str4, list, str5, i, 0);
                return;
            }
            return;
        }
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        C1589Ph c1589Ph = C1589Ph.a;
        O31 c = C1589Ph.c();
        c1589Ph.a();
        long j = C1589Ph.c().o;
        c1589Ph.a();
        long h = AbstractC5216k03.h(c.t ? 0.18f : 0.13f, C1589Ph.c().h, j);
        c1589Ph.a();
        DS2.a(C7711u.R, new C4097fY(1, false, false, false), AbstractC1416Np2.o(1874494418, to, new G0(0.82f * ((Configuration) to.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp, AbstractC6304oM1.b(C1589Ph.b().O * 24), h, j, c, str, str4, interfaceC0439Ef0, interfaceC0439Ef02, str5, str2, str3, list, c6819qQ0, context)), to, 438, 0);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new D0(str, c6819qQ0, str2, interfaceC0439Ef0, interfaceC0439Ef02, str3, str4, list, str5, i, 1);
        }
    }

    public static final boolean b(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final Rect c(InterfaceC0843Ic0 interfaceC0843Ic0, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        C1882Sc0 a = PQ2.a(((b) interfaceC0843Ic0).f);
        WF1 b = a != null ? PQ2.b(a) : null;
        if (b == null) {
            return null;
        }
        int i = (int) b.a;
        int i2 = iArr[0];
        int i3 = iArr2[0];
        int i4 = (int) b.b;
        int i5 = iArr[1];
        int i6 = iArr2[1];
        return new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) b.c) + i2) - i3, (((int) b.d) + i5) - i6);
    }

    public static final View d(AbstractC0112Bb1 abstractC0112Bb1) {
        AbstractC0530Fc abstractC0530Fc = AbstractC4793iJ2.g(abstractC0112Bb1.N).W;
        View interopView = abstractC0530Fc != null ? abstractC0530Fc.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view".toString());
    }

    public static String e(double d) {
        return String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static String f(InterfaceC7669tp1 interfaceC7669tp1) {
        if (interfaceC7669tp1.equals(C6920qp1.a)) {
            return "tone=owner";
        }
        if (!(interfaceC7669tp1 instanceof C7169rp1)) {
            if (interfaceC7669tp1 instanceof C7419sp1) {
                return "tone=owner refused=".concat(AbstractC1564Pa2.p0(80, ((C7419sp1) interfaceC7669tp1).a).replace(' ', '_'));
            }
            throw new RuntimeException();
        }
        C7956uy2 c7956uy2 = ((C7169rp1) interfaceC7669tp1).a;
        String e = e(c7956uy2.b);
        String format = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c7956uy2.c)}, 1));
        return AbstractC5894mj.s("tone=pack ", AbstractC6454oy.g(AbstractC8195vw.o("gain_db=", e, " ceiling=", format, " bands=["), SK.R(c7956uy2.a, " ", null, null, C0892Io1.X, 30), "]"));
    }

    public static Double g(String str, JSONObject jSONObject) {
        Object opt = jSONObject.opt(str);
        Number number = opt instanceof Number ? (Number) opt : null;
        if (number == null) {
            return null;
        }
        double doubleValue = number.doubleValue();
        Double valueOf = Double.valueOf(doubleValue);
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            return null;
        }
        return valueOf;
    }

    public static InterfaceC7669tp1 h(Object obj) {
        double doubleValue;
        int i;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject == null) {
            return new C7419sp1("not an object");
        }
        Object opt = jSONObject.opt("bands");
        JSONArray jSONArray = opt instanceof JSONArray ? (JSONArray) opt : null;
        if (jSONArray == null) {
            return new C7419sp1("no bands list");
        }
        if (jSONArray.length() > 8) {
            return new C7419sp1(AbstractC8195vw.f(jSONArray.length(), " bands, at most 8"));
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object opt2 = jSONArray.opt(i2);
            JSONObject jSONObject2 = opt2 instanceof JSONObject ? (JSONObject) opt2 : null;
            if (jSONObject2 == null) {
                return new C7419sp1(AbstractC5894mj.i("band ", i2, " is not an object"));
            }
            Object opt3 = jSONObject2.opt("kind");
            String str = opt3 instanceof String ? (String) opt3 : null;
            if (TX2.b(str, "peak")) {
                i = 1;
            } else {
                if (!TX2.b(str, "high_shelf")) {
                    return new C7419sp1(AbstractC5894mj.i("band ", i2, ": kind is not peak or high_shelf"));
                }
                i = 2;
            }
            int i3 = i;
            Double g = g("hz", jSONObject2);
            if (g == null) {
                return new C7419sp1(AbstractC5894mj.i("band ", i2, ": hz is not a number"));
            }
            double doubleValue2 = g.doubleValue();
            Double g2 = g("db", jSONObject2);
            if (g2 == null) {
                return new C7419sp1(AbstractC5894mj.i("band ", i2, ": db is not a number"));
            }
            double doubleValue3 = g2.doubleValue();
            Double g3 = g("q", jSONObject2);
            if (g3 == null) {
                return new C7419sp1(AbstractC5894mj.i("band ", i2, ": q is not a number"));
            }
            double doubleValue4 = g3.doubleValue();
            if (doubleValue2 < 40.0d || doubleValue2 > 11500.0d) {
                return new C7419sp1(AbstractC5894mj.k(e(40.0d), "..", e(11500.0d), AbstractC8195vw.l("band ", i2, ": hz ", e(doubleValue2), " outside ")));
            }
            if (doubleValue3 < -18.0d || doubleValue3 > 18.0d) {
                return new C7419sp1(AbstractC5894mj.k(e(18.0d), "..", e(18.0d), AbstractC8195vw.l("band ", i2, ": db ", e(doubleValue3), " outside -")));
            }
            if (doubleValue4 < 0.2d || doubleValue4 > 6.0d) {
                return new C7419sp1(AbstractC5894mj.k(e(0.2d), "..", e(6.0d), AbstractC8195vw.l("band ", i2, ": q ", e(doubleValue4), " outside ")));
            }
            arrayList.add(new C7706ty2(i3, doubleValue2, doubleValue3, doubleValue4));
        }
        Double g4 = g("gain_db", jSONObject);
        if (g4 == null) {
            return new C7419sp1("gain_db is not a number");
        }
        double doubleValue5 = g4.doubleValue();
        if (doubleValue5 < -6.0d || doubleValue5 > 12.0d) {
            String e = e(doubleValue5);
            String e2 = e(-6.0d);
            String e3 = e(12.0d);
            StringBuilder o = AbstractC8195vw.o("gain_db ", e, " outside ", e2, "..");
            o.append(e3);
            return new C7419sp1(o.toString());
        }
        if (jSONObject.has("ceiling")) {
            Double g5 = g("ceiling", jSONObject);
            if (g5 == null) {
                return new C7419sp1("ceiling is not a number");
            }
            doubleValue = g5.doubleValue();
        } else {
            doubleValue = C7956uy2.f.c;
        }
        if (doubleValue >= 0.5d && doubleValue <= 0.95d) {
            double d = C7956uy2.f.d;
            return new C7169rp1(new C7956uy2(arrayList, doubleValue5, doubleValue));
        }
        String e4 = e(doubleValue);
        String e5 = e(0.5d);
        String e6 = e(0.95d);
        StringBuilder o2 = AbstractC8195vw.o("ceiling ", e4, " outside ", e5, "..");
        o2.append(e6);
        return new C7419sp1(o2.toString());
    }

    public static C7956uy2 i(InterfaceC7669tp1 interfaceC7669tp1) {
        C7956uy2 c7956uy2;
        C7169rp1 c7169rp1 = interfaceC7669tp1 instanceof C7169rp1 ? (C7169rp1) interfaceC7669tp1 : null;
        return (c7169rp1 == null || (c7956uy2 = c7169rp1.a) == null) ? C7956uy2.f : c7956uy2;
    }

    public static final Object j(PO1 po1, PO1 po12, InterfaceC0959Jf0 interfaceC0959Jf0) {
        Object rl;
        Object i0;
        try {
            AbstractC1416Np2.h(2, interfaceC0959Jf0);
            rl = interfaceC0959Jf0.j(po12, po1);
        } catch (Throwable th) {
            rl = new RL(th, false);
        }
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        if (rl == enumC7579tT || (i0 = po1.i0(rl)) == WJ2.b) {
            return enumC7579tT;
        }
        if (i0 instanceof RL) {
            throw ((RL) i0).a;
        }
        return WJ2.c(i0);
    }
}
