package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class PA extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PA(int i, C7996v80 c7996v80, Context context, C2663Zp1 c2663Zp1, Context context2) {
        super(3);
        this.O = 2;
        this.Q = i;
        this.P = c7996v80;
        this.R = context;
        this.T = c2663Zp1;
        this.S = context2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        int i = 5;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = this.S;
        Object obj5 = this.T;
        Object obj6 = this.P;
        int i2 = this.Q;
        Object obj7 = this.R;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5833mT2.h((String) obj6, null, false, true, AbstractC0547Fg0.t, null, to, 27648, 38);
                    ZA za = (ZA) obj5;
                    AbstractC5833mT2.h(SY2.f(za.f, i2, (String) obj7, to), null, false, false, null, za.f.e(i2) ? new ZK(C0651Gg0.q) : null, to, 0, 30);
                    J92 j92 = (J92) obj4;
                    if (((C6254oA) j92.getValue()).c != null && ((C6254oA) j92.getValue()).d == za.g.size()) {
                        AbstractC5833mT2.h(p13.h(R.string.toolsui_carrom_suggest_shown, new Object[]{"Maya"}, to), null, false, false, null, new ZK(C0651Gg0.A), to, 0, 30);
                    }
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5833mT2.h((String) obj6, null, false, true, AbstractC0547Fg0.t, null, to2, 27648, 38);
                    C6758qB c6758qB = (C6758qB) obj5;
                    String str2 = (String) obj7;
                    AbstractC5833mT2.h(SY2.f(c6758qB, i2, str2, to2), null, false, false, null, c6758qB.e(i2) ? new ZK(C0651Gg0.q) : null, to2, 0, 30);
                    if (((C0830Hz) ((J92) obj4).getValue()).g != null) {
                        AbstractC5833mT2.h(p13.h(R.string.toolsui_carrom_suggest_shown, new Object[]{str2}, to2), null, false, false, null, new ZK(C0651Gg0.A), to2, 0, 30);
                    }
                }
                return c0589Fq2;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    String g = p13.g(R.string.settings_safety_ffeat_watch_intro, to3);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to3, 0, 0, 65530);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC8216w03.a(to3, d.f(c9113zb1, 10));
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    c1589Ph.a();
                    AbstractC6028nG.c(new E0((Context) obj7, 20), d.d(c9113zb1, 1.0f), false, AbstractC6304oM1.b(14), AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to3, 14), null, null, null, null, ZM.b, to3, 805306416, 484);
                    AbstractC5106jZ2.g(null, to3, 0);
                    C7996v80 c7996v80 = (C7996v80) obj6;
                    if (i2 >= 0) {
                        String string = c7996v80.a.getString("watch_lens", "back");
                        if (string == null) {
                            string = "back";
                        }
                        str = string;
                    } else {
                        str = "back";
                    }
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(8), C7363sb1.a0, to3, 6);
                    int i3 = to3.P;
                    InterfaceC3431ct1 n = to3.n();
                    InterfaceC0216Cb1 h = CP0.h(to3, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to3.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo0);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, JO.f, a);
                    YQ2.c(to3, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to3, i3, c6060nO);
                    }
                    YQ2.c(to3, JO.d, h);
                    C2663Zp1 c2663Zp1 = (C2663Zp1) obj5;
                    AbstractC5106jZ2.f(p13.g(R.string.settings_safety_ffeat_watch_back, to3), p13.g(R.string.settings_safety_ffeat_watch_back_sub, to3), str.equals("back"), new K70(c7996v80, c2663Zp1, 5), null, false, null, null, false, null, "face_lock.watchman", to3, 0, 6, 1008);
                    AbstractC5106jZ2.f(p13.g(R.string.settings_safety_ffeat_watch_front, to3), p13.g(R.string.settings_safety_ffeat_watch_front_sub, to3), str.equals("front"), new K70(c7996v80, c2663Zp1, 6), null, false, null, null, false, null, "face_lock.watchman", to3, 0, 6, 1008);
                    to3.r(true);
                    AbstractC5106jZ2.g(null, to3, 0);
                    to3.b0(775141398);
                    Object Q = to3.Q();
                    if (Q == OO.a) {
                        Q = Boolean.valueOf(C3063bQ.e.t((Context) obj4).b("telegram") != null);
                        to3.l0(Q);
                    }
                    boolean booleanValue = ((Boolean) Q).booleanValue();
                    to3.r(false);
                    AbstractC5106jZ2.l(p13.g(R.string.settings_safety_ffeat_watch_tg, to3), i2 >= 0 && c7996v80.a.getBoolean("watch_telegram", true), new N70(c7996v80, c2663Zp1, 4), p13.g(booleanValue ? R.string.settings_safety_ffeat_watch_tg_sub : R.string.settings_safety_ffeat_watch_tg_link, to3), null, booleanValue, "face_lock.watch_telegram", to3, 1769472, 16);
                    AbstractC5106jZ2.g(null, to3, 0);
                    AbstractC5106jZ2.l(p13.g(R.string.settings_safety_ffeat_watch_known, to3), i2 >= 0 && c7996v80.a.getBoolean("watch_known", false), new N70(c7996v80, c2663Zp1, i), p13.g(R.string.settings_safety_ffeat_watch_known_sub, to3), null, false, "face_lock.watch_known", to3, 1572864, 48);
                    AbstractC5106jZ2.g(null, to3, 0);
                    AbstractC5106jZ2.l(p13.g(R.string.settings_safety_ffeat_watch_stranger_say, to3), i2 >= 0 && c7996v80.a.getBoolean("watch_say_stranger", true), new N70(c7996v80, c2663Zp1, 6), p13.g(R.string.settings_safety_ffeat_watch_stranger_say_sub, to3), null, false, "face_lock.watch_stranger", to3, 1572864, 48);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PA(String str, Object obj, int i, String str2, InterfaceC1367Nd1 interfaceC1367Nd1, int i2) {
        super(3);
        this.O = i2;
        this.P = str;
        this.T = obj;
        this.Q = i;
        this.R = str2;
        this.S = interfaceC1367Nd1;
    }
}
