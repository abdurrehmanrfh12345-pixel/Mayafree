package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class V4 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 5;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V4(K20 k20, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, N20 n20, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18) {
        super(3);
        this.V = k20;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.W = n20;
        this.S = interfaceC1367Nd14;
        this.T = interfaceC1367Nd15;
        this.X = interfaceC1367Nd16;
        this.Y = interfaceC1367Nd17;
        this.U = interfaceC1367Nd18;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0695, code lost:
    
        if (r5 == r5) goto L130;
     */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        boolean z;
        int i;
        String h;
        String h2;
        String f;
        Object obj4;
        C0589Fq2 c0589Fq2;
        boolean z2;
        EnumC2685Zv enumC2685Zv;
        C0767Hj0 c0767Hj0 = OO.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        Object obj5 = this.V;
        Object obj6 = this.X;
        Object obj7 = this.U;
        Object obj8 = this.Y;
        Object obj9 = this.T;
        J92 j92 = this.S;
        Object obj10 = this.R;
        Object obj11 = this.W;
        switch (this.O) {
            case 0:
                Object obj12 = null;
                C6906qm c6906qm = (C6906qm) obj;
                TO to = (TO) obj2;
                ((Number) obj3).intValue();
                to.b0(816575506);
                boolean z3 = c6906qm.i;
                if (z3) {
                    str2 = c6906qm.d;
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = p13.g(R.string.settings_core_adv_wp_live_scene, to);
                    }
                } else {
                    Iterator it = EnumC0392Dt1.V.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        str = c6906qm.b;
                        if (hasNext) {
                            Object next = it.next();
                            if (TX2.b(((EnumC0392Dt1) next).N, str)) {
                                obj12 = next;
                            }
                        }
                    }
                    EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) obj12;
                    if (enumC0392Dt1 == null || (str2 = AbstractC0600Ft1.a(enumC0392Dt1).b) == null) {
                        str2 = str;
                    }
                }
                to.r(false);
                Map map = (Map) interfaceC1367Nd12.getValue();
                String str3 = c6906qm.a;
                boolean b = TX2.b(map.get(str3), Boolean.TRUE);
                boolean b2 = TX2.b((String) interfaceC1367Nd1.getValue(), str3);
                if (b2) {
                    to.b0(-455412001);
                    InterfaceC1090Km interfaceC1090Km = (InterfaceC1090Km) ((InterfaceC1367Nd1) obj10).getValue();
                    if (interfaceC1090Km instanceof C0882Im) {
                        to.b0(816596844);
                        C0882Im c0882Im = (C0882Im) interfaceC1090Km;
                        if (c0882Im.d >= 0) {
                            to.b0(816597332);
                            str2 = p13.h(R.string.settings_core_downloading_percent, new Object[]{String.valueOf(c0882Im.d)}, to);
                            to.r(false);
                            z = false;
                        } else {
                            to.b0(816600874);
                            str2 = p13.h(R.string.settings_core_downloading_n_of_m, new Object[]{String.valueOf(c0882Im.a + 1), String.valueOf(c0882Im.b)}, to);
                            z = false;
                            to.r(false);
                        }
                        to.r(z);
                    } else {
                        z = false;
                        str2 = AT0.f(to, 816605014, R.string.settings_core_downloading, to, false);
                    }
                    to.r(z);
                } else if (b) {
                    to.b0(816607945);
                    to.r(false);
                    z = false;
                } else if (!z3 || (i = c6906qm.k) <= 0) {
                    z = false;
                    to.b0(816621031);
                    str2 = p13.h(R.string.settings_core_adv_wp_not_downloaded, new Object[]{str2}, to);
                    to.r(false);
                } else {
                    to.b0(816617281);
                    str2 = p13.h(R.string.settings_core_adv_wp_not_downloaded_size, new Object[]{str2, String.valueOf(i)}, to);
                    z = false;
                    to.r(false);
                }
                boolean b3 = TX2.b(str3, (String) obj5);
                boolean z4 = !b2;
                to.b0(816627647);
                EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) obj11;
                String g = (AbstractC7074rR2.w(c6906qm, z, enumC2336Wl2) != null || b || b2) ? "" : p13.g(R.string.settings_core_get, to);
                to.r(false);
                AbstractC7074rR2.v(c6906qm.c, str2, b3, z4, c6906qm, g, AbstractC7074rR2.w(c6906qm, false, enumC2336Wl2) == null, new U4(c6906qm, (EnumC2336Wl2) obj11, (F3) ((InterfaceC0543Ff0) obj6), b, (AS) ((InterfaceC7329sT) obj8), (InterfaceC1367Nd1) j92, this.Q, (InterfaceC1367Nd1) obj10, (Context) obj7, (InterfaceC1367Nd1) obj9), to, 32768);
                return c0589Fq22;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    to2.b0(-282135481);
                    Object Q = to2.Q();
                    if (Q == c0767Hj0) {
                        Q = new C3131bh(interfaceC1367Nd12, interfaceC1367Nd1, 1);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) Q, d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC8301wM.f, to2, 805306422, 508);
                    AbstractC5106jZ2.g(null, to2, 0);
                    EnumC4110fb0 enumC4110fb0 = (EnumC4110fb0) ((InterfaceC1367Nd1) obj10).getValue();
                    EnumC2943aw2 enumC2943aw2 = (EnumC2943aw2) ((InterfaceC1367Nd1) j92).getValue();
                    boolean booleanValue = ((Boolean) ((InterfaceC1367Nd1) obj9).getValue()).booleanValue();
                    boolean booleanValue2 = ((Boolean) ((InterfaceC1367Nd1) obj5).getValue()).booleanValue();
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj11;
                    boolean booleanValue3 = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue();
                    C2663Zp1 c2663Zp1 = (C2663Zp1) obj6;
                    int h3 = c2663Zp1.h();
                    to2.b0(-282121423);
                    Object Q2 = to2.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = new C4635hh(2, c2663Zp1);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    JT2.i(enumC4110fb0, enumC2943aw2, booleanValue, booleanValue2, booleanValue3, h3, (InterfaceC0439Ef0) Q2, new C4885ih((C6315oP0) obj8, 1), new C5386kh((Context) obj7, interfaceC1367Nd13, c2663Zp1, 1), to2, 1572864);
                }
                return c0589Fq22;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    C1854Rv0 m = M03.m();
                    String g2 = p13.g(R.string.settings_safety_backup_what_title, to3);
                    String g3 = p13.g(R.string.settings_safety_backup_what_subtitle, to3);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC5106jZ2.k(m, g2, null, g3, C1589Ph.c().k, null, false, "backup.what", AbstractC1416Np2.o(374231914, to3, new C1198Ln(interfaceC1367Nd12, interfaceC1367Nd1, (InterfaceC1367Nd1) obj10, 0)), to3, 113246208, 100);
                    float f2 = 16;
                    AbstractC8216w03.a(to3, d.f(c9113zb1, f2));
                    C1854Rv0 p0 = M03.p0();
                    String g4 = p13.g(R.string.settings_safety_backup_export_title, to3);
                    String g5 = p13.g(R.string.settings_safety_backup_export_subtitle, to3);
                    c1589Ph.a();
                    AbstractC5106jZ2.k(p0, g4, null, g5, C1589Ph.c().k, null, false, "backup.export", AbstractC1416Np2.o(1824036897, to3, new C8475x3((InterfaceC1367Nd1) j92, (C6315oP0) obj5, (AS) ((InterfaceC7329sT) obj8), (Context) obj7, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj11, 2)), to3, 113246208, 100);
                    AbstractC8216w03.a(to3, d.f(c9113zb1, f2));
                    C1854Rv0 j0 = M03.j0();
                    String g6 = p13.g(R.string.settings_safety_backup_restore_title, to3);
                    String g7 = p13.g(R.string.settings_safety_backup_restore_subtitle, to3);
                    c1589Ph.a();
                    AbstractC5106jZ2.k(j0, g6, null, g7, C1589Ph.c().k, null, false, "backup.restore", AbstractC1416Np2.o(1858860834, to3, new C3726e4(3, (InterfaceC1367Nd1) j92, (C6315oP0) obj6)), to3, 113246208, 100);
                    String str4 = (String) ((InterfaceC1367Nd1) obj11).getValue();
                    to3.b0(1252830716);
                    if (str4 != null) {
                        AbstractC8216w03.a(to3, d.f(c9113zb1, f2));
                        AbstractC5106jZ2.a(str4, null, ((Boolean) ((InterfaceC1367Nd1) obj9).getValue()).booleanValue() ? EnumC2685Zv.O : EnumC2685Zv.N, to3, 0, 2);
                    }
                    to3.r(false);
                    AbstractC8216w03.a(to3, d.f(c9113zb1, 8));
                }
                return c0589Fq22;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    to4.b0(1517123021);
                    K20 k20 = (K20) obj5;
                    if (k20 == null) {
                        h = null;
                    } else {
                        h = p13.h(R.string.settings_safety_email_server_known_with, new Object[]{AbstractC1564Pa2.h0((String) interfaceC1367Nd12.getValue(), '@', p13.g(R.string.settings_safety_email_this_address, to4)), k20.a + ":" + k20.b}, to4);
                    }
                    to4.r(false);
                    to4.b0(1517122774);
                    if (h == null) {
                        h = p13.g(R.string.settings_safety_email_server_known, to4);
                    }
                    to4.r(false);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to4, 0, 0, 65530);
                    float f3 = 12;
                    AbstractC5106jZ2.b(IB0.h(c9113zb1, f3, to4, R.string.settings_safety_email_host_label, to4), null, to4, 0, 2);
                    AbstractC6028nG.i((String) interfaceC1367Nd1.getValue(), new Q20(this.Q, (InterfaceC1367Nd1) obj10, (N20) obj11, (InterfaceC1367Nd1) j92, this.P, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj7, 2), d.d(c9113zb1, 1.0f), false, false, null, null, AbstractC1416Np2.o(-1753226601, to4, new V20(k20, 0)), null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to4), to4, 12583296, 12582912, 0, 1965944);
                    AbstractC5106jZ2.b(IB0.h(c9113zb1, f3, to4, R.string.settings_safety_email_port_label, to4), null, to4, 0, 2);
                    AbstractC6028nG.i((String) ((InterfaceC1367Nd1) obj8).getValue(), new Q20((InterfaceC1367Nd1) obj8, (InterfaceC1367Nd1) obj10, (N20) obj11, (InterfaceC1367Nd1) j92, this.P, (InterfaceC1367Nd1) obj9, (InterfaceC1367Nd1) obj6, this.Q, (InterfaceC1367Nd1) obj7, 3), d.d(c9113zb1, 1.0f), false, false, null, null, AbstractC1416Np2.o(878679872, to4, new V20(k20, 1)), null, null, null, null, null, false, null, new C6013nC0(0, null, 3, 0, 123), null, true, 0, 0, null, AbstractC5106jZ2.o(to4), to4, 12583296, 12779520, 0, 1933176);
                    AbstractC8216w03.a(to4, d.f(c9113zb1, 10));
                    AbstractC5106jZ2.a(p13.g(R.string.settings_safety_email_tls_callout, to4), null, EnumC2685Zv.N, to4, 384, 2);
                }
                return c0589Fq22;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    float f4 = 8;
                    InterfaceC0216Cb1 q = a.q(d.d(c9113zb1, 1.0f), 0.0f, 0.0f, 0.0f, f4, 7);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to5, 0);
                    int i2 = to5.P;
                    InterfaceC3431ct1 n = to5.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to5, q);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to5.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo0);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, JO.f, a);
                    YQ2.c(to5, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to5, i2, c6060nO);
                    }
                    YQ2.c(to5, JO.d, h4);
                    if (AbstractC2396Xa2.p((String) interfaceC1367Nd12.getValue())) {
                        h2 = AT0.m(to5, 1040754314, R.string.settings_safety_photos_title, to5, false);
                    } else {
                        to5.b0(1040756851);
                        h2 = p13.h(R.string.settings_safety_photos_title_of, new Object[]{(String) interfaceC1367Nd12.getValue()}, to5);
                        to5.r(false);
                    }
                    String str5 = h2;
                    C1779Rc1 c1779Rc1 = C1779Rc1.T;
                    AbstractC2020Tk2.b(str5, null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to5, 0, 0, 65530);
                    if (((String) obj5) == null) {
                        f = AT0.m(to5, 1040764912, R.string.settings_safety_photos_pick_person, to5, false);
                    } else {
                        List list = (List) obj11;
                        if (list == null) {
                            f = AT0.m(to5, 1040768108, R.string.settings_safety_common_loading, to5, false);
                        } else if (list.isEmpty()) {
                            f = AT0.m(to5, 1040771247, R.string.settings_safety_photos_none_found, to5, false);
                        } else {
                            to5.b0(1040774201);
                            f = p13.f(R.plurals.settings_safety_photos_count_newest, list.size(), new Object[]{String.valueOf(list.size())}, to5);
                            to5.r(false);
                        }
                    }
                    AbstractC2020Tk2.b(f, null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to5, 0, 0, 65530);
                    to5.b0(1040784700);
                    String str6 = (String) obj10;
                    if (str6 != null) {
                        AbstractC2020Tk2.b(AbstractC1564Pa2.v0(str6, '/'), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to5, 0, 0, 65530);
                    }
                    to5.r(false);
                    AbstractC8216w03.a(to5, d.f(c9113zb1, f4));
                    InterfaceC8370wd0 interfaceC8370wd0 = (InterfaceC8370wd0) j92.getValue();
                    J92 j922 = (J92) obj6;
                    if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                        if (str6 != null && (interfaceC8370wd0 instanceof C8120vd0)) {
                            C8120vd0 c8120vd0 = (C8120vd0) interfaceC8370wd0;
                            if (TX2.b(c8120vd0.a.d, str6)) {
                                to5.b0(-2094746445);
                                AbstractC2020Tk2.b(p13.h(R.string.settings_safety_ffeat_gallery_checking, new Object[]{String.valueOf(c8120vd0.b), String.valueOf(c8120vd0.c)}, to5), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to5, 0, 0, 65530);
                                AbstractC8216w03.a(to5, d.f(c9113zb1, 4));
                                AbstractC7517tD1.b(new C7450sx0((C8120vd0) interfaceC8370wd0, 26), d.d(c9113zb1, 1.0f), K03.e().k, 0L, 0, 0.0f, null, to5, 48, 120);
                                RX2.c(C6864qb1.g0, null, false, null, null, null, null, null, null, FN.b, to5, 805306374, 510);
                                to5.r(false);
                            }
                        }
                        if (str6 != null) {
                            to5.b0(1040831033);
                            to5.r(false);
                        } else if (((InterfaceC5633lg0) j922.getValue()) instanceof C5383kg0) {
                            to5.b0(-2093890380);
                            C5383kg0 c5383kg0 = (C5383kg0) ((InterfaceC5633lg0) j922.getValue());
                            AbstractC2020Tk2.b(p13.h(R.string.settings_safety_ffeat_gallery_checking, new Object[]{String.valueOf(c5383kg0.a), String.valueOf(c5383kg0.b)}, to5), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to5, 0, 0, 65530);
                            AbstractC8216w03.a(to5, d.f(c9113zb1, 4));
                            to5.b0(1040846828);
                            boolean g8 = to5.g(c5383kg0);
                            Object Q3 = to5.Q();
                            if (!g8) {
                                obj4 = Q3;
                                break;
                            }
                            R70 r70 = new R70(c5383kg0, 1);
                            to5.l0(r70);
                            obj4 = r70;
                            to5.r(false);
                            AbstractC7517tD1.b((InterfaceC0439Ef0) obj4, d.d(c9113zb1, 1.0f), K03.e().k, 0L, 0, 0.0f, null, to5, 48, 120);
                            RX2.c(C6864qb1.h0, null, false, null, null, null, null, null, null, FN.c, to5, 805306374, 510);
                            to5.r(false);
                        } else {
                            C2663Zp1 c2663Zp12 = (C2663Zp1) obj8;
                            if (c2663Zp12.h() > 0) {
                                to5.b0(-2093074367);
                                AbstractC2020Tk2.b(p13.f(R.plurals.settings_safety_photos_pending, c2663Zp12.h(), new Object[]{String.valueOf(c2663Zp12.h()), "1500"}, to5), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to5, 0, 0, 65530);
                                RX2.c(new C6819qQ0((Context) obj7, 22), null, false, null, null, null, null, null, null, FN.d, to5, 805306368, 510);
                                to5.r(false);
                            } else {
                                to5.b0(-2092491443);
                                to5.r(false);
                            }
                        }
                    } else {
                        to5.b0(1040792591);
                        C4885ih c4885ih = new C4885ih((C6315oP0) obj9, 25);
                        C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                        AbstractC6028nG.c(c4885ih, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to5, 14), null, null, null, null, FN.a, to5, 805306368, 494);
                        to5.r(false);
                    }
                    to5.b0(1040879674);
                    if (str6 == null) {
                        InterfaceC5633lg0 interfaceC5633lg0 = (InterfaceC5633lg0) j922.getValue();
                        C4882ig0 c4882ig0 = interfaceC5633lg0 instanceof C4882ig0 ? (C4882ig0) interfaceC5633lg0 : null;
                        if (c4882ig0 != null) {
                            AbstractC2020Tk2.b(p13.g(OR2.h(c4882ig0.a), to5), null, K03.e().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c1779Rc1.y(), to5, 0, 0, 65530);
                        }
                    }
                    to5.r(false);
                    to5.r(true);
                }
                return c0589Fq22;
            default:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                    return c0589Fq22;
                }
                InterfaceC1367Nd1 interfaceC1367Nd14 = this.P;
                boolean p = AbstractC2396Xa2.p((String) interfaceC1367Nd14.getValue());
                InterfaceC1367Nd1 interfaceC1367Nd15 = this.Q;
                boolean z5 = p && (AbstractC2396Xa2.p((String) interfaceC1367Nd15.getValue()) ^ true);
                EnumC2685Zv enumC2685Zv2 = EnumC2685Zv.N;
                if (z5) {
                    to6.b0(-2015723146);
                    AbstractC5106jZ2.a(p13.h(R.string.settings_core_personal_key_saved_note, new Object[]{(String) interfaceC1367Nd15.getValue()}, to6), null, enumC2685Zv2, to6, 384, 2);
                    to6.r(false);
                    c0589Fq2 = c0589Fq22;
                } else {
                    to6.b0(-2015499171);
                    AbstractC5106jZ2.a(p13.g(R.string.settings_core_personal_key_how, to6), null, enumC2685Zv2, to6, 384, 2);
                    AbstractC8216w03.a(to6, d.f(c9113zb1, 6));
                    c0589Fq2 = c0589Fq22;
                    RX2.c(new C6819qQ0((Context) obj7, 25), null, false, null, null, null, null, null, null, TN.e, to6, 805306368, 510);
                    to6.r(false);
                }
                RX2.c((InterfaceC0439Ef0) obj5, null, false, null, null, null, null, null, null, TN.f, to6, 805306368, 510);
                String str7 = (String) AbstractC4244g8.r(c9113zb1, 4, to6, interfaceC1367Nd14);
                to6.b0(-757702431);
                Object Q4 = to6.Q();
                InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj10;
                InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) j92;
                if (Q4 == c0767Hj0) {
                    z2 = false;
                    Q4 = new C8347wX1(interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd17, false ? 1 : 0);
                    to6.l0(Q4);
                } else {
                    z2 = false;
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q4;
                to6.r(z2);
                to6.b0(-757698466);
                String h5 = z5 ? p13.h(R.string.settings_core_personal_key_saved_hint, new Object[]{(String) interfaceC1367Nd15.getValue()}, to6) : "AQ.…";
                to6.r(false);
                InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) obj9;
                boolean booleanValue4 = ((Boolean) interfaceC1367Nd18.getValue()).booleanValue();
                to6.b0(-757692516);
                Object Q5 = to6.Q();
                if (Q5 == c0767Hj0) {
                    Q5 = new C6348oX1(interfaceC1367Nd18, 1);
                    to6.l0(Q5);
                }
                to6.r(false);
                AbstractC6357oZ2.g(str7, interfaceC0543Ff0, h5, booleanValue4, (InterfaceC0439Ef0) Q5, to6, 24624);
                UU1 uu1 = IW1.g;
                String str8 = (String) interfaceC1367Nd14.getValue();
                uu1.getClass();
                String b4 = UU1.b(str8);
                to6.b0(-757678018);
                EnumC2685Zv enumC2685Zv3 = EnumC2685Zv.P;
                if (b4 != null) {
                    AbstractC8216w03.a(to6, d.f(c9113zb1, 8));
                    AbstractC5106jZ2.a(b4, null, enumC2685Zv3, to6, 384, 2);
                }
                to6.r(false);
                float f5 = 10;
                AbstractC8216w03.a(to6, d.f(c9113zb1, f5));
                C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.g(8), C7363sb1.Y, to6, 54);
                int i3 = to6.P;
                InterfaceC3431ct1 n2 = to6.n();
                InterfaceC0216Cb1 h6 = CP0.h(to6, c9113zb1);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                if (!(to6.a instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to6.f0();
                if (to6.O) {
                    to6.m(c0995Jo02);
                } else {
                    to6.o0();
                }
                YQ2.c(to6, JO.f, b5);
                YQ2.c(to6, JO.e, n2);
                C6060nO c6060nO2 = JO.g;
                if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i3))) {
                    AbstractC4244g8.n(i3, to6, i3, c6060nO2);
                }
                YQ2.c(to6, JO.d, h6);
                AbstractC6357oZ2.f(((Boolean) interfaceC1367Nd16.getValue()).booleanValue(), b4 == null, null, new C6614pb1((IW1) obj11, interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd15, 6), to6, 0, 4);
                InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) obj6;
                AbstractC6028nG.g(new C6614pb1((AS) ((InterfaceC7329sT) obj8), interfaceC1367Nd19, interfaceC1367Nd17, interfaceC1367Nd14, 7), null, !((Boolean) interfaceC1367Nd19.getValue()).booleanValue() && (AbstractC2396Xa2.p((String) interfaceC1367Nd14.getValue()) ^ true), null, null, null, null, null, null, AbstractC1416Np2.o(1735730469, to6, new C1689Qg(interfaceC1367Nd19, 18)), to6, 805306368, 506);
                to6.r(true);
                InterfaceC8873ye interfaceC8873ye = (InterfaceC8873ye) interfaceC1367Nd17.getValue();
                if (interfaceC8873ye == null) {
                    return c0589Fq2;
                }
                AbstractC8216w03.a(to6, d.f(c9113zb1, f5));
                to6.b0(-410469032);
                C2753aB0 a2 = C3004bB0.a(new C6675pq2((Context) to6.l(AndroidCompositionLocals_androidKt.b)), interfaceC8873ye);
                int C = AbstractC8195vw.C(a2.b);
                if (C == 0) {
                    enumC2685Zv = enumC2685Zv2;
                } else if (C == 1) {
                    enumC2685Zv = enumC2685Zv3;
                } else {
                    if (C != 2) {
                        throw new RuntimeException();
                    }
                    enumC2685Zv = EnumC2685Zv.O;
                }
                to6.r(false);
                AbstractC5106jZ2.a(a2.c, null, enumC2685Zv, to6, 0, 2);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V4(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, IW1 iw1, AS as, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(3);
        this.V = interfaceC0439Ef0;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.U = context;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = interfaceC1367Nd15;
        this.W = iw1;
        this.Y = as;
        this.X = interfaceC1367Nd16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V4(C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C2663Zp1 c2663Zp1, Context context, String str, String str2, List list) {
        super(3);
        this.V = str;
        this.W = list;
        this.R = str2;
        this.P = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.Q = interfaceC1367Nd13;
        this.T = c6315oP0;
        this.X = interfaceC1367Nd14;
        this.Y = c2663Zp1;
        this.U = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V4(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C6315oP0 c6315oP0, AS as, Context context, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, C6315oP0 c6315oP02) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.V = c6315oP0;
        this.Y = as;
        this.U = context;
        this.T = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = c6315oP02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V4(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, C2663Zp1 c2663Zp1, C6315oP0 c6315oP0, Context context) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.X = c2663Zp1;
        this.Y = c6315oP0;
        this.U = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V4(String str, EnumC2336Wl2 enumC2336Wl2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, F3 f3, AS as, InterfaceC1367Nd1 interfaceC1367Nd14, Context context, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(3);
        this.V = str;
        this.W = enumC2336Wl2;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.X = f3;
        this.Y = as;
        this.S = interfaceC1367Nd14;
        this.U = context;
        this.T = interfaceC1367Nd15;
    }
}
