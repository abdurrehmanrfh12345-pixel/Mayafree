package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class JR0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7571tR P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ JR0(C7571tR c7571tR, int i) {
        super(2);
        this.O = i;
        this.P = c7571tR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v27 */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ?? r2;
        boolean z;
        C7571tR c7571tR;
        String h;
        String h2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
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
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h3);
                    C7571tR c7571tR2 = this.P;
                    AbstractC2020Tk2.b(c7571tR2.b(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, C1779Rc1.z(), to, 0, 3120, 55294);
                    String h4 = p13.h(R.string.toolsui_mkt_sheet_meta, new Object[]{WR0.q(c7571tR2.d, to), p13.g(WR0.o(c7571tR2.c), to), p13.g(WR0.p(c7571tR2.n), to)}, to);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC0216Cb1 e = FY2.e(d.h(C9113zb1.b, 0.0f, 380, 1), FY2.d(0, to2, 0, 1));
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to2, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, a2);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h5);
                    C7571tR c7571tR3 = this.P;
                    boolean c = c7571tR3.c();
                    String str = c7571tR3.f;
                    if (c) {
                        r2 = 0;
                        to2.b0(-1316674834);
                        to2.b0(1897188151);
                        z = true;
                        if (!AbstractC2396Xa2.p(str)) {
                            WR0.g(p13.g(R.string.toolsui_mkt_b_hook, to2), str, to2, 0);
                        }
                        to2.r(false);
                        to2.b0(1897192600);
                        c7571tR = c7571tR3;
                        for (C2806aO1 c2806aO1 : c7571tR.l) {
                            if (AbstractC2396Xa2.p(c2806aO1.a)) {
                                h = AT0.m(to2, -239674551, R.string.toolsui_mkt_b_scene, to2, false);
                            } else {
                                to2.b0(-239672044);
                                h = p13.h(R.string.toolsui_mkt_b_scene_at, new Object[]{c2806aO1.a}, to2);
                                to2.r(false);
                            }
                            String str2 = c2806aO1.c;
                            String h6 = AbstractC2396Xa2.p(str2) ? "" : p13.h(R.string.toolsui_mkt_b_on_screen, new Object[]{str2}, to2);
                            String str3 = c2806aO1.d;
                            List m = TK.m(c2806aO1.b, h6, AbstractC2396Xa2.p(str3) ? "" : p13.h(R.string.toolsui_mkt_b_voiceover, new Object[]{str3}, to2));
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : m) {
                                if (!AbstractC2396Xa2.p((String) obj3)) {
                                    arrayList.add(obj3);
                                }
                            }
                            WR0.g(h, SK.R(arrayList, "\n", null, null, null, 62), to2, 0);
                        }
                        to2.r(false);
                        to2.b0(1897213599);
                        int i3 = 0;
                        for (Object obj4 : c7571tR.k) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                TK.s();
                                throw null;
                            }
                            P02 p02 = (P02) obj4;
                            String h7 = p13.h(R.string.toolsui_mkt_b_slide, new Object[]{String.valueOf(i4)}, to2);
                            boolean p = AbstractC2396Xa2.p(p02.b);
                            String str4 = p02.a;
                            if (!p) {
                                StringBuilder i5 = AbstractC1815Rl1.i(str4, "\n");
                                i5.append(p02.b);
                                str4 = i5.toString();
                            }
                            WR0.g(h7, str4, to2, 0);
                            i3 = i4;
                        }
                        to2.r(false);
                        to2.b0(1897223328);
                        String str5 = c7571tR.g;
                        if (!AbstractC2396Xa2.p(str5)) {
                            WR0.g(p13.g(R.string.toolsui_mkt_b_caption, to2), str5, to2, 0);
                        }
                        to2.r(false);
                        to2.b0(1897227127);
                        String str6 = c7571tR.j;
                        if (!AbstractC2396Xa2.p(str6)) {
                            WR0.g(p13.g(R.string.toolsui_mkt_b_body, to2), str6, to2, 0);
                        }
                        to2.r(false);
                        to2.b0(1897230644);
                        String str7 = c7571tR.i;
                        if (!AbstractC2396Xa2.p(str7)) {
                            WR0.g(p13.g(R.string.toolsui_mkt_b_cta, to2), str7, to2, 0);
                        }
                        to2.r(false);
                        to2.b0(1897234101);
                        if (!c7571tR.h.isEmpty()) {
                            WR0.g(p13.g(R.string.toolsui_mkt_b_hashtags, to2), SK.R(c7571tR.h, " ", null, null, null, 62), to2, 0);
                        }
                        to2.r(false);
                        List list = c7571tR.t;
                        if (!list.isEmpty()) {
                            WR0.g(p13.g(R.string.toolsui_mkt_b_images, to2), p13.h(R.string.toolsui_mkt_b_images_saved, new Object[]{String.valueOf(list.size())}, to2), to2, 0);
                        }
                        to2.r(false);
                    } else {
                        to2.b0(-1317068658);
                        if (AbstractC2396Xa2.p(str)) {
                            h2 = AT0.m(to2, 1897178732, R.string.toolsui_mkt_only_idea, to2, false);
                        } else {
                            to2.b0(1897181180);
                            h2 = p13.h(R.string.toolsui_mkt_only_idea_hook, new Object[]{str}, to2);
                            to2.r(false);
                        }
                        String str8 = h2;
                        C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(str8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                        r2 = 0;
                        to2.r(false);
                        c7571tR = c7571tR3;
                        z = true;
                    }
                    to2.b0(1897249139);
                    long j = c7571tR.o;
                    if (j > 0) {
                        WR0.g(p13.g(R.string.toolsui_mkt_b_planned, to2), AbstractC3830eU.i(j, WR0.d), to2, r2);
                    }
                    to2.r(r2);
                    to2.r(z);
                }
                return C0589Fq2.a;
        }
    }
}
