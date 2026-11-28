package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import androidx.compose.ui.draw.a;
import com.getmaya.android.R;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class JZ2 {
    public static final void a(YT0 yt0, TO to, int i) {
        int i2;
        to.d0(-1431229650);
        if ((i & 14) == 0) {
            i2 = (to.i(yt0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C3299cM1 o = o(to);
            if (o == null) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new H4(i, 6, yt0);
                    return;
                }
                return;
            }
            C5756mA1 c5756mA1 = ((C0308Cy1) AbstractC6571pQ2.d(YS2.k(to).e, to).getValue()).a;
            String str = c5756mA1 != null ? c5756mA1.a : null;
            if (str == null) {
                str = "";
            }
            VJ0 k = k(o, str);
            String f = YS2.f(o.b, to);
            if (o.h == EnumC3550dM1.S) {
                to.b0(1154047592);
                f = l(o, k, to);
                to.r(false);
            } else {
                boolean z = k.d;
                Boolean bool = k.b;
                if (z && TX2.b(bool, Boolean.TRUE)) {
                    to.b0(1154049490);
                    f = p13.h(R.string.toolsui_plobby_bar_group_mine, new Object[]{f}, to);
                    to.r(false);
                } else if (z && TX2.b(bool, Boolean.FALSE)) {
                    to.b0(1154052752);
                    String str2 = k.c;
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = "?";
                    }
                    f = p13.h(R.string.toolsui_plobby_bar_group_theirs, new Object[]{f, str2}, to);
                    to.r(false);
                } else if (z) {
                    to.b0(1154056200);
                    f = l(o, k, to);
                    to.r(false);
                } else {
                    String str3 = k.a;
                    if (AbstractC2396Xa2.p(str3)) {
                        to.b0(1154057818);
                        to.r(false);
                    } else if (TX2.b(bool, Boolean.TRUE)) {
                        to.b0(1154058932);
                        f = p13.h(R.string.toolsui_gz_bar_mine, new Object[]{f, str3}, to);
                        to.r(false);
                    } else if (TX2.b(bool, Boolean.FALSE)) {
                        to.b0(1154061878);
                        f = p13.h(R.string.toolsui_gz_bar_theirs, new Object[]{f, str3}, to);
                        to.r(false);
                    } else {
                        to.b0(1154064470);
                        f = p13.h(R.string.toolsui_gz_live_title, new Object[]{f, str3}, to);
                        to.r(false);
                    }
                }
            }
            AbstractC5333kT2.f(f, yt0, null, to, (i2 << 3) & 112);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new H4(i, 5, yt0);
        }
    }

    public static final void b(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        String h;
        String str;
        String f;
        to.d0(2043185593);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C3299cM1 o = o(to);
            if (o == null) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new H4(i, 8, interfaceC0439Ef0);
                    return;
                }
                return;
            }
            C5756mA1 c5756mA1 = ((C0308Cy1) AbstractC6571pQ2.d(YS2.k(to).e, to).getValue()).a;
            String str2 = null;
            String str3 = c5756mA1 != null ? c5756mA1.a : null;
            if (str3 == null) {
                str3 = "";
            }
            VJ0 k = k(o, str3);
            String l = l(o, k, to);
            to.b0(-232536926);
            to.b0(-2116944385);
            if (o.h == EnumC3550dM1.S) {
                str = p13.g(R.string.toolsui_plobby_live_lobby_wait, to);
                to.r(false);
                to.r(false);
            } else {
                to.r(false);
                int i3 = o.f;
                Integer valueOf = Integer.valueOf(i3);
                if (i3 <= 0) {
                    valueOf = null;
                }
                String num = valueOf != null ? valueOf.toString() : null;
                String str4 = k.c;
                if (AbstractC2396Xa2.p(str4)) {
                    str4 = "?";
                }
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = k.b;
                if (TX2.b(bool2, bool)) {
                    to.b0(-2116936777);
                    if (num != null) {
                        to.b0(-2116936367);
                        f = p13.h(R.string.toolsui_gz_live_turn_mine, new Object[]{num}, to);
                        to.r(false);
                    } else {
                        f = AT0.f(to, -2116934483, R.string.toolsui_pmatch_turn_mine, to, false);
                    }
                    str2 = f;
                    to.r(false);
                } else if (TX2.b(bool2, Boolean.FALSE)) {
                    to.b0(-2116932251);
                    if (num != null) {
                        to.b0(-2116931848);
                        h = p13.h(R.string.toolsui_gz_live_turn_theirs, new Object[]{str4, num}, to);
                    } else {
                        to.b0(-2116929740);
                        h = p13.h(R.string.toolsui_pmatch_turn_theirs, new Object[]{str4}, to);
                    }
                    to.r(false);
                    str2 = h;
                    to.r(false);
                } else {
                    if (bool2 != null) {
                        throw AbstractC5894mj.e(-2117092932, to, false);
                    }
                    to.b0(-1200241695);
                    to.r(false);
                }
                to.r(false);
                str = str2;
            }
            C6035nH2.f(o.b, l, str == null ? "" : str, interfaceC0439Ef0, null, to, (i2 << 9) & 7168);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new H4(i, 7, interfaceC0439Ef0);
        }
    }

    public static final HG c(float f, float f2, float f3, long j) {
        return new HG(f, f2, f3, j, true);
    }

    public static final HG d(float f, float f2, float f3, long j) {
        return new HG(f, f2, f3, j, false);
    }

    public static final void e(InterfaceC2712a10 interfaceC2712a10, WW ww) {
        for (C7527tG c7527tG : (List) ww.P) {
            InterfaceC2712a10.s(interfaceC2712a10, ((C3023bG) ww.O).a, MX2.a(c7527tG.a, c7527tG.b), OX2.a(c7527tG.c, c7527tG.d), MX2.a(c7527tG.e, c7527tG.f), OX2.a(c7527tG.g, c7527tG.h), 0.0f, null, 1, 480);
        }
    }

    public static final long f(int i, int i2, int i3, float f) {
        return AbstractC5216k03.c(i, i2, i3, (int) ((f * 255.0f) + 0.5f));
    }

    public static InterfaceC0216Cb1 g(InterfaceC0216Cb1 interfaceC0216Cb1, EnumC6528pG enumC6528pG, float f) {
        return a.b(interfaceC0216Cb1, new C7027rG(enumC6528pG, f, false));
    }

    public static final boolean h(String str) {
        return str.equals("games") || str.equals("play_match/{game}") || str.equals("play_chat/{peer}") || str.equals("play_friends") || str.equals("chess") || str.equals("ludo") || str.equals("snakes") || str.equals("carrom") || str.equals("play_room");
    }

    public static final boolean i() {
        C1589Ph.a.a();
        return C1589Ph.d() == Y51.U;
    }

    public static final boolean j() {
        C1589Ph.a.a();
        return C1589Ph.c().t;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final VJ0 k(C3299cM1 c3299cM1, String str) {
        String str2;
        String str3;
        Object obj;
        String str4;
        Boolean bool;
        String str5;
        ArrayList h = c3299cM1.h(str);
        String j = c3299cM1.j(str);
        Iterator it = c3299cM1.c.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            str2 = null;
            str3 = c3299cM1.e;
            if (!hasNext) {
                obj = null;
                break;
            }
            obj = it.next();
            RL1 rl1 = (RL1) obj;
            if (TX2.b(rl1.c, str3) && !TX2.b(rl1.a, str)) {
                break;
            }
        }
        RL1 rl12 = (RL1) obj;
        RL1 rl13 = (RL1) SK.M(h);
        String str6 = "";
        if (h.size() > 1) {
            str4 = SK.R(h, ", ", null, null, YG0.T, 30);
        } else {
            if (rl13 == null || (str4 = rl13.b) == null) {
                str4 = null;
            } else if (AbstractC2396Xa2.p(str4)) {
                str4 = rl13.a;
            }
            if (str4 == null) {
                str4 = "";
            }
        }
        if (j != null && str3.length() != 0) {
            if (c3299cM1.h == EnumC3550dM1.P) {
                bool = Boolean.valueOf(str3.equals(j));
                if (rl12 != null) {
                    String str7 = rl12.b;
                    if (AbstractC2396Xa2.p(str7)) {
                        str7 = rl12.a;
                    }
                    if (str7 != null) {
                        str6 = str7;
                        return new VJ0(str4, bool, str6, h.size() > 1);
                    }
                }
                if (rl13 != null && (str5 = rl13.b) != null) {
                    if (AbstractC2396Xa2.p(str5)) {
                        str5 = rl13.a;
                    }
                    str2 = str5;
                }
                if (str2 != null) {
                    str6 = str2;
                }
                return new VJ0(str4, bool, str6, h.size() > 1);
            }
        }
        bool = null;
        if (rl12 != null) {
        }
        if (rl13 != null) {
            if (AbstractC2396Xa2.p(str5)) {
            }
            str2 = str5;
        }
        if (str2 != null) {
        }
        return new VJ0(str4, bool, str6, h.size() > 1);
    }

    public static final String l(C3299cM1 c3299cM1, VJ0 vj0, TO to) {
        String f;
        to.b0(1228234479);
        EnumC3550dM1 enumC3550dM1 = EnumC3550dM1.S;
        EnumC3550dM1 enumC3550dM12 = c3299cM1.h;
        List list = c3299cM1.c;
        String str = c3299cM1.b;
        if (enumC3550dM12 == enumC3550dM1) {
            to.b0(1534687919);
            String f2 = YS2.f(str, to);
            String valueOf = String.valueOf(list.size());
            Integer num = c3299cM1.v;
            f = p13.h(R.string.toolsui_plobby_live_lobby, new Object[]{f2, valueOf, String.valueOf(num != null ? num.intValue() : list.size())}, to);
            to.r(false);
        } else if (vj0.d) {
            to.b0(1534693555);
            f = p13.h(R.string.toolsui_plobby_live_group, new Object[]{YS2.f(str, to), String.valueOf(list.size())}, to);
            to.r(false);
        } else {
            String str2 = vj0.a;
            if (!AbstractC2396Xa2.p(str2)) {
                to.b0(1534697821);
                f = p13.h(R.string.toolsui_gz_live_title, new Object[]{YS2.f(str, to), str2}, to);
                to.r(false);
            } else {
                to.b0(1534700737);
                f = YS2.f(str, to);
                to.r(false);
            }
        }
        to.r(false);
        return f;
    }

    public static C5105jZ1 m(String str) {
        Object rk1;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            try {
                rk1 = new URI(AbstractC1564Pa2.s0(str).toString());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            URI uri = (URI) rk1;
            if (uri != null && AbstractC2396Xa2.o(uri.getScheme(), "https") && AbstractC2396Xa2.o(uri.getHost(), "sites.maya.invalid")) {
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                List d0 = AbstractC1564Pa2.d0(path, new char[]{'/'}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : d0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                String str2 = (String) SK.M(arrayList);
                if (str2 == null || AbstractC1564Pa2.f0(str2, '.')) {
                    return null;
                }
                List<String> F = SK.F(arrayList, 1);
                if (!F.isEmpty()) {
                    for (String str3 : F) {
                        if (AbstractC1564Pa2.f0(str3, '.') || AbstractC1564Pa2.y(str3, '\\')) {
                            return null;
                        }
                    }
                }
                return new C5105jZ1(str2, SK.R(F, "/", null, null, null, 62));
            }
        }
        return null;
    }

    public static final WW n(C3934eu c3934eu, EnumC6528pG enumC6528pG, boolean z, GG gg, float f, int i, int i2, boolean z2) {
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = new ArrayList();
        List list = gg.c;
        for (Object obj : list) {
            if (((HG) obj).e == z2) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || i <= 0 || i2 <= 0) {
            return null;
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float p = p(((HG) it.next()).c, c3934eu.a());
        while (it.hasNext()) {
            p = Math.max(p, p(((HG) it.next()).c, c3934eu.a()));
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        HG hg = (HG) it2.next();
        float a = c3934eu.a() * (Math.abs(hg.b) + Math.abs(hg.a));
        while (it2.hasNext()) {
            HG hg2 = (HG) it2.next();
            a = Math.max(a, c3934eu.a() * (Math.abs(hg2.b) + Math.abs(hg2.a)));
        }
        int ceil = (int) Math.ceil((p * 3.0f) + f + a);
        int i6 = ceil + 2;
        if (i6 % 2 != 0) {
            i6 = ceil + 3;
        }
        int i7 = (i6 * 2) + 4;
        int min = Math.min(i, i7);
        int min2 = Math.min(i2, i7);
        C3273cG c3273cG = AbstractC3524dG.a;
        int e = AbstractC4078fT0.e(f);
        float a2 = c3934eu.a();
        String str = enumC6528pG + "|" + z + "|" + e + "|" + min + "|" + min2 + "|" + z2 + "|" + ((int) (100 * a2));
        C3273cG c3273cG2 = AbstractC3524dG.a;
        C3023bG c3023bG = (C3023bG) c3273cG2.get(str);
        if (c3023bG != null) {
            i3 = min2;
            i4 = i6;
            i5 = min;
        } else {
            SystemClock.elapsedRealtime();
            float f2 = e;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((HG) obj2).e == z2) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it3 = arrayList2.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            float p2 = p(((HG) it3.next()).c, a2);
            while (it3.hasNext()) {
                p2 = Math.max(p2, p(((HG) it3.next()).c, a2));
            }
            Iterator it4 = arrayList2.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            HG hg3 = (HG) it4.next();
            float abs = (Math.abs(hg3.b) + Math.abs(hg3.a)) * a2;
            while (it4.hasNext()) {
                HG hg4 = (HG) it4.next();
                abs = Math.max(abs, (Math.abs(hg4.b) + Math.abs(hg4.a)) * a2);
            }
            int i8 = 0;
            if (!z2 && (p2 > 0.0f || abs > 0.0f)) {
                int ceil2 = (int) Math.ceil((p2 * 3.0f) + abs);
                int i9 = ceil2 + 2;
                i8 = i9 % 2 == 0 ? i9 : ceil2 + 3;
            }
            float f3 = z2 ? 1.0f : 0.5f;
            int i10 = i8 * 2;
            Bitmap createBitmap = Bitmap.createBitmap(AbstractC4078fT0.e((i10 + min) * f3), AbstractC4078fT0.e((i10 + min2) * f3), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(f3, f3);
            float f4 = i8;
            canvas.translate(f4, f4);
            float f5 = min;
            float f6 = min2;
            i3 = min2;
            float min3 = Math.min(f2, Math.min(f5, f6) / 2.0f);
            Path.Direction direction = Path.Direction.CW;
            if (z2) {
                Path path = new Path();
                path.addRoundRect(0.0f, 0.0f, f5, f6, min3, min3, direction);
                canvas.clipPath(path);
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                HG hg5 = (HG) it5.next();
                Iterator it6 = it5;
                float f7 = hg5.a * a2;
                float f8 = hg5.b * a2;
                int i11 = i6;
                float f9 = a2;
                float max = Math.max(0.0f, (p(hg5.c, a2) - 0.5f) / 0.57735f);
                int i12 = min;
                Paint paint = new Paint(1);
                String str2 = str;
                C3273cG c3273cG3 = c3273cG2;
                paint.setColor(AbstractC5216k03.j(hg5.d));
                if (max > 0.0f) {
                    paint.setMaskFilter(new BlurMaskFilter(max, BlurMaskFilter.Blur.NORMAL));
                }
                Path path2 = new Path();
                if (hg5.e) {
                    float abs2 = Math.abs(f8) + Math.abs(f7) + (max * 3.0f) + 4.0f;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                    float f10 = -abs2;
                    path2.addRect(f10, f10, f5 + abs2, f6 + abs2, direction);
                    path2.addRoundRect(f7, f8, f5 + f7, f6 + f8, min3, min3, direction);
                } else {
                    path2.addRoundRect(f7, f8, f5 + f7, f6 + f8, min3, min3, direction);
                }
                canvas.drawPath(path2, paint);
                str = str2;
                it5 = it6;
                a2 = f9;
                c3273cG2 = c3273cG3;
                i6 = i11;
                min = i12;
            }
            i4 = i6;
            i5 = min;
            C3273cG c3273cG4 = c3273cG2;
            c3023bG = new C3023bG(new C4109fb(createBitmap), i8, f3);
            c3273cG4.put(str, c3023bG);
            createBitmap.getWidth();
            createBitmap.getHeight();
            SystemClock.elapsedRealtime();
            c3273cG4.size();
        }
        int i13 = c3023bG.b;
        float f11 = c3023bG.c;
        int i14 = i4;
        List<C7777uG> g = KZ2.g(i, i5, i14, i13, f11);
        List<C7777uG> g2 = KZ2.g(i2, i3, i14, i13, f11);
        ArrayList arrayList3 = new ArrayList(g2.size() * g.size());
        for (C7777uG c7777uG : g2) {
            for (C7777uG c7777uG2 : g) {
                int i15 = c7777uG2.a;
                int i16 = c7777uG.a;
                int i17 = c7777uG2.b - i15;
                int i18 = c7777uG.b - i16;
                int i19 = c7777uG2.d;
                int i20 = c7777uG2.c;
                int i21 = i19 - i20;
                int i22 = c7777uG.d;
                int i23 = c7777uG.c;
                arrayList3.add(new C7527tG(i15, i16, i17, i18, i20, i23, i21, i22 - i23));
            }
        }
        return new WW(5, c3023bG, arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (r1.f(r0) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C3299cM1 o(TO to) {
        to.b0(-1200830310);
        C0204By1 k = YS2.k(to);
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(k.i, to);
        InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(k.e, to);
        C3299cM1 c3299cM1 = (C3299cM1) d.getValue();
        if (c3299cM1 != null) {
            C5756mA1 c5756mA1 = ((C0308Cy1) d2.getValue()).a;
            String str = c5756mA1 != null ? c5756mA1.a : null;
            if (str == null) {
                str = "";
            }
        }
        c3299cM1 = null;
        to.r(false);
        return c3299cM1;
    }

    public static final float p(float f, float f2) {
        return (f * f2) / 2.0f;
    }
}
