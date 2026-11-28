package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: nX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6098nX1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ IW1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6098nX1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, IW1 iw1) {
        super(3);
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.P = iw1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.a(p13.g(R.string.settings_core_optional_maps_note, to), null, EnumC2685Zv.N, to, 384, 2);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f = 10;
                    AbstractC8216w03.a(to, d.f(c9113zb1, f));
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    String str = (String) interfaceC1367Nd1.getValue();
                    to.b0(234865865);
                    Object Q = to.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                    if (Q == c0767Hj0) {
                        Q = new C5726m3(interfaceC1367Nd1, interfaceC1367Nd12, 14);
                        to.l0(Q);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q;
                    to.r(false);
                    String g = p13.g(R.string.settings_core_optional_maps_hint, to);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.S;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue();
                    to.b0(234872062);
                    Object Q2 = to.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = new A71(interfaceC1367Nd13, 26);
                        to.l0(Q2);
                    }
                    to.r(false);
                    AbstractC6357oZ2.g(str, interfaceC0543Ff0, g, booleanValue, (InterfaceC0439Ef0) Q2, to, 24624);
                    AbstractC6357oZ2.f(((Boolean) AbstractC4244g8.r(c9113zb1, f, to, interfaceC1367Nd12)).booleanValue(), false, null, new C5848mX1(0, interfaceC1367Nd1, interfaceC1367Nd12, this.P), to, 0, 6);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5106jZ2.a(p13.g(R.string.settings_core_optional_image_note, to2), null, EnumC2685Zv.N, to2, 384, 2);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    float f2 = 10;
                    AbstractC8216w03.a(to2, d.f(c9113zb12, f2));
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.Q;
                    String str2 = (String) interfaceC1367Nd14.getValue();
                    to2.b0(234957675);
                    Object Q3 = to2.Q();
                    C0767Hj0 c0767Hj02 = OO.a;
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.R;
                    if (Q3 == c0767Hj02) {
                        Q3 = new C5726m3(interfaceC1367Nd14, interfaceC1367Nd15, 18);
                        to2.l0(Q3);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) Q3;
                    to2.r(false);
                    String g2 = p13.g(R.string.settings_core_optional_poll_hint, to2);
                    InterfaceC1367Nd1 interfaceC1367Nd16 = this.S;
                    boolean booleanValue2 = ((Boolean) interfaceC1367Nd16.getValue()).booleanValue();
                    to2.b0(234963934);
                    Object Q4 = to2.Q();
                    if (Q4 == c0767Hj02) {
                        Q4 = new C6348oX1(interfaceC1367Nd16, 0);
                        to2.l0(Q4);
                    }
                    to2.r(false);
                    AbstractC6357oZ2.g(str2, interfaceC0543Ff02, g2, booleanValue2, (InterfaceC0439Ef0) Q4, to2, 24624);
                    boolean booleanValue3 = ((Boolean) AbstractC4244g8.r(c9113zb12, f2, to2, interfaceC1367Nd15)).booleanValue();
                    IW1 iw1 = this.P;
                    AbstractC6357oZ2.f(booleanValue3, false, null, new C5848mX1(1, interfaceC1367Nd14, interfaceC1367Nd15, iw1), to2, 0, 6);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, 14));
                    AbstractC4590hV2.b(iw1, to2, 8);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6098nX1(IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.P = iw1;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
    }
}
