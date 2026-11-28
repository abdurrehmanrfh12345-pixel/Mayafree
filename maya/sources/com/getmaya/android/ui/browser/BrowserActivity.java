package com.getmaya.android.ui.browser;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import defpackage.AT0;
import defpackage.AbstractActivityC3798eM;
import defpackage.AbstractC1217Ls;
import defpackage.AbstractC1416Np2;
import defpackage.AbstractC2020Tk2;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC2628Zg2;
import defpackage.AbstractC3082bU2;
import defpackage.AbstractC3385ci;
import defpackage.AbstractC3560dP;
import defpackage.AbstractC4049fM;
import defpackage.AbstractC4244g8;
import defpackage.AbstractC4510hB2;
import defpackage.AbstractC5106jZ2;
import defpackage.AbstractC5426kr;
import defpackage.AbstractC5894mj;
import defpackage.AbstractC6028nG;
import defpackage.AbstractC6217o03;
import defpackage.AbstractC6304oM1;
import defpackage.AbstractC6454oy;
import defpackage.AbstractC6793qJ2;
import defpackage.AbstractC6832qT1;
import defpackage.AbstractC7047rL;
import defpackage.AbstractC7216s03;
import defpackage.AbstractC7338sV0;
import defpackage.AbstractC7517tD1;
import defpackage.AbstractC7578tS2;
import defpackage.AbstractC7792uJ2;
import defpackage.AbstractC7835uU1;
import defpackage.AbstractC8320wQ2;
import defpackage.AbstractC8553xM1;
import defpackage.AbstractC8611xb;
import defpackage.AbstractC8936yt2;
import defpackage.AbstractC9098zX2;
import defpackage.BU2;
import defpackage.BX2;
import defpackage.C0021Ae2;
import defpackage.C0178Bs;
import defpackage.C0589Fq2;
import defpackage.C0622Fz;
import defpackage.C0698Gs;
import defpackage.C0767Hj0;
import defpackage.C0995Jo0;
import defpackage.C1;
import defpackage.C1010Js;
import defpackage.C1114Ks;
import defpackage.C1466Oc0;
import defpackage.C1589Ph;
import defpackage.C1727Qp1;
import defpackage.C1750Qv0;
import defpackage.C1779Rc1;
import defpackage.C1854Rv0;
import defpackage.C2237Vn;
import defpackage.C2449Xo;
import defpackage.C2657Zo;
import defpackage.C2975b4;
import defpackage.C3370ce0;
import defpackage.C3419cq1;
import defpackage.C3671dr;
import defpackage.C3841eW2;
import defpackage.C4224g3;
import defpackage.C5105jZ1;
import defpackage.C5234k5;
import defpackage.C5276kF1;
import defpackage.C5513lC0;
import defpackage.C5726m3;
import defpackage.C5802mM;
import defpackage.C6013nC0;
import defpackage.C6060nO;
import defpackage.C6246o8;
import defpackage.C6425oq2;
import defpackage.C6430os;
import defpackage.C6534pH1;
import defpackage.C6655pl2;
import defpackage.C6680ps;
import defpackage.C6839qV0;
import defpackage.C6930qs;
import defpackage.C6986r52;
import defpackage.C7088rV0;
import defpackage.C7179rs;
import defpackage.C7211s;
import defpackage.C7225s3;
import defpackage.C7363sb1;
import defpackage.C7429ss;
import defpackage.C7547tL;
import defpackage.C7562tO2;
import defpackage.C7679ts;
import defpackage.C7910un0;
import defpackage.C8179vs;
import defpackage.C8217w1;
import defpackage.C8429ws;
import defpackage.C8679xs;
import defpackage.C8803yM1;
import defpackage.C8838yV0;
import defpackage.C8929ys;
import defpackage.C9113zb1;
import defpackage.C9169zp1;
import defpackage.CP0;
import defpackage.EnumC2685Zv;
import defpackage.FM;
import defpackage.H2;
import defpackage.H30;
import defpackage.I;
import defpackage.I61;
import defpackage.I62;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC0959Jf0;
import defpackage.InterfaceC1367Nd1;
import defpackage.InterfaceC1693Qh;
import defpackage.InterfaceC3431ct1;
import defpackage.InterfaceC7838uV0;
import defpackage.J8;
import defpackage.JO;
import defpackage.JO2;
import defpackage.JZ2;
import defpackage.K03;
import defpackage.K8;
import defpackage.KO;
import defpackage.L62;
import defpackage.L7;
import defpackage.M03;
import defpackage.M2;
import defpackage.M92;
import defpackage.MV0;
import defpackage.N2;
import defpackage.OO;
import defpackage.OV0;
import defpackage.P2;
import defpackage.RK1;
import defpackage.SK;
import defpackage.TK;
import defpackage.TO;
import defpackage.TX2;
import defpackage.TY2;
import defpackage.W5;
import defpackage.X51;
import defpackage.XT2;
import defpackage.YQ2;
import defpackage.ZK;
import defpackage.p13;
import defpackage.r;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0017²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/getmaya/android/ui/browser/BrowserActivity;", "LeM;", "LuV0;", "<init>", "()V", "os", "ps", "xs", "", "lockVersion", "LyV0;", "st", "LsV0;", "banner", "", "showTabs", "editing", "", "address", "refused", "menuOpen", "settingsOpen", "confirmCookies", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class BrowserActivity extends AbstractActivityC3798eM implements InterfaceC7838uV0 {
    public static final Set p0 = AbstractC7835uU1.h("http", "https", "about", "data", "blob", "javascript");
    public long h0 = 1;
    public final C6986r52 i0 = new C6986r52();
    public final C3419cq1 j0;
    public final C3419cq1 k0;
    public volatile boolean l0;
    public ValueCallback m0;
    public final M2 n0;
    public final C0021Ae2 o0;

    public BrowserActivity() {
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.j0 = AbstractC6217o03.g(0L, c7562tO2);
        this.k0 = AbstractC6217o03.g(0, c7562tO2);
        this.n0 = k(new H2(7), new N2(this, 2));
        this.o0 = new C0021Ae2(new C7679ts(this, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(BrowserActivity browserActivity, int i, C1854Rv0 c1854Rv0, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2, int i3) {
        int i4;
        boolean z2;
        boolean z3;
        C5276kF1 v;
        browserActivity.getClass();
        to.d0(1392471638);
        if ((i2 & 14) == 0) {
            i4 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= to.g(c1854Rv0) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 896) == 0) {
            z2 = z;
            i4 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i2 & 7168) == 0) {
                i4 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
            }
            if ((i4 & 5851) == 1170 || !to.F()) {
                boolean z4 = i5 == 0 ? false : z2;
                AbstractC8611xb.b(AbstractC1416Np2.o(868477478, to, new C7211s(i, 13)), interfaceC0439Ef0, null, AbstractC1416Np2.o(-1785729943, to, new C6930qs(c1854Rv0, 0)), AbstractC1416Np2.o(1624501546, to, new C3671dr(z4, 1)), false, null, null, null, to, ((i4 >> 6) & 112) | 27654, 484);
                z3 = z4;
            } else {
                to.V();
                z3 = z2;
            }
            v = to.v();
            if (v == null) {
                v.d = new C7179rs(browserActivity, i, c1854Rv0, z3, interfaceC0439Ef0, i2, i3);
                return;
            }
            return;
        }
        z2 = z;
        if ((i2 & 7168) == 0) {
        }
        if ((i4 & 5851) == 1170) {
        }
        if (i5 == 0) {
        }
        AbstractC8611xb.b(AbstractC1416Np2.o(868477478, to, new C7211s(i, 13)), interfaceC0439Ef0, null, AbstractC1416Np2.o(-1785729943, to, new C6930qs(c1854Rv0, 0)), AbstractC1416Np2.o(1624501546, to, new C3671dr(z4, 1)), false, null, null, null, to, ((i4 >> 6) & 112) | 27654, 484);
        z3 = z4;
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0161, code lost:
    
        if (defpackage.TX2.b(r62.Q(), java.lang.Integer.valueOf(r14)) == false) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v29, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r4v10, types: [TO] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(BrowserActivity browserActivity, TO to, int i) {
        String a;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        C8679xs c8679xs;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        Object obj;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        C6060nO c6060nO;
        boolean z;
        long j;
        float f;
        boolean z2;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        Object obj2;
        C0767Hj0 c0767Hj0;
        C9113zb1 c9113zb1;
        boolean z3;
        boolean z4;
        ?? r4;
        float f2;
        C1727Qp1 c1727Qp1;
        float f3;
        boolean z5;
        boolean z6;
        TO to2;
        C9113zb1 c9113zb12;
        InterfaceC1367Nd1 interfaceC1367Nd17;
        Object obj3;
        Object obj4;
        Object obj5;
        ?? r3;
        TO to3;
        InterfaceC1367Nd1 interfaceC1367Nd18;
        boolean z7;
        InterfaceC1367Nd1 interfaceC1367Nd19;
        browserActivity.getClass();
        to.d0(-791949226);
        InterfaceC1367Nd1 b = AbstractC6217o03.b(MV0.c, to);
        InterfaceC1367Nd1 b2 = AbstractC6217o03.b(MV0.d, to);
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C8429ws.S, to, 3080, 6);
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C8429ws.R, to, 3080, 6);
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C8429ws.Q, to, 3080, 6);
        to.b0(1569383581);
        Object Q = to.Q();
        C0767Hj0 c0767Hj02 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        Object obj6 = Q;
        if (Q == c0767Hj02) {
            C3419cq1 g = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(g);
            obj6 = g;
        }
        InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) obj6;
        Object k = AbstractC2628Zg2.k(1569385469, to, false);
        Object obj7 = k;
        if (k == c0767Hj02) {
            C3419cq1 g2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(g2);
            obj7 = g2;
        }
        InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) obj7;
        Object k2 = AbstractC2628Zg2.k(1569387485, to, false);
        Object obj8 = k2;
        if (k2 == c0767Hj02) {
            C3419cq1 g3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(g3);
            obj8 = g3;
        }
        InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) obj8;
        Object k3 = AbstractC2628Zg2.k(1569389565, to, false);
        Object obj9 = k3;
        if (k3 == c0767Hj02) {
            C3419cq1 g4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(g4);
            obj9 = g4;
        }
        InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) obj9;
        to.r(false);
        I62 i62 = (I62) to.l(AbstractC3560dP.n);
        to.b0(1569393336);
        Object Q2 = to.Q();
        Object obj10 = Q2;
        if (Q2 == c0767Hj02) {
            C1466Oc0 c1466Oc0 = new C1466Oc0();
            to.l0(c1466Oc0);
            obj10 = c1466Oc0;
        }
        C1466Oc0 c1466Oc02 = (C1466Oc0) obj10;
        to.r(false);
        C8679xs u = browserActivity.u();
        C5105jZ1 m = JZ2.m(((C8838yV0) b.getValue()).a);
        if (m == null || (a = m.a) == null) {
            Set set = AbstractC4510hB2.a;
            a = AbstractC4510hB2.a(((C8838yV0) b.getValue()).a);
        }
        String str = a;
        C9113zb1 c9113zb13 = C9113zb1.b;
        InterfaceC0216Cb1 b3 = XT2.b(XT2.d(a.a(d.c, K03.d(), null, 6)));
        C3841eW2 c3841eW2 = AbstractC3385ci.c;
        C2449Xo c2449Xo = C7363sb1.a0;
        C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, b3);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z8 = to.a instanceof InterfaceC1693Qh;
        if (!z8) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        C6060nO c6060nO2 = JO.f;
        YQ2.c(to, c6060nO2, a2);
        C6060nO c6060nO3 = JO.e;
        YQ2.c(to, c6060nO3, n);
        C6060nO c6060nO4 = JO.g;
        if (to.O) {
            interfaceC1367Nd1 = interfaceC1367Nd113;
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd113;
        }
        AbstractC4244g8.n(i2, to, i2, c6060nO4);
        C6060nO c6060nO5 = JO.d;
        YQ2.c(to, c6060nO5, h);
        if (((Boolean) interfaceC1367Nd110.getValue()).booleanValue()) {
            to.b0(-507930978);
            to.b0(-1817498994);
            boolean g5 = to.g(interfaceC1367Nd110);
            ?? Q3 = to.Q();
            r rVar = Q3;
            if (g5 || Q3 == c0767Hj02) {
                r rVar2 = new r(interfaceC1367Nd110, 21);
                to.l0(rVar2);
                rVar = rVar2;
            }
            to.r(false);
            browserActivity.m(rVar, to, 64);
            to.r(false);
            c0767Hj0 = c0767Hj02;
            to2 = to;
            interfaceC1367Nd12 = interfaceC1367Nd116;
            interfaceC1367Nd13 = interfaceC1367Nd115;
            z6 = true;
            z5 = false;
        } else {
            to.b0(-507642368);
            InterfaceC0216Cb1 d = d.d(c9113zb13, 1.0f);
            float f4 = X51.b;
            InterfaceC0216Cb1 n2 = androidx.compose.foundation.layout.a.n(d, f4, f4);
            C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, n2);
            if (!z8) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO2, b4);
            YQ2.c(to, c6060nO3, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO4);
            }
            YQ2.c(to, c6060nO5, h2);
            if (((Boolean) interfaceC1367Nd111.getValue()).booleanValue()) {
                to.b0(997121142);
                String str2 = (String) interfaceC1367Nd112.getValue();
                boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                C6013nC0 c6013nC0 = new C6013nC0(0, Boolean.FALSE, 5, 2, 113);
                InterfaceC1367Nd1 interfaceC1367Nd117 = interfaceC1367Nd1;
                interfaceC1367Nd13 = interfaceC1367Nd115;
                C5513lC0 c5513lC0 = new C5513lC0(null, new P2(browserActivity, i62, interfaceC1367Nd112, interfaceC1367Nd111, interfaceC1367Nd117, 5), null, null, 61);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                InterfaceC0216Cb1 a3 = androidx.compose.ui.focus.a.a(androidx.compose.foundation.layout.a.q(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), f4, 0.0f, 0.0f, 0.0f, 14), c1466Oc02);
                to.b0(2110378042);
                boolean g6 = to.g(interfaceC1367Nd112);
                Object Q4 = to.Q();
                if (g6 || Q4 == c0767Hj02) {
                    interfaceC1367Nd17 = interfaceC1367Nd117;
                    C5726m3 c5726m3 = new C5726m3(interfaceC1367Nd112, interfaceC1367Nd17, 2);
                    to.l0(c5726m3);
                    obj3 = c5726m3;
                } else {
                    interfaceC1367Nd17 = interfaceC1367Nd117;
                    obj3 = Q4;
                }
                to.r(false);
                interfaceC1367Nd12 = interfaceC1367Nd116;
                interfaceC1367Nd15 = b;
                c8679xs = u;
                TO to4 = to;
                AbstractC6028nG.i(str2, (InterfaceC0543Ff0) obj3, a3, false, false, null, null, FM.a, null, null, null, null, null, booleanValue, null, c6013nC0, c5513lC0, true, 0, 0, null, null, to, 12582912, 12582912, 0, 3956600);
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                to4.b0(2110405969);
                Object Q5 = to.Q();
                if (Q5 == c0767Hj02) {
                    obj4 = null;
                    C7429ss c7429ss = new C7429ss(c1466Oc02, null);
                    to4.l0(c7429ss);
                    obj5 = c7429ss;
                } else {
                    obj4 = null;
                    obj5 = Q5;
                }
                z4 = 0;
                to4.r(false);
                AbstractC6793qJ2.e(to4, (InterfaceC0959Jf0) obj5, c0589Fq2);
                C1854Rv0 y = M03.y();
                String g7 = p13.g(R.string.toolsui_browser_edit_cancel, to4);
                to4.b0(2110410745);
                boolean g8 = to4.g(interfaceC1367Nd111) | to4.g(i62);
                Object Q6 = to.Q();
                Object obj11 = Q6;
                if (g8 || Q6 == c0767Hj02) {
                    C4224g3 c4224g3 = new C4224g3(i62, interfaceC1367Nd111, interfaceC1367Nd17, 7);
                    to4.l0(c4224g3);
                    obj11 = c4224g3;
                }
                to4.r(false);
                OV0.b(0, 0L, to, (InterfaceC0439Ef0) obj11, y, null, g7, false);
                to4.r(false);
                c0767Hj0 = c0767Hj02;
                c9113zb1 = c9113zb13;
                f = f4;
                z3 = true;
                r4 = to4;
            } else {
                interfaceC1367Nd12 = interfaceC1367Nd116;
                interfaceC1367Nd13 = interfaceC1367Nd115;
                c8679xs = u;
                to.b0(998516173);
                OV0.b(0, 0L, to, new C7679ts(browserActivity, 0), AbstractC3082bU2.c(), null, p13.g(R.string.toolsui_browser_home, to), false);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                to.b0(2110429197);
                boolean g9 = to.g(interfaceC1367Nd112) | to.g(m) | to.g(b) | to.g(interfaceC1367Nd111);
                Object Q7 = to.Q();
                if (g9 || Q7 == c0767Hj02) {
                    interfaceC1367Nd14 = b;
                    C6246o8 c6246o8 = new C6246o8(5, m, interfaceC1367Nd14, interfaceC1367Nd112, interfaceC1367Nd111, false);
                    to.l0(c6246o8);
                    obj = c6246o8;
                } else {
                    interfaceC1367Nd14 = b;
                    obj = Q7;
                }
                to.r(false);
                interfaceC1367Nd15 = interfaceC1367Nd14;
                InterfaceC0216Cb1 n4 = androidx.compose.foundation.layout.a.n(a.e(layoutWeightElement, false, null, null, (InterfaceC0439Ef0) obj, 7), f4, X51.a);
                C7547tL a4 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
                int i4 = to.P;
                InterfaceC3431ct1 n5 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, n4);
                if (!z8) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO2, a4);
                YQ2.c(to, c6060nO3, n5);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                    c6060nO = c6060nO4;
                    AbstractC4244g8.n(i4, to, i4, c6060nO);
                } else {
                    c6060nO = c6060nO4;
                }
                YQ2.c(to, c6060nO5, h3);
                to.b0(1947225);
                String g10 = AbstractC2396Xa2.p(str) ? p13.g(R.string.toolsui_browser_address_hint, to) : str;
                to.r(false);
                C6655pl2 z9 = C1779Rc1.z();
                if (AbstractC2396Xa2.p(str)) {
                    z = z8;
                    j = K03.e().q;
                } else {
                    z = z8;
                    j = K03.e().p;
                }
                C6060nO c6060nO6 = c6060nO;
                f = f4;
                AbstractC2020Tk2.b(g10, null, j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, z9, to, 0, 3120, 55290);
                to.b0(1960707);
                if (!AbstractC2396Xa2.p(((C8838yV0) interfaceC1367Nd15.getValue()).b)) {
                    z2 = true;
                    AbstractC2020Tk2.b(((C8838yV0) interfaceC1367Nd15.getValue()).b, null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 3120, 55290);
                } else {
                    z2 = true;
                }
                to.r(false);
                to.r(z2);
                int size = browserActivity.i0.size();
                to.b0(2110473324);
                boolean g11 = to.g(interfaceC1367Nd110);
                ?? Q8 = to.Q();
                r rVar3 = Q8;
                if (g11 || Q8 == c0767Hj02) {
                    r rVar4 = new r(interfaceC1367Nd110, 22);
                    to.l0(rVar4);
                    rVar3 = rVar4;
                }
                to.r(false);
                browserActivity.l(size, rVar3, to, 512);
                I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                int i5 = to.P;
                InterfaceC3431ct1 n6 = to.n();
                InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb13);
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO2, e);
                YQ2.c(to, c6060nO3, n6);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO6);
                }
                YQ2.c(to, c6060nO5, h4);
                C1854Rv0 c1854Rv0 = AbstractC7792uJ2.c;
                if (c1854Rv0 == null) {
                    C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i6 = AbstractC8936yt2.a;
                    L62 l62 = new L62(ZK.b);
                    C0622Fz a5 = AbstractC6454oy.a(12.0f, 8.0f);
                    a5.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    a5.n(-0.9f, -2.0f, -2.0f, -2.0f);
                    a5.n(-2.0f, 0.9f, -2.0f, 2.0f);
                    a5.n(0.9f, 2.0f, 2.0f, 2.0f);
                    a5.e();
                    a5.l(12.0f, 10.0f);
                    a5.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    a5.n(0.9f, 2.0f, 2.0f, 2.0f);
                    a5.n(2.0f, -0.9f, 2.0f, -2.0f);
                    a5.n(-0.9f, -2.0f, -2.0f, -2.0f);
                    a5.e();
                    a5.l(12.0f, 16.0f);
                    a5.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    a5.n(0.9f, 2.0f, 2.0f, 2.0f);
                    a5.n(2.0f, -0.9f, 2.0f, -2.0f);
                    a5.n(-0.9f, -2.0f, -2.0f, -2.0f);
                    a5.e();
                    C1750Qv0.a(c1750Qv0, a5.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c1854Rv0 = c1750Qv0.b();
                    AbstractC7792uJ2.c = c1854Rv0;
                }
                C1854Rv0 c1854Rv02 = c1854Rv0;
                String g12 = p13.g(R.string.toolsui_browser_menu_more, to);
                to.b0(1982059);
                Object Q9 = to.Q();
                if (Q9 == c0767Hj02) {
                    interfaceC1367Nd16 = interfaceC1367Nd114;
                    r rVar5 = new r(interfaceC1367Nd16, 23);
                    to.l0(rVar5);
                    obj2 = rVar5;
                } else {
                    interfaceC1367Nd16 = interfaceC1367Nd114;
                    obj2 = Q9;
                }
                to.r(false);
                InterfaceC1367Nd1 interfaceC1367Nd118 = interfaceC1367Nd16;
                OV0.b(384, 0L, to, (InterfaceC0439Ef0) obj2, c1854Rv02, null, g12, false);
                boolean booleanValue2 = ((Boolean) interfaceC1367Nd118.getValue()).booleanValue();
                to.b0(1985324);
                Object Q10 = to.Q();
                Object obj12 = Q10;
                if (Q10 == c0767Hj02) {
                    r rVar6 = new r(interfaceC1367Nd118, 24);
                    to.l0(rVar6);
                    obj12 = rVar6;
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj12;
                to.r(false);
                c0767Hj0 = c0767Hj02;
                C5802mM o = AbstractC1416Np2.o(-689598429, to, new C2975b4(browserActivity, c8679xs, m, interfaceC1367Nd118, interfaceC1367Nd13));
                c9113zb1 = c9113zb13;
                TO to5 = to;
                z3 = z2;
                z4 = 0;
                AbstractC8611xb.a(booleanValue2, interfaceC0439Ef0, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, o, to, 48, 48, 2044);
                to5.r(z3);
                to5.r(false);
                r4 = to5;
            }
            InterfaceC1367Nd1 interfaceC1367Nd119 = interfaceC1367Nd15;
            if (((C8838yV0) AT0.c(r4, z3, -1817330380, interfaceC1367Nd119)).c) {
                r4.b0(-1817327551);
                boolean g13 = r4.g(interfaceC1367Nd119);
                Object Q11 = to.Q();
                Object obj13 = Q11;
                if (g13 || Q11 == c0767Hj0) {
                    C8179vs c8179vs = new C8179vs(interfaceC1367Nd119, z4);
                    r4.l0(c8179vs);
                    obj13 = c8179vs;
                }
                r4.r(z4);
                f2 = 1.0f;
                AbstractC7517tD1.b((InterfaceC0439Ef0) obj13, d.d(c9113zb1, 1.0f), K03.e().k, K03.e().j, 0, 0.0f, null, to, 48, 112);
            } else {
                f2 = 1.0f;
            }
            r4.r(z4);
            AbstractC7338sV0 abstractC7338sV0 = (AbstractC7338sV0) b2.getValue();
            r4.b0(-1817318090);
            if (abstractC7338sV0 == null) {
                f3 = f2;
                z5 = z4;
                z6 = z3;
                to2 = r4;
                c9113zb12 = c9113zb1;
            } else {
                if (abstractC7338sV0 instanceof C7088rV0) {
                    r4.b0(2110548076);
                    c1727Qp1 = new C1727Qp1(p13.h(R.string.toolsui_browser_fill_yourself, new Object[]{((C7088rV0) abstractC7338sV0).a}, r4), EnumC2685Zv.O);
                    r4.r(z4);
                } else {
                    if (!(abstractC7338sV0 instanceof C6839qV0)) {
                        throw AbstractC5894mj.e(2109549561, r4, z4);
                    }
                    r4.b0(2110553479);
                    c1727Qp1 = new C1727Qp1(p13.h(R.string.toolsui_browser_confirm, new Object[]{((C6839qV0) abstractC7338sV0).a}, r4), EnumC2685Zv.N);
                    r4.r(z4);
                }
                String str3 = (String) c1727Qp1.N;
                EnumC2685Zv enumC2685Zv = (EnumC2685Zv) c1727Qp1.O;
                f3 = f2;
                z5 = z4;
                z6 = z3;
                to2 = r4;
                c9113zb12 = c9113zb1;
                AbstractC5106jZ2.a(str3, a.e(androidx.compose.foundation.layout.a.n(c9113zb1, X51.d, f), false, null, null, C8429ws.P, 7), enumC2685Zv, to, 0, 0);
            }
            to2.r(z5);
            to2.Z(-1817293422, to2.H(Long.valueOf(((Number) browserActivity.j0.getValue()).longValue()), Integer.valueOf(((Number) browserActivity.k0.getValue()).intValue())));
            C8679xs c8679xs2 = c8679xs;
            WebView webView = c8679xs2 != null ? c8679xs2.e : null;
            if (webView != null) {
                I i7 = new I(webView, 12);
                InterfaceC0216Cb1 d2 = d.d(c9113zb12, f3);
                if (f3 <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                androidx.compose.ui.viewinterop.a.a(i7, d2.k(new LayoutWeightElement(BU2.h(f3, Float.MAX_VALUE), z6)), null, to2, z5 ? 1 : 0);
            }
            to2.r(z5);
            to2.r(z5);
        }
        to2.r(z6);
        to2.b0(1569643084);
        if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
            long j2 = K03.e().h;
            to2.b0(1569644467);
            Object Q12 = to.Q();
            if (Q12 == c0767Hj0) {
                interfaceC1367Nd19 = interfaceC1367Nd13;
                Q12 = new r(interfaceC1367Nd19, 25);
                to2.l0(Q12);
            } else {
                interfaceC1367Nd19 = interfaceC1367Nd13;
            }
            to2.r(z5);
            int i8 = 4;
            C5802mM o2 = AbstractC1416Np2.o(933831401, to2, new C7225s3(interfaceC1367Nd19, i8));
            C5802mM c5802mM = FM.c;
            InterfaceC1367Nd1 interfaceC1367Nd120 = interfaceC1367Nd12;
            C5802mM o3 = AbstractC1416Np2.o(-140314364, to2, new L7(browserActivity, interfaceC1367Nd19, interfaceC1367Nd120, i8));
            to3 = to2;
            interfaceC1367Nd18 = interfaceC1367Nd120;
            r3 = z6;
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q12, o2, null, null, null, c5802mM, o3, null, j2, 0L, 0L, 0L, 0.0f, null, to, 1769526, 0, 16028);
            z7 = false;
        } else {
            r3 = z6;
            to3 = to2;
            interfaceC1367Nd18 = interfaceC1367Nd12;
            z7 = z5;
        }
        to3.r(z7);
        if (((Boolean) interfaceC1367Nd18.getValue()).booleanValue()) {
            long j3 = K03.e().h;
            to3.b0(1569683253);
            Object Q13 = to.Q();
            if (Q13 == c0767Hj0) {
                Q13 = new r(interfaceC1367Nd18, 27);
                to3.l0(Q13);
            }
            to3.r(z7);
            int i9 = 5;
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q13, AbstractC1416Np2.o(1459532768, to3, new K8(i9, browserActivity, interfaceC1367Nd18)), null, AbstractC1416Np2.o(874761118, to3, new C7225s3(interfaceC1367Nd18, i9)), null, null, FM.f, null, j3, 0L, 0L, 0L, 0.0f, null, to, 1575990, 0, 16052);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(browserActivity, i, r3);
        }
    }

    public static final void p(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z) {
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
    }

    public static void s(C8679xs c8679xs) {
        WebView webView = c8679xs.e;
        if (webView == null) {
            return;
        }
        c8679xs.e = null;
        ViewParent parent = webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        try {
            webView.stopLoading();
            webView.destroy();
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    public final void l(int i, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2) {
        int i3;
        to.d0(1656866147);
        if ((i2 & 14) == 0) {
            i3 = i2 | (to.e(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            String h = p13.h(R.string.toolsui_browser_tabs, new Object[]{String.valueOf(i)}, to);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 e = a.e(d.l(c9113zb1, 48), false, null, null, interfaceC0439Ef0, 7);
            to.b0(1389049127);
            boolean g = to.g(h);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new J8(h, 2);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 b = AbstractC6832qT1.b(e, false, (InterfaceC0543Ff0) Q);
            C2657Zo c2657Zo = C7363sb1.S;
            I61 e2 = AbstractC5426kr.e(c2657Zo, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef02);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, e2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h2);
            InterfaceC0216Cb1 l = d.l(c9113zb1, 24);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 c = BX2.c(2, C1589Ph.c().p, l, AbstractC6304oM1.b(6));
            I61 e3 = AbstractC5426kr.e(c2657Zo, false);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, c);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef02);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e3);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            String valueOf = String.valueOf(i);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(valueOf, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2237Vn(this, i, interfaceC0439Ef0, i2, 1);
        }
    }

    public final void m(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        to.d0(-1182230976);
        C9113zb1 c9113zb1 = C9113zb1.b;
        FillElement fillElement = d.c;
        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, fillElement);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z = to.a instanceof InterfaceC1693Qh;
        if (!z) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        C6060nO c6060nO = JO.f;
        YQ2.c(to, c6060nO, a);
        C6060nO c6060nO2 = JO.e;
        YQ2.c(to, c6060nO2, n);
        C6060nO c6060nO3 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO3);
        }
        C6060nO c6060nO4 = JO.d;
        YQ2.c(to, c6060nO4, h);
        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
        float f = X51.b;
        InterfaceC0216Cb1 n2 = androidx.compose.foundation.layout.a.n(d, f, f);
        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i3 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, n2);
        if (!z) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO, b);
        YQ2.c(to, c6060nO2, n3);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
            AbstractC4244g8.n(i3, to, i3, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h2);
        OV0.b((i << 6) & 896, 0L, to, interfaceC0439Ef0, M03.l(), null, p13.g(R.string.toolsui_browser_edit_cancel, to), false);
        String h3 = p13.h(R.string.toolsui_browser_tabs, new Object[]{String.valueOf(this.i0.size())}, to);
        C6655pl2 z2 = C1779Rc1.z();
        C1589Ph.a.a();
        long j = C1589Ph.c().p;
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        AbstractC2020Tk2.b(h3, androidx.compose.foundation.layout.a.o(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), f, 0.0f, 2), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to, 0, 0, 65528);
        OV0.b(0, 0L, to, new C8929ys(this, interfaceC0439Ef0, 0), M03.E(), null, p13.g(R.string.toolsui_browser_close_all, to), false);
        OV0.b(0, 0L, to, new C8929ys(this, interfaceC0439Ef0, 1), M03.i(), null, p13.g(R.string.toolsui_browser_new_tab, to), false);
        to.r(true);
        float f2 = X51.d;
        TY2.a(fillElement, null, new C9169zp1(f2, f, f2, f), false, null, null, null, false, new C1(20, this, interfaceC0439Ef0), to, 390, 250);
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(this, interfaceC0439Ef0, i, 7);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(1:5)(5:6|7|8|9|(10:11|12|(2:15|13)|16|17|(3:(2:21|19)|22|23)(2:33|(1:35))|24|25|26|27)(14:36|37|(1:39)|40|(1:42)(8:43|(1:45)|46|(3:48|(1:61)(2:50|(3:(1:55)|56|57))|58)|62|63|(1:65)(1:67)|66)|12|(1:13)|16|17|(0)(0)|24|25|26|27)))|71|7|8|9|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x003e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0044, code lost:
    
        r9 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:9:0x0033, B:11:0x0037, B:36:0x0040), top: B:8:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00cf A[LOOP:0: B:13:0x00c9->B:15:0x00cf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ea A[LOOP:1: B:19:0x00ea->B:21:0x00f2, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0040 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #1 {all -> 0x003e, blocks: (B:9:0x0033, B:11:0x0037, B:36:0x0040), top: B:8:0x0033 }] */
    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        String str;
        String string;
        C1114Ks c1114Ks;
        C8679xs c8679xs;
        int i = 1;
        super.onCreate(bundle);
        MV0 mv0 = MV0.a;
        String str2 = MV0.f;
        MV0.f = null;
        if (str2 == null) {
            Intent intent = getIntent();
            if (intent == null) {
                str = null;
                C6534pH1 c6534pH1 = AbstractC1217Ls.a;
                string = ((SharedPreferences) this.o0.getValue()).getString("tabs", null);
                H30 h30 = H30.N;
                if (string != null) {
                    c1114Ks = new C1114Ks(0, h30);
                    for (C1010Js c1010Js : c1114Ks.a) {
                        this.i0.add(new C8679xs(this, c1010Js.a, c1010Js.b, c1010Js.c));
                    }
                    if (str == null) {
                        while (this.i0.size() >= 10) {
                            this.i0.remove(0);
                        }
                        c8679xs = new C8679xs(this, str, "", false);
                        this.i0.add(c8679xs);
                    } else {
                        c8679xs = (C8679xs) SK.N(c1114Ks.b, this.i0);
                        if (c8679xs == null) {
                            c8679xs = new C8679xs(this, "https://www.google.com/", "", false);
                            this.i0.add(c8679xs);
                        }
                    }
                    try {
                        x(c8679xs);
                        MV0 mv02 = MV0.a;
                        MV0.e = new WeakReference(this);
                        MV0.g = null;
                        JO2.b(a(), this, new I(this, 13));
                        AbstractC4049fM.a(this, new C5802mM(new C0178Bs(this, i), true, -1842303602));
                        return;
                    } catch (Exception e) {
                        MV0 mv03 = MV0.a;
                        String simpleName = e.getClass().getSimpleName();
                        MV0.g = simpleName;
                        File file = W5.a;
                        W5.c("WEB screen failed: ".concat(simpleName));
                        finish();
                        return;
                    }
                }
                Object rk1 = new JSONObject(string);
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                JSONObject jSONObject = (JSONObject) rk1;
                if (jSONObject == null) {
                    c1114Ks = new C1114Ks(0, h30);
                } else {
                    JSONArray optJSONArray = jSONObject.optJSONArray("tabs");
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    int optInt = jSONObject.optInt("active", 0);
                    ArrayList arrayList = new ArrayList();
                    int length = optJSONArray.length();
                    int i2 = 0;
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("url");
                            if (AbstractC1217Ls.a(optString) && arrayList.size() < 10) {
                                if (i3 == optInt) {
                                    i2 = arrayList.size();
                                }
                                arrayList.add(new C1010Js(optString, optJSONObject.optString("title"), optJSONObject.optBoolean("desktop", false)));
                            }
                        }
                    }
                    c1114Ks = new C1114Ks(arrayList.isEmpty() ? 0 : BU2.l(i2, 0, TK.l(arrayList)), arrayList);
                }
                while (r3.hasNext()) {
                }
                if (str == null) {
                }
                x(c8679xs);
                MV0 mv022 = MV0.a;
                MV0.e = new WeakReference(this);
                MV0.g = null;
                JO2.b(a(), this, new I(this, 13));
                AbstractC4049fM.a(this, new C5802mM(new C0178Bs(this, i), true, -1842303602));
                return;
            }
            str2 = intent.getStringExtra("com.getmaya.android.browser.URL");
        }
        str = str2;
        C6534pH1 c6534pH12 = AbstractC1217Ls.a;
        string = ((SharedPreferences) this.o0.getValue()).getString("tabs", null);
        H30 h302 = H30.N;
        if (string != null) {
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.l0 = false;
        MV0 mv0 = MV0.a;
        WeakReference weakReference = MV0.e;
        if ((weakReference != null ? (InterfaceC7838uV0) weakReference.get() : null) == this) {
            MV0.e = null;
            MV0.h = null;
            MV0.d.i(null);
            M92 m92 = MV0.b;
            C8838yV0 c8838yV0 = new C8838yV0(0, 31, (String) null, (String) null, false);
            m92.getClass();
            m92.j(null, c8838yV0);
        }
        ValueCallback valueCallback = this.m0;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        this.m0 = null;
        CookieManager.getInstance().flush();
        ListIterator listIterator = this.i0.listIterator();
        while (true) {
            C7910un0 c7910un0 = (C7910un0) listIterator;
            if (!c7910un0.hasNext()) {
                super.onDestroy();
                return;
            }
            s((C8679xs) c7910un0.next());
        }
    }

    @Override // defpackage.AbstractActivityC3798eM, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        MV0 mv0 = MV0.a;
        String str = MV0.f;
        MV0.f = null;
        if (str == null) {
            str = intent.getStringExtra("com.getmaya.android.browser.URL");
        }
        if (str != null) {
            w(str);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        int i = 0;
        this.l0 = false;
        CookieManager.getInstance().flush();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = this.i0.listIterator();
        while (true) {
            C7910un0 c7910un0 = (C7910un0) listIterator;
            if (!c7910un0.hasNext()) {
                break;
            }
            C8679xs c8679xs = (C8679xs) c7910un0.next();
            C6534pH1 c6534pH1 = AbstractC1217Ls.a;
            if (AbstractC1217Ls.a(c8679xs.b())) {
                if (v(c8679xs)) {
                    i = arrayList.size();
                }
                arrayList.add(new C1010Js(c8679xs.b(), (String) c8679xs.c.getValue(), c8679xs.a()));
            }
        }
        SharedPreferences.Editor edit = ((SharedPreferences) this.o0.getValue()).edit();
        C6534pH1 c6534pH12 = AbstractC1217Ls.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("active", i);
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1010Js c1010Js = (C1010Js) it.next();
            jSONArray.put(new JSONObject().put("url", c1010Js.a).put("title", c1010Js.b).put("desktop", c1010Js.c));
        }
        jSONObject.put("tabs", jSONArray);
        edit.putString("tabs", jSONObject.toString()).apply();
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        WebView webView;
        super.onResume();
        this.l0 = true;
        C8679xs u = u();
        if (u == null || (webView = u.e) == null) {
            return;
        }
        webView.onResume();
    }

    public final void q(String str, boolean z) {
        Object obj;
        C6986r52 c6986r52 = this.i0;
        if (c6986r52.size() >= 10) {
            if (!z) {
                Toast.makeText(this, AbstractC8320wQ2.h(this, R.string.toolsui_browser_tabs_full, new Object[0]), 1).show();
                return;
            }
            ListIterator listIterator = c6986r52.listIterator();
            while (true) {
                C7910un0 c7910un0 = (C7910un0) listIterator;
                if (!c7910un0.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = c7910un0.next();
                    if (!v((C8679xs) obj)) {
                        break;
                    }
                }
            }
            C8679xs c8679xs = (C8679xs) obj;
            if (c8679xs != null) {
                c6986r52.remove(c8679xs);
                s(c8679xs);
            }
        }
        C8679xs c8679xs2 = new C8679xs(this, str, "", false);
        c6986r52.add(c8679xs2);
        x(c8679xs2);
    }

    public final WebView t(C8679xs c8679xs) {
        final WebView webView = c8679xs.e;
        if (webView == null) {
            webView = new WebView(this);
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setSupportMultipleWindows(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setMediaPlaybackRequiresUserGesture(true);
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setMixedContentMode(1);
            webView.setImportantForAutofill(1);
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(webView, true);
            webView.setWebViewClient(new C6680ps(this, c8679xs));
            webView.setWebChromeClient(new C6430os(this, c8679xs));
            webView.addJavascriptInterface(new C0698Gs(getApplicationContext()), "MayaDownloads");
            webView.setDownloadListener(new DownloadListener() { // from class: ns
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code restructure failed: missing block: B:100:0x01bd, code lost:
                
                    r2.setDestinationInExternalFilesDir(r10, android.os.Environment.DIRECTORY_DOWNLOADS, r12);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:101:0x01b4, code lost:
                
                    r5 = r7;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:102:0x01ac, code lost:
                
                    r7 = false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:103:0x016a, code lost:
                
                    r0 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:105:0x01cd, code lost:
                
                    r2 = defpackage.W5.a;
                    defpackage.W5.c("WEB download refused: ".concat(r0.getClass().getSimpleName()));
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:107:0x014f, code lost:
                
                    if (r5.equals("http") == false) goto L65;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:64:0x0148, code lost:
                
                    if (r5.equals("https") != false) goto L124;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:66:0x0152, code lost:
                
                    r5 = true;
                    r2 = new android.app.DownloadManager.Request(android.net.Uri.parse(r17)).setTitle(r12).setNotificationVisibility(1);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:67:0x0164, code lost:
                
                    if (r13 == null) goto L77;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:68:0x0166, code lost:
                
                    r2.setMimeType(r13);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:69:0x016c, code lost:
                
                    r7 = android.webkit.CookieManager.getInstance().getCookie(r17);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:70:0x0176, code lost:
                
                    if (r7 == null) goto L80;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:71:0x0178, code lost:
                
                    r2.addRequestHeader("Cookie", r7);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:72:0x017d, code lost:
                
                    if (r18 == null) goto L85;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:74:0x0183, code lost:
                
                    if (defpackage.AbstractC2396Xa2.p(r18) == false) goto L84;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:76:0x0186, code lost:
                
                    r2.addRequestHeader("User-Agent", r18);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:77:0x018b, code lost:
                
                    r0 = r6.getUrl();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:78:0x018f, code lost:
                
                    if (r0 == null) goto L95;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:79:0x0191, code lost:
                
                    r7 = false;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:80:0x0198, code lost:
                
                    if (defpackage.AbstractC2396Xa2.u(r0, "https://", false) != false) goto L93;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:82:0x01a0, code lost:
                
                    if (defpackage.AbstractC2396Xa2.u(r0, "http://", false) == false) goto L92;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:84:0x01a3, code lost:
                
                    r0 = null;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:85:0x01a4, code lost:
                
                    if (r0 == null) goto L96;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:86:0x01a6, code lost:
                
                    r2.addRequestHeader("Referer", r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:88:0x01b1, code lost:
                
                    if (android.os.Build.VERSION.SDK_INT < 29) goto L99;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01b5, code lost:
                
                    if (r5 == false) goto L102;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:91:0x01b7, code lost:
                
                    r2.setDestinationInExternalPublicDir(android.os.Environment.DIRECTORY_DOWNLOADS, r12);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:92:0x01c2, code lost:
                
                    r5 = ((android.app.DownloadManager) r10.getSystemService("download")).enqueue(r2);
                 */
                /* JADX WARN: Failed to find 'out' block for switch in B:58:0x013c. Please report as an issue. */
                /* JADX WARN: Removed duplicated region for block: B:106:0x014b  */
                /* JADX WARN: Removed duplicated region for block: B:108:0x020b  */
                /* JADX WARN: Removed duplicated region for block: B:112:0x0237  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x011c  */
                /* JADX WARN: Removed duplicated region for block: B:121:0x0114  */
                /* JADX WARN: Removed duplicated region for block: B:123:0x0057  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
                /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x00e6  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x0119  */
                /* JADX WARN: Removed duplicated region for block: B:59:0x013f  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x0144  */
                @Override // android.webkit.DownloadListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onDownloadStart(final String str, String str2, String str3, String str4, long j) {
                    final String str5;
                    String extensionFromMimeType;
                    String guessFileName;
                    int length;
                    int i;
                    String obj;
                    final String str6;
                    long j2;
                    String obj2;
                    BrowserActivity browserActivity = BrowserActivity.this;
                    WebView webView2 = webView;
                    Set set = BrowserActivity.p0;
                    CopyOnWriteArrayList copyOnWriteArrayList = AbstractC0906Is.a;
                    final Context applicationContext = browserActivity.getApplicationContext();
                    String scheme = Uri.parse(str).getScheme();
                    String lowerCase = scheme != null ? scheme.toLowerCase(Locale.ROOT) : null;
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                    if (str4 != null && (obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(str4, ';', str4)).toString()) != null) {
                        String lowerCase2 = obj2.toLowerCase(Locale.ROOT);
                        if (AbstractC1564Pa2.y(lowerCase2, '/')) {
                            str5 = lowerCase2;
                            extensionFromMimeType = str5 == null ? MimeTypeMap.getSingleton().getExtensionFromMimeType(str5) : null;
                            guessFileName = URLUtil.guessFileName((!lowerCase.equals("http") || lowerCase.equals("https")) ? str : "https://download/download", str3, str5);
                            if (guessFileName == null) {
                                guessFileName = "";
                            }
                            String j0 = AbstractC1564Pa2.j0(guessFileName, '/', guessFileName);
                            String j02 = AbstractC1564Pa2.j0(j0, '\\', j0);
                            StringBuilder sb = new StringBuilder();
                            length = j02.length();
                            for (i = 0; i < length; i++) {
                                char charAt = j02.charAt(i);
                                if (TX2.c(charAt, 32) >= 0 && !AbstractC1564Pa2.y("\\/:*?\"<>|", charAt)) {
                                    sb.append(charAt);
                                }
                            }
                            obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC4244g8.l(sb), '.')).toString();
                            if (obj.length() == 0) {
                                obj = "download";
                            }
                            if (!AbstractC1564Pa2.y(obj, '.') && extensionFromMimeType != null && !AbstractC2396Xa2.p(extensionFromMimeType)) {
                                obj = AbstractC3830eU.j(obj, ".", extensionFromMimeType);
                            }
                            if (obj.length() <= 120) {
                                int P = AbstractC1564Pa2.P(obj, '.', 0, 6);
                                String substring = (P <= 0 || obj.length() - P > 10) ? "" : obj.substring(P);
                                str6 = AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(120 - substring.length(), obj)).toString(), substring);
                            } else {
                                str6 = obj;
                            }
                            File file = W5.a;
                            W5.c("WEB download start scheme=" + lowerCase + " type=" + (str5 != null ? "?" : str5));
                            switch (lowerCase.hashCode()) {
                                case 3026845:
                                    if (lowerCase.equals("blob")) {
                                        C0802Hs c0802Hs = new C0802Hs(-1L, str6);
                                        AbstractC0906Is.a(c0802Hs);
                                        String uuid = UUID.randomUUID().toString();
                                        AbstractC0906Is.b.put(uuid, new C1727Qp1(c0802Hs, str5 != null ? str5 : ""));
                                        AbstractC0906Is.c.postDelayed(new RunnableC3221c3(uuid, applicationContext, c0802Hs), 60000L);
                                        AbstractC0906Is.d(R.string.toolsui_browser_download_started, applicationContext, str6);
                                        webView2.evaluateJavascript(AT0.i("(function(u,t){try{var x=new XMLHttpRequest();x.open('GET',u,true);x.responseType='blob';x.onload=function(){var r=new FileReader();r.onloadend=function(){MayaDownloads.save(t,String(r.result));};r.readAsDataURL(x.response);};x.onerror=function(){MayaDownloads.fail(t);};x.send();}catch(e){MayaDownloads.fail(t);}})(", JSONObject.quote(str), ",", JSONObject.quote(uuid), ")"), null);
                                        return;
                                    }
                                    AbstractC0906Is.d(R.string.toolsui_browser_download_failed, applicationContext, str6);
                                    return;
                                case 3076010:
                                    if (lowerCase.equals("data")) {
                                        final C0802Hs c0802Hs2 = new C0802Hs(-1L, str6);
                                        AbstractC0906Is.a(c0802Hs2);
                                        AbstractC0906Is.d(R.string.toolsui_browser_download_started, applicationContext, str6);
                                        new Thread(new Runnable() { // from class: Es
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                boolean z;
                                                C7700tx0 b = WJ2.b(str);
                                                CopyOnWriteArrayList copyOnWriteArrayList2 = AbstractC0906Is.a;
                                                Context context = applicationContext;
                                                if (b != null) {
                                                    String str7 = str5;
                                                    if (str7 == null) {
                                                        str7 = (String) b.O;
                                                    }
                                                    z = AbstractC0906Is.c(context, str6, str7, (byte[]) b.P);
                                                } else {
                                                    z = false;
                                                }
                                                AbstractC0906Is.b(context, c0802Hs2, z);
                                            }
                                        }).start();
                                        return;
                                    }
                                    AbstractC0906Is.d(R.string.toolsui_browser_download_failed, applicationContext, str6);
                                    return;
                                case 3213448:
                                    break;
                                case 99617003:
                                    break;
                                default:
                                    AbstractC0906Is.d(R.string.toolsui_browser_download_failed, applicationContext, str6);
                                    return;
                            }
                        }
                    }
                    str5 = null;
                    if (str5 == null) {
                    }
                    guessFileName = URLUtil.guessFileName((!lowerCase.equals("http") || lowerCase.equals("https")) ? str : "https://download/download", str3, str5);
                    if (guessFileName == null) {
                    }
                    String j03 = AbstractC1564Pa2.j0(guessFileName, '/', guessFileName);
                    String j022 = AbstractC1564Pa2.j0(j03, '\\', j03);
                    StringBuilder sb2 = new StringBuilder();
                    length = j022.length();
                    while (i < length) {
                    }
                    obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC4244g8.l(sb2), '.')).toString();
                    if (obj.length() == 0) {
                    }
                    if (!AbstractC1564Pa2.y(obj, '.')) {
                        obj = AbstractC3830eU.j(obj, ".", extensionFromMimeType);
                    }
                    if (obj.length() <= 120) {
                    }
                    File file2 = W5.a;
                    if (str5 != null) {
                    }
                    W5.c("WEB download start scheme=" + lowerCase + " type=" + (str5 != null ? "?" : str5));
                    switch (lowerCase.hashCode()) {
                        case 3026845:
                            break;
                        case 3076010:
                            break;
                        case 3213448:
                            break;
                        case 99617003:
                            break;
                    }
                    if (j2 >= 0) {
                        AbstractC0906Is.a(new C0802Hs(j2, str6));
                        AbstractC0906Is.d(R.string.toolsui_browser_download_started, applicationContext, str6);
                    } else {
                        C0802Hs c0802Hs3 = new C0802Hs(-1L, str6);
                        AbstractC0906Is.a(c0802Hs3);
                        c0802Hs3.c = Boolean.FALSE;
                        AbstractC0906Is.d(R.string.toolsui_browser_download_failed, applicationContext, str6);
                    }
                }
            });
            c8679xs.e = webView;
            C3419cq1 c3419cq1 = this.k0;
            c3419cq1.setValue(Integer.valueOf(((Number) c3419cq1.getValue()).intValue() + 1));
            if (c8679xs.a()) {
                WebSettings settings2 = webView.getSettings();
                C6534pH1 c6534pH1 = AbstractC1217Ls.a;
                settings2.setUserAgentString(AbstractC2396Xa2.s(AbstractC1217Ls.a.g(webView.getSettings().getUserAgentString(), "(X11; Linux x86_64)"), " Mobile", "", false));
            }
            webView.loadUrl(c8679xs.b());
        }
        return webView;
    }

    public final C8679xs u() {
        Object obj;
        ListIterator listIterator = this.i0.listIterator();
        while (true) {
            C7910un0 c7910un0 = (C7910un0) listIterator;
            if (!c7910un0.hasNext()) {
                obj = null;
                break;
            }
            obj = c7910un0.next();
            if (((C8679xs) obj).a == ((Number) this.j0.getValue()).longValue()) {
                break;
            }
        }
        return (C8679xs) obj;
    }

    public final boolean v(C8679xs c8679xs) {
        return c8679xs.a == ((Number) this.j0.getValue()).longValue();
    }

    public final void w(String str) {
        WebBackForwardList copyBackForwardList;
        C8679xs u = u();
        boolean z = false;
        if (u != null) {
            WebView webView = u.e;
            if (((webView == null || (copyBackForwardList = webView.copyBackForwardList()) == null) ? 0 : copyBackForwardList.getSize()) <= 1) {
                Set set = AbstractC4510hB2.a;
                if (AbstractC2396Xa2.u(AbstractC4510hB2.a(u.b()), "google.", false)) {
                    z = true;
                }
            }
        }
        if (u == null || !z) {
            q(str, true);
        } else {
            t(u).loadUrl(str);
            u.b.setValue(str);
        }
    }

    public final void x(C8679xs c8679xs) {
        WebView webView;
        WebView t = t(c8679xs);
        C8679xs u = u();
        if (u != null) {
            if (u == c8679xs) {
                u = null;
            }
            if (u != null && (webView = u.e) != null) {
                webView.onPause();
            }
        }
        this.j0.setValue(Long.valueOf(c8679xs.a));
        t.onResume();
        MV0 mv0 = MV0.a;
        String b = c8679xs.b();
        String str = (String) c8679xs.c.getValue();
        boolean z = c8679xs.f;
        int i = c8679xs.g;
        MV0.h = null;
        MV0.d.i(null);
        M92 m92 = MV0.b;
        C8838yV0 c8838yV0 = new C8838yV0(i, 16, b, str, z);
        m92.getClass();
        m92.j(null, c8838yV0);
    }
}
