package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* loaded from: classes.dex */
public final class PU0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ C5129jf1 R;
    public final /* synthetic */ C5218k10 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ IW1 V;
    public final /* synthetic */ EnumC0392Dt1 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ long b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ C4536hI0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PU0(boolean z, String str, InterfaceC7329sT interfaceC7329sT, C5129jf1 c5129jf1, C5218k10 c5218k10, boolean z2, InterfaceC0543Ff0 interfaceC0543Ff0, IW1 iw1, EnumC0392Dt1 enumC0392Dt1, C7450sx0 c7450sx0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, long j, Context context, InterfaceC1367Nd1 interfaceC1367Nd14, C4536hI0 c4536hI0) {
        super(3);
        this.O = z;
        this.P = str;
        this.Q = interfaceC7329sT;
        this.R = c5129jf1;
        this.S = c5218k10;
        this.T = z2;
        this.U = interfaceC0543Ff0;
        this.V = iw1;
        this.W = enumC0392Dt1;
        this.X = c7450sx0;
        this.Y = interfaceC1367Nd1;
        this.Z = interfaceC1367Nd12;
        this.a0 = interfaceC1367Nd13;
        this.b0 = j;
        this.c0 = context;
        this.d0 = interfaceC1367Nd14;
        this.e0 = c4536hI0;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f8  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        C6060nO c6060nO;
        C5129jf1 c5129jf1;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        InterfaceC8669xp1 interfaceC8669xp1 = (InterfaceC8669xp1) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(interfaceC8669xp1) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 l = a.l(C9113zb1.b, interfaceC8669xp1);
            QD1 qd1 = AbstractC6523pE2.a;
            InterfaceC0216Cb1 a = CP0.a(l, new C0357Dk2(interfaceC8669xp1, 5));
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            boolean z4 = to.a instanceof InterfaceC1693Qh;
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, a2);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO4);
            }
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            to.b0(595168507);
            boolean z5 = this.O;
            String str = this.P;
            InterfaceC7329sT interfaceC7329sT = this.Q;
            C5129jf1 c5129jf12 = this.R;
            C5218k10 c5218k10 = this.S;
            if (z5 || !TX2.b(str, "home")) {
                c6060nO = c6060nO2;
                c5129jf1 = c5129jf12;
            } else {
                c6060nO = c6060nO2;
                c5129jf1 = c5129jf12;
                AbstractC4839iV0.e(((Number) AbstractC6571pQ2.d(MayaForegroundService.L6, to).getValue()).longValue(), new YT0(interfaceC7329sT, str, c5129jf1, c5218k10, 23), to, 0);
            }
            to.r(false);
            to.b0(595188316);
            if (!TX2.b(str, "play_room") && !TX2.b(str, "games") && !TX2.b(str, "play_match/{game}")) {
                JZ2.a(new YT0(interfaceC7329sT, str, c5129jf1, c5218k10, 24), to, 0);
            }
            to.r(false);
            Set set = AbstractC4839iV0.a;
            C2417Xg c2417Xg = (C2417Xg) AbstractC2521Yg.a.get(str);
            EnumC7246s80 enumC7246s80 = c2417Xg != null ? c2417Xg.b : null;
            C3356ca2 c3356ca2 = AbstractC3242c80.a;
            to.b0(-292651098);
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(423716130);
            Object Q = to.Q();
            Object obj4 = OO.a;
            if (Q == obj4) {
                Q = C7996v80.b.F(context.getApplicationContext());
                to.l0(Q);
            }
            C7996v80 c7996v80 = (C7996v80) Q;
            to.r(false);
            C8246w80 c8246w80 = C8246w80.a;
            InterfaceC1367Nd1 b = AbstractC6217o03.b(C8246w80.d, to);
            to.b0(423720409);
            Object Q2 = to.Q();
            if (Q2 == obj4) {
                Q2 = new EnumC7246s80[1];
                to.l0(Q2);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, new C2741a80((EnumC7246s80[]) Q2, enumC7246s80, c7996v80, null), enumC7246s80);
            Integer valueOf = Integer.valueOf(((Number) b.getValue()).intValue());
            to.b0(423734425);
            boolean g = to.g(enumC7246s80);
            Object Q3 = to.Q();
            if (g || Q3 == obj4) {
                Q3 = new C2992b80(enumC7246s80, null);
                to.l0(Q3);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q3, valueOf);
            if (((Number) b.getValue()).intValue() >= 0 && enumC7246s80 != null) {
                c7996v80.getClass();
                StringBuilder sb = new StringBuilder("lock_");
                String str2 = enumC7246s80.N;
                sb.append(str2);
                if (c7996v80.a.getBoolean(sb.toString(), false) && !c8246w80.b(str2)) {
                    z = true;
                    to.r(false);
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i3 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(interfaceC0439Ef0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO, e);
                    YQ2.c(to, c6060nO3, n2);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO4);
                    }
                    YQ2.c(to, c6060nO5, h2);
                    C3356ca2 c3356ca22 = AbstractC3242c80.a;
                    boolean z6 = this.T;
                    AbstractC8466x03.b(new SD1[]{c3356ca22.a(Boolean.valueOf(z || z6)), TS0.a.a(this.U)}, AbstractC1416Np2.o(432968681, to, new OU0(c5129jf1, z, z6, this.V, this.W, (C7450sx0) this.X, this.Y, this.Z, interfaceC7329sT, str, c5218k10, this.a0, z5, this.b0, this.c0, this.d0, this.e0)), to, 56);
                    to.b0(-2034813480);
                    if (!z || enumC7246s80 == null || z6) {
                        z2 = true;
                    } else {
                        int ordinal = enumC7246s80.ordinal();
                        if (ordinal != 0) {
                            z3 = true;
                            if (ordinal == 1) {
                                i = R.string.shell_common_chat;
                            } else if (ordinal == 2) {
                                i = R.string.shell_common_memories;
                            } else if (ordinal == 3) {
                                i = R.string.shell_app_facelock_this_app;
                            } else {
                                if (ordinal != 4) {
                                    throw new RuntimeException();
                                }
                                i = R.string.settings_safety_applock_what_maya;
                            }
                        } else {
                            z3 = true;
                            i = R.string.shell_common_settings;
                        }
                        String g2 = p13.g(i, to);
                        to.b0(-2034805234);
                        boolean g3 = to.g(enumC7246s80);
                        Object Q4 = to.Q();
                        if (g3 || Q4 == obj4) {
                            Q4 = new C7450sx0(enumC7246s80, 8);
                            to.l0(Q4);
                        }
                        to.r(false);
                        z2 = z3;
                        AbstractC6996r80.a(g2, enumC7246s80.N, (InterfaceC0439Ef0) Q4, new KU0(interfaceC7329sT, str, c5129jf1, c5218k10, 15), null, null, null, null, to, 0, 240);
                    }
                    AbstractC8232w42.k(to, false, z2, z2);
                }
            }
            z = false;
            to.r(false);
            if (1.0f > 0.0d) {
            }
        }
        return C0589Fq2.a;
    }
}
