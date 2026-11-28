package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: Zw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2691Zw1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3197bx1 R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2691Zw1(C3197bx1 c3197bx1, C0204By1 c0204By1, String str, CS cs) {
        super(2, cs);
        this.R = c3197bx1;
        this.S = c0204By1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2691Zw1 c2691Zw1 = (C2691Zw1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2691Zw1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2691Zw1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object c2491Xy1;
        Object rk1;
        Object e;
        Object c2491Xy12;
        LX2.c(obj);
        int i = this.R.a;
        C0204By1 c0204By1 = this.S;
        int i2 = c0204By1.G;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == i2) {
            String str = this.T;
            List list = C2954az1.a;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("t");
                if (optString.length() == 0) {
                    c2491Xy1 = new C2491Xy1("no t");
                } else {
                    try {
                        if (optString.equals("ok")) {
                            Integer i3 = C2954az1.i("id", jSONObject);
                            if (i3 != null) {
                                e = new C2595Yy1(i3.intValue(), jSONObject);
                                c2491Xy1 = e;
                            } else {
                                c2491Xy12 = new C2491Xy1("ok without id");
                                c2491Xy1 = c2491Xy12;
                            }
                        } else {
                            if (optString.equals("err")) {
                                Integer i4 = C2954az1.i("id", jSONObject);
                                if (i4 != null) {
                                    int intValue = i4.intValue();
                                    String optString2 = jSONObject.optString("code");
                                    if (optString2.length() == 0) {
                                        optString2 = "unknown";
                                    }
                                    C2283Vy1 c2283Vy1 = new C2283Vy1(intValue, optString2, jSONObject.optString("msg"), jSONObject.optString("reason"));
                                    c2283Vy1.e = jSONObject;
                                    e = c2283Vy1;
                                } else {
                                    c2491Xy12 = new C2491Xy1("err without id");
                                    c2491Xy1 = c2491Xy12;
                                }
                            } else {
                                e = C2954az1.e(optString, jSONObject);
                            }
                            c2491Xy1 = e;
                        }
                    } catch (Exception e2) {
                        c2491Xy1 = new C2491Xy1(AbstractC3830eU.j(optString, ": ", e2.getClass().getSimpleName()));
                    }
                }
            } catch (Exception unused) {
                c2491Xy1 = new C2491Xy1("not json");
            }
            if (c2491Xy1 instanceof C2595Yy1) {
                C2595Yy1 c2595Yy1 = (C2595Yy1) c2491Xy1;
                ML ml = (ML) c0204By1.T.remove(Integer.valueOf(c2595Yy1.a));
                if (ml != null) {
                    ((NL) ml).h0(new C4199fx1(c2595Yy1.b));
                }
            } else if (c2491Xy1 instanceof C2283Vy1) {
                C2283Vy1 c2283Vy12 = (C2283Vy1) c2491Xy1;
                ML ml2 = (ML) c0204By1.T.remove(Integer.valueOf(c2283Vy12.a));
                if (ml2 != null) {
                    ((NL) ml2).h0(new C3697dx1(c2283Vy12.b, c2283Vy12.c, c2283Vy12.d, c2283Vy12.e));
                }
            } else if (c2491Xy1 instanceof C2387Wy1) {
                try {
                    c0204By1.x(((C2387Wy1) c2491Xy1).a);
                    rk1 = c0589Fq2;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Throwable a = SK1.a(rk1);
                if (a != null) {
                    C0204By1.S("event failed ".concat(a.getClass().getSimpleName()));
                }
            } else if (c2491Xy1 instanceof C2699Zy1) {
                C2699Zy1 c2699Zy1 = (C2699Zy1) c2491Xy1;
                if (!TX2.b(c2699Zy1.a, c0204By1.P)) {
                    String str2 = c2699Zy1.a;
                    c0204By1.P = str2;
                    C0204By1.S("unknown frame ".concat(AbstractC1564Pa2.p0(40, str2)));
                }
            } else if (c2491Xy1 instanceof C2491Xy1) {
                c0204By1.s++;
                if (c0204By1.s <= 5 || c0204By1.s % 100 == 0) {
                    C0204By1.S("malformed frame #" + c0204By1.s + " " + AbstractC1564Pa2.p0(60, ((C2491Xy1) c2491Xy1).a));
                }
            }
        }
        return c0589Fq2;
    }
}
