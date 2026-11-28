package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ge1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0644Ge1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C0644Ge1 P = new C0644Ge1(1, 0);
    public static final C0644Ge1 Q = new C0644Ge1(1, 1);
    public static final C0644Ge1 R = new C0644Ge1(1, 2);
    public static final C0644Ge1 S = new C0644Ge1(1, 3);
    public static final C0644Ge1 T = new C0644Ge1(1, 4);
    public static final C0644Ge1 U = new C0644Ge1(1, 5);
    public static final C0644Ge1 V = new C0644Ge1(1, 6);
    public static final C0644Ge1 W = new C0644Ge1(1, 7);
    public static final C0644Ge1 X = new C0644Ge1(1, 8);
    public static final C0644Ge1 Y = new C0644Ge1(1, 9);
    public static final C0644Ge1 Z = new C0644Ge1(1, 10);
    public static final C0644Ge1 a0 = new C0644Ge1(1, 11);
    public static final C0644Ge1 b0 = new C0644Ge1(1, 12);
    public static final C0644Ge1 c0 = new C0644Ge1(1, 13);
    public static final C0644Ge1 d0 = new C0644Ge1(1, 14);
    public static final C0644Ge1 e0 = new C0644Ge1(1, 15);
    public static final C0644Ge1 f0 = new C0644Ge1(1, 16);
    public static final C0644Ge1 g0 = new C0644Ge1(1, 17);
    public static final C0644Ge1 h0 = new C0644Ge1(1, 18);
    public static final C0644Ge1 i0 = new C0644Ge1(1, 19);
    public static final C0644Ge1 j0 = new C0644Ge1(1, 20);
    public static final C0644Ge1 k0 = new C0644Ge1(1, 21);
    public static final C0644Ge1 l0 = new C0644Ge1(1, 22);
    public static final C0644Ge1 m0 = new C0644Ge1(1, 23);
    public static final C0644Ge1 n0 = new C0644Ge1(1, 24);
    public static final C0644Ge1 o0 = new C0644Ge1(1, 25);
    public static final C0644Ge1 p0 = new C0644Ge1(1, 26);
    public static final C0644Ge1 q0 = new C0644Ge1(1, 27);
    public static final C0644Ge1 r0 = new C0644Ge1(1, 28);
    public static final C0644Ge1 s0 = new C0644Ge1(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0644Ge1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z = false;
        switch (this.O) {
            case 0:
                return ((C0540Fe1) obj).b;
            case 1:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 2:
                Context context = (Context) obj;
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 3:
                AbstractC3876ef1 abstractC3876ef1 = (AbstractC3876ef1) obj;
                C4378gf1 c4378gf1 = abstractC3876ef1.O;
                if (c4378gf1 == null || c4378gf1.X != abstractC3876ef1.T) {
                    return null;
                }
                return c4378gf1;
            case 4:
                AbstractC3876ef1 abstractC3876ef12 = (AbstractC3876ef1) obj;
                C4378gf1 c4378gf12 = abstractC3876ef12.O;
                if (c4378gf12 == null || c4378gf12.X != abstractC3876ef12.T) {
                    return null;
                }
                return c4378gf12;
            case 5:
                return ((AbstractC3876ef1) obj).O;
            case 6:
                AbstractC3876ef1 abstractC3876ef13 = (AbstractC3876ef1) obj;
                if (!(abstractC3876ef13 instanceof C4378gf1)) {
                    return null;
                }
                C4378gf1 c4378gf13 = (C4378gf1) abstractC3876ef13;
                return c4378gf13.j(c4378gf13.X, true);
            case 7:
                return ((C1995Te1) obj).S;
            case 8:
                return S40.a(AbstractC4833iT2.q(700, 0, null, 6), 2);
            case 9:
                return S40.b(AbstractC4833iT2.q(700, 0, null, 6), 2);
            case 10:
                AbstractC9081zT1.f((C6332oT1) obj, 4);
                return c0589Fq2;
            case 11:
                return Boolean.TRUE;
            case 12:
                String message = ((Throwable) obj).getMessage();
                return message == null ? "" : message;
            case TYPE_UINT32_VALUE:
                InterfaceC1619Po1 interfaceC1619Po1 = ((AbstractC8883yg1) obj).r0;
                if (interfaceC1619Po1 != null) {
                    interfaceC1619Po1.invalidate();
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                AbstractC8883yg1 abstractC8883yg1 = (AbstractC8883yg1) obj;
                if (abstractC8883yg1.C()) {
                    DD0 dd0 = abstractC8883yg1.n0;
                    if (dd0 == null) {
                        abstractC8883yg1.w1(true);
                    } else {
                        DD0 dd02 = AbstractC8883yg1.u0;
                        dd02.getClass();
                        dd02.a = dd0.a;
                        dd02.b = dd0.b;
                        dd02.c = dd0.c;
                        dd02.d = dd0.d;
                        dd02.e = dd0.e;
                        dd02.f = dd0.f;
                        dd02.g = dd0.g;
                        dd02.h = dd0.h;
                        dd02.i = dd0.i;
                        abstractC8883yg1.w1(true);
                        if (dd02.a != dd0.a || dd02.b != dd0.b || dd02.c != dd0.c || dd02.d != dd0.d || dd02.e != dd0.e || dd02.f != dd0.f || dd02.g != dd0.g || dd02.h != dd0.h || !C0269Co2.a(dd02.i, dd0.i)) {
                            UD0 ud0 = abstractC8883yg1.Y;
                            C3016bE0 c3016bE0 = ud0.k0;
                            if (c3016bE0.n > 0) {
                                if (c3016bE0.m || c3016bE0.l) {
                                    ud0.T(false);
                                }
                                c3016bE0.r.F0();
                            }
                            InterfaceC1723Qo1 interfaceC1723Qo1 = ud0.V;
                            if (interfaceC1723Qo1 != null) {
                                C4105fa c4105fa = (C4105fa) interfaceC1723Qo1;
                                ((C2199Vd1) c4105fa.x0.e.O).c(ud0);
                                ud0.s0 = true;
                                c4105fa.B(null);
                            }
                        }
                    }
                }
                return c0589Fq2;
            case 15:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isEditable() && accessibilityNodeInfo.isEnabled()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case TYPE_SINT32_VALUE:
                Map.Entry entry = (Map.Entry) obj;
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Set set = C2319Wh1.a;
                return AbstractC3830eU.j(AbstractC2396Xa2.s(URLEncoder.encode(str, "UTF-8"), "+", "%20", false), "=", AbstractC2396Xa2.s(URLEncoder.encode(str2, "UTF-8"), "+", "%20", false));
            case TYPE_SINT64_VALUE:
                C4641hi1 c4641hi1 = (C4641hi1) obj;
                if (c4641hi1.C()) {
                    c4641hi1.N.M();
                }
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C1371Ne1 c1371Ne1 = (C1371Ne1) obj;
                Map map = C1395Nk1.a;
                return Boolean.valueOf(c1371Ne1.a(C1395Nk1.d("neutral", c1371Ne1.c)));
            case 20:
                return Boolean.valueOf(((C1371Ne1) obj).a("neutral"));
            case 21:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 22:
                return ((JSONObject) obj).getString("name");
            case 23:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new C6390oi(((C6658pm1) obj).c, 1);
            case 25:
                return new C6390oi(((C6408om1) obj).f, 1);
            case 26:
                return String.valueOf(((O71) obj).a);
            case 27:
                String str3 = (String) obj;
                if ((!AbstractC2396Xa2.p(str3)) && EP2.b(str3)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 28:
                return String.format(Locale.ROOT, "%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            default:
                return c0589Fq2;
        }
    }
}
