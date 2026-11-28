package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class L7 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7(X7 x7, C3233c6 c3233c6) {
        super(2);
        this.O = 1;
        P31 p31 = P31.U;
        this.P = x7;
        this.Q = c3233c6;
        this.R = p31;
    }

    public static final void c(InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, C5129jf1 c5129jf1, String str) {
        M92 m92 = MayaForegroundService.A6;
        Boolean bool = Boolean.FALSE;
        m92.getClass();
        m92.j(null, bool);
        h(interfaceC7329sT, c5218k10, c5129jf1, str);
    }

    public static final void e(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, String str2) {
        KX2.d(interfaceC7329sT, null, 0, new C3585dV0(c5218k10, null), 3);
        if (TX2.b(str, str2)) {
            return;
        }
        c5129jf1.i(ZR0.d0, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x09c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0bc5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03d5  */
    /* JADX WARN: Type inference failed for: r10v84, types: [MX1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v63, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object f(Object obj, Object obj2) {
        boolean z;
        InterfaceC1367Nd1 d;
        String str;
        Object obj3;
        boolean z2;
        C0589Fq2 c0589Fq2;
        TO to;
        boolean z3;
        EnumC0392Dt1 j;
        Object Q;
        Object Q2;
        Object Q3;
        String str2;
        boolean g;
        Object Q4;
        Object Q5;
        Object k;
        Object k2;
        Object Q6;
        Context context;
        boolean g2;
        Object Q7;
        boolean z4;
        boolean h;
        Object Q8;
        InterfaceC1367Nd1 d2;
        C3356ca2 c3356ca2;
        int i;
        PD1 pd1;
        InterfaceC1367Nd1 d3;
        InterfaceC1367Nd1 d4;
        Context context2;
        Object Q9;
        C8962z0 c8962z0;
        boolean z5;
        boolean z6;
        String str3;
        C5129jf1 c5129jf1;
        boolean z7;
        Context context3;
        PD1 pd12;
        TO to2;
        Object Q10;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        boolean g3;
        Object Q11;
        Object Q12;
        Activity activity;
        B0 b0;
        String str4;
        String str5;
        AbstractC3876ef1 abstractC3876ef1;
        String str6;
        int i2 = 1;
        int i3 = 0;
        TO to3 = (TO) obj;
        int intValue = ((Number) obj2).intValue() & 11;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (intValue == 2 && to3.F()) {
            to3.V();
        } else {
            C4536hI0 c4536hI0 = (C4536hI0) this.P;
            InterfaceC1367Nd1 d5 = AbstractC6571pQ2.d(c4536hI0.g, to3);
            InterfaceC1367Nd1 d6 = AbstractC6571pQ2.d(c4536hI0.s, to3);
            to3.b0(18094415);
            Object Q13 = to3.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            Object obj4 = Q13;
            if (Q13 == c0767Hj0) {
                ?? obj5 = new Object();
                obj5.a = null;
                to3.l0(obj5);
                obj4 = obj5;
            }
            MX1 mx1 = (MX1) obj4;
            to3.r(false);
            EnumC4787iI0 enumC4787iI0 = mx1.a;
            EnumC4787iI0 enumC4787iI02 = (EnumC4787iI0) d5.getValue();
            EnumC4787iI0 enumC4787iI03 = enumC4787iI02 != EnumC4787iI0.N ? enumC4787iI02 : enumC4787iI0;
            mx1.a = enumC4787iI03;
            boolean z8 = enumC4787iI03 == EnumC4787iI0.P;
            Object Q14 = to3.Q();
            if (Q14 == c0767Hj0) {
                Q14 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to3), to3);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q14).N;
            to3.b0(18111951);
            if (enumC4787iI03 == null) {
                AbstractC6793qJ2.e(to3, new NT0(c4536hI0, null), c0589Fq22);
                AbstractC4839iV0.h(null, to3, 0, 1);
                to3.r(false);
            } else {
                to3.r(false);
                to3.b0(18141163);
                if (enumC4787iI03 == EnumC4787iI0.S) {
                    AbstractC4839iV0.i((String) d6.getValue(), new ZT0(interfaceC7329sT, c4536hI0, i3), to3, 0);
                    to3.r(false);
                } else {
                    to3.r(false);
                    to3.b0(18151576);
                    if (enumC4787iI03 == EnumC4787iI0.R) {
                        InterfaceC1367Nd1 d7 = AbstractC6571pQ2.d(c4536hI0.i, to3);
                        InterfaceC1367Nd1 d8 = AbstractC6571pQ2.d(c4536hI0.k, to3);
                        AbstractC6793qJ2.e(to3, new C3581dU0(((Context) to3.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext(), (InterfaceC9036zI0) to3.l(AbstractC7048rL0.a), c4536hI0, null), c0589Fq22);
                        AbstractC4839iV0.g((String) d7.getValue(), ((Boolean) d8.getValue()).booleanValue(), new ZT0(interfaceC7329sT, c4536hI0, i2), to3, 0);
                        to3.r(false);
                    } else {
                        to3.r(false);
                        C3356ca2 c3356ca22 = AndroidCompositionLocals_androidKt.b;
                        boolean z9 = z8;
                        EnumC4787iI0 enumC4787iI04 = enumC4787iI03;
                        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, new C6819qQ0((Context) to3.l(c3356ca22), 10), to3, 8, 6);
                        to3.b0(18264669);
                        boolean booleanValue = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
                        IW1 iw1 = (IW1) this.Q;
                        if (booleanValue) {
                            to3.b0(18268553);
                            boolean g4 = to3.g(interfaceC1367Nd12);
                            Object Q15 = to3.Q();
                            if (g4 || Q15 == c0767Hj0) {
                                Q15 = new ON0(interfaceC1367Nd12, 14);
                                to3.l0(Q15);
                            }
                            to3.r(false);
                            AbstractC7106rZ2.g(iw1, (InterfaceC0439Ef0) Q15, to3, IW1.h);
                            to3.r(false);
                        } else {
                            to3.r(false);
                            Context context4 = (Context) to3.l(c3356ca22);
                            to3.b0(18301579);
                            Object Q16 = to3.Q();
                            C0555Fi0 c0555Fi0 = C2360Wr2.m;
                            if (Q16 == c0767Hj0) {
                                Q16 = c0555Fi0.q(context4);
                                to3.l0(Q16);
                            }
                            C2360Wr2 c2360Wr2 = (C2360Wr2) Q16;
                            to3.r(false);
                            InterfaceC1367Nd1 d9 = AbstractC6571pQ2.d(c2360Wr2.d, to3);
                            C0801Hr2 c0801Hr2 = (C0801Hr2) d9.getValue();
                            boolean z10 = (c0801Hr2 != null && c0801Hr2.f) || enumC4787iI04 == EnumC4787iI0.T;
                            AbstractC6793qJ2.e(to3, new YU0(enumC4787iI04, c2360Wr2, null), enumC4787iI04);
                            AbstractC0024Af1[] abstractC0024Af1Arr = new AbstractC0024Af1[0];
                            to3.c0(-312215566);
                            Context context5 = (Context) to3.l(AndroidCompositionLocals_androidKt.b);
                            Object[] copyOf = Arrays.copyOf(abstractC0024Af1Arr, abstractC0024Af1Arr.length);
                            MF0 mf0 = MF0.R;
                            Q7 q7 = new Q7(context5, 11);
                            C4275gF2 c4275gF2 = AbstractC8057vN1.a;
                            C5129jf1 c5129jf12 = (C5129jf1) AbstractC9098zX2.b(copyOf, new C4275gF2(15, mf0, q7), new C6819qQ0(context5, 17), to3, 72, 4);
                            for (AbstractC0024Af1 abstractC0024Af1 : abstractC0024Af1Arr) {
                                c5129jf12.v.a(abstractC0024Af1);
                            }
                            to3.r(false);
                            C5218k10 f = AbstractC8629xf1.f(to3);
                            Object Q17 = to3.Q();
                            if (Q17 == c0767Hj0) {
                                Q17 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to3), to3);
                            }
                            InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q17).N;
                            to3.c0(-120375203);
                            InterfaceC1367Nd1 a = AbstractC6217o03.a(c5129jf12.D, null, null, to3, 56, 2);
                            to3.r(false);
                            C1995Te1 c1995Te1 = (C1995Te1) a.getValue();
                            String str7 = (c1995Te1 == null || (abstractC3876ef1 = c1995Te1.O) == null || (str6 = abstractC3876ef1.U) == null) ? "home" : str6;
                            C0030Ah c0030Ah = C0030Ah.N;
                            InterfaceC1367Nd1 d10 = AbstractC6571pQ2.d(C0030Ah.T, to3);
                            if (((Number) d10.getValue()).intValue() >= 0 && c0030Ah.e()) {
                                C2417Xg c2417Xg = (C2417Xg) AbstractC2521Yg.a.get(str7);
                                if ((c2417Xg != null ? c2417Xg.a : 0) != 3) {
                                    z = true;
                                    boolean z11 = ((Number) d10.getValue()).intValue() < 0 && c0030Ah.c();
                                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                                    InterfaceC1367Nd1 d11 = AbstractC6571pQ2.d(MayaForegroundService.J6, to3);
                                    InterfaceC1367Nd1 d12 = AbstractC6571pQ2.d(MayaForegroundService.G5, to3);
                                    d = AbstractC6571pQ2.d(MayaForegroundService.Y6, to3);
                                    to3.b0(18369261);
                                    if (!((List) d.getValue()).isEmpty()) {
                                        str = str7;
                                        obj3 = "home";
                                        z2 = z;
                                        c0589Fq2 = c0589Fq22;
                                        to = to3;
                                    } else {
                                        z2 = z;
                                        str = str7;
                                        c0589Fq2 = c0589Fq22;
                                        obj3 = "home";
                                        AbstractC7578tS2.a(C7294sK0.g0, AbstractC1416Np2.o(1113161479, to3, new C4495h8((Context) to3.l(c3356ca22), 3)), null, AbstractC7055rN.c, null, AbstractC7055rN.d, AbstractC1416Np2.o(-2000956702, to3, new C1353Na(d, 4)), null, 0L, 0L, 0L, 0L, 0.0f, null, to3, 1772598, 0, 16276);
                                        to = to3;
                                    }
                                    to.r(false);
                                    InterfaceC1367Nd1 b = AbstractC6571pQ2.b(new C4987j6(iw1.f, 7), "maya", to, 56);
                                    z3 = ((EnumC5732m41) d12.getValue()) == EnumC5732m41.N && ((EnumC5732m41) d12.getValue()) != EnumC5732m41.R;
                                    if (z3) {
                                        C0555Fi0 c0555Fi02 = EnumC0392Dt1.O;
                                        String str8 = (String) b.getValue();
                                        c0555Fi02.getClass();
                                        j = C0555Fi0.j(str8);
                                    } else {
                                        j = (EnumC0392Dt1) d11.getValue();
                                    }
                                    EnumC0392Dt1 enumC0392Dt1 = j;
                                    long j2 = HR2.h(enumC0392Dt1).a;
                                    Context context6 = (Context) to.l(c3356ca22);
                                    to.b0(18437738);
                                    Q = to.Q();
                                    if (Q == c0767Hj0) {
                                        Q = c0555Fi0.q(context6);
                                        to.l0(Q);
                                    }
                                    C2360Wr2 c2360Wr22 = (C2360Wr2) Q;
                                    to.r(false);
                                    InterfaceC1367Nd1 d13 = AbstractC6571pQ2.d(c2360Wr22.d, to);
                                    to.b0(18447050);
                                    Q2 = to.Q();
                                    if (Q2 == c0767Hj0) {
                                        Q2 = C5888mh1.k.o(context6);
                                        to.l0(Q2);
                                    }
                                    C5888mh1 c5888mh1 = (C5888mh1) Q2;
                                    to.r(false);
                                    InterfaceC1367Nd1 d14 = AbstractC6571pQ2.d(c5888mh1.h, to);
                                    to.b0(18462797);
                                    Q3 = to.Q();
                                    C7562tO2 c7562tO2 = C7562tO2.d0;
                                    if (Q3 == c0767Hj0) {
                                        Q3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                                        to.l0(Q3);
                                    }
                                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q3;
                                    to.r(false);
                                    PD1 pd13 = AbstractC7048rL0.a;
                                    C0589Fq2 c0589Fq23 = c0589Fq2;
                                    AbstractC6793qJ2.e(to, new CT0((InterfaceC9036zI0) to.l(pd13), context6, interfaceC1367Nd13, null), c0589Fq23);
                                    str2 = str;
                                    boolean z12 = !str2.equals(obj3) || str2.equals("scanner") || str2.equals("yaadein") || str2.equals("chat");
                                    CU1 cu1 = CU1.a;
                                    InterfaceC1367Nd1 d15 = AbstractC6571pQ2.d(CU1.c, to);
                                    BU1 bu1 = (BU1) d15.getValue();
                                    Long valueOf = bu1 == null ? Long.valueOf(bu1.c) : null;
                                    to.b0(18509799);
                                    g = to.g(d15);
                                    Q4 = to.Q();
                                    if (!g || Q4 == c0767Hj0) {
                                        Q4 = new DT0(d15, null);
                                        to.l0(Q4);
                                    }
                                    to.r(false);
                                    AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, valueOf);
                                    AbstractC6793qJ2.f(Boolean.valueOf(f.c()), Boolean.valueOf(str2.equals("settings")), new FT0(f, str2, interfaceC7329sT2, context6, null), to);
                                    to.b0(18538218);
                                    Q5 = to.Q();
                                    if (Q5 == c0767Hj0) {
                                        Q5 = AbstractC6217o03.g("", c7562tO2);
                                        to.l0(Q5);
                                    }
                                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q5;
                                    k = AbstractC2628Zg2.k(18541770, to, false);
                                    if (k == c0767Hj0) {
                                        k = AbstractC6217o03.g("", c7562tO2);
                                        to.l0(k);
                                    }
                                    InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k;
                                    k2 = AbstractC2628Zg2.k(18545097, to, false);
                                    if (k2 == c0767Hj0) {
                                        k2 = IB0.f(0, c7562tO2, to);
                                    }
                                    InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k2;
                                    to.r(false);
                                    AbstractC6793qJ2.e(to, new GT0((IW1) this.Q, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, null), c0589Fq23);
                                    AbstractC6793qJ2.e(to, new HT0(context6, null), c0589Fq23);
                                    AbstractC6793qJ2.e(to, new IT0(c2360Wr22, context6, null), c0589Fq23);
                                    InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(pd13);
                                    AbstractC6793qJ2.b(interfaceC9036zI0, new C8036vI0(interfaceC9036zI0, interfaceC7329sT2, c5888mh1, 4), to);
                                    InterfaceC1367Nd1 d16 = AbstractC6571pQ2.d(MayaForegroundService.B6, to);
                                    Boolean bool = (Boolean) d16.getValue();
                                    bool.getClass();
                                    AbstractC6793qJ2.f(bool, Boolean.valueOf(((C1995Te1) a.getValue()) == null), new KT0(null, interfaceC7329sT2, f, d16, c5129jf12, str2), to);
                                    Boolean bool2 = (Boolean) d16.getValue();
                                    bool2.getClass();
                                    AbstractC6793qJ2.f(bool2, str2, new LT0(null, interfaceC7329sT2, f, d16, c5129jf12, str2), to);
                                    InterfaceC1367Nd1 d17 = AbstractC6571pQ2.d(MayaForegroundService.Y5, to);
                                    Boolean bool3 = (Boolean) d17.getValue();
                                    bool3.getClass();
                                    AbstractC6793qJ2.f(bool3, Boolean.valueOf(((C1995Te1) a.getValue()) == null), new MT0(null, interfaceC7329sT2, f, d17, c5129jf12, str2), to);
                                    InterfaceC1367Nd1 d18 = AbstractC6571pQ2.d(MayaForegroundService.b6, to);
                                    AbstractC6793qJ2.e(to, new PT0(str2, d18, (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C7294sK0.h0, to, 3080, 6), interfaceC7329sT2, c5129jf12, f, null), Integer.valueOf(((Number) d18.getValue()).intValue()));
                                    to.b0(18823054);
                                    Q6 = to.Q();
                                    if (Q6 != c0767Hj0) {
                                        context = context6;
                                        Q6 = C0204By1.Y.n(context);
                                        to.l0(Q6);
                                    } else {
                                        context = context6;
                                    }
                                    C0204By1 c0204By1 = (C0204By1) Q6;
                                    to.r(false);
                                    AbstractC6793qJ2.e(to, new QT0(c0204By1, c5129jf12, null), c0204By1);
                                    to.b0(18845625);
                                    g2 = to.g(c5129jf12);
                                    Q7 = to.Q();
                                    if (!g2 || Q7 == c0767Hj0) {
                                        Q7 = new IU0(c5129jf12, 1);
                                        to.l0(Q7);
                                    }
                                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q7;
                                    to.r(false);
                                    Boolean valueOf2 = Boolean.valueOf(z2);
                                    to.b0(18862369);
                                    z4 = z2;
                                    h = to.h(z4) | to.g(str2);
                                    Q8 = to.Q();
                                    if (!h || Q8 == c0767Hj0) {
                                        Q8 = new RT0(null, str2, z4);
                                        to.l0(Q8);
                                    }
                                    to.r(false);
                                    AbstractC6793qJ2.f(str2, valueOf2, (InterfaceC0959Jf0) Q8, to);
                                    AbstractC6793qJ2.f(str2, Integer.valueOf(((Number) d10.getValue()).intValue()), new ST0(null, (Context) to.l(c3356ca22), str2), to);
                                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                                    InterfaceC1367Nd1 d19 = AbstractC6571pQ2.d(MainActivity.n0, to);
                                    AbstractC6793qJ2.g((String) d19.getValue(), Boolean.valueOf(((C1995Te1) a.getValue()) == null), Integer.valueOf(((Number) d10.getValue()).intValue()), new TT0(null, interfaceC7329sT2, f, d19, c5129jf12, str2), to);
                                    Context context7 = context;
                                    AbstractC6793qJ2.e(to, new UT0(c5129jf12, interfaceC7329sT2, str2, f, null), c0589Fq23);
                                    InterfaceC1367Nd1 d20 = AbstractC6571pQ2.d(MayaForegroundService.Q6, to);
                                    Boolean bool4 = (Boolean) d20.getValue();
                                    bool4.getClass();
                                    AbstractC6793qJ2.f(bool4, Boolean.valueOf(((C1995Te1) a.getValue()) == null), new VT0(null, interfaceC7329sT2, f, d20, c5129jf12, str2), to);
                                    InterfaceC1367Nd1 d21 = AbstractC6571pQ2.d(AbstractC3759eC0.c, to);
                                    AbstractC6793qJ2.f((String) d21.getValue(), Boolean.valueOf(((C1995Te1) a.getValue()) == null), new XT0(c5129jf12, d21, context7, interfaceC7329sT2, str2, f, null), to);
                                    d2 = AbstractC6571pQ2.d(MayaForegroundService.U6, to);
                                    to.b0(19065485);
                                    if (((EnumC7373se) d2.getValue()) == EnumC7373se.N) {
                                        pd1 = pd13;
                                        c3356ca2 = c3356ca22;
                                        i = 384;
                                        AbstractC7582tT2.a((EnumC7373se) d2.getValue(), new YT0(interfaceC7329sT2, str2, c5129jf12, f, 0), to, 384);
                                    } else {
                                        c3356ca2 = c3356ca22;
                                        i = 384;
                                        pd1 = pd13;
                                    }
                                    to.r(false);
                                    d3 = AbstractC6571pQ2.d(MayaForegroundService.W6, to);
                                    to.b0(19089960);
                                    if (((EnumC2859ab2) d3.getValue()) != EnumC2859ab2.N) {
                                        AbstractC2787aJ2.a((EnumC2859ab2) d3.getValue(), new YT0(interfaceC7329sT2, str2, c5129jf12, f, 1), to, i);
                                    }
                                    to.r(false);
                                    d4 = AbstractC6571pQ2.d(MayaForegroundService.d7, to);
                                    to.b0(19111479);
                                    if (((Boolean) d4.getValue()).booleanValue()) {
                                        context2 = context7;
                                    } else {
                                        C3290cK0 c3290cK0 = AbstractC3541dK0.a;
                                        context2 = context7;
                                        SO2.a(AbstractC3541dK0.a.c / 60000, new C6819qQ0(context2, 4), to, i);
                                    }
                                    to.r(false);
                                    InterfaceC1367Nd1 d22 = AbstractC6571pQ2.d(MayaForegroundService.N6, to);
                                    to.b0(19170496);
                                    Q9 = to.Q();
                                    if (Q9 == c0767Hj0) {
                                        Q9 = AbstractC5717m03.i(0);
                                        to.l0(Q9);
                                    }
                                    C2663Zp1 c2663Zp1 = (C2663Zp1) Q9;
                                    to.r(false);
                                    AbstractC6793qJ2.e(to, new C2829aU0(d22, iw1, c2663Zp1, null), ((C8962z0) d22.getValue()).a);
                                    char c = C0.a;
                                    c8962z0 = (C8962z0) d22.getValue();
                                    if (c8962z0.a == EnumC2202Ve0.N && (!AbstractC2396Xa2.p(c8962z0.b))) {
                                        z5 = z9;
                                        if (!C0.a(c8962z0, z5)) {
                                            z6 = true;
                                            AbstractC6793qJ2.f((C8962z0) d22.getValue(), Boolean.valueOf(z6), new C3080bU0(z6, context2, d22, c2663Zp1, null), to);
                                            to.b0(19213597);
                                            if (z6) {
                                                List b2 = C0.b(((C8962z0) d22.getValue()).a, z5);
                                                EnumC2202Ve0 enumC2202Ve0 = ((C8962z0) d22.getValue()).a;
                                                int h2 = c2663Zp1.h();
                                                if (C0.b(enumC2202Ve0, z5).contains(A0.O)) {
                                                    if (h2 > 0) {
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(C0.a);
                                                        sb.append(h2);
                                                        str4 = sb.toString();
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    b0 = new B0(str4, C0.b);
                                                } else {
                                                    b0 = null;
                                                }
                                                EnumC2202Ve0 enumC2202Ve02 = ((C8962z0) d22.getValue()).a;
                                                ZU0 zu0 = new ZU0(context2, enumC2202Ve02, 1);
                                                ZU0 zu02 = new ZU0(context2, enumC2202Ve02, 0);
                                                switch (((C8962z0) d22.getValue()).a.ordinal()) {
                                                    case 0:
                                                    case 3:
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 7:
                                                        str5 = "Maya cannot start right now";
                                                        break;
                                                    case 1:
                                                        str5 = "Today's free minutes are used up";
                                                        break;
                                                    case 2:
                                                        str5 = "Free mode is switched off";
                                                        break;
                                                    default:
                                                        throw new RuntimeException();
                                                }
                                                String str9 = str5;
                                                String str10 = ((C8962z0) d22.getValue()).b;
                                                if (!b2.contains(A0.N)) {
                                                    zu0 = null;
                                                }
                                                ZU0 zu03 = b2.contains(A0.O) ? zu02 : null;
                                                String str11 = b0 != null ? b0.a : null;
                                                String str12 = b0 != null ? "One-time payment. Yours for life." : null;
                                                List list = b0 != null ? b0.b : null;
                                                if (list == null) {
                                                    list = H30.N;
                                                }
                                                z7 = z5;
                                                str3 = str2;
                                                c5129jf1 = c5129jf12;
                                                context3 = context2;
                                                pd12 = pd1;
                                                TO to4 = to;
                                                DQ2.a(str10, new C6819qQ0(context2, 5), str9, zu0, zu03, str11, str12, list, b0 != null ? "You can pay from any phone or computer. You get a license key. Type it here." : null, to4, 16777216);
                                                to2 = to4;
                                            } else {
                                                str3 = str2;
                                                c5129jf1 = c5129jf12;
                                                z7 = z5;
                                                context3 = context2;
                                                pd12 = pd1;
                                                to2 = to;
                                            }
                                            to2.r(false);
                                            to2.b0(19308016);
                                            if (z6 && ((C8962z0) d22.getValue()).a == EnumC2202Ve0.U) {
                                                AbstractC6793qJ2.e(to2, new C3330cU0(context3, (InterfaceC9036zI0) to2.l(pd12), null), c0589Fq23);
                                            }
                                            to2.r(false);
                                            boolean z13 = z7;
                                            AbstractC6793qJ2.f((C8962z0) d22.getValue(), Boolean.valueOf(z7), new C4082fU0(z13, context3, d22, null), to2);
                                            M92 m92 = AbstractC0466Em.b;
                                            InterfaceC1367Nd1 d23 = AbstractC6571pQ2.d(m92, to2);
                                            to2.b0(19383127);
                                            Q10 = to2.Q();
                                            if (Q10 == c0767Hj0) {
                                                Q10 = AbstractC6217o03.g(m92.getValue(), c7562tO2);
                                                to2.l0(Q10);
                                            }
                                            interfaceC1367Nd1 = (InterfaceC1367Nd1) Q10;
                                            to2.r(false);
                                            Boolean bool5 = (Boolean) d23.getValue();
                                            bool5.getClass();
                                            to2.b0(19388419);
                                            g3 = to2.g(d23);
                                            Q11 = to2.Q();
                                            if (!g3 || Q11 == c0767Hj0) {
                                                Q11 = new C4333gU0(d23, interfaceC1367Nd1, null);
                                                to2.l0(Q11);
                                            }
                                            to2.r(false);
                                            AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q11, bool5);
                                            to2.b0(19395763);
                                            Q12 = to2.Q();
                                            if (Q12 == c0767Hj0) {
                                                Q12 = new C4584hU0(interfaceC1367Nd1, null);
                                                to2.l0(Q12);
                                            }
                                            to2.r(false);
                                            AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q12, c0589Fq23);
                                            Boolean bool6 = (Boolean) interfaceC1367Nd1.getValue();
                                            bool6.getClass();
                                            AbstractC6793qJ2.e(to2, new C4835iU0(null, interfaceC1367Nd1, context3), bool6);
                                            C9113zb1 c9113zb1 = C9113zb1.b;
                                            FillElement fillElement = d.c;
                                            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                                            int i4 = to2.P;
                                            InterfaceC3431ct1 n = to2.n();
                                            InterfaceC0216Cb1 h3 = CP0.h(to2, fillElement);
                                            KO.f.getClass();
                                            C0995Jo0 c0995Jo0 = JO.b;
                                            if (!(to2.a instanceof InterfaceC1693Qh)) {
                                                AbstractC7216s03.c();
                                                throw null;
                                            }
                                            to2.f0();
                                            if (to2.O) {
                                                to2.m(c0995Jo0);
                                            } else {
                                                to2.o0();
                                            }
                                            YQ2.c(to2, JO.f, e);
                                            YQ2.c(to2, JO.e, n);
                                            C6060nO c6060nO = JO.g;
                                            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                                                AbstractC4244g8.n(i4, to2, i4, c6060nO);
                                            }
                                            YQ2.c(to2, JO.d, h3);
                                            boolean c2 = f.c();
                                            C5802mM o = AbstractC1416Np2.o(988381191, to2, new C5835mU0(interfaceC7329sT2, str3, c5129jf1, f, z11, interfaceC1367Nd13, d13, d14));
                                            C5802mM o2 = AbstractC1416Np2.o(1558296418, to2, new UU0(z13, str3, enumC0392Dt1, z12, f, interfaceC7329sT2, c5129jf1, d14, j2, z4, interfaceC0543Ff0, (IW1) this.Q, (C7450sx0) ((InterfaceC0439Ef0) this.R), interfaceC1367Nd14, interfaceC1367Nd16, interfaceC1367Nd13, context3, interfaceC1367Nd15, (C4536hI0) this.P, z3));
                                            TO to5 = to2;
                                            AbstractC8629xf1.c(o, null, f, c2, 0L, o2, to2, 196614);
                                            to5.b0(1198235978);
                                            if (z4) {
                                                Context context8 = (Context) to5.l(c3356ca2);
                                                while (true) {
                                                    if (!(context8 instanceof ContextWrapper)) {
                                                        activity = null;
                                                    } else if (context8 instanceof Activity) {
                                                        activity = (Activity) context8;
                                                    } else {
                                                        context8 = ((ContextWrapper) context8).getBaseContext();
                                                    }
                                                }
                                                PU2.a(false, new C7450sx0(activity, 9), to5, 0, 1);
                                                FT2.a(ZR0.a0, null, null, null, false, to5, 6, 30);
                                            }
                                            if (!((Boolean) AT0.c(to5, false, 1198248483, interfaceC1367Nd1)).booleanValue()) {
                                                AbstractC4839iV0.h(AbstractC8372wd2.a(c9113zb1, c0589Fq23, new AbstractC8122vd2(2, null)), to5, 0, 0);
                                            }
                                            to5.u();
                                            to5.b0(1198272143);
                                            String str13 = str3;
                                            if (z10 && !TX2.b(str13, "license") && ((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                                                AbstractC4839iV0.k((C0801Hr2) d9.getValue(), (String) d6.getValue(), to5, 0);
                                            }
                                            to5.u();
                                            InterfaceC1367Nd1 d24 = AbstractC6571pQ2.d(c2360Wr2.f, to5);
                                            to5.b0(1198295595);
                                            Object Q18 = to5.Q();
                                            if (Q18 == c0767Hj0) {
                                                Q18 = AbstractC5717m03.i(0);
                                                to5.l0(Q18);
                                            }
                                            C2663Zp1 c2663Zp12 = (C2663Zp1) Q18;
                                            to5.u();
                                            C0801Hr2 c0801Hr22 = (C0801Hr2) d9.getValue();
                                            to5.b0(1198300059);
                                            if ((((JZ) d24.getValue()) instanceof HZ) && c0801Hr22 != null && !z10 && ((Boolean) interfaceC1367Nd1.getValue()).booleanValue() && !TX2.b(str13, "license") && c2663Zp12.h() != c0801Hr22.a) {
                                                C6614pb1 i5 = H2.i("dialog", to5);
                                                AbstractC6793qJ2.e(to5, new XU0(c2360Wr2, null), Integer.valueOf(c0801Hr22.a));
                                                AbstractC4839iV0.j(c0801Hr22, i5, new GR0(c2360Wr2, c2663Zp12, c0801Hr22, 3), to5, 0);
                                            }
                                            to5.u();
                                            to5.t();
                                            return c0589Fq23;
                                        }
                                    } else {
                                        z5 = z9;
                                    }
                                    z6 = false;
                                    AbstractC6793qJ2.f((C8962z0) d22.getValue(), Boolean.valueOf(z6), new C3080bU0(z6, context2, d22, c2663Zp1, null), to);
                                    to.b0(19213597);
                                    if (z6) {
                                    }
                                    to2.r(false);
                                    to2.b0(19308016);
                                    if (z6) {
                                        AbstractC6793qJ2.e(to2, new C3330cU0(context3, (InterfaceC9036zI0) to2.l(pd12), null), c0589Fq23);
                                    }
                                    to2.r(false);
                                    boolean z132 = z7;
                                    AbstractC6793qJ2.f((C8962z0) d22.getValue(), Boolean.valueOf(z7), new C4082fU0(z132, context3, d22, null), to2);
                                    M92 m922 = AbstractC0466Em.b;
                                    InterfaceC1367Nd1 d232 = AbstractC6571pQ2.d(m922, to2);
                                    to2.b0(19383127);
                                    Q10 = to2.Q();
                                    if (Q10 == c0767Hj0) {
                                    }
                                    interfaceC1367Nd1 = (InterfaceC1367Nd1) Q10;
                                    to2.r(false);
                                    Boolean bool52 = (Boolean) d232.getValue();
                                    bool52.getClass();
                                    to2.b0(19388419);
                                    g3 = to2.g(d232);
                                    Q11 = to2.Q();
                                    if (!g3) {
                                    }
                                    Q11 = new C4333gU0(d232, interfaceC1367Nd1, null);
                                    to2.l0(Q11);
                                    to2.r(false);
                                    AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q11, bool52);
                                    to2.b0(19395763);
                                    Q12 = to2.Q();
                                    if (Q12 == c0767Hj0) {
                                    }
                                    to2.r(false);
                                    AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q12, c0589Fq23);
                                    Boolean bool62 = (Boolean) interfaceC1367Nd1.getValue();
                                    bool62.getClass();
                                    AbstractC6793qJ2.e(to2, new C4835iU0(null, interfaceC1367Nd1, context3), bool62);
                                    C9113zb1 c9113zb12 = C9113zb1.b;
                                    FillElement fillElement2 = d.c;
                                    I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
                                    int i42 = to2.P;
                                    InterfaceC3431ct1 n2 = to2.n();
                                    InterfaceC0216Cb1 h32 = CP0.h(to2, fillElement2);
                                    KO.f.getClass();
                                    C0995Jo0 c0995Jo02 = JO.b;
                                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                                    }
                                }
                            }
                            z = false;
                            if (((Number) d10.getValue()).intValue() < 0) {
                            }
                            C3160bo0 c3160bo02 = MayaForegroundService.p5;
                            InterfaceC1367Nd1 d112 = AbstractC6571pQ2.d(MayaForegroundService.J6, to3);
                            InterfaceC1367Nd1 d122 = AbstractC6571pQ2.d(MayaForegroundService.G5, to3);
                            d = AbstractC6571pQ2.d(MayaForegroundService.Y6, to3);
                            to3.b0(18369261);
                            if (!((List) d.getValue()).isEmpty()) {
                            }
                            to.r(false);
                            InterfaceC1367Nd1 b3 = AbstractC6571pQ2.b(new C4987j6(iw1.f, 7), "maya", to, 56);
                            if (((EnumC5732m41) d122.getValue()) == EnumC5732m41.N) {
                            }
                            if (z3) {
                            }
                            EnumC0392Dt1 enumC0392Dt12 = j;
                            long j22 = HR2.h(enumC0392Dt12).a;
                            Context context62 = (Context) to.l(c3356ca22);
                            to.b0(18437738);
                            Q = to.Q();
                            if (Q == c0767Hj0) {
                            }
                            C2360Wr2 c2360Wr222 = (C2360Wr2) Q;
                            to.r(false);
                            InterfaceC1367Nd1 d132 = AbstractC6571pQ2.d(c2360Wr222.d, to);
                            to.b0(18447050);
                            Q2 = to.Q();
                            if (Q2 == c0767Hj0) {
                            }
                            C5888mh1 c5888mh12 = (C5888mh1) Q2;
                            to.r(false);
                            InterfaceC1367Nd1 d142 = AbstractC6571pQ2.d(c5888mh12.h, to);
                            to.b0(18462797);
                            Q3 = to.Q();
                            C7562tO2 c7562tO22 = C7562tO2.d0;
                            if (Q3 == c0767Hj0) {
                            }
                            InterfaceC1367Nd1 interfaceC1367Nd132 = (InterfaceC1367Nd1) Q3;
                            to.r(false);
                            PD1 pd132 = AbstractC7048rL0.a;
                            C0589Fq2 c0589Fq232 = c0589Fq2;
                            AbstractC6793qJ2.e(to, new CT0((InterfaceC9036zI0) to.l(pd132), context62, interfaceC1367Nd132, null), c0589Fq232);
                            str2 = str;
                            if (str2.equals(obj3)) {
                            }
                            CU1 cu12 = CU1.a;
                            InterfaceC1367Nd1 d152 = AbstractC6571pQ2.d(CU1.c, to);
                            BU1 bu12 = (BU1) d152.getValue();
                            if (bu12 == null) {
                            }
                            to.b0(18509799);
                            g = to.g(d152);
                            Q4 = to.Q();
                            if (!g) {
                            }
                            Q4 = new DT0(d152, null);
                            to.l0(Q4);
                            to.r(false);
                            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, valueOf);
                            AbstractC6793qJ2.f(Boolean.valueOf(f.c()), Boolean.valueOf(str2.equals("settings")), new FT0(f, str2, interfaceC7329sT2, context62, null), to);
                            to.b0(18538218);
                            Q5 = to.Q();
                            if (Q5 == c0767Hj0) {
                            }
                            InterfaceC1367Nd1 interfaceC1367Nd142 = (InterfaceC1367Nd1) Q5;
                            k = AbstractC2628Zg2.k(18541770, to, false);
                            if (k == c0767Hj0) {
                            }
                            InterfaceC1367Nd1 interfaceC1367Nd152 = (InterfaceC1367Nd1) k;
                            k2 = AbstractC2628Zg2.k(18545097, to, false);
                            if (k2 == c0767Hj0) {
                            }
                            InterfaceC1367Nd1 interfaceC1367Nd162 = (InterfaceC1367Nd1) k2;
                            to.r(false);
                            AbstractC6793qJ2.e(to, new GT0((IW1) this.Q, interfaceC1367Nd142, interfaceC1367Nd152, interfaceC1367Nd162, null), c0589Fq232);
                            AbstractC6793qJ2.e(to, new HT0(context62, null), c0589Fq232);
                            AbstractC6793qJ2.e(to, new IT0(c2360Wr222, context62, null), c0589Fq232);
                            InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) to.l(pd132);
                            AbstractC6793qJ2.b(interfaceC9036zI02, new C8036vI0(interfaceC9036zI02, interfaceC7329sT2, c5888mh12, 4), to);
                            InterfaceC1367Nd1 d162 = AbstractC6571pQ2.d(MayaForegroundService.B6, to);
                            Boolean bool7 = (Boolean) d162.getValue();
                            bool7.getClass();
                            AbstractC6793qJ2.f(bool7, Boolean.valueOf(((C1995Te1) a.getValue()) == null), new KT0(null, interfaceC7329sT2, f, d162, c5129jf12, str2), to);
                            Boolean bool22 = (Boolean) d162.getValue();
                            bool22.getClass();
                            AbstractC6793qJ2.f(bool22, str2, new LT0(null, interfaceC7329sT2, f, d162, c5129jf12, str2), to);
                            InterfaceC1367Nd1 d172 = AbstractC6571pQ2.d(MayaForegroundService.Y5, to);
                            Boolean bool32 = (Boolean) d172.getValue();
                            bool32.getClass();
                            AbstractC6793qJ2.f(bool32, Boolean.valueOf(((C1995Te1) a.getValue()) == null), new MT0(null, interfaceC7329sT2, f, d172, c5129jf12, str2), to);
                            InterfaceC1367Nd1 d182 = AbstractC6571pQ2.d(MayaForegroundService.b6, to);
                            AbstractC6793qJ2.e(to, new PT0(str2, d182, (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C7294sK0.h0, to, 3080, 6), interfaceC7329sT2, c5129jf12, f, null), Integer.valueOf(((Number) d182.getValue()).intValue()));
                            to.b0(18823054);
                            Q6 = to.Q();
                            if (Q6 != c0767Hj0) {
                            }
                            C0204By1 c0204By12 = (C0204By1) Q6;
                            to.r(false);
                            AbstractC6793qJ2.e(to, new QT0(c0204By12, c5129jf12, null), c0204By12);
                            to.b0(18845625);
                            g2 = to.g(c5129jf12);
                            Q7 = to.Q();
                            if (!g2) {
                            }
                            Q7 = new IU0(c5129jf12, 1);
                            to.l0(Q7);
                            InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) Q7;
                            to.r(false);
                            Boolean valueOf22 = Boolean.valueOf(z2);
                            to.b0(18862369);
                            z4 = z2;
                            h = to.h(z4) | to.g(str2);
                            Q8 = to.Q();
                            if (!h) {
                            }
                            Q8 = new RT0(null, str2, z4);
                            to.l0(Q8);
                            to.r(false);
                            AbstractC6793qJ2.f(str2, valueOf22, (InterfaceC0959Jf0) Q8, to);
                            AbstractC6793qJ2.f(str2, Integer.valueOf(((Number) d10.getValue()).intValue()), new ST0(null, (Context) to.l(c3356ca22), str2), to);
                            C1310Mp0 c1310Mp02 = MainActivity.k0;
                            InterfaceC1367Nd1 d192 = AbstractC6571pQ2.d(MainActivity.n0, to);
                            AbstractC6793qJ2.g((String) d192.getValue(), Boolean.valueOf(((C1995Te1) a.getValue()) == null), Integer.valueOf(((Number) d10.getValue()).intValue()), new TT0(null, interfaceC7329sT2, f, d192, c5129jf12, str2), to);
                            Context context72 = context;
                            AbstractC6793qJ2.e(to, new UT0(c5129jf12, interfaceC7329sT2, str2, f, null), c0589Fq232);
                            InterfaceC1367Nd1 d202 = AbstractC6571pQ2.d(MayaForegroundService.Q6, to);
                            Boolean bool42 = (Boolean) d202.getValue();
                            bool42.getClass();
                            AbstractC6793qJ2.f(bool42, Boolean.valueOf(((C1995Te1) a.getValue()) == null), new VT0(null, interfaceC7329sT2, f, d202, c5129jf12, str2), to);
                            InterfaceC1367Nd1 d212 = AbstractC6571pQ2.d(AbstractC3759eC0.c, to);
                            AbstractC6793qJ2.f((String) d212.getValue(), Boolean.valueOf(((C1995Te1) a.getValue()) == null), new XT0(c5129jf12, d212, context72, interfaceC7329sT2, str2, f, null), to);
                            d2 = AbstractC6571pQ2.d(MayaForegroundService.U6, to);
                            to.b0(19065485);
                            if (((EnumC7373se) d2.getValue()) == EnumC7373se.N) {
                            }
                            to.r(false);
                            d3 = AbstractC6571pQ2.d(MayaForegroundService.W6, to);
                            to.b0(19089960);
                            if (((EnumC2859ab2) d3.getValue()) != EnumC2859ab2.N) {
                            }
                            to.r(false);
                            d4 = AbstractC6571pQ2.d(MayaForegroundService.d7, to);
                            to.b0(19111479);
                            if (((Boolean) d4.getValue()).booleanValue()) {
                            }
                            to.r(false);
                            InterfaceC1367Nd1 d222 = AbstractC6571pQ2.d(MayaForegroundService.N6, to);
                            to.b0(19170496);
                            Q9 = to.Q();
                            if (Q9 == c0767Hj0) {
                            }
                            C2663Zp1 c2663Zp13 = (C2663Zp1) Q9;
                            to.r(false);
                            AbstractC6793qJ2.e(to, new C2829aU0(d222, iw1, c2663Zp13, null), ((C8962z0) d222.getValue()).a);
                            char c3 = C0.a;
                            c8962z0 = (C8962z0) d222.getValue();
                            if (c8962z0.a == EnumC2202Ve0.N) {
                            }
                            z5 = z9;
                            z6 = false;
                            AbstractC6793qJ2.f((C8962z0) d222.getValue(), Boolean.valueOf(z6), new C3080bU0(z6, context2, d222, c2663Zp13, null), to);
                            to.b0(19213597);
                            if (z6) {
                            }
                            to2.r(false);
                            to2.b0(19308016);
                            if (z6) {
                            }
                            to2.r(false);
                            boolean z1322 = z7;
                            AbstractC6793qJ2.f((C8962z0) d222.getValue(), Boolean.valueOf(z7), new C4082fU0(z1322, context3, d222, null), to2);
                            M92 m9222 = AbstractC0466Em.b;
                            InterfaceC1367Nd1 d2322 = AbstractC6571pQ2.d(m9222, to2);
                            to2.b0(19383127);
                            Q10 = to2.Q();
                            if (Q10 == c0767Hj0) {
                            }
                            interfaceC1367Nd1 = (InterfaceC1367Nd1) Q10;
                            to2.r(false);
                            Boolean bool522 = (Boolean) d2322.getValue();
                            bool522.getClass();
                            to2.b0(19388419);
                            g3 = to2.g(d2322);
                            Q11 = to2.Q();
                            if (!g3) {
                            }
                            Q11 = new C4333gU0(d2322, interfaceC1367Nd1, null);
                            to2.l0(Q11);
                            to2.r(false);
                            AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q11, bool522);
                            to2.b0(19395763);
                            Q12 = to2.Q();
                            if (Q12 == c0767Hj0) {
                            }
                            to2.r(false);
                            AbstractC6793qJ2.e(to2, (InterfaceC0959Jf0) Q12, c0589Fq232);
                            Boolean bool622 = (Boolean) interfaceC1367Nd1.getValue();
                            bool622.getClass();
                            AbstractC6793qJ2.e(to2, new C4835iU0(null, interfaceC1367Nd1, context3), bool622);
                            C9113zb1 c9113zb122 = C9113zb1.b;
                            FillElement fillElement22 = d.c;
                            I61 e22 = AbstractC5426kr.e(C7363sb1.O, false);
                            int i422 = to2.P;
                            InterfaceC3431ct1 n22 = to2.n();
                            InterfaceC0216Cb1 h322 = CP0.h(to2, fillElement22);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo022 = JO.b;
                            if (!(to2.a instanceof InterfaceC1693Qh)) {
                            }
                        }
                    }
                }
            }
        }
        return c0589Fq22;
    }

    public static final void h(InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, C5129jf1 c5129jf1, String str) {
        Object rk1;
        AbstractC3876ef1 f = c5129jf1.f();
        if (TX2.b(f != null ? f.U : null, "whiteboard")) {
            boolean z = false;
            try {
                if (c5129jf1.m("home", false, false) && c5129jf1.b()) {
                    z = true;
                }
                rk1 = Boolean.valueOf(z);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            if (((Boolean) rk1).booleanValue()) {
                return;
            }
            try {
                k(interfaceC7329sT, str, c5129jf1, c5218k10, "home");
            } catch (Throwable unused) {
            }
        }
    }

    public static final void k(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, String str2) {
        KX2.d(interfaceC7329sT, null, 0, new C3084bV0(c5218k10, null), 3);
        if (TX2.b(str, str2)) {
            return;
        }
        c5129jf1.i(new C3334cV0(str2, 0), str2);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        String str;
        int i;
        Object c5392ki1;
        int i2 = 48;
        int i3 = 7;
        int i4 = 4;
        int i5 = 5;
        int i6 = 6;
        int i7 = 8;
        int i8 = 3;
        int i9 = 2;
        switch (this.O) {
            case 0:
                String str2 = (String) obj2;
                ScheduledFuture scheduledFuture = (ScheduledFuture) this.P;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (!((QG1) this.Q).N) {
                    C2760aD c2760aD = (C2760aD) this.R;
                    c2760aD.getClass();
                    String obj3 = AbstractC1564Pa2.s0(str2).toString();
                    if (obj3.length() != 0) {
                        if (obj3.equals("[DONE]")) {
                            c2760aD.f = true;
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(obj3);
                                JSONObject optJSONObject = jSONObject.optJSONObject("error");
                                if (optJSONObject != null) {
                                    Integer valueOf = Integer.valueOf(optJSONObject.optInt("code", 0));
                                    if (!optJSONObject.has("metadata")) {
                                        String optString = optJSONObject.optString("message");
                                        if (optString.length() != 0) {
                                            str = optString;
                                            c2760aD.g = new C1727Qp1(valueOf, str);
                                        }
                                    }
                                    str = optJSONObject.toString();
                                    c2760aD.g = new C1727Qp1(valueOf, str);
                                } else {
                                    String a = C2760aD.a("provider", jSONObject);
                                    if (a.length() <= 0) {
                                        a = null;
                                    }
                                    if (a != null) {
                                        c2760aD.h = a;
                                    }
                                    String a2 = C2760aD.a("model", jSONObject);
                                    if (a2.length() <= 0) {
                                        a2 = null;
                                    }
                                    if (a2 != null) {
                                        c2760aD.i = a2;
                                    }
                                    JSONObject optJSONObject2 = jSONObject.optJSONObject("usage");
                                    if (optJSONObject2 != null) {
                                        if (optJSONObject2.has("prompt_tokens")) {
                                            c2760aD.j = optJSONObject2.optInt("prompt_tokens", -1);
                                        }
                                        if (optJSONObject2.has("completion_tokens")) {
                                            c2760aD.l = optJSONObject2.optInt("completion_tokens", -1);
                                        }
                                        JSONObject optJSONObject3 = optJSONObject2.optJSONObject("prompt_tokens_details");
                                        c2760aD.k = (optJSONObject3 == null || !optJSONObject3.has("cached_tokens")) ? optJSONObject2.has("prompt_cache_hit_tokens") ? optJSONObject2.optInt("prompt_cache_hit_tokens", 0) : c2760aD.k : optJSONObject3.optInt("cached_tokens", 0);
                                    }
                                    JSONArray optJSONArray = jSONObject.optJSONArray("choices");
                                    JSONObject optJSONObject4 = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
                                    if (optJSONObject4 != null) {
                                        String a3 = C2760aD.a("finish_reason", optJSONObject4);
                                        if (a3.length() <= 0) {
                                            a3 = null;
                                        }
                                        if (a3 != null) {
                                            c2760aD.e = a3;
                                        }
                                        JSONObject optJSONObject5 = optJSONObject4.optJSONObject("delta");
                                        if (optJSONObject5 == null) {
                                            optJSONObject5 = optJSONObject4.optJSONObject("message");
                                        }
                                        if (optJSONObject5 != null) {
                                            c2760aD.m = C2760aD.a("reasoning", optJSONObject5).length() + C2760aD.a("reasoning_content", optJSONObject5).length() + c2760aD.m;
                                            String a4 = C2760aD.a("content", optJSONObject5);
                                            if (a4.length() > 0) {
                                                c2760aD.d.append(a4);
                                                c2760aD.b.l(a4);
                                            }
                                            JSONArray optJSONArray2 = optJSONObject5.optJSONArray("tool_calls");
                                            if (optJSONArray2 != null) {
                                                int length = optJSONArray2.length();
                                                while (r13 < length) {
                                                    JSONObject optJSONObject6 = optJSONArray2.optJSONObject(r13);
                                                    if (optJSONObject6 != null) {
                                                        TreeMap treeMap = c2760aD.c;
                                                        Integer valueOf2 = Integer.valueOf(optJSONObject6.optInt("index", r13));
                                                        Object obj4 = treeMap.get(valueOf2);
                                                        Object obj5 = obj4;
                                                        if (obj4 == null) {
                                                            YC yc = new YC();
                                                            treeMap.put(valueOf2, yc);
                                                            obj5 = yc;
                                                        }
                                                        YC yc2 = (YC) obj5;
                                                        String a5 = C2760aD.a("id", optJSONObject6);
                                                        if (a5.length() <= 0) {
                                                            a5 = null;
                                                        }
                                                        if (a5 != null) {
                                                            yc2.a = a5;
                                                        }
                                                        JSONObject optJSONObject7 = optJSONObject6.optJSONObject("extra_content");
                                                        if (optJSONObject7 != null) {
                                                            yc2.b = optJSONObject7.toString();
                                                        }
                                                        JSONObject optJSONObject8 = optJSONObject6.optJSONObject("function");
                                                        if (optJSONObject8 != null) {
                                                            String a6 = C2760aD.a("name", optJSONObject8);
                                                            int length2 = a6.length();
                                                            StringBuilder sb = yc2.c;
                                                            if (length2 <= 0 || sb.length() != 0) {
                                                                a6 = null;
                                                            }
                                                            if (a6 != null) {
                                                                sb.append(a6);
                                                                try {
                                                                    InterfaceC0543Ff0 interfaceC0543Ff0 = c2760aD.a;
                                                                    if (interfaceC0543Ff0 != null) {
                                                                        interfaceC0543Ff0.l(a6);
                                                                    }
                                                                } catch (Throwable unused) {
                                                                }
                                                            }
                                                            yc2.d.append(C2760aD.a("arguments", optJSONObject8));
                                                        }
                                                    }
                                                    r13++;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            case 1:
                ((Boolean) obj2).getClass();
                return C0767Hj0.K(C0767Hj0.P, (X7) this.P, (String) obj, 1, ((C3233c6) this.Q).e, 0, false, 15000L, (InterfaceC0543Ff0) this.R, 48);
            case 2:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC3560dP.a((C4105fa) this.P, (C8115vc) this.Q, (InterfaceC0959Jf0) this.R, to, 0);
                }
                return C0589Fq2.a;
            case 3:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C8970z12 c8970z12 = (C8970z12) this.P;
                    if (c8970z12.k) {
                        to2.b0(1780654724);
                        RX2.c((InterfaceC0439Ef0) this.Q, null, false, null, null, null, null, null, null, EM.o, to2, 805306368, 510);
                        to2.r(false);
                    } else {
                        to2.b0(1780820171);
                        RX2.c(new C4424gr(c8970z12, (Context) this.R), null, false, null, null, null, null, null, null, EM.p, to2, 805306368, 510);
                        to2.r(false);
                    }
                }
                return C0589Fq2.a;
            case 4:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7547tL a7 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to3, 0);
                    int i10 = to3.P;
                    InterfaceC3431ct1 n = to3.n();
                    InterfaceC0216Cb1 h = CP0.h(to3, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to3.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo0);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, JO.f, a7);
                    YQ2.c(to3, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, to3, i10, c6060nO);
                    }
                    YQ2.c(to3, JO.d, h);
                    String g = p13.g(R.string.toolsui_browser_clear_cache, to3);
                    BrowserActivity browserActivity = (BrowserActivity) this.P;
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
                    OV0.c(g, new C7929us(browserActivity, interfaceC1367Nd1, 8), d.d(c9113zb1, 1.0f), null, false, 0L, to3, 384, 56);
                    AbstractC8216w03.a(to3, d.l(c9113zb1, X51.b));
                    String g2 = p13.g(R.string.toolsui_browser_clear_cookies, to3);
                    to3.b0(2110607816);
                    Object Q = to3.Q();
                    if (Q == OO.a) {
                        Q = new C3131bh(interfaceC1367Nd1, (InterfaceC1367Nd1) this.R, i4);
                        to3.l0(Q);
                    }
                    to3.r(false);
                    OV0.c(g2, (InterfaceC0439Ef0) Q, d.d(c9113zb1, 1.0f), null, false, 0L, to3, 432, 56);
                    to3.r(true);
                }
                return C0589Fq2.a;
            case 5:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to4.F()) {
                    to4.V();
                } else {
                    InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) this.R;
                    C5826mS c5826mS = (C5826mS) this.P;
                    AbstractC8825yS.a(c5826mS, (InterfaceC0216Cb1) this.Q, AbstractC1416Np2.o(1156688164, to4, new C3726e4(i5, interfaceC0543Ff02, c5826mS)), to4, 384);
                }
                return C0589Fq2.a;
            case 6:
                PW pw = (PW) obj;
                long j = ((JQ) obj2).a;
                if (JQ.i(j) == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.".toString());
                }
                HD0 hd0 = HD0.N;
                InterfaceC8669xp1 interfaceC8669xp1 = (InterfaceC8669xp1) this.P;
                int i11 = JQ.i(j) - pw.T(a.f(interfaceC8669xp1, hd0) + a.g(interfaceC8669xp1, hd0));
                InterfaceC2421Xh interfaceC2421Xh = (InterfaceC2421Xh) this.R;
                int T = pw.T(interfaceC2421Xh.b());
                int i12 = ((C2326Wj0) this.Q).a;
                int i13 = i11 - ((i12 - 1) * T);
                int i14 = i13 / i12;
                int i15 = i13 % i12;
                ArrayList arrayList = new ArrayList(i12);
                int i16 = 0;
                while (i16 < i12) {
                    arrayList.add(Integer.valueOf((i16 < i15 ? 1 : 0) + i14));
                    i16++;
                }
                int[] p0 = SK.p0(arrayList);
                int[] iArr = new int[p0.length];
                interfaceC2421Xh.i(pw, i11, p0, hd0, iArr);
                return new IE0(p0, iArr);
            case 7:
                return f(obj, obj2);
            case 8:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    to5.b0(2028891029);
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.P;
                    boolean g3 = to5.g(interfaceC0959Jf0);
                    Object Q2 = to5.Q();
                    if (g3 || Q2 == OO.a) {
                        Q2 = new C6508pB((L7) interfaceC0959Jf0, (InterfaceC1367Nd1) this.Q, (InterfaceC1367Nd1) this.R, i9);
                        to5.l0(Q2);
                    }
                    to5.r(false);
                    RX2.c((InterfaceC0439Ef0) Q2, null, false, null, null, null, null, null, null, AbstractC7555tN.k, to5, 805306368, 510);
                }
                return C0589Fq2.a;
            case 9:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    InterfaceC0216Cb1 e = FY2.e(c9113zb12, FY2.d(0, to6, 0, 1));
                    C7547tL a8 = AbstractC7047rL.a(AbstractC3385ci.g(6), C7363sb1.a0, to6, 6);
                    int i17 = to6.P;
                    InterfaceC3431ct1 n2 = to6.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to6, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z = to6.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to6.f0();
                    if (to6.O) {
                        to6.m(c0995Jo02);
                    } else {
                        to6.o0();
                    }
                    YQ2.c(to6, JO.f, a8);
                    YQ2.c(to6, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i17))) {
                        AbstractC4244g8.n(i17, to6, i17, c6060nO2);
                    }
                    YQ2.c(to6, JO.d, h2);
                    String g4 = p13.g(R.string.toolsui_home_manage_note, to6);
                    C1589Ph.a.a();
                    boolean z2 = z;
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to6, 0, 0, 65530);
                    to6.b0(-112116721);
                    for (C8720y12 c8720y12 : (List) this.P) {
                        Integer valueOf3 = Integer.valueOf(c8720y12.b);
                        C7486t52 c7486t52 = (C7486t52) this.Q;
                        Boolean bool = (Boolean) c7486t52.get(valueOf3);
                        boolean booleanValue = bool != null ? bool.booleanValue() : c8720y12.g;
                        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to6, i2);
                        int i18 = to6.P;
                        InterfaceC3431ct1 n3 = to6.n();
                        InterfaceC0216Cb1 h3 = CP0.h(to6, c9113zb12);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo03 = JO.b;
                        if (!z2) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to6.f0();
                        if (to6.O) {
                            to6.m(c0995Jo03);
                        } else {
                            to6.o0();
                        }
                        YQ2.c(to6, JO.f, b);
                        YQ2.c(to6, JO.e, n3);
                        C6060nO c6060nO3 = JO.g;
                        if (to6.O || !TX2.b(to6.Q(), Integer.valueOf(i18))) {
                            AbstractC4244g8.n(i18, to6, i18, c6060nO3);
                        }
                        YQ2.c(to6, JO.d, h3);
                        to6.b0(-725119416);
                        boolean g5 = to6.g(c7486t52) | to6.g(c8720y12);
                        Object Q3 = to6.Q();
                        C0767Hj0 c0767Hj0 = OO.a;
                        Object obj6 = Q3;
                        if (g5 || Q3 == c0767Hj0) {
                            C7977v31 c7977v31 = new C7977v31(c7486t52, c8720y12, 0);
                            to6.l0(c7977v31);
                            obj6 = c7977v31;
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff03 = (InterfaceC0543Ff0) obj6;
                        to6.r(false);
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        long j2 = C1589Ph.c().k;
                        c1589Ph.a();
                        boolean z3 = z2;
                        AbstractC6028nG.h(booleanValue, interfaceC0543Ff03, null, null, false, AbstractC5285kH2.e(j2, ZK.b(0.4f, C1589Ph.c().k), 0L, 0L, 0L, 0L, to6, 65532), null, to6, 0, 92);
                        AbstractC8216w03.a(to6, d.p(c9113zb12, 8));
                        Integer valueOf4 = Integer.valueOf(c8720y12.b);
                        C7486t52 c7486t522 = (C7486t52) this.R;
                        String str3 = (String) c7486t522.get(valueOf4);
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = str3;
                        C2895ak2 o = AbstractC5106jZ2.o(to6);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                        to6.b0(-725103737);
                        boolean g6 = to6.g(c7486t522) | to6.g(c8720y12);
                        Object Q4 = to6.Q();
                        if (g6 || Q4 == c0767Hj0) {
                            i = 1;
                            Q4 = new C7977v31(c7486t522, c8720y12, 1);
                            to6.l0(Q4);
                        } else {
                            i = 1;
                        }
                        to6.r(false);
                        AbstractC6028nG.i(str4, (InterfaceC0543Ff0) Q4, layoutWeightElement, booleanValue, false, null, AbstractC1416Np2.o(-433176318, to6, new C7727u31(c8720y12, i)), null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to6, 1572864, 12582912, 0, 1966000);
                        to6.r(true);
                        z2 = z3;
                        i2 = 48;
                    }
                    to6.r(false);
                    to6.r(true);
                }
                return C0589Fq2.a;
            case 10:
                C8970z12 c8970z122 = (C8970z12) this.Q;
                String str5 = c8970z122.a;
                C2723a32 c2723a32 = (C2723a32) this.P;
                c2723a32.getClass();
                K22 k22 = new K22((String) obj, r13);
                C3455cz1 c3455cz1 = c2723a32.b;
                c3455cz1.g(k22, str5);
                c2723a32.I();
                c3455cz1.g(new K22((String) obj2, true ? 1 : 0), c8970z122.a);
                c2723a32.I();
                ((InterfaceC1367Nd1) this.R).setValue(null);
                return C0589Fq2.a;
            case 11:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to7.F()) {
                    to7.V();
                } else {
                    InterfaceC0216Cb1 e2 = FY2.e(a.r(a.o((InterfaceC0216Cb1) this.P, 0.0f, W81.d, 1)), (C3816eQ1) this.Q);
                    C7547tL a9 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to7, 0);
                    int i19 = to7.P;
                    InterfaceC3431ct1 n4 = to7.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to7, e2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo04 = JO.b;
                    if (!(to7.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to7.f0();
                    if (to7.O) {
                        to7.m(c0995Jo04);
                    } else {
                        to7.o0();
                    }
                    YQ2.c(to7, JO.f, a9);
                    YQ2.c(to7, JO.e, n4);
                    C6060nO c6060nO4 = JO.g;
                    if (to7.O || !TX2.b(to7.Q(), Integer.valueOf(i19))) {
                        AbstractC4244g8.n(i19, to7, i19, c6060nO4);
                    }
                    YQ2.c(to7, JO.d, h4);
                    ((InterfaceC1063Kf0) this.R).i(C7797uL.a, to7, 6);
                    to7.r(true);
                }
                return C0589Fq2.a;
            case 12:
                String str6 = (String) obj;
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.P;
                AbstractC5285kH2.d((Context) this.Q, (InterfaceC1367Nd1) this.R, interfaceC1367Nd12, booleanValue2 ? AbstractC7835uU1.g((Set) interfaceC1367Nd12.getValue(), str6) : AbstractC7835uU1.d((Set) interfaceC1367Nd12.getValue(), str6));
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                C6682ps1 c6682ps1 = (C6682ps1) obj;
                long longValue = ((Number) obj2).longValue();
                C6428or1 c6428or1 = new C6428or1((C3924er1) this.R, r13);
                String str7 = (String) this.P;
                c6682ps1.b(longValue, c6428or1, str7);
                return new C1727Qp1(C1631Pr1.a((C1631Pr1) this.Q, c6682ps1, str7, longValue), Boolean.TRUE);
            case TYPE_ENUM_VALUE:
                C6682ps1 c6682ps12 = (C6682ps1) obj;
                long longValue2 = ((Number) obj2).longValue();
                C7108ra0 c7108ra0 = (C7108ra0) this.P;
                EnumC6109na0 a10 = c7108ra0.a(((C1631Pr1) this.Q).p);
                String str8 = (String) this.R;
                String str9 = c7108ra0.a;
                C6432os1 a11 = c6682ps12.a(str9);
                C6432os1 c6432os1 = (a11 != null ? a11.b : 0) == 2 ? a11 : null;
                LinkedHashMap linkedHashMap = c6682ps12.a;
                if (c6432os1 != null) {
                    int C = AbstractC8195vw.C(c6432os1.h);
                    c5392ki1 = C5642li1.a;
                    if (C != 5 && C != 6) {
                        if (C == 7) {
                            c5392ki1 = new C4891ii1(c6432os1.l, c6432os1.m);
                        } else if (C == 8) {
                            EnumC6109na0 enumC6109na0 = c6432os1.j;
                            if (enumC6109na0 == null) {
                                enumC6109na0 = EnumC6109na0.X;
                            }
                            if (enumC6109na0 != EnumC6109na0.j0) {
                                if (!enumC6109na0.O || enumC6109na0 == EnumC6109na0.f0) {
                                    c5392ki1 = new C5141ji1(enumC6109na0);
                                } else {
                                    if (AbstractC2396Xa2.p(str8)) {
                                        str8 = c6432os1.q;
                                    }
                                    C6432os1 a12 = C6432os1.a(c6432os1, 0L, null, null, 7, 0L, null, "", null, null, null, str8, longValue2, false, false, false, false, 5437823);
                                    String str10 = c6432os1.a;
                                    linkedHashMap.put(str10, a12);
                                    c5392ki1 = new C5392ki1(str10);
                                }
                            }
                        }
                    }
                } else {
                    if (AbstractC2396Xa2.p(str9)) {
                        str9 = AT0.e(longValue2, "in-");
                    }
                    linkedHashMap.put(str9, new C6432os1(str9, 2, c7108ra0.b, c7108ra0.c, c7108ra0.e, c7108ra0.d, c7108ra0.a, a10 == null ? 7 : 9, a10, c7108ra0.f, null, str8, longValue2, longValue2, 7912704));
                    c5392ki1 = a10 == null ? new C5392ki1(str9) : new C5141ji1(a10);
                }
                return new C1727Qp1(c5392ki1, Boolean.TRUE);
            case 15:
                long longValue3 = ((Number) obj2).longValue();
                C3673dr1 c3673dr1 = (C3673dr1) this.P;
                String I = C3841eW2.I(c3673dr1.b);
                long f = BU2.f(c3673dr1.d, 0L);
                String h5 = AbstractC8195vw.h((String) this.Q, 300);
                String str11 = (String) this.R;
                ((C6682ps1) obj).a.put(str11, new C6432os1(str11, 1, I, f, c3673dr1.c, null, null, 1, null, h5, c3673dr1.a, null, longValue3, longValue3, 7946080));
                return new C1727Qp1(C0589Fq2.a, Boolean.TRUE);
            case 16:
                long longValue4 = ((Number) obj).longValue();
                ((Number) obj2).longValue();
                long currentTimeMillis = System.currentTimeMillis();
                TG1 tg1 = (TG1) this.P;
                if (currentTimeMillis - tg1.N > 700) {
                    tg1.N = currentTimeMillis;
                    C1631Pr1 c1631Pr1 = (C1631Pr1) this.Q;
                    KX2.d(c1631Pr1.b, null, 0, new C1215Lr1(c1631Pr1, (String) this.R, longValue4, null), 3);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                RG1 rg1 = (RG1) this.P;
                float f2 = floatValue - rg1.N;
                FQ1 fq1 = (FQ1) this.Q;
                long g7 = fq1.g(fq1.c(f2));
                FQ1 fq12 = ((CQ1) this.R).a;
                rg1.N += fq1.c(fq1.f(FQ1.a(fq12, fq12.h, g7, 1)));
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to8 = (TO) obj;
                int intValue = ((Number) obj2).intValue() & 3;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (intValue == 2 && to8.F()) {
                    to8.V();
                } else {
                    C8827yS1 c8827yS1 = (C8827yS1) this.Q;
                    c8827yS1.getClass();
                    InterfaceC0216Cb1 interfaceC0216Cb1 = C9113zb1.b;
                    InterfaceC0216Cb1 a13 = androidx.compose.ui.input.key.a.a(AbstractC8372wd2.a(androidx.compose.foundation.d.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(androidx.compose.ui.layout.a.d(c8827yS1.d() ? AbstractC8372wd2.a(interfaceC0216Cb1, c0589Fq2, new C8577xS1(c8827yS1, new C2822aS1(c8827yS1, 3), null)) : interfaceC0216Cb1, new C3073bS1(c8827yS1, i4)), c8827yS1.h), new C3073bS1(c8827yS1, i5)), true, null), 8675309, new C5828mS1(new C3073bS1(c8827yS1, i6), null)), new C3073bS1(c8827yS1, i3));
                    if (c8827yS1.c() != null && c8827yS1.g()) {
                        WR1 e3 = c8827yS1.e();
                        if (!(e3 != null ? TX2.b(e3.a, e3.b) : true) && AbstractC2809aP0.a()) {
                            interfaceC0216Cb1 = CP0.a(interfaceC0216Cb1, new I4(c8827yS1, 23));
                        }
                    }
                    HZ2.b(((InterfaceC0216Cb1) this.P).k(a13.k(interfaceC0216Cb1)), AbstractC1416Np2.o(1375295262, to8, new C0176Br1(i8, (C5802mM) ((InterfaceC0959Jf0) this.R), c8827yS1)), to8, 48);
                }
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to9.F()) {
                    to9.V();
                } else {
                    InterfaceC0216Cb1 c = androidx.compose.ui.layout.a.c(C9113zb1.b, "Container");
                    W9 w9 = new W9(0, 1, InterfaceC1367Nd1.class, (InterfaceC1367Nd1) this.P, "value", "getValue()Ljava/lang/Object;");
                    float f3 = AbstractC7165ro1.a;
                    InterfaceC0216Cb1 c2 = androidx.compose.ui.draw.a.c(c, new C6916qo1(r13, w9, (InterfaceC8669xp1) this.Q));
                    I61 e4 = AbstractC5426kr.e(C7363sb1.O, true);
                    int i20 = to9.P;
                    InterfaceC3431ct1 n5 = to9.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to9, c2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo05 = JO.b;
                    if (!(to9.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to9.f0();
                    if (to9.O) {
                        to9.m(c0995Jo05);
                    } else {
                        to9.o0();
                    }
                    YQ2.c(to9, JO.f, e4);
                    YQ2.c(to9, JO.e, n5);
                    C6060nO c6060nO5 = JO.g;
                    if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i20))) {
                        AbstractC4244g8.n(i20, to9, i20, c6060nO5);
                    }
                    YQ2.c(to9, JO.d, h6);
                    ((InterfaceC0959Jf0) this.R).j(to9, 0);
                    to9.r(true);
                }
                return C0589Fq2.a;
            case 20:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    RX2.c(new C5241k62((InterfaceC0439Ef0) this.P, (Context) this.Q, (String) this.R, i7), null, false, null, null, null, null, null, null, AbstractC5560lO.a, to10, 805306368, 510);
                }
                return C0589Fq2.a;
            default:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    RX2.c((InterfaceC0439Ef0) this.P, null, (((Boolean) ((InterfaceC1367Nd1) this.Q).getValue()).booleanValue() || ((Boolean) ((InterfaceC1367Nd1) this.R).getValue()).booleanValue()) ? false : true, null, null, null, null, null, null, AbstractC6560pO.k, to11, 805306368, 506);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L7(Object obj, Object obj2, Object obj3, int i) {
        super(2);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }
}
