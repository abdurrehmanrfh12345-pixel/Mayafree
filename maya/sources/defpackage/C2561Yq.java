package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import org.json.JSONObject;

/* renamed from: Yq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2561Yq extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2561Yq(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(2);
        this.Q = interfaceC0543Ff0;
        this.P = z;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02da  */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        long j;
        C6432os1 c6432os1;
        C6432os1 a;
        long j2;
        C9113zb1 c9113zb1;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    to.b0(-2131453284);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.Q;
                    boolean g = to.g(interfaceC0543Ff0);
                    Object Q = to.Q();
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
                    if (g || Q == OO.a) {
                        Q = new C2457Xq(interfaceC0543Ff0, interfaceC1367Nd1, (InterfaceC1367Nd1) this.S);
                        to.l0(Q);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
                    boolean z = false;
                    to.r(false);
                    if (!this.P && ((String) interfaceC1367Nd1.getValue()).length() > 0) {
                        z = true;
                    }
                    RX2.c(interfaceC0439Ef0, null, z, null, null, null, null, null, null, EM.a, to, 805306368, 506);
                }
                return C0589Fq2.a;
            case 1:
                C6682ps1 c6682ps1 = (C6682ps1) obj;
                long longValue = ((Number) obj2).longValue();
                JSONObject jSONObject = (JSONObject) this.Q;
                String k = jSONObject.isNull("where") ? "" : AbstractC8195vw.k("where", jSONObject);
                String optString = jSONObject.optString("saved_as");
                String optString2 = jSONObject.optString("error");
                C6432os1 a2 = c6682ps1.a((String) this.R);
                C6432os1 c6432os12 = null;
                if (a2 != null) {
                    C6432os1 c6432os13 = a2.b == 1 ? a2 : null;
                    if (c6432os13 != null) {
                        int i = c6432os13.h;
                        if (i != 5) {
                            EnumC6109na0 enumC6109na0 = EnumC6109na0.h0;
                            boolean z2 = this.P;
                            EnumC6109na0 enumC6109na02 = c6432os13.j;
                            if ((z2 || i != 9 || enumC6109na02 != enumC6109na0) && (z2 || i != 9 || enumC6109na02 != EnumC6109na0.f0)) {
                                if (z2) {
                                    c6432os1 = c6432os13;
                                    j = longValue;
                                    a = C6432os1.a(c6432os1, 0L, null, null, 5, c6432os13.d, null, "", optString, AbstractC1564Pa2.p0(500, k), null, null, j, false, false, false, false, 5496959);
                                } else {
                                    j = longValue;
                                    c6432os1 = c6432os13;
                                    a = C6432os1.a(c6432os1, 0L, null, null, 9, 0L, enumC6109na0, AbstractC1564Pa2.p0(300, optString2), null, null, null, null, j, false, false, false, false, 5503359);
                                }
                                c6432os12 = a;
                                c6682ps1.a.put(c6432os1.a, c6432os12);
                                return c6432os12 == null ? new C1727Qp1(null, Boolean.FALSE) : new C1727Qp1(C1631Pr1.a((C1631Pr1) this.S, c6682ps1, c6432os12.a, j), Boolean.TRUE);
                            }
                        }
                        j = longValue;
                        if (c6432os12 == null) {
                        }
                    }
                }
                j = longValue;
                c6432os12 = null;
                if (c6432os12 == null) {
                }
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i2 = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, c9113zb12);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(interfaceC0439Ef02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, a3);
                    YQ2.c(to2, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to2, i2, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.R;
                    String str = (String) interfaceC1367Nd12.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to2);
                    InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                    to2.b0(135499314);
                    boolean g2 = to2.g(interfaceC1367Nd12);
                    Object Q2 = to2.Q();
                    if (g2 || Q2 == OO.a) {
                        Q2 = new TR0(interfaceC1367Nd12, 29);
                        to2.l0(Q2);
                    }
                    to2.r(false);
                    AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q2, d, false, false, null, WN.l, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to2, 1573248, 12582912, 0, 1966008);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, 8));
                    to2.b0(135511605);
                    String str2 = (String) this.Q;
                    String h2 = str2 == null ? p13.h(R.string.toolsui_sites_public_at, new Object[]{(String) this.S, "getmaya.cloud"}, to2) : str2;
                    to2.r(false);
                    if (str2 != null) {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().k;
                    } else {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().q;
                    }
                    AbstractC2020Tk2.b(h2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    to2.b0(135520464);
                    if (this.P) {
                        String g3 = AT0.g(c9113zb12, 6, to2, R.string.toolsui_sites_replaces, to2);
                        C1589Ph.a.a();
                        c9113zb1 = c9113zb12;
                        AbstractC2020Tk2.b(g3, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    } else {
                        c9113zb1 = c9113zb12;
                    }
                    to2.r(false);
                    String g4 = AT0.g(c9113zb1, 6, to2, R.string.toolsui_sites_checked_note, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2561Yq(InterfaceC1367Nd1 interfaceC1367Nd1, String str, String str2, boolean z) {
        super(2);
        this.R = interfaceC1367Nd1;
        this.Q = str;
        this.S = str2;
        this.P = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2561Yq(JSONObject jSONObject, String str, boolean z, C1631Pr1 c1631Pr1) {
        super(2);
        this.Q = jSONObject;
        this.R = str;
        this.P = z;
        this.S = c1631Pr1;
    }
}
