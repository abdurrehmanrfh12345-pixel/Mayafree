package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class TS0 {
    public static final C4061fP a = AbstractC8466x03.c(C7294sK0.Z);

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0162, code lost:
    
        if (r6 == null) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f  */
    /* JADX WARN: Type inference failed for: r8v0, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(XS0 xs0, C3299cM1 c3299cM1, String str, String str2, C8584xU0 c8584xU0, TO to, int i) {
        C3299cM1 c3299cM12;
        boolean g;
        Object Q;
        boolean z;
        List h;
        boolean z2;
        String str3;
        C2022Tl0 c2022Tl0;
        String str4;
        boolean z3;
        int i2;
        int i3;
        C5276kF1 v;
        String j;
        to.d0(-249113558);
        if (c3299cM1 != null) {
            if (TX2.b(c3299cM1.a, xs0.b)) {
                c3299cM12 = c3299cM1;
                String str5 = xs0.b;
                to.b0(1188295563);
                g = to.g(str5);
                Q = to.Q();
                if (!g || Q == OO.a) {
                    Q = AbstractC6217o03.g(null, C7562tO2.d0);
                    to.l0(Q);
                }
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
                to.r(false);
                ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                String str6 = xs0.b;
                AbstractC6793qJ2.e(to, abstractC8122vd2, str6);
                AbstractC6793qJ2.f(str6, Boolean.valueOf(c3299cM12 == null), new C9076zS0(c3299cM12, c8584xU0, interfaceC1367Nd1, null), to);
                RL1 g2 = c3299cM12 == null ? c3299cM12.g(str2) : null;
                if (c3299cM12 != null) {
                    String str7 = c3299cM12.e;
                    if (str7.length() > 0 && TX2.b(c3299cM12.j(str2), str7)) {
                        z = true;
                        h = c3299cM12 != null ? c3299cM12.h(str2) : null;
                        if (h == null) {
                            h = H30.N;
                        }
                        z2 = h.size() > 1;
                        String str8 = xs0.a;
                        String f = YS2.f(str8, to);
                        to.b0(1188323891);
                        String g3 = AbstractC2396Xa2.p(str) ? p13.g(R.string.toolsui_pmatch_you, to) : str;
                        to.r(false);
                        C2022Tl0 c2022Tl02 = new C2022Tl0(g3, AbstractC2396Xa2.p(str2) ? null : str2, C0651Gg0.u, (c3299cM12 != null || (j = c3299cM12.j(str2)) == null) ? null : f(str8, j), g(str8, c3299cM12 != null ? c3299cM12.j(str2) : null, z, to));
                        if (z2) {
                            to.b0(1188334457);
                            String R = SK.R(h, " · ", null, null, ZR0.T, 30);
                            String str9 = ((RL1) SK.K(h)).a;
                            List list = C0651Gg0.H;
                            int size = list.size();
                            c2022Tl0 = new C2022Tl0(R, null, ((ZK) list.get(size <= 0 ? 0 : Math.floorMod(str9.hashCode(), size))).a, null, p13.h(R.string.toolsui_plobby_live_group, new Object[]{YS2.f(str8, to), String.valueOf(h.size() + 1)}, to));
                            to.r(false);
                        } else {
                            to.b0(1188345783);
                            if (g2 != null && (str3 = g2.b) != null) {
                                if (AbstractC2396Xa2.p(str3)) {
                                    str3 = null;
                                }
                            }
                            str3 = g2 != null ? g2.a : "?";
                            String str10 = str3;
                            String str11 = g2 != null ? g2.a : null;
                            String str12 = g2 != null ? g2.a : null;
                            if (str12 == null) {
                                str12 = "";
                            }
                            List list2 = C0651Gg0.H;
                            int size2 = list2.size();
                            C2022Tl0 c2022Tl03 = new C2022Tl0(str10, str11, ((ZK) list2.get(size2 <= 0 ? 0 : Math.floorMod(str12.hashCode(), size2))).a, (g2 == null || (str4 = g2.c) == null) ? null : f(str8, str4), g(str8, g2 != null ? g2.c : null, false, to));
                            to.r(false);
                            c2022Tl0 = c2022Tl03;
                        }
                        Integer num = (Integer) interfaceC1367Nd1.getValue();
                        String num2 = num != null ? num.toString() : null;
                        if (c3299cM12 != null) {
                            i2 = 1188357899;
                            i3 = R.string.toolsui_gz_vs_starting;
                            z3 = false;
                        } else {
                            z3 = false;
                            i2 = 1188359595;
                            i3 = R.string.toolsui_pmatch_opening;
                        }
                        String f2 = AT0.f(to, i2, i3, to, z3);
                        to.b0(1188361733);
                        String g4 = c3299cM12 == null ? p13.g(R.string.toolsui_pmatch_play_now, to) : null;
                        to.r(z3);
                        AbstractC9082zT2.a(f, c2022Tl02, c2022Tl0, num2, null, f2, g4, c3299cM12 == null ? c8584xU0 : null, to, 0);
                        v = to.v();
                        if (v != null) {
                            v.d = new C0946Jc(xs0, c3299cM1, str, str2, c8584xU0, i, 12);
                            return;
                        }
                        return;
                    }
                }
                z = false;
                if (c3299cM12 != null) {
                }
                if (h == null) {
                }
                if (h.size() > 1) {
                }
                String str82 = xs0.a;
                String f3 = YS2.f(str82, to);
                to.b0(1188323891);
                if (AbstractC2396Xa2.p(str)) {
                }
                to.r(false);
                C2022Tl0 c2022Tl022 = new C2022Tl0(g3, AbstractC2396Xa2.p(str2) ? null : str2, C0651Gg0.u, (c3299cM12 != null || (j = c3299cM12.j(str2)) == null) ? null : f(str82, j), g(str82, c3299cM12 != null ? c3299cM12.j(str2) : null, z, to));
                if (z2) {
                }
                Integer num3 = (Integer) interfaceC1367Nd1.getValue();
                if (num3 != null) {
                }
                if (c3299cM12 != null) {
                }
                String f22 = AT0.f(to, i2, i3, to, z3);
                to.b0(1188361733);
                if (c3299cM12 == null) {
                }
                to.r(z3);
                AbstractC9082zT2.a(f3, c2022Tl022, c2022Tl0, num2, null, f22, g4, c3299cM12 == null ? c8584xU0 : null, to, 0);
                v = to.v();
                if (v != null) {
                }
            }
        }
        c3299cM12 = null;
        String str52 = xs0.b;
        to.b0(1188295563);
        g = to.g(str52);
        Q = to.Q();
        if (!g) {
        }
        Q = AbstractC6217o03.g(null, C7562tO2.d0);
        to.l0(Q);
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
        to.r(false);
        ?? abstractC8122vd22 = new AbstractC8122vd2(2, null);
        String str62 = xs0.b;
        AbstractC6793qJ2.e(to, abstractC8122vd22, str62);
        AbstractC6793qJ2.f(str62, Boolean.valueOf(c3299cM12 == null), new C9076zS0(c3299cM12, c8584xU0, interfaceC1367Nd12, null), to);
        if (c3299cM12 == null) {
        }
        if (c3299cM12 != null) {
        }
        z = false;
        if (c3299cM12 != null) {
        }
        if (h == null) {
        }
        if (h.size() > 1) {
        }
        String str822 = xs0.a;
        String f32 = YS2.f(str822, to);
        to.b0(1188323891);
        if (AbstractC2396Xa2.p(str)) {
        }
        to.r(false);
        C2022Tl0 c2022Tl0222 = new C2022Tl0(g3, AbstractC2396Xa2.p(str2) ? null : str2, C0651Gg0.u, (c3299cM12 != null || (j = c3299cM12.j(str2)) == null) ? null : f(str822, j), g(str822, c3299cM12 != null ? c3299cM12.j(str2) : null, z, to));
        if (z2) {
        }
        Integer num32 = (Integer) interfaceC1367Nd12.getValue();
        if (num32 != null) {
        }
        if (c3299cM12 != null) {
        }
        String f222 = AT0.f(to, i2, i3, to, z3);
        to.b0(1188361733);
        if (c3299cM12 == null) {
        }
        to.r(z3);
        AbstractC9082zT2.a(f32, c2022Tl0222, c2022Tl0, num2, null, f222, g4, c3299cM12 == null ? c8584xU0 : null, to, 0);
        v = to.v();
        if (v != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x047c, code lost:
    
        if ((r5 - r1.b) >= 45000) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x047f, code lost:
    
        r25 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x048d, code lost:
    
        r14 = new defpackage.HS0(r7, r33, r31, 0);
        r35.b0(1493591608);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x049f, code lost:
    
        if (r1.e == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04a1, code lost:
    
        r28 = defpackage.p13.g(com.getmaya.android.R.string.toolsui_pmatch_paused, r35);
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x04af, code lost:
    
        r35.r(r9);
        defpackage.AbstractC0151Bl0.e(r27, r18, r7, r3, r4, null, r11, r10, r19, r20, r25, r14, r28, r23, r35, 0, 3072, 32);
        r13 = r35;
        r13.r(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x04ac, code lost:
    
        r9 = false;
        r28 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x048b, code lost:
    
        if ((r14 instanceof defpackage.ZS0 ? true : r14 instanceof defpackage.US0) != false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0251, code lost:
    
        if (r1.f(r0) != false) goto L104;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:199:0x054f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03c6 A[EDGE_INSN: B:167:0x03c6->B:137:0x03c6 BREAK  A[LOOP:0: B:130:0x039a->B:134:0x03be], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0367  */
    /* JADX WARN: Type inference failed for: r5v8, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, C8584xU0 c8584xU0, IU0 iu0, GU0 gu0, TO to, int i) {
        int i2;
        String str2;
        int i3;
        int i4;
        String f;
        TO to2;
        Integer num;
        int i5;
        String str3;
        Integer valueOf;
        int i6;
        String f2;
        String h;
        boolean z;
        String str4;
        int codePointAt;
        Map map;
        to.d0(1136254613);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c8584xU0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(iu0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(gu0) ? 2048 : 1024;
        }
        int i7 = i2;
        if ((i7 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C0204By1 k = YS2.k(to);
            C0767Hj0.V.o(6, to);
            YS2.b(k, to, 8);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(k.c, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(k.o, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(k.i, to);
            InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(k.e, to);
            to.b0(1493397652);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj0) {
                Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            Object k2 = AbstractC2628Zg2.k(1493399327, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
            to.r(false);
            boolean contains = C3204bz1.b.contains(str);
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            List m = (str.equals("ludo") || str.equals("snakes")) ? TK.m(2, 4) : Collections.singletonList(2);
            to.b0(1493409394);
            boolean z2 = true;
            boolean z3 = (i7 & 14) == 4;
            Object Q3 = to.Q();
            if (z3 || Q3 == c0767Hj0) {
                Q3 = AbstractC5717m03.i(2);
                to.l0(Q3);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) Q3;
            to.r(false);
            AbstractC6793qJ2.e(to, new CS0(k, contains, str, context, c2663Zp1, interfaceC1367Nd1, null), str);
            AbstractC6793qJ2.e(to, new DS0(k, interfaceC1367Nd12, null), str);
            AbstractC6793qJ2.b(str, new FS0(k, 0), to);
            AbstractC2825aT0 abstractC2825aT0 = (AbstractC2825aT0) d2.getValue();
            to.b0(1493466713);
            if (abstractC2825aT0 instanceof XS0) {
                XS0 xs0 = (XS0) abstractC2825aT0;
                C3299cM1 c3299cM1 = (C3299cM1) d3.getValue();
                C5756mA1 c5756mA1 = ((C0308Cy1) d4.getValue()).a;
                String str5 = c5756mA1 != null ? c5756mA1.b : null;
                if (str5 == null) {
                    str5 = "";
                }
                C5756mA1 c5756mA12 = ((C0308Cy1) d4.getValue()).a;
                String str6 = c5756mA12 != null ? c5756mA12.a : null;
                a(xs0, c3299cM1, str5, str6 == null ? "" : str6, c8584xU0, to, ((i7 << 9) & 57344) | 64);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new BS0(str, c8584xU0, iu0, gu0, i, 1);
                    return;
                }
                return;
            }
            to.r(false);
            C5756mA1 c5756mA13 = ((C0308Cy1) d4.getValue()).a;
            String str7 = c5756mA13 != null ? c5756mA13.b : null;
            String str8 = str7 == null ? "" : str7;
            String h2 = p13.h(R.string.toolsui_gz_mm_title, new Object[]{YS2.f(str, to), c2663Zp1.h() > 2 ? AbstractC4244g8.j("2-", c2663Zp1.h()) : "2"}, to);
            AS as = (AS) interfaceC7329sT;
            String str9 = str8;
            C5802mM o = AbstractC1416Np2.o(-438617105, to, new JS0(m, d, k, c2663Zp1, as, context, str, interfaceC1367Nd1));
            C3299cM1 c3299cM12 = (C3299cM1) d3.getValue();
            if (c3299cM12 != null) {
                C5756mA1 c5756mA14 = ((C0308Cy1) d4.getValue()).a;
                String str10 = c5756mA14 != null ? c5756mA14.a : null;
                if (str10 == null) {
                    str10 = "";
                }
            }
            c3299cM12 = null;
            String g = p13.g(R.string.toolsui_gz_back, to);
            String g2 = p13.g(R.string.toolsui_pmatch_retry, to);
            String g3 = p13.g(R.string.toolsui_pmatch_with_maya, to);
            if (!contains) {
                to.b0(1493525675);
                c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, p13.g(R.string.toolsui_pmatch_fail_game, to), null, false, false, false, to, 16);
                to2 = to;
                to2.r(false);
            } else if (c3299cM12 != null) {
                to.b0(1493532413);
                c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, p13.g(R.string.toolsui_pmatch_fail_in_room, to), null, false, false, true, to, 0);
                to2 = to;
                to2.r(false);
            } else {
                if (abstractC2825aT0 instanceof YS0) {
                    YS0 ys0 = (YS0) abstractC2825aT0;
                    if (TX2.b(ys0.a, str)) {
                        to.b0(-944920869);
                        Long valueOf2 = Long.valueOf(SystemClock.elapsedRealtime());
                        long j = ys0.b;
                        InterfaceC1367Nd1 j2 = AbstractC6217o03.j(valueOf2, Long.valueOf(j), new AbstractC8122vd2(2, null), to, 512);
                        long f3 = BU2.f((((Number) j2.getValue()).longValue() - j) / 1000, 0L);
                        Integer num2 = ys0.d;
                        if (num2 == null) {
                            C0624Fz1 c0624Fz1 = (C0624Fz1) interfaceC1367Nd12.getValue();
                            num2 = c0624Fz1 != null ? c0624Fz1.a : null;
                        }
                        String str11 = ys0.a;
                        Integer num3 = ys0.c;
                        if (num3 != null) {
                            num = num3;
                        } else if (ys0.f > 2) {
                            C0624Fz1 c0624Fz12 = (C0624Fz1) interfaceC1367Nd12.getValue();
                            if (c0624Fz12 != null) {
                                map = c0624Fz12.d;
                                num = map == null ? (Integer) map.get(str11) : null;
                            }
                            map = null;
                            if (map == null) {
                            }
                        } else {
                            C0624Fz1 c0624Fz13 = (C0624Fz1) interfaceC1367Nd12.getValue();
                            if (c0624Fz13 != null) {
                                map = c0624Fz13.c;
                                if (map == null) {
                                }
                            }
                            map = null;
                            if (map == null) {
                            }
                        }
                        boolean z4 = abstractC2825aT0 instanceof YS0;
                        YS0 ys02 = z4 ? ys0 : null;
                        if (ys02 != null && (i5 = ys02.f) > 2) {
                            Integer num4 = ys02.c;
                            str3 = "?";
                            if (num4 != null) {
                                if (num4.intValue() < 2) {
                                    num4 = null;
                                }
                                if (num4 != null) {
                                    int intValue = num4.intValue();
                                    if (intValue <= i5) {
                                        i5 = intValue;
                                    }
                                    valueOf = Integer.valueOf(i5);
                                    i6 = 0;
                                    while (true) {
                                        if (i6 < str9.length()) {
                                            break;
                                        }
                                        str4 = str9;
                                        codePointAt = str4.codePointAt(i6);
                                        if (Character.isLetterOrDigit(codePointAt)) {
                                            str3 = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                                            break;
                                        } else {
                                            i6 += Character.charCount(codePointAt);
                                            str9 = str4;
                                        }
                                    }
                                    if (valueOf == null) {
                                        to.b0(1493566810);
                                        f2 = p13.h(R.string.toolsui_plobby_mm_gathered, new Object[]{valueOf.toString()}, to);
                                        to.r(false);
                                    } else {
                                        f2 = AT0.f(to, 1493569794, R.string.toolsui_gz_mm_searching, to, false);
                                    }
                                    String str12 = f2;
                                    long max = Math.max(f3, 0L);
                                    long j3 = 60;
                                    String str13 = (max / j3) + ":" + AbstractC1564Pa2.U(String.valueOf(max % j3), 2, '0');
                                    GS0 gs0 = new GS0(k, gu0, 0);
                                    to.b0(1493575123);
                                    if (num2 != null) {
                                        z = false;
                                        h = null;
                                    } else {
                                        h = p13.h(R.string.toolsui_gz_online, new Object[]{String.valueOf(num2.intValue())}, to);
                                        z = false;
                                    }
                                    to.r(z);
                                    String num5 = num2 == null ? num2.toString() : null;
                                    String num6 = num == null ? num.toString() : null;
                                    String h3 = p13.h(R.string.toolsui_gz_mm_searching_stat, new Object[]{YS2.f(str11, to)}, to);
                                    long longValue = ((Number) j2.getValue()).longValue();
                                    if (!z4) {
                                    }
                                }
                            }
                        } else {
                            str3 = "?";
                        }
                        valueOf = null;
                        i6 = 0;
                        while (true) {
                            if (i6 < str9.length()) {
                            }
                            i6 += Character.charCount(codePointAt);
                            str9 = str4;
                        }
                        if (valueOf == null) {
                        }
                        String str122 = f2;
                        long max2 = Math.max(f3, 0L);
                        long j32 = 60;
                        String str132 = (max2 / j32) + ":" + AbstractC1564Pa2.U(String.valueOf(max2 % j32), 2, '0');
                        GS0 gs02 = new GS0(k, gu0, 0);
                        to.b0(1493575123);
                        if (num2 != null) {
                        }
                        to.r(z);
                        if (num2 == null) {
                        }
                        if (num == null) {
                        }
                        String h32 = p13.h(R.string.toolsui_gz_mm_searching_stat, new Object[]{YS2.f(str11, to)}, to);
                        long longValue2 = ((Number) j2.getValue()).longValue();
                        if (!z4) {
                        }
                    }
                }
                if ((abstractC2825aT0 instanceof WS0) || ((abstractC2825aT0 instanceof VS0) && !((Boolean) interfaceC1367Nd1.getValue()).booleanValue())) {
                    to.b0(1493598203);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= str9.length()) {
                            str2 = "?";
                            break;
                        }
                        int codePointAt2 = str9.codePointAt(i8);
                        if (Character.isLetterOrDigit(codePointAt2)) {
                            str2 = new String(Character.toChars(codePointAt2)).toUpperCase(Locale.ROOT);
                            break;
                        }
                        i8 += Character.charCount(codePointAt2);
                    }
                    String g4 = p13.g(R.string.toolsui_pmatch_joining, to);
                    GS0 gs03 = new GS0(k, gu0, 1);
                    C0624Fz1 c0624Fz14 = (C0624Fz1) interfaceC1367Nd12.getValue();
                    Integer num7 = c0624Fz14 != null ? c0624Fz14.a : null;
                    to.b0(1493606195);
                    String h4 = num7 == null ? null : p13.h(R.string.toolsui_gz_online, new Object[]{String.valueOf(num7.intValue())}, to);
                    to.r(false);
                    AbstractC0151Bl0.e(h2, str2, g4, null, gs03, null, h4, null, null, null, false, null, null, o, to, 3072, 3072, 8096);
                    to.r(false);
                } else if (abstractC2825aT0 instanceof ZS0) {
                    to.b0(1493610745);
                    c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, p13.g(R.string.toolsui_pmatch_timeout, to), p13.g(R.string.toolsui_pmatch_timeout_sub, to), true, true, false, to, 16);
                    to2 = to;
                    to2.r(false);
                } else if (abstractC2825aT0 instanceof US0) {
                    to.b0(1493617091);
                    US0 us0 = (US0) abstractC2825aT0;
                    to.b0(1029475801);
                    switch (AbstractC8195vw.C(us0.b)) {
                        case 0:
                            i3 = -2005797470;
                            i4 = R.string.toolsui_pmatch_fail_unsupported;
                            f = AT0.f(to, i3, i4, to, false);
                            String str14 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str14, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        case 1:
                            f = AT0.f(to, -2005794949, R.string.toolsui_pmatch_fail_game, to, false);
                            String str142 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str142, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        case 2:
                            f = AT0.f(to, -2005792546, R.string.toolsui_pmatch_fail_in_room, to, false);
                            String str1422 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str1422, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        case 3:
                            i3 = -2005790053;
                            i4 = R.string.toolsui_play_err_offline;
                            f = AT0.f(to, i3, i4, to, false);
                            String str14222 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str14222, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        case 4:
                            i3 = -2005787584;
                            i4 = R.string.toolsui_pmatch_fail_no_answer;
                            f = AT0.f(to, i3, i4, to, false);
                            String str142222 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str142222, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        case 5:
                            i3 = -2005785026;
                            i4 = R.string.toolsui_pmatch_fail_dropped;
                            f = AT0.f(to, i3, i4, to, false);
                            String str1422222 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str1422222, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        case 6:
                            i3 = -2005782376;
                            i4 = R.string.toolsui_play_err_rate;
                            f = AT0.f(to, i3, i4, to, false);
                            String str14222222 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str14222222, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        case 7:
                            i3 = -2005780069;
                            i4 = R.string.toolsui_play_err_licence;
                            f = AT0.f(to, i3, i4, to, false);
                            String str142222222 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str142222222, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        case 8:
                            to.b0(-2005777642);
                            String str15 = us0.c;
                            f = p13.h(R.string.toolsui_pmatch_fail_other, new Object[]{AbstractC2396Xa2.p(str15) ? "?" : str15}, to);
                            to.r(false);
                            String str1422222222 = f;
                            to.r(false);
                            c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, str1422222222, null, true, true, false, to, 16);
                            to2 = to;
                            to2.r(false);
                            break;
                        default:
                            throw AbstractC5894mj.e(-2006286326, to, false);
                    }
                } else {
                    to.b0(1493622087);
                    c(h2, o, g2, c8584xU0, g3, g, gu0, as, interfaceC1367Nd1, k, str, c2663Zp1, interfaceC1367Nd12, iu0, p13.g(R.string.toolsui_pmatch_stopped, to), null, true, true, false, to, 16);
                    to.r(false);
                }
            }
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new BS0(str, c8584xU0, iu0, gu0, i, 0);
        }
    }

    public static final void c(String str, C5802mM c5802mM, String str2, C8584xU0 c8584xU0, String str3, String str4, GU0 gu0, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, String str5, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, IU0 iu0, String str6, String str7, boolean z, boolean z2, boolean z3, TO to, int i) {
        to.b0(616340188);
        AbstractC0151Bl0.a(null, C7363sb1.a0, AbstractC1416Np2.o(-1780448736, to, new LS0(str, c5802mM, str6, str7, (i & 16) != 0 ? false : z3, str2, c8584xU0, z, str3, z2, str4, gu0, as, interfaceC1367Nd1, c0204By1, str5, c2663Zp1, interfaceC1367Nd12, iu0)), to, 432, 1);
        to.r(false);
    }

    public static final void d(String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(870370170);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) to.l(a);
            if (interfaceC0543Ff0 == null) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C1706Qk0(str, interfaceC0216Cb1, i, 4);
                    return;
                }
                return;
            }
            String g = p13.g(R.string.toolsui_pmatch_online_random, to);
            to.b0(1162718822);
            boolean g2 = ((i3 & 14) == 4) | to.g(interfaceC0543Ff0);
            Object Q = to.Q();
            if (g2 || Q == OO.a) {
                Q = new C2642Zk0(1, str, interfaceC0543Ff0);
                to.l0(Q);
            }
            to.r(false);
            AbstractC5833mT2.r(g, (InterfaceC0439Ef0) Q, interfaceC0216Cb1, M03.O(), AbstractC2018Tk0.r, false, to, ((i3 << 3) & 896) | 24576, 32);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C1706Qk0(str, interfaceC0216Cb1, i, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [H30] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public static final void e(C3299cM1 c3299cM1, C0204By1 c0204By1, TO to, int i) {
        EnumC3550dM1 enumC3550dM1;
        ?? r3;
        Object obj;
        TO to2 = to;
        int i2 = i;
        to2.d0(1243495117);
        if (!c3299cM1.c()) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new RS0(c3299cM1, c0204By1, i2, 0);
                return;
            }
            return;
        }
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(c0204By1.e, to2);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to2);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to2.b0(627749854);
        String str = c3299cM1.a;
        boolean g = to2.g(str);
        Object Q2 = to.Q();
        if (g || Q2 == c0767Hj0) {
            Q2 = new C7486t52();
            to2.l0(Q2);
        }
        C7486t52 c7486t52 = (C7486t52) Q2;
        to2.r(false);
        to2.b0(627753461);
        boolean g2 = to2.g(str);
        Object Q3 = to.Q();
        if (g2 || Q3 == c0767Hj0) {
            Q3 = new C7486t52();
            to2.l0(Q3);
        }
        C7486t52 c7486t522 = (C7486t52) Q3;
        to2.r(false);
        to2.b0(627756422);
        EnumC3550dM1 enumC3550dM12 = EnumC3550dM1.P;
        EnumC3550dM1 enumC3550dM13 = c3299cM1.h;
        if (enumC3550dM13 == enumC3550dM12 || enumC3550dM13 == (enumC3550dM1 = EnumC3550dM1.S)) {
            YS2.c(p13.g(R.string.toolsui_pmatch_random_note, to2), false, to2, 0, 2);
            to2.r(false);
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new RS0(c3299cM1, c0204By1, i2, 1);
                return;
            }
            return;
        }
        to2.r(false);
        C5756mA1 c5756mA1 = ((C0308Cy1) d.getValue()).a;
        String str2 = c5756mA1 != null ? c5756mA1.a : null;
        if (str2 == null) {
            str2 = "";
        }
        C0308Cy1 c0308Cy1 = (C0308Cy1) d.getValue();
        if (!c3299cM1.c() || enumC3550dM13 == enumC3550dM12 || enumC3550dM13 == enumC3550dM1) {
            r3 = H30.N;
        } else {
            ArrayList h = c3299cM1.h(str2);
            r3 = new ArrayList();
            Iterator it = h.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                RL1 rl1 = (RL1) next;
                if (!AbstractC2396Xa2.p(rl1.a)) {
                    String str3 = rl1.a;
                    if (!TX2.b(str3, str2) && !c0308Cy1.d(str3) && !c0308Cy1.c(str3)) {
                        List<C5879mf0> list = c0308Cy1.c;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            for (C5879mf0 c5879mf0 : list) {
                                if (!TX2.b(c5879mf0.a, str3) || !c5879mf0.c) {
                                }
                            }
                        }
                        r3.add(next);
                    }
                }
            }
        }
        Collection collection = r3;
        ArrayList h2 = c3299cM1.h(str2);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = h2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            RL1 rl12 = (RL1) next2;
            if (!collection.isEmpty()) {
                Iterator it3 = collection.iterator();
                while (it3.hasNext()) {
                    if (TX2.b(((RL1) it3.next()).a, rl12.a)) {
                        break;
                    }
                }
            }
            if (c7486t52.containsKey(rl12.a)) {
                arrayList.add(next2);
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            RL1 rl13 = (RL1) it4.next();
            Iterator it5 = collection.iterator();
            while (true) {
                if (it5.hasNext()) {
                    obj = it5.next();
                    if (TX2.b(((RL1) obj).a, rl13.a)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(1233258524, to2, new C7217s1(rl13, (AbstractC4701hx1) c7486t52.get(rl13.a), c7486t522, (RL1) obj, (AS) interfaceC7329sT, c7486t52, c0204By1)), to, 14155782, 62);
            i2 = i2;
            to2 = to2;
            interfaceC7329sT = interfaceC7329sT;
            c7486t52 = c7486t52;
        }
        int i3 = i2;
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new RS0(c3299cM1, c0204By1, i3, 2);
        }
    }

    public static final ZK f(String str, String str2) {
        if (!TX2.b(str, "chess")) {
            return null;
        }
        String obj = AbstractC1564Pa2.s0(str2).toString();
        Integer num = TX2.b(obj, "0") ? 0 : TX2.b(obj, "1") ? 1 : null;
        if (num == null) {
            return null;
        }
        return num.intValue() == 0 ? new ZK(C0651Gg0.m) : new ZK(C0651Gg0.a);
    }

    public static final String g(String str, String str2, boolean z, TO to) {
        int i;
        int i2;
        to.b0(263421085);
        to.b0(-2011910565);
        String str3 = null;
        if (TX2.b(str, "chess") && str2 != null) {
            String obj = AbstractC1564Pa2.s0(str2).toString();
            Integer num = TX2.b(obj, "0") ? 0 : TX2.b(obj, "1") ? 1 : null;
            if (num == null) {
                to.b0(2055371516);
                to.r(false);
            } else {
                if (num.intValue() == 0) {
                    i = -2011905903;
                    i2 = R.string.toolsui_gz_colour_white;
                } else {
                    i = -2011903823;
                    i2 = R.string.toolsui_gz_colour_black;
                }
                str3 = AT0.f(to, i, i2, to, false);
            }
        }
        to.r(false);
        if (str3 != null && z) {
            to.b0(-2011900043);
            str3 = p13.h(R.string.toolsui_gz_vs_first, new Object[]{str3}, to);
            to.r(false);
        } else if (str3 != null) {
            to.b0(-2011897561);
            to.r(false);
        } else if (z) {
            str3 = AT0.f(to, -2011896751, R.string.toolsui_gz_vs_you_first, to, false);
        } else {
            to.b0(2055773213);
            to.r(false);
            str3 = "";
        }
        to.r(false);
        return str3;
    }
}
