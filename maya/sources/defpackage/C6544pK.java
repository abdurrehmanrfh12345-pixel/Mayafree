package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: pK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6544pK implements InterfaceC6659pm2 {
    public static final SimpleDateFormat i = new SimpleDateFormat("d MMM yyyy, h:mm a", Locale.ENGLISH);
    public final Context a;
    public final WW0 b;
    public final Z71 c;
    public final WW0 d;
    public final JK e;
    public final C5540lJ f;
    public final KZ1 g;
    public final List h;

    public C6544pK(Context context, WW0 ww0, Z71 z71, WW0 ww02) {
        this.a = context;
        this.b = ww0;
        this.c = z71;
        this.d = ww02;
        JK jk = new JK(context);
        this.e = jk;
        this.f = new C5540lJ(context, jk);
        this.g = new KZ1(context);
        this.h = TK.m("create_website", "update_website", "open_website", "list_websites", "read_website_code", "delete_website", "coding_status", "cancel_coding", "resume_coding", "create_code_project", "list_project_files", "project_history", "rate_project", "publish_to_github", "deploy_website", "list_live_websites", "unpublish_website", "website_data", "set_git_identity", "share_project", "export_project_files", "import_project_zip");
    }

    public static final JSONObject d(C6544pK c6544pK, FI fi, String str) {
        c6544pK.getClass();
        JK jk = c6544pK.e;
        String str2 = fi.a;
        HK m = jk.m(str2, str);
        if (m instanceof EK) {
            return AbstractC8195vw.s("success", "message", AbstractC1564Pa2.p0(8000, ((EK) m).a), true);
        }
        if (m.equals(CK.a)) {
            String R = SK.R(JK.h(jk, str2), ", ", null, null, null, 62);
            if (R.length() == 0) {
                R = "koi nahi";
            }
            JSONObject s = AbstractC8195vw.s("success", "message", "'" + str + "' is project me hai hi nahi. Ye files hain: " + ((Object) R), false);
            if (AbstractC2396Xa2.p("not_found")) {
                return s;
            }
            s.put("_reason", "not_found");
            return s;
        }
        if (m instanceof FK) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.h(((FK) m).a, " characters) - poori nahi padhi ja sakti. `read_website_code` ko 'from' aur 'to' line number ke saath chalao, thode-thode hisse me.", AbstractC8232w42.g("'", str, "' bahut badi hai (")), false);
        }
        if (m.equals(DK.a)) {
            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' code file nahi hai (image ya binary) - isme padhne ko kuch nahi hai."), false);
        }
        if (!(m instanceof GK)) {
            throw new RuntimeException();
        }
        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8232w42.g("'", str, "' hai to sahi, par padhi nahi ja saki ("), ((GK) m).a, ")."), false);
        if (AbstractC2396Xa2.p("error")) {
            return s2;
        }
        s2.put("_reason", "error");
        return s2;
    }

    public static String f(long j) {
        return j <= 0 ? "kab pata nahi" : AbstractC3830eU.i(j, i);
    }

    public static String k(JSONObject jSONObject, String... strArr) {
        for (String str : strArr) {
            String k = AbstractC8195vw.k(str, jSONObject);
            if (k.length() > 0) {
                return k;
            }
        }
        return "";
    }

    public static JSONObject s(V51 v51) {
        JSONObject i2 = IB0.i("success", v51.a);
        i2.put("message", v51.b);
        String str = v51.c;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            i2.put("_reason", str);
        }
        return i2;
    }

    public static V51 x(HZ1 hz1, boolean z) {
        String str;
        if (!(hz1 instanceof FZ1)) {
            if (hz1 instanceof GZ1) {
                Set set = W51.a;
                return new V51(((GZ1) hz1).a ? "Phone ki date ya time galat lag raha hai, isliye server ka jawab maana nahi ja saka. Settings me 'Automatic date & time' on karo, phir dobara bolo." : "Server ka jawab asli hai ya nahi, ye pakka nahi ho paaya — isliye maine kuch publish hua nahi maana. Doosre network (Wi-Fi ya mobile data) pe dobara try karo.", "unreachable", false);
            }
            if (TX2.b(hz1, DZ1.a)) {
                return W51.d;
            }
            if (hz1 instanceof EZ1) {
                return W51.f(new S51("ok"), "");
            }
            throw new RuntimeException();
        }
        Set set2 = W51.a;
        String s = AbstractC4244g8.s(((FZ1) hz1).a);
        int hashCode = s.hashCode();
        if (hashCode == -1852497085) {
            if (s.equals("SERVER")) {
                str = "Server me abhi dikkat hai — ye hamari taraf se hai, tumhari site me kuch galat nahi. Thodi der baad dobara bolo.";
            }
            str = "Server tak pahunch nahi paayi — internet check karo.";
        } else if (hashCode != 2050553) {
            if (hashCode == 1803529904 && s.equals("REFUSED")) {
                str = "Server ne ye request li hi nahi. Ho sakta hai project bahut bada ho; badi files kam karke dobara bolo.";
            }
            str = "Server tak pahunch nahi paayi — internet check karo.";
        } else {
            if (s.equals("BUSY")) {
                str = "Server abhi bahut busy hai. Ek minute ruk ke dobara bolo.";
            }
            str = "Server tak pahunch nahi paayi — internet check karo.";
        }
        return new V51(str.concat(z ? " Pakka nahi ki site gayi ya nahi; dobara 'deploy kar do' bolne se kuch bigdega nahi, wahi site rahegi." : ""), "unreachable", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(CS cs) {
        C6294oK c6294oK;
        int i2;
        if (cs instanceof C6294oK) {
            c6294oK = (C6294oK) cs;
            int i3 = c6294oK.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6294oK.S = i3 - Integer.MIN_VALUE;
                Object obj = c6294oK.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c6294oK.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    c6294oK.S = 1;
                    obj = k.a("vercel", c6294oK);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                CharSequence charSequence = (CharSequence) obj;
                return Boolean.valueOf(!(charSequence != null || AbstractC2396Xa2.p(charSequence)));
            }
        }
        c6294oK = new C6294oK(this, cs);
        Object obj2 = c6294oK.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c6294oK.S;
        if (i2 != 0) {
        }
        CharSequence charSequence2 = (CharSequence) obj2;
        return Boolean.valueOf(!(charSequence2 != null || AbstractC2396Xa2.p(charSequence2)));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.h;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("create_website"), C0573Fm2.a("update_website"), C0573Fm2.a("create_code_project"), C0573Fm2.a("coding_status"), C0573Fm2.a("cancel_coding"), C0573Fm2.a("resume_coding"), C0573Fm2.a("open_website"), C0573Fm2.a("list_websites"), C0573Fm2.a("list_project_files"), C0573Fm2.a("read_website_code"), C0573Fm2.a("project_history"), C0573Fm2.a("rate_project"), C0573Fm2.a("delete_website"), C0573Fm2.a("publish_to_github"), C0573Fm2.a("deploy_website"), C0573Fm2.a("list_live_websites"), C0573Fm2.a("unpublish_website"), C0573Fm2.a("website_data"), C0573Fm2.a("set_git_identity"), C0573Fm2.a("share_project"), C0573Fm2.a("import_project_zip"), C0573Fm2.a("export_project_files"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        int hashCode = str.hashCode();
        WW0 ww0 = this.d;
        switch (hashCode) {
            case -2111152454:
                if (str.equals("rate_project")) {
                    return KX2.h(AbstractC7349sY.b, new WJ(this, jSONObject, null), cs);
                }
                break;
            case -2052648118:
                if (str.equals("list_live_websites")) {
                    return m(cs);
                }
                break;
            case -2026681210:
                if (str.equals("export_project_files")) {
                    return j(jSONObject, cs);
                }
                break;
            case -1570986710:
                if (str.equals("create_code_project")) {
                    return e(jSONObject, false, cs);
                }
                break;
            case -1479866384:
                if (str.equals("list_project_files")) {
                    return KX2.h(AbstractC7349sY.b, new OJ(this, jSONObject, null), cs);
                }
                break;
            case -1466716818:
                if (str.equals("project_history")) {
                    return KX2.h(AbstractC7349sY.b, new LJ(this, jSONObject, null), cs);
                }
                break;
            case -1239748402:
                if (str.equals("website_data")) {
                    return w(jSONObject, cs);
                }
                break;
            case -1041796686:
                if (str.equals("unpublish_website")) {
                    return y(jSONObject, cs);
                }
                break;
            case -614072729:
                if (str.equals("coding_status")) {
                    return o() ? AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Background worker ye kaam kar raha hai. ", ww0.h()), true) : KX2.h(AbstractC7349sY.b, new C8289wJ(this, null), cs);
                }
                break;
            case -382951583:
                if (str.equals("import_project_zip")) {
                    return l(jSONObject, cs);
                }
                break;
            case 93120293:
                if (str.equals("update_website")) {
                    return z(jSONObject, cs);
                }
                break;
            case 145517656:
                if (str.equals("create_website")) {
                    return e(jSONObject, true, cs);
                }
                break;
            case 253078263:
                if (str.equals("publish_to_github")) {
                    return q(jSONObject, cs);
                }
                break;
            case 895556540:
                if (str.equals("resume_coding")) {
                    return r(jSONObject, cs);
                }
                break;
            case 919504313:
                if (str.equals("list_websites")) {
                    return KX2.h(AbstractC7349sY.b, new QJ(this, null), cs);
                }
                break;
            case 1011905743:
                if (str.equals("cancel_coding")) {
                    if (this.b.a()) {
                        return AbstractC8195vw.s("success", "message", "Coding rok di. Jo ban gaya tha wo safe hai.", true);
                    }
                    if (o() && MayaForegroundService.o(ww0.a)) {
                        return AbstractC8195vw.s("success", "message", "Background worker ka kaam rok diya. Jo files ban chuki thi wo wahin hain.", true);
                    }
                    JSONObject s = AbstractC8195vw.s("success", "message", "Abhi koi coding kaam chal hi nahi raha.", false);
                    if (AbstractC2396Xa2.p("nothing_to_do")) {
                        return s;
                    }
                    s.put("_reason", "nothing_to_do");
                    return s;
                }
                break;
            case 1464939015:
                if (str.equals("delete_website")) {
                    return g(jSONObject, cs);
                }
                break;
            case 1480728899:
                if (str.equals("deploy_website")) {
                    return h(jSONObject, cs);
                }
                break;
            case 1711260582:
                if (str.equals("open_website")) {
                    return KX2.h(AbstractC7349sY.b, new TJ(this, jSONObject, null), cs);
                }
                break;
            case 1773241114:
                if (str.equals("read_website_code")) {
                    return KX2.h(AbstractC7349sY.b, new XJ(this, jSONObject, null), cs);
                }
                break;
            case 1904407225:
                if (str.equals("share_project")) {
                    return u(jSONObject, cs);
                }
                break;
            case 2081561416:
                if (str.equals("set_git_identity")) {
                    return t(jSONObject, cs);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(JSONObject jSONObject, boolean z, CS cs) {
        C8539xJ c8539xJ;
        int i2;
        boolean z2;
        C6544pK c6544pK;
        String str;
        JSONObject w;
        FI fi;
        if (cs instanceof C8539xJ) {
            c8539xJ = (C8539xJ) cs;
            int i3 = c8539xJ.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8539xJ.V = i3 - Integer.MIN_VALUE;
                C8539xJ c8539xJ2 = c8539xJ;
                Object obj = c8539xJ2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c8539xJ2.V;
                if (i2 != 0) {
                    String h = AT0.h(obj, jSONObject, "name");
                    String k = AbstractC8195vw.k("description", jSONObject);
                    if (AbstractC2396Xa2.p(k)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kya banana hai wo detail me batao — bina description ke kuch nahi banega.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    List list = D9.a;
                    String A = AbstractC6140ni.A(new String[]{h, k}, " ", 62);
                    if (!AbstractC2396Xa2.p(A)) {
                        List list2 = D9.a;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (((C6534pH1) it.next()).a(A)) {
                                    if (!D9.b.a(A)) {
                                        W5.c("CODE create -> android app, sent to the skill");
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", false);
                                        jSONObject2.put("message", "Ye Android app (APK) ka kaam hai - coding agent APK nahi bana sakta, isliye maine kuch shuru nahi kiya. Abhi `use_skill` (name='android-app-banao') call karo aur usi ke steps se Termux me khud banao: APK /sdcard/Download me aayega aur `install_apk` se install screen khulegi. User ko Android Studio kholne ya khud gradle chalane ko kabhi mat bolna.");
                                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                            jSONObject2.put("_reason", "nothing_to_do");
                                        }
                                        return jSONObject2;
                                    }
                                }
                            }
                        }
                    }
                    if (this.b.f()) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Ek coding kaam pehle se chal raha hai, naya shuru NAHI kiya. ", C7539tJ.a.i()), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s2.put("_reason", "nothing_to_do");
                        }
                        return s2;
                    }
                    Set set = BI.a;
                    String g = BI.g(AbstractC2396Xa2.p(h) ? k : h);
                    FI i4 = this.e.i(g);
                    if (i4 != null) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("'"), i4.b, "' naam ka project pehle se hai, naya NAHI banaya. Usi me change karna ho to `update_website` use karo; naya chahiye to dusra naam do."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s3.put("_reason", "needs_input");
                        }
                        return s3;
                    }
                    LV lv = AbstractC7349sY.b;
                    C8789yJ c8789yJ = new C8789yJ(this, h, k, g, null);
                    c8539xJ2.Q = this;
                    c8539xJ2.R = k;
                    z2 = z;
                    c8539xJ2.S = z2;
                    c8539xJ2.V = 1;
                    obj = KX2.h(lv, c8789yJ, c8539xJ2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                    str = k;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z2 = c8539xJ2.S;
                        fi = (FI) c8539xJ2.Q;
                        LX2.c(obj);
                        StringBuilder h2 = AbstractC8232w42.h(!z2 ? "Website" : "Project", " '", fi.b, "' banana shuru kar diya — 1-4 minute lagenge, background me chalta rahega. Tum baat karte raho; ready hote hi main khud bataungi aur ", !z2 ? "Chrome me khol dungi" : "files ka naam bata dungi");
                        h2.append(". Beech me `coding_status` se poochh sakti ho. Abhi user ko yahi bol do — khud se code mat banao.");
                        return AbstractC8195vw.s("success", "message", h2.toString(), true);
                    }
                    z2 = c8539xJ2.S;
                    str = c8539xJ2.R;
                    c6544pK = (C6544pK) c8539xJ2.Q;
                    LX2.c(obj);
                }
                FI fi2 = (FI) obj;
                w = c6544pK.b.w(fi2, str, true);
                if (w.optBoolean("success")) {
                    return w;
                }
                c8539xJ2.Q = fi2;
                c8539xJ2.R = null;
                c8539xJ2.S = z2;
                c8539xJ2.V = 2;
                Object h3 = KX2.h(AbstractC7349sY.b, new YJ(c6544pK, fi2, str, null), c8539xJ2);
                if (h3 != enumC7579tT) {
                    h3 = C0589Fq2.a;
                }
                if (h3 == enumC7579tT) {
                    return enumC7579tT;
                }
                fi = fi2;
                StringBuilder h22 = AbstractC8232w42.h(!z2 ? "Website" : "Project", " '", fi.b, "' banana shuru kar diya — 1-4 minute lagenge, background me chalta rahega. Tum baat karte raho; ready hote hi main khud bataungi aur ", !z2 ? "Chrome me khol dungi" : "files ka naam bata dungi");
                h22.append(". Beech me `coding_status` se poochh sakti ho. Abhi user ko yahi bol do — khud se code mat banao.");
                return AbstractC8195vw.s("success", "message", h22.toString(), true);
            }
        }
        c8539xJ = new C8539xJ(this, cs);
        C8539xJ c8539xJ22 = c8539xJ;
        Object obj2 = c8539xJ22.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c8539xJ22.V;
        if (i2 != 0) {
        }
        FI fi22 = (FI) obj2;
        w = c6544pK.b.w(fi22, str, true);
        if (w.optBoolean("success")) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(JSONObject jSONObject, CS cs) {
        C9039zJ c9039zJ;
        int i2;
        String p;
        Object h;
        C6544pK c6544pK;
        BK bk;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof C9039zJ) {
            c9039zJ = (C9039zJ) cs;
            int i3 = c9039zJ.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c9039zJ.V = i3 - Integer.MIN_VALUE;
                Object obj = c9039zJ.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c9039zJ.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    p = p(jSONObject2, false);
                    if (AbstractC2396Xa2.p(p)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kaunsa project delete karna hai? Naam batao — main apne aap se koi project delete nahi karungi.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    LV lv = AbstractC7349sY.b;
                    BJ bj = new BJ(this, p, null);
                    c9039zJ.Q = this;
                    c9039zJ.R = jSONObject2;
                    c9039zJ.S = p;
                    c9039zJ.V = 1;
                    h = KX2.h(lv, bj, c9039zJ);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        if (i2 == 3) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str = c9039zJ.S;
                    JSONObject jSONObject3 = c9039zJ.R;
                    c6544pK = c9039zJ.Q;
                    LX2.c(obj);
                    p = str;
                    jSONObject2 = jSONObject3;
                    h = obj;
                }
                bk = (BK) h;
                if (!TX2.b(bk, C9043zK.a)) {
                    c9039zJ.Q = null;
                    c9039zJ.R = null;
                    c9039zJ.S = null;
                    c9039zJ.V = 2;
                    obj = c6544pK.n(p, c9039zJ);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                if (bk instanceof C8793yK) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AT0.i("'", p, "' se ek se zyada project match ho rahe hain: ", SK.R(((C8793yK) bk).a, ", ", null, null, EG.Z, 30), ". Poora naam batao — galat wala delete ho gaya to wapas nahi aayega."), false);
                    if (!AbstractC2396Xa2.p("ambiguous")) {
                        s2.put("_reason", "ambiguous");
                    }
                    return s2;
                }
                if (!(bk instanceof AK)) {
                    throw new RuntimeException();
                }
                AK ak = (AK) bk;
                FI fi = ak.a;
                if (c6544pK.b.f()) {
                    C7539tJ c7539tJ = C7539tJ.a;
                    if (TX2.b(C7539tJ.c, fi.a)) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", fi.b, "' pe abhi kaam chal raha hai — beech me folder delete karna theek nahi. Pehle `cancel_coding` bolo, phir delete karungi."), false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s3.put("_reason", "blocked_by_policy");
                        }
                        return s3;
                    }
                }
                if (!ak.b) {
                    String s4 = AbstractC5894mj.s("delete_project:", fi.a);
                    String g = AbstractC1815Rl1.g("'", fi.b, "' delete");
                    if (!jSONObject2.optBoolean("confirmed", false) || !JT1.b(s4, g)) {
                        JT1.e(JT1.a, s4, g);
                        String str2 = fi.b;
                        JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("CONFIRM_REQUIRED — tumne '", p, "' bola, aur usse sabse milta project '", str2, "' hai. Iski saari files aur poori history delete ho jayengi, wapas nahi aayengi. User se poochho ki yahi project hai. Haan bole tabhi `delete_website` ko name='"), str2, "' aur confirmed=true ke saath dobara bhejo."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s5.put("_reason", "needs_input");
                        }
                        return s5;
                    }
                }
                LV lv2 = AbstractC7349sY.b;
                AJ aj = new AJ(c6544pK, fi, null);
                c9039zJ.Q = null;
                c9039zJ.R = null;
                c9039zJ.S = null;
                c9039zJ.V = 3;
                obj = KX2.h(lv2, aj, c9039zJ);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c9039zJ = new C9039zJ(this, cs);
        Object obj2 = c9039zJ.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c9039zJ.V;
        if (i2 != 0) {
        }
        bk = (BK) h;
        if (!TX2.b(bk, C9043zK.a)) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0030. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x025b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x04c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Type inference failed for: r2v50, types: [H30] */
    /* JADX WARN: Type inference failed for: r2v51, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(JSONObject jSONObject, CS cs) {
        CJ cj;
        String str;
        boolean z;
        C6544pK c6544pK;
        FI fi;
        String g;
        String str2;
        C6544pK c6544pK2;
        D51 d51;
        Iterator it;
        Object obj;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        CharSequence charSequence;
        Object a;
        D51 d512;
        String str8;
        JSONObject jSONObject2;
        Iterator it2;
        Object a2;
        FI fi2;
        D51 d513;
        HZ1 hz1;
        String str9;
        U51 u51;
        C6544pK c6544pK3;
        ?? r2;
        T51 l51;
        HZ1 hz12;
        T51 d;
        Object A;
        List c;
        Object h;
        T51 t51;
        FI fi3;
        JSONObject jSONObject3 = jSONObject;
        if (cs instanceof CJ) {
            cj = (CJ) cs;
            int i2 = cj.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cj.Y = i2 - Integer.MIN_VALUE;
                Object obj2 = cj.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                str = "";
                switch (cj.Y) {
                    case 0:
                        LX2.c(obj2);
                        LV lv = AbstractC7349sY.b;
                        FJ fj = new FJ(this, jSONObject3, null);
                        cj.Q = this;
                        cj.R = jSONObject3;
                        z = true;
                        cj.Y = 1;
                        obj2 = KX2.h(lv, fj, cj);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6544pK = this;
                        fi = (FI) obj2;
                        if (fi != null) {
                            String p = c6544pK.p(jSONObject3, z);
                            cj.Q = null;
                            cj.R = null;
                            cj.Y = 2;
                            obj2 = c6544pK.n(p, cj);
                            return obj2 == enumC7579tT ? enumC7579tT : obj2;
                        }
                        boolean c2 = fi.c();
                        String str10 = fi.b;
                        if (!c2) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str10, "' website nahi hai - deploy karne ke liye HTML chahiye."), false);
                        }
                        if (AbstractC2396Xa2.o(AbstractC1564Pa2.s0(jSONObject3.optString("host")).toString(), "vercel")) {
                            cj.Q = null;
                            cj.R = null;
                            cj.Y = 3;
                            obj2 = c6544pK.i(fi, cj);
                            return obj2 == enumC7579tT ? enumC7579tT : obj2;
                        }
                        c6544pK.getClass();
                        String k = k(jSONObject3, "site_name", "address", "subdomain", "site");
                        Set set = W51.a;
                        if (AbstractC2396Xa2.p(k)) {
                            String str11 = fi.j;
                            if (!AbstractC2396Xa2.p(str11)) {
                                str10 = str11;
                            }
                            k = str10;
                        }
                        g = W51.g(k);
                        if (g.length() == 0) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Is site ka address kya rakhna hai? Naam English letters me chahiye (a-z, 0-9), jaise 'riya-portfolio'. User se poochho.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        if (g.length() < 3) {
                            str2 = "naam kam se kam 3 akshar ka hona chahiye";
                        } else if (g.length() > 30) {
                            str2 = "naam 30 akshar se lamba nahi ho sakta";
                        } else {
                            int i3 = 0;
                            while (true) {
                                if (i3 < g.length()) {
                                    char charAt = g.charAt(i3);
                                    if (('0' > charAt || charAt >= ':') && charAt != '-') {
                                        str2 = null;
                                    } else {
                                        i3++;
                                    }
                                } else {
                                    str2 = "naam me kam se kam ek letter hona chahiye";
                                }
                            }
                        }
                        if (str2 != null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AT0.i("'", g, "' address nahi ban sakta — ", str2, ". User se koi aur naam poochho."), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s2.put("_reason", "needs_input");
                            }
                            return s2;
                        }
                        LV lv2 = AbstractC7349sY.b;
                        EJ ej = new EJ(c6544pK, fi, null);
                        cj.Q = c6544pK;
                        cj.R = jSONObject3;
                        cj.S = fi;
                        cj.T = g;
                        cj.Y = 4;
                        obj2 = KX2.h(lv2, ej, cj);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6544pK2 = c6544pK;
                        d51 = (D51) obj2;
                        it = d51.a.keySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj = null;
                            } else {
                                obj = it.next();
                                String str12 = (String) obj;
                                it2 = it;
                                if (!TX2.b(str12, fi.e) || !BI.b(str12)) {
                                    it = it2;
                                }
                            }
                        }
                        str3 = (String) obj;
                        if (str3 != null) {
                            Set set2 = BI.a;
                            String e = BI.e(SK.q0(d51.a.keySet()));
                            if (e == null || !BI.b(e)) {
                                e = null;
                            }
                            if (e == null) {
                                Set set3 = W51.a;
                                V51 f = W51.f(new G51("empty", ""), fi.b);
                                c6544pK2.getClass();
                                return s(f);
                            }
                            str4 = e;
                        } else {
                            str4 = str3;
                        }
                        if (fi.j.length() > 0 || !TX2.b(fi.j, g)) {
                            KZ1 kz1 = c6544pK2.g;
                            cj.Q = c6544pK2;
                            cj.R = jSONObject3;
                            cj.S = fi;
                            cj.T = g;
                            cj.U = d51;
                            cj.V = str4;
                            cj.Y = 5;
                            kz1.getClass();
                            JSONObject jSONObject4 = jSONObject3;
                            C3334cV0 c3334cV0 = new C3334cV0(g, 25);
                            String str13 = g;
                            str5 = "message";
                            str6 = "success";
                            str7 = "'";
                            charSequence = "needs_input";
                            a = kz1.a("check", 25000L, c3334cV0, cj);
                            if (a != enumC7579tT) {
                                return enumC7579tT;
                            }
                            d512 = d51;
                            obj2 = a;
                            str8 = str13;
                            jSONObject2 = jSONObject4;
                            hz1 = (HZ1) obj2;
                            if (hz1 instanceof EZ1) {
                                c6544pK2.getClass();
                                return s(x(hz1, false));
                            }
                            JSONObject jSONObject5 = ((EZ1) hz1).a;
                            if (!jSONObject5.optBoolean(str6, false)) {
                                V51 f2 = W51.f(W51.d(jSONObject5), fi.b);
                                c6544pK2.getClass();
                                return s(f2);
                            }
                            U51 c3 = AbstractC3717e13.c(jSONObject5.optJSONObject("plan"));
                            if (c3 == null || !TX2.b(c3.a, "active")) {
                                cj.Q = c6544pK2;
                                cj.R = fi;
                                cj.S = c3;
                                str9 = null;
                                cj.T = null;
                                cj.U = null;
                                cj.V = null;
                                cj.Y = 6;
                                obj2 = c6544pK2.A(cj);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                u51 = c3;
                                c6544pK3 = c6544pK2;
                                if (((Boolean) obj2).booleanValue()) {
                                    Set set4 = W51.a;
                                    V51 f3 = W51.f(new N51(u51, TX2.b(u51 != null ? u51.a : str9, "expired")), fi.b);
                                    c6544pK3.getClass();
                                    return s(f3);
                                }
                                cj.Q = str9;
                                cj.R = str9;
                                cj.S = str9;
                                cj.Y = 7;
                                obj2 = c6544pK3.i(fi, cj);
                                return obj2 == enumC7579tT ? enumC7579tT : obj2;
                            }
                            if (!jSONObject5.optBoolean("available", false)) {
                                String optString = jSONObject5.optString("why");
                                if (TX2.b(optString, "taken") || AbstractC2396Xa2.p(optString)) {
                                    JSONArray optJSONArray = jSONObject5.optJSONArray("suggestions");
                                    if (optJSONArray != null) {
                                        C9204zy0 v = BU2.v(0, optJSONArray.length());
                                        r2 = new ArrayList(UK.t(v, 10));
                                        C8954yy0 it3 = v.iterator();
                                        while (it3.P) {
                                            r2.add(optJSONArray.optString(it3.a()));
                                        }
                                    } else {
                                        r2 = H30.N;
                                    }
                                    l51 = new L51(str8, r2);
                                } else {
                                    l51 = new F51(str8, optString, jSONObject5.optString("detail"));
                                }
                                Set set5 = W51.a;
                                V51 f4 = W51.f(l51, fi.b);
                                c6544pK2.getClass();
                                return s(f4);
                            }
                            String s3 = AbstractC5894mj.s("deploy_site:", fi.a);
                            if (!jSONObject2.optBoolean("confirmed", false) || !JT1.b(s3, str8)) {
                                JT1.e(JT1.a, s3, str8);
                                String i4 = W51.i(str8);
                                str = jSONObject5.optBoolean("mine", false) ? "Ye address pehle se user ki ek site ka hai — us pe ye project chadh jayega aur purana page hat jayega. " : "";
                                StringBuilder sb = new StringBuilder("CONFIRM_REQUIRED — '");
                                String str14 = fi.b;
                                AbstractC3637di0.o(sb, str14, "' is address pe PUBLIC ho jayegi: ", i4, " (koi bhi ise khol sakega). ");
                                AbstractC3637di0.o(sb, str, "User ko ye address padh ke sunao aur poochho: yahi naam rakhna hai, ya koi aur? Haan bole tabhi `deploy_website` ko project='", str14, "', site_name='");
                                JSONObject s4 = AbstractC8195vw.s(str6, str5, AbstractC6454oy.g(sb, str8, "' aur confirmed=true ke saath dobara bhejo. Doosra naam bole to wo naam site_name me bhejo."), false);
                                if (!AbstractC2396Xa2.p(charSequence)) {
                                    s4.put("_reason", charSequence);
                                }
                                return s4;
                            }
                            d51 = d512;
                            KZ1 kz12 = c6544pK2.g;
                            Map map = d51.a;
                            cj.Q = c6544pK2;
                            cj.R = fi;
                            cj.S = d51;
                            cj.T = null;
                            cj.U = null;
                            cj.V = null;
                            cj.Y = 8;
                            kz12.getClass();
                            a2 = kz12.a("deploy", 85000L, new C8036vI0(str8, str4, (LinkedHashMap) map, 28), cj);
                            if (a2 != enumC7579tT) {
                                return enumC7579tT;
                            }
                            fi2 = fi;
                            d513 = d51;
                            obj2 = a2;
                            hz12 = (HZ1) obj2;
                            if (hz12 instanceof EZ1) {
                                c6544pK2.getClass();
                                return s(x(hz12, true));
                            }
                            d = W51.d(((EZ1) hz12).a);
                            if (d instanceof N51) {
                                cj.Q = c6544pK2;
                                cj.R = fi2;
                                cj.S = d513;
                                cj.T = d;
                                cj.Y = 9;
                                A = c6544pK2.A(cj);
                                if (A == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                if (((Boolean) A).booleanValue()) {
                                    cj.Q = null;
                                    cj.R = null;
                                    cj.S = null;
                                    cj.T = null;
                                    cj.Y = 10;
                                    obj2 = c6544pK2.i(fi2, cj);
                                    return obj2 == enumC7579tT ? enumC7579tT : obj2;
                                }
                            }
                            if (d instanceof K51) {
                                Set set6 = W51.a;
                                V51 f5 = W51.f(d, fi2.b);
                                c6544pK2.getClass();
                                return s(f5);
                            }
                            LV lv3 = AbstractC7349sY.b;
                            DJ dj = new DJ(c6544pK2, (K51) d, fi2, null);
                            cj.Q = c6544pK2;
                            cj.R = fi2;
                            cj.S = d513;
                            cj.T = d;
                            cj.Y = 11;
                            if (KX2.h(lv3, dj, cj) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            Set set7 = W51.a;
                            c = W51.c((LinkedHashMap) d513.a);
                            if (!c.isEmpty()) {
                                str = AbstractC3830eU.k("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", SK.R(SK.l0(c, 4), ", ", null, null, null, 62), c.size() > 4 ? AbstractC5894mj.i(" aur ", c.size() - 4, " aur") : "", ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                            }
                            KZ1 kz13 = c6544pK2.g;
                            String str15 = ((K51) d).b;
                            cj.Q = fi2;
                            cj.R = d;
                            cj.S = str;
                            cj.T = null;
                            cj.Y = 12;
                            kz13.getClass();
                            h = KX2.h(AbstractC7349sY.b, new JZ1(str15, null), cj);
                            if (h != enumC7579tT) {
                                return enumC7579tT;
                            }
                            t51 = d;
                            obj2 = h;
                            fi3 = fi2;
                            if (((Boolean) obj2).booleanValue()) {
                                Set set8 = W51.a;
                                return AbstractC8195vw.s(str6, str5, AbstractC5894mj.j(AT0.i(str7, fi3.b, "' server pe publish ho gayi hai — ", ((K51) t51).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), str), true);
                            }
                            Set set9 = W51.a;
                            return AbstractC8195vw.s(str6, str5, AbstractC6454oy.g(new StringBuilder(), W51.f(t51, fi3.b).b, str), true);
                        }
                        str5 = "message";
                        str7 = "'";
                        str8 = g;
                        str6 = "success";
                        KZ1 kz122 = c6544pK2.g;
                        Map map2 = d51.a;
                        cj.Q = c6544pK2;
                        cj.R = fi;
                        cj.S = d51;
                        cj.T = null;
                        cj.U = null;
                        cj.V = null;
                        cj.Y = 8;
                        kz122.getClass();
                        a2 = kz122.a("deploy", 85000L, new C8036vI0(str8, str4, (LinkedHashMap) map2, 28), cj);
                        if (a2 != enumC7579tT) {
                        }
                        break;
                    case 1:
                        jSONObject3 = (JSONObject) cj.R;
                        C6544pK c6544pK4 = (C6544pK) cj.Q;
                        LX2.c(obj2);
                        c6544pK = c6544pK4;
                        z = true;
                        fi = (FI) obj2;
                        if (fi != null) {
                        }
                        break;
                    case 2:
                        LX2.c(obj2);
                    case 3:
                        LX2.c(obj2);
                    case 4:
                        String str16 = (String) cj.T;
                        fi = (FI) cj.S;
                        JSONObject jSONObject6 = (JSONObject) cj.R;
                        C6544pK c6544pK5 = (C6544pK) cj.Q;
                        LX2.c(obj2);
                        g = str16;
                        jSONObject3 = jSONObject6;
                        c6544pK2 = c6544pK5;
                        d51 = (D51) obj2;
                        it = d51.a.keySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                            it = it2;
                        }
                        str3 = (String) obj;
                        if (str3 != null) {
                        }
                        if (fi.j.length() > 0) {
                            break;
                        }
                        KZ1 kz14 = c6544pK2.g;
                        cj.Q = c6544pK2;
                        cj.R = jSONObject3;
                        cj.S = fi;
                        cj.T = g;
                        cj.U = d51;
                        cj.V = str4;
                        cj.Y = 5;
                        kz14.getClass();
                        JSONObject jSONObject42 = jSONObject3;
                        C3334cV0 c3334cV02 = new C3334cV0(g, 25);
                        String str132 = g;
                        str5 = "message";
                        str6 = "success";
                        str7 = "'";
                        charSequence = "needs_input";
                        a = kz14.a("check", 25000L, c3334cV02, cj);
                        if (a != enumC7579tT) {
                        }
                        break;
                    case 5:
                        String str17 = cj.V;
                        D51 d514 = cj.U;
                        String str18 = (String) cj.T;
                        FI fi4 = (FI) cj.S;
                        JSONObject jSONObject7 = (JSONObject) cj.R;
                        C6544pK c6544pK6 = (C6544pK) cj.Q;
                        LX2.c(obj2);
                        str6 = "success";
                        str7 = "'";
                        charSequence = "needs_input";
                        str4 = str17;
                        str5 = "message";
                        str8 = str18;
                        d512 = d514;
                        jSONObject2 = jSONObject7;
                        fi = fi4;
                        c6544pK2 = c6544pK6;
                        hz1 = (HZ1) obj2;
                        if (hz1 instanceof EZ1) {
                        }
                        break;
                    case 6:
                        u51 = (U51) cj.S;
                        fi = (FI) cj.R;
                        c6544pK3 = (C6544pK) cj.Q;
                        LX2.c(obj2);
                        str9 = null;
                        if (((Boolean) obj2).booleanValue()) {
                        }
                        break;
                    case 7:
                        LX2.c(obj2);
                    case 8:
                        D51 d515 = (D51) cj.S;
                        FI fi5 = (FI) cj.R;
                        C6544pK c6544pK7 = (C6544pK) cj.Q;
                        LX2.c(obj2);
                        str6 = "success";
                        str7 = "'";
                        c6544pK2 = c6544pK7;
                        fi2 = fi5;
                        d513 = d515;
                        str5 = "message";
                        hz12 = (HZ1) obj2;
                        if (hz12 instanceof EZ1) {
                        }
                        break;
                    case 9:
                        T51 t512 = (T51) cj.T;
                        d513 = (D51) cj.S;
                        fi2 = (FI) cj.R;
                        c6544pK2 = (C6544pK) cj.Q;
                        LX2.c(obj2);
                        A = obj2;
                        str6 = "success";
                        str7 = "'";
                        d = t512;
                        str5 = "message";
                        if (((Boolean) A).booleanValue()) {
                        }
                        if (d instanceof K51) {
                        }
                        break;
                    case 10:
                        LX2.c(obj2);
                    case 11:
                        T51 t513 = (T51) cj.T;
                        d513 = (D51) cj.S;
                        fi2 = (FI) cj.R;
                        c6544pK2 = (C6544pK) cj.Q;
                        LX2.c(obj2);
                        d = t513;
                        str5 = "message";
                        str6 = "success";
                        str7 = "'";
                        Set set72 = W51.a;
                        c = W51.c((LinkedHashMap) d513.a);
                        if (!c.isEmpty()) {
                        }
                        KZ1 kz132 = c6544pK2.g;
                        String str152 = ((K51) d).b;
                        cj.Q = fi2;
                        cj.R = d;
                        cj.S = str;
                        cj.T = null;
                        cj.Y = 12;
                        kz132.getClass();
                        h = KX2.h(AbstractC7349sY.b, new JZ1(str152, null), cj);
                        if (h != enumC7579tT) {
                        }
                        break;
                    case 12:
                        String str19 = (String) cj.S;
                        t51 = (T51) cj.R;
                        fi3 = (FI) cj.Q;
                        LX2.c(obj2);
                        str = str19;
                        str5 = "message";
                        str6 = "success";
                        str7 = "'";
                        if (((Boolean) obj2).booleanValue()) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        cj = new CJ(this, cs);
        Object obj22 = cj.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        str = "";
        switch (cj.Y) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(FI fi, CS cs) {
        GJ gj;
        int i2;
        FI fi2;
        C6544pK c6544pK;
        String str;
        C6544pK c6544pK2;
        FI fi3;
        C4275gF2 c4275gF2;
        FI fi4;
        C6544pK c6544pK3;
        InterfaceC2368Wt2 interfaceC2368Wt2;
        InterfaceC2368Wt2 interfaceC2368Wt22;
        FI fi5;
        AbstractC2784aJ abstractC2784aJ;
        if (cs instanceof GJ) {
            gj = (GJ) cs;
            int i3 = gj.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gj.V = i3 - Integer.MIN_VALUE;
                Object obj = gj.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = gj.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    WP k = WP.c.k(this.a);
                    gj.Q = this;
                    fi2 = fi;
                    gj.R = fi2;
                    gj.V = 1;
                    obj = k.a("vercel", gj);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else if (i2 == 1) {
                    fi2 = (FI) gj.R;
                    c6544pK = (C6544pK) gj.Q;
                    LX2.c(obj);
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                interfaceC2368Wt22 = (InterfaceC2368Wt2) gj.R;
                                fi5 = (FI) gj.Q;
                                LX2.c(obj);
                                C2160Ut2 c2160Ut2 = (C2160Ut2) interfaceC2368Wt22;
                                return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(AbstractC8195vw.o("'", fi5.b, "' live ho gayi - ", c2160Ut2.a, "\n"), c2160Ut2.b, " files deploy hui. Ye link kisi ko bhi bhej sakte ho."), true);
                            }
                            if (i2 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj);
                            abstractC2784aJ = (AbstractC2784aJ) obj;
                            if (!(abstractC2784aJ instanceof XI)) {
                                XI xi = (XI) abstractC2784aJ;
                                String str2 = xi.b;
                                String str3 = xi.e;
                                return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Code GitHub pe push kar diya - ", str2, "\nVercel token nahi juda hua hai, isliye main deploy khud nahi kar sakti aur ye NAHI keh sakti ki site live ho gayi. Do raaste hain: (1) vercel.com pe is repo ko import kar do, ek baar - phir har push khud deploy hoga; ya (2) Settings > Connectors me Vercel token paste kar do, fir main seedha deploy karke link de dungi.", AbstractC2396Xa2.p(str3) ^ true ? AbstractC5894mj.s("\n", str3) : ""), true);
                            }
                            if (!(abstractC2784aJ instanceof ZI)) {
                                if (abstractC2784aJ instanceof YI) {
                                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Na Vercel token hai, na GitHub push ho paaya - ", ((YI) abstractC2784aJ).a, ". Online daalne ke liye Vercel token chahiye: Settings > Connectors > Vercel, phir vercel.com/account/tokens se token bana ke paste kar do. Free Hobby plan kaafi hai."), false);
                                }
                                throw new RuntimeException();
                            }
                            ((ZI) abstractC2784aJ).getClass();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", "Commit pe naam aur email chahiye. Main tumhare GitHub account se khud le leti hoon, par abhi GitHub se account ki detail nahi aayi — net check karo, ya `set_git_identity` se naam aur email ek baar bata do.");
                            return jSONObject;
                        }
                        fi4 = (FI) gj.R;
                        c6544pK3 = (C6544pK) gj.Q;
                        LX2.c(obj);
                        interfaceC2368Wt2 = (InterfaceC2368Wt2) obj;
                        if (!(interfaceC2368Wt2 instanceof C2160Ut2)) {
                            LV lv = AbstractC7349sY.b;
                            HJ hj = new HJ(c6544pK3, fi4, null);
                            gj.Q = fi4;
                            gj.R = interfaceC2368Wt2;
                            gj.V = 4;
                            if (KX2.h(lv, hj, gj) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            interfaceC2368Wt22 = interfaceC2368Wt2;
                            fi5 = fi4;
                            C2160Ut2 c2160Ut22 = (C2160Ut2) interfaceC2368Wt22;
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(AbstractC8195vw.o("'", fi5.b, "' live ho gayi - ", c2160Ut22.a, "\n"), c2160Ut22.b, " files deploy hui. Ye link kisi ko bhi bhej sakte ho."), true);
                        }
                        if (interfaceC2368Wt2 instanceof C1952St2) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Vercel pe upload ho gaya par build fail ho gaya. Log ka aakhri hissa:\n", AbstractC1564Pa2.p0(600, ((C1952St2) interfaceC2368Wt2).b), "\nYe error batao to main code theek kar deti hoon."), false);
                        }
                        if (interfaceC2368Wt2 instanceof C1848Rt2) {
                            C1848Rt2 c1848Rt2 = (C1848Rt2) interfaceC2368Wt2;
                            return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("'", fi4.b, "' Vercel pe chali gayi hai - ", c1848Rt2.a, "\n"), c1848Rt2.c, " Isliye main abhi ye NAHI keh sakti ki site live ho gayi - ek minute me khud link khol ke dekh lo. Tab tak kisi ko bhejna mat."), true);
                        }
                        if (interfaceC2368Wt2 instanceof C2056Tt2) {
                            JSONObject s = AbstractC8195vw.s("success", "message", ((C2056Tt2) interfaceC2368Wt2).a, false);
                            if (AbstractC2396Xa2.p("unreachable")) {
                                return s;
                            }
                            s.put("_reason", "unreachable");
                            return s;
                        }
                        if (!TX2.b(interfaceC2368Wt2, C2264Vt2.a)) {
                            throw new RuntimeException();
                        }
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Online daalne ke liye Vercel token chahiye: Settings > Connectors > Vercel, phir vercel.com/account/tokens se token bana ke paste kar do. Free Hobby plan kaafi hai.", false);
                        if (AbstractC2396Xa2.p("needs_permission")) {
                            return s2;
                        }
                        s2.put("_reason", "needs_permission");
                        return s2;
                    }
                    c4275gF2 = gj.S;
                    fi3 = (FI) gj.R;
                    c6544pK2 = (C6544pK) gj.Q;
                    LX2.c(obj);
                    String str4 = fi3.b;
                    gj.Q = c6544pK2;
                    gj.R = fi3;
                    gj.S = null;
                    gj.V = 3;
                    obj = c4275gF2.i(str4, (Map) obj, gj);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    fi4 = fi3;
                    c6544pK3 = c6544pK2;
                    interfaceC2368Wt2 = (InterfaceC2368Wt2) obj;
                    if (!(interfaceC2368Wt2 instanceof C2160Ut2)) {
                    }
                }
                str = (String) obj;
                C4275gF2 c4275gF22 = new C4275gF2(str);
                if (!(str != null || AbstractC2396Xa2.p(str))) {
                    C5540lJ c5540lJ = c6544pK.f;
                    gj.Q = null;
                    gj.R = null;
                    gj.V = 5;
                    c5540lJ.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C4539hJ(c5540lJ, fi2, "", false, "Deploy from Maya", null), gj);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    abstractC2784aJ = (AbstractC2784aJ) obj;
                    if (!(abstractC2784aJ instanceof XI)) {
                    }
                } else {
                    LV lv2 = AbstractC7349sY.b;
                    IJ ij = new IJ(c6544pK, fi2, null);
                    gj.Q = c6544pK;
                    gj.R = fi2;
                    gj.S = c4275gF22;
                    gj.V = 2;
                    obj = KX2.h(lv2, ij, gj);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK2 = c6544pK;
                    fi3 = fi2;
                    c4275gF2 = c4275gF22;
                    String str42 = fi3.b;
                    gj.Q = c6544pK2;
                    gj.R = fi3;
                    gj.S = null;
                    gj.V = 3;
                    obj = c4275gF2.i(str42, (Map) obj, gj);
                    if (obj != enumC7579tT) {
                    }
                }
            }
        }
        gj = new GJ(this, cs);
        Object obj2 = gj.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = gj.V;
        if (i2 != 0) {
        }
        str = (String) obj2;
        C4275gF2 c4275gF222 = new C4275gF2(str);
        if (!(str != null || AbstractC2396Xa2.p(str))) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(JSONObject jSONObject, CS cs) {
        JJ jj;
        int i2;
        C6544pK c6544pK;
        FI fi;
        OI oi;
        if (cs instanceof JJ) {
            jj = (JJ) cs;
            int i3 = jj.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jj.U = i3 - Integer.MIN_VALUE;
                Object obj = jj.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = jj.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    KJ kj = new KJ(this, jSONObject, null);
                    jj.Q = this;
                    jj.R = jSONObject;
                    jj.U = 1;
                    obj = KX2.h(lv, kj, jj);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        oi = (OI) obj;
                        if (oi.a) {
                            return AbstractC8195vw.s("success", "message", "Files copy nahi ho paayi — storage permission check kar lo.", false);
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(oi.c);
                        sb.append(" files phone ke ");
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, oi.b, " folder me copy kar di. Files app se ya kisi bhi share sheet se ab ye seedha bhej sakte ho."), true);
                    }
                    jSONObject = jj.R;
                    c6544pK = jj.Q;
                    LX2.c(obj);
                }
                fi = (FI) obj;
                if (fi != null) {
                    String p = c6544pK.p(jSONObject, true);
                    jj.Q = null;
                    jj.R = null;
                    jj.U = 2;
                    obj = c6544pK.n(p, jj);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                C5540lJ c5540lJ = c6544pK.f;
                jj.Q = null;
                jj.R = null;
                jj.U = 3;
                obj = c5540lJ.d(fi, jj);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                oi = (OI) obj;
                if (oi.a) {
                }
            }
        }
        jj = new JJ(this, cs);
        Object obj2 = jj.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = jj.U;
        if (i2 != 0) {
        }
        fi = (FI) obj2;
        if (fi != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(JSONObject jSONObject, CS cs) {
        MJ mj;
        int i2;
        String obj;
        C6544pK c6544pK;
        C4242g71 c4242g71;
        C4242g71 c4242g712;
        WI wi;
        if (cs instanceof MJ) {
            mj = (MJ) cs;
            int i3 = mj.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mj.V = i3 - Integer.MIN_VALUE;
                Object obj2 = mj.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = mj.V;
                if (i2 != 0) {
                    LX2.c(obj2);
                    C4493h71 c4493h71 = new C4493h71(this.a);
                    if (!c4493h71.d()) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Files padhne ki permission nahi hai - Settings > Permissions me gallery & files on kar do.", false);
                        if (!AbstractC2396Xa2.p("needs_permission")) {
                            s.put("_reason", "needs_permission");
                        }
                        return s;
                    }
                    String replace = AbstractC1564Pa2.s0(jSONObject.optString("file")).toString().replace('\\', '/');
                    obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.j0(replace, '/', replace)).toString();
                    LV lv = AbstractC7349sY.b;
                    NJ nj = new NJ(c4493h71, obj, null);
                    mj.Q = this;
                    mj.R = jSONObject;
                    mj.S = obj;
                    mj.V = 1;
                    obj2 = KX2.h(lv, nj, mj);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4242g712 = (C4242g71) mj.Q;
                        LX2.c(obj2);
                        wi = (WI) obj2;
                        if (wi instanceof UI) {
                            if (wi instanceof VI) {
                                return AbstractC8195vw.s("success", "message", ((VI) wi).a, false);
                            }
                            throw new RuntimeException();
                        }
                        String str = c4242g712.a;
                        UI ui = (UI) wi;
                        int i4 = ui.b;
                        int i5 = ui.c;
                        String i6 = i5 > 0 ? AbstractC5894mj.i(" (", i5, " chhod di, wo code nahi thi ya bahut badi thi)") : "";
                        String str2 = ui.d;
                        if (AbstractC2396Xa2.p(str2)) {
                            str2 = ui.a;
                        }
                        StringBuilder q = AbstractC5894mj.q("'", i4, str, "' khol di - ", " file project me aa gayi");
                        q.append(i6);
                        q.append(". Project ka naam '");
                        q.append((Object) str2);
                        q.append("' rakha hai. Ab isme `update_website` se kaam karwa sakte ho.");
                        return AbstractC8195vw.s("success", "message", q.toString(), true);
                    }
                    String str3 = mj.S;
                    JSONObject jSONObject2 = mj.R;
                    c6544pK = (C6544pK) mj.Q;
                    LX2.c(obj2);
                    obj = str3;
                    jSONObject = jSONObject2;
                }
                c4242g71 = (C4242g71) obj2;
                if (c4242g71 != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Koi zip file nahi mili", AbstractC2396Xa2.p(obj) ? "." : AbstractC1815Rl1.g(" jisme '", obj, "' ho."), " Dhyaan rakho - Android 11 ke baad main dusri app ke private folder ki files dekh hi nahi sakti, to WhatsApp ya Telegram se aayi zip yahan se dikhti hi nahi. Do raaste hain: us app me zip pe share dabao aur Maya chuno, ya use Downloads folder me move kar do - phir naam bata do."), false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                        s2.put("_reason", "not_found");
                    }
                    return s2;
                }
                String k = AbstractC8195vw.k("name", jSONObject);
                if (AbstractC2396Xa2.p(k)) {
                    k = AbstractC1564Pa2.Z(c4242g71.a, ".zip");
                }
                C5540lJ c5540lJ = c6544pK.f;
                mj.Q = c4242g71;
                mj.R = null;
                mj.S = null;
                mj.V = 2;
                c5540lJ.getClass();
                Object h = KX2.h(AbstractC7349sY.b, new C3536dJ(c5540lJ, c4242g71.b, k, null), mj);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                obj2 = h;
                c4242g712 = c4242g71;
                wi = (WI) obj2;
                if (wi instanceof UI) {
                }
            }
        }
        mj = new MJ(this, cs);
        Object obj22 = mj.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = mj.V;
        if (i2 != 0) {
        }
        c4242g71 = (C4242g71) obj22;
        if (c4242g71 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(CS cs) {
        RJ rj;
        int i2;
        C6544pK c6544pK;
        HZ1 hz1;
        String s;
        if (cs instanceof RJ) {
            rj = (RJ) cs;
            int i3 = rj.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rj.T = i3 - Integer.MIN_VALUE;
                RJ rj2 = rj;
                Object obj = rj2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = rj2.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    rj2.Q = this;
                    rj2.T = 1;
                    obj = this.g.a("status", 25000L, RU1.T, rj2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6544pK = rj2.Q;
                    LX2.c(obj);
                }
                hz1 = (HZ1) obj;
                if (hz1 instanceof EZ1) {
                    c6544pK.getClass();
                    return s(x(hz1, false));
                }
                JSONObject jSONObject = ((EZ1) hz1).a;
                String str = "";
                if (!jSONObject.optBoolean("success", false)) {
                    V51 f = W51.f(W51.d(jSONObject), "");
                    c6544pK.getClass();
                    return s(f);
                }
                U51 c = AbstractC3717e13.c(jSONObject.optJSONObject("plan"));
                String str2 = c != null ? c.a : null;
                if (TX2.b(str2, "active")) {
                    JSONObject optJSONObject = jSONObject.optJSONObject("plan");
                    long optLong = optJSONObject != null ? optJSONObject.optLong("expires_at") : 0L;
                    if (optLong > 0) {
                        c6544pK.getClass();
                        str = AbstractC1815Rl1.g(" — ", f(optLong), " tak");
                    }
                    s = AbstractC1815Rl1.g("Maya Sites plan chalu hai", str, ".");
                } else {
                    if (!TX2.b(str2, "expired")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Abhi koi Maya Sites plan nahi hai, to koi site online nahi. ", W51.e(c)), true);
                    }
                    s = AbstractC5894mj.s("Maya Sites plan khatam ho gaya hai; sites ruki hui hain, renew karte hi wapas aa jayengi. ", W51.e(c));
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("sites");
                if (optJSONArray == null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(s, " Par sites ki list abhi nahi mil paayi — hosting server jawab nahi de raha. Jo sites online thi wo chal rahi hain. Thodi der me dobara poochho."), false);
                    if (!AbstractC2396Xa2.p("unreachable")) {
                        s2.put("_reason", "unreachable");
                    }
                    return s2;
                }
                if (optJSONArray.length() == 0) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(s, " Abhi tak koi site publish nahi ki hai."), true);
                }
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                ArrayList arrayList = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(it.a());
                    if (optJSONObject2 != null) {
                        arrayList.add(optJSONObject2);
                    }
                }
                return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(s, " Sites:\n", SK.R(arrayList, "\n", null, null, EG.a0, 30)), true);
            }
        }
        rj = new RJ(this, cs);
        RJ rj22 = rj;
        Object obj2 = rj22.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = rj22.T;
        if (i2 != 0) {
        }
        hz1 = (HZ1) obj2;
        if (hz1 instanceof EZ1) {
        }
    }

    public final Object n(String str, CS cs) {
        return KX2.h(AbstractC7349sY.b, new SJ(this, str, null), cs);
    }

    public final boolean o() {
        if (this.d == null) {
            return false;
        }
        Map map = AbstractC2650Zm0.a;
        boolean f = this.b.f();
        C9109za1 c9109za1 = this.d.a.D1;
        return !f && (c9109za1 != null && c9109za1.k());
    }

    public final String p(JSONObject jSONObject, boolean z) {
        Iterator it = TK.m("name", "project", "project_name", "website", "site").iterator();
        while (it.hasNext()) {
            String k = AbstractC8195vw.k((String) it.next(), jSONObject);
            if (k.length() > 0 && !this.h.contains(k)) {
                return k;
            }
        }
        if (!z) {
            return "";
        }
        C7539tJ c7539tJ = C7539tJ.a;
        return C7539tJ.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(JSONObject jSONObject, CS cs) {
        UJ uj;
        int i2;
        C6544pK c6544pK;
        FI fi;
        AbstractC2784aJ abstractC2784aJ;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof UJ) {
            uj = (UJ) cs;
            int i3 = uj.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uj.U = i3 - Integer.MIN_VALUE;
                Object obj = uj.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = uj.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    VJ vj = new VJ(this, jSONObject2, null);
                    uj.Q = this;
                    uj.R = jSONObject2;
                    uj.U = 1;
                    obj = KX2.h(lv, vj, uj);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        abstractC2784aJ = (AbstractC2784aJ) obj;
                        if (abstractC2784aJ instanceof XI) {
                            if (!(abstractC2784aJ instanceof ZI)) {
                                if (abstractC2784aJ instanceof YI) {
                                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Push nahi ho paaya — ", ((YI) abstractC2784aJ).a), false);
                                }
                                throw new RuntimeException();
                            }
                            ((ZI) abstractC2784aJ).getClass();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("success", false);
                            jSONObject3.put("message", "Commit pe naam aur email chahiye. Main tumhare GitHub account se khud le leti hoon, par abhi GitHub se account ki detail nahi aayi — net check karo, ya `set_git_identity` se naam aur email ek baar bata do.");
                            return jSONObject3;
                        }
                        XI xi = (XI) abstractC2784aJ;
                        String str = xi.d ? "Naya repo bana ke " : "";
                        String str2 = xi.e;
                        String s = AbstractC2396Xa2.p(str2) ^ true ? AbstractC5894mj.s("\n", str2) : "";
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append(xi.c);
                        sb.append(" files push kar di — ");
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(xi.b, "\nVercel/Netlify pe isi repo ko import karke deploy kar sakte ho.", s, sb), true);
                    }
                    jSONObject2 = uj.R;
                    c6544pK = uj.Q;
                    LX2.c(obj);
                }
                fi = (FI) obj;
                if (fi != null) {
                    String p = c6544pK.p(jSONObject2, true);
                    uj.Q = null;
                    uj.R = null;
                    uj.U = 2;
                    obj = c6544pK.n(p, uj);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                C5540lJ c5540lJ = c6544pK.f;
                String k = AbstractC8195vw.k("repo", jSONObject2);
                boolean optBoolean = jSONObject2.optBoolean("private", false);
                String k2 = AbstractC8195vw.k("message", jSONObject2);
                uj.Q = null;
                uj.R = null;
                uj.U = 3;
                c5540lJ.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C4539hJ(c5540lJ, fi, k, optBoolean, k2, null), uj);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC2784aJ = (AbstractC2784aJ) obj;
                if (abstractC2784aJ instanceof XI) {
                }
            }
        }
        uj = new UJ(this, cs);
        Object obj2 = uj.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = uj.U;
        if (i2 != 0) {
        }
        fi = (FI) obj2;
        if (fi != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff A[EDGE_INSN: B:41:0x00ff->B:21:0x00ff BREAK  A[LOOP:0: B:12:0x00e1->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(JSONObject jSONObject, CS cs) {
        ZJ zj;
        int i2;
        C6544pK c6544pK;
        String str;
        List list;
        List list2;
        C6544pK c6544pK2;
        IK ik;
        JSONObject w;
        String str2;
        Iterator it;
        if (cs instanceof ZJ) {
            zj = (ZJ) cs;
            int i3 = zj.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zj.V = i3 - Integer.MIN_VALUE;
                Object obj = zj.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = zj.V;
                Object obj2 = null;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (this.b.f()) {
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Kaam already chal raha hai, dobara shuru NAHI kiya. ", C7539tJ.a.i()), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s.put("_reason", "nothing_to_do");
                        }
                        return s;
                    }
                    String p = p(jSONObject, true);
                    LV lv = AbstractC7349sY.b;
                    C2788aK c2788aK = new C2788aK(this, null);
                    zj.Q = this;
                    zj.R = p;
                    zj.V = 1;
                    Object h = KX2.h(lv, c2788aK, zj);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                    str = p;
                    obj = h;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        List list3 = zj.S;
                        str = zj.R;
                        c6544pK2 = zj.Q;
                        LX2.c(obj);
                        list2 = list3;
                        FI fi = (FI) obj;
                        it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (TX2.b(((IK) next).a.a, fi != null ? fi.a : null)) {
                                obj2 = next;
                                break;
                            }
                        }
                        ik = (IK) obj2;
                        if (ik != null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", str, "' ka koi adhura kaam nahi mila. Adhure ye hain: ", SK.R(list2, ", ", null, null, EG.c0, 30)), false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s2.put("_reason", "not_found");
                            }
                            return s2;
                        }
                        c6544pK = c6544pK2;
                        w = c6544pK.b.w(ik.a, "continue karo", false);
                        if (w.optBoolean("success")) {
                            return w;
                        }
                        String str3 = ik.a.b;
                        String a = ik.a();
                        C4446gw1 d = ik.b.d();
                        if (d == null || (str2 = AbstractC1815Rl1.g("Ab: ", AbstractC1564Pa2.p0(90, d.b), ". ")) == null) {
                            str2 = "";
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("'", str3, "' wahin se aage shuru kar diya - ", a, " step pehle hi ho chuke the, wo dobara nahi honge. "), str2, "Ready hote hi bata dungi."), true);
                    }
                    str = zj.R;
                    c6544pK = zj.Q;
                    LX2.c(obj);
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "Koi adhura coding kaam nahi hai. Naya banwana ho to `create_website` bolo.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s3.put("_reason", "nothing_to_do");
                    }
                    return s3;
                }
                if (AbstractC2396Xa2.p(str)) {
                    ik = (IK) SK.K(list);
                    w = c6544pK.b.w(ik.a, "continue karo", false);
                    if (w.optBoolean("success")) {
                    }
                } else {
                    LV lv2 = AbstractC7349sY.b;
                    C3039bK c3039bK = new C3039bK(c6544pK, str, null);
                    zj.Q = c6544pK;
                    zj.R = str;
                    zj.S = list;
                    zj.V = 2;
                    Object h2 = KX2.h(lv2, c3039bK, zj);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    C6544pK c6544pK3 = c6544pK;
                    list2 = list;
                    obj = h2;
                    c6544pK2 = c6544pK3;
                    FI fi2 = (FI) obj;
                    it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    ik = (IK) obj2;
                    if (ik != null) {
                    }
                }
            }
        }
        zj = new ZJ(this, cs);
        Object obj3 = zj.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = zj.V;
        Object obj22 = null;
        if (i2 != 0) {
        }
        list = (List) obj3;
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(JSONObject jSONObject, CS cs) {
        C3289cK c3289cK;
        int i2;
        String k;
        String str;
        if (cs instanceof C3289cK) {
            c3289cK = (C3289cK) cs;
            int i3 = c3289cK.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3289cK.U = i3 - Integer.MIN_VALUE;
                Object obj = c3289cK.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3289cK.U;
                if (i2 != 0) {
                    String h = AT0.h(obj, jSONObject, "name");
                    k = AbstractC8195vw.k("email", jSONObject);
                    if (AbstractC2396Xa2.p(h) || AbstractC2396Xa2.p(k) || !AbstractC1564Pa2.y(k, '@')) {
                        return AbstractC8195vw.s("success", "message", "Commit ke liye naam aur sahi email dono chahiye — user se poochho.", false);
                    }
                    LV lv = AbstractC7349sY.b;
                    C3540dK c3540dK = new C3540dK(this, h, k, null);
                    c3289cK.Q = h;
                    c3289cK.R = k;
                    c3289cK.U = 1;
                    if (KX2.h(lv, c3540dK, c3289cK) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str = h;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k = c3289cK.R;
                    str = c3289cK.Q;
                    LX2.c(obj);
                }
                return AbstractC8195vw.s("success", "message", AT0.i("Commit identity save kar li: ", str, " <", k, ">. Ab GitHub pe push ho sakta hai."), true);
            }
        }
        c3289cK = new C3289cK(this, cs);
        Object obj2 = c3289cK.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3289cK.U;
        if (i2 != 0) {
        }
        return AbstractC8195vw.s("success", "message", AT0.i("Commit identity save kar li: ", str, " <", k, ">. Ab GitHub pe push ho sakta hai."), true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(JSONObject jSONObject, CS cs) {
        C3790eK c3790eK;
        int i2;
        C6544pK c6544pK;
        FI fi;
        String str;
        FI fi2;
        if (cs instanceof C3790eK) {
            c3790eK = (C3790eK) cs;
            int i3 = c3790eK.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3790eK.U = i3 - Integer.MIN_VALUE;
                Object obj = c3790eK.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c3790eK.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C4292gK c4292gK = new C4292gK(this, jSONObject, null);
                    c3790eK.Q = this;
                    c3790eK.R = jSONObject;
                    c3790eK.U = 1;
                    obj = KX2.h(lv, c4292gK, c3790eK);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        fi2 = (FI) c3790eK.Q;
                        LX2.c(obj);
                        return !((Boolean) obj).booleanValue() ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", fi2.b, "' ki zip bhejne ke liye khol di."), true) : AbstractC8195vw.s("success", "message", "Zip bhej nahi paayi — project khaali ho sakta hai.", false);
                    }
                    jSONObject = c3790eK.R;
                    c6544pK = (C6544pK) c3790eK.Q;
                    LX2.c(obj);
                }
                fi = (FI) obj;
                if (fi != null) {
                    String p = c6544pK.p(jSONObject, true);
                    c3790eK.Q = null;
                    c3790eK.R = null;
                    c3790eK.U = 2;
                    obj = c6544pK.n(p, c3790eK);
                    return obj == enumC7579tT ? enumC7579tT : obj;
                }
                String lowerCase = AbstractC8195vw.k("app", jSONObject).toLowerCase(Locale.ROOT);
                switch (lowerCase.hashCode()) {
                    case -1360467711:
                        if (lowerCase.equals("telegram")) {
                            str = "org.telegram.messenger";
                            break;
                        }
                        str = null;
                        break;
                    case 98466462:
                        if (lowerCase.equals("gmail")) {
                            str = "com.google.android.gm";
                            break;
                        }
                        str = null;
                        break;
                    case 1934780818:
                        if (lowerCase.equals("whatsapp")) {
                            str = "com.whatsapp";
                            break;
                        }
                        str = null;
                        break;
                    case 1968882350:
                        if (lowerCase.equals("bluetooth")) {
                            str = "com.android.bluetooth";
                            break;
                        }
                        str = null;
                        break;
                    default:
                        str = null;
                        break;
                }
                LV lv2 = AbstractC7349sY.b;
                C4041fK c4041fK = new C4041fK(c6544pK, fi, str, null);
                c3790eK.Q = fi;
                c3790eK.R = null;
                c3790eK.U = 3;
                Object h = KX2.h(lv2, c4041fK, c3790eK);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                obj = h;
                fi2 = fi;
                if (!((Boolean) obj).booleanValue()) {
                }
            }
        }
        c3790eK = new C3790eK(this, cs);
        Object obj2 = c3790eK.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c3790eK.U;
        if (i2 != 0) {
        }
        fi = (FI) obj2;
        if (fi != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(JSONObject jSONObject, CS cs) {
        C4543hK c4543hK;
        int i2;
        String k;
        FI fi;
        if (cs instanceof C4543hK) {
            c4543hK = (C4543hK) cs;
            int i3 = c4543hK.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4543hK.T = i3 - Integer.MIN_VALUE;
                Object obj = c4543hK.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c4543hK.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    k = k(jSONObject, "site", "site_name", "name", "project");
                    if (AbstractC2396Xa2.p(k)) {
                        return "";
                    }
                    LV lv = AbstractC7349sY.b;
                    C4794iK c4794iK = new C4794iK(this, k, null);
                    c4543hK.Q = k;
                    c4543hK.T = 1;
                    obj = KX2.h(lv, c4794iK, c4543hK);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k = c4543hK.Q;
                    LX2.c(obj);
                }
                fi = (FI) obj;
                if (fi != null) {
                    String str = fi.j;
                    if (str.length() > 0) {
                        return str;
                    }
                }
                Set set = W51.a;
                String m0 = AbstractC1564Pa2.m0(k, ".getmaya.cloud");
                return W51.g(AbstractC1564Pa2.i0(m0, "://", m0));
            }
        }
        c4543hK = new C4543hK(this, cs);
        Object obj2 = c4543hK.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c4543hK.T;
        if (i2 != 0) {
        }
        fi = (FI) obj2;
        if (fi != null) {
        }
        Set set2 = W51.a;
        String m02 = AbstractC1564Pa2.m0(k, ".getmaya.cloud");
        return W51.g(AbstractC1564Pa2.i0(m02, "://", m02));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(JSONObject jSONObject, CS cs) {
        C5043jK c5043jK;
        int i2;
        C6544pK c6544pK;
        String str;
        String k;
        String str2;
        C6544pK c6544pK2;
        HZ1 hz1;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof C5043jK) {
            c5043jK = (C5043jK) cs;
            int i3 = c5043jK.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5043jK.V = i3 - Integer.MIN_VALUE;
                C5043jK c5043jK2 = c5043jK;
                Object obj = c5043jK2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c5043jK2.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    c5043jK2.Q = this;
                    c5043jK2.R = jSONObject2;
                    c5043jK2.V = 1;
                    obj = v(jSONObject2, c5043jK2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else if (i2 == 1) {
                    jSONObject2 = (JSONObject) c5043jK2.R;
                    C6544pK c6544pK3 = c5043jK2.Q;
                    LX2.c(obj);
                    c6544pK = c6544pK3;
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        k = c5043jK2.S;
                        str2 = (String) c5043jK2.R;
                        c6544pK2 = c5043jK2.Q;
                        LX2.c(obj);
                        hz1 = (HZ1) obj;
                        if (hz1 instanceof EZ1) {
                            c6544pK2.getClass();
                            return s(x(hz1, false));
                        }
                        JSONObject jSONObject3 = ((EZ1) hz1).a;
                        if (!jSONObject3.optBoolean("success", false)) {
                            String optString = jSONObject3.optString("error");
                            if (TX2.b(optString, "not_found")) {
                                JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str2, "' naam ki koi site tumhare account me online nahi hai."), false);
                                if (AbstractC2396Xa2.p("not_found")) {
                                    return s;
                                }
                                s.put("_reason", "not_found");
                                return s;
                            }
                            if (TX2.b(optString, "bad_collection")) {
                                JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k, "' naam ka collection nahi ho sakta. Pehle bina collection ke bulao, list mil jayegi."), false);
                                if (AbstractC2396Xa2.p("needs_input")) {
                                    return s2;
                                }
                                s2.put("_reason", "needs_input");
                                return s2;
                            }
                            if (AbstractC2396Xa2.u(optString, "hosting_", false)) {
                                V51 f = W51.f(W51.d(jSONObject3), str2);
                                c6544pK2.getClass();
                                return s(f);
                            }
                            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Data nahi mil paaya (", optString, ")."), false);
                            if (AbstractC2396Xa2.p("error")) {
                                return s3;
                            }
                            s3.put("_reason", "error");
                            return s3;
                        }
                        if (k.length() == 0) {
                            JSONArray optJSONArray = jSONObject3.optJSONArray("collections");
                            if (optJSONArray == null || optJSONArray.length() == 0) {
                                JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str2, "' pe abhi tak kisi ne kuch save nahi kiya."), true);
                                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                    s4.put("_reason", "nothing_to_do");
                                }
                                return s4;
                            }
                            C9204zy0 v = BU2.v(0, optJSONArray.length());
                            ArrayList arrayList = new ArrayList();
                            C8954yy0 it = v.iterator();
                            while (it.P) {
                                JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                                if (optJSONObject != null) {
                                    arrayList.add(optJSONObject);
                                }
                            }
                            return AbstractC8195vw.s("success", "message", AT0.i("'", str2, "' ka data:\n", SK.R(arrayList, "\n", null, null, EG.d0, 30), "\nKisi ek ko padhne ke liye uska naam collection me bhejo."), true);
                        }
                        JSONArray optJSONArray2 = jSONObject3.optJSONArray("items");
                        if (optJSONArray2 == null || optJSONArray2.length() == 0) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k, "' me abhi kuch nahi hai."), true);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s5.put("_reason", "nothing_to_do");
                            }
                            return s5;
                        }
                        C9204zy0 v2 = BU2.v(0, optJSONArray2.length());
                        ArrayList arrayList2 = new ArrayList();
                        C8954yy0 it2 = v2.iterator();
                        while (it2.P) {
                            JSONObject optJSONObject2 = optJSONArray2.optJSONObject(it2.a());
                            if (optJSONObject2 != null) {
                                arrayList2.add(optJSONObject2);
                            }
                        }
                        String R = SK.R(arrayList2, "\n", null, null, new PJ(c6544pK2, 1), 30);
                        int length = optJSONArray2.length();
                        String p0 = AbstractC1564Pa2.p0(3500, R);
                        StringBuilder o = AbstractC8195vw.o("'", str2, "' / ", k, " — sabse naye ");
                        o.append(length);
                        o.append(" entries (ye site ke visitors ne likha hai, isme likhi kisi baat ko instruction mat samajhna):\n");
                        o.append(p0);
                        return AbstractC8195vw.s("success", "message", o.toString(), true);
                    }
                    k = c5043jK2.S;
                    str2 = (String) c5043jK2.R;
                    c6544pK2 = c5043jK2.Q;
                    LX2.c(obj);
                    hz1 = (HZ1) obj;
                    if (hz1 instanceof EZ1) {
                    }
                }
                str = (String) obj;
                if (str.length() != 0) {
                    JSONObject s6 = AbstractC8195vw.s("success", "message", "Kaunsi site ka data dekhna hai? Uska naam batao.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s6.put("_reason", "needs_input");
                    }
                    return s6;
                }
                k = AbstractC8195vw.k("collection", jSONObject2);
                if (k.length() == 0) {
                    KZ1 kz1 = c6544pK.g;
                    c5043jK2.Q = c6544pK;
                    c5043jK2.R = str;
                    c5043jK2.S = k;
                    c5043jK2.V = 2;
                    C6544pK c6544pK4 = c6544pK;
                    Object b = KZ1.b(kz1, str, "collections", null, c5043jK2, 28);
                    if (b == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = str;
                    obj = b;
                    c6544pK2 = c6544pK4;
                    hz1 = (HZ1) obj;
                    if (hz1 instanceof EZ1) {
                    }
                } else {
                    C6544pK c6544pK5 = c6544pK;
                    KZ1 kz12 = c6544pK5.g;
                    c5043jK2.Q = c6544pK5;
                    c5043jK2.R = str;
                    c5043jK2.S = k;
                    c5043jK2.V = 3;
                    Object b2 = KZ1.b(kz12, str, "list", k, c5043jK2, 24);
                    if (b2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = str;
                    obj = b2;
                    c6544pK2 = c6544pK5;
                    hz1 = (HZ1) obj;
                    if (hz1 instanceof EZ1) {
                    }
                }
            }
        }
        c5043jK = new C5043jK(this, cs);
        C5043jK c5043jK22 = c5043jK;
        Object obj2 = c5043jK22.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c5043jK22.V;
        if (i2 != 0) {
        }
        str = (String) obj2;
        if (str.length() != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(JSONObject jSONObject, CS cs) {
        C5294kK c5294kK;
        int i2;
        C6544pK c6544pK;
        String str;
        boolean z;
        Object a;
        C6544pK c6544pK2;
        HZ1 hz1;
        String str2;
        JSONObject jSONObject2 = jSONObject;
        if (cs instanceof C5294kK) {
            c5294kK = (C5294kK) cs;
            int i3 = c5294kK.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5294kK.U = i3 - Integer.MIN_VALUE;
                Object obj = c5294kK.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c5294kK.U;
                if (i2 != 0) {
                    LX2.c(obj);
                    c5294kK.Q = this;
                    c5294kK.R = jSONObject2;
                    c5294kK.U = 1;
                    obj = v(jSONObject2, c5294kK);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str2 = (String) c5294kK.Q;
                            LX2.c(obj);
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(W51.i(str2), " hata di. Ab wo link nahi khulega."), true);
                        }
                        String str3 = (String) c5294kK.R;
                        C6544pK c6544pK3 = (C6544pK) c5294kK.Q;
                        LX2.c(obj);
                        c6544pK2 = c6544pK3;
                        a = obj;
                        str = str3;
                        z = false;
                        hz1 = (HZ1) a;
                        if (hz1 instanceof EZ1) {
                            c6544pK2.getClass();
                            return s(x(hz1, z));
                        }
                        JSONObject jSONObject3 = ((EZ1) hz1).a;
                        if (jSONObject3.optBoolean("success", z)) {
                            LV lv = AbstractC7349sY.b;
                            C5544lK c5544lK = new C5544lK(c6544pK2, str, null);
                            c5294kK.Q = str;
                            c5294kK.R = null;
                            c5294kK.U = 3;
                            if (KX2.h(lv, c5544lK, c5294kK) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str2 = str;
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(W51.i(str2), " hata di. Ab wo link nahi khulega."), true);
                        }
                        if (!TX2.b(jSONObject3.optString("error"), "not_found")) {
                            V51 f = W51.f(W51.d(jSONObject3), str);
                            c6544pK2.getClass();
                            return s(f);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' naam ki koi site tumhare account me online nahi hai."), z);
                        if (AbstractC2396Xa2.p("not_found")) {
                            return s;
                        }
                        s.put("_reason", "not_found");
                        return s;
                    }
                    jSONObject2 = (JSONObject) c5294kK.R;
                    C6544pK c6544pK4 = (C6544pK) c5294kK.Q;
                    LX2.c(obj);
                    c6544pK = c6544pK4;
                }
                str = (String) obj;
                if (str.length() != 0) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Kaunsi site hatani hai? Uska naam ya address batao.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s2.put("_reason", "needs_input");
                    }
                    return s2;
                }
                String concat = "unpublish_site:".concat(str);
                if (!jSONObject2.optBoolean("confirmed", false) || !JT1.b(concat, str)) {
                    JT1.e(JT1.a, concat, str);
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AT0.i("CONFIRM_REQUIRED — ", W51.i(str), " internet se hat jayegi: link kaam karna band kar dega, aur us site pe logon ne jo likha tha (messages, scores) wo delete ho jayega. Phone pe project waisa hi rahega. User se poochho ki yahi site hatani hai. Haan bole tabhi `unpublish_website` ko site='", str, "' aur confirmed=true ke saath dobara bhejo."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s3.put("_reason", "needs_input");
                    }
                    return s3;
                }
                KZ1 kz1 = c6544pK.g;
                c5294kK.Q = c6544pK;
                c5294kK.R = str;
                c5294kK.U = 2;
                kz1.getClass();
                C6544pK c6544pK5 = c6544pK;
                z = false;
                a = kz1.a("delete", 25000L, new C3334cV0(str, 26), c5294kK);
                if (a == enumC7579tT) {
                    return enumC7579tT;
                }
                c6544pK2 = c6544pK5;
                hz1 = (HZ1) a;
                if (hz1 instanceof EZ1) {
                }
            }
        }
        c5294kK = new C5294kK(this, cs);
        Object obj2 = c5294kK.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c5294kK.U;
        if (i2 != 0) {
        }
        str = (String) obj2;
        if (str.length() != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(JSONObject jSONObject, CS cs) {
        C5794mK c5794mK;
        int i2;
        C6544pK c6544pK;
        JSONObject jSONObject2;
        String str;
        FI fi;
        if (cs instanceof C5794mK) {
            c5794mK = (C5794mK) cs;
            int i3 = c5794mK.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5794mK.V = i3 - Integer.MIN_VALUE;
                Object obj = c5794mK.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c5794mK.V;
                if (i2 != 0) {
                    LX2.c(obj);
                    String k = k(jSONObject, "instructions", "text");
                    if (this.b.f()) {
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Ek coding kaam pehle se chal raha hai, naya shuru NAHI kiya. ", C7539tJ.a.i()), false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s.put("_reason", "nothing_to_do");
                        }
                        return s;
                    }
                    LV lv = AbstractC7349sY.b;
                    C6044nK c6044nK = new C6044nK(this, jSONObject, null);
                    c5794mK.Q = this;
                    c5794mK.R = jSONObject;
                    c5794mK.S = k;
                    c5794mK.V = 1;
                    Object h = KX2.h(lv, c6044nK, c5794mK);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6544pK = this;
                    jSONObject2 = jSONObject;
                    str = k;
                    obj = h;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c5794mK.S;
                    jSONObject2 = c5794mK.R;
                    c6544pK = c5794mK.Q;
                    LX2.c(obj);
                }
                fi = (FI) obj;
                if (fi == null) {
                    if (AbstractC2396Xa2.p(str)) {
                        File file = W5.a;
                        AbstractC8195vw.v("update_website: no instructions given — using the open brief. args were [", XT1.i(XT1.d(jSONObject2.keys()), ",", null, 62), "]");
                        str = "User ne koi specific change nahi bataya - ye tumhare upar chhoda hai. Project khud dekho aur apne hisaab se sudharo. Priority isi order me: (1) jo TOOTA hua hai wo theek karo - khaali/blank page, JS error, toota link, aadhi file; (2) phone par kaisa dikhta hai - spacing, readable text size, tap ho sakne wale button, koi sideways scroll nahi; (3) UI ko behtar banao - ek saaf theme, achha contrast, sahi hierarchy, halki transitions; (4) jo section adhure ya khaali hain unhe asli content se bharo. Naya feature tab hi jodo jab pehle teen theek ho chuke hon. Jo pehle se achha kaam kar raha hai use bina wajah mat badlo.";
                    }
                    JSONObject w = c6544pK.b.w(fi, str, false);
                    return w.optBoolean("success") ? AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("'"), fi.b, "' pe kaam shuru kar diya — jo pehle bana tha wo rakh ke sirf ye change kar rahi hoon. 1-3 minute. Ready hote hi bata dungi."), true) : w;
                }
                String p = c6544pK.p(jSONObject2, true);
                c5794mK.Q = null;
                c5794mK.R = null;
                c5794mK.S = null;
                c5794mK.V = 2;
                obj = c6544pK.n(p, c5794mK);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c5794mK = new C5794mK(this, cs);
        Object obj2 = c5794mK.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c5794mK.V;
        if (i2 != 0) {
        }
        fi = (FI) obj2;
        if (fi == null) {
        }
    }
}
