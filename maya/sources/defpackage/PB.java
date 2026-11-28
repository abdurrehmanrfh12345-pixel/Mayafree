package defpackage;

import android.content.res.Resources;
import android.view.MenuItem;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Locale;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class PB implements Runnable {
    public final /* synthetic */ int N = 0;
    public final Object O;
    public final Object P;
    public final Object Q;
    public final Object R;

    public PB(SV sv, C2125Ul c2125Ul, C4400gl c4400gl) {
        C8356wZ2 c8356wZ2 = C8356wZ2.d0;
        this.O = sv;
        this.P = c2125Ul;
        this.Q = c8356wZ2;
        this.R = c4400gl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f6, code lost:
    
        if (r7.isEmpty() == false) goto L41;
     */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, pU2] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, pU2] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        C3963f03 c3963f03;
        String str2;
        RL2 rl2;
        int i = 0;
        switch (this.N) {
            case 0:
                QB qb = (QB) this.O;
                if (qb != null) {
                    CP cp = (CP) this.R;
                    ((RB) cp.O).n0 = true;
                    qb.b.c(false);
                    ((RB) cp.O).n0 = false;
                }
                MenuItem menuItem = (MenuItem) this.P;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((P81) this.Q).p(menuItem, null, 4);
                    return;
                }
                return;
            case 1:
                SV sv = (SV) this.O;
                C2125Ul c2125Ul = (C2125Ul) this.P;
                C8356wZ2 c8356wZ2 = (C8356wZ2) this.Q;
                C4400gl c4400gl = (C4400gl) this.R;
                Logger logger = SV.f;
                try {
                    InterfaceC2348Wo2 a = sv.c.a(c2125Ul.a);
                    if (a == null) {
                        String str3 = "Transport backend '" + c2125Ul.a + "' is not registered";
                        logger.warning(str3);
                        new IllegalArgumentException(str3);
                        c8356wZ2.getClass();
                    } else {
                        ((IM1) sv.e).m(new C4526hF2(sv, c2125Ul, ((YB) a).a(c4400gl), 15));
                        c8356wZ2.getClass();
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    c8356wZ2.getClass();
                    return;
                }
            case 2:
                LV2 lv2 = (LV2) this.O;
                WW ww = (WW) this.P;
                QR2 qr2 = (QR2) this.Q;
                String str4 = (String) this.R;
                lv2.getClass();
                C0556Fi1 c0556Fi1 = (C0556Fi1) ww.O;
                c0556Fi1.P = qr2;
                C8586xU2 c8586xU2 = (C8586xU2) c0556Fi1.O;
                if (c8586xU2 != null) {
                    int i2 = AbstractC7554tM2.a;
                    str = c8586xU2.d;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                ?? obj = new Object();
                obj.a = lv2.a;
                obj.b = lv2.b;
                synchronized (LV2.class) {
                    c3963f03 = LV2.j;
                    if (c3963f03 == null) {
                        C8798yL0 c8798yL0 = new C8798yL0(new BL0(AbstractC7313sP.a(Resources.getSystem().getConfiguration())));
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < c8798yL0.a.a.size()) {
                            Locale locale = c8798yL0.a.a.get(i);
                            C4275gF2 c4275gF2 = IL.a;
                            String languageTag = locale.toLanguageTag();
                            languageTag.getClass();
                            int i4 = i3 + 1;
                            int length = objArr.length;
                            if (length < i4) {
                                int i5 = length + (length >> 1) + 1;
                                if (i5 < i4) {
                                    int highestOneBit = Integer.highestOneBit(i3);
                                    i5 = highestOneBit + highestOneBit;
                                }
                                if (i5 < 0) {
                                    i5 = Reader.READ_DONE;
                                }
                                objArr = Arrays.copyOf(objArr, i5);
                            }
                            objArr[i3] = languageTag;
                            i++;
                            i3 = i4;
                        }
                        C5595lW2 c5595lW2 = AbstractC8098vX2.O;
                        c3963f03 = i3 == 0 ? C3963f03.R : new C3963f03(objArr, i3);
                        LV2.j = c3963f03;
                    }
                }
                obj.k = c3963f03;
                obj.g = Boolean.TRUE;
                obj.d = str;
                obj.c = str4;
                obj.e = lv2.f.f() ? (String) lv2.f.d() : lv2.d.a();
                obj.i = 10;
                obj.j = Integer.valueOf(lv2.h);
                ww.P = obj;
                lv2.c.a(ww);
                return;
            default:
                C5221k13 c5221k13 = (C5221k13) this.O;
                C3874ef c3874ef = (C3874ef) this.P;
                CY2 cy2 = (CY2) this.Q;
                String str5 = (String) this.R;
                c5221k13.getClass();
                C4911in1 c4911in1 = (C4911in1) c3874ef.P;
                c4911in1.b = cy2;
                F03 f03 = (F03) c4911in1.a;
                if (f03 == null || (str2 = f03.d) == null || str2.isEmpty()) {
                    str2 = "NA";
                } else {
                    AbstractC8082vT2.k(str2);
                }
                ?? obj2 = new Object();
                obj2.a = c5221k13.a;
                obj2.b = c5221k13.b;
                synchronized (C5221k13.class) {
                    rl2 = C5221k13.k;
                    if (rl2 == null) {
                        C8798yL0 c8798yL02 = new C8798yL0(new BL0(AbstractC7313sP.a(Resources.getSystem().getConfiguration())));
                        UT ut = new UT();
                        while (i < c8798yL02.a.a.size()) {
                            Locale locale2 = c8798yL02.a.a.get(i);
                            C4275gF2 c4275gF22 = IL.a;
                            ut.b(locale2.toLanguageTag());
                            i++;
                        }
                        rl2 = ut.e();
                        C5221k13.k = rl2;
                    }
                }
                obj2.k = rl2;
                obj2.g = Boolean.TRUE;
                obj2.d = str2;
                obj2.c = str5;
                obj2.e = c5221k13.f.f() ? (String) c5221k13.f.d() : c5221k13.d.a();
                obj2.i = 10;
                obj2.j = Integer.valueOf(c5221k13.h);
                c3874ef.Q = obj2;
                c5221k13.c.a(c3874ef);
                return;
        }
    }

    public /* synthetic */ PB(LV2 lv2, WW ww, String str) {
        QR2 qr2 = QR2.INPUT_IMAGE_CONSTRUCTION;
        this.O = lv2;
        this.P = ww;
        this.Q = qr2;
        this.R = str;
    }

    public /* synthetic */ PB(C5221k13 c5221k13, C3874ef c3874ef, CY2 cy2, String str) {
        this.O = c5221k13;
        this.P = c3874ef;
        this.Q = cy2;
        this.R = str;
    }

    public PB(CP cp, QB qb, U81 u81, P81 p81) {
        this.R = cp;
        this.O = qb;
        this.P = u81;
        this.Q = p81;
    }
}
