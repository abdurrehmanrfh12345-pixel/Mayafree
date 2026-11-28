package defpackage;

import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.LinearLayout;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class I extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(Object obj, int i) {
        super(1);
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x03c3, code lost:
    
        if (r8 != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x03f2, code lost:
    
        if (r9 != false) goto L186;
     */
    /* JADX WARN: Removed duplicated region for block: B:309:0x07b5  */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        Object rk1;
        C1727Qp1 c1727Qp1;
        String str;
        C1725Qp c1725Qp;
        int i;
        C4526hF2 c4526hF2;
        float f;
        long C;
        boolean z;
        Object value;
        int i2 = -1;
        int i3 = 0;
        boolean z2 = false;
        r9 = false;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.O) {
            case 0:
                return obj == ((J) this.P) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC4210g0 abstractC4210g0 = (AbstractC4210g0) this.P;
                abstractC4210g0.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == abstractC4210g0 ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value2 = entry.getValue();
                sb.append(value2 != abstractC4210g0 ? String.valueOf(value2) : "(this Map)");
                return sb.toString();
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) ((C6484p5) this.P).f;
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(bool);
                }
                return C0589Fq2.a;
            case 3:
                int intValue = ((Number) obj).intValue();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = ((C6983r5) this.P).b(intValue);
                return layoutParams;
            case 4:
                String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X(":", AbstractC1564Pa2.s0((String) obj).toString())).toString();
                if (AbstractC2396Xa2.u(obj2, "maya_plan", false)) {
                    try {
                        rk1 = new JSONObject(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("maya_plan", obj2)).toString());
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    JSONObject jSONObject = (JSONObject) rk1;
                    if (jSONObject != null) {
                        Double p = AS2.p(jSONObject.opt("daily_pct"));
                        Double p2 = AS2.p(jSONObject.opt("weekly_pct"));
                        if (p != null || p2 != null) {
                            c1727Qp1 = new C1727Qp1(p, p2);
                            if (c1727Qp1 != null) {
                                ((C1543Ov1) ((O7) this.P).e).d((Double) c1727Qp1.N, (Double) c1727Qp1.O);
                            }
                            return C0589Fq2.a;
                        }
                    }
                }
                c1727Qp1 = null;
                if (c1727Qp1 != null) {
                }
                return C0589Fq2.a;
            case 5:
                T8 t8 = (T8) obj;
                if (t8.q()) {
                    if (t8.c().b) {
                        t8.p();
                    }
                    Iterator it = t8.c().i.entrySet().iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        VD0 vd0 = (VD0) this.P;
                        if (hasNext) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            VD0.a(vd0, (C0683Go0) entry2.getKey(), ((Number) entry2.getValue()).intValue(), t8.l());
                        } else {
                            for (AbstractC8883yg1 abstractC8883yg1 = t8.l().b0; !abstractC8883yg1.equals(vd0.a.l()); abstractC8883yg1 = abstractC8883yg1.b0) {
                                for (C0683Go0 c0683Go0 : vd0.c(abstractC8883yg1).keySet()) {
                                    VD0.a(vd0, c0683Go0, vd0.d(abstractC8883yg1, c0683Go0), abstractC8883yg1);
                                }
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            case 6:
                return new O2((CY) this.P, 1);
            case 7:
                ((C6332oT1) obj).f(AbstractC6328oS1.c, new C6078nS1(EnumC2230Vl0.N, ((InterfaceC9141zi1) this.P).a(), 2, true));
                return C0589Fq2.a;
            case 8:
                ((UD0) this.P).X((PW) obj);
                return C0589Fq2.a;
            case 9:
                J92 j92 = (J92) ((C3115bd) this.P).d.e(obj);
                return new C0411Dy0(j92 != null ? ((C0411Dy0) j92.getValue()).a : 0L);
            case 10:
                C6668pp c6668pp = (C6668pp) obj;
                C6986r52 c6986r52 = (C6986r52) this.P;
                Iterator it2 = c6986r52.iterator();
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) it2;
                    boolean hasNext2 = c7910un0.hasNext();
                    str = c6668pp.a;
                    if (hasNext2) {
                        if (TX2.b(((C6668pp) c7910un0.next()).a, str)) {
                            i2 = i3;
                        } else {
                            i3++;
                        }
                    }
                }
                if (i2 < 0) {
                    c6986r52.add(c6668pp);
                } else {
                    String str2 = c6668pp.b;
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = ((C6668pp) c6986r52.get(i2)).b;
                    }
                    c6986r52.set(i2, new C6668pp(str, c6668pp.c, str2));
                }
                return C0589Fq2.a;
            case 11:
                C3934eu c3934eu = (C3934eu) obj;
                C0690Gq c0690Gq = (C0690Gq) this.P;
                if (c3934eu.a() * c0690Gq.d0 < 0.0f || C5716m02.c(c3934eu.N.d()) <= 0.0f) {
                    return c3934eu.b(C2908ao.S);
                }
                float f2 = 2;
                float min = Math.min(LZ.a(c0690Gq.d0, 0.0f) ? 1.0f : (float) Math.ceil(c3934eu.a() * c0690Gq.d0), (float) Math.ceil(C5716m02.c(c3934eu.N.d()) / f2));
                float f3 = min / f2;
                long a = HO2.a(f3, f3);
                long a2 = KZ2.a(C5716m02.d(c3934eu.N.d()) - min, C5716m02.b(c3934eu.N.d()) - min);
                float f4 = min * f2;
                boolean z5 = f4 > C5716m02.c(c3934eu.N.d());
                AbstractC3661do1 j = c0690Gq.f0.j(c3934eu.N.d(), c3934eu.N.getLayoutDirection(), c3934eu);
                if (!(j instanceof C2910ao1)) {
                    if (!(j instanceof C3411co1)) {
                        if (!(j instanceof C3161bo1)) {
                            throw new RuntimeException();
                        }
                        AbstractC1321Ms abstractC1321Ms = c0690Gq.e0;
                        if (z5) {
                            a = 0;
                        }
                        if (z5) {
                            a2 = c3934eu.N.d();
                        }
                        return c3934eu.b(new C0378Dq(abstractC1321Ms, a, a2, z5 ? C1770Ra0.a : new C2500Ya2(min, 0.0f, 0, 0, null, 30), 0));
                    }
                    AbstractC1321Ms abstractC1321Ms2 = c0690Gq.e0;
                    C5804mM1 c5804mM1 = ((C3411co1) j).a;
                    if (SX2.c(c5804mM1)) {
                        return c3934eu.b(new C0586Fq(z5, abstractC1321Ms2, c5804mM1.e, f3, min, a, a2, new C2500Ya2(min, 0.0f, 0, 0, null, 30)));
                    }
                    if (c0690Gq.c0 == null) {
                        c0690Gq.c0 = new C0274Cq();
                    }
                    C0274Cq c0274Cq = c0690Gq.c0;
                    InterfaceC5424kq1 interfaceC5424kq1 = c0274Cq.d;
                    InterfaceC5424kq1 interfaceC5424kq12 = interfaceC5424kq1;
                    if (interfaceC5424kq1 == null) {
                        C0526Fb a3 = TS2.a();
                        c0274Cq.d = a3;
                        interfaceC5424kq12 = a3;
                    }
                    C0526Fb c0526Fb = (C0526Fb) interfaceC5424kq12;
                    c0526Fb.k();
                    InterfaceC5424kq1.c(c0526Fb, c5804mM1);
                    if (!z5) {
                        InterfaceC5424kq1 a4 = TS2.a();
                        InterfaceC5424kq1.c(a4, new C5804mM1(min, min, c5804mM1.b() - min, c5804mM1.a() - min, BX2.f(min, c5804mM1.e), BX2.f(min, c5804mM1.f), BX2.f(min, c5804mM1.g), BX2.f(min, c5804mM1.h)));
                        c0526Fb.j(c0526Fb, a4, 0);
                    }
                    return c3934eu.b(new C1(17, c0526Fb, abstractC1321Ms2));
                }
                AbstractC1321Ms abstractC1321Ms3 = c0690Gq.e0;
                C2910ao1 c2910ao1 = (C2910ao1) j;
                if (z5) {
                    return c3934eu.b(new C1(16, c2910ao1, abstractC1321Ms3));
                }
                if (abstractC1321Ms3 instanceof L62) {
                    long j2 = ((L62) abstractC1321Ms3).a;
                    c1725Qp = new C1725Qp(j2, 5, Build.VERSION.SDK_INT >= 29 ? C1829Rp.a.a(j2, 5) : new PorterDuffColorFilter(AbstractC5216k03.j(j2), AbstractC8078vS2.d(5)));
                    i = 1;
                } else {
                    c1725Qp = null;
                    i = 0;
                }
                InterfaceC5424kq1 interfaceC5424kq13 = c2910ao1.a;
                WF1 g = ((C0526Fb) interfaceC5424kq13).g();
                if (c0690Gq.c0 == null) {
                    c0690Gq.c0 = new C0274Cq();
                }
                C0274Cq c0274Cq2 = c0690Gq.c0;
                InterfaceC5424kq1 interfaceC5424kq14 = c0274Cq2.d;
                if (interfaceC5424kq14 == null) {
                    interfaceC5424kq14 = TS2.a();
                    c0274Cq2.d = interfaceC5424kq14;
                }
                InterfaceC5424kq1 interfaceC5424kq15 = interfaceC5424kq14;
                C0526Fb c0526Fb2 = (C0526Fb) interfaceC5424kq15;
                c0526Fb2.k();
                InterfaceC5424kq1.b(interfaceC5424kq15, g);
                c0526Fb2.j(c0526Fb2, interfaceC5424kq13, 0);
                ?? obj3 = new Object();
                long a5 = OX2.a((int) Math.ceil(g.g()), (int) Math.ceil(g.d()));
                C0274Cq c0274Cq3 = c0690Gq.c0;
                C4109fb c4109fb = c0274Cq3.a;
                InterfaceC2489Xy interfaceC2489Xy = c0274Cq3.b;
                C2674Zs0 c2674Zs0 = c4109fb != null ? new C2674Zs0(c4109fb.a()) : null;
                if (!(c2674Zs0 == null ? false : C2674Zs0.a(c2674Zs0.a, 0))) {
                    C2674Zs0 c2674Zs02 = c4109fb != null ? new C2674Zs0(c4109fb.a()) : null;
                    if (!(c2674Zs02 instanceof C2674Zs0) || i != c2674Zs02.a) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                }
                z4 = true;
                if (c4109fb != null && interfaceC2489Xy != null) {
                    float d = C5716m02.d(c3934eu.N.d());
                    Bitmap bitmap = c4109fb.a;
                    if (d <= bitmap.getWidth()) {
                        if (C5716m02.b(c3934eu.N.d()) <= bitmap.getHeight()) {
                        }
                    }
                }
                c4109fb = PU2.b((int) (a5 >> 32), (int) (a5 & 4294967295L), i);
                c0274Cq3.a = c4109fb;
                interfaceC2489Xy = EY2.a(c4109fb);
                c0274Cq3.b = interfaceC2489Xy;
                C4109fb c4109fb2 = c4109fb;
                InterfaceC2489Xy interfaceC2489Xy2 = interfaceC2489Xy;
                C3954ez c3954ez = c0274Cq3.c;
                if (c3954ez == null) {
                    c3954ez = new C3954ez();
                    c0274Cq3.c = c3954ez;
                }
                long c = OX2.c(a5);
                HD0 layoutDirection = c3934eu.N.getLayoutDirection();
                C3703dz c3703dz = c3954ez.N;
                PW pw = c3703dz.a;
                HD0 hd0 = c3703dz.b;
                InterfaceC2489Xy interfaceC2489Xy3 = c3703dz.c;
                long j3 = c3703dz.d;
                c3703dz.a = c3934eu;
                c3703dz.b = layoutDirection;
                c3703dz.c = interfaceC2489Xy2;
                c3703dz.d = c;
                interfaceC2489Xy2.o();
                InterfaceC2712a10.b0(c3954ez, ZK.b, 0L, c, 0.0f, null, 58);
                float f5 = -g.a;
                float f6 = -g.b;
                C4526hF2 c4526hF22 = c3954ez.O;
                ((CP) c4526hF22.O).F(f5, f6);
                try {
                    try {
                        InterfaceC2712a10.j(c3954ez, c2910ao1.a, abstractC1321Ms3, 0.0f, new C2500Ya2(f4, 0.0f, 0, 0, null, 30), 52);
                        float f7 = 1;
                        float d2 = (C5716m02.d(c3954ez.d()) + f7) / C5716m02.d(c3954ez.d());
                        float b = (C5716m02.b(c3954ez.d()) + f7) / C5716m02.b(c3954ez.d());
                        long Y = c3954ez.Y();
                        C = c4526hF22.C();
                        c4526hF22.t().o();
                        c4526hF2 = c4526hF22;
                        try {
                            ((CP) c4526hF2.O).C(d2, b, Y);
                            InterfaceC2712a10.j(c3954ez, interfaceC5424kq15, abstractC1321Ms3, 0.0f, null, 28);
                        } catch (Throwable th2) {
                            f = f6;
                            try {
                                c4526hF2.t().k();
                                c4526hF2.U(C);
                                throw th2;
                            } catch (Throwable th3) {
                                th = th3;
                                ((CP) c4526hF2.O).F(-f5, -f);
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        c4526hF2 = c4526hF22;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    c4526hF2 = c4526hF22;
                    f = f6;
                }
                try {
                    c4526hF2.t().k();
                    c4526hF2.U(C);
                    ((CP) c4526hF2.O).F(-f5, -f6);
                    interfaceC2489Xy2.k();
                    c3703dz.a = pw;
                    c3703dz.b = hd0;
                    c3703dz.c = interfaceC2489Xy3;
                    c3703dz.d = j3;
                    c4109fb2.a.prepareToDraw();
                    obj3.N = c4109fb2;
                    return c3934eu.b(new C0482Eq(g, (UG1) obj3, a5, c1725Qp));
                } catch (Throwable th6) {
                    th = th6;
                    f = f6;
                    ((CP) c4526hF2.O).F(-f5, -f);
                    throw th;
                }
            case 12:
                WebView webView = (WebView) this.P;
                ViewParent parent = webView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                return webView;
            case TYPE_UINT32_VALUE:
                Set set = BrowserActivity.p0;
                BrowserActivity browserActivity = (BrowserActivity) this.P;
                C8679xs u = browserActivity.u();
                WebView webView2 = u != null ? u.e : null;
                if (webView2 == null || !webView2.canGoBack()) {
                    browserActivity.finish();
                } else {
                    webView2.goBack();
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                C7158rm2 c7158rm2 = (C7158rm2) obj;
                ((C8408wm2) ((InterfaceC0439Ef0) ((WB) this.P).c).a()).getClass();
                String str3 = c7158rm2.c;
                String g2 = AbstractC2396Xa2.p(str3) ? "(no parameters)" : AbstractC1815Rl1.g("(", str3, ")");
                String p0 = AbstractC1564Pa2.p0(180, c7158rm2.b);
                StringBuilder sb2 = new StringBuilder();
                AbstractC3637di0.o(sb2, c7158rm2.a, " ", g2, " — ");
                sb2.append(p0);
                return sb2.toString();
            case 15:
                long j4 = ((C7891ui1) obj).a;
                MG mg = (MG) this.P;
                if (mg.g0) {
                    mg.h0.a();
                }
                return C0589Fq2.a;
            case 16:
                C7619td c7619td = (C7619td) obj;
                float f8 = c7619td.b;
                if (f8 < 0.0f) {
                    f8 = 0.0f;
                }
                if (f8 > 1.0f) {
                    f8 = 1.0f;
                }
                float f9 = c7619td.c;
                if (f9 < -0.5f) {
                    f9 = -0.5f;
                }
                if (f9 > 0.5f) {
                    f9 = 0.5f;
                }
                float f10 = c7619td.d;
                float f11 = f10 >= -0.5f ? f10 : -0.5f;
                float f12 = f11 <= 0.5f ? f11 : 0.5f;
                float f13 = c7619td.a;
                float f14 = f13 >= 0.0f ? f13 : 0.0f;
                return new ZK(ZK.a(AbstractC5216k03.a(f8, f9, f12, f14 <= 1.0f ? f14 : 1.0f, C6048nL.t), (AbstractC5047jL) this.P));
            case TYPE_SINT32_VALUE:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.P).cancel();
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                ((C8575xS) this.P).a.setValue(new C8075vS(((C7891ui1) obj).a));
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Throwable th7 = (Throwable) obj;
                C4838iV c4838iV = (C4838iV) this.P;
                if (th7 != null) {
                    c4838iV.T.G(new C2602Za0(th7));
                }
                if (c4838iV.V.O != q13.c0) {
                    ((C1595Pi1) c4838iV.V.getValue()).close();
                }
                return C0589Fq2.a;
            case 20:
                EnumC6735q50 enumC6735q50 = (EnumC6735q50) obj;
                I50 i50 = ((HX) this.P).b;
                if (i50.c()) {
                    if (i50.a.getBoolean(enumC6735q50.N, enumC6735q50.Q)) {
                        z3 = true;
                    }
                }
                return Boolean.valueOf(z3);
            case 21:
                C4462h00 c4462h00 = (C4462h00) obj;
                if (!c4462h00.N.Z) {
                    return EnumC2660Zo2.O;
                }
                C4462h00 c4462h002 = c4462h00.b0;
                EnumC2660Zo2 enumC2660Zo2 = EnumC2660Zo2.N;
                if (c4462h002 != null) {
                    I i4 = new I((C4804iM1) this.P, 21);
                    if (i4.l(c4462h002) == enumC2660Zo2) {
                        RP2.f(c4462h002, i4);
                    }
                }
                c4462h00.b0 = null;
                c4462h00.a0 = null;
                return enumC2660Zo2;
            case 22:
                ((C5735m50) this.P).getClass();
                return C5735m50.c((C3731e50) obj);
            case 23:
                String str4 = (String) obj;
                M92 m92 = ((C6458oz) this.P).h;
                do {
                    value = m92.getValue();
                } while (!m92.h(value, C8707xz.a((C8707xz) value, null, 0, 0, 0.0f, false, null, null, str4, 127)));
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((C5251k90) this.P).getClass();
                return C5251k90.g((C70) obj);
            case 25:
                return Boolean.valueOf(((V90) obj).a == ((V90) this.P).a);
            case 26:
                C4369gd0 c4369gd0 = (C4369gd0) obj;
                String lowerCase = (c4369gd0.b + " " + c4369gd0.c).toLowerCase(Locale.ROOT);
                String[] strArr = (String[]) this.P;
                int length = strArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 < length) {
                        if (AbstractC1564Pa2.x(lowerCase, strArr[i5], false)) {
                            z2 = true;
                        } else {
                            i5++;
                        }
                    }
                }
                return Boolean.valueOf(z2);
            case 27:
                C2456Xp2 c2456Xp2 = (C2456Xp2) obj;
                return ((C0327Dd0) this.P).a(new C2456Xp2(null, c2456Xp2.b, c2456Xp2.c, c2456Xp2.d, c2456Xp2.e)).getValue();
            case 28:
                boolean compareAndSet = AbstractC8644xj0.b.compareAndSet(false, true);
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (compareAndSet) {
                    ((InterfaceC5262kC) this.P).o(c0589Fq2);
                }
                return c0589Fq2;
            default:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                InterfaceC2489Xy t = interfaceC2712a10.F().t();
                InterfaceC0959Jf0 interfaceC0959Jf0 = ((C1390Nj0) this.P).Q;
                if (interfaceC0959Jf0 != null) {
                    interfaceC0959Jf0.j(t, (C1183Lj0) interfaceC2712a10.F().P);
                }
                return C0589Fq2.a;
        }
    }
}
