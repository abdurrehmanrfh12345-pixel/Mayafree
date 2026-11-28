package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: Ty2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2076Ty2 implements InterfaceC6659pm2 {
    public final Context a;
    public final C9014zC2 b;
    public final C9014zC2 c;
    public final C5534lH1 d;
    public final CJ1 e;
    public final List f;

    public C2076Ty2(Context context) {
        this.a = context;
        this.b = new C9014zC2(context);
        C9014zC2 c9014zC2 = new C9014zC2(context);
        c9014zC2.b = true;
        this.c = c9014zC2;
        this.d = new C5534lH1(2);
        this.e = CJ1.f.p(context);
        this.f = Collections.singletonList("whatsapp_send_voice_note");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C2076Ty2 c2076Ty2, String str, String str2, boolean z, boolean z2, CS cs) {
        C1868Ry2 c1868Ry2;
        int i;
        String str3;
        boolean z3;
        boolean z4;
        Object h;
        boolean z5;
        C2076Ty2 c2076Ty22;
        C0725Gy2 c0725Gy2;
        boolean z6;
        AbstractC0517Ey2 abstractC0517Ey2;
        JSONObject jSONObject;
        C2076Ty2 c2076Ty23 = c2076Ty2;
        String str4 = str2;
        if (cs instanceof C1868Ry2) {
            c1868Ry2 = (C1868Ry2) cs;
            int i2 = c1868Ry2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1868Ry2.X = i2 - Integer.MIN_VALUE;
                C1868Ry2 c1868Ry22 = c1868Ry2;
                Object obj = c1868Ry22.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1868Ry22.X;
                if (i != 0) {
                    LX2.c(obj);
                    String s = AbstractC5894mj.s("voicenote:", AbstractC1564Pa2.s0(str).toString());
                    if (!WZ2.a(c2076Ty23.a)) {
                        return AbstractC8195vw.s("success", "message", "Phone lock hai — voice note bhejne ke liye WhatsApp kholna padta hai. Kuch bheja NAHI; unlock karke dobara bolo.", false);
                    }
                    C0725Gy2 a = AbstractC0205By2.a(s, str4);
                    if (a != null) {
                        if (!a.a.exists()) {
                            a = null;
                        }
                        if (a != null) {
                            z5 = z;
                            c2076Ty22 = c2076Ty23;
                            c0725Gy2 = a;
                            str3 = str;
                            z6 = z2;
                            c1868Ry22.Q = str4;
                            c1868Ry22.R = null;
                            c1868Ry22.S = null;
                            c1868Ry22.T = z6;
                            c1868Ry22.X = 2;
                            obj = c2076Ty22.i(str3, str4, c0725Gy2, z5, false, false, c1868Ry22);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            jSONObject = (JSONObject) obj;
                            return z6 ? jSONObject : jSONObject;
                        }
                    }
                    c1868Ry22.Q = c2076Ty23;
                    str3 = str;
                    c1868Ry22.R = str3;
                    c1868Ry22.S = str4;
                    z3 = z;
                    c1868Ry22.T = z3;
                    z4 = z2;
                    c1868Ry22.U = z4;
                    c1868Ry22.X = 1;
                    h = KX2.h(AbstractC7349sY.b, new C1452Ny2(c2076Ty23, str4, null), c1868Ry22);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z6 = c1868Ry22.T;
                        str4 = (String) c1868Ry22.Q;
                        LX2.c(obj);
                        jSONObject = (JSONObject) obj;
                        if (z6 && jSONObject.optBoolean("success")) {
                            jSONObject.put("message", AbstractC2628Zg2.l(jSONObject.optString("message"), " (Tumhare text me user khud 'main/mera' bol rahe the; note me maine unki taraf se ye bola: \"", str4, "\" — aage se aise hi third person me likhna.)"));
                            return jSONObject;
                        }
                    }
                    boolean z7 = c1868Ry22.U;
                    boolean z8 = c1868Ry22.T;
                    String str5 = c1868Ry22.S;
                    String str6 = c1868Ry22.R;
                    C2076Ty2 c2076Ty24 = (C2076Ty2) c1868Ry22.Q;
                    LX2.c(obj);
                    z4 = z7;
                    c2076Ty23 = c2076Ty24;
                    z3 = z8;
                    str4 = str5;
                    h = obj;
                    str3 = str6;
                }
                abstractC0517Ey2 = (AbstractC0517Ey2) h;
                if (abstractC0517Ey2 instanceof C0309Cy2) {
                    if (!(abstractC0517Ey2 instanceof C0413Dy2)) {
                        throw new RuntimeException();
                    }
                    C0413Dy2 c0413Dy2 = (C0413Dy2) abstractC0517Ey2;
                    EnumC2072Tx2 enumC2072Tx2 = c0413Dy2.a;
                    c2076Ty23.getClass();
                    return g(enumC2072Tx2, str3, c0413Dy2.b);
                }
                c0725Gy2 = ((C0309Cy2) abstractC0517Ey2).a;
                boolean z9 = z3;
                c2076Ty22 = c2076Ty23;
                z6 = z4;
                z5 = z9;
                c1868Ry22.Q = str4;
                c1868Ry22.R = null;
                c1868Ry22.S = null;
                c1868Ry22.T = z6;
                c1868Ry22.X = 2;
                obj = c2076Ty22.i(str3, str4, c0725Gy2, z5, false, false, c1868Ry22);
                if (obj == enumC7579tT) {
                }
                jSONObject = (JSONObject) obj;
                if (z6) {
                }
            }
        }
        c1868Ry2 = new C1868Ry2(c2076Ty23, cs);
        C1868Ry2 c1868Ry222 = c1868Ry2;
        Object obj2 = c1868Ry222.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1868Ry222.X;
        if (i != 0) {
        }
        abstractC0517Ey2 = (AbstractC0517Ey2) h;
        if (abstractC0517Ey2 instanceof C0309Cy2) {
        }
    }

    public static JSONObject g(EnumC2072Tx2 enumC2072Tx2, String str, String str2) {
        File file = W5.a;
        W5.c("VOICENOTE not made outcome=" + enumC2072Tx2.N);
        int ordinal = enumC2072Tx2.ordinal();
        String str3 = ordinal != 5 ? ordinal != 6 ? ordinal != 7 ? "error" : "unreachable" : "blocked_by_os" : "no_voice";
        JSONObject s = AbstractC8195vw.s("success", "message", DS2.c(enumC2072Tx2, str, 0L, str2), false);
        if (!AbstractC2396Xa2.p(str3)) {
            s.put("_reason", str3);
        }
        return s;
    }

    public static String h(PB2 pb2) {
        if (pb2 instanceof OB2) {
            return ((OB2) pb2).a;
        }
        if (pb2 instanceof NB2) {
            return ((NB2) pb2).a;
        }
        throw new RuntimeException();
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.f;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return Collections.singletonList(C0573Fm2.a("whatsapp_send_voice_note"));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C0829Hy2 c0829Hy2;
        int i;
        String str2;
        String str3;
        C2076Ty2 c2076Ty2;
        boolean z;
        MO2 g;
        String str4;
        String str5;
        String b;
        int i2;
        C1968Sx2 a;
        boolean optBoolean;
        boolean optBoolean2;
        int i3;
        boolean z2;
        C2076Ty2 c2076Ty22;
        String str6;
        boolean z3;
        boolean z4;
        String str7;
        boolean z5;
        boolean z6;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof C0829Hy2) {
            c0829Hy2 = (C0829Hy2) cs;
            int i4 = c0829Hy2.Z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0829Hy2.Z = i4 - Integer.MIN_VALUE;
                Object obj = c0829Hy2.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0829Hy2.Z;
                if (i != 0) {
                    LX2.c(obj);
                    if (!TX2.b(str, "whatsapp_send_voice_note")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                    }
                    String k = AbstractC8195vw.k("name", jSONObject2);
                    String optString = jSONObject2.optString("text");
                    StringBuilder sb = new StringBuilder(optString.length());
                    int length = optString.length();
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < length) {
                        char charAt = optString.charAt(i5);
                        String str8 = optString;
                        if (charAt == '[') {
                            i6++;
                        } else if (charAt == ']') {
                            if (i6 > 0) {
                                i6--;
                            }
                        } else if (i6 <= 0 && !Character.isSurrogate(charAt)) {
                            if (Character.isISOControl(charAt)) {
                                sb.append(' ');
                            } else {
                                sb.append(charAt);
                            }
                        }
                        i5++;
                        optString = str8;
                    }
                    StringBuilder sb2 = new StringBuilder(sb.length());
                    int i7 = 0;
                    boolean z7 = false;
                    while (i7 < sb.length()) {
                        char charAt2 = sb.charAt(i7);
                        if (AbstractC5857mZ2.c(charAt2)) {
                            if (!z7 && sb2.length() > 0) {
                                sb2.append(' ');
                            }
                            z = true;
                        } else {
                            sb2.append(charAt2);
                            z = false;
                        }
                        i7++;
                        z7 = z;
                    }
                    String l = AbstractC4244g8.l(sb2);
                    if (k.length() == 0 || l.length() == 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kisko bhejna hai aur voice note me kya bolna hai — dono chahiye.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    if (l.length() > 600) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.i("Itna lamba voice note nahi banati (", l.length(), " akshar, had 600 — lagbhag 40 second). Chhota karke dobara likho, kuch bheja NAHI."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    String c = C8266wD0.c(3, 0L);
                    if (AbstractC5749m82.i(c, SK.d0(AbstractC5749m82.l, AbstractC5749m82.K)) == 2) {
                        W5.c("VOICENOTE refused why=not_asked");
                        if (c == null) {
                            c = "";
                        }
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Voice note NAHI banaya — user ne voice note ki koi baat nahi ki (suna: \"", AbstractC1564Pa2.p0(60, c), "\"). Pehle unse poochho kya karna hai."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s3.put("_reason", "needs_input");
                        }
                        return s3;
                    }
                    c0829Hy2.Q = this;
                    c0829Hy2.R = jSONObject2;
                    c0829Hy2.S = k;
                    c0829Hy2.T = l;
                    c0829Hy2.Z = 1;
                    Object h = KX2.h(AbstractC7349sY.b, new C1972Sy2(this, null), c0829Hy2);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = k;
                    str3 = l;
                    obj = h;
                    c2076Ty2 = this;
                } else if (i == 1) {
                    str3 = c0829Hy2.T;
                    String str9 = c0829Hy2.S;
                    JSONObject jSONObject3 = (JSONObject) c0829Hy2.R;
                    c2076Ty2 = c0829Hy2.Q;
                    LX2.c(obj);
                    str2 = str9;
                    jSONObject2 = jSONObject3;
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            LX2.c(obj);
                        }
                        if (i == 4) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = c0829Hy2.W;
                    z3 = c0829Hy2.V;
                    i3 = c0829Hy2.U;
                    str6 = c0829Hy2.S;
                    str2 = (String) c0829Hy2.R;
                    c2076Ty22 = c0829Hy2.Q;
                    LX2.c(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        b = str6;
                        c2076Ty2 = c2076Ty22;
                        optBoolean2 = z2;
                        i2 = i3;
                        optBoolean = z3;
                        z5 = true;
                        str7 = str2;
                        z4 = optBoolean2;
                        boolean z8 = optBoolean;
                        i3 = i2;
                        z6 = z8;
                        if (!z5) {
                            String obj2 = AbstractC1564Pa2.s0(str7).toString();
                            Locale locale = Locale.ROOT;
                            String k2 = AbstractC3830eU.k("voice\u0001", obj2.toLowerCase(locale), "\u0001", AbstractC1564Pa2.s0(b).toString().toLowerCase(locale));
                            C5534lH1 c5534lH1 = c2076Ty2.d;
                            String s4 = AbstractC5894mj.s("voicenote:", AbstractC1564Pa2.s0(str7).toString());
                            C0933Iy2 c0933Iy2 = new C0933Iy2(k2, str7, c2076Ty2, b, z4, i3 != 0, null);
                            c0829Hy2.Q = null;
                            c0829Hy2.R = null;
                            c0829Hy2.S = null;
                            c0829Hy2.T = null;
                            c0829Hy2.Z = 3;
                            obj = c5534lH1.b(s4, c0933Iy2, c0829Hy2);
                            return obj == enumC7579tT ? enumC7579tT : obj;
                        }
                        String str10 = AbstractC5894mj.s("voicenote:", AbstractC1564Pa2.s0(str7).toString()) + "\u0001" + b.toLowerCase(Locale.ROOT) + "\u0001confirmed=" + z6;
                        C5534lH1 c5534lH12 = c2076Ty2.d;
                        C1037Jy2 c1037Jy2 = new C1037Jy2(c2076Ty2, str7, b, z6, z4, null);
                        c0829Hy2.Q = null;
                        c0829Hy2.R = null;
                        c0829Hy2.S = null;
                        c0829Hy2.T = null;
                        c0829Hy2.Z = 4;
                        obj = c5534lH12.b(str10, c1037Jy2, c0829Hy2);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    z4 = z2;
                    z6 = z3;
                    b = str6;
                    str7 = str2;
                    c2076Ty2 = c2076Ty22;
                    z5 = false;
                    if (!z5) {
                    }
                }
                g = AbstractC5646lj1.g(str3, (C5396kj1) obj, str2);
                if (!(g instanceof C4645hj1)) {
                    b = g.b();
                } else {
                    if (!(g instanceof C5145jj1)) {
                        if (!(g instanceof C4895ij1)) {
                            throw new RuntimeException();
                        }
                        File file = W5.a;
                        int i8 = ((C4895ij1) g).h;
                        if (i8 == 1) {
                            str4 = "NO_NAME";
                        } else {
                            if (i8 != 2) {
                                throw null;
                            }
                            str4 = "UNSURE";
                        }
                        W5.c("VOICENOTE on_behalf=refused why=".concat(str4.toLowerCase(Locale.ROOT)));
                        int C = AbstractC8195vw.C(i8);
                        if (C == 0) {
                            str5 = "Voice note NAHI banaya, kuch bheja nahi — text user ki apni boli me hai ('main ... aaunga', 'mera'), aur app me user ka naam save nahi hai. Note tum unki taraf se bolti ho, to wo unke naam se third person me jaana chahiye ('<naam> 10 minute me aa rahe hain'), warna sunne wala samjhega ki tum khud aa rahi ho. User se unka naam poochho, set_user_name se save karo, phir naam ke saath dobara likh ke bhejo.";
                        } else {
                            if (C != 1) {
                                throw new RuntimeException();
                            }
                            str5 = "Voice note NAHI banaya, kuch bheja nahi — text user ki apni boli me hai ('I ...'), aur main use theek se third person me nahi badal payi. Note unki taraf se, unke naam se dobara likho ('<naam> will be there in 10 minutes', ya '<naam> 10 minute me aa rahe hain') aur phir bhejo.";
                        }
                        JSONObject s5 = AbstractC8195vw.s("success", "message", str5, false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s5.put("_reason", "needs_input");
                        }
                        return s5;
                    }
                    W5.c("VOICENOTE on_behalf=rewritten");
                    b = g.b();
                }
                i2 = !TX2.b(b, str3) ? 1 : 0;
                a = AbstractC0621Fy2.a.a(AbstractC0389Ds2.a.get(), System.currentTimeMillis(), str2);
                if (a == null) {
                    File file2 = W5.a;
                    StringBuilder sb3 = new StringBuilder("VOICENOTE refused why=already_sent went=");
                    boolean z9 = a.c;
                    AbstractC8452wx2.k(sb3, z9);
                    ConcurrentHashMap concurrentHashMap = NT1.a;
                    String b2 = NT1.b(a.b);
                    return AbstractC8195vw.s("success", "message", z9 ? AT0.i("Voice note '", str2, "' ko is baat pe pehle hi ja chuka hai (", b2, ") — dobara NAHI bheja, ek hi kaafi hai. User ko bas 'bhej diya' bolo. Naya note tabhi jab user khud dobara bolein.") : AT0.i("Voice note '", str2, "' ke liye Send pehle hi dab chuka hai (", b2, "), par confirm nahi hua tha ki gaya — dobara NAHI bheja, warna do baar ja sakta hai. User ko bolo WhatsApp me dekh lein; nahi gaya ho to wo khud dobara bolein."), z9);
                }
                if (b.length() > 600) {
                    JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC5894mj.i("Itna lamba voice note nahi banati (", b.length(), " akshar, had 600). Chhota karke dobara likho, kuch bheja NAHI."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s6.put("_reason", "needs_input");
                    }
                    return s6;
                }
                optBoolean = jSONObject2.optBoolean("confirmed", false);
                optBoolean2 = jSONObject2.optBoolean("business", false);
                if (!jSONObject2.optBoolean("is_group", false)) {
                    LV lv = AbstractC7349sY.b;
                    C1141Ky2 c1141Ky2 = new C1141Ky2(c2076Ty2, str2, null);
                    c0829Hy2.Q = c2076Ty2;
                    c0829Hy2.R = str2;
                    c0829Hy2.S = b;
                    c0829Hy2.T = null;
                    c0829Hy2.U = i2;
                    c0829Hy2.V = optBoolean;
                    c0829Hy2.W = optBoolean2;
                    c0829Hy2.Z = 2;
                    Object h2 = KX2.h(lv, c1141Ky2, c0829Hy2);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i3 = i2;
                    z2 = optBoolean2;
                    c2076Ty22 = c2076Ty2;
                    str6 = b;
                    obj = h2;
                    z3 = optBoolean;
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
                z5 = true;
                str7 = str2;
                z4 = optBoolean2;
                boolean z82 = optBoolean;
                i3 = i2;
                z6 = z82;
                if (!z5) {
                }
            }
        }
        c0829Hy2 = new C0829Hy2(this, cs);
        Object obj3 = c0829Hy2.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0829Hy2.Z;
        if (i != 0) {
        }
        g = AbstractC5646lj1.g(str3, (C5396kj1) obj3, str2);
        if (!(g instanceof C4645hj1)) {
        }
        i2 = !TX2.b(b, str3) ? 1 : 0;
        a = AbstractC0621Fy2.a.a(AbstractC0389Ds2.a.get(), System.currentTimeMillis(), str2);
        if (a == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, String str2, boolean z, CS cs) {
        C1556Oy2 c1556Oy2;
        int i;
        String s;
        Object h;
        C2076Ty2 c2076Ty2;
        AbstractC0517Ey2 abstractC0517Ey2;
        String str3;
        if (cs instanceof C1556Oy2) {
            c1556Oy2 = (C1556Oy2) cs;
            int i2 = c1556Oy2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1556Oy2.X = i2 - Integer.MIN_VALUE;
                Object obj = c1556Oy2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1556Oy2.X;
                if (i != 0) {
                    LX2.c(obj);
                    s = AbstractC5894mj.s("voicenote:", AbstractC1564Pa2.s0(str).toString());
                    c1556Oy2.Q = this;
                    c1556Oy2.R = str;
                    c1556Oy2.S = str2;
                    c1556Oy2.T = s;
                    c1556Oy2.U = z;
                    c1556Oy2.X = 1;
                    h = KX2.h(AbstractC7349sY.b, new C1452Ny2(this, str2, null), c1556Oy2);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2076Ty2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c1556Oy2.U;
                    String str4 = c1556Oy2.T;
                    str2 = c1556Oy2.S;
                    String str5 = c1556Oy2.R;
                    C2076Ty2 c2076Ty22 = c1556Oy2.Q;
                    LX2.c(obj);
                    s = str4;
                    str = str5;
                    c2076Ty2 = c2076Ty22;
                    h = obj;
                }
                abstractC0517Ey2 = (AbstractC0517Ey2) h;
                if (abstractC0517Ey2 instanceof C0309Cy2) {
                    if (!(abstractC0517Ey2 instanceof C0413Dy2)) {
                        throw new RuntimeException();
                    }
                    C0413Dy2 c0413Dy2 = (C0413Dy2) abstractC0517Ey2;
                    EnumC2072Tx2 enumC2072Tx2 = c0413Dy2.a;
                    c2076Ty2.getClass();
                    return g(enumC2072Tx2, str, c0413Dy2.b);
                }
                C0725Gy2 c0725Gy2 = ((C0309Cy2) abstractC0517Ey2).a;
                AbstractC0205By2.c(s, str2, c0725Gy2);
                JT1 jt1 = JT1.a;
                StringBuilder i3 = AbstractC1815Rl1.i(AbstractC1564Pa2.s0(str2).toString(), "\n[voice:");
                String str6 = c0725Gy2.c;
                i3.append(str6);
                i3.append("]");
                JT1.e(jt1, s, i3.toString());
                long j = (c0725Gy2.b + 500) / 1000;
                File file = W5.a;
                int i4 = c0725Gy2.d;
                if (i4 == 1) {
                    str3 = "SAME";
                } else if (i4 == 2) {
                    str3 = "SAME_NAME";
                } else {
                    if (i4 != 3) {
                        throw null;
                    }
                    str3 = "OTHER";
                }
                StringBuilder o = AbstractC8195vw.o("VOICENOTE staged voice=", str6, " match=", str3.toLowerCase(Locale.ROOT), " s=");
                o.append(j);
                W5.c(o.toString());
                String str7 = z ? " (confirmed=true pehle hi aa gaya tha par user ne ye preview suna hi nahi tha — isliye roka.)" : "";
                StringBuilder n = AbstractC8195vw.n("CONFIRM_REQUIRED — '", str, "' ek GROUP hai, isliye voice note abhi bheja NAHI hai. Group me ye ", j);
                n.append(" second ka voice note jayega, ");
                AbstractC3637di0.o(n, c0725Gy2.e, ":\n\n\"", str2, "\"\n\nYe shabd user ko sunao, kaunsi awaaz hai wo bhi batao, aur poochho \"bhej dun?\". Unke saaf 'haan' ke baad wahi tool same name aur same text ke saath confirmed=true se dobara call karo.");
                n.append(str7);
                return AbstractC8195vw.s("success", "message", n.toString(), true);
            }
        }
        c1556Oy2 = new C1556Oy2(this, cs);
        Object obj2 = c1556Oy2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1556Oy2.X;
        if (i != 0) {
        }
        abstractC0517Ey2 = (AbstractC0517Ey2) h;
        if (abstractC0517Ey2 instanceof C0309Cy2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x01bb, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0205, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x029f, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0407 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x0405 -> B:11:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(C9014zC2 c9014zC2, long j, CS cs) {
        C1660Py2 c1660Py2;
        int i;
        C1660Py2 c1660Py22;
        long currentTimeMillis;
        int i2;
        long j2;
        UG1 obj;
        C9014zC2 c9014zC22;
        C9014zC2 c9014zC23;
        UG1 ug1;
        long j3;
        long j4;
        int i3;
        C1656Px2 c1656Px2;
        C1660Py2 c1660Py23;
        EnumC7579tT enumC7579tT;
        C1760Qx2 c1760Qx2;
        char c;
        EnumC7579tT enumC7579tT2;
        int i4;
        Iterator it;
        Integer num;
        int parseInt;
        int i5;
        int i6;
        Object s;
        int i7 = 1;
        if (cs instanceof C1660Py2) {
            c1660Py2 = (C1660Py2) cs;
            int i8 = c1660Py2.X;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c1660Py2.X = i8 - Integer.MIN_VALUE;
                Object obj2 = c1660Py2.V;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                i = c1660Py2.X;
                if (i != 0) {
                    LX2.c(obj2);
                    c1660Py22 = c1660Py2;
                    currentTimeMillis = System.currentTimeMillis() + 3000;
                    i2 = 0;
                    j2 = j;
                    obj = new Object();
                    c9014zC22 = c9014zC2;
                    int i9 = i2 + i7;
                    if (i9 != i7) {
                    }
                    c1660Py22.Q = c9014zC22;
                    c1660Py22.R = obj;
                    c1660Py22.S = j2;
                    c1660Py22.T = currentTimeMillis;
                    c1660Py22.U = i9;
                    c1660Py22.X = i7;
                    s = c9014zC22.s(r14, c1660Py22);
                    if (s != enumC7579tT3) {
                    }
                } else if (i == 1) {
                    i3 = c1660Py2.U;
                    j4 = c1660Py2.T;
                    j3 = c1660Py2.S;
                    ug1 = c1660Py2.R;
                    c9014zC23 = c1660Py2.Q;
                    LX2.c(obj2);
                    c1656Px2 = (C1656Px2) obj2;
                    if (c1656Px2 == null) {
                    }
                    List list = AbstractC1864Rx2.a;
                    c1760Qx2 = (C1760Qx2) ug1.N;
                    if (c1760Qx2 == null) {
                    }
                    c1660Py2 = c1660Py23;
                    c1660Py2.Q = c9014zC23;
                    c1660Py2.R = ug1;
                    c1660Py2.S = j3;
                    c1660Py2.T = j4;
                    c1660Py2.U = i3;
                    c = 2;
                    c1660Py2.X = 2;
                    enumC7579tT2 = enumC7579tT;
                    if (AbstractC4040fJ2.d(400L, c1660Py2) == enumC7579tT2) {
                    }
                    int i10 = i3;
                    c1660Py22 = c1660Py2;
                    obj = ug1;
                    i2 = i10;
                    long j5 = j4;
                    j2 = j3;
                    currentTimeMillis = j5;
                    enumC7579tT3 = enumC7579tT2;
                    c9014zC22 = c9014zC23;
                    i7 = 1;
                    int i92 = i2 + i7;
                    if (i92 != i7) {
                    }
                    c1660Py22.Q = c9014zC22;
                    c1660Py22.R = obj;
                    c1660Py22.S = j2;
                    c1660Py22.T = currentTimeMillis;
                    c1660Py22.U = i92;
                    c1660Py22.X = i7;
                    s = c9014zC22.s(r14, c1660Py22);
                    if (s != enumC7579tT3) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c1660Py2.U;
                    j4 = c1660Py2.T;
                    j3 = c1660Py2.S;
                    ug1 = c1660Py2.R;
                    c9014zC23 = c1660Py2.Q;
                    LX2.c(obj2);
                    c = 2;
                    enumC7579tT2 = enumC7579tT3;
                    int i102 = i3;
                    c1660Py22 = c1660Py2;
                    obj = ug1;
                    i2 = i102;
                    long j52 = j4;
                    j2 = j3;
                    currentTimeMillis = j52;
                    enumC7579tT3 = enumC7579tT2;
                    c9014zC22 = c9014zC23;
                    i7 = 1;
                    int i922 = i2 + i7;
                    long j6 = i922 != i7 ? 2000L : 300L;
                    c1660Py22.Q = c9014zC22;
                    c1660Py22.R = obj;
                    c1660Py22.S = j2;
                    c1660Py22.T = currentTimeMillis;
                    c1660Py22.U = i922;
                    c1660Py22.X = i7;
                    s = c9014zC22.s(j6, c1660Py22);
                    if (s != enumC7579tT3) {
                        return enumC7579tT3;
                    }
                    c9014zC23 = c9014zC22;
                    obj2 = s;
                    ug1 = obj;
                    c1660Py2 = c1660Py22;
                    i3 = i922;
                    long j7 = j2;
                    j4 = currentTimeMillis;
                    j3 = j7;
                    c1656Px2 = (C1656Px2) obj2;
                    if (c1656Px2 == null) {
                        List list2 = AbstractC1864Rx2.a;
                        List list3 = c1656Px2.a;
                        ArrayList arrayList = new ArrayList(UK.t(list3, 10));
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((String) it2.next()).toLowerCase(Locale.ROOT));
                        }
                        List list4 = c1656Px2.b;
                        ArrayList arrayList2 = new ArrayList(UK.t(list4, 10));
                        Iterator it3 = list4.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((String) it3.next()).toLowerCase(Locale.ROOT));
                        }
                        List list5 = c1656Px2.c;
                        ArrayList arrayList3 = new ArrayList(UK.t(list5, 10));
                        for (Iterator it4 = list5.iterator(); it4.hasNext(); it4 = it4) {
                            arrayList3.add(((String) it4.next()).toLowerCase(Locale.ROOT));
                        }
                        boolean isEmpty = arrayList.isEmpty();
                        List list6 = AbstractC1864Rx2.b;
                        if (!isEmpty) {
                            Iterator it5 = arrayList.iterator();
                            loop14: while (it5.hasNext()) {
                                Iterator it6 = it5;
                                String str = (String) it5.next();
                                enumC7579tT = enumC7579tT3;
                                List list7 = AbstractC1864Rx2.a;
                                c1660Py23 = c1660Py2;
                                if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                                    Iterator it7 = list7.iterator();
                                    while (it7.hasNext()) {
                                        Iterator it8 = it7;
                                        if (AbstractC1564Pa2.x(str, (String) it7.next(), false)) {
                                            break loop14;
                                        }
                                        it7 = it8;
                                    }
                                }
                                it5 = it6;
                                c1660Py2 = c1660Py23;
                                enumC7579tT3 = enumC7579tT;
                            }
                        }
                        c1660Py23 = c1660Py2;
                        enumC7579tT = enumC7579tT3;
                        if (!arrayList2.isEmpty()) {
                            Iterator it9 = arrayList2.iterator();
                            loop3: while (it9.hasNext()) {
                                String str2 = (String) it9.next();
                                if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                    Iterator it10 = list6.iterator();
                                    while (it10.hasNext()) {
                                        Iterator it11 = it9;
                                        Iterator it12 = it10;
                                        if (AbstractC1564Pa2.x(str2, (String) it10.next(), false)) {
                                            break loop3;
                                        }
                                        it9 = it11;
                                        it10 = it12;
                                    }
                                }
                                it9 = it9;
                            }
                        }
                        boolean z = false;
                        if (!arrayList.isEmpty()) {
                            Iterator it13 = arrayList.iterator();
                            loop5: while (it13.hasNext()) {
                                String str3 = (String) it13.next();
                                List list8 = AbstractC1864Rx2.c;
                                Iterator it14 = it13;
                                if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                                    Iterator it15 = list8.iterator();
                                    while (it15.hasNext()) {
                                        Iterator it16 = it15;
                                        if (AbstractC1564Pa2.x(str3, (String) it15.next(), false)) {
                                            break loop5;
                                        }
                                        it15 = it16;
                                    }
                                }
                                it13 = it14;
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Iterator it17 = arrayList2.iterator();
                            loop10: while (it17.hasNext()) {
                                String str4 = (String) it17.next();
                                List list9 = AbstractC1864Rx2.d;
                                if (!(list9 instanceof Collection) || !list9.isEmpty()) {
                                    Iterator it18 = list9.iterator();
                                    while (it18.hasNext()) {
                                        it = it17;
                                        if (AbstractC1564Pa2.x(str4, (String) it18.next(), false)) {
                                            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                                Iterator it19 = list6.iterator();
                                                while (it19.hasNext()) {
                                                    if (AbstractC1564Pa2.x(str4, (String) it19.next(), false)) {
                                                        break;
                                                    }
                                                }
                                                break loop10;
                                            }
                                            break;
                                        }
                                        it17 = it;
                                    }
                                }
                                it = it17;
                                it17 = it;
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            Iterator it20 = arrayList3.iterator();
                            while (it20.hasNext()) {
                                String str5 = (String) it20.next();
                                i4 = 0;
                                if (AbstractC2396Xa2.m(str5, ".opus", false) || AbstractC2396Xa2.m(str5, ".ogg", false)) {
                                    break;
                                }
                            }
                        }
                        i4 = 0;
                        boolean z2 = false;
                        Iterator it21 = SK.d0(list4, list5).iterator();
                        while (true) {
                            if (!it21.hasNext()) {
                                num = null;
                                break;
                            }
                            String obj3 = AbstractC1564Pa2.s0((String) it21.next()).toString();
                            int i11 = i4;
                            while (true) {
                                if (i11 >= obj3.length()) {
                                    num = null;
                                    break;
                                }
                                if (Character.isDigit(obj3.charAt(i11))) {
                                    int i12 = i11;
                                    while (i12 < obj3.length() && Character.isDigit(obj3.charAt(i12))) {
                                        i12++;
                                    }
                                    int i13 = i12 - i11;
                                    int i14 = (1 > i13 || i13 >= 3) ? i4 : 1;
                                    boolean z3 = i12 < obj3.length() && obj3.charAt(i12) == ':' && (i5 = i12 + 2) < obj3.length() + 1 && i5 <= obj3.length() + (-1) && Character.isDigit(obj3.charAt(i12 + 1)) && Character.isDigit(obj3.charAt(i5)) && ((i6 = i12 + 3) == obj3.length() || !Character.isDigit(obj3.charAt(i6)));
                                    if (i14 != 0 && z3 && (parseInt = Integer.parseInt(obj3.substring(i12 + 1, i12 + 3))) < 60) {
                                        num = Integer.valueOf((Integer.parseInt(obj3.substring(i11, i12)) * 60) + parseInt);
                                        break;
                                    }
                                    i11 = i12;
                                    i4 = 0;
                                } else {
                                    i11++;
                                }
                            }
                            if (num != null) {
                                break;
                            }
                            i4 = 0;
                        }
                        ug1.N = new C1760Qx2((!z || z2) ? (!z2 || z) ? 3 : 2 : 1, num, num != null && Math.abs(num.intValue() - ((int) ((((long) 500) + j3) / ((long) 1000)))) <= 2);
                    } else {
                        c1660Py23 = c1660Py2;
                        enumC7579tT = enumC7579tT3;
                    }
                    List list10 = AbstractC1864Rx2.a;
                    c1760Qx2 = (C1760Qx2) ug1.N;
                    if ((c1760Qx2 == null && c1760Qx2.a != 3 && c1760Qx2.b != null) || System.currentTimeMillis() >= j4) {
                        File file = W5.a;
                        C1760Qx2 c1760Qx22 = (C1760Qx2) ug1.N;
                        W5.c("VOICENOTE bubble reads=" + i3 + " settled=" + ((c1760Qx22 == null || c1760Qx22.a == 3 || c1760Qx22.b == null) ? false : true));
                        return ug1.N;
                    }
                    c1660Py2 = c1660Py23;
                    c1660Py2.Q = c9014zC23;
                    c1660Py2.R = ug1;
                    c1660Py2.S = j3;
                    c1660Py2.T = j4;
                    c1660Py2.U = i3;
                    c = 2;
                    c1660Py2.X = 2;
                    enumC7579tT2 = enumC7579tT;
                    if (AbstractC4040fJ2.d(400L, c1660Py2) == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    int i1022 = i3;
                    c1660Py22 = c1660Py2;
                    obj = ug1;
                    i2 = i1022;
                    long j522 = j4;
                    j2 = j3;
                    currentTimeMillis = j522;
                    enumC7579tT3 = enumC7579tT2;
                    c9014zC22 = c9014zC23;
                    i7 = 1;
                    int i9222 = i2 + i7;
                    if (i9222 != i7) {
                    }
                    c1660Py22.Q = c9014zC22;
                    c1660Py22.R = obj;
                    c1660Py22.S = j2;
                    c1660Py22.T = currentTimeMillis;
                    c1660Py22.U = i9222;
                    c1660Py22.X = i7;
                    s = c9014zC22.s(j6, c1660Py22);
                    if (s != enumC7579tT3) {
                    }
                }
            }
        }
        c1660Py2 = new C1660Py2(this, cs);
        Object obj22 = c1660Py2.V;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        i = c1660Py2.X;
        if (i != 0) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x002c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x039d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0574 A[Catch: all -> 0x0578, TRY_LEAVE, TryCatch #1 {all -> 0x0578, blocks: (B:14:0x056c, B:16:0x0574), top: B:13:0x056c }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r3v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v20, types: [int] */
    /* JADX WARN: Type inference failed for: r3v21, types: [int] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, String str2, C0725Gy2 c0725Gy2, boolean z, boolean z2, boolean z3, CS cs) {
        C1764Qy2 c1764Qy2;
        C1764Qy2 c1764Qy22;
        String s;
        String l;
        Object rk1;
        Object rk12;
        EnumC7579tT enumC7579tT;
        C1764Qy2 c1764Qy23;
        int i;
        String str3;
        C9014zC2 c9014zC2;
        C2076Ty2 c2076Ty2;
        PB2 pb2;
        boolean z4;
        int i2;
        C1764Qy2 c1764Qy24;
        C0725Gy2 c0725Gy22;
        PB2 pb22;
        String str4;
        C2076Ty2 c2076Ty22;
        int i3;
        C1760Qx2 c1760Qx2;
        boolean z5;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z6;
        boolean z7;
        boolean z8;
        int i4;
        EnumC2072Tx2 enumC2072Tx2;
        EnumC7579tT enumC7579tT2;
        String str9;
        OB2 ob2;
        String str10;
        long j;
        ?? r3;
        Boolean f;
        EnumC7579tT enumC7579tT3;
        EnumC7579tT enumC7579tT4;
        String str11;
        String str12;
        boolean z9;
        PB2 pb23;
        EnumC2072Tx2 enumC2072Tx22;
        int i5;
        String str13;
        EnumC7579tT enumC7579tT5;
        C1764Qy2 c1764Qy25;
        EnumC7579tT enumC7579tT6;
        long j2;
        EnumC2072Tx2 enumC2072Tx23;
        boolean z10;
        int i6;
        boolean z11;
        String str14;
        String str15;
        C1779Rc1 c1779Rc1;
        boolean booleanValue;
        int i7;
        boolean z12;
        boolean z13;
        boolean z14;
        long j3;
        EnumC2072Tx2 enumC2072Tx24;
        String str16;
        PB2 pb24;
        C2076Ty2 c2076Ty23;
        String h;
        String str17;
        PB2 pb25;
        String str18;
        PB2 pb26;
        String str19;
        JSONObject s2;
        MayaAccessibilityService mayaAccessibilityService;
        String str20 = str;
        String str21 = str2;
        C0725Gy2 c0725Gy23 = c0725Gy2;
        boolean z15 = z3;
        if (cs instanceof C1764Qy2) {
            c1764Qy2 = (C1764Qy2) cs;
            int i8 = c1764Qy2.j0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c1764Qy2.j0 = i8 - Integer.MIN_VALUE;
                c1764Qy22 = c1764Qy2;
                Object obj = c1764Qy22.h0;
                EnumC7579tT enumC7579tT7 = EnumC7579tT.N;
                switch (c1764Qy22.j0) {
                    case 0:
                        LX2.c(obj);
                        s = AbstractC5894mj.s("voicenote:", AbstractC1564Pa2.s0(str).toString());
                        l = AbstractC2628Zg2.l(AbstractC1564Pa2.s0(str2).toString(), "\n[voice:", c0725Gy23.c, "]");
                        if (!c0725Gy23.a.exists()) {
                            AbstractC0205By2.d(s, str21);
                            if (!z15) {
                                return AbstractC8195vw.s("success", "message", DS2.c(EnumC2072Tx2.NOT_SENT, str20, 0L, "Note ki file mit gayi — dobara bolo."), false);
                            }
                            c1764Qy22.j0 = 1;
                            obj = e(str20, str21, false, c1764Qy22);
                            if (obj == enumC7579tT7) {
                                return enumC7579tT7;
                            }
                            return (JSONObject) obj;
                        }
                        if (!WZ2.a(this.a)) {
                            if (z15) {
                                JT1.e(JT1.a, s, l);
                            } else {
                                AbstractC0205By2.c(s, str21, c0725Gy23);
                            }
                            return AbstractC8195vw.s("success", "message", "Phone lock hai — voice note bhejne ke liye WhatsApp kholna padta hai. Kuch bheja NAHI; unlock karke ".concat(z15 ? "'haan bhejo' bolo." : "dobara bolo."), false);
                        }
                        try {
                            Context context = this.a;
                            rk1 = FileProvider.d(context, context.getPackageName() + ".fileprovider", c0725Gy23.a);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        Uri uri = (Uri) rk1;
                        if (uri == null) {
                            return AbstractC8195vw.s("success", "message", DS2.c(EnumC2072Tx2.NOT_SENT, str20, 0L, "File share nahi ho payi."), false);
                        }
                        C9014zC2 c9014zC22 = z ? this.c : this.b;
                        try {
                            C3707e c3707e = C3707e.a;
                            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                            MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                            rk12 = mayaAccessibilityService3 != null ? mayaAccessibilityService3.k() : null;
                        } catch (Throwable th2) {
                            rk12 = new RK1(th2);
                        }
                        if (rk12 instanceof RK1) {
                            rk12 = null;
                        }
                        String str22 = (String) rk12;
                        c1764Qy22.Q = this;
                        c1764Qy22.R = str20;
                        c1764Qy22.S = str21;
                        c1764Qy22.T = c0725Gy23;
                        c1764Qy22.U = s;
                        c1764Qy22.V = l;
                        c1764Qy22.W = c9014zC22;
                        c1764Qy22.X = str22;
                        c1764Qy22.c0 = z15;
                        c1764Qy22.j0 = 2;
                        enumC7579tT = enumC7579tT7;
                        c1764Qy23 = c1764Qy22;
                        i = 1;
                        Object O = c9014zC22.O(str, uri, "audio/ogg", "", z2, c1764Qy23);
                        if (O == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str3 = str22;
                        obj = O;
                        c9014zC2 = c9014zC22;
                        c2076Ty2 = this;
                        pb2 = (PB2) obj;
                        z4 = pb2 instanceof OB2;
                        if (pb2 instanceof NB2) {
                            String lowerCase = ((NB2) pb2).a.toLowerCase(Locale.ROOT);
                            if (AbstractC1564Pa2.x(lowerCase, "pakka nahi", false) || AbstractC1564Pa2.x(lowerCase, "pakka nahi keh", false) || AbstractC1564Pa2.x(lowerCase, "gaya ya nahi", false)) {
                                i2 = i;
                                if (z4) {
                                    long j4 = c0725Gy23.b;
                                    c1764Qy24 = c1764Qy23;
                                    c1764Qy24.Q = c2076Ty2;
                                    c1764Qy24.R = str20;
                                    c1764Qy24.S = str21;
                                    c1764Qy24.T = c0725Gy23;
                                    c1764Qy24.U = s;
                                    c1764Qy24.V = l;
                                    c1764Qy24.W = str3;
                                    c1764Qy24.X = pb2;
                                    c1764Qy24.c0 = z15;
                                    c1764Qy24.e0 = z4 ? 1 : 0;
                                    c1764Qy24.f0 = i2;
                                    c1764Qy24.j0 = 3;
                                    Object f2 = c2076Ty2.f(c9014zC2, j4, c1764Qy24);
                                    if (f2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    z5 = z15;
                                    str5 = str21;
                                    str6 = s;
                                    str7 = str20;
                                    str8 = l;
                                    c2076Ty22 = c2076Ty2;
                                    i3 = i2;
                                    obj = f2;
                                    z6 = z4 ? 1 : 0;
                                    c1760Qx2 = (C1760Qx2) obj;
                                    String str23 = str5;
                                    z15 = z5;
                                    c0725Gy22 = c0725Gy23;
                                    pb22 = pb2;
                                    str4 = str8;
                                    str20 = str7;
                                    s = str6;
                                    str21 = str23;
                                    z7 = z6;
                                    z8 = z7;
                                    boolean z16 = i3 != 0;
                                    if (z8 && z16) {
                                        enumC2072Tx2 = EnumC2072Tx2.SENT_UNSURE;
                                    } else if (!z8) {
                                        enumC2072Tx2 = EnumC2072Tx2.NOT_SENT;
                                    } else if (c1760Qx2 == null) {
                                        enumC2072Tx2 = EnumC2072Tx2.SENT_UNVERIFIED;
                                    } else {
                                        int i9 = c1760Qx2.a;
                                        if (i9 != 1) {
                                            i4 = 2;
                                            enumC2072Tx2 = i9 == 2 ? EnumC2072Tx2.SENT_AS_AUDIO_FILE : EnumC2072Tx2.SENT_UNVERIFIED;
                                            File file = W5.a;
                                            if (c1760Qx2 != null || (i5 = c1760Qx2.a) == 0) {
                                                enumC7579tT2 = enumC7579tT;
                                                str9 = "none";
                                            } else {
                                                enumC7579tT2 = enumC7579tT;
                                                if (i5 == 1) {
                                                    str13 = "VOICE_NOTE";
                                                } else if (i5 == i4) {
                                                    str13 = "AUDIO_FILE";
                                                } else {
                                                    if (i5 != 3) {
                                                        throw null;
                                                    }
                                                    str13 = "UNKNOWN";
                                                }
                                                str9 = str13.toLowerCase(Locale.ROOT);
                                            }
                                            boolean z17 = c1760Qx2 == null && c1760Qx2.c;
                                            String str24 = enumC2072Tx2.N;
                                            boolean z18 = z7;
                                            StringBuilder sb = new StringBuilder("WA voice bubble kind=");
                                            sb.append(str9);
                                            sb.append(" dur_ok=");
                                            sb.append(z17);
                                            sb.append(" outcome=");
                                            AbstractC8195vw.y(sb, str24);
                                            ob2 = !(pb22 instanceof OB2) ? (OB2) pb22 : null;
                                            if (ob2 != null || (str10 = ob2.b) == null) {
                                                str10 = str20;
                                            }
                                            boolean z19 = z15;
                                            j = (c0725Gy22.b + 500) / 1000;
                                            ConcurrentHashMap concurrentHashMap = NT1.a;
                                            c1764Qy24.Q = c2076Ty22;
                                            c1764Qy24.R = str20;
                                            c1764Qy24.S = str21;
                                            c1764Qy24.T = c0725Gy22;
                                            c1764Qy24.U = s;
                                            c1764Qy24.V = str4;
                                            c1764Qy24.W = str3;
                                            c1764Qy24.X = pb22;
                                            c1764Qy24.Y = enumC2072Tx2;
                                            c1764Qy24.Z = str10;
                                            c1764Qy24.c0 = z19;
                                            r3 = z18;
                                            c1764Qy24.e0 = r3;
                                            c1764Qy24.g0 = j;
                                            c1764Qy24.j0 = 4;
                                            f = NT1.f(c1764Qy24);
                                            EnumC2072Tx2 enumC2072Tx25 = enumC2072Tx2;
                                            enumC7579tT3 = enumC7579tT2;
                                            if (f != enumC7579tT3) {
                                                return enumC7579tT3;
                                            }
                                            enumC7579tT4 = enumC7579tT3;
                                            str11 = str10;
                                            obj = f;
                                            str12 = str4;
                                            z9 = z19;
                                            pb23 = pb22;
                                            enumC2072Tx22 = enumC2072Tx25;
                                            boolean booleanValue2 = ((Boolean) obj).booleanValue();
                                            C1779Rc1 c1779Rc12 = C1779Rc1.c0;
                                            ConcurrentHashMap concurrentHashMap2 = NT1.a;
                                            c1764Qy24.Q = c2076Ty22;
                                            c1764Qy24.R = str20;
                                            c1764Qy24.S = str21;
                                            c1764Qy24.T = c0725Gy22;
                                            c1764Qy24.U = s;
                                            c1764Qy24.V = str12;
                                            c1764Qy24.W = str3;
                                            c1764Qy24.X = pb23;
                                            c1764Qy24.Y = enumC2072Tx22;
                                            c1764Qy24.Z = str11;
                                            c1764Qy24.a0 = c1779Rc12;
                                            c1764Qy24.b0 = enumC2072Tx22;
                                            c1764Qy24.c0 = z9;
                                            c1764Qy24.e0 = r3;
                                            c1764Qy24.g0 = j;
                                            c1764Qy24.d0 = booleanValue2;
                                            c1764Qy24.j0 = 5;
                                            String str25 = str11;
                                            MT1 mt1 = (MT1) c1764Qy24.O.P(MT1.X);
                                            obj = Boolean.valueOf((mt1 == null ? mt1.t0() : 0) != 4);
                                            enumC7579tT5 = enumC7579tT4;
                                            if (obj != enumC7579tT5) {
                                                return enumC7579tT5;
                                            }
                                            c1764Qy25 = c1764Qy24;
                                            enumC7579tT6 = enumC7579tT5;
                                            j2 = j;
                                            enumC2072Tx23 = enumC2072Tx22;
                                            z10 = z9;
                                            i6 = r3;
                                            z11 = booleanValue2;
                                            str14 = str3;
                                            str15 = str25;
                                            c1779Rc1 = c1779Rc12;
                                            booleanValue = ((Boolean) obj).booleanValue();
                                            c1779Rc1.getClass();
                                            if (!booleanValue || enumC2072Tx23.P) {
                                                i7 = i6;
                                                z12 = true;
                                            } else {
                                                i7 = i6;
                                                z12 = false;
                                            }
                                            EnumC2072Tx2 enumC2072Tx26 = EnumC2072Tx2.NOT_SENT;
                                            boolean z20 = (enumC2072Tx23 == enumC2072Tx26 || z12 || z11) ? false : true;
                                            boolean z21 = (z20 || z10) ? false : true;
                                            z13 = !z20 && z10;
                                            if (z12) {
                                                z14 = z12;
                                                j3 = j2;
                                                enumC2072Tx24 = enumC2072Tx26;
                                                str16 = str15;
                                                pb24 = pb23;
                                                c2076Ty23 = c2076Ty22;
                                            } else {
                                                C4039fJ1 c4039fJ1 = AbstractC0621Fy2.a;
                                                long j5 = AbstractC0389Ds2.a.get();
                                                j3 = j2;
                                                long currentTimeMillis = System.currentTimeMillis();
                                                str16 = str15;
                                                boolean z22 = enumC2072Tx22.O;
                                                pb24 = pb23;
                                                synchronized (c4039fJ1.b) {
                                                    c2076Ty23 = c2076Ty22;
                                                    enumC2072Tx24 = enumC2072Tx26;
                                                    z14 = z12;
                                                    YK.x(c4039fJ1.b.entrySet(), new C1537Ou(currentTimeMillis, c4039fJ1, 9));
                                                    c4039fJ1.b.put(AbstractC1564Pa2.s0(str20).toString().toLowerCase(Locale.ROOT), new C1968Sx2(j5, currentTimeMillis, z22));
                                                }
                                            }
                                            if (!z13) {
                                                JT1.e(JT1.a, s, str12);
                                            } else if (z21) {
                                                AbstractC0205By2.c(s, str21, c0725Gy22);
                                            } else {
                                                AbstractC0205By2.d(s, str21);
                                                c0725Gy22.a.delete();
                                            }
                                            File file2 = W5.a;
                                            W5.c("VOICENOTE after send outcome=" + enumC2072Tx22.N + " remember=" + z14 + " keep=" + z21 + " restage=" + z13);
                                            if (enumC2072Tx22 != enumC2072Tx24 || enumC2072Tx22 == EnumC2072Tx2.SENT_UNSURE) {
                                                c2076Ty23.getClass();
                                                h = h(pb24);
                                            } else {
                                                h = "";
                                            }
                                            String c = DS2.c(enumC2072Tx22, str16, j3, h);
                                            if (i7 != 0) {
                                                c2076Ty23.getClass();
                                                if (AbstractC1564Pa2.x(h(pb24), "DHYAN", false) || AbstractC1564Pa2.x(h(pb24), "Retry", false)) {
                                                    c = AbstractC3830eU.j(c, " ", h(pb24));
                                                }
                                            }
                                            str17 = c;
                                            if (enumC2072Tx22.O || (str14 != null && AbstractC2396Xa2.u(str14, "com.whatsapp", false))) {
                                                pb25 = pb24;
                                                str18 = null;
                                                boolean z23 = pb25 instanceof NB2;
                                                str19 = (z23 || !((NB2) pb25).d) ? (z23 || !((NB2) pb25).b) ? str18 : "needs_input" : "ambiguous";
                                                s2 = AbstractC8195vw.s("success", "message", str17, enumC2072Tx22.O);
                                                if (str19 != null && !AbstractC2396Xa2.p(str19)) {
                                                    s2.put("_reason", str19);
                                                }
                                                return s2;
                                            }
                                            C1764Qy2 c1764Qy26 = c1764Qy25;
                                            c1764Qy26.Q = c2076Ty23;
                                            PB2 pb27 = pb24;
                                            c1764Qy26.R = pb27;
                                            c1764Qy26.S = enumC2072Tx22;
                                            c1764Qy26.T = str17;
                                            str18 = null;
                                            c1764Qy26.U = null;
                                            c1764Qy26.V = null;
                                            c1764Qy26.W = null;
                                            c1764Qy26.X = null;
                                            c1764Qy26.Y = null;
                                            c1764Qy26.Z = null;
                                            c1764Qy26.a0 = null;
                                            c1764Qy26.b0 = null;
                                            c1764Qy26.j0 = 6;
                                            Object d = AbstractC4040fJ2.d(1500L, c1764Qy26);
                                            EnumC7579tT enumC7579tT8 = enumC7579tT6;
                                            if (d == enumC7579tT8) {
                                                return enumC7579tT8;
                                            }
                                            pb26 = pb27;
                                            try {
                                                C3707e c3707e2 = C3707e.a;
                                                MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                                                mayaAccessibilityService = MayaAccessibilityService.U;
                                                if (mayaAccessibilityService != null) {
                                                    mayaAccessibilityService.performGlobalAction(2);
                                                }
                                            } catch (Throwable unused) {
                                            }
                                            pb25 = pb26;
                                            boolean z232 = pb25 instanceof NB2;
                                            if (z232) {
                                            }
                                            s2 = AbstractC8195vw.s("success", "message", str17, enumC2072Tx22.O);
                                            if (str19 != null) {
                                                s2.put("_reason", str19);
                                            }
                                            return s2;
                                        }
                                        enumC2072Tx2 = EnumC2072Tx2.SENT_VOICE_NOTE;
                                    }
                                    i4 = 2;
                                    File file3 = W5.a;
                                    if (c1760Qx2 != null) {
                                    }
                                    enumC7579tT2 = enumC7579tT;
                                    str9 = "none";
                                    if (c1760Qx2 == null) {
                                    }
                                    String str242 = enumC2072Tx2.N;
                                    boolean z182 = z7;
                                    StringBuilder sb2 = new StringBuilder("WA voice bubble kind=");
                                    sb2.append(str9);
                                    sb2.append(" dur_ok=");
                                    sb2.append(z17);
                                    sb2.append(" outcome=");
                                    AbstractC8195vw.y(sb2, str242);
                                    if (!(pb22 instanceof OB2)) {
                                    }
                                    if (ob2 != null) {
                                    }
                                    str10 = str20;
                                    boolean z192 = z15;
                                    j = (c0725Gy22.b + 500) / 1000;
                                    ConcurrentHashMap concurrentHashMap3 = NT1.a;
                                    c1764Qy24.Q = c2076Ty22;
                                    c1764Qy24.R = str20;
                                    c1764Qy24.S = str21;
                                    c1764Qy24.T = c0725Gy22;
                                    c1764Qy24.U = s;
                                    c1764Qy24.V = str4;
                                    c1764Qy24.W = str3;
                                    c1764Qy24.X = pb22;
                                    c1764Qy24.Y = enumC2072Tx2;
                                    c1764Qy24.Z = str10;
                                    c1764Qy24.c0 = z192;
                                    r3 = z182;
                                    c1764Qy24.e0 = r3;
                                    c1764Qy24.g0 = j;
                                    c1764Qy24.j0 = 4;
                                    f = NT1.f(c1764Qy24);
                                    EnumC2072Tx2 enumC2072Tx252 = enumC2072Tx2;
                                    enumC7579tT3 = enumC7579tT2;
                                    if (f != enumC7579tT3) {
                                    }
                                } else {
                                    c1764Qy24 = c1764Qy23;
                                    c0725Gy22 = c0725Gy23;
                                    pb22 = pb2;
                                    str4 = l;
                                    c2076Ty22 = c2076Ty2;
                                    i3 = i2;
                                    c1760Qx2 = null;
                                    z7 = z4;
                                    if (z7) {
                                    }
                                    if (i3 != 0) {
                                    }
                                    if (z8) {
                                    }
                                    if (!z8) {
                                    }
                                    i4 = 2;
                                    File file32 = W5.a;
                                    if (c1760Qx2 != null) {
                                    }
                                    enumC7579tT2 = enumC7579tT;
                                    str9 = "none";
                                    if (c1760Qx2 == null) {
                                    }
                                    String str2422 = enumC2072Tx2.N;
                                    boolean z1822 = z7;
                                    StringBuilder sb22 = new StringBuilder("WA voice bubble kind=");
                                    sb22.append(str9);
                                    sb22.append(" dur_ok=");
                                    sb22.append(z17);
                                    sb22.append(" outcome=");
                                    AbstractC8195vw.y(sb22, str2422);
                                    if (!(pb22 instanceof OB2)) {
                                    }
                                    if (ob2 != null) {
                                    }
                                    str10 = str20;
                                    boolean z1922 = z15;
                                    j = (c0725Gy22.b + 500) / 1000;
                                    ConcurrentHashMap concurrentHashMap32 = NT1.a;
                                    c1764Qy24.Q = c2076Ty22;
                                    c1764Qy24.R = str20;
                                    c1764Qy24.S = str21;
                                    c1764Qy24.T = c0725Gy22;
                                    c1764Qy24.U = s;
                                    c1764Qy24.V = str4;
                                    c1764Qy24.W = str3;
                                    c1764Qy24.X = pb22;
                                    c1764Qy24.Y = enumC2072Tx2;
                                    c1764Qy24.Z = str10;
                                    c1764Qy24.c0 = z1922;
                                    r3 = z1822;
                                    c1764Qy24.e0 = r3;
                                    c1764Qy24.g0 = j;
                                    c1764Qy24.j0 = 4;
                                    f = NT1.f(c1764Qy24);
                                    EnumC2072Tx2 enumC2072Tx2522 = enumC2072Tx2;
                                    enumC7579tT3 = enumC7579tT2;
                                    if (f != enumC7579tT3) {
                                    }
                                }
                            }
                        }
                        i2 = 0;
                        if (z4) {
                        }
                        break;
                    case 1:
                        LX2.c(obj);
                        return (JSONObject) obj;
                    case 2:
                        boolean z24 = c1764Qy22.c0;
                        String str26 = (String) c1764Qy22.X;
                        c9014zC2 = (C9014zC2) c1764Qy22.W;
                        String str27 = c1764Qy22.V;
                        String str28 = c1764Qy22.U;
                        C0725Gy2 c0725Gy24 = (C0725Gy2) c1764Qy22.T;
                        str21 = (String) c1764Qy22.S;
                        String str29 = (String) c1764Qy22.R;
                        C2076Ty2 c2076Ty24 = c1764Qy22.Q;
                        LX2.c(obj);
                        l = str27;
                        enumC7579tT = enumC7579tT7;
                        c1764Qy23 = c1764Qy22;
                        s = str28;
                        i = 1;
                        str3 = str26;
                        z15 = z24;
                        c2076Ty2 = c2076Ty24;
                        c0725Gy23 = c0725Gy24;
                        str20 = str29;
                        pb2 = (PB2) obj;
                        z4 = pb2 instanceof OB2;
                        if (pb2 instanceof NB2) {
                        }
                        i2 = 0;
                        if (z4) {
                        }
                        break;
                    case 3:
                        i3 = c1764Qy22.f0;
                        ?? r32 = c1764Qy22.e0;
                        z5 = c1764Qy22.c0;
                        pb2 = (PB2) c1764Qy22.X;
                        str3 = (String) c1764Qy22.W;
                        str8 = c1764Qy22.V;
                        str6 = c1764Qy22.U;
                        c0725Gy23 = (C0725Gy2) c1764Qy22.T;
                        str5 = (String) c1764Qy22.S;
                        str7 = (String) c1764Qy22.R;
                        c2076Ty22 = c1764Qy22.Q;
                        LX2.c(obj);
                        enumC7579tT = enumC7579tT7;
                        c1764Qy24 = c1764Qy22;
                        z6 = r32;
                        c1760Qx2 = (C1760Qx2) obj;
                        String str232 = str5;
                        z15 = z5;
                        c0725Gy22 = c0725Gy23;
                        pb22 = pb2;
                        str4 = str8;
                        str20 = str7;
                        s = str6;
                        str21 = str232;
                        z7 = z6;
                        if (z7) {
                        }
                        if (i3 != 0) {
                        }
                        if (z8) {
                        }
                        if (!z8) {
                        }
                        i4 = 2;
                        File file322 = W5.a;
                        if (c1760Qx2 != null) {
                        }
                        enumC7579tT2 = enumC7579tT;
                        str9 = "none";
                        if (c1760Qx2 == null) {
                        }
                        String str24222 = enumC2072Tx2.N;
                        boolean z18222 = z7;
                        StringBuilder sb222 = new StringBuilder("WA voice bubble kind=");
                        sb222.append(str9);
                        sb222.append(" dur_ok=");
                        sb222.append(z17);
                        sb222.append(" outcome=");
                        AbstractC8195vw.y(sb222, str24222);
                        if (!(pb22 instanceof OB2)) {
                        }
                        if (ob2 != null) {
                        }
                        str10 = str20;
                        boolean z19222 = z15;
                        j = (c0725Gy22.b + 500) / 1000;
                        ConcurrentHashMap concurrentHashMap322 = NT1.a;
                        c1764Qy24.Q = c2076Ty22;
                        c1764Qy24.R = str20;
                        c1764Qy24.S = str21;
                        c1764Qy24.T = c0725Gy22;
                        c1764Qy24.U = s;
                        c1764Qy24.V = str4;
                        c1764Qy24.W = str3;
                        c1764Qy24.X = pb22;
                        c1764Qy24.Y = enumC2072Tx2;
                        c1764Qy24.Z = str10;
                        c1764Qy24.c0 = z19222;
                        r3 = z18222;
                        c1764Qy24.e0 = r3;
                        c1764Qy24.g0 = j;
                        c1764Qy24.j0 = 4;
                        f = NT1.f(c1764Qy24);
                        EnumC2072Tx2 enumC2072Tx25222 = enumC2072Tx2;
                        enumC7579tT3 = enumC7579tT2;
                        if (f != enumC7579tT3) {
                        }
                        break;
                    case 4:
                        long j6 = c1764Qy22.g0;
                        int i10 = c1764Qy22.e0;
                        boolean z25 = c1764Qy22.c0;
                        String str30 = c1764Qy22.Z;
                        EnumC2072Tx2 enumC2072Tx27 = c1764Qy22.Y;
                        PB2 pb28 = (PB2) c1764Qy22.X;
                        String str31 = (String) c1764Qy22.W;
                        str12 = c1764Qy22.V;
                        s = c1764Qy22.U;
                        C0725Gy2 c0725Gy25 = (C0725Gy2) c1764Qy22.T;
                        String str32 = (String) c1764Qy22.S;
                        String str33 = (String) c1764Qy22.R;
                        C2076Ty2 c2076Ty25 = c1764Qy22.Q;
                        LX2.c(obj);
                        enumC7579tT4 = enumC7579tT7;
                        c1764Qy24 = c1764Qy22;
                        j = j6;
                        str20 = str33;
                        str11 = str30;
                        c2076Ty22 = c2076Ty25;
                        r3 = i10;
                        c0725Gy22 = c0725Gy25;
                        str21 = str32;
                        z9 = z25;
                        str3 = str31;
                        pb23 = pb28;
                        enumC2072Tx22 = enumC2072Tx27;
                        boolean booleanValue22 = ((Boolean) obj).booleanValue();
                        C1779Rc1 c1779Rc122 = C1779Rc1.c0;
                        ConcurrentHashMap concurrentHashMap22 = NT1.a;
                        c1764Qy24.Q = c2076Ty22;
                        c1764Qy24.R = str20;
                        c1764Qy24.S = str21;
                        c1764Qy24.T = c0725Gy22;
                        c1764Qy24.U = s;
                        c1764Qy24.V = str12;
                        c1764Qy24.W = str3;
                        c1764Qy24.X = pb23;
                        c1764Qy24.Y = enumC2072Tx22;
                        c1764Qy24.Z = str11;
                        c1764Qy24.a0 = c1779Rc122;
                        c1764Qy24.b0 = enumC2072Tx22;
                        c1764Qy24.c0 = z9;
                        c1764Qy24.e0 = r3;
                        c1764Qy24.g0 = j;
                        c1764Qy24.d0 = booleanValue22;
                        c1764Qy24.j0 = 5;
                        String str252 = str11;
                        MT1 mt12 = (MT1) c1764Qy24.O.P(MT1.X);
                        obj = Boolean.valueOf((mt12 == null ? mt12.t0() : 0) != 4);
                        enumC7579tT5 = enumC7579tT4;
                        if (obj != enumC7579tT5) {
                        }
                        break;
                    case 5:
                        boolean z26 = c1764Qy22.d0;
                        long j7 = c1764Qy22.g0;
                        int i11 = c1764Qy22.e0;
                        boolean z27 = c1764Qy22.c0;
                        EnumC2072Tx2 enumC2072Tx28 = c1764Qy22.b0;
                        C1779Rc1 c1779Rc13 = c1764Qy22.a0;
                        String str34 = c1764Qy22.Z;
                        EnumC2072Tx2 enumC2072Tx29 = c1764Qy22.Y;
                        PB2 pb29 = (PB2) c1764Qy22.X;
                        String str35 = (String) c1764Qy22.W;
                        String str36 = c1764Qy22.V;
                        String str37 = c1764Qy22.U;
                        C0725Gy2 c0725Gy26 = (C0725Gy2) c1764Qy22.T;
                        String str38 = (String) c1764Qy22.S;
                        String str39 = (String) c1764Qy22.R;
                        C2076Ty2 c2076Ty26 = c1764Qy22.Q;
                        LX2.c(obj);
                        enumC7579tT6 = enumC7579tT7;
                        c1779Rc1 = c1779Rc13;
                        pb23 = pb29;
                        c2076Ty22 = c2076Ty26;
                        z10 = z27;
                        j2 = j7;
                        str21 = str38;
                        str20 = str39;
                        i6 = i11;
                        c1764Qy25 = c1764Qy22;
                        enumC2072Tx23 = enumC2072Tx28;
                        enumC2072Tx22 = enumC2072Tx29;
                        z11 = z26;
                        s = str37;
                        str14 = str35;
                        c0725Gy22 = c0725Gy26;
                        str12 = str36;
                        str15 = str34;
                        booleanValue = ((Boolean) obj).booleanValue();
                        c1779Rc1.getClass();
                        if (booleanValue) {
                            break;
                        }
                        i7 = i6;
                        z12 = true;
                        EnumC2072Tx2 enumC2072Tx262 = EnumC2072Tx2.NOT_SENT;
                        if (enumC2072Tx23 == enumC2072Tx262) {
                        }
                        if (z20) {
                        }
                        if (z20) {
                        }
                        if (z12) {
                        }
                        if (!z13) {
                        }
                        File file22 = W5.a;
                        W5.c("VOICENOTE after send outcome=" + enumC2072Tx22.N + " remember=" + z14 + " keep=" + z21 + " restage=" + z13);
                        if (enumC2072Tx22 != enumC2072Tx24) {
                            break;
                        }
                        c2076Ty23.getClass();
                        h = h(pb24);
                        String c2 = DS2.c(enumC2072Tx22, str16, j3, h);
                        if (i7 != 0) {
                        }
                        str17 = c2;
                        if (enumC2072Tx22.O) {
                            break;
                        }
                        pb25 = pb24;
                        str18 = null;
                        boolean z2322 = pb25 instanceof NB2;
                        if (z2322) {
                        }
                        s2 = AbstractC8195vw.s("success", "message", str17, enumC2072Tx22.O);
                        if (str19 != null) {
                        }
                        return s2;
                    case 6:
                        str17 = (String) c1764Qy22.T;
                        EnumC2072Tx2 enumC2072Tx210 = (EnumC2072Tx2) c1764Qy22.S;
                        pb26 = (PB2) c1764Qy22.R;
                        LX2.c(obj);
                        enumC2072Tx22 = enumC2072Tx210;
                        str18 = null;
                        C3707e c3707e22 = C3707e.a;
                        MayaAccessibilityService mayaAccessibilityService42 = MayaAccessibilityService.U;
                        mayaAccessibilityService = MayaAccessibilityService.U;
                        if (mayaAccessibilityService != null) {
                        }
                        pb25 = pb26;
                        boolean z23222 = pb25 instanceof NB2;
                        if (z23222) {
                        }
                        s2 = AbstractC8195vw.s("success", "message", str17, enumC2072Tx22.O);
                        if (str19 != null) {
                        }
                        return s2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1764Qy2 = new C1764Qy2(this, cs);
        c1764Qy22 = c1764Qy2;
        Object obj2 = c1764Qy22.h0;
        EnumC7579tT enumC7579tT72 = EnumC7579tT.N;
        switch (c1764Qy22.j0) {
        }
    }
}
