package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: gh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4384gh extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2663Zp1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4384gh(int i, C2663Zp1 c2663Zp1) {
        super(3);
        this.O = i;
        this.P = c2663Zp1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String f;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(this.P.h() > 1 ? R.string.settings_safety_applock_back : R.string.settings_safety_common_cancel, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String h = p13.h(R.string.settings_voice_awareness_export, new Object[]{String.valueOf(this.P.h())}, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    C2663Zp1 c2663Zp1 = this.P;
                    if (c2663Zp1.h() > 0) {
                        to3.b0(-1448837308);
                        f = p13.f(R.plurals.settings_safety_ffeat_gallery_scan, c2663Zp1.h(), new Object[]{String.valueOf(c2663Zp1.h())}, to3);
                        to3.r(false);
                    } else {
                        f = AT0.f(to3, -1448833337, R.string.settings_safety_ffeat_gallery_all_checked, to3, false);
                    }
                    AbstractC2020Tk2.b(f, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    int h2 = this.P.h();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < h2) {
                        C2553Yo c2553Yo = C7363sb1.Y;
                        C9113zb1 c9113zb1 = C9113zb1.b;
                        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to4, 48);
                        int i3 = to4.P;
                        InterfaceC3431ct1 n = to4.n();
                        InterfaceC0216Cb1 h3 = CP0.h(to4, c9113zb1);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo0 = JO.b;
                        if (!(to4.a instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to4.f0();
                        if (to4.O) {
                            to4.m(c0995Jo0);
                        } else {
                            to4.o0();
                        }
                        YQ2.c(to4, JO.f, b);
                        YQ2.c(to4, JO.e, n);
                        C6060nO c6060nO = JO.g;
                        if (to4.O || !TX2.b(to4.Q(), Integer.valueOf(i3))) {
                            AbstractC4244g8.n(i3, to4, i3, c6060nO);
                        }
                        YQ2.c(to4, JO.d, h3);
                        AbstractC5833mT2.n(((ZK) O32.a.get(i2)).a, null, to4, i);
                        AbstractC8216w03.a(to4, d.p(c9113zb1, 4));
                        AbstractC2020Tk2.b(AbstractC4716i03.h(i2, to4, i2 == 0 ? 1 : i), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to4, 0, 1572864, 65530);
                        to4.r(true);
                        i2++;
                        h2 = h2;
                        i = i;
                    }
                }
                return C0589Fq2.a;
        }
    }
}
