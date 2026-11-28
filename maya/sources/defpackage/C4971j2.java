package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: j2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4971j2 {
    public static final C3841eW2 f = new C3841eW2(17);
    public static final C5744m71 g;
    public static final String h;
    public static volatile C4971j2 i;
    public final Context a;
    public final C0021Ae2 b = new C0021Ae2(new Z1(this));
    public final C0868Ii1 c;
    public volatile boolean d;
    public volatile InterfaceC0439Ef0 e;

    static {
        Pattern pattern = C5744m71.d;
        g = AbstractC7583tU.c("application/json");
        h = YO2.g("V+VWCrcycZxirgL5borwc0v0UBO3ZDfFdPkD9CyL63g=");
    }

    public C4971j2(Context context) {
        this.a = context;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(12L, timeUnit);
        this.c = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
    }

    public static final String a(C4971j2 c4971j2) {
        if (!c4971j2.i()) {
            return null;
        }
        String f2 = RU2.f(c4971j2.h().getString("refresh", null));
        return f2 == null ? RU2.f(c4971j2.h().getString("access", null)) : f2;
    }

    public static final KF1 b(C4971j2 c4971j2, int i2, boolean z) {
        int C = AbstractC8195vw.C(AbstractC9106zZ2.d(i2, z));
        if (C == 0) {
            return KF1.Q;
        }
        if (C != 5) {
            if (C == 2) {
                return KF1.S;
            }
            if (C != 3) {
                return KF1.R;
            }
        }
        return KF1.P;
    }

    public static final C1727Qp1 c(C4971j2 c4971j2, String str, String str2, JSONObject jSONObject, String str3) {
        c4971j2.getClass();
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(c4971j2.e() + str2);
            oj1.c.p("Authorization", "Bearer ".concat(str3));
            if (str.equals("POST")) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                String jSONObject2 = jSONObject.toString();
                C5744m71 c5744m71 = g;
                Charset charset = GC.a;
                if (c5744m71 != null) {
                    Charset a = c5744m71.a(null);
                    if (a == null) {
                        Pattern pattern = C5744m71.d;
                        c5744m71 = AbstractC7583tU.d(c5744m71 + "; charset=utf-8");
                    } else {
                        charset = a;
                    }
                }
                byte[] bytes = jSONObject2.getBytes(charset);
                int length = bytes.length;
                AbstractC1013Js2.c(bytes.length, 0, length);
                oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            }
            JK1 f2 = c4971j2.c.b(oj1.a()).f();
            try {
                Integer valueOf = Integer.valueOf(f2.Q);
                YE1 ye1 = f2.T;
                C1727Qp1 c1727Qp1 = new C1727Qp1(valueOf, ye1 != null ? ye1.y() : null);
                PZ2.s(f2, null);
                return c1727Qp1;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static final void d(C4971j2 c4971j2, JSONObject jSONObject) {
        c4971j2.h().edit().putString("access", jSONObject.optString("access")).putString("refresh", jSONObject.optString("refresh", c4971j2.h().getString("refresh", ""))).putString("base_url", c4971j2.e()).apply();
    }

    public static RK1 f(int i2, boolean z) {
        return new RK1(new ZI0(AbstractC9106zZ2.d(i2, z)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r3 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String e() {
        String str;
        String string = h().getString("base_url", null);
        if (string != null) {
            str = AbstractC2396Xa2.p(string) ^ true ? string : null;
        }
        str = h;
        return AbstractC1564Pa2.v0(str, '/');
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, CS cs) {
        T1 t1;
        int i2;
        if (cs instanceof T1) {
            t1 = (T1) cs;
            int i3 = t1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                t1.S = i3 - Integer.MIN_VALUE;
                Object obj = t1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = t1.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    U1 u1 = new U1(this, str, null);
                    t1.S = 1;
                    obj = KX2.h(lv, u1, t1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        t1 = new T1(this, cs);
        Object obj2 = t1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = t1.S;
        if (i2 != 0) {
        }
        return ((SK1) obj2).N;
    }

    public final SharedPreferences h() {
        return (SharedPreferences) this.b.getValue();
    }

    public final boolean i() {
        String string = h().getString("access", null);
        return (string == null || AbstractC2396Xa2.p(string) || h().getLong("device_row_id", 0L) <= 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        V1 v1;
        int i2;
        if (cs instanceof V1) {
            v1 = (V1) cs;
            int i3 = v1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                v1.S = i3 - Integer.MIN_VALUE;
                Object obj = v1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = v1.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    W1 w1 = new W1(this, str, null);
                    v1.S = 1;
                    obj = KX2.h(lv, w1, v1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        v1 = new V1(this, cs);
        Object obj2 = v1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = v1.S;
        if (i2 != 0) {
        }
        return ((SK1) obj2).N;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, String str2, CS cs) {
        X1 x1;
        int i2;
        if (cs instanceof X1) {
            x1 = (X1) cs;
            int i3 = x1.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                x1.S = i3 - Integer.MIN_VALUE;
                Object obj = x1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = x1.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    Y1 y1 = new Y1(this, str, str2, null);
                    x1.S = 1;
                    obj = KX2.h(lv, y1, x1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        x1 = new X1(this, cs);
        Object obj2 = x1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = x1.S;
        if (i2 != 0) {
        }
        return ((SK1) obj2).N;
    }

    public final C1727Qp1 l(String str, String str2, String str3, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object rk1;
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(str3 + str);
            String jSONObject3 = jSONObject.toString();
            C5744m71 c5744m71 = g;
            Charset charset = GC.a;
            if (c5744m71 != null) {
                Charset a = c5744m71.a(null);
                if (a == null) {
                    Pattern pattern = C5744m71.d;
                    c5744m71 = AbstractC7583tU.d(c5744m71 + "; charset=utf-8");
                } else {
                    charset = a;
                }
            }
            byte[] bytes = jSONObject3.getBytes(charset);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, 0, length);
            oj1.d("POST", new RJ1(c5744m71, length, bytes, 0));
            if (str2 != null) {
                oj1.c.p("Authorization", "Bearer ".concat(str2));
            }
            JK1 f2 = this.c.b(oj1.a()).f();
            int i2 = f2.Q;
            try {
                YE1 ye1 = f2.T;
                String y = ye1 != null ? ye1.y() : null;
                if (i2 / 100 != 2 || y == null) {
                    jSONObject2 = null;
                } else {
                    try {
                        rk1 = new JSONObject(y);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    jSONObject2 = (JSONObject) rk1;
                }
                C1727Qp1 c1727Qp1 = new C1727Qp1(Integer.valueOf(i2), jSONObject2);
                PZ2.s(f2, null);
                return c1727Qp1;
            } finally {
            }
        } catch (Exception unused) {
            return new C1727Qp1(0, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, String str2, String str3, CS cs) {
        C3217c2 c3217c2;
        int i2;
        if (cs instanceof C3217c2) {
            c3217c2 = (C3217c2) cs;
            int i3 = c3217c2.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3217c2.S = i3 - Integer.MIN_VALUE;
                Object obj = c3217c2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3217c2.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C3468d2 c3468d2 = new C3468d2(this, null, str, str2, str3);
                    c3217c2.S = 1;
                    obj = KX2.h(lv, c3468d2, c3217c2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        c3217c2 = new C3217c2(this, cs);
        Object obj2 = c3217c2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3217c2.S;
        if (i2 != 0) {
        }
        return ((SK1) obj2).N;
    }

    public final String o() {
        String string = h().getString("refresh", null);
        if (string == null) {
            return null;
        }
        C1727Qp1 l = l("/auth/refresh", null, e(), AbstractC8195vw.q("refresh", string));
        int intValue = ((Number) l.N).intValue();
        JSONObject jSONObject = (JSONObject) l.O;
        if (intValue == 401) {
            this.d = true;
            h().edit().clear().apply();
            try {
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.e;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("access", "");
        if (AbstractC2396Xa2.p(optString)) {
            return null;
        }
        SharedPreferences.Editor edit = h().edit();
        edit.putString("access", optString);
        String optString2 = jSONObject.optString("refresh");
        String str = AbstractC2396Xa2.p(optString2) ^ true ? optString2 : null;
        if (str != null) {
            edit.putString("refresh", str);
        }
        edit.apply();
        return optString;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(String str, String str2, String str3, CS cs) {
        C3718e2 c3718e2;
        int i2;
        if (cs instanceof C3718e2) {
            c3718e2 = (C3718e2) cs;
            int i3 = c3718e2.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3718e2.S = i3 - Integer.MIN_VALUE;
                Object obj = c3718e2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3718e2.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C3969f2 c3969f2 = new C3969f2(this, null, str, str2, str3);
                    c3718e2.S = 1;
                    obj = KX2.h(lv, c3969f2, c3718e2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        c3718e2 = new C3718e2(this, cs);
        Object obj2 = c3718e2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3718e2.S;
        if (i2 != 0) {
        }
        return ((SK1) obj2).N;
    }

    public final String q() {
        String string = h().getString("access", null);
        if (string != null) {
            if (!(!AbstractC2396Xa2.p(string))) {
                string = null;
            }
            if (string != null) {
                return AbstractC3830eU.j(AbstractC2396Xa2.s(AbstractC2396Xa2.s(e(), "https://", "wss://", false), "http://", "ws://", false), "/relay/ws?token=", string);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(String str, String str2, String str3, CS cs) {
        C4220g2 c4220g2;
        int i2;
        if (cs instanceof C4220g2) {
            c4220g2 = (C4220g2) cs;
            int i3 = c4220g2.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4220g2.S = i3 - Integer.MIN_VALUE;
                Object obj = c4220g2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c4220g2.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C4471h2 c4471h2 = new C4471h2(this, null, str, str2, str3);
                    c4220g2.S = 1;
                    obj = KX2.h(lv, c4471h2, c4220g2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        c4220g2 = new C4220g2(this, cs);
        Object obj2 = c4220g2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4220g2.S;
        if (i2 != 0) {
        }
        return ((SK1) obj2).N;
    }
}
