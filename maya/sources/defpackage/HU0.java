package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class HU0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HU0(InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, C5129jf1 c5129jf1, String str) {
        super(4);
        this.O = 4;
        this.R = c5129jf1;
        this.P = interfaceC7329sT;
        this.Q = str;
        this.S = c5218k10;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.O) {
            case 0:
                ((Number) obj4).intValue();
                AbstractC7074rR2.i(new GU0((InterfaceC7329sT) this.P, (String) this.Q, (C5129jf1) this.R, (C5218k10) this.S, 3), (TO) obj3, 0);
                return C0589Fq2.a;
            case 1:
                ((Number) obj4).intValue();
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.P;
                String str = (String) this.Q;
                C5129jf1 c5129jf1 = (C5129jf1) this.R;
                C5218k10 c5218k10 = (C5218k10) this.S;
                OR2.a(new GU0(interfaceC7329sT, str, c5129jf1, c5218k10, 4), new GU0(interfaceC7329sT, str, c5129jf1, c5218k10, 5), new GU0(interfaceC7329sT, str, c5129jf1, c5218k10, 6), new GU0(interfaceC7329sT, str, c5129jf1, c5218k10, 7), new GU0(interfaceC7329sT, str, c5129jf1, c5218k10, 8), new GU0(interfaceC7329sT, str, c5129jf1, c5218k10, 9), new C6585pU0(interfaceC7329sT, str, c5129jf1, c5218k10, 1), new C6585pU0(interfaceC7329sT, str, c5129jf1, c5218k10, 2), new GU0(c5129jf1, interfaceC7329sT, str, c5218k10, 10), (TO) obj3, 0);
                return C0589Fq2.a;
            case 2:
                ((Number) obj4).intValue();
                AbstractC7074rR2.j(new KU0((InterfaceC7329sT) this.P, (String) this.Q, (C5129jf1) this.R, (C5218k10) this.S, 3), (TO) obj3, 0);
                return C0589Fq2.a;
            case 3:
                ((Number) obj4).intValue();
                InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.P;
                String str2 = (String) this.Q;
                C5129jf1 c5129jf12 = (C5129jf1) this.R;
                C5218k10 c5218k102 = (C5218k10) this.S;
                AbstractC7074rR2.f(new KU0(interfaceC7329sT2, str2, c5129jf12, c5218k102, 4), new KU0(interfaceC7329sT2, str2, c5129jf12, c5218k102, 5), (TO) obj3, 0);
                return C0589Fq2.a;
            case 4:
                TO to = (TO) obj3;
                ((Number) obj4).intValue();
                InterfaceC1367Nd1 d = AbstractC6571pQ2.d(MayaForegroundService.D6, to);
                InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(MayaForegroundService.G5, to);
                C5129jf1 c5129jf13 = (C5129jf1) this.R;
                InterfaceC7329sT interfaceC7329sT3 = (InterfaceC7329sT) this.P;
                String str3 = (String) this.Q;
                C5218k10 c5218k103 = (C5218k10) this.S;
                PU2.a(false, new KU0(c5129jf13, interfaceC7329sT3, str3, c5218k103, 9), to, 0, 1);
                AbstractC6519pD2.g((C6769qD2) d.getValue(), ((EnumC5732m41) d2.getValue()) == EnumC5732m41.P || ((EnumC5732m41) d2.getValue()) == EnumC5732m41.Q, new KU0(c5129jf13, interfaceC7329sT3, str3, c5218k103, 10), (Map) AbstractC6571pQ2.d(C0066Aq.g.v((Context) to.l(AndroidCompositionLocals_androidKt.b)).c, to).getValue(), to, 4104);
                return C0589Fq2.a;
            default:
                int intValue = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 112) == 0) {
                    intValue2 |= to2.e(intValue) ? 32 : 16;
                }
                if ((intValue2 & 721) == 144 && to2.F()) {
                    to2.V();
                } else {
                    J92 j92 = (J92) this.P;
                    FS fs = (FS) ((List) j92.getValue()).get(intValue);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(d.d(c9113zb1, 1.0f), false, null, null, new C4224g3(fs, (InterfaceC1367Nd1) this.Q, (InterfaceC1367Nd1) this.R, 10), 7), 20, 10);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, n);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, a);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    to2.b0(-1009301380);
                    String str4 = fs.b;
                    if (AbstractC2396Xa2.p(str4)) {
                        str4 = p13.g(R.string.shell_chat_untitled, to2);
                    }
                    to2.r(false);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str4, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I, to2, 0, 3072, 57338);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, 2));
                    List list = fs.c;
                    int size = list.size();
                    ((OC) this.S).getClass();
                    String f = p13.f(R.plurals.shell_chat_convo_meta, size, new Object[]{OC.g(fs.a), String.valueOf(list.size())}, to2);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(f, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                    to2.r(true);
                    if (intValue < ((List) j92.getValue()).size() - 1) {
                        c1589Ph.a();
                        MJ2.a(0.0f, 0, 3, C1589Ph.c().j, to2, null);
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HU0(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(4);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }
}
