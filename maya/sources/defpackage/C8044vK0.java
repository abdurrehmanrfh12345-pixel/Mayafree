package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import java.time.Instant;
import java.time.ZoneId;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: vK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8044vK0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8044vK0(C7044rK0 c7044rK0, C7562tO2 c7562tO2, StringBuilder sb, UG1 ug1, String str, SG1 sg1, UG1 ug12, UG1 ug13, SG1 sg12, UG1 ug14) {
        super(2);
        this.O = 0;
        this.P = c7044rK0;
        this.Q = c7562tO2;
        this.R = sb;
        this.S = ug1;
        this.W = str;
        this.X = sg1;
        this.T = ug12;
        this.U = ug13;
        this.Y = sg12;
        this.V = ug14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Object rk1;
        int i;
        String optString;
        String str;
        TO to;
        C2678Zt0 c2678Zt0;
        int i2;
        switch (this.O) {
            case 0:
                String str2 = (String) obj2;
                C7044rK0 c7044rK0 = (C7044rK0) this.P;
                if (c7044rK0 != null) {
                    c7044rK0.c = true;
                }
                C8544xK0 c8544xK0 = C8544xK0.a;
                try {
                    rk1 = new JSONObject(str2);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                JSONObject jSONObject = (JSONObject) rk1;
                if (jSONObject != null) {
                    JSONObject optJSONObject = jSONObject.optJSONObject("error");
                    if (optJSONObject != null) {
                        UG1 ug1 = (UG1) this.S;
                        String str3 = (String) this.W;
                        SG1 sg1 = (SG1) this.X;
                        UG1 ug12 = (UG1) this.T;
                        ug1.N = AbstractC3830eU.j(str3, ": ", AbstractC1564Pa2.p0(160, optJSONObject.optString("message")));
                        sg1.N = optJSONObject.optInt("code", 0);
                        ug12.N = str2;
                    } else {
                        JSONObject optJSONObject2 = jSONObject.optJSONObject("promptFeedback");
                        if (optJSONObject2 != null && (optString = optJSONObject2.optString("blockReason")) != null) {
                            if (!(!AbstractC2396Xa2.p(optString))) {
                                optString = null;
                            }
                            if (optString != null) {
                                ((UG1) this.U).N = optString;
                            }
                        }
                        JSONObject optJSONObject3 = jSONObject.optJSONObject("usageMetadata");
                        if (optJSONObject3 != null) {
                            int optInt = optJSONObject3.optInt("promptTokenCount", 0);
                            Integer valueOf = Integer.valueOf(optInt);
                            if (optInt <= 0) {
                                valueOf = null;
                            }
                            if (valueOf != null) {
                                ((SG1) this.Y).N = valueOf.intValue();
                            }
                        }
                        JSONArray optJSONArray = jSONObject.optJSONArray("candidates");
                        JSONObject optJSONObject4 = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
                        if (optJSONObject4 != null) {
                            String optString2 = optJSONObject4.optString("finishReason");
                            if (!(!AbstractC2396Xa2.p(optString2))) {
                                optString2 = null;
                            }
                            if (optString2 != null) {
                                ((UG1) this.V).N = optString2;
                            }
                            JSONObject optJSONObject5 = optJSONObject4.optJSONObject("content");
                            JSONArray optJSONArray2 = optJSONObject5 != null ? optJSONObject5.optJSONArray("parts") : null;
                            if (optJSONArray2 != null) {
                                int length = optJSONArray2.length();
                                int i3 = 0;
                                while (i3 < length) {
                                    JSONObject optJSONObject6 = optJSONArray2.optJSONObject(i3);
                                    if (optJSONObject6 != null) {
                                        String optString3 = optJSONObject6.optString("text");
                                        if (optString3.length() != 0) {
                                            if (optJSONObject6.optBoolean("thought", false)) {
                                                ((C7562tO2) this.Q).getClass();
                                                C7562tO2.P(optString3);
                                            } else {
                                                ((StringBuilder) this.R).append(optString3);
                                                ((C7562tO2) this.Q).getClass();
                                                C7562tO2.O(optString3);
                                            }
                                            i = 1;
                                            i3 += i;
                                        }
                                    }
                                    i = 1;
                                    i3 += i;
                                }
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 m = a.m(androidx.compose.foundation.a.a(d.c, K03.d(), null, 6), X51.d);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i4 = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, m);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to2.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to2, c6060nO, a);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to2, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to2, i4, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to2, c6060nO4, h);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    InterfaceC0216Cb1 b = androidx.compose.foundation.a.b(LZ2.f(d.d(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), 1.0f), AbstractC6304oM1.b(18)), K03.e().i, PO2.a);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i5 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, b);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO, e);
                    YQ2.c(to2, c6060nO2, n2);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to2, i5, c6060nO3);
                    }
                    YQ2.c(to2, c6060nO4, h2);
                    J92 j92 = (J92) this.Q;
                    AbstractC8375we1.g((AbstractC1608Pl2) j92.getValue(), false, to2, 48);
                    to2.r(true);
                    float f = X51.c;
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                    AbstractC2054Tt0 abstractC2054Tt0 = (AbstractC2054Tt0) this.P;
                    AbstractC2020Tk2.b(abstractC2054Tt0.c(), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 4, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to2, 0, 3120, 55290);
                    C1846Rt0 c1846Rt0 = abstractC2054Tt0 instanceof C1846Rt0 ? (C1846Rt0) abstractC2054Tt0 : null;
                    if (c1846Rt0 == null || (c2678Zt0 = c1846Rt0.a) == null) {
                        str = null;
                    } else {
                        int i6 = c2678Zt0.e;
                        str = (i6 <= 0 || (i2 = c2678Zt0.f) <= 0) ? "" : AbstractC3637di0.k(i6, i2, "  ", "x");
                    }
                    if (str == null) {
                        str = "";
                    }
                    long a2 = abstractC2054Tt0.a();
                    AbstractC2020Tk2.b((a2 > 0 ? AbstractC8375we1.a.format(Instant.ofEpochMilli(a2).atZone(ZoneId.systemDefault())) : "").concat(str), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
                    Integer num = (Integer) interfaceC1367Nd1.getValue();
                    to2.b0(-1856460168);
                    if (num == null) {
                        to = to2;
                    } else {
                        AbstractC2020Tk2.b(AT0.g(c9113zb1, X51.b, to2, num.intValue(), to2), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                        to = to2;
                    }
                    to.r(false);
                    AbstractC8216w03.a(to, d.f(c9113zb1, f));
                    C2525Yh g = AbstractC3385ci.g(X51.b);
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    C8803yM1 b2 = AbstractC8553xM1.b(g, C7363sb1.X, to, 6);
                    int i7 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, d);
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
                    YQ2.c(to, c6060nO, b2);
                    YQ2.c(to, c6060nO2, n3);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                        AbstractC4244g8.n(i7, to, i7, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h3);
                    AM1 am1 = AM1.a;
                    AS as = (AS) ((InterfaceC7329sT) this.T);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.U;
                    Context context = (Context) this.V;
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.W;
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.X;
                    AbstractC6028nG.c(new C4316gQ(as, interfaceC1367Nd12, context, abstractC2054Tt0, interfaceC0439Ef0, interfaceC1367Nd1, interfaceC1367Nd13), am1.a(true), false, null, null, null, null, null, null, AN.d, to, 805306368, 508);
                    AbstractC6028nG.g(new C3155bn(as, interfaceC1367Nd12, context, abstractC2054Tt0, interfaceC0439Ef0, interfaceC1367Nd13, (InterfaceC1367Nd1) j92, interfaceC1367Nd1, (Context) this.Y), am1.a(true), false, null, null, null, null, null, null, AN.e, to, 805306368, 508);
                    AbstractC6028nG.g((InterfaceC0439Ef0) this.S, am1.a(true), false, null, null, null, null, null, null, AN.f, to, 805306368, 508);
                    to.r(true);
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    C2663Zp1 c2663Zp1 = (C2663Zp1) this.Y;
                    AS as2 = (AS) ((InterfaceC7329sT) this.P);
                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) this.Q;
                    C4659hn c4659hn = new C4659hn(as2, interfaceC1367Nd14, (Context) this.R, (KZ1) this.S, (C8105vZ1) this.T, (C5856mZ1) this.U, (InterfaceC0439Ef0) this.V, (InterfaceC1367Nd1) this.W, (InterfaceC1367Nd1) this.X, c2663Zp1);
                    boolean z2 = !((Boolean) interfaceC1367Nd14.getValue()).booleanValue();
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1589Ph.a.a();
                    AbstractC6028nG.c(c4659hn, null, z2, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to3, 14), null, null, null, null, AbstractC1416Np2.o(306100742, to3, new C1689Qg((InterfaceC1367Nd1) this.Q, 20)), to3, 805306368, 490);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8044vK0(Object obj, InterfaceC1367Nd1 interfaceC1367Nd1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, InterfaceC1367Nd1 interfaceC1367Nd12, Object obj8, int i) {
        super(2);
        this.O = i;
        this.P = obj;
        this.Q = interfaceC1367Nd1;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
        this.V = obj6;
        this.W = obj7;
        this.X = interfaceC1367Nd12;
        this.Y = obj8;
    }
}
