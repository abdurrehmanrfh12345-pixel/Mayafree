package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class GR0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GR0(C5908mm1 c5908mm1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(0);
        this.O = 12;
        this.P = c5908mm1;
        this.R = interfaceC0439Ef0;
        this.Q = interfaceC1367Nd1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x008b, code lost:
    
        if (r0.equals("liked") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a4, code lost:
    
        r0 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        if (r0.equals("unlike") == false) goto L31;
     */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object value;
        ArrayList arrayList;
        String n;
        C0894Ip c0894Ip;
        Boolean bool;
        int i = 2;
        switch (this.O) {
            case 0:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.C((Context) this.P, AbstractC1815Rl1.g("content calendar me \"", ((C7571tR) this.Q).b(), "\" wala poora likho"));
                ((InterfaceC0439Ef0) this.R).a();
                return C0589Fq2.a;
            case 1:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new UR0((C5671lp2) this.Q, (C4168fp2) this.R, null), 3);
                return C0589Fq2.a;
            case 2:
                KX2.d((InterfaceC7329sT) this.Q, null, 0, new C5084jU0((C5218k10) this.R, null), 3);
                MV0 mv0 = MV0.a;
                MV0.k((Context) this.P, null);
                return C0589Fq2.a;
            case 3:
                ((C2360Wr2) this.P).g("offer put off via=dialog");
                ((C2663Zp1) this.Q).i(((C0801Hr2) this.R).a);
                return C0589Fq2.a;
            case 4:
                C5610la1 c5610la1 = (C5610la1) this.Q;
                C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("report", c5610la1.b), new C1727Qp1("lang", (String) this.R), new C1727Qp1("outcome", c5610la1.a == EnumC2390Wz0.N ? "poora ho gaya" : "beech me ruk gaya")};
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                ((MayaForegroundService) this.P).getClass();
                return MayaForegroundService.r2("serviceMissionReport", c1727Qp1Arr);
            case 5:
                C2723a32 c2723a32 = (C2723a32) this.Q;
                String str = ((C8970z12) this.R).a;
                C8970z12 e = c2723a32.b.e(str);
                if (e != null && (n = C2723a32.n(e)) != null) {
                    C1621Pp t = c2723a32.t();
                    String a = C6089nV0.a(n);
                    if (a != null && (c0894Ip = (C0894Ip) t.e.get(a)) != null) {
                        c0894Ip.c();
                    }
                }
                C3455cz1 c3455cz1 = c2723a32.b;
                synchronized (c3455cz1.c) {
                    List f = c3455cz1.f();
                    if (YK.y(f, new K22(str, i))) {
                        c3455cz1.j(f);
                    }
                }
                String lowerCase = str.toLowerCase(Locale.ROOT);
                c2723a32.n.remove(lowerCase);
                c2723a32.o.remove(lowerCase);
                c2723a32.s.remove(lowerCase);
                c2723a32.t.remove(lowerCase);
                c2723a32.p.remove(lowerCase);
                c2723a32.q.remove(lowerCase);
                c2723a32.r.remove(lowerCase);
                c2723a32.u.remove(lowerCase);
                c2723a32.I();
                c2723a32.u().i();
                M92 m92 = c2723a32.g;
                do {
                    value = m92.getValue();
                    List<C6100nY> list = (List) value;
                    arrayList = new ArrayList(UK.t(list, 10));
                    for (C6100nY c6100nY : list) {
                        if (AbstractC2396Xa2.o(c6100nY.a.a, str)) {
                            c6100nY = C6100nY.a(c6100nY, false);
                        }
                        arrayList.add(c6100nY);
                    }
                } while (!m92.h(value, arrayList));
                Context context = (Context) this.P;
                L03.h(context, AbstractC8320wQ2.h(context, R.string.toolsui_home_removed, ((C8970z12) this.R).b()));
                return C0589Fq2.a;
            case 6:
                EnumC0135Bh0 enumC0135Bh0 = EnumC0135Bh0.Q;
                return new C0031Ah0((String) this.P, "gemini-3.8-flash-lite-tts", (String) this.Q, (String) this.R);
            case 7:
                IY1 iy1 = (IY1) this.P;
                if (((Boolean) ((InterfaceC0543Ff0) iy1.c.d).l(JY1.N)).booleanValue()) {
                    KX2.d((InterfaceC7329sT) this.Q, null, 0, new C3610db1(iy1, null), 3).V(new C3860eb1(iy1, (InterfaceC0439Ef0) this.R, 0));
                }
                return C0589Fq2.a;
            case 8:
                if (((Boolean) ((InterfaceC0543Ff0) ((IY1) this.P).c.d).l(JY1.O)).booleanValue()) {
                    KX2.d((InterfaceC7329sT) this.Q, null, 0, new C4613hb1((IY1) this.R, null), 3);
                }
                return Boolean.TRUE;
            case 9:
                TK1 tk1 = AbstractC8883yg1.t0;
                ((AbstractC8883yg1) this.P).T0((InterfaceC2489Xy) this.Q, (C1183Lj0) this.R);
                return C0589Fq2.a;
            case 10:
                String str2 = ((C2419Xg1) this.R).a;
                ((C4887ih1) this.P).getClass();
                AccessibilityNodeInfo f2 = C4887ih1.f((MayaAccessibilityService) this.Q, str2);
                if (f2 == null) {
                    return null;
                }
                CharSequence text = f2.getText();
                if (text == null || AbstractC2396Xa2.p(text)) {
                    return f2;
                }
                return null;
            case 11:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C2007Th1((C4265gD0) this.Q, (SC0) this.R, null), 3);
                return C0589Fq2.a;
            case 12:
                if (((C5908mm1) this.P) != null) {
                    ((InterfaceC1367Nd1) this.Q).setValue(null);
                } else {
                    ((InterfaceC0439Ef0) this.R).a();
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                C0556Fi1 c0556Fi1 = ((C1839Rr1) this.P).a;
                String g = AbstractC1815Rl1.g("/files/", ((C7108ra0) this.Q).a, "/data");
                C6053nM0 c6053nM0 = (C6053nM0) this.R;
                StringBuilder f3 = AbstractC8232w42.f(c6053nM0.N, "bytes=", "-");
                f3.append(c6053nM0.O);
                return WP2.a(c0556Fi1, "GET", g, null, null, Collections.singletonMap("Range", f3.toString()), 12);
            case TYPE_ENUM_VALUE:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C0180Bs1((C5682ls1) this.Q, (C3677ds1) this.R, null), 3);
                return C0589Fq2.a;
            case 15:
                C3706dz2 c3706dz2 = C3706dz2.a;
                Context context2 = (Context) this.P;
                EnumC4208fz2 enumC4208fz2 = (EnumC4208fz2) this.Q;
                c3706dz2.d(context2, enumC4208fz2, C3706dz2.a(context2, enumC4208fz2), "permissions");
                C2663Zp1 c2663Zp1 = (C2663Zp1) this.R;
                AbstractC7074rR2.s(c2663Zp1.h() + 1, c2663Zp1);
                return C0589Fq2.a;
            case 16:
                File file = W5.a;
                W5.c("AVATAR home videoFailed -> orb char=" + ((C6906qm) this.P).a + " clips=" + ((Set) this.Q).size());
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                return ((C2756aC) this.P).b.b(((W2) this.R).i.d, ((C8656xm0) this.Q).a());
            case TYPE_SINT64_VALUE:
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) this.P;
                boolean z = TX2.b(mayaAccessibilityService.k(), (String) this.Q) && mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 4)).size() >= 3;
                SG1 sg1 = (SG1) this.R;
                int i2 = z ? sg1.N + 1 : 0;
                sg1.N = i2;
                if (i2 >= 3) {
                    return Boolean.TRUE;
                }
                return null;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((IG1) this.P).getClass();
                if (IG1.p((MayaAccessibilityService) this.Q, (C4278gG1) this.R)) {
                    return Boolean.TRUE;
                }
                return null;
            case 20:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new UN1((InterfaceC1367Nd1) ((J92) this.Q), (InterfaceC1367Nd1) this.R, null), 3);
                return C0589Fq2.a;
            case 21:
                ((InterfaceC1367Nd1) this.R).setValue(null);
                AbstractC5463l0 abstractC5463l0 = ((C6986r52) this.P).h().c;
                if (true ^ abstractC5463l0.isEmpty()) {
                    ((InterfaceC0543Ff0) this.Q).l(abstractC5463l0);
                }
                return C0589Fq2.a;
            case 22:
                ((InterfaceC1367Nd1) this.R).setValue(H30.N);
                KX2.d((InterfaceC7329sT) this.Q, AbstractC7349sY.b, 0, new UW1((Context) this.P, null), 2);
                return C0589Fq2.a;
            case 23:
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
                String str3 = (String) interfaceC1367Nd1.getValue();
                C6719q10 c6719q10 = (C6719q10) this.P;
                c6719q10.c(str3);
                interfaceC1367Nd1.setValue(c6719q10.d());
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                if (((AtomicBoolean) this.Q).compareAndSet(false, true)) {
                    AS as = AbstractC2102Uf0.a;
                    AbstractC2102Uf0.b((Context) this.P, "KEYGUIDE skipped from=wizard");
                    ((InterfaceC0439Ef0) this.R).a();
                }
                return C0589Fq2.a;
            case 25:
                String str4 = ((U51) this.Q).e;
                Context context3 = (Context) this.P;
                if (!AbstractC5466l02.k(context3, str4)) {
                    AbstractC5466l02.g(context3, (String) this.R);
                }
                return C0589Fq2.a;
            case 26:
                String str5 = ((C8605xZ1) ((BZ1) this.Q)).a.e;
                Context context4 = (Context) this.P;
                if (!AbstractC5466l02.k(context4, str5)) {
                    AbstractC5466l02.g(context4, (String) this.R);
                }
                return C0589Fq2.a;
            case 27:
                String str6 = ((C6965r02) this.Q).a;
                B02 b02 = (B02) this.P;
                b02.o(str6);
                ((InterfaceC1367Nd1) this.R).setValue(b02.a());
                return C0589Fq2.a;
            case 28:
                C1937Sq c1937Sq = (C1937Sq) this.R;
                String str7 = (String) this.Q;
                MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) this.P;
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) SK.M(mayaAccessibilityService2.i(new C3721e22(str7, mayaAccessibilityService2, c1937Sq)));
                if (accessibilityNodeInfo == null) {
                    return null;
                }
                try {
                    accessibilityNodeInfo.refresh();
                } catch (Throwable unused) {
                }
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                String obj = contentDescription != null ? contentDescription.toString() : null;
                if (obj == null) {
                    obj = "";
                }
                String lowerCase2 = AbstractC1564Pa2.s0(obj).toString().toLowerCase(Locale.ROOT);
                int hashCode = lowerCase2.hashCode();
                if (hashCode == -840447568) {
                    break;
                } else {
                    if (hashCode != 3321751) {
                        if (hashCode == 102974381) {
                            break;
                        }
                    } else if (lowerCase2.equals("like")) {
                        bool = Boolean.FALSE;
                    }
                    bool = null;
                }
                if (bool == null || !bool.booleanValue()) {
                    return null;
                }
                return bool;
            default:
                EnumC7197rw1 enumC7197rw1 = (EnumC7197rw1) this.P;
                ((InterfaceC1367Nd1) this.R).setValue(enumC7197rw1.name());
                ((C3737e62) this.Q).a.edit().putString("default_platform", enumC7197rw1.name()).apply();
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GR0(MayaAccessibilityService mayaAccessibilityService, String str, C1937Sq c1937Sq, W52 w52) {
        super(0);
        this.O = 28;
        this.P = mayaAccessibilityService;
        this.Q = str;
        this.R = c1937Sq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GR0(Object obj, Context context, Object obj2, int i) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.P = context;
        this.R = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GR0(Object obj, Object obj2, Context context, int i) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GR0(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }
}
