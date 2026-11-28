package defpackage;

import java.util.LinkedHashMap;

/* renamed from: hs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4681hs1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2078Tz0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4681hs1(C2078Tz0 c2078Tz0, String str, String str2, int i) {
        super(2);
        this.O = i;
        this.P = c2078Tz0;
        this.Q = str;
        this.R = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0589Fq2 c0589Fq2;
        C3677ds1 c3677ds1;
        switch (this.O) {
            case 0:
                return new C1727Qp1(C0589Fq2.a, Boolean.valueOf(((C3928es1) obj).a(this.P, this.Q, this.R, ((Number) obj2).longValue())));
            case 1:
                return new C1727Qp1(C0589Fq2.a, Boolean.valueOf(((C3928es1) obj).b(this.P, this.Q, this.R, ((Number) obj2).longValue())));
            default:
                C3928es1 c3928es1 = (C3928es1) obj;
                long longValue = ((Number) obj2).longValue();
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                LinkedHashMap linkedHashMap = c3928es1.a;
                C2078Tz0 c2078Tz0 = this.P;
                String str = this.R;
                boolean z = false;
                if (c2078Tz0 != null) {
                    String str2 = c2078Tz0.a;
                    if (!AbstractC2396Xa2.p(str2)) {
                        EnumC5932ms1 c = AbstractC4072fR2.c(c2078Tz0.b);
                        if (c == null || c.O) {
                            C3677ds1 c3677ds12 = (C3677ds1) linkedHashMap.get(str2);
                            if (c3677ds12 == null) {
                                z = c3928es1.b(c2078Tz0, "", str, longValue);
                                c3928es1.d(str2);
                            } else if (c3677ds12.c.O) {
                                EnumC5932ms1 enumC5932ms1 = EnumC5932ms1.Q;
                                String p0 = AbstractC1564Pa2.p0(4000, str);
                                if (AbstractC2396Xa2.p(p0)) {
                                    p0 = c3677ds12.i;
                                }
                                c0589Fq2 = c0589Fq22;
                                linkedHashMap.put(str2, C3677ds1.a(c3677ds12, null, enumC5932ms1, 0, null, longValue, 0L, p0, 0.0d, false, null, false, null, null, 32443));
                                z = true;
                                return new C1727Qp1(c0589Fq2, Boolean.valueOf(z));
                            }
                        } else {
                            C3677ds1 c3677ds13 = (C3677ds1) linkedHashMap.get(str2);
                            String str3 = c3677ds13 != null ? c3677ds13.b : null;
                            if (str3 == null) {
                                str3 = "";
                            }
                            z = c3928es1.a(c2078Tz0, str3, str, longValue);
                        }
                        c0589Fq2 = c0589Fq22;
                        return new C1727Qp1(c0589Fq2, Boolean.valueOf(z));
                    }
                }
                c0589Fq2 = c0589Fq22;
                String str4 = this.Q;
                if (str4 != null && (c3677ds1 = (C3677ds1) linkedHashMap.get(str4)) != null && c3677ds1.c.O) {
                    linkedHashMap.put(c3677ds1.a, C3677ds1.a(c3677ds1, null, EnumC5932ms1.U, 0, null, longValue, longValue, AbstractC1564Pa2.p0(4000, str), 0.0d, true, null, false, null, null, 31291));
                    z = true;
                }
                return new C1727Qp1(c0589Fq2, Boolean.valueOf(z));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4681hs1(String str, C2078Tz0 c2078Tz0, String str2) {
        super(2);
        this.O = 2;
        this.Q = str;
        this.P = c2078Tz0;
        this.R = str2;
    }
}
