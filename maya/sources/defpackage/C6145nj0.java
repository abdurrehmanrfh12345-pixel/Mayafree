package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONObject;

/* renamed from: nj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6145nj0 extends AbstractC1075Ki0 {
    public static final List e = TK.m(".kt", ".java", ".py", ".js", ".ts", ".tsx", ".jsx", ".go", ".rs", ".rb", ".php", ".c", ".cpp", ".h", ".cs", ".swift", ".gradle", ".xml", ".json", ".yml", ".yaml", ".toml", ".md", ".sh", ".html", ".css", ".sql");
    public static final Set f = AbstractC7835uU1.h("karo", "kare", "karna", "chahiye", "hona", "hoga", "file", "files", "code", "please", "should", "would", "there", "which", "where", "change", "update", "banao", "daalo", "hata", "wala", "wali", "this", "that", "with", "into", "repo", "repository", "project", "function", "method", "value");
    public static final String g = "You are a careful software engineer editing an existing codebase. You are given\nthe project's file list and the full text of a few files. Make the requested\nchange.\n\nReply with ONLY edit blocks, in exactly this format, one per change:\n\npath/to/file.ext\n<<<<<<< SEARCH\nthe exact existing lines, copied character for character\n=======\nthe lines that replace them\n>>>>>>> REPLACE\n\nRules:\n- The SEARCH section must be copied EXACTLY from the file shown, including its\n  indentation. Include 2-3 surrounding lines so it appears only once.\n- Do NOT rewrite a whole file. Make the smallest edit that does the job.\n- Only edit files whose contents you were given above.\n- To create a new file, put the literal text (new file) as the SEARCH section\n  and the file's complete content as the REPLACE section.\n- Several blocks are fine, including several in the same file.\n- Match the surrounding code's style, naming and comment density.\n- No explanation, no markdown prose, no summary before or after the blocks.\n- If the change cannot be made from what you were given, reply with one line\n  starting NOT POSSIBLE: and say what you would need. Never invent file\n  contents you were not shown.";
    public final C9114zb2 b;
    public final C0021Ae2 c;
    public final List d;

    public C6145nj0(Context context, C9114zb2 c9114zb2) {
        super(context);
        this.b = c9114zb2;
        this.c = new C0021Ae2(new E0(context, 26));
        this.d = TK.m("github_clone_repo", "github_local_repos", "github_local_files", "github_local_read", "github_local_changes", "github_agent_edit", "github_push_changes", "github_pull", "github_fetch", "github_share_repo", "github_discard_clone");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.d;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("github_pull"), C0573Fm2.a("github_fetch"), C0573Fm2.a("github_clone_repo"), C0573Fm2.a("github_local_repos"), C0573Fm2.a("github_local_files"), C0573Fm2.a("github_local_read"), C0573Fm2.a("github_local_changes"), C0573Fm2.a("github_agent_edit"), C0573Fm2.a("github_push_changes"), C0573Fm2.a("github_share_repo"), C0573Fm2.a("github_discard_clone"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v28, types: [RK1] */
    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        String i;
        boolean z;
        Object obj;
        File file;
        switch (str.hashCode()) {
            case -1355530681:
                if (str.equals("github_local_files")) {
                    String h = h(jSONObject);
                    if (h == null) {
                        return g(jSONObject);
                    }
                    String lowerCase = AbstractC8195vw.k("query", jSONObject).toLowerCase(Locale.ROOT);
                    List g2 = f().g(h, 800, jSONObject.optString("folder"));
                    if (lowerCase.length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : g2) {
                            if (AbstractC1564Pa2.x(((String) obj2).toLowerCase(Locale.ROOT), lowerCase, false)) {
                                arrayList.add(obj2);
                            }
                        }
                        g2 = arrayList;
                    }
                    if (g2.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", h.concat(" me aisi koi file nahi mili."), false);
                    }
                    List l0 = SK.l0(g2, 120);
                    return AbstractC8195vw.s("success", "message", h + " — " + g2.size() + " files:\n" + SK.R(l0, "\n", null, null, null, 62) + (g2.size() > l0.size() ? AbstractC5894mj.i("\n…(aur ", g2.size() - l0.size(), ")") : ""), true);
                }
                break;
            case -1344563439:
                if (str.equals("github_local_repos")) {
                    List<C3390cj0> c = f().c();
                    if (c.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Abhi koi repo phone pe download nahi hai — github_clone_repo bolo.", false);
                    }
                    ArrayList arrayList2 = new ArrayList(UK.t(c, 10));
                    for (C3390cj0 c3390cj0 : c) {
                        C1386Ni0 a = f().a(c3390cj0.a);
                        String str2 = c3390cj0.c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String p0 = AbstractC1564Pa2.p0(7, str2);
                        String f2 = a.b() ? "koi local badlaav nahi" : AbstractC8195vw.f(a.a(), " file badli hui hai");
                        String e2 = C0555Fi0.e(Instant.ofEpochMilli(c3390cj0.d).toString());
                        StringBuilder sb = new StringBuilder();
                        sb.append(c3390cj0.a);
                        sb.append(" (");
                        AbstractC3637di0.o(sb, c3390cj0.b, " @ ", p0, ") — ");
                        arrayList2.add(AbstractC5894mj.n(sb, f2, ", ", e2, " download hui"));
                    }
                    return AbstractC8195vw.s("success", "message", "Phone pe ye repos hain:\n".concat(SK.R(arrayList2, "\n", null, null, null, 62)), true);
                }
                break;
            case -1240468102:
                if (str.equals("github_push_changes")) {
                    return d(new C5395kj0(this, jSONObject, null), cs);
                }
                break;
            case -181920826:
                if (str.equals("github_local_read")) {
                    String h2 = h(jSONObject);
                    if (h2 == null) {
                        return g(jSONObject);
                    }
                    String optString = jSONObject.optString("path");
                    String h3 = f().h(h2, optString);
                    if (h3 == null) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString, "' local copy me nahi mili (ya binary hai)."), false);
                    }
                    List e0 = AbstractC1564Pa2.e0(AbstractC2396Xa2.s(h3, "\r\n", "\n", false), new String[]{"\n"});
                    int optInt = jSONObject.optInt("from_line", 1);
                    if (optInt < 1) {
                        optInt = 1;
                    }
                    int l = BU2.l(jSONObject.optInt("max_lines", 400), 1, 900);
                    if (optInt > e0.size()) {
                        return AbstractC8195vw.s("success", "message", AbstractC8195vw.j("'", optString, "' me sirf ", e0.size(), " line hain."), false);
                    }
                    int i2 = (l + optInt) - 1;
                    int size = e0.size();
                    if (i2 > size) {
                        i2 = size;
                    }
                    String R = SK.R(new C8704xy0(optInt, i2, 1), "\n", null, null, new C1457Oa(14, e0), 30);
                    int size2 = e0.size();
                    i = i2 < e0.size() ? AbstractC5894mj.i("\n…(from_line=", i2 + 1, " se aage)") : "";
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(h2);
                    sb2.append("/");
                    sb2.append(optString);
                    sb2.append(" — ");
                    sb2.append(size2);
                    sb2.append(" lines, ");
                    sb2.append(optInt);
                    sb2.append("-");
                    sb2.append(i2);
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(":\n\n", R, i, sb2), true);
                }
                break;
            case 304034451:
                if (str.equals("github_local_changes")) {
                    String h4 = h(jSONObject);
                    if (h4 == null) {
                        return g(jSONObject);
                    }
                    C1386Ni0 a2 = f().a(h4);
                    if (a2.d) {
                        JSONObject s = AbstractC8195vw.s("success", "message", h4.concat(" me itni files hain ki main theek se compare nahi kar paayi — isliye main ye NAHI keh sakti ki kuch badla ya nahi badla. Is repo ka kaam laptop se dekho."), false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s;
                        }
                        s.put("_reason", "error");
                        return s;
                    }
                    if (a2.b()) {
                        return AbstractC8195vw.s("success", "message", h4.concat(" me koi local badlaav nahi hai."), true);
                    }
                    StringBuilder sb3 = new StringBuilder(IB0.g(a2.a(), h4, " me ", " badlaav:"));
                    List list = a2.a;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        sb3.append("\nnayi: " + ((String) it.next()));
                    }
                    List list2 = a2.b;
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        sb3.append("\nbadli: " + ((String) it2.next()));
                    }
                    Iterator it3 = a2.c.iterator();
                    while (it3.hasNext()) {
                        sb3.append("\nhatai: " + ((String) it3.next()));
                    }
                    if (jSONObject.optBoolean("with_code", true)) {
                        C3390cj0 l2 = f().l(h4);
                        Iterator it4 = SK.d0(list2, list).iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                String str3 = (String) it4.next();
                                String h5 = f().h(h4, str3);
                                if (h5 != null) {
                                    sb3.append("\n\n--- " + str3 + " ---\n");
                                    if (h5.length() > 900) {
                                        String p02 = AbstractC1564Pa2.p0(900, h5);
                                        int P = AbstractC1564Pa2.P(p02, '\n', 0, 6);
                                        if (P > 450) {
                                            p02 = AbstractC1564Pa2.p0(P, p02);
                                        }
                                        h5 = p02.concat("\n…(file aur lambi hai)");
                                    }
                                    sb3.append(h5);
                                    if (sb3.length() > 4500) {
                                        sb3.append("\n…(baaki files chhod di)");
                                    }
                                }
                            }
                        }
                        if (l2 != null) {
                            z = true;
                            if (!list2.isEmpty()) {
                                sb3.append("\n\n(Ye files ka abhi ka roop hai — poora line-by-line diff GitHub pe push ke baad dikhega.)");
                            }
                            return AbstractC8195vw.s("success", "message", sb3.toString(), z);
                        }
                    }
                    z = true;
                    return AbstractC8195vw.s("success", "message", sb3.toString(), z);
                }
                break;
            case 589741856:
                if (str.equals("github_discard_clone")) {
                    String h6 = h(jSONObject);
                    if (h6 == null) {
                        return g(jSONObject);
                    }
                    C1386Ni0 a3 = f().a(h6);
                    i = a3.b() ? "" : AbstractC5894mj.i(" ", a3.a(), " local badlaav bhi chale gaye.");
                    C3891ej0 f3 = f();
                    String name = f3.d(h6).getName();
                    new File(f3.f(), AbstractC5894mj.j(name, ".zip")).delete();
                    try {
                        AbstractC1250Ma0.f(new File(f3.f(), name + ".incoming"));
                    } catch (Throwable unused) {
                    }
                    try {
                        AbstractC1250Ma0.f(new File(f3.f(), name + ".previous"));
                    } catch (Throwable unused2) {
                    }
                    return AbstractC1250Ma0.f(f3.d(h6)) ? AbstractC8195vw.s("success", "message", AbstractC3830eU.j(h6, " phone se hata diya.", i), true) : AbstractC8195vw.s("success", "message", h6.concat(" hataya nahi ja saka."), false);
                }
                break;
            case 605226736:
                if (str.equals("github_clone_repo")) {
                    return d(new C5144jj0(this, jSONObject, null), cs);
                }
                break;
            case 1021367726:
                if (str.equals("github_share_repo")) {
                    Context context = this.a;
                    String h7 = h(jSONObject);
                    if (h7 == null) {
                        return g(jSONObject);
                    }
                    C3891ej0 f4 = f();
                    C3390cj0 l3 = f4.l(h7);
                    if (l3 != null) {
                        File f5 = f4.f();
                        File file2 = l3.f;
                        File file3 = new File(f5, AbstractC5894mj.j(file2.getName(), ".zip"));
                        if (file3.exists()) {
                            file3.delete();
                        }
                        List<String> list3 = f4.m(h7).a;
                        if (!list3.isEmpty()) {
                            try {
                                ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file3), 8192));
                                try {
                                    for (String str4 : list3) {
                                        File file4 = new File(file2, str4);
                                        if (file4.isFile()) {
                                            zipOutputStream.putNextEntry(new ZipEntry(AbstractC1564Pa2.j0(h7, '/', h7) + "/" + str4));
                                            FileInputStream fileInputStream = new FileInputStream(file4);
                                            try {
                                                TX2.d(fileInputStream, zipOutputStream);
                                                PZ2.s(fileInputStream, null);
                                                zipOutputStream.closeEntry();
                                            } finally {
                                            }
                                        }
                                    }
                                    PZ2.s(zipOutputStream, null);
                                    file = file3;
                                } finally {
                                }
                            } catch (Throwable th) {
                                file = new RK1(th);
                            }
                            r15 = file instanceof RK1 ? null : file;
                        }
                    }
                    if (r15 == null) {
                        return AbstractC8195vw.s("success", "message", h7.concat(" ka zip nahi ban paya — folder khali to nahi hai?"), false);
                    }
                    try {
                        Uri d = FileProvider.d(context, context.getPackageName() + ".fileprovider", r15);
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("application/zip");
                        intent.putExtra("android.intent.extra.STREAM", d);
                        intent.putExtra("android.intent.extra.SUBJECT", r15.getName());
                        intent.addFlags(1);
                        context.startActivity(Intent.createChooser(intent, h7 + " bhejo").addFlags(268435456));
                        String str5 = h7 + " ka zip taiyaar hai (" + (r15.length() / 1024) + " KB) — share sheet khol diya, jahan bhejna hai chun lo.";
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("message", str5);
                        obj = jSONObject2;
                    } catch (Throwable th2) {
                        obj = new RK1(th2);
                    }
                    Throwable a4 = SK1.a(obj);
                    Object obj3 = obj;
                    if (a4 != null) {
                        obj3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Zip ban gaya hai yahan: ", r15.getAbsolutePath(), " — share sheet nahi khul payi."), true);
                    }
                    return (JSONObject) obj3;
                }
                break;
            case 1451442465:
                if (str.equals("github_pull")) {
                    return d(new C5645lj0(this, jSONObject, null), cs);
                }
                break;
            case 1626406112:
                if (str.equals("github_agent_edit")) {
                    return e(jSONObject, cs);
                }
                break;
            case 2035339102:
                if (str.equals("github_fetch")) {
                    return d(new C5895mj0(this, jSONObject, null), cs);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v4, types: [nj0, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(JSONObject jSONObject, CS cs) {
        C4142fj0 c4142fj0;
        int i;
        CS cs2;
        C6145nj0 c6145nj0;
        String str;
        String str2;
        List list;
        List list2;
        C6145nj0 c6145nj02;
        String str3;
        String str4;
        ?? r11;
        List list3;
        String str5;
        C6145nj0 c6145nj03;
        ?? r112;
        String str6;
        if (cs instanceof C4142fj0) {
            c4142fj0 = (C4142fj0) cs;
            int i2 = c4142fj0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4142fj0.W = i2 - Integer.MIN_VALUE;
                C4142fj0 c4142fj02 = c4142fj0;
                Object obj = c4142fj02.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4142fj02.W;
                if (i != 0) {
                    LX2.c(obj);
                    String h = h(jSONObject);
                    if (h == null) {
                        return g(jSONObject);
                    }
                    String k = AbstractC8195vw.k("task", jSONObject);
                    if (AbstractC2396Xa2.p(k)) {
                        return AbstractC8195vw.s("success", "message", "Kaam kya karna hai wo to batao.", false);
                    }
                    C9114zb2 c9114zb2 = this.b;
                    if (c9114zb2 == null || !c9114zb2.l()) {
                        return AbstractC8195vw.s("success", "message", "Coding sub-agent available nahi hai — Settings → Sub-agents me koi provider chalu karo, ya batao kya likhna hai aur main github_edit_file se khud kar deti hoon.", false);
                    }
                    LV lv = AbstractC7349sY.b;
                    cs2 = null;
                    C4894ij0 c4894ij0 = new C4894ij0(this, h, k, jSONObject, null);
                    c4142fj02.Q = this;
                    c4142fj02.R = h;
                    c4142fj02.S = k;
                    c4142fj02.W = 1;
                    Object h2 = KX2.h(lv, c4894ij0, c4142fj02);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6145nj0 = this;
                    str = h;
                    str2 = k;
                    obj = h2;
                } else if (i == 1) {
                    str2 = (String) c4142fj02.S;
                    str = c4142fj02.R;
                    c6145nj0 = c4142fj02.Q;
                    LX2.c(obj);
                    cs2 = null;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        List list4 = (List) c4142fj02.S;
                        String str7 = c4142fj02.R;
                        C6145nj0 c6145nj04 = c4142fj02.Q;
                        LX2.c(obj);
                        list3 = list4;
                        str5 = str7;
                        c6145nj03 = c6145nj04;
                        r112 = 0;
                        str6 = (String) obj;
                        if (str6 != null) {
                            return AbstractC8195vw.s("success", "message", "Sub-agent ne jawab nahi diya — thodi der me phir bolna.", false);
                        }
                        ArrayList b = AbstractC7483t5.b(str6);
                        if (b.isEmpty()) {
                            String obj2 = AbstractC1564Pa2.s0(str6).toString();
                            if (obj2.length() > 700) {
                                String p0 = AbstractC1564Pa2.p0(700, obj2);
                                int P = AbstractC1564Pa2.P(p0, '\n', 0, 6);
                                if (P > 350) {
                                    p0 = AbstractC1564Pa2.p0(P, p0);
                                }
                                obj2 = AbstractC3830eU.j(p0, "\n", "…(aur bhi hai)");
                            }
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Sub-agent ne koi edit block nahi bheja. Usne ye kaha:\n", obj2, "\n\nKaam aur specific batao, ya file ka naam de do."), false);
                        }
                        LV lv2 = AbstractC7349sY.b;
                        C4393gj0 c4393gj0 = new C4393gj0(c6145nj03, str5, list3, b, null);
                        c4142fj02.Q = r112;
                        c4142fj02.R = r112;
                        c4142fj02.S = r112;
                        c4142fj02.W = 4;
                        obj = KX2.h(lv2, c4393gj0, c4142fj02);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    list2 = c4142fj02.T;
                    str4 = (String) c4142fj02.S;
                    str3 = c4142fj02.R;
                    c6145nj02 = c4142fj02.Q;
                    LX2.c(obj);
                    r11 = 0;
                    C9114zb2 c9114zb22 = c6145nj02.b;
                    String j = AbstractC3830eU.j((String) obj, "\n\n=== KAAM ===\n", str4);
                    c4142fj02.Q = c6145nj02;
                    c4142fj02.R = str3;
                    c4142fj02.S = list2;
                    c4142fj02.T = r11;
                    c4142fj02.W = 3;
                    obj = C9114zb2.q(c9114zb22, g, j, c4142fj02);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    list3 = list2;
                    str5 = str3;
                    c6145nj03 = c6145nj02;
                    r112 = r11;
                    str6 = (String) obj;
                    if (str6 != null) {
                    }
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", "Is kaam ke liye kaunsi file chhedni hai wo pata nahi chala. File ka naam bata do (files parameter me), ya pehle github_local_files se dhoondh lo.", false);
                }
                LV lv3 = AbstractC7349sY.b;
                C4644hj0 c4644hj0 = new C4644hj0(c6145nj0, str, list, cs2);
                c4142fj02.Q = c6145nj0;
                c4142fj02.R = str;
                c4142fj02.S = str2;
                c4142fj02.T = list;
                c4142fj02.W = 2;
                Object h3 = KX2.h(lv3, c4644hj0, c4142fj02);
                if (h3 == enumC7579tT) {
                    return enumC7579tT;
                }
                String str8 = str2;
                list2 = list;
                obj = h3;
                c6145nj02 = c6145nj0;
                str3 = str;
                str4 = str8;
                r11 = cs2;
                C9114zb2 c9114zb222 = c6145nj02.b;
                String j2 = AbstractC3830eU.j((String) obj, "\n\n=== KAAM ===\n", str4);
                c4142fj02.Q = c6145nj02;
                c4142fj02.R = str3;
                c4142fj02.S = list2;
                c4142fj02.T = r11;
                c4142fj02.W = 3;
                obj = C9114zb2.q(c9114zb222, g, j2, c4142fj02);
                if (obj != enumC7579tT) {
                }
            }
        }
        c4142fj0 = new C4142fj0(this, cs);
        C4142fj0 c4142fj022 = c4142fj0;
        Object obj3 = c4142fj022.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4142fj022.W;
        if (i != 0) {
        }
        list = (List) obj3;
        if (!list.isEmpty()) {
        }
    }

    public final C3891ej0 f() {
        return (C3891ej0) this.c.getValue();
    }

    public final JSONObject g(JSONObject jSONObject) {
        List c = f().c();
        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", jSONObject.optString("repo"), "' phone pe download nahi hai. ", c.isEmpty() ? "Pehle github_clone_repo bolo." : AbstractC1815Rl1.g("Abhi ye hain: ", SK.R(c, ", ", null, null, C0551Fh0.Y, 30), ".")), false);
    }

    public final String h(JSONObject jSONObject) {
        Object obj;
        Object obj2;
        String t0 = AbstractC1564Pa2.t0(AbstractC8195vw.k("repo", jSONObject), '/');
        List c = f().c();
        ArrayList arrayList = new ArrayList(UK.t(c, 10));
        Iterator it = c.iterator();
        while (it.hasNext()) {
            arrayList.add(((C3390cj0) it.next()).a);
        }
        if (AbstractC2396Xa2.p(t0)) {
            return (String) SK.i0(arrayList);
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (AbstractC2396Xa2.o((String) obj2, t0)) {
                break;
            }
        }
        String str = (String) obj2;
        if (str != null) {
            return str;
        }
        String j0 = AbstractC1564Pa2.j0(t0, '/', t0);
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            String str2 = (String) next;
            if (AbstractC1564Pa2.j0(str2, '/', str2).equalsIgnoreCase(j0)) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }
}
