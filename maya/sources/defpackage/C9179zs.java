package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.List;
import java.util.Set;

/* renamed from: zs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9179zs extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9179zs(Object obj, Object obj2, Object obj3, int i) {
        super(4);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        String a;
        long j;
        int i2;
        int i3;
        boolean z;
        int i4;
        C9113zb1 c9113zb1 = C9113zb1.b;
        Object obj5 = OO.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj6 = this.R;
        Object obj7 = this.Q;
        Object obj8 = this.P;
        switch (this.O) {
            case 0:
                TE0 te0 = (TE0) obj;
                int intValue = ((Number) obj2).intValue();
                TO to = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = (to.g(te0) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= to.e(intValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && to.F()) {
                    to.V();
                } else {
                    C8679xs c8679xs = (C8679xs) ((List) obj8).get(intValue);
                    to.b0(-661131818);
                    C5105jZ1 m = JZ2.m(c8679xs.b());
                    if (m == null || (a = m.a) == null) {
                        Set set = AbstractC4510hB2.a;
                        a = AbstractC4510hB2.a(c8679xs.b());
                    }
                    Set set2 = BrowserActivity.p0;
                    BrowserActivity browserActivity = (BrowserActivity) obj7;
                    if (browserActivity.v(c8679xs)) {
                        C1589Ph.a.a();
                        j = C1589Ph.c().k;
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().j;
                    }
                    float f = X51.d;
                    float f2 = X51.b;
                    HR2.b(a.o(d.d(c9113zb1, 1.0f), 0.0f, X51.a, 1), new C4224g3((Object) browserActivity, (Object) c8679xs, (InterfaceC0439Ef0) obj6, 8), null, 0L, new ZK(j), 0.0f, a.d(f, f2, 0.0f, f2, 4), AbstractC1416Np2.o(1589290409, to, new C8131vg(c8679xs, a, browserActivity, 2)), to, 14155782, 44);
                    to.r(false);
                }
                return c0589Fq2;
            case 1:
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                int intValue3 = ((Number) obj3).intValue();
                boolean booleanValue2 = ((Boolean) obj4).booleanValue();
                ((InterfaceC1367Nd1) obj7).setValue(Boolean.FALSE);
                GZ2.m(1, (C2663Zp1) obj6);
                KX2.d((InterfaceC7329sT) obj8, null, 0, new VE((Integer) obj, booleanValue, intValue3, booleanValue2, null), 3);
                return c0589Fq2;
            case 2:
                Object obj9 = (TE0) obj;
                int intValue4 = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue5 = ((Number) obj4).intValue();
                if ((intValue5 & 6) == 0) {
                    i2 = intValue5 | (to2.g(obj9) ? 4 : 2);
                } else {
                    i2 = intValue5;
                }
                if ((intValue5 & 48) == 0) {
                    i2 |= to2.e(intValue4) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && to2.F()) {
                    to2.V();
                } else {
                    C9127zf c9127zf = (C9127zf) ((List) obj8).get(intValue4);
                    to2.b0(-1834754273);
                    String str = c9127zf.b;
                    boolean contains = ((Set) obj7).contains(c9127zf.a);
                    to2.b0(1880482329);
                    Object obj10 = (InterfaceC0959Jf0) obj6;
                    boolean g = to2.g(obj10) | to2.g(c9127zf);
                    Object Q = to2.Q();
                    if (g || Q == obj5) {
                        Q = new C80(23, (L7) obj10, c9127zf);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    AbstractC5106jZ2.l(str, contains, (InterfaceC0543Ff0) Q, null, a.o(c9113zb1, 0.0f, 4, 1), false, "", to2, 1597440, 40);
                    to2.r(false);
                }
                return c0589Fq2;
            case 3:
                TE0 te02 = (TE0) obj;
                int intValue6 = ((Number) obj2).intValue();
                TO to3 = (TO) obj3;
                int intValue7 = ((Number) obj4).intValue();
                if ((intValue7 & 6) == 0) {
                    i3 = intValue7 | (to3.g(te02) ? 4 : 2);
                } else {
                    i3 = intValue7;
                }
                if ((intValue7 & 48) == 0) {
                    i3 |= to3.e(intValue6) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && to3.F()) {
                    to3.V();
                } else {
                    EnumC0587Fq0 enumC0587Fq0 = (EnumC0587Fq0) ((List) obj8).get(intValue6);
                    to3.b0(18159706);
                    z = enumC0587Fq0 == ((EnumC0587Fq0) obj7);
                    to3.b0(139133997);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) obj6;
                    boolean g2 = to3.g(interfaceC0543Ff0) | to3.g(enumC0587Fq0);
                    Object Q2 = to3.Q();
                    if (g2 || Q2 == obj5) {
                        Q2 = new C5982n41(11, interfaceC0543Ff0, enumC0587Fq0);
                        to3.l0(Q2);
                    }
                    to3.r(false);
                    AbstractC1303Mn1.g(enumC0587Fq0, z, (InterfaceC0439Ef0) Q2, to3, 0);
                    to3.r(false);
                }
                return c0589Fq2;
            default:
                TE0 te03 = (TE0) obj;
                int intValue8 = ((Number) obj2).intValue();
                TO to4 = (TO) obj3;
                int intValue9 = ((Number) obj4).intValue();
                if ((intValue9 & 6) == 0) {
                    i4 = intValue9 | (to4.g(te03) ? 4 : 2);
                } else {
                    i4 = intValue9;
                }
                if ((intValue9 & 48) == 0) {
                    i4 |= to4.e(intValue8) ? 32 : 16;
                }
                if ((i4 & 147) == 146 && to4.F()) {
                    to4.V();
                } else {
                    EnumC1719Qn1 enumC1719Qn1 = (EnumC1719Qn1) ((List) obj8).get(intValue8);
                    to4.b0(1656034455);
                    z = enumC1719Qn1 == ((EnumC1719Qn1) obj7);
                    to4.b0(1993084046);
                    InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) obj6;
                    boolean g3 = to4.g(interfaceC0543Ff02) | to4.g(enumC1719Qn1);
                    Object Q3 = to4.Q();
                    if (g3 || Q3 == obj5) {
                        Q3 = new C5982n41(13, (F3) interfaceC0543Ff02, enumC1719Qn1);
                        to4.l0(Q3);
                    }
                    to4.r(false);
                    AbstractC1303Mn1.i(enumC1719Qn1, z, (InterfaceC0439Ef0) Q3, to4, 0);
                    to4.r(false);
                }
                return c0589Fq2;
        }
    }
}
