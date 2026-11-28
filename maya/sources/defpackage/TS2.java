package defpackage;

import android.content.Context;
import android.graphics.Path;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.wallpaper.MayaWallpaperService;

/* loaded from: classes.dex */
public abstract class TS2 {
    public static final C0526Fb a() {
        return new C0526Fb(new Path());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final void b(int i, TO to) {
        C1872Rz2 c1872Rz2;
        C3417cq c3417cq;
        boolean z;
        float f;
        Object obj;
        C9113zb1 c9113zb1;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String str;
        float f2;
        Integer num;
        TO to2;
        C1872Rz2 c1872Rz22;
        boolean z2;
        boolean z3;
        Integer num2;
        to.d0(1896197007);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(1449190514);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(1449192146, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1449193804, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(1449196530, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(1449203569, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC5717m03.i(0);
                to.l0(k4);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k4;
            to.r(false);
            AbstractC6793qJ2.b(interfaceC9036zI0, new C4466h1(interfaceC9036zI0, c2663Zp1, 4), to);
            AbstractC6793qJ2.f(Integer.valueOf(c2663Zp1.h()), Integer.valueOf(((Number) AbstractC6217o03.b(MayaWallpaperService.P, to).getValue()).intValue()), new C2080Tz2(null, interfaceC1367Nd12, interfaceC1367Nd1, context), to);
            C3417cq c3417cq2 = new C3417cq(18, interfaceC1367Nd14, context);
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            boolean booleanValue2 = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
            EnumC1456Nz2 enumC1456Nz2 = (EnumC1456Nz2) interfaceC1367Nd13.getValue();
            boolean booleanValue3 = ((Boolean) interfaceC1367Nd14.getValue()).booleanValue();
            if (booleanValue2) {
                c1872Rz2 = new C1872Rz2(true, true, booleanValue3 ? "This phone's wallpaper screen would not open from here. Use your phone's own Settings to change the wallpaper." : null, booleanValue3, !booleanValue3);
            } else {
                if (booleanValue) {
                    if ((enumC1456Nz2 != null ? AbstractC1976Sz2.a[enumC1456Nz2.ordinal()] : -1) == 1) {
                        c1872Rz2 = new C1872Rz2(true, false, booleanValue3 ? "This phone did not let Maya take her wallpaper off, and its wallpaper screen would not open from here. Change the wallpaper in your phone's own Settings." : "This phone did not let Maya take her wallpaper off. Choose any other wallpaper and hers goes.", true, !booleanValue3);
                    } else {
                        c1872Rz2 = new C1872Rz2(true, false, null, false, false);
                    }
                } else {
                    int i2 = enumC1456Nz2 == null ? -1 : AbstractC1976Sz2.a[enumC1456Nz2.ordinal()];
                    if (i2 == -1) {
                        c1872Rz2 = new C1872Rz2(false, false, null, false, false);
                    } else if (i2 == 1) {
                        c1872Rz2 = new C1872Rz2(false, false, "Maya is no longer your wallpaper.", false, false);
                    } else if (i2 == 2) {
                        c1872Rz2 = new C1872Rz2(false, false, booleanValue3 ? "Removed. Maya is no longer your wallpaper. To pick a new one, use your phone's own Settings." : "Removed. Maya is no longer your wallpaper.", false, !booleanValue3);
                    } else {
                        if (i2 != 3) {
                            throw new RuntimeException();
                        }
                        c1872Rz2 = new C1872Rz2(false, false, "Maya is not your wallpaper right now, so there is nothing to remove.", false, false);
                    }
                }
            }
            C1872Rz2 c1872Rz23 = c1872Rz2;
            boolean z4 = c1872Rz23.e;
            String str2 = c1872Rz23.c;
            boolean z5 = c1872Rz23.a;
            if ((z5 || str2 != null || z4) ? false : true) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C8993z71(i, 23);
                    return;
                }
                return;
            }
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
            float f3 = X51.c;
            float f4 = X51.b;
            InterfaceC0216Cb1 q = a.q(d, 0.0f, f3, 0.0f, f4, 5);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, q);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            to.b0(-1880311770);
            if (z5) {
                String g = p13.g(R.string.settings_core_wallpaper_note, to);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                z2 = z4;
                c3417cq = c3417cq2;
                str = str2;
                num = null;
                z = z5;
                obj = "This phone's wallpaper screen would not open from here. Use your phone's own Settings to change the wallpaper.";
                obj2 = "Removed. Maya is no longer your wallpaper.";
                obj3 = "Removed. Maya is no longer your wallpaper. To pick a new one, use your phone's own Settings.";
                obj4 = "This phone did not let Maya take her wallpaper off. Choose any other wallpaper and hers goes.";
                obj5 = "This phone did not let Maya take her wallpaper off, and its wallpaper screen would not open from here. Change the wallpaper in your phone's own Settings.";
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                c9113zb1 = c9113zb12;
                f = f4;
                to2 = to;
                AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                c1872Rz22 = c1872Rz23;
                boolean z6 = c1872Rz22.b;
                String g2 = p13.g(z6 ? R.string.settings_core_wallpaper_button_busy : R.string.settings_core_wallpaper_button, to2);
                C3155bn c3155bn = new C3155bn((AS) interfaceC7329sT, interfaceC1367Nd12, interfaceC1367Nd14, context, interfaceC9036zI0, c3417cq, interfaceC1367Nd1, interfaceC1367Nd13, c2663Zp1);
                f2 = 1.0f;
                c1589Ph.a();
                OV0.c(g2, c3155bn, d.d(c9113zb1, 1.0f), M03.E(), !z6, C1589Ph.c().o, to, 384, 0);
            } else {
                c3417cq = c3417cq2;
                z = z5;
                f = f4;
                obj = "This phone's wallpaper screen would not open from here. Use your phone's own Settings to change the wallpaper.";
                c9113zb1 = c9113zb12;
                obj2 = "Removed. Maya is no longer your wallpaper.";
                obj3 = "Removed. Maya is no longer your wallpaper. To pick a new one, use your phone's own Settings.";
                obj4 = "This phone did not let Maya take her wallpaper off. Choose any other wallpaper and hers goes.";
                obj5 = "This phone did not let Maya take her wallpaper off, and its wallpaper screen would not open from here. Change the wallpaper in your phone's own Settings.";
                str = str2;
                f2 = 1.0f;
                num = null;
                to2 = to;
                c1872Rz22 = c1872Rz23;
                z2 = z4;
            }
            to2.r(false);
            to2.b0(-1880241773);
            String str3 = str;
            if (str3 != null) {
                to2.b0(-1880241083);
                if (z) {
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                }
                to2.r(false);
                to2.b0(-2032684368);
                switch (str3.hashCode()) {
                    case -298653554:
                        if (str3.equals(obj4)) {
                            num2 = Integer.valueOf(R.string.settings_core_wallpaper_line_refused);
                            break;
                        }
                        num2 = num;
                        break;
                    case 455137839:
                        if (str3.equals("Maya is no longer your wallpaper.")) {
                            num2 = Integer.valueOf(R.string.settings_core_wallpaper_line_gone_since);
                            break;
                        }
                        num2 = num;
                        break;
                    case 651354453:
                        if (str3.equals(obj3)) {
                            num2 = Integer.valueOf(R.string.settings_core_wallpaper_line_removed_no_picker);
                            break;
                        }
                        num2 = num;
                        break;
                    case 806460461:
                        if (str3.equals(obj5)) {
                            num2 = Integer.valueOf(R.string.settings_core_wallpaper_line_refused_no_picker);
                            break;
                        }
                        num2 = num;
                        break;
                    case 1489975933:
                        if (str3.equals(obj2)) {
                            num2 = Integer.valueOf(R.string.settings_core_wallpaper_line_removed);
                            break;
                        }
                        num2 = num;
                        break;
                    case 1839767575:
                        if (str3.equals(obj)) {
                            num2 = Integer.valueOf(R.string.settings_core_wallpaper_line_no_picker);
                            break;
                        }
                        num2 = num;
                        break;
                    case 1870170280:
                        if (str3.equals("Maya is not your wallpaper right now, so there is nothing to remove.")) {
                            num2 = Integer.valueOf(R.string.settings_core_wallpaper_line_nothing);
                            break;
                        }
                        num2 = num;
                        break;
                    default:
                        num2 = num;
                        break;
                }
                if (num2 != null) {
                    str3 = p13.g(num2.intValue(), to2);
                }
                to2.r(false);
                AbstractC5106jZ2.a(str3, null, c1872Rz22.d ? EnumC2685Zv.O : EnumC2685Zv.N, to, 0, 2);
            }
            to2.r(false);
            to2.b0(-1880235072);
            if (z2) {
                z3 = false;
                OV0.c(IB0.h(c9113zb1, f, to2, R.string.settings_core_wallpaper_picker, to2), c3417cq, d.d(c9113zb1, f2), M03.c0(), false, 0L, to, 384, 48);
            } else {
                z3 = false;
            }
            to2.r(z3);
            to2.r(true);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C8993z71(i, 24);
        }
    }

    public static final Path.Direction c(int i) {
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return Path.Direction.CCW;
        }
        if (C == 1) {
            return Path.Direction.CW;
        }
        throw new RuntimeException();
    }

    public static RS2 d(String str, boolean z) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isISOControl(charAt) || charAt == 8232 || charAt == 8233) {
                return C3705dz1.N;
            }
        }
        String l = AbstractC1815Rl1.l(" {2,}", AbstractC1564Pa2.s0(str).toString(), " ");
        if (l.length() < 2) {
            return C3705dz1.Q;
        }
        if (l.length() > 20) {
            return C3705dz1.P;
        }
        AbstractC8932ys2 a = AbstractC9182zs2.a(l, z);
        if (a instanceof C8432ws2) {
            return new C3956ez1(((C8432ws2) a).a);
        }
        if (a.equals(C8682xs2.a)) {
            return C3705dz1.O;
        }
        throw new RuntimeException();
    }
}
