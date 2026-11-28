package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: qo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6915qo0 {
    public static final C3160bo0 v = new C3160bo0(0);
    public static final C5744m71 w;
    public static volatile C6915qo0 x;
    public final Context a;
    public final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public final C0868Ii1 c;
    public final C0868Ii1 d;
    public final Object e;
    public CB2 f;
    public boolean g;
    public F82 h;
    public F82 i;
    public volatile boolean j;
    public volatile long k;
    public volatile long l;
    public FX m;
    public final ConcurrentHashMap n;
    public final ConcurrentHashMap o;
    public final ConcurrentHashMap p;
    public final M92 q;
    public volatile InterfaceC0439Ef0 r;
    public volatile InterfaceC0959Jf0 s;
    public volatile InterfaceC0959Jf0 t;
    public volatile InterfaceC0543Ff0 u;

    static {
        Pattern pattern = C5744m71.d;
        w = AbstractC7583tU.c("application/json");
    }

    public C6915qo0(Context context) {
        this.a = context;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(12L, timeUnit);
        c0764Hi1.A = AbstractC1013Js2.b("interval", 20L, timeUnit);
        C0868Ii1 d = AbstractC8195vw.d(c0764Hi1, 0L, TimeUnit.MILLISECONDS, c0764Hi1);
        this.c = d;
        C0764Hi1 a = d.a();
        a.A = AbstractC1013Js2.b("interval", 0L, timeUnit);
        a.b(10L, timeUnit);
        a.d(15L, timeUnit);
        a.e(10L, timeUnit);
        this.d = new C0868Ii1(a);
        this.e = new Object();
        this.k = SystemClock.elapsedRealtime();
        this.l = 1000L;
        this.n = new ConcurrentHashMap();
        this.o = new ConcurrentHashMap();
        this.p = new ConcurrentHashMap();
        this.q = AbstractC8066vP2.b(Boolean.FALSE);
        this.r = C1378Ng0.q0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C6915qo0 c6915qo0, String str) {
        Object obj;
        JSONObject jSONObject;
        String optString;
        Object obj2;
        c6915qo0.getClass();
        C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
        try {
            jSONObject = new JSONObject(str);
            optString = jSONObject.optString("type");
        } catch (Exception unused) {
            obj = null;
        }
        if (optString != null) {
            switch (optString.hashCode()) {
                case -1335395429:
                    if (optString.equals("denied")) {
                        String optString2 = jSONObject.optString("id");
                        if (!(!AbstractC2396Xa2.p(optString2))) {
                            optString2 = null;
                        }
                        if (optString2 != null) {
                            obj2 = new C4922iq0(optString2);
                            obj = obj2;
                            break;
                        }
                    }
                    break;
                case -1276666629:
                    if (optString.equals("presence")) {
                        String optString3 = jSONObject.optString("id");
                        if (!(!AbstractC2396Xa2.p(optString3))) {
                            optString3 = null;
                        }
                        if (optString3 != null) {
                            obj2 = new C5172jq0(optString3, jSONObject.optBoolean("online", false));
                            obj = obj2;
                            break;
                        }
                    }
                    break;
                case -891595702:
                    if (optString.equals("sub.ok")) {
                        JSONArray optJSONArray = jSONObject.optJSONArray("boards");
                        if (optJSONArray == null) {
                            obj = new C5673lq0(H30.N);
                            break;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            int length = optJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                                if (optJSONObject != null) {
                                    String optString4 = optJSONObject.optString("id");
                                    if (!AbstractC2396Xa2.p(optString4)) {
                                        arrayList.add(optJSONObject.optBoolean("ok", false) ? new C0379Dq0(optString4, 0, optJSONObject.optBoolean("online", false)) : new C0379Dq0(optString4, TX2.b(optJSONObject.optString("why"), "unknown") ? 2 : 1, false));
                                    }
                                }
                            }
                            obj2 = new C5673lq0(arrayList);
                            obj = obj2;
                            break;
                        }
                    }
                    break;
                case 112800:
                    if (optString.equals("res")) {
                        String optString5 = jSONObject.optString("id");
                        String optString6 = jSONObject.optString("req");
                        if (!AbstractC2396Xa2.p(optString5) && !AbstractC2396Xa2.p(optString6)) {
                            obj2 = new C5423kq0(optString5, optString6, jSONObject);
                            obj = obj2;
                            break;
                        }
                    }
                    break;
                case 738943668:
                    if (optString.equals("changed")) {
                        String optString7 = jSONObject.optString("id");
                        if (!(!AbstractC2396Xa2.p(optString7))) {
                            optString7 = null;
                        }
                        if (optString7 != null) {
                            obj2 = new C4672hq0(optString7, AbstractC0483Eq0.b(jSONObject));
                            obj = obj2;
                            break;
                        }
                    }
                    break;
            }
            if (obj != null) {
                return;
            }
            if (obj instanceof C5423kq0) {
                C5423kq0 c5423kq0 = (C5423kq0) obj;
                String k = AbstractC8195vw.k("key", c5423kq0.c);
                Locale locale = Locale.ROOT;
                String lowerCase = k.toLowerCase(locale);
                if (c5423kq0.c.optBoolean("ok", false) && AbstractC0483Eq0.a.e(lowerCase)) {
                    c6915qo0.p.put(c5423kq0.a.toUpperCase(locale), new C3410co0(SystemClock.elapsedRealtime(), lowerCase));
                }
                ML ml = (ML) c6915qo0.n.remove(c5423kq0.b);
                if (ml != null) {
                    ((NL) ml).h0(c5423kq0.c);
                    return;
                }
                return;
            }
            if (obj instanceof C5673lq0) {
                for (C0379Dq0 c0379Dq0 : ((C5673lq0) obj).a) {
                    String upperCase = c0379Dq0.a.toUpperCase(Locale.ROOT);
                    int i2 = c0379Dq0.c;
                    int i3 = i2 == 0 ? -1 : AbstractC3660do0.a[AbstractC8195vw.C(i2)];
                    if (i3 == -1) {
                        try {
                            InterfaceC0959Jf0 interfaceC0959Jf0 = c6915qo0.s;
                            if (interfaceC0959Jf0 != null) {
                                interfaceC0959Jf0.j(upperCase, Boolean.valueOf(c0379Dq0.b));
                            }
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    } else if (i3 == 1) {
                        c6915qo0.o.remove(upperCase);
                        try {
                            InterfaceC0959Jf0 interfaceC0959Jf02 = c6915qo0.s;
                            if (interfaceC0959Jf02 != null) {
                                interfaceC0959Jf02.j(upperCase, null);
                            }
                        } catch (Exception e2) {
                            e2.getMessage();
                        }
                    } else if (i3 == 2) {
                        c6915qo0.j(upperCase);
                    }
                }
                return;
            }
            if (obj instanceof C5172jq0) {
                try {
                    InterfaceC0959Jf0 interfaceC0959Jf03 = c6915qo0.s;
                    if (interfaceC0959Jf03 != null) {
                        interfaceC0959Jf03.j(((C5172jq0) obj).a.toUpperCase(Locale.ROOT), Boolean.valueOf(((C5172jq0) obj).b));
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e3.getMessage();
                    return;
                }
            }
            if (!(obj instanceof C4672hq0)) {
                if (obj instanceof C4922iq0) {
                    c6915qo0.j(((C4922iq0) obj).a.toUpperCase(Locale.ROOT));
                    return;
                }
                return;
            } else {
                if (true ^ ((C4672hq0) obj).b.isEmpty()) {
                    try {
                        InterfaceC0959Jf0 interfaceC0959Jf04 = c6915qo0.t;
                        if (interfaceC0959Jf04 != null) {
                            interfaceC0959Jf04.j(((C4672hq0) obj).a.toUpperCase(Locale.ROOT), ((C4672hq0) obj).b);
                            return;
                        }
                        return;
                    } catch (Exception e4) {
                        e4.getMessage();
                        return;
                    }
                }
                return;
            }
        }
        obj2 = null;
        obj = obj2;
        if (obj != null) {
        }
    }

    public static final void b(C6915qo0 c6915qo0) {
        synchronized (c6915qo0.e) {
            if (c6915qo0.g) {
                long j = c6915qo0.l;
                c6915qo0.l = BU2.i(c6915qo0.l * 2, 15000L);
                F82 f82 = c6915qo0.h;
                if (f82 != null) {
                    f82.g(null);
                }
                c6915qo0.h = KX2.d(c6915qo0.b, null, 0, new C6165no0(j, c6915qo0, null), 3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs) {
        C3911eo0 c3911eo0;
        int i;
        boolean z;
        if (cs instanceof C3911eo0) {
            c3911eo0 = (C3911eo0) cs;
            int i2 = c3911eo0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3911eo0.S = i2 - Integer.MIN_VALUE;
                Object obj = c3911eo0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3911eo0.S;
                if (i != 0) {
                    LX2.c(obj);
                    this.k = SystemClock.elapsedRealtime();
                    if (this.j) {
                        return Boolean.TRUE;
                    }
                    synchronized (this.e) {
                        z = this.g;
                    }
                    if (z) {
                        this.l = 1000L;
                        e();
                    } else {
                        m();
                    }
                    C4162fo0 c4162fo0 = new C4162fo0(this, null);
                    c3911eo0.S = 1;
                    obj = AbstractC6067nP2.e(12000L, c4162fo0, c3911eo0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Boolean bool = (Boolean) obj;
                return Boolean.valueOf(bool == null ? bool.booleanValue() : false);
            }
        }
        c3911eo0 = new C3911eo0(this, cs);
        Object obj2 = c3911eo0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3911eo0.S;
        if (i != 0) {
        }
        Boolean bool2 = (Boolean) obj2;
        return Boolean.valueOf(bool2 == null ? bool2.booleanValue() : false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, String str2, String str3, String str4, CS cs) {
        C4413go0 c4413go0;
        Object obj;
        int i;
        C6915qo0 c6915qo0;
        if (cs instanceof C4413go0) {
            c4413go0 = (C4413go0) cs;
            int i2 = c4413go0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4413go0.X = i2 - Integer.MIN_VALUE;
                C4413go0 c4413go02 = c4413go0;
                obj = c4413go02.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4413go02.X;
                if (i != 0) {
                    LX2.c(obj);
                    c4413go02.Q = this;
                    c4413go02.R = str;
                    c4413go02.S = str2;
                    c4413go02.T = str3;
                    c4413go02.U = str4;
                    c4413go02.X = 1;
                    obj = c(c4413go02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6915qo0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return AbstractC0483Eq0.a((JSONObject) obj);
                    }
                    str4 = c4413go02.U;
                    str3 = c4413go02.T;
                    str2 = c4413go02.S;
                    str = c4413go02.R;
                    c6915qo0 = c4413go02.Q;
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return C2454Xp0.a;
                }
                String uuid = UUID.randomUUID().toString();
                C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
                String jSONObject = AbstractC8195vw.A("type", "password", "id", str).put("key", str2).put("req", uuid).put("old", str3).put("new", str4).toString();
                c4413go02.Q = null;
                c4413go02.R = null;
                c4413go02.S = null;
                c4413go02.T = null;
                c4413go02.U = null;
                c4413go02.X = 2;
                obj = c6915qo0.k(uuid, jSONObject, false, 10000L, 10000L, c4413go02);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                return AbstractC0483Eq0.a((JSONObject) obj);
            }
        }
        c4413go0 = new C4413go0(this, cs);
        C4413go0 c4413go022 = c4413go0;
        obj = c4413go022.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4413go022.X;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public final void e() {
        synchronized (this.e) {
            if (this.g && this.f == null) {
                C0868Ii1 c0868Ii1 = this.c;
                OJ1 oj1 = new OJ1();
                oj1.f("wss://sync.hunterislive.online/home/ws");
                this.f = c0868Ii1.c(oj1.a(), new C6137nh0(this, 1));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, String str2, int i, String str3, CS cs) {
        C4664ho0 c4664ho0;
        int i2;
        String str4;
        String str5;
        String str6;
        int i3;
        Object c;
        C6915qo0 c6915qo0;
        String str7;
        Object obj;
        Object obj2;
        int i4;
        String str8;
        String str9;
        C6915qo0 c6915qo02;
        int i5;
        JSONObject jSONObject;
        int i6;
        C6915qo0 c6915qo03;
        JSONObject jSONObject2;
        String str10;
        String str11;
        C6915qo0 c6915qo04;
        if (cs instanceof C4664ho0) {
            c4664ho0 = (C4664ho0) cs;
            int i7 = c4664ho0.X;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c4664ho0.X = i7 - Integer.MIN_VALUE;
                Object obj3 = c4664ho0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c4664ho0.X;
                if (i2 != 0) {
                    LX2.c(obj3);
                    c4664ho0.Q = this;
                    str4 = str;
                    c4664ho0.R = str4;
                    str5 = str2;
                    c4664ho0.S = str5;
                    str6 = str3;
                    c4664ho0.T = str6;
                    i3 = i;
                    c4664ho0.U = i3;
                    c4664ho0.X = 1;
                    c = c(c4664ho0);
                    if (c == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6915qo0 = this;
                } else if (i2 == 1) {
                    int i8 = c4664ho0.U;
                    str6 = (String) c4664ho0.T;
                    String str12 = c4664ho0.S;
                    String str13 = c4664ho0.R;
                    c6915qo0 = c4664ho0.Q;
                    LX2.c(obj3);
                    c = obj3;
                    str4 = str13;
                    i3 = i8;
                    str5 = str12;
                } else if (i2 == 2) {
                    i5 = c4664ho0.U;
                    str8 = c4664ho0.S;
                    str9 = c4664ho0.R;
                    c6915qo02 = c4664ho0.Q;
                    LX2.c(obj3);
                    obj2 = "on";
                    str7 = null;
                    obj = "off";
                    i4 = 1;
                    jSONObject = (JSONObject) obj3;
                    if (jSONObject == null || c6915qo02.j || i5 == 0) {
                        i6 = 3;
                        C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
                        boolean z = c6915qo02.j;
                        if (jSONObject == null) {
                        }
                    } else {
                        c4664ho0.Q = c6915qo02;
                        c4664ho0.R = str9;
                        c4664ho0.S = str8;
                        c4664ho0.T = jSONObject;
                        i6 = 3;
                        c4664ho0.X = 3;
                        Object c2 = c6915qo02.c(c4664ho0);
                        if (c2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6915qo03 = c6915qo02;
                        jSONObject2 = jSONObject;
                        obj3 = c2;
                        String str14 = str9;
                        str10 = str8;
                        str11 = str14;
                        if (((Boolean) obj3).booleanValue()) {
                        }
                    }
                } else {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6915qo04 = c4664ho0.Q;
                        LX2.c(obj3);
                        obj = "off";
                        i4 = 1;
                        i6 = 3;
                        obj2 = "on";
                        jSONObject = (JSONObject) obj3;
                        c6915qo02 = c6915qo04;
                        C6534pH1 c6534pH12 = AbstractC0483Eq0.a;
                        boolean z2 = c6915qo02.j;
                        if (jSONObject == null) {
                            return new C8422wq0(z2 ? i6 : i4);
                        }
                        if (jSONObject.optBoolean("denied", false)) {
                            return new C8422wq0(5);
                        }
                        if (jSONObject.optBoolean("offline", false)) {
                            return new C8422wq0(2);
                        }
                        if (!jSONObject.optBoolean("ok", false)) {
                            return new C8422wq0(4);
                        }
                        String lowerCase = AbstractC8195vw.k("state", jSONObject).toLowerCase(Locale.ROOT);
                        return (lowerCase.equals(obj2) || lowerCase.equals(obj)) ? new C8672xq0(lowerCase, AbstractC0483Eq0.b(jSONObject)) : new C8422wq0(4);
                    }
                    jSONObject2 = (JSONObject) c4664ho0.T;
                    String str15 = c4664ho0.S;
                    String str16 = c4664ho0.R;
                    C6915qo0 c6915qo05 = c4664ho0.Q;
                    LX2.c(obj3);
                    str7 = null;
                    obj = "off";
                    i4 = 1;
                    i6 = 3;
                    c6915qo03 = c6915qo05;
                    obj2 = "on";
                    str10 = str15;
                    str11 = str16;
                    if (((Boolean) obj3).booleanValue()) {
                        c6915qo02 = c6915qo03;
                        jSONObject = jSONObject2;
                        C6534pH1 c6534pH122 = AbstractC0483Eq0.a;
                        boolean z22 = c6915qo02.j;
                        if (jSONObject == null) {
                        }
                    } else {
                        c4664ho0.Q = c6915qo03;
                        c4664ho0.R = str7;
                        c4664ho0.S = str7;
                        c4664ho0.T = str7;
                        c4664ho0.X = 4;
                        C6915qo0 c6915qo06 = c6915qo03;
                        obj3 = c6915qo03.k(str11, str10, true, 4000L, 13000L, c4664ho0);
                        if (obj3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6915qo04 = c6915qo06;
                        jSONObject = (JSONObject) obj3;
                        c6915qo02 = c6915qo04;
                        C6534pH1 c6534pH1222 = AbstractC0483Eq0.a;
                        boolean z222 = c6915qo02.j;
                        if (jSONObject == null) {
                        }
                    }
                }
                if (((Boolean) c).booleanValue()) {
                    return new C8422wq0(1);
                }
                ?? r6 = (TX2.b(str6, "on") || TX2.b(str6, "off")) ? 1 : 0;
                String uuid = UUID.randomUUID().toString();
                C6534pH1 c6534pH13 = AbstractC0483Eq0.a;
                String jSONObject3 = AbstractC8195vw.A("type", "ctl", "id", str4).put("key", str5).put("req", uuid).put("ch", i3).put("action", str6).toString();
                c4664ho0.Q = c6915qo0;
                c4664ho0.R = uuid;
                c4664ho0.S = jSONObject3;
                c4664ho0.T = null;
                c4664ho0.U = r6;
                c4664ho0.X = 2;
                int i9 = r6;
                str7 = null;
                C6915qo0 c6915qo07 = c6915qo0;
                obj = "off";
                obj2 = "on";
                i4 = 1;
                Object k = c6915qo0.k(uuid, jSONObject3, r6, 4000L, 13000L, c4664ho0);
                if (k == enumC7579tT) {
                    return enumC7579tT;
                }
                str8 = jSONObject3;
                obj3 = k;
                str9 = uuid;
                c6915qo02 = c6915qo07;
                i5 = i9;
                jSONObject = (JSONObject) obj3;
                if (jSONObject == null) {
                }
                i6 = 3;
                C6534pH1 c6534pH12222 = AbstractC0483Eq0.a;
                boolean z2222 = c6915qo02.j;
                if (jSONObject == null) {
                }
            }
        }
        c4664ho0 = new C4664ho0(this, cs);
        Object obj32 = c4664ho0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4664ho0.X;
        if (i2 != 0) {
        }
        if (((Boolean) c).booleanValue()) {
        }
    }

    public final void g() {
        ConcurrentHashMap concurrentHashMap = this.n;
        List q0 = SK.q0(concurrentHashMap.values());
        concurrentHashMap.clear();
        Iterator it = q0.iterator();
        while (it.hasNext()) {
            ((NL) ((ML) it.next())).h0(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, String str2, CS cs) {
        C5415ko0 c5415ko0;
        Object obj;
        int i;
        C6915qo0 c6915qo0;
        JSONObject jSONObject;
        if (cs instanceof C5415ko0) {
            c5415ko0 = (C5415ko0) cs;
            int i2 = c5415ko0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5415ko0.V = i2 - Integer.MIN_VALUE;
                C5415ko0 c5415ko02 = c5415ko0;
                obj = c5415ko02.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5415ko02.V;
                C0067Aq0 c0067Aq0 = C0067Aq0.a;
                if (i != 0) {
                    LX2.c(obj);
                    c5415ko02.Q = this;
                    c5415ko02.R = str;
                    c5415ko02.S = str2;
                    c5415ko02.V = 1;
                    obj = c(c5415ko02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6915qo0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        jSONObject = (JSONObject) obj;
                        C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
                        if (jSONObject != null) {
                            return c0067Aq0;
                        }
                        if (jSONObject.optBoolean("denied", false)) {
                            return C9172zq0.a;
                        }
                        if (jSONObject.optBoolean("offline", false) || !jSONObject.optBoolean("ok", false)) {
                            return c0067Aq0;
                        }
                        Map b = AbstractC0483Eq0.b(jSONObject);
                        return b.isEmpty() ? c0067Aq0 : new C0171Bq0(b);
                    }
                    str2 = c5415ko02.S;
                    str = c5415ko02.R;
                    c6915qo0 = c5415ko02.Q;
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return c0067Aq0;
                }
                String uuid = UUID.randomUUID().toString();
                C6534pH1 c6534pH12 = AbstractC0483Eq0.a;
                String jSONObject2 = AbstractC8195vw.A("type", "state", "id", str).put("key", str2).put("req", uuid).toString();
                c5415ko02.Q = null;
                c5415ko02.R = null;
                c5415ko02.S = null;
                c5415ko02.V = 2;
                obj = c6915qo0.k(uuid, jSONObject2, false, 4000L, 4000L, c5415ko02);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                jSONObject = (JSONObject) obj;
                C6534pH1 c6534pH13 = AbstractC0483Eq0.a;
                if (jSONObject != null) {
                }
            }
        }
        c5415ko0 = new C5415ko0(this, cs);
        C5415ko0 c5415ko022 = c5415ko0;
        obj = c5415ko022.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5415ko022.V;
        C0067Aq0 c0067Aq02 = C0067Aq0.a;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public final void i() {
        boolean z;
        LinkedHashMap p = p();
        if (p.isEmpty()) {
            n();
            return;
        }
        this.k = SystemClock.elapsedRealtime();
        synchronized (this.e) {
            z = this.g;
        }
        if (!z) {
            m();
        } else {
            if (!this.j || p.equals(CP0.m(this.o))) {
                return;
            }
            o();
        }
    }

    public final void j(String str) {
        String str2 = (String) this.o.remove(str);
        String str3 = (String) p().get(str);
        if (str3 != null && !str3.equals(str2)) {
            o();
            return;
        }
        try {
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.u;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(str);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:(4:11|12|13|14)(2:16|17))(6:18|19|20|21|22|(6:27|(1:45)(2:31|(2:33|34)(1:35))|36|37|38|(2:40|41)(4:42|(1:44)|22|(0)(4:24|(1:26)|13|14)))(0)))(4:51|52|53|(2:55|56)(5:57|58|37|38|(0)(0)))|49|50))|63|6|7|(0)(0)|49|50) */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0036, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x0031, B:22:0x00c0, B:24:0x00c9, B:29:0x00e7, B:31:0x00f5, B:37:0x008d, B:42:0x009f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x0031, B:22:0x00c0, B:24:0x00c9, B:29:0x00e7, B:31:0x00f5, B:37:0x008d, B:42:0x009f), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [lo0] */
    /* JADX WARN: Type inference failed for: r3v3, types: [qo0] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v5, types: [ML] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00bd -> B:22:0x00c0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, String str2, boolean z, long j, long j2, CS cs) {
        ?? r3;
        int i;
        String str3;
        NL nl;
        C5665lo0 c5665lo0;
        long currentTimeMillis;
        boolean z2;
        long j3;
        C6915qo0 c6915qo0;
        long currentTimeMillis2;
        CS cs2;
        String str4 = str;
        if (cs instanceof C5665lo0) {
            C5665lo0 c5665lo02 = (C5665lo0) cs;
            int i2 = c5665lo02.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5665lo02.Z = i2 - Integer.MIN_VALUE;
                r3 = c5665lo02;
                Object obj = r3.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = r3.Z;
                CS cs3 = null;
                if (i != 0) {
                    LX2.c(obj);
                    NL a = AbstractC6717q03.a();
                    ConcurrentHashMap concurrentHashMap = this.n;
                    concurrentHashMap.put(str4, a);
                    str3 = str2;
                    try {
                        if (!l(str3)) {
                            concurrentHashMap.remove(str4);
                            return null;
                        }
                        nl = a;
                        c5665lo0 = r3;
                        currentTimeMillis = System.currentTimeMillis() + j2;
                        z2 = z;
                        j3 = j;
                        c6915qo0 = this;
                        currentTimeMillis2 = currentTimeMillis - System.currentTimeMillis();
                        if (currentTimeMillis2 > 0) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        r3 = this;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str4 = r3.R;
                        c6915qo0 = r3.Q;
                        LX2.c(obj);
                        c6915qo0.n.remove(str4);
                        return obj;
                    }
                    long j4 = r3.W;
                    long j5 = r3.V;
                    boolean z3 = r3.U;
                    ?? r5 = r3.T;
                    String str5 = r3.S;
                    String str6 = r3.R;
                    C6915qo0 c6915qo02 = r3.Q;
                    try {
                        LX2.c(obj);
                        z2 = z3;
                        boolean z4 = true;
                        str4 = str6;
                        c5665lo0 = r3;
                        c6915qo0 = c6915qo02;
                        nl = r5;
                        j3 = j4;
                        str3 = str5;
                        currentTimeMillis = j5;
                        if (nl.d0()) {
                            if (!z2 || currentTimeMillis - System.currentTimeMillis() < 2000) {
                                cs2 = null;
                            } else {
                                if (!c6915qo0.l(str3)) {
                                    c6915qo0.n.remove(str4);
                                    return null;
                                }
                                cs2 = null;
                                j3 = 4000;
                            }
                            cs3 = cs2;
                            currentTimeMillis2 = currentTimeMillis - System.currentTimeMillis();
                            if (currentTimeMillis2 > 0) {
                                c6915qo0.n.remove(str4);
                                return cs3;
                            }
                            long min = Math.min(j3, currentTimeMillis2);
                            C5915mo0 c5915mo0 = new C5915mo0(nl, cs3);
                            c5665lo0.Q = c6915qo0;
                            c5665lo0.R = str4;
                            c5665lo0.S = str3;
                            c5665lo0.T = nl;
                            c5665lo0.U = z2;
                            c5665lo0.V = currentTimeMillis;
                            c5665lo0.W = j3;
                            z4 = true;
                            c5665lo0.Z = 1;
                            if (AbstractC6067nP2.e(min, c5915mo0, c5665lo0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            if (nl.d0()) {
                                c5665lo0.Q = c6915qo0;
                                c5665lo0.R = str4;
                                c5665lo0.S = null;
                                c5665lo0.T = null;
                                c5665lo0.Z = 2;
                                obj = nl.x(c5665lo0);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c6915qo0.n.remove(str4);
                                return obj;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str4 = str6;
                        r3 = c6915qo02;
                    }
                }
                r3.n.remove(str4);
                throw th;
            }
        }
        r3 = new C5665lo0(this, cs);
        Object obj2 = r3.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = r3.Z;
        CS cs32 = null;
        if (i != 0) {
        }
        r3.n.remove(str4);
        throw th;
    }

    public final boolean l(String str) {
        CB2 cb2;
        synchronized (this.e) {
            cb2 = this.f;
        }
        return cb2 != null && this.j && ((C3271cF1) cb2).j(str);
    }

    public final void m() {
        if (p().isEmpty()) {
            return;
        }
        this.k = SystemClock.elapsedRealtime();
        synchronized (this.e) {
            if (this.g) {
                return;
            }
            this.g = true;
            this.i = KX2.d(this.b, null, 0, new C6665po0(this, null), 3);
            if (this.m == null) {
                Object systemService = this.a.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    FX fx = new FX(this, 1);
                    try {
                        connectivityManager.registerDefaultNetworkCallback(fx);
                        this.m = fx;
                    } catch (Exception unused) {
                    }
                }
            }
            e();
        }
    }

    public final void n() {
        CB2 cb2;
        synchronized (this.e) {
            this.g = false;
            F82 f82 = this.h;
            if (f82 != null) {
                f82.g(null);
            }
            this.h = null;
            F82 f822 = this.i;
            if (f822 != null) {
                f822.g(null);
            }
            this.i = null;
            cb2 = this.f;
            this.f = null;
        }
        this.j = false;
        M92 m92 = this.q;
        Boolean bool = Boolean.FALSE;
        m92.getClass();
        m92.j(null, bool);
        Object systemService = this.a.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        FX fx = this.m;
        if (fx != null && connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(fx);
            } catch (Exception unused) {
            }
        }
        this.m = null;
        if (cb2 != null) {
            ((C3271cF1) cb2).c(1000, "bye");
        }
        g();
        this.o.clear();
    }

    public final void o() {
        LinkedHashMap p = p();
        if (p.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.o;
        concurrentHashMap.clear();
        concurrentHashMap.putAll(p);
        C6534pH1 c6534pH1 = AbstractC0483Eq0.a;
        ArrayList arrayList = new ArrayList(p.size());
        for (Map.Entry entry : p.entrySet()) {
            arrayList.add(new C1727Qp1(entry.getKey(), entry.getValue()));
        }
        JSONObject q = AbstractC8195vw.q("type", "sub");
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
            String str = (String) c1727Qp1.N;
            jSONArray.put(new JSONObject().put("id", str).put("key", (String) c1727Qp1.O));
        }
        l(q.put("boards", jSONArray).toString());
    }

    public final LinkedHashMap p() {
        Object rk1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            rk1 = (List) this.r.a();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        for (C1727Qp1 c1727Qp1 : (List) rk1) {
            String str = (String) c1727Qp1.N;
            String str2 = (String) c1727Qp1.O;
            if (AbstractC0483Eq0.a.e(str2)) {
                linkedHashMap.put(str.toUpperCase(Locale.ROOT), str2);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (Map.Entry entry : this.p.entrySet()) {
            String str3 = (String) entry.getKey();
            C3410co0 c3410co0 = (C3410co0) entry.getValue();
            if (TX2.b(linkedHashMap.get(str3), c3410co0.a) || elapsedRealtime - c3410co0.b > 30000) {
                this.p.remove(str3, c3410co0);
            } else if (linkedHashMap.containsKey(str3)) {
                linkedHashMap.put(str3, c3410co0.a);
            }
        }
        return linkedHashMap;
    }
}
