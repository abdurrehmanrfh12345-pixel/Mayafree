package defpackage;

import android.os.Environment;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: o10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6219o10 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C6469p10 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6219o10(String str, C6469p10 c6469p10, String str2, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c6469p10;
        this.T = str2;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6219o10) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6219o10(this.R, this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0059. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e8  */
    /* JADX WARN: Type inference failed for: r2v26, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v30, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v25 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        String str2;
        String str3;
        Object rk1;
        String str4;
        Object rk12;
        Object rk13;
        String str5;
        String str6;
        String str7;
        C3929es2 c3929es2;
        String str8;
        Object rk14;
        C2677Zt c2677Zt;
        ArrayList arrayList;
        C5744m71 c5744m71;
        Throwable th;
        Throwable th2;
        String str9;
        String str10;
        Object obj2;
        String str11;
        String str12;
        String g;
        Object rk15;
        YE1 ye1;
        String str13;
        String str14;
        Object rk16;
        C2677Zt c2677Zt2;
        ArrayList arrayList2;
        C5744m71 c5744m712;
        YE1 ye12;
        LX2.c(obj);
        String str15 = this.R;
        int hashCode = str15.hashCode();
        String str16 = "id";
        Object obj3 = "application/vnd.google-apps.folder";
        String str17 = this.T;
        C6469p10 c6469p10 = this.S;
        JSONObject jSONObject = this.U;
        switch (hashCode) {
            case -1922875400:
                str = "success";
                str2 = "message";
                if (str15.equals("drive_trash_file")) {
                    String string = jSONObject.getString("file_id");
                    C5744m71 c5744m713 = C6469p10.d;
                    c6469p10.getClass();
                    JSONObject h = c6469p10.h("PATCH", AbstractC3830eU.k("https://www.googleapis.com/drive/v3/files/", C6469p10.e(string), "?fields=", C6469p10.e("name")), str17, new JSONObject().put("trashed", true));
                    return h == null ? C6469p10.g(string) : AbstractC8195vw.s(str, str2, AbstractC1815Rl1.g("'", h.optString("name"), "' trash me daal diya — Drive ke Bin se 30 din tak wapas mil sakti hai."), true);
                }
                return AbstractC8195vw.s(str, str2, "Unknown tool: ".concat(str15), false);
            case -1804898769:
                str = "success";
                str2 = "message";
                if (str15.equals("drive_share_link")) {
                    String string2 = jSONObject.getString("file_id");
                    boolean optBoolean = jSONObject.optBoolean("confirmed", false);
                    C5744m71 c5744m714 = C6469p10.d;
                    c6469p10.getClass();
                    JSONObject f = c6469p10.f(AbstractC3830eU.k("https://www.googleapis.com/drive/v3/files/", C6469p10.e(string2), "?fields=", C6469p10.e("name,webViewLink")), str17);
                    if (f == null) {
                        return C6469p10.g(string2);
                    }
                    String optString = f.optString("name");
                    if (optBoolean && JT1.b("drive:anyone-with-link", string2)) {
                        return c6469p10.h("POST", AbstractC1815Rl1.g("https://www.googleapis.com/drive/v3/files/", C6469p10.e(string2), "/permissions"), str17, AbstractC8195vw.r("role", "reader", "type", "anyone")) == null ? AbstractC8195vw.s(str, str2, "Link nahi bana — ye file meri pahunch me nahi hai.", false) : AbstractC8195vw.s(str, str2, AbstractC3830eU.k("'", optString, "' ka link (jise bhi ye link mile, dekh sakta hai):\n", f.optString("webViewLink")), true);
                    }
                    JT1.e(JT1.a, "drive:anyone-with-link", string2);
                    StringBuilder sb = new StringBuilder("CONFIRM_REQUIRED — '");
                    sb.append(optString);
                    JSONObject s = AbstractC8195vw.s(str, str2, AbstractC5894mj.k("' abhi public NAHI hui. Ye link jise bhi milega wo file dekh payega. User se poochho \"'", optString, "' ko link se sabke liye khol dun?\" aur saaf 'haan' ke baad drive_share_link dobara chalao, same file_id, confirmed=true.", sb), false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s;
                    }
                    s.put("_reason", "needs_input");
                    return s;
                }
                return AbstractC8195vw.s(str, str2, "Unknown tool: ".concat(str15), false);
            case -1412983012:
                str = "success";
                str2 = "message";
                if (str15.equals("drive_create_folder")) {
                    String string3 = jSONObject.getString("name");
                    String optString2 = jSONObject.optString("parent_id");
                    C5744m71 c5744m715 = C6469p10.d;
                    c6469p10.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", string3);
                    jSONObject2.put("mimeType", obj3);
                    if (!AbstractC2396Xa2.p(optString2)) {
                        jSONObject2.put("parents", new JSONArray().put(optString2));
                    }
                    JSONObject h2 = c6469p10.h("POST", "https://www.googleapis.com/drive/v3/files?fields=".concat(C6469p10.e("id,name,webViewLink")), str17, jSONObject2);
                    return h2 == null ? AbstractC8195vw.s(str, str2, "Folder nahi ban paya.", false) : AbstractC8195vw.s(str, str2, AbstractC3830eU.k("Folder '", string3, "' ban gaya ✅ — id: ", h2.optString(str16)), true);
                }
                return AbstractC8195vw.s(str, str2, "Unknown tool: ".concat(str15), false);
            case 547041733:
                str = "success";
                str2 = "message";
                if (str15.equals("drive_upload_file")) {
                    String string4 = jSONObject.getString("path");
                    String optString3 = jSONObject.optString("name");
                    String optString4 = jSONObject.optString("folder_id");
                    C5744m71 c5744m716 = C6469p10.d;
                    c6469p10.getClass();
                    File file = new File(string4);
                    try {
                        rk1 = file.getCanonicalPath();
                        str3 = "https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart&fields=id,name,webViewLink";
                    } catch (Throwable th3) {
                        str3 = "https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart&fields=id,name,webViewLink";
                        rk1 = new RK1(th3);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = string4;
                    }
                    String str18 = (String) rk1;
                    C5040jJ0 c5040jJ0 = new C5040jJ0();
                    try {
                        rk12 = Environment.getExternalStorageDirectory().getCanonicalPath();
                        str4 = "; charset=utf-8";
                    } catch (Throwable th4) {
                        str4 = "; charset=utf-8";
                        rk12 = new RK1(th4);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    String str19 = (String) rk12;
                    if (str19 != null) {
                        c5040jJ0.add(str19);
                    }
                    c5040jJ0.add("/storage");
                    try {
                        File externalFilesDir = c6469p10.a.getExternalFilesDir(null);
                        rk13 = externalFilesDir != null ? externalFilesDir.getCanonicalPath() : null;
                    } catch (Throwable th5) {
                        rk13 = new RK1(th5);
                    }
                    if (rk13 instanceof RK1) {
                        rk13 = null;
                    }
                    String str20 = (String) rk13;
                    if (str20 != null) {
                        c5040jJ0.add(str20);
                    }
                    C5040jJ0 e = AbstractC4716i03.e(c5040jJ0);
                    String obj4 = AbstractC1564Pa2.s0(str18).toString();
                    boolean u = AbstractC2396Xa2.u(obj4, "/", false);
                    C3929es2 c3929es22 = C3929es2.b;
                    C3929es2 c3929es23 = C3929es2.c;
                    C3929es2 c3929es24 = C3929es2.a;
                    if (u) {
                        str5 = optString4;
                        str6 = "parents";
                        str7 = "name";
                        List d0 = AbstractC1564Pa2.d0(obj4, new char[]{'/'}, 0, 6);
                        if (!d0.isEmpty()) {
                            Iterator it = d0.iterator();
                            while (it.hasNext()) {
                                if (TX2.b((String) it.next(), "..")) {
                                    c3929es2 = c3929es22;
                                }
                            }
                        }
                        if (!e.isEmpty()) {
                            ?? r3 = 0;
                            ListIterator listIterator = e.listIterator(0);
                            while (true) {
                                C7910un0 c7910un0 = (C7910un0) listIterator;
                                if (c7910un0.hasNext()) {
                                    String str21 = (String) c7910un0.next();
                                    ListIterator listIterator2 = listIterator;
                                    char[] cArr = new char[1];
                                    cArr[r3] = '/';
                                    String v0 = AbstractC1564Pa2.v0(str21, cArr);
                                    if (v0.length() <= 0 || (!obj4.equals(v0) && !AbstractC2396Xa2.u(obj4, v0.concat("/"), r3))) {
                                        listIterator = listIterator2;
                                        r3 = 0;
                                    }
                                }
                            }
                            c3929es2 = c3929es24;
                        }
                        c3929es2 = c3929es23;
                    } else {
                        str5 = optString4;
                        str6 = "parents";
                        c3929es2 = c3929es22;
                        str7 = "name";
                    }
                    if (!c3929es2.equals(c3929es24)) {
                        if (c3929es2.equals(c3929es22)) {
                            JSONObject s2 = AbstractC8195vw.s(str, str2, AbstractC1815Rl1.g("'", string4, "' poora (absolute) path nahi lag raha — /storage/emulated/0/... jaisa path do."), false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s2;
                            }
                            s2.put("_reason", "needs_input");
                            return s2;
                        }
                        if (c3929es2.equals(c3929es23)) {
                            JSONObject s3 = AbstractC8195vw.s(str, str2, AbstractC1815Rl1.g("'", string4, "' phone ke private/system data me hai — wahan se file upload nahi karungi. Sirf shared storage (Downloads, DCIM, Documents, Pictures) ya Maya ke exports wali files bhej sakti hoon."), false);
                            if (AbstractC2396Xa2.p("blocked_by_policy")) {
                                return s3;
                            }
                            s3.put("_reason", "blocked_by_policy");
                            return s3;
                        }
                    }
                    if (!file.exists() || !file.isFile()) {
                        JSONObject s4 = AbstractC8195vw.s(str, str2, AbstractC1815Rl1.g("'", string4, "' pe koi file nahi hai."), false);
                        if (AbstractC2396Xa2.p("not_found")) {
                            return s4;
                        }
                        s4.put("_reason", "not_found");
                        return s4;
                    }
                    ?? jSONObject3 = new JSONObject();
                    if (AbstractC2396Xa2.p(optString3)) {
                        optString3 = file.getName();
                    }
                    String str22 = str7;
                    jSONObject3.put(str22, optString3);
                    if (!AbstractC2396Xa2.p(str5)) {
                        jSONObject3.put(str6, new JSONArray().put(str5));
                    }
                    try {
                        String uuid = UUID.randomUUID().toString();
                        c2677Zt = new C2677Zt(uuid.getBytes(GC.a));
                        c2677Zt.P = uuid;
                        C5744m71 c5744m717 = C2866ad1.f;
                        arrayList = new ArrayList();
                        c5744m71 = C6469p10.e;
                        try {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        str8 = str2;
                        optString3 = jSONObject3;
                    }
                    if (!TX2.b(c5744m71.b, "multipart")) {
                        throw new IllegalArgumentException(("multipart != " + c5744m71).toString());
                    }
                    String jSONObject4 = jSONObject3.toString();
                    C5744m71 c5744m718 = C6469p10.d;
                    Charset charset = GC.a;
                    if (c5744m718 != null) {
                        Charset a = c5744m718.a(null);
                        if (a == null) {
                            Pattern pattern = C5744m71.d;
                            c5744m718 = AbstractC7583tU.d(c5744m718 + str4);
                        } else {
                            charset = a;
                        }
                    }
                    byte[] bytes = jSONObject4.getBytes(charset);
                    int length = bytes.length;
                    str8 = str2;
                    optString3 = jSONObject3;
                    try {
                        AbstractC1013Js2.c(bytes.length, 0, length);
                        RJ1 rj1 = new RJ1(c5744m718, length, bytes, 0);
                        Object obj5 = null;
                        try {
                            arrayList.add(new C2611Zc1(null, rj1));
                            Pattern pattern2 = C5744m71.d;
                            obj5 = null;
                            arrayList.add(new C2611Zc1(null, new QJ1(AbstractC7583tU.c("application/octet-stream"), file)));
                        } catch (Throwable th8) {
                            th = th8;
                            jSONObject3 = obj5;
                            rk14 = new RK1(th);
                            Throwable th9 = jSONObject3;
                            JSONObject jSONObject5 = (JSONObject) (!(rk14 instanceof RK1) ? th9 : rk14);
                            if (jSONObject5 != null) {
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        jSONObject3 = 0;
                        rk14 = new RK1(th);
                        Throwable th92 = jSONObject3;
                        JSONObject jSONObject52 = (JSONObject) (!(rk14 instanceof RK1) ? th92 : rk14);
                        if (jSONObject52 != null) {
                        }
                    }
                    if (!(!arrayList.isEmpty())) {
                        throw new IllegalStateException("Multipart body must have at least one part.".toString());
                    }
                    C2866ad1 c2866ad1 = new C2866ad1(c2677Zt, c5744m71, AbstractC1013Js2.x(arrayList));
                    C0868Ii1 c0868Ii1 = c6469p10.b;
                    OJ1 d = C6469p10.d(str3, str17);
                    d.d("POST", c2866ad1);
                    JK1 f2 = c0868Ii1.b(d.a()).f();
                    try {
                        if (f2.c()) {
                            YE1 ye13 = f2.T;
                            if (ye13 != null) {
                                try {
                                    rk14 = new JSONObject(ye13.y());
                                    th2 = null;
                                    JSONObject jSONObject522 = (JSONObject) (!(rk14 instanceof RK1) ? th92 : rk14);
                                    return jSONObject522 != null ? AbstractC8195vw.s(str, str8, "Upload fail ho gaya.", false) : AbstractC8195vw.s(str, str8, AbstractC3830eU.j(optString3.optString(str22), " Drive pe upload ho gaya ✅\n", jSONObject522.optString("webViewLink")), true);
                                } catch (Throwable th11) {
                                    th = th11;
                                    jSONObject3 = 0;
                                    try {
                                        throw th;
                                    } finally {
                                        PZ2.s(f2, th);
                                    }
                                }
                            }
                        }
                        th2 = null;
                        rk14 = null;
                        JSONObject jSONObject5222 = (JSONObject) (!(rk14 instanceof RK1) ? th92 : rk14);
                        if (jSONObject5222 != null) {
                        }
                    } catch (Throwable th12) {
                        jSONObject3 = 0;
                        th = th12;
                    }
                }
                return AbstractC8195vw.s(str, str2, "Unknown tool: ".concat(str15), false);
            case 678666603:
                str9 = "success";
                str10 = "message";
                if (str15.equals("drive_list_files")) {
                    String optString5 = jSONObject.optString("query");
                    String optString6 = jSONObject.optString("folder_id");
                    C5744m71 c5744m719 = C6469p10.d;
                    c6469p10.getClass();
                    ArrayList o = TK.o("trashed = false");
                    if (!AbstractC2396Xa2.p(optString5)) {
                        o.add("name contains '" + AbstractC2396Xa2.s(optString5, "'", "\\'", false) + "'");
                    }
                    if (!AbstractC2396Xa2.p(optString6)) {
                        o.add("'" + AbstractC2396Xa2.s(optString6, "'", "\\'", false) + "' in parents");
                    }
                    JSONObject f3 = c6469p10.f("https://www.googleapis.com/drive/v3/files?".concat(SK.R(TK.m("q=".concat(C6469p10.e(SK.R(o, " and ", null, null, null, 62))), "fields=".concat(C6469p10.e("files(id,name,mimeType,modifiedTime,webViewLink)")), "orderBy=".concat(C6469p10.e("modifiedTime desc")), "pageSize=50"), "&", null, null, null, 62)), str17);
                    if (f3 == null) {
                        return AbstractC8195vw.s(str9, str10, "Drive se jawab nahi aaya.", false);
                    }
                    JSONArray optJSONArray = f3.optJSONArray("files");
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    if (optJSONArray.length() == 0) {
                        return AbstractC8195vw.s(str9, str10, AbstractC2396Xa2.p(optString5) ? "Abhi meri pahunch me koi file nahi hai. Settings → Connectors → Google Drive me 'Pick more files' se files chuno, tabhi main unhe dekh paungi." : AbstractC1815Rl1.g("'", optString5, "' meri pahunch wali files me nahi mili. Ho sakta hai woh file tumne mujhe di hi na ho — Connectors se pick kar do."), false);
                    }
                    C5040jJ0 c5040jJ02 = new C5040jJ0();
                    int length2 = optJSONArray.length();
                    int i = 0;
                    while (i < length2) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        if (optJSONObject == null) {
                            str12 = str16;
                            obj2 = obj3;
                        } else {
                            String optString7 = optJSONObject.optString("name");
                            String optString8 = optJSONObject.optString("mimeType");
                            int hashCode2 = optString8.hashCode();
                            if (hashCode2 != -2035614749) {
                                if (hashCode2 == -1184200201) {
                                    obj2 = obj3;
                                    if (optString8.equals(obj2)) {
                                        str11 = " [folder]";
                                        str12 = str16;
                                    }
                                } else if (hashCode2 == 717553764 && optString8.equals("application/vnd.google-apps.document")) {
                                    str11 = " [doc]";
                                    str12 = str16;
                                    obj2 = obj3;
                                } else {
                                    obj2 = obj3;
                                }
                                str11 = "";
                                str12 = str16;
                            } else {
                                obj2 = obj3;
                                if (optString8.equals("application/vnd.google-apps.spreadsheet")) {
                                    str11 = " [sheet]";
                                    str12 = str16;
                                }
                                str11 = "";
                                str12 = str16;
                            }
                            c5040jJ02.add(optString7 + str11 + " — id: " + optJSONObject.optString(str12));
                        }
                        i++;
                        obj3 = obj2;
                        str16 = str12;
                    }
                    return AbstractC8195vw.s(str9, str10, "Drive files:\n".concat(SK.R(AbstractC4716i03.e(c5040jJ02), "\n", null, null, null, 62)), true);
                }
                str = str9;
                str2 = str10;
                return AbstractC8195vw.s(str, str2, "Unknown tool: ".concat(str15), false);
            case 825266704:
                str9 = "success";
                str10 = "message";
                if (str15.equals("drive_read_file")) {
                    String string5 = jSONObject.getString("file_id");
                    C5744m71 c5744m7110 = C6469p10.d;
                    c6469p10.getClass();
                    JSONObject f4 = c6469p10.f(AbstractC3830eU.k("https://www.googleapis.com/drive/v3/files/", C6469p10.e(string5), "?fields=", C6469p10.e("name,mimeType")), str17);
                    if (f4 == null) {
                        return C6469p10.g(string5);
                    }
                    String optString9 = f4.optString("mimeType");
                    if (AbstractC2396Xa2.u(optString9, "application/vnd.google-apps", false)) {
                        g = AbstractC3830eU.k("https://www.googleapis.com/drive/v3/files/", C6469p10.e(string5), "/export?mimeType=", C6469p10.e(AbstractC2396Xa2.m(optString9, ".spreadsheet", false) ? "text/csv" : "text/plain"));
                    } else {
                        g = AbstractC1815Rl1.g("https://www.googleapis.com/drive/v3/files/", C6469p10.e(string5), "?alt=media");
                    }
                    try {
                        JK1 f5 = c6469p10.b.b(C6469p10.d(g, str17).a()).f();
                        try {
                            rk15 = (f5.c() && (ye1 = f5.T) != null) ? ye1.y() : null;
                            PZ2.s(f5, null);
                        } finally {
                        }
                    } catch (Throwable th13) {
                        rk15 = new RK1(th13);
                    }
                    String str23 = (String) (rk15 instanceof RK1 ? null : rk15);
                    return str23 == null ? AbstractC8195vw.s(str9, str10, AbstractC1815Rl1.g("'", f4.optString("name"), "' padhi nahi ja saki — shayad binary file hai."), false) : AbstractC8195vw.s(str9, str10, AbstractC3830eU.j(f4.optString("name"), ":\n\n", AbstractC1564Pa2.p0(20000, str23)), true);
                }
                str = str9;
                str2 = str10;
                return AbstractC8195vw.s(str, str2, "Unknown tool: ".concat(str15), false);
            case 1352841546:
                if (str15.equals("drive_create_doc")) {
                    String string6 = jSONObject.getString("name");
                    String string7 = jSONObject.getString("content");
                    String optString10 = jSONObject.optString("folder_id");
                    boolean optBoolean2 = jSONObject.optBoolean("as_google_doc", true);
                    C5744m71 c5744m7111 = C6469p10.d;
                    c6469p10.getClass();
                    if (AbstractC2396Xa2.p(string7)) {
                        JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", string6, "' ke liye 'content' khaali aaya — khaali document nahi banaungi. Poora text bhejo (multi-line ho to run_tool me text_arg='content' + text)."), false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s5;
                        }
                        s5.put("_reason", "needs_input");
                        return s5;
                    }
                    JSONObject k = AT0.k("name", string6);
                    if (optBoolean2) {
                        k.put("mimeType", "application/vnd.google-apps.document");
                    }
                    if (!AbstractC2396Xa2.p(optString10)) {
                        k.put("parents", new JSONArray().put(optString10));
                    }
                    Charset charset2 = GC.a;
                    byte[] bytes2 = string7.getBytes(charset2);
                    try {
                        String uuid2 = UUID.randomUUID().toString();
                        c2677Zt2 = new C2677Zt(uuid2.getBytes(GC.a));
                        c2677Zt2.P = uuid2;
                        C5744m71 c5744m7112 = C2866ad1.f;
                        arrayList2 = new ArrayList();
                        c5744m712 = C6469p10.e;
                        try {
                        } catch (Throwable th14) {
                            th = th14;
                            rk16 = new RK1(th);
                            JSONObject jSONObject6 = (JSONObject) (!(rk16 instanceof RK1) ? null : rk16);
                            if (jSONObject6 != null) {
                            }
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        str13 = "success";
                        str14 = "message";
                    }
                    if (!TX2.b(c5744m712.b, "multipart")) {
                        throw new IllegalArgumentException(("multipart != " + c5744m712).toString());
                    }
                    String jSONObject7 = k.toString();
                    C5744m71 c5744m7113 = C6469p10.d;
                    if (c5744m7113 != null) {
                        Pattern pattern3 = C5744m71.d;
                        Charset a2 = c5744m7113.a(null);
                        if (a2 == null) {
                            c5744m7113 = AbstractC7583tU.d(c5744m7113 + "; charset=utf-8");
                        } else {
                            charset2 = a2;
                        }
                    }
                    byte[] bytes3 = jSONObject7.getBytes(charset2);
                    int length3 = bytes3.length;
                    str13 = "success";
                    str14 = "message";
                    long j = 0;
                    AbstractC1013Js2.c(bytes3.length, j, length3);
                    arrayList2.add(new C2611Zc1(null, new RJ1(c5744m7113, length3, bytes3, 0)));
                    Pattern pattern4 = C5744m71.d;
                    C5744m71 c = AbstractC7583tU.c("text/plain");
                    int length4 = bytes2.length;
                    AbstractC1013Js2.c(bytes2.length, j, length4);
                    arrayList2.add(new C2611Zc1(null, new RJ1(c, length4, bytes2, 0)));
                    if (!(!arrayList2.isEmpty())) {
                        throw new IllegalStateException("Multipart body must have at least one part.".toString());
                    }
                    C2866ad1 c2866ad12 = new C2866ad1(c2677Zt2, c5744m712, AbstractC1013Js2.x(arrayList2));
                    C0868Ii1 c0868Ii12 = c6469p10.b;
                    OJ1 d2 = C6469p10.d("https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart&fields=id,name,webViewLink", str17);
                    d2.d("POST", c2866ad12);
                    JK1 f6 = c0868Ii12.b(d2.a()).f();
                    try {
                        rk16 = (f6.c() && (ye12 = f6.T) != null) ? new JSONObject(ye12.y()) : null;
                        PZ2.s(f6, null);
                        JSONObject jSONObject62 = (JSONObject) (!(rk16 instanceof RK1) ? null : rk16);
                        return jSONObject62 != null ? AbstractC8195vw.s(str13, str14, "Drive pe file nahi ban paayi.", false) : AbstractC8195vw.s(str13, str14, AbstractC3830eU.k("'", string6, "' Drive pe save ho gaya ✅\n", jSONObject62.optString("webViewLink")), true);
                    } finally {
                    }
                }
                break;
            default:
                str = "success";
                str2 = "message";
                return AbstractC8195vw.s(str, str2, "Unknown tool: ".concat(str15), false);
        }
    }
}
