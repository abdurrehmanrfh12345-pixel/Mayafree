package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class D1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D1(int i, Object obj, Object obj2) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0241, code lost:
    
        if (defpackage.TX2.b(r0.c, ((defpackage.C0669Gk2) r3.getValue()).c) == false) goto L110;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [CS] */
    /* JADX WARN: Type inference failed for: r3v27 */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        FJ0 fj0;
        boolean dispatchKeyEvent;
        C7581tT1 c7581tT1;
        UD0 ud0;
        C9119zd f;
        Object rk1;
        switch (this.O) {
            case 0:
                HJ0 hj0 = (HJ0) this.P;
                hj0.getClass();
                AccessibilityManager accessibilityManager = (AccessibilityManager) this.Q;
                accessibilityManager.removeAccessibilityStateChangeListener(hj0);
                GJ0 gj0 = hj0.O;
                if (gj0 != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(gj0);
                }
                if (Build.VERSION.SDK_INT >= 33 && (fj0 = hj0.P) != null) {
                    EJ0.b(accessibilityManager, AbstractC2582Yv0.e(fj0));
                }
                return C0589Fq2.a;
            case 1:
                dispatchKeyEvent = super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.Q);
                return Boolean.valueOf(dispatchKeyEvent);
            case 2:
                C4105fa c4105fa = (C4105fa) this.P;
                C1154Lc androidViewsHandler$ui_release = c4105fa.getAndroidViewsHandler$ui_release();
                AbstractC0530Fc abstractC0530Fc = (AbstractC0530Fc) this.Q;
                androidViewsHandler$ui_release.removeViewInLayout(abstractC0530Fc);
                AbstractC1416Np2.g(c4105fa.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(c4105fa.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(abstractC0530Fc));
                abstractC0530Fc.setImportantForAccessibility(0);
                return C0589Fq2.a;
            case 3:
                XP1 xp1 = (XP1) this.P;
                PP1 pp1 = xp1.R;
                PP1 pp12 = xp1.S;
                Float f2 = xp1.P;
                Float f3 = xp1.Q;
                float floatValue = (pp1 == null || f2 == null) ? 0.0f : ((Number) pp1.a.a()).floatValue() - f2.floatValue();
                float floatValue2 = (pp12 == null || f3 == null) ? 0.0f : ((Number) pp12.a.a()).floatValue() - f3.floatValue();
                if (floatValue != 0.0f || floatValue2 != 0.0f) {
                    int i = xp1.N;
                    C7357sa c7357sa = (C7357sa) this.Q;
                    int z = c7357sa.z(i);
                    C8081vT1 c8081vT1 = (C8081vT1) c7357sa.o().f(c7357sa.n);
                    if (c8081vT1 != null) {
                        try {
                            C2962b1 c2962b1 = c7357sa.o;
                            if (c2962b1 != null) {
                                c2962b1.a.setBoundsInScreen(c7357sa.f(c8081vT1));
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    c7357sa.d.invalidate();
                    C8081vT1 c8081vT12 = (C8081vT1) c7357sa.o().f(z);
                    if (c8081vT12 != null && (c7581tT1 = c8081vT12.a) != null && (ud0 = c7581tT1.c) != null) {
                        if (pp1 != null) {
                            c7357sa.q.i(z, pp1);
                        }
                        if (pp12 != null) {
                            c7357sa.r.i(z, pp12);
                        }
                        c7357sa.v(ud0);
                    }
                }
                if (pp1 != null) {
                    xp1.P = (Float) pp1.a.a();
                }
                if (pp12 != null) {
                    xp1.Q = (Float) pp12.a.a();
                }
                return C0589Fq2.a;
            case 4:
                ((InterfaceC5262kC) this.P).o(this.Q);
                return C0589Fq2.a;
            case 5:
                Iterator it = ((C0022Af) this.P).c.iterator();
                while (it.hasNext()) {
                    AccessibilityNodeInfo o = ((MayaAccessibilityService) this.Q).o((String) it.next());
                    if (o != null) {
                        return o;
                    }
                }
                return null;
            case 6:
                ((InterfaceC1367Nd1) this.Q).setValue(Boolean.FALSE);
                AbstractC4244g8.p(((C2313Wg) this.P).a, "home_card_gone", true);
                return C0589Fq2.a;
            case 7:
                C2313Wg c2313Wg = (C2313Wg) this.P;
                AbstractC4244g8.p(c2313Wg.a, "on", true);
                C0030Ah.N.h("setup");
                M92 m92 = C0030Ah.S;
                m92.j(null, Integer.valueOf(((Number) m92.getValue()).intValue() + 1));
                File file = W5.a;
                SharedPreferences sharedPreferences = c2313Wg.a;
                boolean z2 = sharedPreferences.getBoolean("fingerprint", false);
                boolean z3 = sharedPreferences.getBoolean("voice_unlock", false);
                boolean z4 = sharedPreferences.getBoolean("face_unlock", false);
                String str = c2313Wg.a().N;
                EnumC6882qg b = c2313Wg.b();
                StringBuilder sb = new StringBuilder("APPLOCK set up finger=");
                sb.append(z2);
                sb.append(" voice=");
                sb.append(z3);
                sb.append(" face=");
                sb.append(z4);
                sb.append(" relock=");
                sb.append(str);
                sb.append(" vmode=");
                AbstractC8195vw.y(sb, b.N);
                ((InterfaceC0439Ef0) this.Q).a();
                return C0589Fq2.a;
            case 8:
                ((InterfaceC0543Ff0) this.P).l((EnumC7496t80) this.Q);
                return C0589Fq2.a;
            case 9:
                ((InterfaceC0543Ff0) this.P).l((EnumC6882qg) this.Q);
                return C0589Fq2.a;
            case 10:
                C0669Gk2 c0669Gk2 = (C0669Gk2) this.P;
                long j = c0669Gk2.b;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
                if (C4904il2.a(j, ((C0669Gk2) interfaceC1367Nd1.getValue()).b)) {
                    break;
                }
                interfaceC1367Nd1.setValue(c0669Gk2);
                return C0589Fq2.a;
            case 11:
                C3150bl2 c3150bl2 = (C3150bl2) this.P;
                if (c3150bl2 != null) {
                    C6986r52 c6986r52 = c3150bl2.d;
                    if (c6986r52.isEmpty()) {
                        f = c3150bl2.c;
                    } else {
                        C8619xd c8619xd = new C8619xd();
                        c8619xd.b(c3150bl2.a);
                        C2120Uj2 c2120Uj2 = new C2120Uj2(c8619xd);
                        int size = c6986r52.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((InterfaceC0543Ff0) c6986r52.get(i2)).l(c2120Uj2);
                        }
                        f = c8619xd.f();
                    }
                    c3150bl2.c = f;
                    if (f != null) {
                        return f;
                    }
                }
                return (C9119zd) this.Q;
            case 12:
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                try {
                    ((C6315oP0) this.P).b(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
                    rk1 = c0589Fq2;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (SK1.a(rk1) != null) {
                    AbstractC4244g8.o(1, (C2663Zp1) this.Q);
                }
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                BrowserActivity browserActivity = (BrowserActivity) this.P;
                C6986r52 c6986r522 = browserActivity.i0;
                C8679xs c8679xs = (C8679xs) this.Q;
                int indexOf = c6986r522.indexOf(c8679xs);
                if (indexOf >= 0) {
                    boolean v = browserActivity.v(c8679xs);
                    c6986r522.remove(indexOf);
                    BrowserActivity.s(c8679xs);
                    if (v) {
                        int l = TK.l(c6986r522);
                        if (indexOf > l) {
                            indexOf = l;
                        }
                        C8679xs c8679xs2 = (C8679xs) SK.N(indexOf, c6986r522);
                        if (c8679xs2 != null) {
                            browserActivity.x(c8679xs2);
                        } else {
                            browserActivity.q("https://www.google.com/", false);
                        }
                    }
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                ((C3433cu) this.P).c0.l((C3934eu) this.Q);
                return C0589Fq2.a;
            case 15:
                ((C2663Zp1) this.Q).i(((C0844Ic1) this.P).a);
                return C0589Fq2.a;
            case 16:
                C5520lE c5520lE = C5520lE.a;
                C5520lE.i(new Z6((C4280gH) this.P, (C4531hH) this.Q, r3, 4));
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                C5520lE c5520lE2 = C5520lE.a;
                C5520lE.b(Long.valueOf(((C9015zD) this.P).g));
                ((InterfaceC0439Ef0) this.Q).a();
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                C5520lE c5520lE3 = C5520lE.a;
                C9015zD c9015zD = ((CD) this.P).o;
                C5520lE.b(c9015zD != null ? Long.valueOf(c9015zD.g) : 0);
                ((InterfaceC0439Ef0) this.Q).a();
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((InterfaceC0543Ff0) this.P).l(this.Q);
                return C0589Fq2.a;
            case 20:
                MV0 mv0 = MV0.a;
                MV0.k((Context) this.P, AbstractC1815Rl1.g("https://sites.maya.invalid/", ((FI) this.Q).a, "/"));
                return C0589Fq2.a;
            case 21:
                String str2 = ((YP) this.P).i;
                if (str2 != null) {
                    AbstractC3599dY2.h((Context) this.Q, str2);
                }
                return C0589Fq2.a;
            case 22:
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.Q;
                HP hp = (HP) interfaceC1367Nd12.getValue();
                HP hp2 = (HP) this.P;
                interfaceC1367Nd12.setValue(hp != hp2 ? hp2 : null);
                return C0589Fq2.a;
            case 23:
                EQ eq = ((BQ) this.P).a;
                C9067zQ c9067zQ = (C9067zQ) this.Q;
                synchronized (eq.c) {
                    if (eq.d.remove(c9067zQ) && eq.d.isEmpty()) {
                        eq.d();
                    }
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((C7032rH0) this.P).u.l(new C2374Wv0(((C2478Xv0) this.Q).e));
                return Boolean.TRUE;
            case 25:
                ((C3846eY) this.P).e((C1995Te1) this.Q, false);
                return C0589Fq2.a;
            case 26:
                ((InterfaceC1367Nd1) this.Q).setValue((File) this.P);
                return C0589Fq2.a;
            case 27:
                C7958uz0 c7958uz0 = (C7958uz0) this.P;
                if (!AbstractC2396Xa2.p(c7958uz0.f)) {
                    ((InterfaceC1367Nd1) this.Q).setValue(c7958uz0.f);
                }
                return C0589Fq2.a;
            case 28:
                ((InterfaceC0543Ff0) this.P).l(((C8610xa2) this.Q).a);
                return C0589Fq2.a;
            default:
                ((InterfaceC1367Nd1) this.Q).setValue(null);
                QL0 ql0 = (QL0) this.P;
                synchronized (ql0.a) {
                    C2035To1 c2035To1 = ql0.b;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    c2035To1.i.clear();
                    c2035To1.d = EnumC1931So1.N;
                    c2035To1.e = 1;
                    c2035To1.f = 0.0f;
                    c2035To1.g = "";
                    c2035To1.h = 0;
                    c2035To1.j = elapsedRealtime;
                    ql0.a();
                }
                return C0589Fq2.a;
        }
    }
}
