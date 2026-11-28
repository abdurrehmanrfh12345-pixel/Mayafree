package defpackage;

import android.net.Uri;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Rr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1837Rr implements IQ1 {
    public final String a;
    public volatile String b;
    public final C0868Ii1 c;
    public final /* synthetic */ int d;
    public final String e;

    public C1837Rr(String str, char c) {
        this.a = str;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(10L, timeUnit);
        this.c = AbstractC8195vw.d(c0764Hi1, 25L, timeUnit, c0764Hi1);
    }

    @Override // defpackage.IQ1
    public final String a() {
        return this.b;
    }

    @Override // defpackage.IQ1
    public final boolean b() {
        return !AbstractC2396Xa2.p(this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00d8 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a4  */
    @Override // defpackage.IQ1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, CS cs, String str) {
        C1733Qr c1733Qr;
        int i2;
        Object obj;
        int i3;
        C1837Rr c1837Rr;
        String str2;
        C3582dU1 c3582dU1;
        int i4;
        int i5;
        C1837Rr c1837Rr2;
        Object obj2;
        String str3;
        C7384sg2 c7384sg2;
        int i6;
        int i7;
        C1837Rr c1837Rr3;
        Object obj3;
        String str4;
        switch (this.d) {
            case 0:
                if (cs instanceof C1733Qr) {
                    c1733Qr = (C1733Qr) cs;
                    int i8 = c1733Qr.U;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c1733Qr.U = i8 - Integer.MIN_VALUE;
                        Object obj4 = c1733Qr.S;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i2 = c1733Qr.U;
                        if (i2 != 0) {
                            LX2.c(obj4);
                            if (!b()) {
                                this.b = "no key";
                                return null;
                            }
                            this.b = null;
                            OJ1 oj1 = new OJ1();
                            oj1.f("https://api.search.brave.com/res/v1/web/search?q=" + Uri.encode(str) + "&count=" + i);
                            oj1.c.p("Accept", "application/json");
                            oj1.c.p("X-Subscription-Token", this.a);
                            PJ1 a = oj1.a();
                            c1733Qr.Q = this;
                            c1733Qr.R = i;
                            c1733Qr.U = 1;
                            obj = null;
                            obj4 = KX2.h(AbstractC7349sY.b, new C6513pC0(this, a, null), c1733Qr);
                            if (obj4 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i3 = i;
                            c1837Rr = this;
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i9 = c1733Qr.R;
                            c1837Rr = c1733Qr.Q;
                            LX2.c(obj4);
                            i3 = i9;
                            obj = null;
                        }
                        str2 = (String) obj4;
                        if (str2 != null) {
                            try {
                                JSONObject optJSONObject = new JSONObject(str2).optJSONObject("web");
                                if (optJSONObject != null) {
                                    return c1837Rr.d(optJSONObject.toString(), i3, "results", "url", "description");
                                }
                                c1837Rr.b = "no web block";
                            } catch (Exception e) {
                                c1837Rr.b = AbstractC5894mj.s("parse: ", e.getMessage());
                            }
                        }
                        return obj;
                    }
                }
                c1733Qr = new C1733Qr(this, cs);
                Object obj42 = c1733Qr.S;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i2 = c1733Qr.U;
                if (i2 != 0) {
                }
                str2 = (String) obj42;
                if (str2 != null) {
                }
                return obj;
            case 1:
                if (cs instanceof C3582dU1) {
                    c3582dU1 = (C3582dU1) cs;
                    int i10 = c3582dU1.U;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c3582dU1.U = i10 - Integer.MIN_VALUE;
                        Object obj5 = c3582dU1.S;
                        Object obj6 = EnumC7579tT.N;
                        i4 = c3582dU1.U;
                        if (i4 != 0) {
                            LX2.c(obj5);
                            if (!b()) {
                                this.b = "no key";
                                return null;
                            }
                            this.b = null;
                            OJ1 oj12 = new OJ1();
                            String encode = Uri.encode(str);
                            String str5 = this.a;
                            StringBuilder q = AbstractC5894mj.q("https://serpapi.com/search.json?engine=google&q=", i, encode, "&num=", "&api_key=");
                            q.append(str5);
                            oj12.f(q.toString());
                            PJ1 a2 = oj12.a();
                            c3582dU1.Q = this;
                            c3582dU1.R = i;
                            c3582dU1.U = 1;
                            Object h = KX2.h(AbstractC7349sY.b, new C6513pC0(this, a2, null), c3582dU1);
                            if (h == obj6) {
                                return obj6;
                            }
                            i5 = i;
                            c1837Rr2 = this;
                            obj2 = h;
                        } else {
                            if (i4 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i11 = c3582dU1.R;
                            C1837Rr c1837Rr4 = c3582dU1.Q;
                            LX2.c(obj5);
                            i5 = i11;
                            c1837Rr2 = c1837Rr4;
                            obj2 = obj5;
                        }
                        str3 = (String) obj2;
                        if (str3 != null) {
                            return c1837Rr2.d(str3, i5, "organic_results", "link", "snippet");
                        }
                        return null;
                    }
                }
                c3582dU1 = new C3582dU1(this, cs);
                Object obj52 = c3582dU1.S;
                Object obj62 = EnumC7579tT.N;
                i4 = c3582dU1.U;
                if (i4 != 0) {
                }
                str3 = (String) obj2;
                if (str3 != null) {
                }
                return null;
            default:
                if (cs instanceof C7384sg2) {
                    c7384sg2 = (C7384sg2) cs;
                    int i12 = c7384sg2.U;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c7384sg2.U = i12 - Integer.MIN_VALUE;
                        Object obj7 = c7384sg2.S;
                        Object obj8 = EnumC7579tT.N;
                        i6 = c7384sg2.U;
                        if (i6 != 0) {
                            LX2.c(obj7);
                            if (!b()) {
                                this.b = "no key";
                                return null;
                            }
                            this.b = null;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("api_key", this.a);
                            jSONObject.put("query", str);
                            jSONObject.put("max_results", i);
                            jSONObject.put("search_depth", "basic");
                            String jSONObject2 = jSONObject.toString();
                            OJ1 g = AbstractC4244g8.g("https://api.tavily.com/search");
                            g.c.p("Content-Type", "application/json");
                            Pattern pattern = C5744m71.d;
                            C5744m71 c = AbstractC7583tU.c("application/json");
                            Charset charset = GC.a;
                            Charset a3 = c.a(null);
                            if (a3 == null) {
                                c = AbstractC8195vw.c(c, "; charset=utf-8");
                            } else {
                                charset = a3;
                            }
                            byte[] bytes = jSONObject2.getBytes(charset);
                            int length = bytes.length;
                            AbstractC1013Js2.c(bytes.length, 0, length);
                            g.d("POST", new RJ1(c, length, bytes, 0));
                            PJ1 a4 = g.a();
                            c7384sg2.Q = this;
                            c7384sg2.R = i;
                            c7384sg2.U = 1;
                            Object h2 = KX2.h(AbstractC7349sY.b, new C6513pC0(this, a4, null), c7384sg2);
                            if (h2 == obj8) {
                                return obj8;
                            }
                            i7 = i;
                            c1837Rr3 = this;
                            obj3 = h2;
                        } else {
                            if (i6 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i13 = c7384sg2.R;
                            C1837Rr c1837Rr5 = c7384sg2.Q;
                            LX2.c(obj7);
                            i7 = i13;
                            c1837Rr3 = c1837Rr5;
                            obj3 = obj7;
                        }
                        str4 = (String) obj3;
                        if (str4 != null) {
                            return null;
                        }
                        return c1837Rr3.d(str4, i7, "results", "url", "content");
                    }
                }
                c7384sg2 = new C7384sg2(this, cs);
                Object obj72 = c7384sg2.S;
                Object obj82 = EnumC7579tT.N;
                i6 = c7384sg2.U;
                if (i6 != 0) {
                }
                str4 = (String) obj3;
                if (str4 != null) {
                }
        }
    }

    public final ArrayList d(String str, int i, String str2, String str3, String str4) {
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray(str2);
            if (optJSONArray != null && optJSONArray.length() != 0) {
                ArrayList arrayList = new ArrayList(Math.min(i, optJSONArray.length()));
                for (int i2 = 0; i2 < optJSONArray.length() && arrayList.size() < i; i2++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        String obj = AbstractC1564Pa2.s0(optJSONObject.optString(str3)).toString();
                        if (!AbstractC2396Xa2.p(obj)) {
                            arrayList.add(new VQ1(AbstractC1564Pa2.s0(optJSONObject.optString("title")).toString(), obj, AbstractC1564Pa2.s0(optJSONObject.optString(str4)).toString()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    return arrayList;
                }
                this.b = "no usable results";
                return null;
            }
            this.b = "no results";
            return null;
        } catch (Exception e) {
            this.b = AbstractC5894mj.s("parse: ", e.getMessage());
            return null;
        }
    }

    @Override // defpackage.IQ1
    public final String getName() {
        switch (this.d) {
            case 0:
                return this.e;
            case 1:
                return this.e;
            default:
                return this.e;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1837Rr(String str, int i) {
        this(str, (char) 0);
        this.d = i;
        switch (i) {
            case 1:
                this(str, (char) 0);
                this.e = "serpapi";
                return;
            case 2:
                this(str, (char) 0);
                this.e = "tavily";
                return;
            default:
                this.e = "brave";
                return;
        }
    }
}
