package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class I02 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ B02 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I02(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, AS as, B02 b02, InterfaceC1367Nd1 interfaceC1367Nd17) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = as;
        this.Q = b02;
        this.X = interfaceC1367Nd17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x038a  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v6 */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        String f;
        long j;
        C9113zb1 c9113zb1;
        ?? r3;
        ?? r8;
        int i;
        String str;
        Object obj4;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                    int i2 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb12);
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
                    YQ2.c(to, JO.f, b);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.R;
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.S;
                    if (booleanValue) {
                        f = AT0.m(to, -1049087269, R.string.settings_safety_common_loading, to, false);
                    } else if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                        to.b0(1838127829);
                        f = (String) interfaceC1367Nd14.getValue();
                        if (f == null) {
                            f = p13.g(R.string.settings_safety_skills_store_failed, to);
                        }
                        to.r(false);
                    } else {
                        to.b0(-1049080735);
                        f = p13.f(R.plurals.settings_safety_skills_available, ((List) interfaceC1367Nd12.getValue()).size(), new Object[]{String.valueOf(((List) interfaceC1367Nd12.getValue()).size())}, to);
                        to.r(false);
                    }
                    if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                        C1589Ph.a.a();
                        j = C1589Ph.c().o;
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().q;
                    }
                    long j2 = j;
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(f, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65528);
                    List list = (List) interfaceC1367Nd12.getValue();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        InterfaceC1367Nd1 interfaceC1367Nd15 = this.U;
                        if (hasNext) {
                            Object next = it.next();
                            TB tb = (TB) next;
                            List list2 = (List) interfaceC1367Nd15.getValue();
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    if (AbstractC2396Xa2.o(((C6965r02) it2.next()).a, tb.a)) {
                                        break;
                                    }
                                }
                            }
                            arrayList.add(next);
                        } else {
                            to.b0(-1049062005);
                            boolean z = !arrayList.isEmpty();
                            InterfaceC7329sT interfaceC7329sT = this.W;
                            InterfaceC1367Nd1 interfaceC1367Nd16 = this.V;
                            B02 b02 = this.Q;
                            if (z && ((String) interfaceC1367Nd16.getValue()) == null) {
                                r3 = 0;
                                LZ2.a(p13.g(R.string.settings_safety_skills_install_all, to), new C6468p1((AS) interfaceC7329sT, arrayList, b02, this.X, interfaceC1367Nd16, interfaceC1367Nd15), to, 0);
                                c9113zb1 = c9113zb12;
                                AbstractC8216w03.a(to, d.p(c9113zb1, 6));
                            } else {
                                c9113zb1 = c9113zb12;
                                r3 = 0;
                            }
                            to.r(r3);
                            LZ2.a(p13.g(R.string.settings_safety_skills_refresh, to), new C4316gQ((AS) interfaceC7329sT, interfaceC1367Nd1, interfaceC1367Nd14, b02, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd15), to, r3);
                            if (!((Boolean) AT0.c(to, true, 418078136, interfaceC1367Nd1)).booleanValue() && !((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                                InterfaceC1367Nd1 interfaceC1367Nd17 = this.S;
                                if (((String) interfaceC1367Nd17.getValue()) != null) {
                                    i = 6;
                                    r8 = r3;
                                    AbstractC5106jZ2.a((String) AbstractC4244g8.r(c9113zb1, 6, to, interfaceC1367Nd17), null, EnumC2685Zv.N, to, 384, 2);
                                    to.r(r8);
                                    str = (String) this.X.getValue();
                                    to.b0(418084677);
                                    if (str != null) {
                                        AbstractC8216w03.a(to, d.f(c9113zb1, i));
                                        AbstractC5106jZ2.a(str, null, EnumC2685Zv.P, to, 384, 2);
                                    }
                                    to.r(r8);
                                    for (TB tb2 : (List) interfaceC1367Nd12.getValue()) {
                                        AbstractC5106jZ2.g(null, to, r8);
                                        InterfaceC1367Nd1 interfaceC1367Nd18 = this.U;
                                        Iterator it3 = ((List) interfaceC1367Nd18.getValue()).iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                obj4 = it3.next();
                                                if (AbstractC2396Xa2.o(((C6965r02) obj4).a, tb2.a)) {
                                                }
                                            } else {
                                                obj4 = null;
                                            }
                                        }
                                        C6965r02 c6965r02 = (C6965r02) obj4;
                                        InterfaceC1367Nd1 interfaceC1367Nd19 = interfaceC1367Nd16;
                                        LZ2.d(tb2, TX2.b((String) interfaceC1367Nd16.getValue(), tb2.a) ? EnumC7360sa2.Q : c6965r02 == null ? EnumC7360sa2.N : (!TX2.b(c6965r02.d, "store") || TX2.b(c6965r02.e, tb2.d)) ? EnumC7360sa2.O : EnumC7360sa2.P, new C6468p1(tb2, (AS) interfaceC7329sT, interfaceC1367Nd19, this.Q, this.X, interfaceC1367Nd18), to, r8);
                                        interfaceC1367Nd16 = interfaceC1367Nd19;
                                    }
                                }
                            }
                            r8 = r3;
                            i = 6;
                            to.r(r8);
                            str = (String) this.X.getValue();
                            to.b0(418084677);
                            if (str != null) {
                            }
                            to.r(r8);
                            while (r1.hasNext()) {
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C1854Rv0 a = AX2.a();
                    String g = p13.g(R.string.settings_safety_skills_installed_title, to2);
                    InterfaceC1367Nd1 interfaceC1367Nd110 = this.P;
                    String h2 = p13.h(R.string.settings_safety_skills_installed_subtitle, new Object[]{String.valueOf(((List) interfaceC1367Nd110.getValue()).size()), "25"}, to2);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC5106jZ2.k(a, g, null, h2, C1589Ph.c().l, null, false, "skills.installed", AbstractC1416Np2.o(1908711018, to2, new C3726e4(22, interfaceC1367Nd110, this.Q)), to2, 113246208, 100);
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    AbstractC8216w03.a(to2, d.f(c9113zb13, 14));
                    C1854Rv0 i3 = M03.i();
                    String g2 = p13.g(R.string.settings_safety_skills_store_title, to2);
                    c1589Ph.a();
                    AbstractC5106jZ2.k(i3, g2, null, "github.com/HunterisLive-1/mobile-maya-skills", C1589Ph.c().k, null, false, "skills.store", AbstractC1416Np2.o(-936451295, to2, new I02(this.R, this.S, this.T, this.U, this.P, this.V, (AS) this.W, this.Q, this.X)), to2, 113246208, 100);
                    AbstractC8216w03.a(to2, d.f(c9113zb13, 24));
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I02(InterfaceC1367Nd1 interfaceC1367Nd1, B02 b02, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, AS as, InterfaceC1367Nd1 interfaceC1367Nd17) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = b02;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = as;
        this.X = interfaceC1367Nd17;
    }
}
