package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: vX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8097vX1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ IW1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8097vX1(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1) {
        super(3);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = iw1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.b(p13.g(R.string.settings_core_personal_music_play_with, to), null, to, 0, 2);
                    C2525Yh g = AbstractC3385ci.g(8);
                    C2525Yh g2 = AbstractC3385ci.g(4);
                    AS as = (AS) this.P;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                    IW1 iw1 = this.S;
                    AbstractC6617pc0.a(null, g, g2, 0, 0, null, AbstractC1416Np2.o(2025978399, to, new N4(8, as, interfaceC1367Nd12, iw1)), to, 1573296, 57);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC5106jZ2.b(AT0.g(c9113zb1, 14, to, R.string.settings_core_personal_music_song, to), null, to, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.R;
                    AbstractC6028nG.i((String) interfaceC1367Nd13.getValue(), new F3(18, as, interfaceC1367Nd13, iw1), d.d(c9113zb1, 1.0f), false, false, null, null, TN.d, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 12583296, 12582912, 0, 1965944);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    IW1.g.getClass();
                    for (DT dt : IW1.S0) {
                        AbstractC8611xb.b(AbstractC1416Np2.o(1455623086, to2, new RM1(dt, 10)), new C1461Ob(dt, (AS) this.P, this.Q, this.R, this.S, 21), null, null, null, false, null, null, null, to2, 6, 508);
                    }
                }
                return C0589Fq2.a;
            default:
                C8238w60 c8238w60 = (C8238w60) obj;
                TO to3 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to3.g(c8238w60) ? 4 : 2;
                }
                int i = intValue;
                if ((i & 91) == 18 && to3.F()) {
                    to3.V();
                } else {
                    UU1 uu1 = IW1.g;
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.Q;
                    String str = (String) interfaceC1367Nd14.getValue();
                    uu1.getClass();
                    String c = UU1.c(str);
                    C2895ak2 o = AbstractC5106jZ2.o(to3);
                    InterfaceC0216Cb1 b = c8238w60.b(d.d(C9113zb1.b, 1.0f));
                    RU1 ru1 = RU1.j0;
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.R;
                    AbstractC6028nG.i(c, ru1, b, false, true, null, null, null, null, AbstractC1416Np2.o(-684692791, to3, new Z62(interfaceC1367Nd15, 0)), null, null, null, false, null, null, null, false, 0, 0, null, o, to3, 805330992, 0, 0, 2096616);
                    boolean booleanValue = ((Boolean) interfaceC1367Nd15.getValue()).booleanValue();
                    to3.b0(1651945849);
                    Object Q = to3.Q();
                    if (Q == OO.a) {
                        interfaceC1367Nd1 = interfaceC1367Nd15;
                        Q = new C6348oX1(interfaceC1367Nd1, 18);
                        to3.l0(Q);
                    } else {
                        interfaceC1367Nd1 = interfaceC1367Nd15;
                    }
                    to3.r(false);
                    c8238w60.a(booleanValue, (InterfaceC0439Ef0) Q, null, null, false, null, 0L, 0.0f, 0.0f, null, AbstractC1416Np2.o(-20082102, to3, new C8097vX1((AS) this.P, interfaceC1367Nd14, interfaceC1367Nd1, this.S)), to3, 48, 6 | ((i << 3) & 112));
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8097vX1(InterfaceC1367Nd1 interfaceC1367Nd1, AS as, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.Q = interfaceC1367Nd1;
        this.P = as;
        this.S = iw1;
        this.R = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8097vX1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, AS as, IW1 iw1) {
        super(3);
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.P = as;
        this.S = iw1;
    }
}
