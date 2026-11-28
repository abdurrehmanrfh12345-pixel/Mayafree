package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.layout.a;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class K8 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K8(int i, Object obj, Object obj2) {
        super(2);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    private final Object c(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 a = AbstractC6523pE2.a(d.o(c9113zb1, AbstractC8629xf1.b, 0.0f, AbstractC4467h10.b, 10).k(c9113zb1), (OD2) this.P);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a);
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
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            ((InterfaceC1063Kf0) this.Q).i(C7797uL.a, to, 6);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2) {
        C6682ps1 c6682ps1 = (C6682ps1) obj;
        long longValue = ((Number) obj2).longValue();
        ConcurrentHashMap.KeySetView keySetView = ((C1631Pr1) this.P).m;
        String str = (String) this.Q;
        keySetView.remove(str);
        C6432os1 c6432os1 = (C6432os1) c6682ps1.a.get(str);
        if (c6432os1 == null) {
            return new C1727Qp1(null, Boolean.FALSE);
        }
        if (AbstractC2628Zg2.b(c6432os1.h) || c6432os1.t) {
            return new C1727Qp1(new C4175fr1(c6432os1, false), Boolean.FALSE);
        }
        c6682ps1.b(longValue, C0892Io1.Z, str);
        return new C1727Qp1(new C4175fr1((C6432os1) c6682ps1.a.get(str), true), Boolean.TRUE);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        long j;
        int i;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    String d = AbstractC6890qi.d(R.string.m3c_dialog, to);
                    InterfaceC0216Cb1 o = d.o((InterfaceC0216Cb1) this.P, M8.a, 0.0f, M8.b, 10);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    boolean g = to.g(d);
                    Object Q = to.Q();
                    if (g || Q == OO.a) {
                        Q = new J8(d, 0);
                        to.l0(Q);
                    }
                    InterfaceC0216Cb1 k = o.k(AbstractC6832qT1.b(c9113zb1, false, (InterfaceC0543Ff0) Q));
                    I61 e = AbstractC5426kr.e(C7363sb1.O, true);
                    int i2 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, k);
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
                    YQ2.c(to, JO.f, e);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    ((InterfaceC0959Jf0) this.Q).j(to, 0);
                    to.r(true);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC0216Cb1 b = AbstractC6832qT1.b(C9113zb1.b, false, G1.s0);
                    YA1 ya1 = (YA1) this.P;
                    boolean i3 = to2.i(ya1);
                    Object Q2 = to2.Q();
                    if (i3 || Q2 == OO.a) {
                        Q2 = new C1773Rb(ya1, 1);
                        to2.l0(Q2);
                    }
                    InterfaceC0216Cb1 a = AbstractC6829qS2.a(a.e(b, (InterfaceC0543Ff0) Q2), ya1.getCanCalculatePosition() ? 1.0f : 0.0f);
                    C5802mM o2 = AbstractC1416Np2.o(606497925, to2, new C1353Na((InterfaceC1367Nd1) ((J92) this.Q), 2));
                    C1561Pa c1561Pa = C1561Pa.c;
                    int i4 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, a);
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
                    YQ2.c(to2, JO.f, c1561Pa);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to2, i4, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h2);
                    AbstractC3830eU.m(6, o2, to2, true);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C2525Yh g2 = AbstractC3385ci.g(10);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C7547tL a2 = AbstractC7047rL.a(g2, C7363sb1.a0, to3, 6);
                    int i5 = to3.P;
                    InterfaceC3431ct1 n3 = to3.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to3, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!(to3.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo03);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, JO.f, a2);
                    YQ2.c(to3, JO.e, n3);
                    C6060nO c6060nO3 = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to3, i5, c6060nO3);
                    }
                    YQ2.c(to3, JO.d, h3);
                    C8970z12 c8970z12 = (C8970z12) this.P;
                    if (c8970z12.k) {
                        to3.b0(1797087936);
                        String h4 = p13.h(R.string.toolsui_home_share_default_body, new Object[]{"admin"}, to3);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(h4, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to3, 0, 0, 65530);
                        to3.r(false);
                    } else {
                        to3.b0(1797403268);
                        String h5 = p13.h(R.string.toolsui_home_share_body, new Object[]{p13.g(R.string.toolsui_home_add_with_id, to3)}, to3);
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        AbstractC2020Tk2.b(h5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                        String g3 = p13.g(R.string.toolsui_home_box_id, to3);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to3, 0, 0, 65530);
                        UY2.b(null, AbstractC1416Np2.o(785416961, to3, new C4675hr(c8970z12, 1)), to3, 48);
                        String g4 = p13.g(R.string.toolsui_home_share_pw_note, to3);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65530);
                        RX2.c(new C4424gr((Context) this.Q, c8970z12), null, false, null, null, null, null, null, null, EM.r, to3, 805306368, 510);
                        to3.r(false);
                    }
                    to3.r(true);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to4.F()) {
                    to4.V();
                } else {
                    ((InterfaceC1063Kf0) this.P).i((c) this.Q, to4, 0);
                }
                return C0589Fq2.a;
            case 4:
                InterfaceC1153Lb2 interfaceC1153Lb2 = (InterfaceC1153Lb2) obj;
                long j2 = ((JQ) obj2).a;
                return ((I61) this.P).f(interfaceC1153Lb2, interfaceC1153Lb2.c0(C0589Fq2.a, new C5802mM(new K8(3, (C5802mM) ((InterfaceC1063Kf0) this.Q), new c(j2, interfaceC1153Lb2)), true, -1945019079)), j2);
            case 5:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    RX2.c(new C7929us((BrowserActivity) this.P, (InterfaceC1367Nd1) this.Q, 9), null, false, null, null, null, null, null, null, FM.d, to5, 805306368, 510);
                }
                return C0589Fq2.a;
            case 6:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to6.F()) {
                    to6.V();
                } else {
                    InterfaceC0216Cb1 l = androidx.compose.foundation.layout.a.l(d.a(C9113zb1.b, AbstractC1429Nt.c, AbstractC1429Nt.d), (InterfaceC8669xp1) this.P);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to6, 54);
                    int i6 = to6.P;
                    InterfaceC3431ct1 n4 = to6.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to6, l);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo04 = JO.b;
                    if (!(to6.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to6.f0();
                    if (to6.O) {
                        to6.m(c0995Jo04);
                    } else {
                        to6.o0();
                    }
                    YQ2.c(to6, JO.f, b2);
                    YQ2.c(to6, JO.e, n4);
                    C6060nO c6060nO4 = JO.g;
                    if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to6, i6, c6060nO4);
                    }
                    YQ2.c(to6, JO.d, h6);
                    ((InterfaceC1063Kf0) this.Q).i(AM1.a, to6, 6);
                    to6.r(true);
                }
                return C0589Fq2.a;
            case 7:
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                ((InterfaceC1367Nd1) this.Q).setValue(Boolean.FALSE);
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C5508lB((EnumC2999bA) obj, booleanValue, null), 3);
                return C0589Fq2.a;
            case 8:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    ((InterfaceC1063Kf0) this.P).i((InterfaceC9053zM1) this.Q, to7, 0);
                }
                return C0589Fq2.a;
            case 9:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    ((C3596dY) this.P).X.i((C1995Te1) this.Q, to8, 8);
                }
                return C0589Fq2.a;
            case 10:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to9, 0);
                    int i7 = to9.P;
                    InterfaceC3431ct1 n5 = to9.n();
                    InterfaceC0216Cb1 h7 = CP0.h(to9, c9113zb13);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                    if (!(to9.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to9.f0();
                    if (to9.O) {
                        to9.m(interfaceC0439Ef0);
                    } else {
                        to9.o0();
                    }
                    YQ2.c(to9, JO.f, a3);
                    YQ2.c(to9, JO.e, n5);
                    C6060nO c6060nO5 = JO.g;
                    if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to9, i7, c6060nO5);
                    }
                    YQ2.c(to9, JO.d, h7);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
                    String str = (String) interfaceC1367Nd1.getValue();
                    C2895ak2 o3 = AbstractC5106jZ2.o(to9);
                    InterfaceC0216Cb1 d2 = d.d(c9113zb13, 1.0f);
                    to9.b0(-2132096748);
                    boolean g5 = to9.g(interfaceC1367Nd1);
                    Object Q3 = to9.Q();
                    if (g5 || Q3 == OO.a) {
                        Q3 = new C6975r3(interfaceC1367Nd1, 25);
                        to9.l0(Q3);
                    }
                    to9.r(false);
                    AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q3, d2, false, false, null, null, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o3, to9, 384, 12582912, 0, 1966072);
                    AbstractC8216w03.a(to9, d.f(c9113zb13, 8));
                    String h8 = p13.h(R.string.settings_safety_docs_rename_ext_note, new Object[]{AbstractC1250Ma0.g((File) this.Q)}, to9);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to9, 0, 0, 65530);
                    to9.r(true);
                }
                return C0589Fq2.a;
            case 11:
                long j3 = ((C7891ui1) obj2).a;
                HR2.c((E7) this.P, (OA1) obj);
                InterfaceC5262kC interfaceC5262kC = ((G00) this.Q).g0;
                if (interfaceC5262kC != null) {
                    interfaceC5262kC.o(new C4962j00(j3));
                }
                return C0589Fq2.a;
            case 12:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    J92 j92 = (J92) this.Q;
                    C1854Rv0 r0 = LR2.c(j92) ? M03.r0() : M03.q0();
                    if (((Boolean) j92.getValue()).booleanValue()) {
                        C1589Ph.a.a();
                        j = C1589Ph.c().p;
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().q;
                    }
                    AbstractC0699Gs0.a(r0, (String) this.P, null, j, to10, 0, 4);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to11.F()) {
                    to11.V();
                } else {
                    Boolean bool = (Boolean) ((C3266cE0) this.P).f.getValue();
                    boolean booleanValue2 = bool.booleanValue();
                    to11.e0(bool);
                    boolean h9 = to11.h(booleanValue2);
                    to11.b0(-869707859);
                    if (booleanValue2) {
                        ((InterfaceC0959Jf0) this.Q).j(to11, 0);
                    } else {
                        to11.o(h9);
                    }
                    to11.r(false);
                    to11.w();
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to12.F()) {
                    to12.V();
                } else {
                    C3771eF0 c3771eF0 = (C3771eF0) this.P;
                    InterfaceC4022fF0 interfaceC4022fF0 = (InterfaceC4022fF0) c3771eF0.b.a();
                    C3521dF0 c3521dF0 = (C3521dF0) this.Q;
                    int i8 = c3521dF0.c;
                    int b3 = interfaceC4022fF0.b();
                    Object obj3 = c3521dF0.a;
                    if ((i8 >= b3 || !interfaceC4022fF0.getKey(i8).equals(obj3)) && (i8 = interfaceC4022fF0.a(obj3)) != -1) {
                        c3521dF0.c = i8;
                    }
                    boolean z = i8 != -1;
                    to12.e0(Boolean.valueOf(z));
                    boolean h10 = to12.h(z);
                    to12.b0(-869707859);
                    if (z) {
                        to12.b0(-2120139493);
                        YT1.a(interfaceC4022fF0, c3771eF0.a, i8, c3521dF0.a, to12, 0);
                        to12.r(false);
                    } else {
                        to12.o(h10);
                    }
                    to12.r(false);
                    to12.w();
                    boolean i9 = to12.i(c3521dF0);
                    Object Q4 = to12.Q();
                    if (i9 || Q4 == OO.a) {
                        Q4 = new C2893ak0(c3521dF0, 11);
                        to12.l0(Q4);
                    }
                    AbstractC6793qJ2.b(obj3, (InterfaceC0543Ff0) Q4, to12);
                }
                return C0589Fq2.a;
            case 15:
                return (J61) ((InterfaceC0959Jf0) this.Q).j(new C4524hF0((C3771eF0) this.P, (InterfaceC1153Lb2) obj), new JQ(((JQ) obj2).a));
            case 16:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to13.F()) {
                    to13.V();
                } else {
                    C3554dN1 a4 = AbstractC4100fY2.a(to13);
                    NF0 nf0 = (NF0) this.P;
                    nf0.b.setValue(a4);
                    ((InterfaceC1063Kf0) this.Q).i(nf0, to13, 0);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    RX2.c(new B80(12, (P2) ((InterfaceC0543Ff0) this.Q), (List) this.P), null, !AbstractC2396Xa2.p((CharSequence) ((InterfaceC1367Nd1) r2.get(0)).getValue()), null, null, null, null, null, null, AbstractC5306kN.a, to14, 805306368, 506);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    C9113zb1 c9113zb14 = C9113zb1.b;
                    C7547tL a5 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to15, 0);
                    int i10 = to15.P;
                    InterfaceC3431ct1 n6 = to15.n();
                    InterfaceC0216Cb1 h11 = CP0.h(to15, c9113zb14);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo05 = JO.b;
                    if (!(to15.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to15.f0();
                    if (to15.O) {
                        to15.m(c0995Jo05);
                    } else {
                        to15.o0();
                    }
                    YQ2.c(to15, JO.f, a5);
                    YQ2.c(to15, JO.e, n6);
                    C6060nO c6060nO6 = JO.g;
                    if (to15.O || !TX2.b(to15.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, to15, i10, c6060nO6);
                    }
                    YQ2.c(to15, JO.d, h11);
                    VF0 vf0 = (VF0) this.P;
                    AbstractC2020Tk2.b(vf0.c, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, C1779Rc1.z(), to15, 0, 3120, 55294);
                    String g6 = p13.g(SG0.f(vf0.k), to15);
                    to15.b0(-1772621909);
                    YF0 yf0 = (YF0) this.Q;
                    int C = AbstractC8195vw.C(yf0.b);
                    if (C == 0) {
                        i = R.string.toolsui_leads_band_high;
                    } else if (C == 1) {
                        i = R.string.toolsui_leads_band_medium;
                    } else {
                        if (C != 2) {
                            throw new RuntimeException();
                        }
                        i = R.string.toolsui_leads_band_low;
                    }
                    String str2 = p13.h(R.string.toolsui_leads_score, new Object[]{p13.g(i, to15), String.valueOf(yf0.a)}, to15) + (yf0.c.isEmpty() ? AbstractC5894mj.s(" - ", p13.g(R.string.toolsui_leads_no_signal, to15)) : ": ".concat(SK.R(yf0.c, ", ", null, null, null, 62)));
                    to15.r(false);
                    String j4 = AbstractC3830eU.j(g6, " · ", str2);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(j4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to15, 0, 0, 65530);
                    to15.r(true);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    ZF0 zf0 = (ZF0) this.P;
                    String g7 = p13.g(SG0.f(zf0), to16);
                    List list = (List) this.Q;
                    int i11 = 0;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((VF0) it.next()).k == zf0 && (i11 = i11 + 1) < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                    AbstractC2020Tk2.b(AbstractC4244g8.k(g7, i11, " "), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to16, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 20:
                AbstractC5967n03.f(1, (C2663Zp1) this.Q);
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C6311oO0(((Number) obj).intValue(), (PM0) obj2, null), 3);
                return C0589Fq2.a;
            case 21:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    MainActivity mainActivity = (MainActivity) this.Q;
                    C4536hI0 c4536hI0 = mainActivity.h0;
                    if (c4536hI0 == null) {
                        c4536hI0 = null;
                    }
                    AbstractC4839iV0.a((IW1) this.P, c4536hI0, new C7450sx0(mainActivity, 7), to17, IW1.h | 64);
                }
                return C0589Fq2.a;
            case 22:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to18.F()) {
                    to18.V();
                } else {
                    AbstractC2020Tk2.a(((C4172fq2) this.P).j, (InterfaceC0959Jf0) this.Q, to18, 0);
                }
                return C0589Fq2.a;
            case 23:
                TO to19 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to19.F()) {
                    to19.V();
                } else {
                    to19.b0(594994384);
                    String str3 = (String) this.P;
                    String g8 = TX2.b(str3, "home") ? HR2.h((EnumC0392Dt1) this.Q).e : p13.g(AbstractC4839iV0.l(str3), to19);
                    to19.r(false);
                    C6655pl2 E = C1779Rc1.E();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g8, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E, to19, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                String str4 = (String) obj;
                long longValue = ((Number) obj2).longValue();
                C1552Ox2 c1552Ox2 = ((U41) this.P).e0;
                long max = Math.max(c1552Ox2.C, c1552Ox2.D);
                boolean z2 = false;
                if (longValue > 0 && max > 0 && longValue <= max + 800 && ((C8741y7) this.Q).u0(0L, str4, false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 25:
                return new C0116Bc1((String) this.P, (String) obj, (C4868ic1) obj2, ((W7) ((C2258Vs0) this.Q).O).b("actor"));
            case 26:
                TO to20 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to20.F()) {
                    to20.V();
                } else {
                    C1995Te1 c1995Te1 = (C1995Te1) this.P;
                    ((C9059zO) c1995Te1.O).W.q((C2401Xc) this.Q, c1995Te1, to20, 72);
                }
                return C0589Fq2.a;
            case 27:
                return c(obj, obj2);
            case 28:
                return e(obj, obj2);
            default:
                return new C1727Qp1(C0589Fq2.a, Boolean.valueOf(((C6682ps1) obj).b(((Number) obj2).longValue(), (InterfaceC0543Ff0) this.Q, (String) this.P)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K8(InterfaceC1063Kf0 interfaceC1063Kf0) {
        super(2);
        this.O = 8;
        AM1 am1 = AM1.a;
        this.P = interfaceC1063Kf0;
        this.Q = am1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K8(boolean z, OD2 od2, C5802mM c5802mM) {
        super(2);
        this.O = 27;
        this.P = od2;
        this.Q = c5802mM;
    }
}
