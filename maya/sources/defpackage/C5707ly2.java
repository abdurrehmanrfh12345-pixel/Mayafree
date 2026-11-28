package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;
import java.util.Set;

/* renamed from: ly2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5707ly2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ C6207ny2 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5707ly2(String str, long j, C2089Uc c2089Uc, InterfaceC1367Nd1 interfaceC1367Nd1, C6207ny2 c6207ny2, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.O = str;
        this.P = j;
        this.Q = c2089Uc;
        this.R = interfaceC1367Nd1;
        this.S = c6207ny2;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String h;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
            EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) interfaceC1367Nd1.getValue();
            C6207ny2 c6207ny2 = this.S;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
            boolean z = false;
            HS2.f(enumC0392Dt1, new C3721e22(c6207ny2, interfaceC1367Nd1, interfaceC1367Nd12, 9), to, 0);
            C9113zb1 c9113zb1 = C9113zb1.b;
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
            to.b0(1195986528);
            List list = AbstractC2688Zv2.a;
            for (C3702dy2 c3702dy2 : AbstractC0600Ft1.b((EnumC0392Dt1) interfaceC1367Nd1.getValue()) ? AbstractC2688Zv2.b : AbstractC2688Zv2.c) {
                boolean b = TX2.b(c3702dy2.a, this.O);
                String str = (String) interfaceC1367Nd12.getValue();
                String str2 = c3702dy2.a;
                boolean b2 = TX2.b(str, str2);
                boolean contains = ((Set) this.U.getValue()).contains(str2);
                C6614pb1 c6614pb1 = new C6614pb1(c3702dy2, c6207ny2, interfaceC1367Nd12, interfaceC1367Nd1, 19);
                to.b0(1196014044);
                Object obj4 = this.Q;
                boolean g = to.g(obj4) | to.g(c3702dy2);
                Object Q = to.Q();
                if (g || Q == OO.a) {
                    Q = new C5241k62((C2089Uc) obj4, c3702dy2, interfaceC1367Nd1, 13);
                    to.l0(Q);
                }
                to.r(z);
                C9113zb1 c9113zb12 = c9113zb1;
                HS2.h(c3702dy2, b, b2, this.P, contains, c6614pb1, (InterfaceC0439Ef0) Q, to, 0);
                AbstractC8216w03.a(to, d.f(c9113zb12, X51.b));
                c9113zb1 = c9113zb12;
                z = false;
            }
            to.r(z);
            if (AbstractC5457ky2.a[((EnumC0392Dt1) AbstractC4244g8.r(c9113zb1, X51.a, to, interfaceC1367Nd1)).ordinal()] == 1) {
                h = AT0.m(to, 1196021560, R.string.settings_core_voicepick_venom_note, to, false);
            } else {
                to.b0(1196024350);
                List list2 = AbstractC0600Ft1.a;
                h = p13.h(R.string.settings_core_voicepick_applies_next, new Object[]{AbstractC0600Ft1.a((EnumC0392Dt1) interfaceC1367Nd1.getValue()).b}, to);
                to.r(false);
            }
            AbstractC5106jZ2.a(h, null, null, to, 0, 6);
        }
        return C0589Fq2.a;
    }
}
