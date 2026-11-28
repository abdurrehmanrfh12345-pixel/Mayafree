package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class O7 {
    public static final List q = TK.m("successive user", "consecutive user", "interleave the user", "alternate between user", "roles must alternate", "after role 'user'");
    public static final C5744m71 r;
    public static final ConcurrentHashMap s;
    public static final ConcurrentHashMap t;
    public static final C0021Ae2 u;
    public static final C0021Ae2 v;
    public static final C0021Ae2 w;
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final InterfaceC1024Jv1 e;
    public final Map f;
    public final long g;
    public final InterfaceC0543Ff0 h;
    public final String i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final String n;
    public final F7 o;
    public final int p;

    static {
        Pattern pattern = C5744m71.d;
        r = AbstractC7583tU.c("application/json");
        s = new ConcurrentHashMap();
        t = new ConcurrentHashMap();
        u = new C0021Ae2(C7711u.W);
        v = new C0021Ae2(C7711u.X);
        w = new C0021Ae2(C7711u.Y);
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [F7, java.lang.Object] */
    public O7(String str, String str2, String str3, boolean z, int i, boolean z2, InterfaceC1024Jv1 interfaceC1024Jv1, Map map, long j, InterfaceC0543Ff0 interfaceC0543Ff0, int i2) {
        C1414Np0 c1414Np0;
        boolean z3 = (i2 & 8) != 0 ? false : z;
        int i3 = (i2 & 16) != 0 ? 2 : i;
        boolean z4 = (i2 & 32) != 0 ? false : z2;
        InterfaceC1024Jv1 interfaceC1024Jv12 = (i2 & 64) != 0 ? null : interfaceC1024Jv1;
        Map map2 = (i2 & 128) != 0 ? I30.N : map;
        long j2 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0L : j;
        InterfaceC0543Ff0 interfaceC0543Ff02 = (i2 & 512) != 0 ? G1.d0 : interfaceC0543Ff0;
        this.a = str2;
        this.b = str3;
        this.c = z3;
        this.p = i3;
        this.d = z4;
        this.e = interfaceC1024Jv12;
        this.f = map2;
        this.g = j2;
        this.h = interfaceC0543Ff02;
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/');
        this.i = v0;
        String concat = AbstractC2396Xa2.m(v0, "/chat/completions", false) ? v0 : v0.concat("/chat/completions");
        this.j = concat;
        this.k = AbstractC1564Pa2.x(v0, "openrouter.ai", true);
        this.l = AbstractC1564Pa2.x(v0, "generativelanguage.googleapis.com", true);
        this.m = AbstractC1564Pa2.x(v0, "api.deepseek.com", true);
        try {
            C1207Lp0 c1207Lp0 = new C1207Lp0();
            c1207Lp0.c(null, concat);
            c1414Np0 = c1207Lp0.a();
        } catch (IllegalArgumentException unused) {
            c1414Np0 = null;
        }
        String str4 = c1414Np0 != null ? c1414Np0.d : null;
        this.n = str4 == null ? "" : str4;
        ConcurrentHashMap concurrentHashMap = s;
        String j3 = AbstractC3830eU.j(v0, "|", str3);
        Object obj = concurrentHashMap.get(j3);
        Object obj2 = obj;
        if (obj == null) {
            ?? obj3 = new Object();
            obj3.b = "max_tokens";
            obj3.d = 1;
            Object putIfAbsent = concurrentHashMap.putIfAbsent(j3, obj3);
            obj2 = obj3;
            if (putIfAbsent != null) {
                obj2 = putIfAbsent;
            }
        }
        this.o = (F7) obj2;
    }

    public static String c(EnumC5044jK0 enumC5044jK0) {
        switch (enumC5044jK0.ordinal()) {
            case 0:
                return "The provider refused this API key.";
            case 1:
                return "This account has no credit left.";
            case 2:
                return "This provider does not serve that model id.";
            case 3:
                return "This model cannot call tools, so it cannot be used for this mode.";
            case 4:
                return "Rate limited right now — try again in a minute.";
            case 5:
                return "This account's free requests for today are used up.";
            case 6:
                return "This key's requests for today are used up on this model. Try another model, or tomorrow.";
            case 7:
                return "No free model is answering right now.";
            case 8:
                return "The server did not answer.";
            case 9:
                return "The model took too long to start answering.";
            case 10:
                return "The model returned nothing.";
            case 11:
                return "The server rejected the request.";
            case 12:
                return "The Agentic plan's limit is used up for now.";
            case TYPE_UINT32_VALUE:
                return "This task used up its own share of the Agentic plan.";
            case TYPE_ENUM_VALUE:
                return "No active Agentic plan on this licence.";
            case 15:
                return "The Agentic plan is not available on this phone right now.";
            case 16:
                return "The Agentic plan's server is busy - try again in a minute.";
            default:
                throw new RuntimeException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Type inference failed for: r1v0, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(String str) {
        String str2;
        JSONObject jSONObject;
        JSONObject optJSONObject;
        String str3;
        boolean p;
        try {
            jSONObject = new JSONObject(str);
            optJSONObject = jSONObject.optJSONObject("error");
        } catch (Throwable th) {
            str2 = new RK1(th);
        }
        if (optJSONObject != null) {
            String optString = optJSONObject.optString("message");
            str3 = optString;
            if (optString == null) {
            }
            p = AbstractC2396Xa2.p(str3);
            str2 = str3;
            if (p) {
                str2 = str;
            }
            if (!(str2 instanceof RK1)) {
                str = str2;
            }
            return str.replace('\n', ' ');
        }
        str3 = jSONObject.optString("message");
        p = AbstractC2396Xa2.p(str3);
        str2 = str3;
        if (p) {
        }
        if (!(str2 instanceof RK1)) {
        }
        return str.replace('\n', ' ');
    }

    public static String i(AbstractC6829qS2 abstractC6829qS2) {
        long j;
        if (abstractC6829qS2 instanceof C2167Uv1) {
            j = ((C2167Uv1) abstractC6829qS2).a;
        } else {
            if (!(abstractC6829qS2 instanceof C2271Vv1)) {
                return abstractC6829qS2 instanceof C2063Tv1 ? AT0.e(((C2063Tv1) abstractC6829qS2).a, " until=") : "";
            }
            j = ((C2271Vv1) abstractC6829qS2).a;
        }
        return AT0.e(j, " resets_at=");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(47:239|(1:241)(1:389)|242|243|244|245|(3:368|369|(7:371|372|373|374|(1:376)|(1:378)|379))|247|248|249|(1:251)|252|253|(3:255|256|257)(1:367)|258|(2:260|261)(1:363)|262|263|(2:355|356)(1:265)|266|267|268|269|(2:347|348)|271|272|273|(3:275|276|277)(1:343)|(1:279)(1:339)|280|281|282|(6:322|323|324|325|326|(14:328|286|287|288|289|290|(2:308|309)(2:292|293)|294|295|296|(1:298)|(1:300)|301|(3:142|143|(3:145|(1:147)(1:158)|(2:156|157)(2:151|(2:153|154)(1:155)))(1:159))(1:141)))(1:284)|285|286|287|288|289|290|(0)(0)|294|295|296|(0)|(0)|301|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(49:20|(1:22)(1:427)|(1:24)(2:417|(1:419)(3:420|421|(2:423|424)(2:425|426)))|25|(2:27|(3:29|30|31))|32|(41:409|(1:411)|(1:413)(2:414|(1:416))|35|(1:37)|38|(1:40)|41|(4:43|(4:45|(1:47)(2:50|(1:52)(1:53))|48|49)|54|55)(1:408)|56|(1:60)|61|(1:63)|64|(1:66)|67|(1:407)(1:73)|74|(1:76)|77|(1:79)|(1:81)|82|(1:406)(1:88)|89|(1:91)(1:405)|92|(1:94)(1:404)|95|(1:97)(1:403)|98|(1:100)(1:402)|101|102|103|104|105|106|(15:(2:109|110)|187|188|(1:190)(1:210)|(1:192)|193|194|(1:196)|197|198|199|200|(1:202)|(1:204)|205)(10:214|(5:216|(1:218)|219|(1:221)|222)(1:393)|(3:236|237|(47:239|(1:241)(1:389)|242|243|244|245|(3:368|369|(7:371|372|373|374|(1:376)|(1:378)|379))|247|248|249|(1:251)|252|253|(3:255|256|257)(1:367)|258|(2:260|261)(1:363)|262|263|(2:355|356)(1:265)|266|267|268|269|(2:347|348)|271|272|273|(3:275|276|277)(1:343)|(1:279)(1:339)|280|281|282|(6:322|323|324|325|326|(14:328|286|287|288|289|290|(2:308|309)(2:292|293)|294|295|296|(1:298)|(1:300)|301|(3:142|143|(3:145|(1:147)(1:158)|(2:156|157)(2:151|(2:153|154)(1:155)))(1:159))(1:141)))(1:284)|285|286|287|288|289|290|(0)(0)|294|295|296|(0)|(0)|301|(0)(0)))|224|225|226|227|228|229|(1:231))|206|(0)(0))|34|35|(0)|38|(0)|41|(0)(0)|56|(2:58|60)|61|(0)|64|(0)|67|(1:69)|407|74|(0)|77|(0)|(0)|82|(1:84)|406|89|(0)(0)|92|(0)(0)|95|(0)(0)|98|(0)(0)|101|102|103|104|105|106|(0)(0)|206|(0)(0)|18) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(3:236|237|(47:239|(1:241)(1:389)|242|243|244|245|(3:368|369|(7:371|372|373|374|(1:376)|(1:378)|379))|247|248|249|(1:251)|252|253|(3:255|256|257)(1:367)|258|(2:260|261)(1:363)|262|263|(2:355|356)(1:265)|266|267|268|269|(2:347|348)|271|272|273|(3:275|276|277)(1:343)|(1:279)(1:339)|280|281|282|(6:322|323|324|325|326|(14:328|286|287|288|289|290|(2:308|309)(2:292|293)|294|295|296|(1:298)|(1:300)|301|(3:142|143|(3:145|(1:147)(1:158)|(2:156|157)(2:151|(2:153|154)(1:155)))(1:159))(1:141)))(1:284)|285|286|287|288|289|290|(0)(0)|294|295|296|(0)|(0)|301|(0)(0)))|225|226|227|228|229|(1:231)) */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x05b1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x05d5, code lost:
    
        r0 = new defpackage.G7(r24.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x05de, code lost:
    
        if (r4 != null) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x05e0, code lost:
    
        r4.cancel(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x05e4, code lost:
    
        if (r18 != null) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x05a9, code lost:
    
        r37.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x05a6, code lost:
    
        r18.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x05eb, code lost:
    
        if (r32.get() != false) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0600, code lost:
    
        r0 = (defpackage.J7) r6.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0606, code lost:
    
        if (r4 != null) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0608, code lost:
    
        r4.cancel(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x060c, code lost:
    
        if (r18 != null) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0619, code lost:
    
        if (((defpackage.C5004jA0) r40).c() != false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x061b, code lost:
    
        r0 = "cancelled";
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0634, code lost:
    
        r0 = new defpackage.H7(defpackage.EnumC5044jK0.W, r0, r24.toString(), 0, null, null, 56);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0645, code lost:
    
        if (r4 != null) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0647, code lost:
    
        r4.cancel(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x064b, code lost:
    
        if (r18 != null) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x061f, code lost:
    
        r2 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0623, code lost:
    
        if (r2 == null) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0625, code lost:
    
        r2 = r0.getClass().getSimpleName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x062d, code lost:
    
        r0 = "exception: ".concat(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x05a4, code lost:
    
        if (r18 != null) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x054b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x054c, code lost:
    
        r4 = r23;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x054e, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0546, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0547, code lost:
    
        r4 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x05c7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x05c8, code lost:
    
        r24 = r2;
        r4 = r13;
        r33 = r15;
        r2 = r34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05d5 A[Catch: all -> 0x05ae, TRY_LEAVE, TryCatch #6 {all -> 0x05ae, blocks: (B:133:0x05d1, B:135:0x05d5, B:161:0x05e7, B:164:0x05ef, B:167:0x05fa, B:169:0x0600, B:174:0x0611, B:178:0x0634, B:182:0x061f, B:184:0x0625, B:185:0x062d, B:121:0x05c3, B:122:0x05c6, B:229:0x059b), top: B:132:0x05d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0690 A[LOOP:0: B:18:0x0061->B:141:0x0690, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0651 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x05e7 A[Catch: all -> 0x05ae, TRY_ENTER, TryCatch #6 {all -> 0x05ae, blocks: (B:133:0x05d1, B:135:0x05d5, B:161:0x05e7, B:164:0x05ef, B:167:0x05fa, B:169:0x0600, B:174:0x0611, B:178:0x0634, B:182:0x061f, B:184:0x0625, B:185:0x062d, B:121:0x05c3, B:122:0x05c6, B:229:0x059b), top: B:132:0x05d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0516 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026a  */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v26, types: [QG1] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v61, types: [QG1] */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r3v24, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r40v0, types: [Sz0, java.lang.Object, OL] */
    /* JADX WARN: Type inference failed for: r6v1, types: [QG1] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int, boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static J7 j(O7 o7, JSONArray jSONArray, JSONArray jSONArray2, OL ol, int i, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, int i2) {
        String str;
        int i3;
        JSONObject jSONObject;
        int i4;
        QG1 qg1;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        JSONArray jSONArray3;
        JSONObject f;
        String str2;
        JSONObject g;
        boolean z2;
        ?? r6;
        BY by;
        ScheduledFuture<?> schedule;
        AtomicBoolean atomicBoolean;
        InterfaceC0543Ff0 interfaceC0543Ff04;
        A1 a1;
        Object obj;
        StringBuilder sb;
        StringBuilder sb2;
        ScheduledFuture<?> scheduledFuture;
        boolean z3;
        ?? r2;
        H7 h7;
        J7 j7;
        Throwable th;
        boolean c;
        long j;
        String str3;
        Object obj2;
        boolean f2;
        String str4;
        String str5;
        int length;
        ScheduledFuture<?> scheduledFuture2;
        String str6;
        Object obj3;
        String valueOf;
        long currentTimeMillis;
        ?? r22;
        Object obj4;
        String str7;
        InterfaceC0543Ff0 interfaceC0543Ff05;
        String str8;
        String str9;
        String str10;
        InterfaceC0543Ff0 interfaceC0543Ff06;
        int i5;
        JSONArray jSONArray4 = jSONArray2;
        boolean z4 = true;
        int i6 = (i2 & 8) != 0 ? 0 : i;
        boolean z5 = (i2 & 16) != 0 ? false : z;
        InterfaceC0543Ff0 interfaceC0543Ff07 = (i2 & 32) != 0 ? null : interfaceC0543Ff0;
        if (o7.e == null) {
            UU1 uu1 = IW1.g;
            String str11 = o7.a;
            uu1.getClass();
            if (!UU1.f(str11)) {
                return new H7(EnumC5044jK0.O, "the key is empty or has whitespace in it", null, 0, null, null, 60);
            }
        }
        ?? obj5 = new Object();
        ?? obj6 = new Object();
        int i7 = 0;
        ?? r62 = new Object();
        while (i7 < 12) {
            InterfaceC1024Jv1 interfaceC1024Jv1 = o7.e;
            AbstractC6329oS2 e = interfaceC1024Jv1 != null ? ((C1543Ov1) interfaceC1024Jv1).e() : null;
            if (e == null) {
                str = o7.a;
            } else {
                if (!(e instanceof C1231Lv1)) {
                    if (e instanceof C1128Kv1) {
                        return o7.e(((C1128Kv1) e).a);
                    }
                    throw new RuntimeException();
                }
                str = ((C1231Lv1) e).a;
            }
            if (o7.e != null) {
                IW1.g.getClass();
                if (!UU1.f(str)) {
                    return o7.e(new C2479Xv1("bad_token"));
                }
            }
            List list = AbstractC7803uM1.a;
            JSONObject b = AbstractC7803uM1.b(o7.p, o7.o.d, o7.k, o7.d);
            try {
                try {
                    if (!r62.N) {
                        int i8 = o7.o.e;
                        Integer valueOf2 = Integer.valueOf(i8);
                        if (i8 <= 0) {
                            valueOf2 = null;
                        }
                        if (valueOf2 != null) {
                            i3 = valueOf2.intValue();
                        } else {
                            int[] iArr = AbstractC8665xo1.a;
                            if (!o7.d) {
                                i3 = 131072;
                            }
                        }
                        int[] iArr2 = AbstractC8665xo1.a;
                        if (i6 > 0) {
                            i3 = Math.min(i6, i3);
                        }
                        int i9 = i3;
                        jSONObject = new JSONObject();
                        jSONObject.put("model", o7.b);
                        jSONObject.put("stream", z4);
                        if (!o7.o.g) {
                            jSONObject.put("stream_options", new JSONObject().put("include_usage", z4));
                        }
                        jSONObject.put(o7.o.b, i9);
                        if (o7.o.h) {
                            i4 = i7;
                            qg1 = r62;
                            interfaceC0543Ff03 = interfaceC0543Ff07;
                            jSONArray3 = jSONArray;
                        } else {
                            jSONArray3 = new JSONArray();
                            ArrayList arrayList = new ArrayList();
                            i4 = i7;
                            int i10 = 0;
                            QG1 qg12 = r62;
                            for (int length2 = jSONArray.length(); i10 < length2; length2 = i5) {
                                QG1 qg13 = qg12;
                                JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                                if (optJSONObject == null) {
                                    interfaceC0543Ff06 = interfaceC0543Ff07;
                                    i5 = length2;
                                } else {
                                    interfaceC0543Ff06 = interfaceC0543Ff07;
                                    i5 = length2;
                                    if (TX2.b(optJSONObject.optString("role"), "user")) {
                                        arrayList.add(optJSONObject);
                                    } else {
                                        JR2.b(arrayList, jSONArray3);
                                        jSONArray3.put(optJSONObject);
                                    }
                                }
                                i10++;
                                qg12 = qg13;
                                interfaceC0543Ff07 = interfaceC0543Ff06;
                            }
                            qg1 = qg12;
                            interfaceC0543Ff03 = interfaceC0543Ff07;
                            z4 = true;
                            JR2.b(arrayList, jSONArray3);
                        }
                        jSONObject.put("messages", jSONArray3);
                        if (jSONArray4 != null && jSONArray2.length() > 0) {
                            jSONObject.put("tools", jSONArray4);
                        }
                        if (!o7.o.c) {
                            jSONObject.put("temperature", 0.6d);
                        }
                        f = o7.f();
                        if (f != null) {
                            jSONObject.put("reasoning", f);
                        }
                        str2 = (o7.l || o7.c || o7.o.a) ? null : "low";
                        if (str2 != null) {
                            jSONObject.put("reasoning_effort", str2);
                        }
                        g = o7.g();
                        if (g != null) {
                            jSONObject.put("thinking", g);
                        }
                        if (b != null) {
                            jSONObject.put("provider", b);
                        }
                        boolean z6 = (!jSONObject.has("reasoning") || jSONObject.has("reasoning_effort") || jSONObject.has("thinking")) ? z4 : false;
                        boolean has = jSONObject.has("temperature");
                        boolean has2 = jSONObject.has("stream_options");
                        String d = AT0.d(i9, "cap=", " asked=", i6 <= 0 ? "own" : "auto");
                        int i11 = i4;
                        QG1 qg14 = qg1;
                        z2 = z5;
                        int i12 = i6;
                        N7 n7 = new N7(o7, obj5, str, z5, obj6, ol, has, has2, z6, i9, b, qg14);
                        byte[] bytes = jSONObject.toString().getBytes(GC.a);
                        TE1 b2 = LR2.e().b(o7.h(bytes, true, str, z2));
                        if (ol == 0) {
                            r6 = 0;
                            by = ((C5004jA0) ol).V(new M7(b2, false ? 1 : 0));
                        } else {
                            r6 = 0;
                            by = null;
                        }
                        Object obj7 = new Object();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        AtomicBoolean atomicBoolean2 = new AtomicBoolean(r6);
                        long j2 = o7.g;
                        schedule = j2 <= 0 ? ((ScheduledExecutorService) u.getValue()).schedule(new D7(r6, atomicBoolean2, b2), j2, TimeUnit.MILLISECONDS) : null;
                        C8461x c8461x = new C8461x(o7, 3);
                        ?? obj8 = new Object();
                        if (interfaceC0543Ff03 == null) {
                            atomicBoolean = atomicBoolean2;
                            interfaceC0543Ff04 = interfaceC0543Ff03;
                            a1 = new A1(obj7, (Object) ol, interfaceC0543Ff04, 1);
                        } else {
                            atomicBoolean = atomicBoolean2;
                            interfaceC0543Ff04 = interfaceC0543Ff03;
                            a1 = null;
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff08 = interfaceC0543Ff04;
                        AtomicBoolean atomicBoolean3 = atomicBoolean;
                        obj = obj7;
                        C2760aD c2760aD = new C2760aD(a1, new P2(obj8, obj7, ol, interfaceC0543Ff02, b2, 1));
                        sb = c2760aD.d;
                        o7.k();
                        JK1 f3 = b2.f();
                        long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis2;
                        c = f3.c();
                        YE1 ye1 = f3.T;
                        if (c) {
                            if (schedule != null) {
                                try {
                                    schedule.cancel(false);
                                } catch (Throwable th2) {
                                    th = th2;
                                    sb2 = sb;
                                    scheduledFuture = schedule;
                                    z3 = z2;
                                    obj3 = obj;
                                    h7 = null;
                                    r2 = obj3;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        PZ2.s(f3, th);
                                        throw th3;
                                        break;
                                    }
                                }
                            }
                            try {
                                Integer valueOf3 = Integer.valueOf(f3.Q);
                                String y = ye1 != null ? ye1.y() : null;
                                String p0 = AbstractC1564Pa2.p0(2000, y != null ? y : "");
                                String d2 = f3.S.d("X-Maya-Relay");
                                if (d2 == null) {
                                    d2 = null;
                                }
                                j7 = (J7) n7.i(valueOf3, p0, Boolean.valueOf(TX2.b(d2, "1")));
                                h7 = null;
                                try {
                                    PZ2.s(f3, null);
                                    if (schedule != null) {
                                        schedule.cancel(false);
                                    }
                                    if (by != null) {
                                        by.a();
                                    }
                                    o7.k();
                                } catch (Exception e2) {
                                    e = e2;
                                    sb2 = sb;
                                    scheduledFuture = schedule;
                                    z3 = z2;
                                    r2 = obj;
                                    try {
                                        if (!r2.N) {
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        if (scheduledFuture != null) {
                                            scheduledFuture.cancel(false);
                                        }
                                        if (by != null) {
                                            by.a();
                                        }
                                        o7.k();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th5) {
                                h7 = null;
                                th = th5;
                                sb2 = sb;
                                scheduledFuture = schedule;
                                z3 = z2;
                                r2 = obj;
                                throw th;
                            }
                        } else {
                            InterfaceC1024Jv1 interfaceC1024Jv12 = o7.e;
                            if (interfaceC1024Jv12 != null) {
                                str3 = "";
                                String d3 = f3.S.d("X-Maya-Plan-Daily-Pct");
                                if (d3 == null) {
                                    d3 = null;
                                }
                                Double p = AS2.p(d3);
                                j = currentTimeMillis3;
                                String d4 = f3.S.d("X-Maya-Plan-Weekly-Pct");
                                if (d4 == null) {
                                    d4 = null;
                                }
                                ((C1543Ov1) interfaceC1024Jv12).d(p, AS2.p(d4));
                            } else {
                                j = currentTimeMillis3;
                                str3 = "";
                            }
                            try {
                                if (ye1 != null) {
                                    try {
                                        InterfaceC5434kt w2 = ye1.w();
                                        if (w2 != null) {
                                            C8544xK0 c8544xK0 = C8544xK0.a;
                                            try {
                                                f2 = C8544xK0.f(w2, ol, interfaceC1024Jv12 == null ? null : new I(o7, 4), new L7(schedule, obj, c2760aD, 0));
                                                if (atomicBoolean3.get()) {
                                                    try {
                                                        if (sb.length() == 0) {
                                                            j7 = (J7) c8461x.a();
                                                            try {
                                                                PZ2.s(f3, null);
                                                                if (schedule != null) {
                                                                    schedule.cancel(false);
                                                                }
                                                                if (by != null) {
                                                                    by.a();
                                                                }
                                                                o7.k();
                                                                h7 = null;
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                sb2 = sb;
                                                                h7 = null;
                                                                r2 = obj;
                                                                scheduledFuture = schedule;
                                                                z3 = z2;
                                                                if (!r2.N) {
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        sb2 = sb;
                                                        h7 = null;
                                                        r2 = obj;
                                                        scheduledFuture = schedule;
                                                        z3 = z2;
                                                        throw th;
                                                    }
                                                }
                                                InterfaceC0543Ff0 interfaceC0543Ff09 = o7.h;
                                                str4 = c2760aD.h;
                                                String str12 = "-";
                                                if (str4.length() == 0) {
                                                    str4 = "-";
                                                }
                                                long j3 = obj8.N;
                                                if (j3 > 0) {
                                                    try {
                                                        str5 = String.valueOf(j3 - currentTimeMillis2);
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        sb2 = sb;
                                                        obj3 = obj;
                                                        scheduledFuture = schedule;
                                                        z3 = z2;
                                                        h7 = null;
                                                        r2 = obj3;
                                                        throw th;
                                                    }
                                                } else {
                                                    str5 = "-";
                                                }
                                                length = bytes.length / 1024;
                                                int i13 = c2760aD.j;
                                                if (i13 >= 0) {
                                                    str6 = String.valueOf(i13);
                                                    scheduledFuture2 = schedule;
                                                } else {
                                                    scheduledFuture2 = schedule;
                                                    str6 = "-";
                                                }
                                                try {
                                                    int i14 = c2760aD.k;
                                                    if (i14 >= 0) {
                                                        try {
                                                            valueOf = String.valueOf(i14);
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            sb2 = sb;
                                                            obj3 = obj;
                                                            z3 = z2;
                                                            scheduledFuture = scheduledFuture2;
                                                            h7 = null;
                                                            r2 = obj3;
                                                            throw th;
                                                        }
                                                    } else {
                                                        valueOf = "-";
                                                    }
                                                    sb2 = sb;
                                                    currentTimeMillis = System.currentTimeMillis() - currentTimeMillis2;
                                                    try {
                                                        int i15 = c2760aD.l;
                                                        if (i15 >= 0) {
                                                            try {
                                                                str12 = String.valueOf(i15);
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                obj4 = obj;
                                                                z3 = z2;
                                                                scheduledFuture = scheduledFuture2;
                                                                f3 = f3;
                                                                obj3 = obj4;
                                                                h7 = null;
                                                                r2 = obj3;
                                                                throw th;
                                                            }
                                                        }
                                                        str7 = str12;
                                                        obj = obj;
                                                        try {
                                                            int i16 = c2760aD.m;
                                                            if (i16 > 0) {
                                                                interfaceC0543Ff05 = interfaceC0543Ff09;
                                                                try {
                                                                    str8 = " reasoning_chars=" + i16;
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    z3 = z2;
                                                                    scheduledFuture = scheduledFuture2;
                                                                    f3 = f3;
                                                                    obj3 = obj;
                                                                    h7 = null;
                                                                    r2 = obj3;
                                                                    throw th;
                                                                }
                                                            } else {
                                                                interfaceC0543Ff05 = interfaceC0543Ff09;
                                                                str8 = str3;
                                                            }
                                                            str9 = z2 ? " spec=1" : str3;
                                                            try {
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                                z3 = z2;
                                                            }
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                            z3 = z2;
                                                            scheduledFuture = scheduledFuture2;
                                                            f3 = f3;
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        r22 = obj;
                                                        z3 = z2;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    sb2 = sb;
                                                    obj2 = obj;
                                                    z3 = z2;
                                                    scheduledFuture = scheduledFuture2;
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                sb2 = sb;
                                                obj2 = obj;
                                                scheduledFuture = schedule;
                                                z3 = z2;
                                            }
                                            try {
                                                try {
                                                    if (c2760aD.i.length() > 0) {
                                                        try {
                                                            z3 = z2;
                                                            try {
                                                                if (!AbstractC2396Xa2.o(c2760aD.i, o7.b)) {
                                                                    str10 = " served=" + c2760aD.i;
                                                                    interfaceC0543Ff05.l("AGENTIC llm provider=" + ((Object) str4) + " ttfb_ms=" + j + " first_text_ms=" + str5 + " req_kb=" + length + " prompt=" + str6 + " cached=" + valueOf + " total_ms=" + currentTimeMillis + " out=" + str7 + str8 + str9 + str10);
                                                                    r22 = obj;
                                                                    if (r22.N) {
                                                                        j7 = o7.a(c2760aD, f2, d);
                                                                    } else {
                                                                        try {
                                                                            j7 = new G7(sb2.toString());
                                                                        } catch (Throwable th16) {
                                                                            th = th16;
                                                                            obj4 = r22;
                                                                            scheduledFuture = scheduledFuture2;
                                                                            f3 = f3;
                                                                            obj3 = obj4;
                                                                            h7 = null;
                                                                            r2 = obj3;
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    PZ2.s(f3, null);
                                                                    if (scheduledFuture2 != null) {
                                                                        scheduledFuture2.cancel(false);
                                                                    }
                                                                    if (by != null) {
                                                                        by.a();
                                                                    }
                                                                    o7.k();
                                                                    h7 = null;
                                                                    if (j7 == null) {
                                                                        if (!qg14.N) {
                                                                            return j7;
                                                                        }
                                                                        H7 h72 = j7 instanceof H7 ? (H7) j7 : h7;
                                                                        if (h72 != null && h72.a != EnumC5044jK0.Y) {
                                                                            if (h72.d != 0) {
                                                                                return j7;
                                                                            }
                                                                            o7.o.f = false;
                                                                            return j7;
                                                                        }
                                                                        o7.o.e = 2048;
                                                                        o7.h.l("AGENTIC llm output cap: the refusal went away at 2048 - kept for " + o7.b);
                                                                        return j7;
                                                                    }
                                                                    i7 = i11 + 1;
                                                                    jSONArray4 = jSONArray2;
                                                                    r62 = qg14;
                                                                    z4 = true;
                                                                    i6 = i12;
                                                                    interfaceC0543Ff07 = interfaceC0543Ff08;
                                                                    z5 = z3;
                                                                }
                                                            } catch (Throwable th17) {
                                                                th = th17;
                                                                th = th;
                                                                scheduledFuture = scheduledFuture2;
                                                                f3 = f3;
                                                                obj3 = obj;
                                                                h7 = null;
                                                                r2 = obj3;
                                                                throw th;
                                                            }
                                                        } catch (Throwable th18) {
                                                            th = th18;
                                                            z3 = z2;
                                                        }
                                                    } else {
                                                        z3 = z2;
                                                    }
                                                    if (r22.N) {
                                                    }
                                                    PZ2.s(f3, null);
                                                    if (scheduledFuture2 != null) {
                                                    }
                                                    if (by != null) {
                                                    }
                                                    o7.k();
                                                    h7 = null;
                                                    if (j7 == null) {
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    scheduledFuture = scheduledFuture2;
                                                    f3 = f3;
                                                    obj2 = r22;
                                                    th = th;
                                                    obj3 = obj2;
                                                    h7 = null;
                                                    r2 = obj3;
                                                    throw th;
                                                }
                                                interfaceC0543Ff05.l("AGENTIC llm provider=" + ((Object) str4) + " ttfb_ms=" + j + " first_text_ms=" + str5 + " req_kb=" + length + " prompt=" + str6 + " cached=" + valueOf + " total_ms=" + currentTimeMillis + " out=" + str7 + str8 + str9 + str10);
                                                r22 = obj;
                                            } catch (Throwable th20) {
                                                th = th20;
                                                scheduledFuture = scheduledFuture2;
                                                f3 = f3;
                                                obj2 = obj;
                                                th = th;
                                                obj3 = obj2;
                                                h7 = null;
                                                r2 = obj3;
                                                throw th;
                                            }
                                            str10 = str3;
                                        }
                                    } catch (Throwable th21) {
                                        th = th21;
                                        sb2 = sb;
                                        scheduledFuture = schedule;
                                        z3 = z2;
                                    }
                                }
                                j7 = new H7(EnumC5044jK0.W, "empty response body", null, 0, null, null, 60);
                                h7 = null;
                                PZ2.s(f3, null);
                                if (scheduledFuture != null) {
                                    scheduledFuture.cancel(false);
                                }
                            } catch (Throwable th22) {
                                th = th22;
                                h7 = null;
                                th = th;
                                r2 = r2;
                                throw th;
                            }
                            sb2 = sb;
                            scheduledFuture = schedule;
                            z3 = z2;
                            r2 = obj;
                        }
                        z3 = z2;
                        if (j7 == null) {
                        }
                    }
                    long currentTimeMillis32 = System.currentTimeMillis() - currentTimeMillis2;
                    c = f3.c();
                    YE1 ye12 = f3.T;
                    if (c) {
                    }
                    z3 = z2;
                    if (j7 == null) {
                    }
                } catch (Throwable th23) {
                    th = th23;
                    sb2 = sb;
                    scheduledFuture = schedule;
                    z3 = z2;
                    r2 = obj;
                }
                JK1 f32 = b2.f();
            } catch (Throwable th24) {
                th = th24;
                scheduledFuture = schedule;
            }
            i3 = 2048;
            int[] iArr22 = AbstractC8665xo1.a;
            if (i6 > 0) {
            }
            int i92 = i3;
            jSONObject = new JSONObject();
            jSONObject.put("model", o7.b);
            jSONObject.put("stream", z4);
            if (!o7.o.g) {
            }
            jSONObject.put(o7.o.b, i92);
            if (o7.o.h) {
            }
            jSONObject.put("messages", jSONArray3);
            if (jSONArray4 != null) {
                jSONObject.put("tools", jSONArray4);
            }
            if (!o7.o.c) {
            }
            f = o7.f();
            if (f != null) {
            }
            if (o7.l) {
            }
            if (str2 != null) {
            }
            g = o7.g();
            if (g != null) {
            }
            if (b != null) {
            }
            if (jSONObject.has("reasoning")) {
            }
            boolean has3 = jSONObject.has("temperature");
            boolean has22 = jSONObject.has("stream_options");
            String d5 = AT0.d(i92, "cap=", " asked=", i6 <= 0 ? "own" : "auto");
            int i112 = i4;
            QG1 qg142 = qg1;
            z2 = z5;
            int i122 = i6;
            N7 n72 = new N7(o7, obj5, str, z5, obj6, ol, has3, has22, z6, i92, b, qg142);
            byte[] bytes2 = jSONObject.toString().getBytes(GC.a);
            TE1 b22 = LR2.e().b(o7.h(bytes2, true, str, z2));
            if (ol == 0) {
            }
            Object obj72 = new Object();
            long currentTimeMillis22 = System.currentTimeMillis();
            AtomicBoolean atomicBoolean22 = new AtomicBoolean(r6);
            long j22 = o7.g;
            if (j22 <= 0) {
            }
            C8461x c8461x2 = new C8461x(o7, 3);
            ?? obj82 = new Object();
            if (interfaceC0543Ff03 == null) {
            }
            InterfaceC0543Ff0 interfaceC0543Ff082 = interfaceC0543Ff04;
            AtomicBoolean atomicBoolean32 = atomicBoolean;
            obj = obj72;
            C2760aD c2760aD2 = new C2760aD(a1, new P2(obj82, obj72, ol, interfaceC0543Ff02, b22, 1));
            sb = c2760aD2.d;
            o7.k();
        }
        return new H7(EnumC5044jK0.Z, "the server kept rejecting the request shape", null, 0, null, null, 60);
    }

    public final J7 a(C2760aD c2760aD, boolean z, String str) {
        ZC zc;
        String sb = c2760aD.d.toString();
        C1727Qp1 c1727Qp1 = c2760aD.g;
        if (c1727Qp1 != null) {
            int intValue = ((Number) c1727Qp1.N).intValue();
            String str2 = (String) c1727Qp1.O;
            C6534pH1 c6534pH1 = EnumC5044jK0.N;
            return new H7(NZ2.a(intValue, str2), AT0.d(intValue, "stream error ", ": ", AbstractC1564Pa2.p0(160, str2)), sb, intValue, AbstractC1564Pa2.p0(600, str2), null, 32);
        }
        boolean b = TX2.b(c2760aD.e, "length");
        TreeMap treeMap = c2760aD.c;
        int i = (b && (treeMap.isEmpty() ^ true)) ? (Integer) treeMap.lastKey() : -1;
        Set<Map.Entry> entrySet = treeMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            Integer num = (Integer) entry.getKey();
            YC yc = (YC) entry.getValue();
            if (yc.c.length() == 0) {
                zc = null;
            } else {
                String str3 = yc.a;
                if (str3.length() == 0) {
                    str3 = "call_" + num;
                }
                String sb2 = yc.c.toString();
                String sb3 = yc.d.toString();
                if (AbstractC2396Xa2.p(sb3)) {
                    sb3 = TX2.b(num, i) ? "" : "{}";
                }
                zc = new ZC(str3, sb2, sb3, yc.b);
            }
            if (zc != null) {
                arrayList.add(zc);
            }
        }
        if (TX2.b(c2760aD.e, "length")) {
            String str4 = arrayList.isEmpty() ^ true ? "tool_call" : AbstractC2396Xa2.p(sb) ^ true ? "text" : "nothing";
            int length = sb.length();
            int size = arrayList.size();
            StringBuilder o = AbstractC8195vw.o("AGENTIC llm reply cut at the output ceiling kind=", str4, " ", str, " free=");
            o.append(this.d);
            o.append(" model=");
            AbstractC6454oy.h(length, this.b, " chars=", " calls=", o);
            o.append(size);
            this.h.l(o.toString());
        }
        if (!c2760aD.f && c2760aD.e.length() <= 0 && !z) {
            return new H7(EnumC5044jK0.W, "stream cut mid-reply", sb, 0, null, null, 56);
        }
        if (!AbstractC2396Xa2.p(sb) || !arrayList.isEmpty()) {
            return new I7(sb, arrayList, c2760aD.e, c2760aD.i);
        }
        EnumC5044jK0 enumC5044jK0 = EnumC5044jK0.Y;
        String str5 = c2760aD.e;
        if (str5.length() == 0) {
            str5 = "none";
        }
        return new H7(enumC5044jK0, "no words and no tool call (finish=" + ((Object) str5) + ")", null, 0, null, null, 60);
    }

    public final boolean b() {
        return this.e != null;
    }

    public final H7 e(AbstractC6829qS2 abstractC6829qS2) {
        EnumC5044jK0 enumC5044jK0;
        this.h.l(AbstractC1815Rl1.g("AGENTIC plan no bearer: ", abstractC6829qS2.d(), i(abstractC6829qS2)));
        if (abstractC6829qS2 instanceof C2167Uv1 ? true : abstractC6829qS2 instanceof C2271Vv1) {
            enumC5044jK0 = EnumC5044jK0.a0;
        } else {
            if (abstractC6829qS2.equals(C1855Rv1.d) ? true : abstractC6829qS2 instanceof C2063Tv1) {
                enumC5044jK0 = EnumC5044jK0.c0;
            } else {
                if (abstractC6829qS2.equals(C1855Rv1.g) ? true : abstractC6829qS2 instanceof C2375Wv1 ? true : abstractC6829qS2 instanceof C2583Yv1 ? true : abstractC6829qS2.equals(C1855Rv1.f) ? true : abstractC6829qS2.equals(C1855Rv1.c)) {
                    enumC5044jK0 = EnumC5044jK0.d0;
                } else if (abstractC6829qS2 instanceof C1959Sv1) {
                    enumC5044jK0 = EnumC5044jK0.e0;
                } else {
                    if (!(abstractC6829qS2 instanceof C2687Zv1 ? true : abstractC6829qS2 instanceof C2479Xv1 ? true : abstractC6829qS2.equals(C1855Rv1.e) ? true : abstractC6829qS2.equals(C1855Rv1.b))) {
                        throw new RuntimeException();
                    }
                    enumC5044jK0 = EnumC5044jK0.W;
                }
            }
        }
        return new H7(enumC5044jK0, AbstractC1815Rl1.g("plan: no bearer (", abstractC6829qS2.d(), ")"), null, 0, null, abstractC6829qS2, 28);
    }

    public final JSONObject f() {
        if (!this.k || this.c || this.o.a) {
            return null;
        }
        return new JSONObject().put("enabled", false);
    }

    public final JSONObject g() {
        if (!this.m || this.c || this.o.a) {
            return null;
        }
        return AbstractC8195vw.q("type", "disabled");
    }

    public final PJ1 h(byte[] bArr, boolean z, String str, boolean z2) {
        OJ1 oj1 = new OJ1();
        oj1.f(this.j);
        oj1.c.p("Authorization", "Bearer " + str);
        oj1.c.p("Content-Type", "application/json");
        if (z) {
            oj1.c.p("Accept", "text/event-stream");
        }
        if (this.k) {
            oj1.c.p("HTTP-Referer", "https://getmaya.online");
            oj1.c.p("X-Title", "Maya Android");
        }
        for (Map.Entry entry : this.f.entrySet()) {
            oj1.c((String) entry.getKey(), (String) entry.getValue());
        }
        if (z2 && z && this.e != null) {
            oj1.c.p("X-Maya-Speculative", "1");
        }
        int length = bArr.length;
        AbstractC1013Js2.c(bArr.length, 0, length);
        oj1.d("POST", new RJ1(r, length, bArr, 0));
        return oj1.a();
    }

    public final void k() {
        String str = this.n;
        if (str.length() > 0) {
            t.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
