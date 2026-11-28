package defpackage;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: gH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4282gH1 {
    public static final C0555Fi0 f = new Object();
    public static volatile C4282gH1 g;
    public final Context a;
    public final IW1 b;
    public final M92 c;
    public final M92 d;
    public final C0868Ii1 e;

    public C4282gH1(Context context) {
        this.a = context;
        this.b = IW1.g.d(context);
        M92 b = AbstractC8066vP2.b(null);
        this.c = b;
        this.d = b;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(10L, timeUnit);
        this.e = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
    }

    public static final C3530dH1 a(C4282gH1 c4282gH1, JSONObject jSONObject) {
        c4282gH1.getClass();
        JSONObject optJSONObject = jSONObject.optJSONObject("totals");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("referrals");
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        double d = 0.0d;
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            int i = 0;
            while (i < length) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                if (optJSONObject2 != null) {
                    c5040jJ0.add(new C3279cH1(optJSONObject2.optString("refereeEmail"), optJSONObject2.optString("plan"), optJSONObject2.optDouble("commissionAmount", d), optJSONObject2.optString("status")));
                }
                i++;
                d = 0.0d;
            }
        }
        return new C3530dH1(jSONObject.optBoolean("enabled", true), jSONObject.optInt("percent", 10), jSONObject.optInt("minPayout", 200), jSONObject.optString("code"), jSONObject.optString("link"), optJSONObject.optInt("count", 0), optJSONObject.optDouble("pending", 0.0d), optJSONObject.optDouble("approved", 0.0d), optJSONObject.optDouble("paid", 0.0d), AbstractC4716i03.e(c5040jJ0));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(CS cs) {
        C3780eH1 c3780eH1;
        int i;
        C4282gH1 c4282gH1;
        String str;
        C4282gH1 c4282gH12;
        C3530dH1 c3530dH1;
        if (cs instanceof C3780eH1) {
            c3780eH1 = (C3780eH1) cs;
            int i2 = c3780eH1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3780eH1.T = i2 - Integer.MIN_VALUE;
                Object obj = c3780eH1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3780eH1.T;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    c3780eH1.Q = this;
                    c3780eH1.T = 1;
                    obj = this.b.k(c3780eH1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4282gH1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4282gH12 = c3780eH1.Q;
                        LX2.c(obj);
                        c3530dH1 = (C3530dH1) obj;
                        if (c3530dH1 != null) {
                            M92 m92 = c4282gH12.c;
                            m92.getClass();
                            m92.j(null, c3530dH1);
                        }
                        return c0589Fq2;
                    }
                    c4282gH1 = c3780eH1.Q;
                    LX2.c(obj);
                }
                str = (String) obj;
                if (str.length() != 0) {
                    return c0589Fq2;
                }
                LV lv = AbstractC7349sY.b;
                C4031fH1 c4031fH1 = new C4031fH1(c4282gH1, str, null);
                c3780eH1.Q = c4282gH1;
                c3780eH1.T = 2;
                obj = KX2.h(lv, c4031fH1, c3780eH1);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c4282gH12 = c4282gH1;
                c3530dH1 = (C3530dH1) obj;
                if (c3530dH1 != null) {
                }
                return c0589Fq2;
            }
        }
        c3780eH1 = new C3780eH1(this, cs);
        Object obj2 = c3780eH1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3780eH1.T;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str.length() != 0) {
        }
    }
}
