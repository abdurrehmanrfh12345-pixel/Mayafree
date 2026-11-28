package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: q1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6718q1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6718q1(Context context, int i) {
        super(3);
        this.O = i;
        this.P = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0532, code lost:
    
        if (r0 == null) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x017a, code lost:
    
        if (r4 == defpackage.Y51.R) goto L22;
     */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean booleanValue;
        boolean z;
        Object rk1;
        int i = 11;
        int i2 = 5;
        int i3 = 3;
        int i4 = 8;
        int i5 = 7;
        int i6 = 9;
        int i7 = 10;
        int i8 = 2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    InterfaceC0216Cb1 n = a.n(C9113zb1.b, X51.d, X51.c);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i9 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, n);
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
                    YQ2.c(to, JO.f, a);
                    YQ2.c(to, JO.e, n2);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to, i9, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    String g = p13.g(R.string.a11y_dont_press_stop, to);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    to.r(true);
                    C1854Rv0 h0 = M03.h0();
                    String g2 = p13.g(R.string.a11y_row_battery_title, to);
                    String g3 = p13.g(R.string.a11y_row_battery_sub, to);
                    Context context = this.P;
                    AbstractC5106jZ2.j(h0, g2, new E0(context, 1), null, g3, null, 0L, false, "a11y.battery", to, 100663296, 232);
                    C1854Rv0 o0 = M03.o0();
                    String g4 = p13.g(R.string.a11y_row_autostart_title, to);
                    String g5 = p13.g(R.string.a11y_row_autostart_sub, to);
                    int i10 = Build.VERSION.SDK_INT;
                    AbstractC5106jZ2.j(o0, g4, new E0(context, i8), null, g5, null, 0L, i10 >= 33, "a11y.autostart", to, 113246208, 104);
                    if (i10 >= 33) {
                        AbstractC5106jZ2.j(AbstractC7606tZ2.b(), p13.g(R.string.a11y_row_restricted_title, to), new E0(context, 3), null, p13.g(R.string.a11y_row_restricted_sub, to), null, 0L, false, "a11y.restricted", to, 113246208, 104);
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5833mT2.g(p13.g(R.string.toolsui_chess_theme_label, to2), null, 0L, to2, 0);
                    to2.b0(1315464482);
                    List m = TK.m(Integer.valueOf(R.string.toolsui_chess_theme_wood), Integer.valueOf(R.string.toolsui_chess_theme_green), Integer.valueOf(R.string.toolsui_chess_theme_blue));
                    ArrayList arrayList = new ArrayList(UK.t(m, 10));
                    Iterator it = m.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C3649dl0(p13.g(((Number) it.next()).intValue(), to2), null));
                    }
                    to2.r(false);
                    int h2 = AbstractC5266kD.c.h();
                    Context context2 = this.P;
                    AbstractC5833mT2.c(arrayList, h2, new Q7(context2, i8), null, null, to2, 8, 24);
                    AbstractC5833mT2.g(p13.g(R.string.toolsui_chess_set_label, to2), null, 0L, to2, 0);
                    to2.b0(1315474754);
                    List m2 = TK.m(Integer.valueOf(R.string.toolsui_chess_set_3d), Integer.valueOf(R.string.toolsui_chess_set_flat));
                    ArrayList arrayList2 = new ArrayList(UK.t(m2, 10));
                    Iterator it2 = m2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new C3649dl0(p13.g(((Number) it2.next()).intValue(), to2), null));
                    }
                    to2.r(false);
                    AbstractC5833mT2.c(arrayList2, AbstractC5266kD.d.h(), new Q7(context2, 3), null, null, to2, 8, 24);
                }
                return C0589Fq2.a;
            case 2:
                ((Number) obj3).intValue();
                Context context3 = this.P;
                ZT2.a(new C6819qQ0(context3, i5), new C6819qQ0(context3, i4), null, (TO) obj2, 0);
                return C0589Fq2.a;
            case 3:
                String str = (String) obj;
                String str2 = (String) obj2;
                C3495d82 c3495d82 = (C3495d82) obj3;
                C7752u92 c7752u92 = C7752u92.a;
                Context context4 = this.P;
                Y72 y72 = C7752u92.b;
                if (y72 == null) {
                    y72 = new Y72(context4);
                    C7752u92.b = y72;
                }
                y72.c(str, "hunter-ondevice", str2, c3495d82);
                return C0589Fq2.a;
            case 4:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(this.P.getPackageManager().canRequestPackageInstalls() ? R.string.toolsui_term_get_install : R.string.toolsui_term_get_allow, to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 5:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    EnumC4655hm enumC4655hm = (EnumC4655hm) AbstractC4983j5.a.getValue();
                    Context context5 = this.P;
                    AbstractC4983j5.a(context5);
                    float f = 10;
                    AbstractC6617pc0.a(null, AbstractC3385ci.g(f), AbstractC3385ci.g(f), 0, 0, null, AbstractC1416Np2.o(971845209, to4, new C7650tk2(1, enumC4655hm, context5)), to4, 1573296, 57);
                }
                return C0589Fq2.a;
            case 6:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    int i11 = 0;
                    for (Object obj4 : AbstractC2985b61.a) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            TK.s();
                            throw null;
                        }
                        O31 o31 = (O31) obj4;
                        to5.b0(1970392849);
                        if (i11 > 0) {
                            AbstractC8216w03.a(to5, d.f(C9113zb1.b, X51.b));
                        }
                        to5.r(false);
                        String str3 = o31.a;
                        C1589Ph c1589Ph = C1589Ph.a;
                        YO2.e(o31, TX2.b(str3, C1589Ph.c().a), new VZ1(i5, this.P, o31), to5, 0);
                        i11 = i12;
                    }
                }
                return C0589Fq2.a;
            case 7:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    C1574Pd0 c1574Pd0 = C1574Pd0.a;
                    C2980b50 c2980b50 = SV0.Z;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = c2980b50.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        SV0 sv0 = (SV0) next;
                        synchronized (C1574Pd0.a) {
                            try {
                                HashMap hashMap = C1574Pd0.d;
                                Object obj5 = hashMap.get(sv0);
                                if (obj5 == null) {
                                    if (sv0 != SV0.U && sv0 != SV0.T && sv0 != SV0.S) {
                                        Typeface a2 = C1574Pd0.a(sv0);
                                        if (a2 == null) {
                                            int ordinal = sv0.ordinal();
                                            if (ordinal != i3) {
                                                if (ordinal != 4) {
                                                    if (ordinal != i2) {
                                                        a2 = null;
                                                        break;
                                                    } else {
                                                        try {
                                                            rk1 = Typeface.create("cursive", 0);
                                                        } catch (Throwable th) {
                                                            rk1 = new RK1(th);
                                                        }
                                                        if (rk1 instanceof RK1) {
                                                            rk1 = null;
                                                        }
                                                        a2 = (Typeface) rk1;
                                                        break;
                                                    }
                                                } else {
                                                    a2 = Typeface.MONOSPACE;
                                                    break;
                                                }
                                            } else {
                                                a2 = Typeface.SERIF;
                                                break;
                                            }
                                        }
                                        C1574Pd0 c1574Pd02 = C1574Pd0.a;
                                        Paint paint = new Paint(1);
                                        paint.setTextSize(48.0f);
                                        paint.setTypeface(a2);
                                        float measureText = paint.measureText("Maya illiWW 0123");
                                        Typeface typeface = Typeface.DEFAULT;
                                        Paint paint2 = new Paint(1);
                                        paint2.setTextSize(48.0f);
                                        paint2.setTypeface(typeface);
                                        if (Math.abs(measureText - paint2.measureText("Maya illiWW 0123")) > 0.01f) {
                                        }
                                        z = false;
                                        obj5 = Boolean.valueOf(z);
                                        hashMap.put(sv0, obj5);
                                    }
                                    z = true;
                                    obj5 = Boolean.valueOf(z);
                                    hashMap.put(sv0, obj5);
                                }
                                booleanValue = ((Boolean) obj5).booleanValue();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (booleanValue) {
                            arrayList3.add(next);
                        }
                        i2 = 5;
                        i3 = 3;
                    }
                    Context context6 = this.P;
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        SV0 sv02 = (SV0) it4.next();
                        String g6 = p13.g(sv02.O, to6);
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        YO2.c(g6, ((SV0) C1589Ph.c.getValue()) == sv02, new VZ1(i4, context6, sv02), to6, 0);
                    }
                }
                return C0589Fq2.a;
            case 8:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    Iterator it5 = Z51.U.iterator();
                    while (it5.hasNext()) {
                        Z51 z51 = (Z51) it5.next();
                        String g7 = p13.g(z51.Q, to7);
                        C1589Ph c1589Ph3 = C1589Ph.a;
                        YO2.c(g7, C1589Ph.e() == z51, new VZ1(i6, this.P, z51), to7, 0);
                    }
                }
                return C0589Fq2.a;
            case 9:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC5106jZ2.b(p13.g(R.string.settings_core_theme_typeface, to8), null, to8, 0, 2);
                    C7562tO2 c7562tO2 = AbstractC3385ci.a;
                    float f2 = X51.b;
                    C2525Yh g8 = AbstractC3385ci.g(f2);
                    Context context7 = this.P;
                    AbstractC6617pc0.a(null, g8, null, 0, 0, null, AbstractC1416Np2.o(709848401, to8, new C6718q1(context7, i5)), to8, 1572912, 61);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    float f3 = X51.a;
                    AbstractC8216w03.a(to8, d.f(c9113zb1, f3));
                    C1589Ph c1589Ph4 = C1589Ph.a;
                    String g9 = p13.g(((SV0) C1589Ph.c.getValue()).P, to8);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph4.a();
                    AbstractC2020Tk2.b(g9, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to8, 0, 0, 65530);
                    AbstractC5106jZ2.g(null, to8, 0);
                    AbstractC5106jZ2.b(p13.g(R.string.settings_core_theme_size, to8), null, to8, 0, 2);
                    AbstractC6617pc0.a(null, AbstractC3385ci.g(f2), null, 0, 0, null, AbstractC1416Np2.o(-108354694, to8, new C6718q1(context7, i4)), to8, 1572912, 61);
                    String g10 = AT0.g(c9113zb1, f3, to8, R.string.settings_core_theme_phone_font_note, to8);
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph4.a();
                    AbstractC2020Tk2.b(g10, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to8, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 10:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    Iterator it6 = Y51.W.iterator();
                    while (it6.hasNext()) {
                        Y51 y51 = (Y51) it6.next();
                        String g11 = p13.g(y51.O, to9);
                        C1589Ph c1589Ph5 = C1589Ph.a;
                        YO2.c(g11, C1589Ph.d() == y51, new VZ1(i7, this.P, y51), to9, 0);
                    }
                }
                return C0589Fq2.a;
            case 11:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    Iterator it7 = PV0.T.iterator();
                    while (it7.hasNext()) {
                        PV0 pv0 = (PV0) it7.next();
                        String g12 = p13.g(pv0.P, to10);
                        C1589Ph c1589Ph6 = C1589Ph.a;
                        YO2.c(g12, C1589Ph.b() == pv0, new VZ1(i, this.P, pv0), to10, 0);
                    }
                }
                return C0589Fq2.a;
            case 12:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC5106jZ2.b(p13.g(R.string.settings_core_theme_style, to11), null, to11, 0, 2);
                    C7562tO2 c7562tO22 = AbstractC3385ci.a;
                    float f4 = X51.b;
                    C2525Yh g13 = AbstractC3385ci.g(f4);
                    Context context8 = this.P;
                    AbstractC6617pc0.a(null, g13, null, 0, 0, null, AbstractC1416Np2.o(1433138834, to11, new C6718q1(context8, i7)), to11, 1572912, 61);
                    AbstractC8216w03.a(to11, d.f(C9113zb1.b, X51.a));
                    C1589Ph c1589Ph7 = C1589Ph.a;
                    String g14 = p13.g(C1589Ph.d().P, to11);
                    C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph7.a();
                    AbstractC2020Tk2.b(g14, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to11, 0, 0, 65530);
                    AbstractC5106jZ2.g(null, to11, 0);
                    AbstractC5106jZ2.b(p13.g(R.string.settings_core_theme_corners, to11), null, to11, 0, 2);
                    AbstractC6617pc0.a(null, AbstractC3385ci.g(f4), null, 0, 0, null, AbstractC1416Np2.o(614935739, to11, new C6718q1(context8, i)), to11, 1572912, 61);
                }
                return C0589Fq2.a;
            default:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    YO2.f(0, to12);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    AbstractC8216w03.a(to12, d.f(c9113zb12, X51.e));
                    C1854Rv0 v0 = M03.v0();
                    String g15 = p13.g(R.string.shell_agents_pick_title, to12);
                    Context context9 = this.P;
                    AbstractC5106jZ2.k(v0, g15, null, null, 0L, null, false, "theme.helper_emoji", AbstractC1416Np2.o(-1736771426, to12, new C6718q1(context9, i2)), to12, 113246208, 124);
                    float f5 = X51.d;
                    AbstractC8216w03.a(to12, d.f(c9113zb12, f5));
                    AbstractC5106jZ2.k(AbstractC9086zU2.e(), p13.g(R.string.settings_core_theme_title, to12), null, p13.g(R.string.settings_core_theme_sub, to12), 0L, null, false, "theme.colours", AbstractC1416Np2.o(-243846891, to12, new C6718q1(context9, 6)), to12, 113246208, 116);
                    AbstractC8216w03.a(to12, d.f(c9113zb12, f5));
                    AbstractC5106jZ2.k(MN2.b(), p13.g(R.string.settings_core_theme_text_title, to12), null, p13.g(R.string.settings_core_theme_text_sub, to12), 0L, null, false, "theme.text", AbstractC1416Np2.o(479443542, to12, new C6718q1(context9, i6)), to12, 113246208, 116);
                    AbstractC8216w03.a(to12, d.f(c9113zb12, f5));
                    AbstractC5106jZ2.k(AbstractC7835uU1.c(), p13.g(R.string.settings_core_theme_surfaces_title, to12), null, p13.g(R.string.settings_core_theme_surfaces_sub, to12), 0L, null, false, "theme.surfaces", AbstractC1416Np2.o(1202733975, to12, new C6718q1(context9, 12)), to12, 113246208, 116);
                    AbstractC8216w03.a(to12, d.f(c9113zb12, f5));
                    to12.b0(-1464063977);
                    C1589Ph c1589Ph8 = C1589Ph.a;
                    if (TX2.b(C1589Ph.c().a, AbstractC2985b61.b.a)) {
                        SV0 sv03 = (SV0) C1589Ph.c.getValue();
                        SV0.Q.getClass();
                        if (sv03 == SV0.R) {
                            Z51 e = C1589Ph.e();
                            Z51.R.getClass();
                            if (e == Z51.S) {
                                PV0 b = C1589Ph.b();
                                PV0.Q.getClass();
                                if (b == PV0.R) {
                                    Y51 d = C1589Ph.d();
                                    Y51.Q.getClass();
                                    break;
                                }
                            }
                        }
                    }
                    OV0.c(p13.g(R.string.settings_core_theme_reset, to12), new XX1(context9, i6), d.d(c9113zb12, 1.0f), null, false, 0L, to12, 384, 56);
                    AbstractC8216w03.a(to12, d.f(c9113zb12, f5));
                    to12.r(false);
                    AbstractC5106jZ2.a(p13.g(R.string.settings_core_theme_orb_note, to12), null, EnumC2685Zv.N, to12, 384, 2);
                    AbstractC8216w03.a(to12, d.f(c9113zb12, X51.f));
                }
                return C0589Fq2.a;
        }
    }
}
