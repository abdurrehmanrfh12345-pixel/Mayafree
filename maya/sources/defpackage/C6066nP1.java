package defpackage;

import android.content.Context;
import androidx.compose.animation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: nP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6066nP1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC7329sT c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ InterfaceC1367Nd1 g0;
    public final /* synthetic */ InterfaceC1367Nd1 h0;
    public final /* synthetic */ InterfaceC1367Nd1 i0;
    public final /* synthetic */ InterfaceC1367Nd1 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6066nP1(boolean z, boolean z2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, AS as, InterfaceC1367Nd1 interfaceC1367Nd112, InterfaceC1367Nd1 interfaceC1367Nd113, float f, InterfaceC1367Nd1 interfaceC1367Nd114, InterfaceC1367Nd1 interfaceC1367Nd115, InterfaceC1367Nd1 interfaceC1367Nd116, InterfaceC1367Nd1 interfaceC1367Nd117) {
        super(3);
        this.O = z;
        this.P = z2;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = context;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = interfaceC1367Nd19;
        this.a0 = interfaceC1367Nd110;
        this.b0 = interfaceC1367Nd111;
        this.c0 = as;
        this.d0 = interfaceC1367Nd112;
        this.e0 = interfaceC1367Nd113;
        this.f0 = f;
        this.g0 = interfaceC1367Nd114;
        this.h0 = interfaceC1367Nd115;
        this.i0 = interfaceC1367Nd116;
        this.j0 = interfaceC1367Nd117;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        int i = intValue;
        if ((i & 91) == 18 && to.F()) {
            to.V();
        } else {
            to.b0(-1479010851);
            if (this.O) {
                to.r(false);
                boolean booleanValue = ((Boolean) this.Q.getValue()).booleanValue();
                boolean z = this.P;
                AbstractC7102rY2.i(booleanValue && z, ((Boolean) this.R.getValue()).booleanValue(), z, to, 0);
                C9113zb1 c9113zb1 = C9113zb1.b;
                float f = X51.d;
                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_safety_screenlock_unlock_title, to), null, p13.g(R.string.settings_safety_screenlock_unlock_subtitle, to), 0L, null, false, "screenlock.let", AbstractC1416Np2.o(-1538482114, to, new C9001z91(this.P, this.S, this.Q, this.R, this.T)), to, 113246208, 116);
                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                C1854Rv0 c = AbstractC7835uU1.c();
                String g = p13.g(R.string.settings_safety_screenlock_pattern_title, to);
                List list = (List) this.U.getValue();
                AbstractC5106jZ2.k(c, g, null, list.isEmpty() ? "No pattern saved" : AbstractC8195vw.f(list.size(), " dots saved"), 0L, null, false, "screenlock.pattern", AbstractC1416Np2.o(751766197, to, new C7467t1(this.V, this.U, this.W, this.S, this.X, this.Y, this.R, this.T, this.Q)), to, 113246208, 116);
                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                C1854Rv0 a = RY2.a();
                String g2 = p13.g(R.string.settings_safety_screenlock_pin_title, to);
                List list2 = AbstractC2059Tu1.a;
                String str = (String) this.Z.getValue();
                String f2 = str.length() == 0 ? "No PIN saved" : AbstractC8195vw.f(str.length(), " digits saved");
                AbstractC5106jZ2.k(a, g2, null, f2, 0L, null, false, "screenlock.pin", AbstractC1416Np2.o(47903222, to, new C6480p4(this.a0, this.X, this.Y, this.Z, this.R, this.T, this.Q, this.S)), to, 113246208, 116);
                String str2 = (String) this.X.getValue();
                to.b0(-1478718621);
                if (str2 != null) {
                    AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
                    AbstractC5106jZ2.a(str2, null, (EnumC2685Zv) this.Y.getValue(), to, 0, 2);
                }
                to.r(false);
                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                AbstractC5106jZ2.k(M03.q(), p13.g(R.string.settings_safety_screenlock_test_title, to), null, p13.g(R.string.settings_safety_screenlock_test_subtitle, to), 0L, null, false, "screenlock.test", AbstractC1416Np2.o(-655959753, to, new C5258kB(this.P, this.b0, (AS) this.c0, this.T, this.S, this.R)), to, 113246208, 116);
                String h = IB0.h(c9113zb1, f, to, R.string.settings_safety_screenlock_tuning_title, to);
                String g3 = p13.g(R.string.settings_safety_screenlock_tuning_subtitle, to);
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.d0;
                boolean booleanValue2 = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                to.b0(-1478643789);
                Object Q = to.Q();
                if (Q == OO.a) {
                    Q = new A71(interfaceC1367Nd1, 21);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC7102rY2.e(h, g3, booleanValue2, (InterfaceC0439Ef0) Q, to, 3072);
                a.b(c7797uL, ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), null, null, null, null, AbstractC1416Np2.o(-105301289, to, new C5816mP1(this.e0, this.S, this.T, this.f0, this.g0, this.h0, this.i0, this.j0)), to, (i & 14) | 1572864);
                AbstractC5106jZ2.a(IB0.h(c9113zb1, f, to, R.string.settings_safety_screenlock_storage_note, to), null, EnumC2685Zv.N, to, 384, 2);
                AbstractC8216w03.a(to, d.f(c9113zb1, X51.f));
            } else {
                AbstractC5106jZ2.a("This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.", null, EnumC2685Zv.P, to, 390, 2);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }
}
