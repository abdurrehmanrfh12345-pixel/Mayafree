package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: Nv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1438Nv0 implements InterfaceC6659pm2 {
    public final Context a;
    public final C1742Qt0 b;
    public final C4493h71 c;
    public final C0391Dt0 d;
    public final C4625he1 e;
    public C1954Su0 f;
    public final C4625he1 g;
    public C1954Su0 h;
    public final List i;
    public final C0021Ae2 j;

    public C1438Nv0(Context context, C1742Qt0 c1742Qt0) {
        this.a = context;
        this.b = c1742Qt0;
        this.c = new C4493h71(context);
        this.d = new C0391Dt0(context, c1742Qt0);
        C1538Ou0 c1538Ou0 = C1538Ou0.a;
        KX2.d(C1538Ou0.b, null, 0, new C1226Lu0(null, context.getApplicationContext(), true), 3);
        this.e = SN2.a();
        this.g = SN2.a();
        this.i = TK.m("generate_image", "generate_quote_image", "get_image_setup", "edit_photo");
        this.j = new C0021Ae2(new C8461x(this, 28));
    }

    public static final C2058Tu0 d(C1438Nv0 c1438Nv0, byte[] bArr) {
        Bitmap bitmap;
        c1438Nv0.getClass();
        try {
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        try {
            byte[] b = RU2.b(bitmap);
            if (b == null || width <= 0 || height <= 0) {
                return null;
            }
            return new C2058Tu0(b, new C6216o02(width, height, "custom", AbstractC3637di0.k(width, height, "Edited ", "x")));
        } finally {
            bitmap.recycle();
        }
    }

    public static final FI1 e(C1438Nv0 c1438Nv0) {
        Object rk1;
        c1438Nv0.getClass();
        C0021Ae2 c0021Ae2 = c1438Nv0.j;
        try {
            String string = ((SharedPreferences) c0021Ae2.getValue()).getString("left_day", "");
            if (string == null) {
                string = "";
            }
            String string2 = ((SharedPreferences) c0021Ae2.getValue()).getString("upsell_day", "");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = ((SharedPreferences) c0021Ae2.getValue()).getString("limit_day", "");
            if (string3 == null) {
                string3 = "";
            }
            rk1 = new FI1(string, string2, string3);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object fi1 = new FI1("", "", "");
        if (rk1 instanceof RK1) {
            rk1 = fi1;
        }
        return (FI1) rk1;
    }

    public static void l(C1438Nv0 c1438Nv0, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        c1438Nv0.getClass();
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) c1438Nv0.j.getValue()).edit();
            if (str != null) {
                edit.putString("left_day", str);
            }
            if (str2 != null) {
                edit.putString("upsell_day", str2);
            }
            if (str3 != null) {
                edit.putString("limit_day", str3);
            }
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public static String m(C8184vt0 c8184vt0, String str) {
        String str2;
        String str3;
        int C = AbstractC8195vw.C(c8184vt0.a);
        if (C == 0) {
            return "Photo edit NAHI hui: is phone pe iska koi raasta nahi mila — na Gemini/ChatGPT app, na meri apni photo service, na apni image key. User ko teen raaste batao: Play Store se Gemini app (free) install karo; ya Pro Max lo (photo meri apni service pe edit hoti hai, seedhi gallery me); ya Settings → Optional → Image generation me Gemini image key daalo.";
        }
        String str4 = c8184vt0.b;
        if (C == 1) {
            return AT0.i("'", str, "' photo ki tarah khul nahi payi (", str4, ") — edit NAHI hua.");
        }
        if (C == 2) {
            str2 = "Photo edit NAHI hui — image provider ne mana kar diya: ";
            str3 = ". User ko yahi batao; alag tarah se maangne pe ho sakta hai. Isi photo ko isi baat ke liye kahin aur mat bhejo.";
        } else if (C == 3) {
            str2 = "Photo edit NAHI hui — image provider abhi rate limit pe hai (";
            str3 = "). Ek-do minute baad dobara try karo.";
        } else if (C == 4) {
            str2 = "Photo edit NAHI hui — image provider tak pahunch nahi payi, internet check karo (";
            str3 = ").";
        } else {
            if (C != 5) {
                throw new RuntimeException();
            }
            str2 = "Photo edit NAHI hui — ";
            str3 = ". Key ya model ka masla ho to Settings → Optional → Image generation, ya Settings → Voice engine ki OpenRouter key check karo.";
        }
        return AbstractC1815Rl1.g(str2, str4, str3);
    }

    public static JSONObject n(String str, JSONObject jSONObject) {
        boolean optBoolean = jSONObject.optBoolean("success");
        String obj = AbstractC1564Pa2.s0(str + " " + jSONObject.optString("message")).toString();
        String optString = jSONObject.optString("_reason");
        if (AbstractC2396Xa2.p(optString)) {
            optString = null;
        }
        JSONObject s = AbstractC8195vw.s("success", "message", obj, optBoolean);
        if (optString != null && !AbstractC2396Xa2.p(optString)) {
            s.put("_reason", optString);
        }
        return s;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.i;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("generate_image"), C0573Fm2.a("generate_quote_image"), C0573Fm2.a("get_image_setup"), C0573Fm2.a("edit_photo"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        int i = 0;
        switch (str.hashCode()) {
            case -2015699011:
                if (str.equals("edit_photo")) {
                    return g(jSONObject, cs);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case -1777043951:
                if (str.equals("generate_image")) {
                    if (jSONObject.optBoolean("premium", false)) {
                        return o(cs);
                    }
                    String k = AbstractC8195vw.k("prompt", jSONObject);
                    String k2 = AbstractC8195vw.k("size", jSONObject);
                    if (AbstractC2396Xa2.p(k2)) {
                        k2 = AbstractC8195vw.k("orientation", jSONObject);
                    }
                    return h(k, k2, cs);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case -1385993714:
                if (str.equals("generate_quote_image")) {
                    return q(jSONObject, cs);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            case -937217232:
                if (str.equals("get_image_setup")) {
                    ArrayList j = this.b.j();
                    if (j.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Apni koi image key set nahi hai. Pro Max pe photo meri apni service se banti hai (seedhi gallery me), warna Gemini ya ChatGPT app me. Apni key Settings → Optional → Image generation me daal sakte ho.", true);
                    }
                    ArrayList arrayList = new ArrayList(UK.t(j, 10));
                    Iterator it = j.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            TK.s();
                            throw null;
                        }
                        C5188ju0 c5188ju0 = (C5188ju0) next;
                        arrayList.add(i2 + ". " + c5188ju0.b + " (" + c5188ju0.c + (AbstractC2396Xa2.p(c5188ju0.a()) ^ true ? ", ".concat(c5188ju0.a()) : "") + ")");
                        i = i2;
                    }
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye providers set hain, isi order me try karti hoon: ", SK.R(arrayList, "; ", null, null, null, 62), ". Ye na chalein to: Pro Max pe photo meri apni service se banti hai (seedhi gallery me), warna Gemini ya ChatGPT app me. Badalna ho to Settings → Optional → Image generation."), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, C6216o02 c6216o02, String str2, String str3, String str4, String str5, String str6, CS cs) {
        C2474Xu0 c2474Xu0;
        int i;
        String sb;
        C0573Fm2 c0573Fm2;
        int i2;
        if (cs instanceof C2474Xu0) {
            c2474Xu0 = (C2474Xu0) cs;
            int i3 = c2474Xu0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2474Xu0.V = i3 - Integer.MIN_VALUE;
                Object obj = c2474Xu0.T;
                Object obj2 = EnumC7579tT.N;
                i = c2474Xu0.V;
                if (i != 0) {
                    LX2.c(obj);
                    C1850Ru0.a.b(str, "edit: ".concat(AbstractC1564Pa2.p0(60, str4)), c6216o02);
                    String a = c6216o02.a();
                    String concat = str6.length() > 0 ? " ".concat(str6) : "";
                    StringBuilder o = AbstractC8195vw.o("Photo edit ho gayi aur NAYI file ban ke gallery me save ho gayi (original waisi ki waisi hai) — '", str3, "' ko edit kiya, ", str2, " se, ");
                    AbstractC3637di0.o(o, a, ".", concat, " Bhejni ho to whatsapp_send_file, post karni ho to post_photo_to_social ko yahi path do. Path: ");
                    o.append(str);
                    sb = o.toString();
                    this.f = new C1954Su0(str5, sb, System.currentTimeMillis());
                    c0573Fm2 = C0573Fm2.a;
                    c2474Xu0.Q = c0573Fm2;
                    c2474Xu0.R = sb;
                    c2474Xu0.S = 1;
                    c2474Xu0.V = 1;
                    obj = t(str, c2474Xu0);
                    if (obj == obj2) {
                        return obj2;
                    }
                    i2 = 1;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c2474Xu0.S;
                    sb = c2474Xu0.R;
                    c0573Fm2 = c2474Xu0.Q;
                    LX2.c(obj);
                }
                return C0573Fm2.c(c0573Fm2, i2 != 0, sb + obj);
            }
        }
        c2474Xu0 = new C2474Xu0(this, cs);
        Object obj3 = c2474Xu0.T;
        Object obj22 = EnumC7579tT.N;
        i = c2474Xu0.V;
        if (i != 0) {
        }
        if (i2 != 0) {
        }
        return C0573Fm2.c(c0573Fm2, i2 != 0, sb + obj3);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0036. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00cf: MOVE (r4 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:271:0x00cf */
    /* JADX WARN: Removed duplicated region for block: B:103:0x048e A[Catch: all -> 0x048c, TryCatch #2 {all -> 0x048c, blocks: (B:96:0x0454, B:98:0x0458, B:102:0x0481, B:103:0x048e, B:105:0x0498), top: B:95:0x0454 }] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03ff A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00ce, blocks: (B:92:0x00b7, B:114:0x00e8, B:116:0x03fb, B:118:0x03ff, B:121:0x0429, B:122:0x0430, B:126:0x0378, B:128:0x0396, B:130:0x039e, B:134:0x03b5, B:135:0x03d8), top: B:8:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0430 A[Catch: all -> 0x00ce, TRY_LEAVE, TryCatch #4 {all -> 0x00ce, blocks: (B:92:0x00b7, B:114:0x00e8, B:116:0x03fb, B:118:0x03ff, B:121:0x0429, B:122:0x0430, B:126:0x0378, B:128:0x0396, B:130:0x039e, B:134:0x03b5, B:135:0x03d8), top: B:8:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0396 A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00ce, blocks: (B:92:0x00b7, B:114:0x00e8, B:116:0x03fb, B:118:0x03ff, B:121:0x0429, B:122:0x0430, B:126:0x0378, B:128:0x0396, B:130:0x039e, B:134:0x03b5, B:135:0x03d8), top: B:8:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03b5 A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00ce, blocks: (B:92:0x00b7, B:114:0x00e8, B:116:0x03fb, B:118:0x03ff, B:121:0x0429, B:122:0x0430, B:126:0x0378, B:128:0x0396, B:130:0x039e, B:134:0x03b5, B:135:0x03d8), top: B:8:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0606 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:15:0x05fb, B:17:0x05fe, B:23:0x0606, B:25:0x0061, B:26:0x05d8, B:28:0x006b, B:29:0x0505), top: B:8:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x04da A[Catch: all -> 0x050b, TRY_LEAVE, TryCatch #1 {all -> 0x050b, blocks: (B:35:0x04d4, B:37:0x04da, B:41:0x050f, B:43:0x0517, B:45:0x051b, B:47:0x0523, B:50:0x05a9, B:52:0x05b5, B:56:0x05dc, B:60:0x054d, B:73:0x0573, B:74:0x0578, B:77:0x0581, B:81:0x0594), top: B:34:0x04d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x050f A[Catch: all -> 0x050b, TRY_ENTER, TryCatch #1 {all -> 0x050b, blocks: (B:35:0x04d4, B:37:0x04da, B:41:0x050f, B:43:0x0517, B:45:0x051b, B:47:0x0523, B:50:0x05a9, B:52:0x05b5, B:56:0x05dc, B:60:0x054d, B:73:0x0573, B:74:0x0578, B:77:0x0581, B:81:0x0594), top: B:34:0x04d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x05b5 A[Catch: all -> 0x050b, TRY_LEAVE, TryCatch #1 {all -> 0x050b, blocks: (B:35:0x04d4, B:37:0x04da, B:41:0x050f, B:43:0x0517, B:45:0x051b, B:47:0x0523, B:50:0x05a9, B:52:0x05b5, B:56:0x05dc, B:60:0x054d, B:73:0x0573, B:74:0x0578, B:77:0x0581, B:81:0x0594), top: B:34:0x04d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05dc A[Catch: all -> 0x050b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x050b, blocks: (B:35:0x04d4, B:37:0x04da, B:41:0x050f, B:43:0x0517, B:45:0x051b, B:47:0x0523, B:50:0x05a9, B:52:0x05b5, B:56:0x05dc, B:60:0x054d, B:73:0x0573, B:74:0x0578, B:77:0x0581, B:81:0x0594), top: B:34:0x04d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0458 A[Catch: all -> 0x048c, TryCatch #2 {all -> 0x048c, blocks: (B:96:0x0454, B:98:0x0458, B:102:0x0481, B:103:0x048e, B:105:0x0498), top: B:95:0x0454 }] */
    /* JADX WARN: Type inference failed for: r0v31, types: [ee1] */
    /* JADX WARN: Type inference failed for: r3v53, types: [ee1] */
    /* JADX WARN: Type inference failed for: r3v59, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(JSONObject jSONObject, CS cs) {
        C2578Yu0 c2578Yu0;
        Object obj;
        int i;
        Object obj2;
        String h;
        B20 b20;
        AbstractC0084Au1 c8939yu1;
        AbstractC0084Au1 c8689xu1;
        int l;
        C1438Nv0 c1438Nv0;
        List list;
        String str;
        Object obj3;
        C1438Nv0 c1438Nv02;
        String str2;
        AbstractC2370Wu0 abstractC2370Wu0;
        C4242g71 c4242g71;
        C4625he1 c4625he1;
        String str3;
        C1954Su0 c1954Su0;
        String str4;
        Object h2;
        List list2;
        JSONObject jSONObject2;
        C4625he1 c4625he12;
        byte[] bArr;
        String str5;
        String str6;
        C4625he1 c4625he13;
        C4242g71 c4242g712;
        C9184zt0 c9184zt0;
        B20 b202;
        String str7;
        String str8;
        String str9;
        InterfaceC3872ee1 interfaceC3872ee1;
        C1438Nv0 c1438Nv03;
        String str10;
        List list3;
        C9184zt0 c9184zt02;
        InterfaceC3872ee1 interfaceC3872ee12;
        C1438Nv0 c1438Nv04;
        InterfaceC3872ee1 interfaceC3872ee13;
        String str11;
        AbstractC8934yt0 abstractC8934yt0;
        JSONObject jSONObject3;
        try {
            try {
                if (cs instanceof C2578Yu0) {
                    c2578Yu0 = (C2578Yu0) cs;
                    int i2 = c2578Yu0.b0;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c2578Yu0.b0 = i2 - Integer.MIN_VALUE;
                        C2578Yu0 c2578Yu02 = c2578Yu0;
                        Object obj4 = c2578Yu02.Z;
                        obj = EnumC7579tT.N;
                        i = c2578Yu02.b0;
                        B20 b203 = B20.N;
                        String str12 = "error";
                        switch (i) {
                            case 0:
                                h = AT0.h(obj4, jSONObject, "instruction");
                                if (AbstractC2396Xa2.p(h)) {
                                    JSONObject s = AbstractC8195vw.s("success", "message", "Photo me kya badalna hai wo to batao — background, style, ya kuch hatana?", false);
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                        s.put("_reason", "needs_input");
                                    }
                                    return s;
                                }
                                if (!this.c.d()) {
                                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Gallery/files ki permission OFF hai — Settings > Permissions me 'Gallery & files' allow kar do, phir photo edit kar dungi 🥺.", false);
                                    if (!AbstractC2396Xa2.p("needs_permission")) {
                                        s2.put("_reason", "needs_permission");
                                    }
                                    return s2;
                                }
                                Set set = AbstractC0084Au1.a;
                                String optString = jSONObject.optString("photo");
                                String optString2 = jSONObject.optString("person");
                                b20 = b203;
                                String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(optString).toString(), '\"', '\'');
                                String obj5 = AbstractC1564Pa2.s0(optString2).toString();
                                if (t0.length() > 0) {
                                    if (V61.b(t0)) {
                                        c8689xu1 = new C9189zu1(t0);
                                    } else if (V61.c(t0)) {
                                        c8689xu1 = new C8189vu1(t0);
                                    } else if (V61.c.contains(V61.a(t0))) {
                                        c8689xu1 = new C8689xu1(t0);
                                    }
                                    l = BU2.l(jSONObject.optInt("pick", 1), 1, 20);
                                    LV lv = AbstractC7349sY.b;
                                    C3438cv0 c3438cv0 = new C3438cv0(this, null);
                                    c2578Yu02.Q = this;
                                    c2578Yu02.R = h;
                                    c2578Yu02.S = c8689xu1;
                                    c2578Yu02.Y = l;
                                    c2578Yu02.b0 = 1;
                                    obj4 = KX2.h(lv, c3438cv0, c2578Yu02);
                                    if (obj4 == obj) {
                                        return obj;
                                    }
                                    c1438Nv0 = this;
                                    list = (List) obj4;
                                    if (!list.isEmpty()) {
                                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Photo edit NAHI hui: is phone pe iska koi raasta nahi mila — na Gemini/ChatGPT app, na meri apni photo service, na apni image key. User ko teen raaste batao: Play Store se Gemini app (free) install karo; ya Pro Max lo (photo meri apni service pe edit hoti hai, seedhi gallery me); ya Settings → Optional → Image generation me Gemini image key daalo.", false);
                                        if (!AbstractC2396Xa2.p("needs_input")) {
                                            s3.put("_reason", "needs_input");
                                        }
                                        return s3;
                                    }
                                    LV lv2 = AbstractC7349sY.b;
                                    str = "needs_input";
                                    C3188bv0 c3188bv0 = new C3188bv0(c1438Nv0, c8689xu1, l, null);
                                    c2578Yu02.Q = c1438Nv0;
                                    c2578Yu02.R = h;
                                    c2578Yu02.S = list;
                                    c2578Yu02.b0 = 2;
                                    Object h3 = KX2.h(lv2, c3188bv0, c2578Yu02);
                                    if (h3 == obj) {
                                        return obj;
                                    }
                                    obj3 = h3;
                                    c1438Nv02 = c1438Nv0;
                                    str2 = h;
                                    abstractC2370Wu0 = (AbstractC2370Wu0) obj3;
                                    if (abstractC2370Wu0 instanceof C2266Vu0) {
                                        if (!(abstractC2370Wu0 instanceof C2162Uu0)) {
                                            throw new RuntimeException();
                                        }
                                        C2162Uu0 c2162Uu0 = (C2162Uu0) abstractC2370Wu0;
                                        JSONObject s4 = AbstractC8195vw.s("success", "message", c2162Uu0.a, false);
                                        String str13 = c2162Uu0.b;
                                        if (str13 != null && !AbstractC2396Xa2.p(str13)) {
                                            s4.put("_reason", str13);
                                        }
                                        return s4;
                                    }
                                    C4242g71 c4242g713 = ((C2266Vu0) abstractC2370Wu0).a;
                                    if (c4242g713.c != EnumC3991f71.N) {
                                        String str14 = c4242g713.d;
                                        if (!AbstractC2396Xa2.u(str14, "image/", false)) {
                                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC5894mj.n(new StringBuilder("'"), c4242g713.a, "' photo nahi hai (", str14, ") — main sirf photo edit kar sakti hoon."), false);
                                            if (!AbstractC2396Xa2.p("not_found")) {
                                                s5.put("_reason", "not_found");
                                            }
                                            return s5;
                                        }
                                    }
                                    C4625he1 c4625he14 = c1438Nv02.e;
                                    c2578Yu02.Q = c1438Nv02;
                                    c2578Yu02.R = str2;
                                    c2578Yu02.S = list;
                                    c2578Yu02.T = c4242g713;
                                    c2578Yu02.U = c4625he14;
                                    c2578Yu02.b0 = 3;
                                    if (c4625he14.d(c2578Yu02, null) == obj) {
                                        return obj;
                                    }
                                    c4242g71 = c4242g713;
                                    c4625he1 = c4625he14;
                                    str3 = c4242g71.b.toString() + " | " + str2;
                                    c1954Su0 = c1438Nv02.f;
                                    if (c1954Su0 == null) {
                                        if (TX2.b(c1954Su0.a, str3)) {
                                            str4 = "_reason";
                                            if (System.currentTimeMillis() - c1954Su0.c < 90000) {
                                                if (c1954Su0 != null) {
                                                    String str15 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c1954Su0.b;
                                                    jSONObject2 = new JSONObject();
                                                    jSONObject2.put("success", true);
                                                    jSONObject2.put("message", str15);
                                                    interfaceC3872ee12 = c4625he1;
                                                    ((C4625he1) interfaceC3872ee12).f(null);
                                                    return jSONObject2;
                                                }
                                            }
                                        } else {
                                            str4 = "_reason";
                                        }
                                        c1954Su0 = null;
                                        if (c1954Su0 != null) {
                                        }
                                    } else {
                                        str4 = "_reason";
                                    }
                                    LV lv3 = AbstractC7349sY.b;
                                    C2682Zu0 c2682Zu0 = new C2682Zu0(c1438Nv02, c4242g71, null);
                                    c2578Yu02.Q = c1438Nv02;
                                    c2578Yu02.R = str2;
                                    c2578Yu02.S = list;
                                    c2578Yu02.T = c4242g71;
                                    c2578Yu02.U = c4625he1;
                                    c2578Yu02.V = str3;
                                    c2578Yu02.b0 = 4;
                                    h2 = KX2.h(lv3, c2682Zu0, c2578Yu02);
                                    if (h2 != obj) {
                                        return obj;
                                    }
                                    list2 = list;
                                    obj4 = h2;
                                    c4625he12 = c4625he1;
                                    bArr = (byte[]) obj4;
                                    if (bArr != null) {
                                        String str16 = "'" + c4242g71.a + "' khul nahi payi — file hat gayi hai ya bahut badi hai. Edit NAHI hua.";
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", false);
                                        jSONObject2.put("message", str16);
                                        if (AbstractC2396Xa2.p("error")) {
                                            interfaceC3872ee12 = c4625he12;
                                        } else {
                                            jSONObject2.put(str4, "error");
                                            interfaceC3872ee12 = c4625he12;
                                        }
                                        ((C4625he1) interfaceC3872ee12).f(null);
                                        return jSONObject2;
                                    }
                                    RV rv = AbstractC7349sY.a;
                                    str5 = "";
                                    str6 = str4;
                                    C2937av0 c2937av0 = new C2937av0(c1438Nv02, bArr, null);
                                    c2578Yu02.Q = c1438Nv02;
                                    c2578Yu02.R = str2;
                                    c2578Yu02.S = list2;
                                    c2578Yu02.T = c4242g71;
                                    c2578Yu02.U = c4625he12;
                                    c2578Yu02.V = str3;
                                    c2578Yu02.b0 = 5;
                                    obj4 = KX2.h(rv, c2937av0, c2578Yu02);
                                    c4625he13 = c4625he12;
                                    if (obj4 == obj) {
                                        return obj;
                                    }
                                    C4242g71 c4242g714 = c4242g71;
                                    C4625he1 c4625he15 = c4625he13;
                                    c4242g712 = c4242g714;
                                    try {
                                        c9184zt0 = (C9184zt0) obj4;
                                        if (c9184zt0 != null) {
                                            String str17 = "'" + c4242g712.a + "' photo ki tarah khul nahi payi (decode nahi hui) — edit NAHI hua.";
                                            jSONObject2 = new JSONObject();
                                            jSONObject2.put("success", false);
                                            jSONObject2.put("message", str17);
                                            if (!AbstractC2396Xa2.p("error")) {
                                                jSONObject2.put(str6, "error");
                                            }
                                            interfaceC3872ee12 = c4625he15;
                                            ((C4625he1) interfaceC3872ee12).f(null);
                                            return jSONObject2;
                                        }
                                        b202 = b20;
                                        str7 = str6;
                                        if (list2.contains(b202)) {
                                            C0391Dt0 c0391Dt0 = c1438Nv02.d;
                                            c2578Yu02.Q = c1438Nv02;
                                            c2578Yu02.R = str2;
                                            c2578Yu02.S = list2;
                                            c2578Yu02.T = c4242g712;
                                            c2578Yu02.U = c4625he15;
                                            c2578Yu02.V = str3;
                                            str8 = str5;
                                            c2578Yu02.W = str8;
                                            c2578Yu02.X = c9184zt0;
                                            C1438Nv0 c1438Nv05 = c1438Nv02;
                                            c2578Yu02.b0 = 6;
                                            c0391Dt0.getClass();
                                            str9 = str3;
                                            Object h4 = KX2.h(AbstractC7349sY.b, new C0287Ct0(str2, c0391Dt0, c9184zt0, null), c2578Yu02);
                                            if (h4 == obj) {
                                                return obj;
                                            }
                                            interfaceC3872ee1 = c4625he15;
                                            c1438Nv03 = c1438Nv05;
                                            c4242g712 = c4242g712;
                                            str10 = str2;
                                            list3 = list2;
                                            obj4 = h4;
                                            c9184zt02 = c9184zt0;
                                            try {
                                                abstractC8934yt0 = (AbstractC8934yt0) obj4;
                                                if (!(abstractC8934yt0 instanceof C8684xt0)) {
                                                    byte[] bArr2 = ((C8684xt0) abstractC8934yt0).a;
                                                    String str18 = ((C8684xt0) abstractC8934yt0).b;
                                                    String str19 = c4242g712.a;
                                                    c2578Yu02.Q = interfaceC3872ee1;
                                                    c2578Yu02.R = null;
                                                    c2578Yu02.S = null;
                                                    c2578Yu02.T = null;
                                                    c2578Yu02.U = null;
                                                    c2578Yu02.V = null;
                                                    c2578Yu02.W = null;
                                                    c2578Yu02.X = null;
                                                    c2578Yu02.b0 = 7;
                                                    obj4 = c1438Nv03.r(bArr2, str18, str19, str10, str9, c2578Yu02);
                                                    if (obj4 == obj) {
                                                        return obj;
                                                    }
                                                    interfaceC3872ee13 = interfaceC3872ee1;
                                                    jSONObject2 = (JSONObject) obj4;
                                                    interfaceC3872ee12 = interfaceC3872ee13;
                                                    ((C4625he1) interfaceC3872ee12).f(null);
                                                    return jSONObject2;
                                                }
                                                if (TX2.b(abstractC8934yt0, C8434wt0.a) || !(abstractC8934yt0 instanceof C8184vt0)) {
                                                    c9184zt0 = c9184zt02;
                                                    c1438Nv02 = c1438Nv03;
                                                    list2 = list3;
                                                } else {
                                                    if (((C8184vt0) abstractC8934yt0).a == 3) {
                                                        String str20 = c4242g712.a;
                                                        c1438Nv03.getClass();
                                                        String m = m((C8184vt0) abstractC8934yt0, str20);
                                                        int C = AbstractC8195vw.C(((C8184vt0) abstractC8934yt0).a);
                                                        if (C == 0) {
                                                            str12 = str;
                                                        } else if (C != 1) {
                                                            if (C == 2) {
                                                                str12 = "blocked_by_policy";
                                                            } else if (C == 3 || C == 4) {
                                                                str12 = "unreachable";
                                                            } else if (C != 5) {
                                                                throw new RuntimeException();
                                                            }
                                                        }
                                                        JSONObject jSONObject4 = new JSONObject();
                                                        jSONObject4.put("success", false);
                                                        jSONObject4.put("message", m);
                                                        if (!AbstractC2396Xa2.p(str12)) {
                                                            jSONObject4.put(str7, str12);
                                                        }
                                                        interfaceC3872ee12 = interfaceC3872ee1;
                                                        jSONObject2 = jSONObject4;
                                                        ((C4625he1) interfaceC3872ee12).f(null);
                                                        return jSONObject2;
                                                    }
                                                    String str21 = ((C8184vt0) abstractC8934yt0).b;
                                                    c1438Nv03.getClass();
                                                    String str22 = "Tumhari apni image key se edit nahi hui (" + AbstractC1564Pa2.p0(100, str21) + ") - Settings → Optional → Image generation, ya Voice engine ki OpenRouter key check kar lena.";
                                                    c9184zt0 = c9184zt02;
                                                    c1438Nv02 = c1438Nv03;
                                                    list2 = list3;
                                                    str8 = str22;
                                                }
                                                str2 = str10;
                                                String str23 = str9;
                                                boolean contains = list2.contains(b202);
                                                if (list2.contains(B20.O)) {
                                                    c2578Yu02.Q = c1438Nv02;
                                                    c2578Yu02.R = interfaceC3872ee1;
                                                    c2578Yu02.S = str8;
                                                    c2578Yu02.T = null;
                                                    c2578Yu02.U = null;
                                                    c2578Yu02.V = null;
                                                    c2578Yu02.W = null;
                                                    c2578Yu02.X = null;
                                                    c2578Yu02.b0 = 9;
                                                    obj4 = c1438Nv02.k(c9184zt0, str2, contains, c2578Yu02);
                                                    if (obj4 == obj) {
                                                        return obj;
                                                    }
                                                    c1438Nv04 = c1438Nv02;
                                                    interfaceC3872ee13 = interfaceC3872ee1;
                                                    str11 = str8;
                                                    jSONObject3 = (JSONObject) obj4;
                                                    jSONObject2 = jSONObject3;
                                                    if (str11.length() == 0) {
                                                    }
                                                    interfaceC3872ee12 = interfaceC3872ee13;
                                                    ((C4625he1) interfaceC3872ee12).f(null);
                                                    return jSONObject2;
                                                }
                                                String str24 = c4242g712.a;
                                                c2578Yu02.Q = c1438Nv02;
                                                c2578Yu02.R = interfaceC3872ee1;
                                                c2578Yu02.S = str8;
                                                c2578Yu02.T = null;
                                                c2578Yu02.U = null;
                                                c2578Yu02.V = null;
                                                c2578Yu02.W = null;
                                                c2578Yu02.X = null;
                                                c2578Yu02.b0 = 8;
                                                obj4 = c1438Nv02.v(c9184zt0, str2, str24, str23, contains, c2578Yu02);
                                                if (obj4 == obj) {
                                                    return obj;
                                                }
                                                c1438Nv04 = c1438Nv02;
                                                interfaceC3872ee13 = interfaceC3872ee1;
                                                str11 = str8;
                                                jSONObject3 = (JSONObject) obj4;
                                                jSONObject2 = jSONObject3;
                                                if (str11.length() == 0) {
                                                    c1438Nv04.getClass();
                                                    jSONObject2 = n(str11, jSONObject2);
                                                }
                                                interfaceC3872ee12 = interfaceC3872ee13;
                                                ((C4625he1) interfaceC3872ee12).f(null);
                                                return jSONObject2;
                                            } catch (Throwable th) {
                                                th = th;
                                                obj = interfaceC3872ee1;
                                                ((C4625he1) obj).f(null);
                                                throw th;
                                            }
                                        }
                                        str8 = str5;
                                        str9 = str3;
                                        interfaceC3872ee1 = c4625he15;
                                        String str232 = str9;
                                        boolean contains2 = list2.contains(b202);
                                        if (list2.contains(B20.O)) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = c4625he15;
                                        ((C4625he1) obj).f(null);
                                        throw th;
                                    }
                                }
                                if (obj5.length() > 0) {
                                    c8939yu1 = new C8939yu1(AbstractC0084Au1.a.contains(AbstractC1564Pa2.s0(obj5).toString().toLowerCase(Locale.ROOT)) ? "" : obj5);
                                } else {
                                    List h5 = AbstractC0084Au1.d.h(0, t0.toLowerCase(Locale.ROOT));
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj6 : h5) {
                                        if (((String) obj6).length() > 0) {
                                            arrayList.add(obj6);
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        c8939yu1 = C8439wu1.e;
                                    } else {
                                        if (!arrayList.isEmpty()) {
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                String str25 = (String) it.next();
                                                Iterator it2 = it;
                                                if (AbstractC0084Au1.a.contains(str25) || AbstractC0084Au1.c.contains(str25)) {
                                                    it = it2;
                                                } else {
                                                    if (!arrayList.isEmpty()) {
                                                        Iterator it3 = arrayList.iterator();
                                                        while (it3.hasNext()) {
                                                            String str26 = (String) it3.next();
                                                            if (!AbstractC0084Au1.b.contains(str26) && !AbstractC0084Au1.c.contains(str26)) {
                                                                c8689xu1 = new C8689xu1(t0);
                                                                l = BU2.l(jSONObject.optInt("pick", 1), 1, 20);
                                                                LV lv4 = AbstractC7349sY.b;
                                                                C3438cv0 c3438cv02 = new C3438cv0(this, null);
                                                                c2578Yu02.Q = this;
                                                                c2578Yu02.R = h;
                                                                c2578Yu02.S = c8689xu1;
                                                                c2578Yu02.Y = l;
                                                                c2578Yu02.b0 = 1;
                                                                obj4 = KX2.h(lv4, c3438cv02, c2578Yu02);
                                                                if (obj4 == obj) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    c8939yu1 = C8439wu1.e;
                                                }
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            Iterator it4 = arrayList.iterator();
                                            while (it4.hasNext()) {
                                                Iterator it5 = it4;
                                                if (AbstractC0084Au1.a.contains((String) it4.next())) {
                                                    c8939yu1 = new C8939yu1("");
                                                } else {
                                                    it4 = it5;
                                                }
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                        }
                                        c8939yu1 = C8439wu1.e;
                                    }
                                }
                                c8689xu1 = c8939yu1;
                                l = BU2.l(jSONObject.optInt("pick", 1), 1, 20);
                                LV lv42 = AbstractC7349sY.b;
                                C3438cv0 c3438cv022 = new C3438cv0(this, null);
                                c2578Yu02.Q = this;
                                c2578Yu02.R = h;
                                c2578Yu02.S = c8689xu1;
                                c2578Yu02.Y = l;
                                c2578Yu02.b0 = 1;
                                obj4 = KX2.h(lv42, c3438cv022, c2578Yu02);
                                if (obj4 == obj) {
                                }
                                break;
                            case 1:
                                l = c2578Yu02.Y;
                                c8689xu1 = (AbstractC0084Au1) c2578Yu02.S;
                                h = (String) c2578Yu02.R;
                                c1438Nv0 = (C1438Nv0) c2578Yu02.Q;
                                LX2.c(obj4);
                                b20 = b203;
                                list = (List) obj4;
                                if (!list.isEmpty()) {
                                }
                                break;
                            case 2:
                                List list4 = (List) c2578Yu02.S;
                                String str27 = (String) c2578Yu02.R;
                                C1438Nv0 c1438Nv06 = (C1438Nv0) c2578Yu02.Q;
                                LX2.c(obj4);
                                obj3 = obj4;
                                str2 = str27;
                                b20 = b203;
                                str = "needs_input";
                                list = list4;
                                c1438Nv02 = c1438Nv06;
                                abstractC2370Wu0 = (AbstractC2370Wu0) obj3;
                                if (abstractC2370Wu0 instanceof C2266Vu0) {
                                }
                                break;
                            case 3:
                                ?? r0 = c2578Yu02.U;
                                C4242g71 c4242g715 = c2578Yu02.T;
                                List list5 = (List) c2578Yu02.S;
                                str2 = (String) c2578Yu02.R;
                                c1438Nv02 = (C1438Nv0) c2578Yu02.Q;
                                LX2.c(obj4);
                                list = list5;
                                str = "needs_input";
                                c4242g71 = c4242g715;
                                c4625he1 = r0;
                                b20 = b203;
                                str3 = c4242g71.b.toString() + " | " + str2;
                                c1954Su0 = c1438Nv02.f;
                                if (c1954Su0 == null) {
                                }
                                LV lv32 = AbstractC7349sY.b;
                                C2682Zu0 c2682Zu02 = new C2682Zu0(c1438Nv02, c4242g71, null);
                                c2578Yu02.Q = c1438Nv02;
                                c2578Yu02.R = str2;
                                c2578Yu02.S = list;
                                c2578Yu02.T = c4242g71;
                                c2578Yu02.U = c4625he1;
                                c2578Yu02.V = str3;
                                c2578Yu02.b0 = 4;
                                h2 = KX2.h(lv32, c2682Zu02, c2578Yu02);
                                if (h2 != obj) {
                                }
                                break;
                            case 4:
                                String str28 = c2578Yu02.V;
                                ?? r3 = c2578Yu02.U;
                                c4242g71 = c2578Yu02.T;
                                List list6 = (List) c2578Yu02.S;
                                String str29 = (String) c2578Yu02.R;
                                c1438Nv02 = (C1438Nv0) c2578Yu02.Q;
                                LX2.c(obj4);
                                str = "needs_input";
                                str4 = "_reason";
                                str3 = str28;
                                b20 = b203;
                                list2 = list6;
                                str2 = str29;
                                c4625he12 = r3;
                                bArr = (byte[]) obj4;
                                if (bArr != null) {
                                }
                                break;
                            case 5:
                                String str30 = c2578Yu02.V;
                                ?? r32 = c2578Yu02.U;
                                c4242g71 = c2578Yu02.T;
                                List list7 = (List) c2578Yu02.S;
                                String str31 = (String) c2578Yu02.R;
                                c1438Nv02 = (C1438Nv0) c2578Yu02.Q;
                                LX2.c(obj4);
                                str5 = "";
                                str = "needs_input";
                                str6 = "_reason";
                                str3 = str30;
                                b20 = b203;
                                list2 = list7;
                                str2 = str31;
                                c4625he13 = r32;
                                C4242g71 c4242g7142 = c4242g71;
                                C4625he1 c4625he152 = c4625he13;
                                c4242g712 = c4242g7142;
                                c9184zt0 = (C9184zt0) obj4;
                                if (c9184zt0 != null) {
                                }
                                break;
                            case 6:
                                C9184zt0 c9184zt03 = c2578Yu02.X;
                                String str32 = c2578Yu02.W;
                                String str33 = c2578Yu02.V;
                                InterfaceC3872ee1 interfaceC3872ee14 = c2578Yu02.U;
                                c4242g712 = c2578Yu02.T;
                                list3 = (List) c2578Yu02.S;
                                str10 = (String) c2578Yu02.R;
                                C1438Nv0 c1438Nv07 = (C1438Nv0) c2578Yu02.Q;
                                try {
                                    LX2.c(obj4);
                                    str9 = str33;
                                    interfaceC3872ee1 = interfaceC3872ee14;
                                    str = "needs_input";
                                    c1438Nv03 = c1438Nv07;
                                    b202 = b203;
                                    c9184zt02 = c9184zt03;
                                    str8 = str32;
                                    str7 = "_reason";
                                    abstractC8934yt0 = (AbstractC8934yt0) obj4;
                                    if (!(abstractC8934yt0 instanceof C8684xt0)) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = interfaceC3872ee14;
                                    ((C4625he1) obj).f(null);
                                    throw th;
                                }
                                break;
                            case 7:
                                interfaceC3872ee13 = (InterfaceC3872ee1) c2578Yu02.Q;
                                LX2.c(obj4);
                                jSONObject2 = (JSONObject) obj4;
                                interfaceC3872ee12 = interfaceC3872ee13;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                return jSONObject2;
                            case 8:
                                str11 = (String) c2578Yu02.S;
                                interfaceC3872ee13 = (InterfaceC3872ee1) c2578Yu02.R;
                                c1438Nv04 = (C1438Nv0) c2578Yu02.Q;
                                LX2.c(obj4);
                                jSONObject3 = (JSONObject) obj4;
                                jSONObject2 = jSONObject3;
                                if (str11.length() == 0) {
                                }
                                interfaceC3872ee12 = interfaceC3872ee13;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                return jSONObject2;
                            case 9:
                                str11 = (String) c2578Yu02.S;
                                interfaceC3872ee13 = (InterfaceC3872ee1) c2578Yu02.R;
                                c1438Nv04 = (C1438Nv0) c2578Yu02.Q;
                                LX2.c(obj4);
                                jSONObject3 = (JSONObject) obj4;
                                jSONObject2 = jSONObject3;
                                if (str11.length() == 0) {
                                }
                                interfaceC3872ee12 = interfaceC3872ee13;
                                ((C4625he1) interfaceC3872ee12).f(null);
                                return jSONObject2;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }
                switch (i) {
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            obj = obj2;
        }
        c2578Yu0 = new C2578Yu0(this, cs);
        C2578Yu0 c2578Yu022 = c2578Yu0;
        Object obj42 = c2578Yu022.Z;
        obj = EnumC7579tT.N;
        i = c2578Yu022.b0;
        B20 b2032 = B20.N;
        String str122 = "error";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0152 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:12:0x003d, B:13:0x014a, B:15:0x0152), top: B:11:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:28:0x00b1, B:30:0x00cd, B:32:0x00d5, B:36:0x00ef, B:39:0x0115, B:41:0x0122, B:44:0x0129, B:45:0x012f), top: B:27:0x00b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:28:0x00b1, B:30:0x00cd, B:32:0x00d5, B:36:0x00ef, B:39:0x0115, B:41:0x0122, B:44:0x0129, B:45:0x012f), top: B:27:0x00b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0142 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, String str2, CS cs) {
        C3688dv0 c3688dv0;
        EnumC7579tT enumC7579tT;
        int i;
        C6216o02 c6216o02;
        C1438Nv0 c1438Nv0;
        String str3;
        Object obj;
        Object obj2;
        C1954Su0 c1954Su0;
        C6216o02 c6216o022;
        Object i2;
        C1438Nv0 c1438Nv02;
        String str4;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            if (cs instanceof C3688dv0) {
                c3688dv0 = (C3688dv0) cs;
                int i3 = c3688dv0.W;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c3688dv0.W = i3 - Integer.MIN_VALUE;
                    Object obj3 = c3688dv0.U;
                    enumC7579tT = EnumC7579tT.N;
                    i = c3688dv0.W;
                    if (i != 0) {
                        LX2.c(obj3);
                        if (AbstractC2396Xa2.p(str)) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Kya banana hai wo to batao — thoda detail me.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        C6216o02 d = C1642Pu0.d(str2, C1642Pu0.e);
                        C1538Ou0 c1538Ou0 = C1538Ou0.a;
                        KX2.d(C1538Ou0.b, null, 0, new C1226Lu0(null, this.a.getApplicationContext(), false), 3);
                        c3688dv0.Q = this;
                        c3688dv0.R = str;
                        c3688dv0.S = d;
                        C4625he1 c4625he1 = this.g;
                        c3688dv0.T = c4625he1;
                        c3688dv0.W = 1;
                        if (c4625he1.d(c3688dv0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6216o02 = d;
                        c1438Nv0 = this;
                        str3 = str;
                        obj = c4625he1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str4 = (String) c3688dv0.S;
                            obj2 = (InterfaceC3872ee1) c3688dv0.R;
                            c1438Nv02 = c3688dv0.Q;
                            try {
                                LX2.c(obj3);
                                jSONObject2 = (JSONObject) obj3;
                                if (jSONObject2.optBoolean("success")) {
                                    c1438Nv02.h = new C1954Su0(str4, jSONObject2.toString(), System.currentTimeMillis());
                                }
                                obj = obj2;
                                jSONObject = jSONObject2;
                                ((C4625he1) obj).f(null);
                                return jSONObject;
                            } catch (Throwable th) {
                                th = th;
                                ((C4625he1) obj2).f(null);
                                throw th;
                            }
                        }
                        obj = c3688dv0.T;
                        c6216o02 = (C6216o02) c3688dv0.S;
                        str3 = (String) c3688dv0.R;
                        c1438Nv0 = c3688dv0.Q;
                        LX2.c(obj3);
                    }
                    String str5 = c6216o02.a() + " | " + str3;
                    c1954Su0 = c1438Nv0.h;
                    if (c1954Su0 == null) {
                        if (TX2.b(c1954Su0.a, str5)) {
                            c6216o022 = c6216o02;
                            if (System.currentTimeMillis() - c1954Su0.c < 30000) {
                                if (c1954Su0 != null) {
                                    JSONObject jSONObject3 = new JSONObject(c1954Su0.b);
                                    boolean optBoolean = jSONObject3.optBoolean("success");
                                    String str6 = "Ye photo abhi-abhi ban chuki hai, dobara nahi banayi. " + jSONObject3.optString("message");
                                    String optString = jSONObject3.optString("_reason");
                                    if (AbstractC2396Xa2.p(optString)) {
                                        optString = null;
                                    }
                                    jSONObject = new JSONObject();
                                    jSONObject.put("success", optBoolean);
                                    jSONObject.put("message", str6);
                                    if (optString != null && !AbstractC2396Xa2.p(optString)) {
                                        jSONObject.put("_reason", optString);
                                    }
                                    ((C4625he1) obj).f(null);
                                    return jSONObject;
                                }
                            }
                        } else {
                            c6216o022 = c6216o02;
                        }
                        c1954Su0 = null;
                        if (c1954Su0 != null) {
                        }
                    } else {
                        c6216o022 = c6216o02;
                    }
                    c3688dv0.Q = c1438Nv0;
                    c3688dv0.R = obj;
                    c3688dv0.S = str5;
                    c3688dv0.T = null;
                    c3688dv0.W = 2;
                    i2 = c1438Nv0.i(str3, c6216o022, c3688dv0);
                    if (i2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    obj2 = obj;
                    c1438Nv02 = c1438Nv0;
                    str4 = str5;
                    obj3 = i2;
                    jSONObject2 = (JSONObject) obj3;
                    if (jSONObject2.optBoolean("success")) {
                    }
                    obj = obj2;
                    jSONObject = jSONObject2;
                    ((C4625he1) obj).f(null);
                    return jSONObject;
                }
            }
            String str52 = c6216o02.a() + " | " + str3;
            c1954Su0 = c1438Nv0.h;
            if (c1954Su0 == null) {
            }
            c3688dv0.Q = c1438Nv0;
            c3688dv0.R = obj;
            c3688dv0.S = str52;
            c3688dv0.T = null;
            c3688dv0.W = 2;
            i2 = c1438Nv0.i(str3, c6216o022, c3688dv0);
            if (i2 != enumC7579tT) {
            }
        } catch (Throwable th2) {
            th = th2;
            obj2 = obj;
            ((C4625he1) obj2).f(null);
            throw th;
        }
        c3688dv0 = new C3688dv0(this, cs);
        Object obj32 = c3688dv0.U;
        enumC7579tT = EnumC7579tT.N;
        i = c3688dv0.W;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0188 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, C6216o02 c6216o02, CS cs) {
        C3939ev0 c3939ev0;
        int i;
        String str2;
        C1438Nv0 c1438Nv0;
        C1438Nv0 c1438Nv02;
        String str3;
        AbstractC1326Mt0 abstractC1326Mt0;
        String str4;
        AbstractC1326Mt0 abstractC1326Mt02;
        C1438Nv0 c1438Nv03;
        String str5;
        String str6;
        String str7;
        String str8;
        C0573Fm2 c0573Fm2;
        String str9;
        int i2;
        String str10 = str;
        C6216o02 c6216o022 = c6216o02;
        if (cs instanceof C3939ev0) {
            c3939ev0 = (C3939ev0) cs;
            int i3 = c3939ev0.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3939ev0.Y = i3 - Integer.MIN_VALUE;
                Object obj = c3939ev0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3939ev0.Y;
                if (i != 0) {
                    LX2.c(obj);
                    C1742Qt0 c1742Qt0 = this.b;
                    str2 = "";
                    if (c1742Qt0.m()) {
                        c3939ev0.Q = this;
                        c3939ev0.R = str10;
                        c3939ev0.S = c6216o022;
                        c3939ev0.T = "";
                        c3939ev0.Y = 1;
                        obj = C1742Qt0.i(c1742Qt0, str10, c6216o022, c3939ev0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1438Nv0 = this;
                    } else {
                        c1438Nv0 = this;
                        c3939ev0.Q = c1438Nv0;
                        c3939ev0.R = str2;
                        c3939ev0.S = null;
                        c3939ev0.T = null;
                        c3939ev0.Y = 4;
                        obj = c1438Nv0.u(str10, c6216o022, c3939ev0);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1438Nv02 = c1438Nv0;
                        str3 = str2;
                        JSONObject jSONObject = (JSONObject) obj;
                        if (str3.length() != 0) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                str3 = c3939ev0.R;
                                c1438Nv02 = (C1438Nv0) c3939ev0.Q;
                                LX2.c(obj);
                                JSONObject jSONObject2 = (JSONObject) obj;
                                if (str3.length() != 0) {
                                    return jSONObject2;
                                }
                                c1438Nv02.getClass();
                                return n(str3, jSONObject2);
                            }
                            i2 = c3939ev0.V;
                            str8 = c3939ev0.U;
                            str6 = (String) c3939ev0.T;
                            str9 = (String) c3939ev0.S;
                            str7 = c3939ev0.R;
                            c0573Fm2 = (C0573Fm2) c3939ev0.Q;
                            LX2.c(obj);
                            boolean z = i2 != 0;
                            StringBuilder o = AbstractC8195vw.o("Image ban gayi aur gallery me save ho gayi — ", str7, ", ", str9, " (");
                            o.append(str6);
                            o.append("). Path: ");
                            o.append(str8);
                            o.append(obj);
                            return C0573Fm2.c(c0573Fm2, z, o.toString());
                        }
                        abstractC1326Mt02 = (AbstractC1326Mt0) c3939ev0.T;
                        c6216o022 = (C6216o02) c3939ev0.S;
                        str4 = c3939ev0.R;
                        c1438Nv03 = (C1438Nv0) c3939ev0.Q;
                        LX2.c(obj);
                        str5 = (String) obj;
                        if (str5 != null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Image ban gayi thi par gallery me save nahi hui.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s.put("_reason", "error");
                            }
                            return s;
                        }
                        C1850Ru0.a.b(str5, str4, c6216o022);
                        C0573Fm2 c0573Fm22 = C0573Fm2.a;
                        String a = c6216o022.a();
                        String str11 = ((C1222Lt0) abstractC1326Mt02).c;
                        c3939ev0.Q = c0573Fm22;
                        String str12 = c6216o022.b;
                        c3939ev0.R = str12;
                        c3939ev0.S = a;
                        c3939ev0.T = str11;
                        c3939ev0.U = str5;
                        c3939ev0.V = 1;
                        c3939ev0.Y = 3;
                        Object t = c1438Nv03.t(str5, c3939ev0);
                        if (t == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str6 = str11;
                        str7 = str12;
                        str8 = str5;
                        obj = t;
                        c0573Fm2 = c0573Fm22;
                        str9 = a;
                        i2 = 1;
                        if (i2 != 0) {
                        }
                        StringBuilder o2 = AbstractC8195vw.o("Image ban gayi aur gallery me save ho gayi — ", str7, ", ", str9, " (");
                        o2.append(str6);
                        o2.append("). Path: ");
                        o2.append(str8);
                        o2.append(obj);
                        return C0573Fm2.c(c0573Fm2, z, o2.toString());
                    }
                    String str13 = (String) c3939ev0.T;
                    c6216o022 = (C6216o02) c3939ev0.S;
                    String str14 = c3939ev0.R;
                    C1438Nv0 c1438Nv04 = (C1438Nv0) c3939ev0.Q;
                    LX2.c(obj);
                    str2 = str13;
                    str10 = str14;
                    c1438Nv0 = c1438Nv04;
                }
                abstractC1326Mt0 = (AbstractC1326Mt0) obj;
                if (abstractC1326Mt0 instanceof C1222Lt0) {
                    if (abstractC1326Mt0 instanceof C1119Kt0) {
                        String str15 = ((C1119Kt0) abstractC1326Mt0).a;
                        c1438Nv0.getClass();
                        str2 = AbstractC1815Rl1.g("Tumhari apni image key se nahi bani (", AbstractC1564Pa2.p0(100, str15), ") - Settings → Optional → Image generation check kar lena.");
                    }
                    c3939ev0.Q = c1438Nv0;
                    c3939ev0.R = str2;
                    c3939ev0.S = null;
                    c3939ev0.T = null;
                    c3939ev0.Y = 4;
                    obj = c1438Nv0.u(str10, c6216o022, c3939ev0);
                    if (obj != enumC7579tT) {
                    }
                } else {
                    C2158Ut0 c2158Ut0 = new C2158Ut0(c6216o022.c, c6216o022.d, str10, c6216o022.b, "own_key");
                    LV lv = AbstractC7349sY.b;
                    C4190fv0 c4190fv0 = new C4190fv0(c1438Nv0, str10, (C1222Lt0) abstractC1326Mt0, c2158Ut0, null);
                    c3939ev0.Q = c1438Nv0;
                    c3939ev0.R = str10;
                    c3939ev0.S = c6216o022;
                    c3939ev0.T = abstractC1326Mt0;
                    c3939ev0.Y = 2;
                    Object h = KX2.h(lv, c4190fv0, c3939ev0);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    C1438Nv0 c1438Nv05 = c1438Nv0;
                    str4 = str10;
                    abstractC1326Mt02 = abstractC1326Mt0;
                    obj = h;
                    c1438Nv03 = c1438Nv05;
                    str5 = (String) obj;
                    if (str5 != null) {
                    }
                }
            }
        }
        c3939ev0 = new C3939ev0(this, cs);
        Object obj2 = c3939ev0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3939ev0.Y;
        if (i != 0) {
        }
        abstractC1326Mt0 = (AbstractC1326Mt0) obj2;
        if (abstractC1326Mt0 instanceof C1222Lt0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        C4441gv0 c4441gv0;
        int i;
        C1438Nv0 c1438Nv0;
        AbstractC0854If abstractC0854If;
        if (cs instanceof C4441gv0) {
            c4441gv0 = (C4441gv0) cs;
            int i2 = c4441gv0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4441gv0.U = i2 - Integer.MIN_VALUE;
                Object obj = c4441gv0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4441gv0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C1581Pf c1581Pf = C1581Pf.a;
                    c4441gv0.Q = this;
                    c4441gv0.R = str;
                    c4441gv0.U = 1;
                    obj = c1581Pf.c(c4441gv0, this.a, str);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1438Nv0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c4441gv0.R;
                    c1438Nv0 = c4441gv0.Q;
                    LX2.c(obj);
                }
                abstractC0854If = (AbstractC0854If) obj;
                if (!(abstractC0854If instanceof C0750Hf)) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0750Hf) abstractC0854If).a, " app me image banane ko bhej diya — wahi pe ban rahi hai (free). Ban jaaye to wahan se save ya share kar lena. Ye Maya ki gallery me nahi aayegi."), true);
                }
                if (TX2.b(abstractC0854If, C0230Cf.a)) {
                    JSONObject s = AbstractC8195vw.s("success", "message", (c1438Nv0.b.m() ? "Is phone pe Gemini ya ChatGPT app bhi nahi hai. " : "Is phone pe Gemini ya ChatGPT app nahi hai, aur image ki koi key bhi nahi. ").concat("Play Store se Gemini app (free) install karo, ya Settings → Optional → Image generation me apni OpenAI / Gemini / Grok key daalo. Photo NAHI bani."), false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s;
                    }
                    s.put("_reason", "needs_input");
                    return s;
                }
                if (abstractC0854If instanceof C0126Bf) {
                    String str2 = ((C0126Bf) abstractC0854If).a;
                    C1581Pf c1581Pf2 = C1581Pf.a;
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str2, " app khol diya, par Maya ki Accessibility band hai isliye likh nahi paayi. Wahan khud likho: \"", AbstractC5894mj.s("Create an image: ", AbstractC1564Pa2.s0(str).toString()), "\" - ya Accessibility on karo."), false);
                    if (AbstractC2396Xa2.p("needs_permission")) {
                        return s2;
                    }
                    s2.put("_reason", "needs_permission");
                    return s2;
                }
                if (abstractC0854If instanceof C0542Ff) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0542Ff) abstractC0854If).a, " app khul nahi paaya — ek baar khud khol ke dobara bolo. Photo NAHI bani."), false);
                    if (AbstractC2396Xa2.p("blocked_by_os")) {
                        return s3;
                    }
                    s3.put("_reason", "blocked_by_os");
                    return s3;
                }
                if (abstractC0854If instanceof C0438Ef) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0438Ef) abstractC0854If).a, " app ne request nahi li — app nahi khula. Ek baar khud khol ke dobara bolo. Photo NAHI bani."), false);
                    if (AbstractC2396Xa2.p("blocked_by_os")) {
                        return s4;
                    }
                    s4.put("_reason", "blocked_by_os");
                    return s4;
                }
                if (abstractC0854If instanceof C0334Df) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0334Df) abstractC0854If).a, " app khula par message box nahi mila (shayad login ya koi popup hai). Photo NAHI bani. Wahan dekh lo, phir dobara bolo."), false);
                    if (AbstractC2396Xa2.p("not_found")) {
                        return s5;
                    }
                    s5.put("_reason", "not_found");
                    return s5;
                }
                if (!(abstractC0854If instanceof C0646Gf)) {
                    throw new RuntimeException();
                }
                JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0646Gf) abstractC0854If).a, " me likh diya par Send button nahi mila, isliye photo abhi NAHI ban rahi — user ko bolo wahan khud Send daba de."), false);
                if (AbstractC2396Xa2.p("not_found")) {
                    return s6;
                }
                s6.put("_reason", "not_found");
                return s6;
            }
        }
        c4441gv0 = new C4441gv0(this, cs);
        Object obj2 = c4441gv0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4441gv0.U;
        if (i != 0) {
        }
        abstractC0854If = (AbstractC0854If) obj2;
        if (!(abstractC0854If instanceof C0750Hf)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(C9184zt0 c9184zt0, String str, boolean z, CS cs) {
        C4692hv0 c4692hv0;
        int i;
        AbstractC0854If abstractC0854If;
        if (cs instanceof C4692hv0) {
            c4692hv0 = (C4692hv0) cs;
            int i2 = c4692hv0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4692hv0.U = i2 - Integer.MIN_VALUE;
                Object obj = c4692hv0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4692hv0.U;
                if (i != 0) {
                    LX2.c(obj);
                    C1581Pf c1581Pf = C1581Pf.a;
                    byte[] bArr = c9184zt0.a;
                    c4692hv0.Q = str;
                    c4692hv0.R = z;
                    c4692hv0.U = 1;
                    obj = c1581Pf.a(c4692hv0, this.a, str, bArr);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c4692hv0.R;
                    str = c4692hv0.Q;
                    LX2.c(obj);
                }
                abstractC0854If = (AbstractC0854If) obj;
                if (!(abstractC0854If instanceof C0750Hf)) {
                    String str2 = ((C0750Hf) abstractC0854If).a;
                    return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str2, " app me photo aur edit ki baat bhej di — edit wahin ban raha hai (free). Ban jaaye to wahan se save ya share kar lena. Ye Maya ki gallery me NAHI aayega, isliye 'edit ho gayi' MAT bolo: bolo ki ", str2, " app me bhej di hai, result wahin dikhega."), true);
                }
                if (TX2.b(abstractC0854If, C0230Cf.a)) {
                    JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Is phone pe Gemini ya ChatGPT app nahi hai", z ? ", aur apni image key se bhi nahi hui. " : ", aur image ki koi apni key bhi nahi. ", "Teen raaste hain, user ko batao: Play Store se Gemini app (free) install karo; ya Pro Max lo (photo meri apni service pe edit hoti hai, seedhi gallery me); ya Settings → Optional → Image generation me Gemini image key daalo. Photo edit NAHI hui."), false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s;
                    }
                    s.put("_reason", "needs_input");
                    return s;
                }
                if (abstractC0854If instanceof C0438Ef) {
                    String str3 = ((C0438Ef) abstractC0854If).a;
                    C1581Pf c1581Pf2 = C1581Pf.a;
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(str3, " app is phone pe photo share nahi leta, isliye photo attach nahi kar paayi aur app nahi khola. User wahan khud photo attach karke ye likhe: \"", AbstractC1815Rl1.g("Edit this photo: ", AbstractC1564Pa2.s0(str).toString(), ". Keep the same person, face, pose and framing; change only what is asked."), "\". Edit NAHI hua."), false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s2;
                    }
                    s2.put("_reason", "needs_input");
                    return s2;
                }
                if (abstractC0854If instanceof C0126Bf) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0126Bf) abstractC0854If).a, " app me photo aur edit ki baat bhej di, par Maya ki Accessibility band hai isliye Send nahi daba paayi — wahan khud Send dabao (ya Accessibility on karo). Edit abhi NAHI hua."), false);
                    if (AbstractC2396Xa2.p("needs_permission")) {
                        return s3;
                    }
                    s3.put("_reason", "needs_permission");
                    return s3;
                }
                if (abstractC0854If instanceof C0542Ff) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0542Ff) abstractC0854If).a, " app photo ke saath khul nahi paaya — ek baar khud khol ke dobara bolo. Edit NAHI hua."), false);
                    if (AbstractC2396Xa2.p("blocked_by_os")) {
                        return s4;
                    }
                    s4.put("_reason", "blocked_by_os");
                    return s4;
                }
                if (abstractC0854If instanceof C0334Df) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0334Df) abstractC0854If).a, " app khula (photo ke saath) par message box nahi mila (shayad login ya koi popup hai). Wahan dekh lo, phir dobara bolo. Edit NAHI hua."), false);
                    if (AbstractC2396Xa2.p("not_found")) {
                        return s5;
                    }
                    s5.put("_reason", "not_found");
                    return s5;
                }
                if (!(abstractC0854If instanceof C0646Gf)) {
                    throw new RuntimeException();
                }
                JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(((C0646Gf) abstractC0854If).a, " me photo aur edit ki baat likh di par Send button nahi mila, isliye edit abhi NAHI hua — wahan khud Send daba do."), false);
                if (AbstractC2396Xa2.p("not_found")) {
                    return s6;
                }
                s6.put("_reason", "not_found");
                return s6;
            }
        }
        c4692hv0 = new C4692hv0(this, cs);
        Object obj2 = c4692hv0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4692hv0.U;
        if (i != 0) {
        }
        abstractC0854If = (AbstractC0854If) obj2;
        if (!(abstractC0854If instanceof C0750Hf)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a A[Catch: all -> 0x0099, TRY_ENTER, TryCatch #1 {all -> 0x0099, blocks: (B:26:0x0059, B:29:0x007a, B:32:0x008f, B:33:0x009b, B:35:0x00a3, B:38:0x00b7, B:39:0x00bb, B:41:0x00c3, B:45:0x00d9, B:46:0x00de, B:48:0x00e2, B:52:0x0100, B:53:0x0105), top: B:25:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b A[Catch: all -> 0x0099, TryCatch #1 {all -> 0x0099, blocks: (B:26:0x0059, B:29:0x007a, B:32:0x008f, B:33:0x009b, B:35:0x00a3, B:38:0x00b7, B:39:0x00bb, B:41:0x00c3, B:45:0x00d9, B:46:0x00de, B:48:0x00e2, B:52:0x0100, B:53:0x0105), top: B:25:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20, types: [ee1] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(CS cs) {
        C4941iv0 c4941iv0;
        int i;
        C4625he1 c4625he1;
        C1438Nv0 c1438Nv0;
        ?? r0;
        Throwable th;
        FT2 J;
        JSONObject jSONObject;
        try {
            if (cs instanceof C4941iv0) {
                c4941iv0 = (C4941iv0) cs;
                int i2 = c4941iv0.U;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c4941iv0.U = i2 - Integer.MIN_VALUE;
                    Object obj = c4941iv0.S;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c4941iv0.U;
                    if (i != 0) {
                        LX2.c(obj);
                        c4941iv0.Q = this;
                        c4625he1 = this.g;
                        c4941iv0.R = c4625he1;
                        c4941iv0.U = 1;
                        if (c4625he1.d(c4941iv0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c1438Nv0 = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r0 = (InterfaceC3872ee1) c4941iv0.Q;
                            try {
                                LX2.c(obj);
                                r0 = r0;
                                jSONObject = (JSONObject) obj;
                                c4625he1 = r0;
                                c4625he1.f(null);
                                return jSONObject;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) r0).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = c4941iv0.R;
                        c1438Nv0 = (C1438Nv0) c4941iv0.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                    }
                    J = C1779Rc1.W.J(System.currentTimeMillis(), AbstractC0389Ds2.a.get());
                    if (!J.equals(KB1.a)) {
                        jSONObject = new JSONObject();
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Premium ka koi offer abhi khula nahi hai. premium=true sirf tab, jab photo ke result ne premium offer kiya ho aur user ne haan bola ho. Normal generate_image bulao.");
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            jSONObject.put("_reason", "blocked_by_policy");
                        }
                    } else if (J.equals(IB1.a)) {
                        jSONObject = new JSONObject();
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Premium wala offer purana ho gaya. Photo NAHI bani. User chahe to normal generate_image se phir try karo.");
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            jSONObject.put("_reason", "blocked_by_policy");
                        }
                    } else if (J.equals(LB1.a)) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", false);
                        jSONObject2.put("message", "User ne abhi haan nahi bola. Pehle unse POOCHO (premium photo, unki limit se 1 kategi) aur jawab ka intezaar karo. Photo NAHI bani.");
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            jSONObject2.put("_reason", "needs_input");
                        }
                        jSONObject = jSONObject2;
                    } else {
                        if (!(J instanceof JB1)) {
                            throw new RuntimeException();
                        }
                        HB1 hb1 = ((JB1) J).a;
                        c4941iv0.Q = c4625he1;
                        c4941iv0.R = null;
                        c4941iv0.U = 2;
                        Object p = c1438Nv0.p(hb1, c4941iv0);
                        if (p == enumC7579tT) {
                            return enumC7579tT;
                        }
                        r0 = c4625he1;
                        obj = p;
                        jSONObject = (JSONObject) obj;
                        c4625he1 = r0;
                    }
                    c4625he1.f(null);
                    return jSONObject;
                }
            }
            J = C1779Rc1.W.J(System.currentTimeMillis(), AbstractC0389Ds2.a.get());
            if (!J.equals(KB1.a)) {
            }
            c4625he1.f(null);
            return jSONObject;
        } catch (Throwable th3) {
            r0 = c4625he1;
            th = th3;
            ((C4625he1) r0).f(null);
            throw th;
        }
        c4941iv0 = new C4941iv0(this, cs);
        Object obj2 = c4941iv0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4941iv0.U;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(HB1 hb1, CS cs) {
        C5192jv0 c5192jv0;
        int i;
        C6216o02 d;
        String f;
        C1438Nv0 c1438Nv0;
        AI1 ai1;
        String str;
        C1438Nv0 c1438Nv02;
        HB1 hb12;
        AI1 ai12;
        byte[] bArr;
        String str2;
        String str3;
        CharSequence charSequence;
        String str4;
        String str5;
        Integer num;
        String str6;
        Integer num2;
        String str7;
        String str8;
        boolean z;
        String str9;
        String str10;
        C0573Fm2 c0573Fm2;
        String str11;
        int i2;
        HB1 hb13 = hb1;
        if (cs instanceof C5192jv0) {
            c5192jv0 = (C5192jv0) cs;
            int i3 = c5192jv0.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5192jv0.Y = i3 - Integer.MIN_VALUE;
                Object obj = c5192jv0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5192jv0.Y;
                if (i != 0) {
                    LX2.c(obj);
                    C6216o02 c6216o02 = C1642Pu0.a;
                    d = C1642Pu0.d(hb13.b, C1642Pu0.e);
                    String a = DI1.a(d);
                    C5744m71 c5744m71 = C2586Yw0.a;
                    f = C2586Yw0.a() ? AbstractC3184bu0.f() : "";
                    LV lv = AbstractC7349sY.b;
                    C5693lv0 c5693lv0 = new C5693lv0(hb13, a, f, null);
                    c5192jv0.Q = this;
                    c5192jv0.R = hb13;
                    c5192jv0.S = d;
                    c5192jv0.T = f;
                    c5192jv0.Y = 1;
                    obj = KX2.h(lv, c5693lv0, c5192jv0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1438Nv0 = this;
                } else if (i == 1) {
                    String str12 = (String) c5192jv0.T;
                    d = (C6216o02) c5192jv0.S;
                    HB1 hb14 = (HB1) c5192jv0.R;
                    c1438Nv0 = (C1438Nv0) c5192jv0.Q;
                    LX2.c(obj);
                    f = str12;
                    hb13 = hb14;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i2 = c5192jv0.V;
                            str10 = (String) c5192jv0.U;
                            str9 = (String) c5192jv0.T;
                            str11 = (String) c5192jv0.S;
                            str8 = (String) c5192jv0.R;
                            c0573Fm2 = (C0573Fm2) c5192jv0.Q;
                            LX2.c(obj);
                            z = true;
                            boolean z2 = i2 == 0 ? z : false;
                            StringBuilder o = AbstractC8195vw.o("Premium photo ban gayi aur gallery me save ho gayi - ", str8, ", ", str11, ". Path: ");
                            o.append(str9);
                            o.append(".");
                            o.append(str10);
                            o.append(obj);
                            return C0573Fm2.c(c0573Fm2, z2, o.toString());
                        }
                        ai12 = (AI1) c5192jv0.T;
                        d = (C6216o02) c5192jv0.S;
                        hb12 = (HB1) c5192jv0.R;
                        c1438Nv02 = (C1438Nv0) c5192jv0.Q;
                        LX2.c(obj);
                        str2 = "";
                        charSequence = "error";
                        str3 = "_reason";
                        str4 = "message";
                        str5 = "success";
                        num = null;
                        str6 = (String) obj;
                        if (str6 != null) {
                            JSONObject s = AbstractC8195vw.s(str5, str4, "Premium photo ban gayi thi par gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me milegi.", false);
                            if (!AbstractC2396Xa2.p(charSequence)) {
                                s.put(str3, charSequence);
                            }
                            return s;
                        }
                        C1850Ru0.a.b(str6, hb12.a, d);
                        BI1 bi1 = ((C8037vI1) ai12).c;
                        if (bi1 != null) {
                            int i4 = bi1.d - bi1.c;
                            if (i4 < 0) {
                                i4 = 0;
                            }
                            num2 = new Integer(i4);
                        } else {
                            num2 = num;
                        }
                        if (num2 != null) {
                            str7 = " Is hafte " + num2 + " premium photo bachi hain.";
                        } else {
                            str7 = str2;
                        }
                        C0573Fm2 c0573Fm22 = C0573Fm2.a;
                        String a2 = d.a();
                        c5192jv0.Q = c0573Fm22;
                        str8 = d.b;
                        c5192jv0.R = str8;
                        c5192jv0.S = a2;
                        c5192jv0.T = str6;
                        c5192jv0.U = str7;
                        z = true;
                        c5192jv0.V = 1;
                        c5192jv0.Y = 4;
                        Object t = c1438Nv02.t(str6, c5192jv0);
                        if (t == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str9 = str6;
                        obj = t;
                        str10 = str7;
                        c0573Fm2 = c0573Fm22;
                        str11 = a2;
                        i2 = 1;
                        if (i2 == 0) {
                        }
                        StringBuilder o2 = AbstractC8195vw.o("Premium photo ban gayi aur gallery me save ho gayi - ", str8, ", ", str11, ". Path: ");
                        o2.append(str9);
                        o2.append(".");
                        o2.append(str10);
                        o2.append(obj);
                        return C0573Fm2.c(c0573Fm2, z2, o2.toString());
                    }
                    ai12 = (AI1) c5192jv0.U;
                    String str13 = (String) c5192jv0.T;
                    C6216o02 c6216o022 = (C6216o02) c5192jv0.S;
                    HB1 hb15 = (HB1) c5192jv0.R;
                    C1438Nv0 c1438Nv03 = (C1438Nv0) c5192jv0.Q;
                    LX2.c(obj);
                    str = str13;
                    d = c6216o022;
                    c1438Nv02 = c1438Nv03;
                    hb12 = hb15;
                    bArr = (byte[]) obj;
                    if (bArr != null) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Premium photo ka jawab tasveer nahi tha. Photo NAHI bani.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s2.put("_reason", "error");
                        }
                        return s2;
                    }
                    C8037vI1 c8037vI1 = (C8037vI1) ai12;
                    str2 = "";
                    str3 = "_reason";
                    charSequence = "error";
                    str4 = "message";
                    str5 = "success";
                    C2158Ut0 c2158Ut0 = new C2158Ut0(hb12.a, d.b, d.c, d.d, "relay", c8037vI1.d, str, c8037vI1.e);
                    LV lv2 = AbstractC7349sY.b;
                    C5943mv0 c5943mv0 = new C5943mv0(c1438Nv02, hb12, bArr, c2158Ut0, null);
                    c5192jv0.Q = c1438Nv02;
                    c5192jv0.R = hb12;
                    c5192jv0.S = d;
                    c5192jv0.T = ai12;
                    num = null;
                    c5192jv0.U = null;
                    c5192jv0.Y = 3;
                    obj = KX2.h(lv2, c5943mv0, c5192jv0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str6 = (String) obj;
                    if (str6 != null) {
                    }
                }
                ai1 = (AI1) obj;
                if (ai1 instanceof C8037vI1) {
                    if (ai1 instanceof C8287wI1) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Premium tareeke se bhi ye photo mana ho gayi. Photo NAHI bani, aur limit nahi kati. Dobara mat bhejo; alag idea suggest karo.", false);
                        if (AbstractC2396Xa2.p("blocked_by_policy")) {
                            return s3;
                        }
                        s3.put("_reason", "blocked_by_policy");
                        return s3;
                    }
                    if (ai1 instanceof C7037rI1 ? true : ai1 instanceof C7287sI1 ? true : ai1 instanceof C8787yI1) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Premium photos ki limit abhi khatam hai. Photo NAHI bani.", false);
                        if (AbstractC2396Xa2.p("blocked_by_policy")) {
                            return s4;
                        }
                        s4.put("_reason", "blocked_by_policy");
                        return s4;
                    }
                    JSONObject s5 = AbstractC8195vw.s("success", "message", "Premium photo abhi nahi ban payi (server ki taraf se dikkat). Photo NAHI bani, limit nahi kati. Thodi der me phir try kar sakte hain.", false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s5;
                    }
                    s5.put("_reason", "error");
                    return s5;
                }
                RV rv = AbstractC7349sY.a;
                C5443kv0 c5443kv0 = new C5443kv0((C8037vI1) ai1, d, null);
                c5192jv0.Q = c1438Nv0;
                c5192jv0.R = hb13;
                c5192jv0.S = d;
                c5192jv0.T = f;
                c5192jv0.U = ai1;
                c5192jv0.Y = 2;
                Object h = KX2.h(rv, c5443kv0, c5192jv0);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                str = f;
                c1438Nv02 = c1438Nv0;
                hb12 = hb13;
                ai12 = ai1;
                obj = h;
                bArr = (byte[]) obj;
                if (bArr != null) {
                }
            }
        }
        c5192jv0 = new C5192jv0(this, cs);
        Object obj2 = c5192jv0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5192jv0.Y;
        if (i != 0) {
        }
        ai1 = (AI1) obj2;
        if (ai1 instanceof C8037vI1) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c7, code lost:
    
        if (r2.equals("minimal") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f6, code lost:
    
        r2 = defpackage.EnumC7521tE1.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d0, code lost:
    
        if (r2.equals("no_image") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d9, code lost:
    
        if (r2.equals("white") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0105, code lost:
    
        r2 = defpackage.EnumC7521tE1.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e2, code lost:
    
        if (r2.equals("solid") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00eb, code lost:
    
        if (r2.equals("plain") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f4, code lost:
    
        if (r2.equals("text_only") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0100, code lost:
    
        if (r2.equals("bright") == false) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x019c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(JSONObject jSONObject, CS cs) {
        C6193nv0 c6193nv0;
        int i;
        String h;
        C6216o02 d;
        Object obj;
        EnumC7521tE1 enumC7521tE1;
        C1438Nv0 c1438Nv0;
        JSONObject jSONObject2;
        EnumC7521tE1 enumC7521tE12;
        C6216o02 c6216o02;
        String str;
        String str2;
        JSONObject jSONObject3;
        C1438Nv0 c1438Nv02;
        EnumC7521tE1 enumC7521tE13;
        byte[] bArr;
        Object h2;
        C6216o02 c6216o022;
        String str3;
        AbstractC1326Mt0 abstractC1326Mt0;
        String str4;
        if (cs instanceof C6193nv0) {
            c6193nv0 = (C6193nv0) cs;
            int i2 = c6193nv0.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6193nv0.Y = i2 - Integer.MIN_VALUE;
                Object obj2 = c6193nv0.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6193nv0.Y;
                if (i != 0) {
                    h = AT0.h(obj2, jSONObject, "quote");
                    if (AbstractC2396Xa2.p(h)) {
                        return AbstractC8195vw.s("success", "message", "Quote ka text to do — kya likhna hai?", false);
                    }
                    C6216o02 c6216o023 = C1642Pu0.a;
                    d = C1642Pu0.d(AbstractC8195vw.k("size", jSONObject), C1642Pu0.b);
                    C2566Yr0 c2566Yr0 = EnumC7521tE1.O;
                    String optString = jSONObject.optString("style");
                    c2566Yr0.getClass();
                    String lowerCase = AbstractC1564Pa2.s0(optString).toString().toLowerCase(Locale.ROOT);
                    Iterator it = EnumC7521tE1.T.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (TX2.b(((EnumC7521tE1) obj).N, lowerCase)) {
                            break;
                        }
                    }
                    EnumC7521tE1 enumC7521tE14 = (EnumC7521tE1) obj;
                    if (enumC7521tE14 == null) {
                        switch (lowerCase.hashCode()) {
                            case -1380798726:
                                break;
                            case -1037711490:
                                break;
                            case 106748362:
                                break;
                            case 109618859:
                                break;
                            case 113101865:
                                break;
                            case 984352093:
                                break;
                            case 1064537505:
                                break;
                            default:
                                enumC7521tE13 = EnumC7521tE1.P;
                                break;
                        }
                        enumC7521tE1 = enumC7521tE13;
                    } else {
                        enumC7521tE1 = enumC7521tE14;
                    }
                    String k = AbstractC8195vw.k("background", jSONObject);
                    if (AbstractC2396Xa2.p(k) || enumC7521tE1 == EnumC7521tE1.R) {
                        c1438Nv0 = this;
                        jSONObject2 = jSONObject;
                        enumC7521tE12 = enumC7521tE1;
                        c6216o02 = d;
                        str = h;
                        str2 = "";
                        bArr = null;
                        LV lv = AbstractC7349sY.b;
                        C6443ov0 c6443ov0 = new C6443ov0(bArr, c1438Nv0, str, jSONObject2, enumC7521tE12, c6216o02, null);
                        c6193nv0.Q = str;
                        c6193nv0.R = c6216o02;
                        c6193nv0.S = str2;
                        c6193nv0.T = null;
                        c6193nv0.U = null;
                        c6193nv0.V = null;
                        c6193nv0.Y = 2;
                        h2 = KX2.h(lv, c6443ov0, c6193nv0);
                        if (h2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6216o022 = c6216o02;
                        str3 = str;
                        obj2 = h2;
                        str4 = (String) obj2;
                        if (str4 != null) {
                        }
                    } else {
                        c6193nv0.Q = this;
                        c6193nv0.R = jSONObject;
                        c6193nv0.S = h;
                        c6193nv0.T = d;
                        c6193nv0.U = enumC7521tE1;
                        c6193nv0.V = "";
                        c6193nv0.Y = 1;
                        obj2 = C1742Qt0.i(this.b, k, d, c6193nv0);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        jSONObject3 = jSONObject;
                        str2 = "";
                        c1438Nv02 = this;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = c6193nv0.S;
                        c6216o022 = (C6216o02) c6193nv0.R;
                        str3 = (String) c6193nv0.Q;
                        LX2.c(obj2);
                        str4 = (String) obj2;
                        if (str4 != null) {
                            return AbstractC8195vw.s("success", "message", "Poster ban gaya tha par gallery me save nahi hua.", false);
                        }
                        C1850Ru0.a.b(str4, "quote: ".concat(AbstractC1564Pa2.p0(60, str3)), c6216o022);
                        String a = c6216o022.a();
                        StringBuilder sb = new StringBuilder("Quote poster ready — ");
                        AbstractC3637di0.o(sb, c6216o022.b, ", ", a, str2);
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(sb, ". Path: ", str4), true);
                    }
                    str2 = c6193nv0.V;
                    enumC7521tE1 = c6193nv0.U;
                    d = c6193nv0.T;
                    h = c6193nv0.S;
                    jSONObject3 = (JSONObject) c6193nv0.R;
                    c1438Nv02 = (C1438Nv0) c6193nv0.Q;
                    LX2.c(obj2);
                }
                abstractC1326Mt0 = (AbstractC1326Mt0) obj2;
                if (!(abstractC1326Mt0 instanceof C1222Lt0)) {
                    enumC7521tE12 = enumC7521tE1;
                    c6216o02 = d;
                    jSONObject2 = jSONObject3;
                    c1438Nv0 = c1438Nv02;
                    String str5 = h;
                    bArr = ((C1222Lt0) abstractC1326Mt0).a;
                    str = str5;
                    LV lv2 = AbstractC7349sY.b;
                    C6443ov0 c6443ov02 = new C6443ov0(bArr, c1438Nv0, str, jSONObject2, enumC7521tE12, c6216o02, null);
                    c6193nv0.Q = str;
                    c6193nv0.R = c6216o02;
                    c6193nv0.S = str2;
                    c6193nv0.T = null;
                    c6193nv0.U = null;
                    c6193nv0.V = null;
                    c6193nv0.Y = 2;
                    h2 = KX2.h(lv2, c6443ov02, c6193nv0);
                    if (h2 == enumC7579tT) {
                    }
                } else {
                    if (!(abstractC1326Mt0 instanceof C1119Kt0)) {
                        throw new RuntimeException();
                    }
                    str2 = AbstractC1815Rl1.g(" (background nahi bana — ", AbstractC1564Pa2.p0(80, ((C1119Kt0) abstractC1326Mt0).a), ", plain gradient laga diya)");
                    enumC7521tE12 = enumC7521tE1;
                    c6216o02 = d;
                    str = h;
                    jSONObject2 = jSONObject3;
                    c1438Nv0 = c1438Nv02;
                    bArr = null;
                    LV lv22 = AbstractC7349sY.b;
                    C6443ov0 c6443ov022 = new C6443ov0(bArr, c1438Nv0, str, jSONObject2, enumC7521tE12, c6216o02, null);
                    c6193nv0.Q = str;
                    c6193nv0.R = c6216o02;
                    c6193nv0.S = str2;
                    c6193nv0.T = null;
                    c6193nv0.U = null;
                    c6193nv0.V = null;
                    c6193nv0.Y = 2;
                    h2 = KX2.h(lv22, c6443ov022, c6193nv0);
                    if (h2 == enumC7579tT) {
                    }
                }
            }
        }
        c6193nv0 = new C6193nv0(this, cs);
        Object obj22 = c6193nv0.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6193nv0.Y;
        if (i != 0) {
        }
        abstractC1326Mt0 = (AbstractC1326Mt0) obj22;
        if (!(abstractC1326Mt0 instanceof C1222Lt0)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(byte[] bArr, String str, String str2, String str3, String str4, CS cs) {
        C6693pv0 c6693pv0;
        int i;
        String str5;
        String str6;
        String str7;
        C1438Nv0 c1438Nv0;
        String str8;
        C2058Tu0 c2058Tu0;
        String str9;
        String str10;
        C2058Tu0 c2058Tu02;
        String str11;
        if (cs instanceof C6693pv0) {
            c6693pv0 = (C6693pv0) cs;
            int i2 = c6693pv0.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6693pv0.Y = i2 - Integer.MIN_VALUE;
                C6693pv0 c6693pv02 = c6693pv0;
                Object obj = c6693pv02.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6693pv02.Y;
                if (i != 0) {
                    LX2.c(obj);
                    RV rv = AbstractC7349sY.a;
                    C6943qv0 c6943qv0 = new C6943qv0(this, bArr, null);
                    c6693pv02.Q = this;
                    str5 = str;
                    c6693pv02.R = str5;
                    c6693pv02.S = str2;
                    str6 = str3;
                    c6693pv02.T = str6;
                    str7 = str4;
                    c6693pv02.U = str7;
                    c6693pv02.Y = 1;
                    obj = KX2.h(rv, c6943qv0, c6693pv02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1438Nv0 = this;
                    str8 = str2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C2058Tu0 c2058Tu03 = c6693pv02.V;
                        str9 = c6693pv02.U;
                        String str12 = c6693pv02.T;
                        String str13 = c6693pv02.S;
                        String str14 = c6693pv02.R;
                        C1438Nv0 c1438Nv02 = c6693pv02.Q;
                        LX2.c(obj);
                        c2058Tu02 = c2058Tu03;
                        c1438Nv0 = c1438Nv02;
                        str10 = str12;
                        str8 = str13;
                        str5 = str14;
                        str11 = (String) obj;
                        if (str11 != null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Edit ban gaya tha (", str5, ") par gallery me save nahi hua — isliye abhi koi edited photo NAHI hai."), false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s.put("_reason", "error");
                            }
                            return s;
                        }
                        C6216o02 c6216o02 = c2058Tu02.b;
                        c6693pv02.Q = null;
                        c6693pv02.R = null;
                        c6693pv02.S = null;
                        c6693pv02.T = null;
                        c6693pv02.U = null;
                        c6693pv02.V = null;
                        c6693pv02.Y = 3;
                        obj = c1438Nv0.f(str11, c6216o02, str5, str8, str10, str9, "", c6693pv02);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    String str15 = c6693pv02.U;
                    String str16 = c6693pv02.T;
                    str8 = c6693pv02.S;
                    String str17 = c6693pv02.R;
                    C1438Nv0 c1438Nv03 = c6693pv02.Q;
                    LX2.c(obj);
                    str7 = str15;
                    c1438Nv0 = c1438Nv03;
                    str6 = str16;
                    str5 = str17;
                }
                c2058Tu0 = (C2058Tu0) obj;
                if (c2058Tu0 != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str5, " ne jo bheja wo photo ki tarah khula nahi — edit NAHI hua. Dobara try karun?"), false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s2.put("_reason", "error");
                    }
                    return s2;
                }
                String p0 = AbstractC1564Pa2.p0(200, str6);
                C6216o02 c6216o022 = c2058Tu0.b;
                C2158Ut0 c2158Ut0 = new C2158Ut0(c6216o022.c, c6216o022.d, p0, c6216o022.b, "edit");
                LV lv = AbstractC7349sY.b;
                C7192rv0 c7192rv0 = new C7192rv0(c1438Nv0, str6, c2058Tu0, c2158Ut0, null);
                c6693pv02.Q = c1438Nv0;
                c6693pv02.R = str5;
                c6693pv02.S = str8;
                c6693pv02.T = str6;
                c6693pv02.U = str7;
                c6693pv02.V = c2058Tu0;
                c6693pv02.Y = 2;
                Object h = KX2.h(lv, c7192rv0, c6693pv02);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                str9 = str7;
                str10 = str6;
                obj = h;
                c2058Tu02 = c2058Tu0;
                str11 = (String) obj;
                if (str11 != null) {
                }
            }
        }
        c6693pv0 = new C6693pv0(this, cs);
        C6693pv0 c6693pv022 = c6693pv0;
        Object obj2 = c6693pv022.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6693pv022.Y;
        if (i != 0) {
        }
        c2058Tu0 = (C2058Tu0) obj2;
        if (c2058Tu0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(String str, AI1 ai1, CS cs) {
        C7442sv0 c7442sv0;
        int i;
        if (cs instanceof C7442sv0) {
            c7442sv0 = (C7442sv0) cs;
            int i2 = c7442sv0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7442sv0.S = i2 - Integer.MIN_VALUE;
                Object obj = c7442sv0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7442sv0.S;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C7692tv0 c7692tv0 = new C7692tv0(ai1, this, str, null);
                    c7442sv0.S = 1;
                    obj = KX2.h(lv, c7692tv0, c7442sv0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((SK1) obj).N;
            }
        }
        c7442sv0 = new C7442sv0(this, cs);
        Object obj2 = c7442sv0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7442sv0.S;
        if (i != 0) {
        }
        return ((SK1) obj2).N;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(String str, CS cs) {
        C7942uv0 c7942uv0;
        int i;
        if (cs instanceof C7942uv0) {
            c7942uv0 = (C7942uv0) cs;
            int i2 = c7942uv0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7942uv0.S = i2 - Integer.MIN_VALUE;
                C7942uv0 c7942uv02 = c7942uv0;
                Object obj = c7942uv02.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7942uv02.S;
                if (i != 0) {
                    LX2.c(obj);
                    OY1 oy1 = OY1.a;
                    c7942uv02.S = 1;
                    obj = oy1.a(4000L, c7942uv02, this.a, str);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return !((Boolean) obj).booleanValue() ? " Photo user ki screen pe 'Meri photos' me khul gayi hai - wo use abhi dekh rahe hain; dobara kholne ki zarurat nahi." : " Photo screen pe apne aap nahi khul payi - user dekhna chahe to 'Meri photos' me hai.";
            }
        }
        c7942uv0 = new C7942uv0(this, cs);
        C7942uv0 c7942uv022 = c7942uv0;
        Object obj2 = c7942uv022.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7942uv022.S;
        if (i != 0) {
        }
        if (!((Boolean) obj2).booleanValue()) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x002e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0420 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:16:0x061a, B:18:0x0622, B:20:0x0628, B:21:0x0649, B:27:0x0650, B:28:0x0647, B:33:0x05f3, B:35:0x05f7, B:64:0x04f9, B:66:0x04fe, B:68:0x0502, B:72:0x0510, B:74:0x0544, B:75:0x054f, B:81:0x056e, B:84:0x0579, B:90:0x0590, B:91:0x059b, B:96:0x00e2, B:100:0x045d, B:110:0x040e, B:112:0x0420, B:113:0x0429, B:126:0x03a1, B:129:0x03a7, B:132:0x03b6, B:138:0x03cf, B:140:0x03dc, B:142:0x03e5, B:185:0x04cf), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0456 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03dc A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:16:0x061a, B:18:0x0622, B:20:0x0628, B:21:0x0649, B:27:0x0650, B:28:0x0647, B:33:0x05f3, B:35:0x05f7, B:64:0x04f9, B:66:0x04fe, B:68:0x0502, B:72:0x0510, B:74:0x0544, B:75:0x054f, B:81:0x056e, B:84:0x0579, B:90:0x0590, B:91:0x059b, B:96:0x00e2, B:100:0x045d, B:110:0x040e, B:112:0x0420, B:113:0x0429, B:126:0x03a1, B:129:0x03a7, B:132:0x03b6, B:138:0x03cf, B:140:0x03dc, B:142:0x03e5, B:185:0x04cf), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0339 A[Catch: all -> 0x0480, TRY_LEAVE, TryCatch #0 {all -> 0x0480, blocks: (B:154:0x0335, B:157:0x0339, B:160:0x0341, B:163:0x034a), top: B:153:0x0335 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04cf A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:16:0x061a, B:18:0x0622, B:20:0x0628, B:21:0x0649, B:27:0x0650, B:28:0x0647, B:33:0x05f3, B:35:0x05f7, B:64:0x04f9, B:66:0x04fe, B:68:0x0502, B:72:0x0510, B:74:0x0544, B:75:0x054f, B:81:0x056e, B:84:0x0579, B:90:0x0590, B:91:0x059b, B:96:0x00e2, B:100:0x045d, B:110:0x040e, B:112:0x0420, B:113:0x0429, B:126:0x03a1, B:129:0x03a7, B:132:0x03b6, B:138:0x03cf, B:140:0x03dc, B:142:0x03e5, B:185:0x04cf), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0622 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:16:0x061a, B:18:0x0622, B:20:0x0628, B:21:0x0649, B:27:0x0650, B:28:0x0647, B:33:0x05f3, B:35:0x05f7, B:64:0x04f9, B:66:0x04fe, B:68:0x0502, B:72:0x0510, B:74:0x0544, B:75:0x054f, B:81:0x056e, B:84:0x0579, B:90:0x0590, B:91:0x059b, B:96:0x00e2, B:100:0x045d, B:110:0x040e, B:112:0x0420, B:113:0x0429, B:126:0x03a1, B:129:0x03a7, B:132:0x03b6, B:138:0x03cf, B:140:0x03dc, B:142:0x03e5, B:185:0x04cf), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02f3 A[Catch: all -> 0x04af, TryCatch #7 {all -> 0x04af, blocks: (B:201:0x02dc, B:203:0x02f3, B:205:0x02f7), top: B:200:0x02dc }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0287 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0650 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:16:0x061a, B:18:0x0622, B:20:0x0628, B:21:0x0649, B:27:0x0650, B:28:0x0647, B:33:0x05f3, B:35:0x05f7, B:64:0x04f9, B:66:0x04fe, B:68:0x0502, B:72:0x0510, B:74:0x0544, B:75:0x054f, B:81:0x056e, B:84:0x0579, B:90:0x0590, B:91:0x059b, B:96:0x00e2, B:100:0x045d, B:110:0x040e, B:112:0x0420, B:113:0x0429, B:126:0x03a1, B:129:0x03a7, B:132:0x03b6, B:138:0x03cf, B:140:0x03dc, B:142:0x03e5, B:185:0x04cf), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x05f7 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:16:0x061a, B:18:0x0622, B:20:0x0628, B:21:0x0649, B:27:0x0650, B:28:0x0647, B:33:0x05f3, B:35:0x05f7, B:64:0x04f9, B:66:0x04fe, B:68:0x0502, B:72:0x0510, B:74:0x0544, B:75:0x054f, B:81:0x056e, B:84:0x0579, B:90:0x0590, B:91:0x059b, B:96:0x00e2, B:100:0x045d, B:110:0x040e, B:112:0x0420, B:113:0x0429, B:126:0x03a1, B:129:0x03a7, B:132:0x03b6, B:138:0x03cf, B:140:0x03dc, B:142:0x03e5, B:185:0x04cf), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x05c6 A[Catch: all -> 0x05ed, TRY_LEAVE, TryCatch #6 {all -> 0x05ed, blocks: (B:44:0x05c0, B:46:0x05c6), top: B:43:0x05c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x04fe A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:16:0x061a, B:18:0x0622, B:20:0x0628, B:21:0x0649, B:27:0x0650, B:28:0x0647, B:33:0x05f3, B:35:0x05f7, B:64:0x04f9, B:66:0x04fe, B:68:0x0502, B:72:0x0510, B:74:0x0544, B:75:0x054f, B:81:0x056e, B:84:0x0579, B:90:0x0590, B:91:0x059b, B:96:0x00e2, B:100:0x045d, B:110:0x040e, B:112:0x0420, B:113:0x0429, B:126:0x03a1, B:129:0x03a7, B:132:0x03b6, B:138:0x03cf, B:140:0x03dc, B:142:0x03e5, B:185:0x04cf), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x059b A[Catch: all -> 0x0052, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:16:0x061a, B:18:0x0622, B:20:0x0628, B:21:0x0649, B:27:0x0650, B:28:0x0647, B:33:0x05f3, B:35:0x05f7, B:64:0x04f9, B:66:0x04fe, B:68:0x0502, B:72:0x0510, B:74:0x0544, B:75:0x054f, B:81:0x056e, B:84:0x0579, B:90:0x0590, B:91:0x059b, B:96:0x00e2, B:100:0x045d, B:110:0x040e, B:112:0x0420, B:113:0x0429, B:126:0x03a1, B:129:0x03a7, B:132:0x03b6, B:138:0x03cf, B:140:0x03dc, B:142:0x03e5, B:185:0x04cf), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.ConcurrentHashMap$KeySetView, java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v38, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(String str, C6216o02 c6216o02, CS cs) {
        C8192vv0 c8192vv0;
        String str2;
        String a;
        boolean a2;
        String str3;
        C1438Nv0 c1438Nv0;
        C1438Nv0 c1438Nv02;
        Object h;
        String str4;
        boolean z;
        String str5;
        String str6;
        String localDate;
        String str7;
        String str8;
        Object h2;
        String str9;
        C1438Nv0 c1438Nv03;
        AI1 ai1;
        long j;
        C6216o02 c6216o022;
        String str10;
        long j2;
        EI1 d;
        String str11;
        Object obj;
        String str12;
        String str13;
        String str14;
        String str15;
        AI1 ai12;
        String str16;
        String str17;
        boolean z2;
        String str18;
        C1438Nv0 c1438Nv04;
        EI1 ei1;
        String str19;
        FI1 fi1;
        long j3;
        String str20;
        C1438Nv0 c1438Nv05;
        C6216o02 c6216o023;
        String str21;
        String str22;
        AI1 ai13;
        String str23;
        byte[] bArr;
        Object obj2;
        EI1 ei12;
        boolean z3;
        Object obj3;
        C6216o02 c6216o024;
        boolean z4;
        String str24;
        EI1 ei13;
        String str25;
        String str26;
        String str27;
        String str28;
        boolean z5;
        String str29;
        C0573Fm2 c0573Fm2;
        String k;
        boolean z6;
        int i;
        String str30;
        C1438Nv0 c1438Nv06;
        EI1 ei14;
        String str31;
        String str32;
        JSONObject jSONObject;
        EI1 ei15;
        String str33;
        String str34;
        String str35;
        JSONObject jSONObject2;
        boolean z7;
        JSONObject jSONObject3;
        C1438Nv0 c1438Nv07;
        boolean z8;
        boolean z9;
        String str36;
        boolean z10;
        C6216o02 c6216o025 = c6216o02;
        boolean z11 = "";
        try {
            try {
                if (cs instanceof C8192vv0) {
                    c8192vv0 = (C8192vv0) cs;
                    int i2 = c8192vv0.d0;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c8192vv0.d0 = i2 - Integer.MIN_VALUE;
                        Object obj4 = c8192vv0.b0;
                        Object obj5 = EnumC7579tT.N;
                        str2 = c8192vv0.d0;
                        switch (str2) {
                            case 0:
                                LX2.c(obj4);
                                a = DI1.a(c6216o02);
                                C5744m71 c5744m71 = C2586Yw0.a;
                                a2 = C2586Yw0.a();
                                String f = a2 ? AbstractC3184bu0.f() : "";
                                if (a2) {
                                    AbstractC3184bu0.a.add(f);
                                    C2262Vt0 c2262Vt0 = new C2262Vt0(f, DI1.b(str), a, c6216o025.b, c6216o025.c, c6216o025.d, System.currentTimeMillis());
                                    LV lv = AbstractC7349sY.b;
                                    C8442wv0 c8442wv0 = new C8442wv0(this, c2262Vt0, null);
                                    c8192vv0.Q = this;
                                    str3 = str;
                                    c8192vv0.R = str3;
                                    c8192vv0.S = c6216o025;
                                    c8192vv0.T = a;
                                    c8192vv0.U = f;
                                    c8192vv0.Y = a2;
                                    c8192vv0.d0 = 1;
                                    if (KX2.h(lv, c8442wv0, c8192vv0) == obj5) {
                                        return obj5;
                                    }
                                    c1438Nv02 = this;
                                    str5 = f;
                                    c1438Nv0 = c1438Nv02;
                                    str2 = str5;
                                    try {
                                        LV lv2 = AbstractC7349sY.b;
                                        C0191Bv0 c0191Bv0 = new C0191Bv0(str3, a, str2, null);
                                        c8192vv0.Q = c1438Nv0;
                                        c8192vv0.R = str3;
                                        c8192vv0.S = c6216o025;
                                        c8192vv0.T = str2;
                                        c8192vv0.U = null;
                                        c8192vv0.Y = a2;
                                        c8192vv0.d0 = 2;
                                        h = KX2.h(lv2, c0191Bv0, c8192vv0);
                                        if (h == obj5) {
                                            return obj5;
                                        }
                                        str4 = str2;
                                        z = a2;
                                        obj4 = h;
                                        C6216o02 c6216o026 = c6216o025;
                                        String str37 = str3;
                                        AI1 ai14 = (AI1) obj4;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        ZoneId zoneId = GI1.a;
                                        str6 = "";
                                        localDate = Instant.ofEpochMilli(currentTimeMillis).atZone(GI1.a).toLocalDate().toString();
                                        LV lv3 = AbstractC7349sY.b;
                                        str7 = " ";
                                        str8 = "_reason";
                                        C0399Dv0 c0399Dv0 = new C0399Dv0(c1438Nv0, null);
                                        c8192vv0.Q = c1438Nv0;
                                        c8192vv0.R = str37;
                                        c8192vv0.S = c6216o026;
                                        c8192vv0.T = str4;
                                        c8192vv0.U = ai14;
                                        c8192vv0.V = localDate;
                                        c8192vv0.Y = z;
                                        c8192vv0.Z = currentTimeMillis;
                                        c8192vv0.d0 = 3;
                                        h2 = KX2.h(lv3, c0399Dv0, c8192vv0);
                                        if (h2 != obj5) {
                                            return obj5;
                                        }
                                        str9 = str37;
                                        c1438Nv03 = c1438Nv0;
                                        ai1 = ai14;
                                        obj4 = h2;
                                        j = currentTimeMillis;
                                        c6216o022 = c6216o026;
                                        str10 = str4;
                                        j2 = j;
                                        try {
                                            FI1 fi12 = (FI1) obj4;
                                            d = GI1.d(ai1, fi12, j2, false, 24);
                                            str11 = "message";
                                            if (d.a == 1) {
                                                obj = obj5;
                                                str12 = "success";
                                                str13 = str7;
                                                str14 = str8;
                                                str15 = str11;
                                            } else if (ai1 instanceof C8037vI1) {
                                                RV rv = AbstractC7349sY.a;
                                                str19 = "success";
                                                C0087Av0 c0087Av0 = new C0087Av0((C8037vI1) ai1, c6216o022, null);
                                                c8192vv0.Q = c1438Nv03;
                                                c8192vv0.R = str9;
                                                c8192vv0.S = c6216o022;
                                                c8192vv0.T = str10;
                                                c8192vv0.U = ai1;
                                                c8192vv0.V = localDate;
                                                c8192vv0.W = fi12;
                                                c8192vv0.X = d;
                                                c8192vv0.Y = z;
                                                c8192vv0.Z = j2;
                                                c8192vv0.d0 = 4;
                                                obj5 = KX2.h(rv, c0087Av0, c8192vv0);
                                                obj = obj5;
                                                if (obj5 == obj) {
                                                    return obj;
                                                }
                                                fi1 = fi12;
                                                obj4 = obj5;
                                                j3 = j2;
                                                ai12 = ai1;
                                                str20 = localDate;
                                                z11 = z;
                                                str2 = str10;
                                                String str38 = str9;
                                                c1438Nv05 = c1438Nv03;
                                                c6216o023 = c6216o022;
                                                str21 = str38;
                                                try {
                                                    bArr = (byte[]) obj4;
                                                    try {
                                                        if (bArr == null) {
                                                            try {
                                                                obj2 = obj;
                                                                ei12 = d;
                                                                z3 = z11;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                obj5 = z11;
                                                            }
                                                            try {
                                                                C2158Ut0 c2158Ut0 = new C2158Ut0(str21, c6216o023.b, c6216o023.c, c6216o023.d, "relay", ((C8037vI1) ai12).d, str2, ((C8037vI1) ai12).e);
                                                                LV lv4 = AbstractC7349sY.b;
                                                                C0295Cv0 c0295Cv0 = new C0295Cv0(c1438Nv05, str21, bArr, c2158Ut0, null);
                                                                c8192vv0.Q = c1438Nv05;
                                                                c8192vv0.R = str21;
                                                                c8192vv0.S = c6216o023;
                                                                c8192vv0.T = str2;
                                                                c8192vv0.U = ai12;
                                                                c8192vv0.V = str20;
                                                                c8192vv0.W = ei12;
                                                                c8192vv0.X = null;
                                                                c8192vv0.Y = z3;
                                                                c8192vv0.d0 = 5;
                                                                Object h3 = KX2.h(lv4, c0295Cv0, c8192vv0);
                                                                obj3 = obj2;
                                                                if (h3 == obj3) {
                                                                    return obj3;
                                                                }
                                                                c6216o024 = c6216o023;
                                                                z4 = z3 ? 1 : 0;
                                                                str24 = str20;
                                                                ei13 = ei12;
                                                                obj4 = h3;
                                                                str25 = str2;
                                                                str26 = (String) obj4;
                                                                if (str26 != null) {
                                                                    String str39 = (!z4 || ((C8037vI1) ai12).d.length() <= 0) ? "Image ban gayi thi par gallery me save nahi hui." : "Image ban gayi thi par abhi gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me rahegi - wahan se download ho jayegi, aur agli baar main khud bhi save karne ki koshish karungi.";
                                                                    JSONObject jSONObject4 = new JSONObject();
                                                                    jSONObject4.put(str19, false);
                                                                    jSONObject4.put(str11, str39);
                                                                    if (!AbstractC2396Xa2.p("error")) {
                                                                        jSONObject4.put(str8, "error");
                                                                    }
                                                                    if (z4) {
                                                                        AbstractC3184bu0.a.remove(str25);
                                                                    }
                                                                    return jSONObject4;
                                                                }
                                                                C1850Ru0.a.b(str26, str21, c6216o024);
                                                                str29 = str25;
                                                                if (ei13.c) {
                                                                    LV lv5 = AbstractC7349sY.b;
                                                                    C8692xv0 c8692xv0 = new C8692xv0(c1438Nv05, str24, null);
                                                                    c8192vv0.Q = c1438Nv05;
                                                                    c8192vv0.R = c6216o024;
                                                                    c8192vv0.S = str25;
                                                                    c8192vv0.T = ei13;
                                                                    c8192vv0.U = str26;
                                                                    c8192vv0.V = null;
                                                                    c8192vv0.W = null;
                                                                    c8192vv0.Y = z4;
                                                                    c8192vv0.d0 = 6;
                                                                    if (KX2.h(lv5, c8692xv0, c8192vv0) == obj3) {
                                                                        return obj3;
                                                                    }
                                                                    str27 = str26;
                                                                    str28 = str25;
                                                                    z5 = z4;
                                                                    str26 = str27;
                                                                    z4 = z5;
                                                                    str29 = str28;
                                                                }
                                                                c0573Fm2 = C0573Fm2.a;
                                                                ZoneId zoneId2 = GI1.a;
                                                                String str40 = c6216o024.b;
                                                                String a3 = c6216o024.a();
                                                                String str41 = ei13.b;
                                                                k = AbstractC5894mj.k(str41.length() <= 0 ? str7.concat(str41) : str6, " Path: ", str26, AbstractC8195vw.o("Image ban gayi aur gallery me save ho gayi - ", str40, ", ", a3, "."));
                                                                c8192vv0.Q = str29;
                                                                c8192vv0.R = c0573Fm2;
                                                                c8192vv0.S = k;
                                                                c8192vv0.T = null;
                                                                c8192vv0.U = null;
                                                                c8192vv0.V = null;
                                                                c8192vv0.W = null;
                                                                c8192vv0.Y = z4;
                                                                z6 = true;
                                                                c8192vv0.a0 = 1;
                                                                c8192vv0.d0 = 7;
                                                                obj4 = c1438Nv05.t(str26, c8192vv0);
                                                                if (obj4 != obj3) {
                                                                    return obj3;
                                                                }
                                                                i = 1;
                                                                str30 = str29;
                                                                JSONObject c = C0573Fm2.c(c0573Fm2, i == 0 ? z6 : false, k + obj4);
                                                                if (z4) {
                                                                    AbstractC3184bu0.a.remove(str30);
                                                                }
                                                                return c;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                obj5 = z3 ? 1 : 0;
                                                                z11 = obj5;
                                                                if (z11 != 0) {
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                        String str42 = str7;
                                                        str15 = str11;
                                                        str12 = str19;
                                                        z2 = z11;
                                                        str14 = str8;
                                                        String str43 = str21;
                                                        c6216o022 = c6216o023;
                                                        ei1 = GI1.d(new C6788qI1("not a picture"), fi1, j3, false, 24);
                                                        c1438Nv04 = c1438Nv05;
                                                        str17 = str20;
                                                        str13 = str42;
                                                        str16 = str43;
                                                        str18 = str2;
                                                        if (z2) {
                                                            c8192vv0.Q = c1438Nv04;
                                                            c8192vv0.R = str16;
                                                            c8192vv0.S = c6216o022;
                                                            c8192vv0.T = str18;
                                                            c8192vv0.U = ai12;
                                                            c8192vv0.V = str17;
                                                            c8192vv0.W = ei1;
                                                            c8192vv0.X = null;
                                                            c8192vv0.Y = z2;
                                                            c8192vv0.d0 = 8;
                                                            if (c1438Nv04.s(str18, ai12, c8192vv0) == obj) {
                                                                return obj;
                                                            }
                                                            String str44 = str18;
                                                            str22 = str17;
                                                            ai13 = ai12;
                                                            str23 = str44;
                                                            z2 = z2;
                                                            c1438Nv04 = c1438Nv04;
                                                            String str45 = str23;
                                                            ai12 = ai13;
                                                            str17 = str22;
                                                            str18 = str45;
                                                        }
                                                        if (ei1.a != 3) {
                                                            if (ai12 instanceof C8287wI1) {
                                                                if (((C8287wI1) ai12).b > 0) {
                                                                    C1779Rc1.X = new HB1(str16, c6216o022.a(), System.currentTimeMillis(), AbstractC0389Ds2.a.get(), ((C8287wI1) ai12).b, ((C8287wI1) ai12).c);
                                                                    ZoneId zoneId3 = GI1.a;
                                                                    int i3 = ((C8287wI1) ai12).b;
                                                                    int i4 = ((C8287wI1) ai12).c;
                                                                    String j4 = AbstractC8195vw.j("Ye photo normal tareeke se NAHI bani (wahan mana ho gayi). Premium tareeke se ban sakti hai. User se POOCHO: 'Ye premium tareeke se bana doon? Tumhari ", i4 > 0 ? AbstractC5894mj.i("is hafte ki ", i4, " premium photos me se") : "premium photos me se", " 1 kategi (", i3, " bachi hain).' Wo haan bole tabhi generate_image ko premium=true ke saath bulao (wahi photo). Na bole to mat banao. Khud se dobara mat bhejo. Photo abhi NAHI bani.");
                                                                    JSONObject jSONObject5 = new JSONObject();
                                                                    jSONObject5.put(str12, false);
                                                                    jSONObject5.put(str15, j4);
                                                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                                                        jSONObject5.put(str14, "needs_input");
                                                                    }
                                                                    if (z2) {
                                                                        AbstractC3184bu0.a.remove(str18);
                                                                    }
                                                                    return jSONObject5;
                                                                }
                                                            }
                                                            String str46 = ei1.b;
                                                            JSONObject jSONObject6 = new JSONObject();
                                                            jSONObject6.put(str12, false);
                                                            jSONObject6.put(str15, str46);
                                                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                                                jSONObject6.put(str14, "blocked_by_policy");
                                                            }
                                                            if (z2) {
                                                                AbstractC3184bu0.a.remove(str18);
                                                            }
                                                            return jSONObject6;
                                                        }
                                                        c8192vv0.Q = c1438Nv04;
                                                        c8192vv0.R = str18;
                                                        c8192vv0.S = str17;
                                                        c8192vv0.T = ei1;
                                                        c8192vv0.U = null;
                                                        c8192vv0.V = null;
                                                        c8192vv0.W = null;
                                                        c8192vv0.X = null;
                                                        c8192vv0.Y = z2;
                                                        c8192vv0.d0 = 9;
                                                        obj4 = c1438Nv04.j(str16, c8192vv0);
                                                        if (obj4 == obj) {
                                                            return obj;
                                                        }
                                                        c1438Nv06 = c1438Nv04;
                                                        String str47 = str18;
                                                        ei14 = ei1;
                                                        str31 = str17;
                                                        str32 = str47;
                                                        z11 = z2;
                                                        try {
                                                            jSONObject = (JSONObject) obj4;
                                                            if (ei14.d) {
                                                                ei15 = ei14;
                                                                str33 = str32;
                                                                z7 = z11;
                                                                z9 = z7;
                                                                if (ei15.e) {
                                                                }
                                                                if (ei15.f.length() > 0) {
                                                                }
                                                                str36 = ei15.b;
                                                                if (str36.length() == 0) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                return jSONObject;
                                                            }
                                                            LV lv6 = AbstractC7349sY.b;
                                                            C8942yv0 c8942yv0 = new C8942yv0(c1438Nv06, str31, null);
                                                            c8192vv0.Q = c1438Nv06;
                                                            c8192vv0.R = str32;
                                                            c8192vv0.S = str31;
                                                            c8192vv0.T = ei14;
                                                            c8192vv0.U = jSONObject;
                                                            c8192vv0.Y = z11;
                                                            c8192vv0.d0 = 10;
                                                            if (KX2.h(lv6, c8942yv0, c8192vv0) == obj) {
                                                                return obj;
                                                            }
                                                            str34 = str32;
                                                            str35 = str31;
                                                            jSONObject2 = jSONObject;
                                                            z8 = z11;
                                                            jSONObject = jSONObject2;
                                                            str31 = str35;
                                                            ei15 = ei14;
                                                            str33 = str34;
                                                            z7 = z8;
                                                            z9 = z7;
                                                            if (ei15.e) {
                                                                LV lv7 = AbstractC7349sY.b;
                                                                C9192zv0 c9192zv0 = new C9192zv0(c1438Nv06, str31, null);
                                                                c8192vv0.Q = c1438Nv06;
                                                                c8192vv0.R = str33;
                                                                c8192vv0.S = ei15;
                                                                c8192vv0.T = jSONObject;
                                                                c8192vv0.U = null;
                                                                c8192vv0.Y = z7;
                                                                c8192vv0.d0 = 11;
                                                                if (KX2.h(lv7, c9192zv0, c8192vv0) == obj) {
                                                                    return obj;
                                                                }
                                                                jSONObject3 = jSONObject;
                                                                c1438Nv07 = c1438Nv06;
                                                                z10 = z7;
                                                                jSONObject = jSONObject3;
                                                                c1438Nv06 = c1438Nv07;
                                                                z9 = z10;
                                                            }
                                                            if (ei15.f.length() > 0 || !jSONObject.optBoolean(str12)) {
                                                                str36 = ei15.b;
                                                            } else {
                                                                str36 = AbstractC1564Pa2.s0(ei15.b + str13 + ei15.f).toString();
                                                            }
                                                            if (str36.length() == 0) {
                                                                c1438Nv06.getClass();
                                                                jSONObject = n(str36, jSONObject);
                                                            }
                                                            if (z9) {
                                                                AbstractC3184bu0.a.remove(str33);
                                                            }
                                                            return jSONObject;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            str2 = str32;
                                                            if (z11 != 0) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                }
                                            } else {
                                                obj = obj5;
                                                str12 = "success";
                                                str13 = str7;
                                                str14 = str8;
                                                str15 = str11;
                                            }
                                            ai12 = ai1;
                                            str16 = str9;
                                            str17 = localDate;
                                            z2 = z;
                                            str18 = str10;
                                            c1438Nv04 = c1438Nv03;
                                            ei1 = d;
                                            if (z2) {
                                            }
                                            if (ei1.a != 3) {
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            z11 = z;
                                            str2 = str10;
                                            if (z11 != 0) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        z11 = a2;
                                        if (z11 != 0) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    str3 = str;
                                    c1438Nv0 = this;
                                    str2 = f;
                                    LV lv22 = AbstractC7349sY.b;
                                    C0191Bv0 c0191Bv02 = new C0191Bv0(str3, a, str2, null);
                                    c8192vv0.Q = c1438Nv0;
                                    c8192vv0.R = str3;
                                    c8192vv0.S = c6216o025;
                                    c8192vv0.T = str2;
                                    c8192vv0.U = null;
                                    c8192vv0.Y = a2;
                                    c8192vv0.d0 = 2;
                                    h = KX2.h(lv22, c0191Bv02, c8192vv0);
                                    if (h == obj5) {
                                    }
                                }
                                break;
                            case 1:
                                boolean z12 = c8192vv0.Y;
                                String str48 = (String) c8192vv0.U;
                                a = (String) c8192vv0.T;
                                C6216o02 c6216o027 = (C6216o02) c8192vv0.S;
                                String str49 = (String) c8192vv0.R;
                                c1438Nv02 = (C1438Nv0) c8192vv0.Q;
                                LX2.c(obj4);
                                a2 = z12;
                                c6216o025 = c6216o027;
                                str3 = str49;
                                str5 = str48;
                                c1438Nv0 = c1438Nv02;
                                str2 = str5;
                                LV lv222 = AbstractC7349sY.b;
                                C0191Bv0 c0191Bv022 = new C0191Bv0(str3, a, str2, null);
                                c8192vv0.Q = c1438Nv0;
                                c8192vv0.R = str3;
                                c8192vv0.S = c6216o025;
                                c8192vv0.T = str2;
                                c8192vv0.U = null;
                                c8192vv0.Y = a2;
                                c8192vv0.d0 = 2;
                                h = KX2.h(lv222, c0191Bv022, c8192vv0);
                                if (h == obj5) {
                                }
                                break;
                            case 2:
                                z = c8192vv0.Y;
                                str4 = (String) c8192vv0.T;
                                c6216o025 = (C6216o02) c8192vv0.S;
                                str3 = (String) c8192vv0.R;
                                c1438Nv0 = (C1438Nv0) c8192vv0.Q;
                                try {
                                    LX2.c(obj4);
                                    C6216o02 c6216o0262 = c6216o025;
                                    String str372 = str3;
                                    AI1 ai142 = (AI1) obj4;
                                    long currentTimeMillis2 = System.currentTimeMillis();
                                    ZoneId zoneId4 = GI1.a;
                                    str6 = "";
                                    localDate = Instant.ofEpochMilli(currentTimeMillis2).atZone(GI1.a).toLocalDate().toString();
                                    LV lv32 = AbstractC7349sY.b;
                                    str7 = " ";
                                    str8 = "_reason";
                                    C0399Dv0 c0399Dv02 = new C0399Dv0(c1438Nv0, null);
                                    c8192vv0.Q = c1438Nv0;
                                    c8192vv0.R = str372;
                                    c8192vv0.S = c6216o0262;
                                    c8192vv0.T = str4;
                                    c8192vv0.U = ai142;
                                    c8192vv0.V = localDate;
                                    c8192vv0.Y = z;
                                    c8192vv0.Z = currentTimeMillis2;
                                    c8192vv0.d0 = 3;
                                    h2 = KX2.h(lv32, c0399Dv02, c8192vv0);
                                    if (h2 != obj5) {
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    z11 = z;
                                    str2 = str4;
                                    if (z11 != 0) {
                                    }
                                    throw th;
                                }
                                break;
                            case 3:
                                long j5 = c8192vv0.Z;
                                boolean z13 = c8192vv0.Y;
                                String str50 = c8192vv0.V;
                                ai1 = (AI1) c8192vv0.U;
                                str10 = (String) c8192vv0.T;
                                c6216o022 = (C6216o02) c8192vv0.S;
                                String str51 = (String) c8192vv0.R;
                                c1438Nv03 = (C1438Nv0) c8192vv0.Q;
                                try {
                                    LX2.c(obj4);
                                    str9 = str51;
                                    str7 = " ";
                                    str8 = "_reason";
                                    str6 = "";
                                    localDate = str50;
                                    j = j5;
                                    z = z13;
                                    j2 = j;
                                    FI1 fi122 = (FI1) obj4;
                                    d = GI1.d(ai1, fi122, j2, false, 24);
                                    str11 = "message";
                                    if (d.a == 1) {
                                    }
                                    ai12 = ai1;
                                    str16 = str9;
                                    str17 = localDate;
                                    z2 = z;
                                    str18 = str10;
                                    c1438Nv04 = c1438Nv03;
                                    ei1 = d;
                                    if (z2) {
                                    }
                                    if (ei1.a != 3) {
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    z11 = z13;
                                    str2 = str10;
                                    if (z11 != 0) {
                                    }
                                    throw th;
                                }
                                break;
                            case 4:
                                long j6 = c8192vv0.Z;
                                boolean z14 = c8192vv0.Y;
                                EI1 ei16 = c8192vv0.X;
                                FI1 fi13 = (FI1) c8192vv0.W;
                                String str52 = c8192vv0.V;
                                AI1 ai15 = (AI1) c8192vv0.U;
                                String str53 = (String) c8192vv0.T;
                                C6216o02 c6216o028 = (C6216o02) c8192vv0.S;
                                String str54 = (String) c8192vv0.R;
                                C1438Nv0 c1438Nv08 = (C1438Nv0) c8192vv0.Q;
                                try {
                                    LX2.c(obj4);
                                    c1438Nv05 = c1438Nv08;
                                    j3 = j6;
                                    fi1 = fi13;
                                    str8 = "_reason";
                                    str11 = "message";
                                    str19 = "success";
                                    str20 = str52;
                                    str2 = str53;
                                    c6216o023 = c6216o028;
                                    str6 = "";
                                    obj = obj5;
                                    z11 = z14;
                                    ai12 = ai15;
                                    str21 = str54;
                                    str7 = " ";
                                    d = ei16;
                                    bArr = (byte[]) obj4;
                                    if (bArr == null) {
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    z11 = z14;
                                    str2 = str53;
                                    if (z11 != 0) {
                                    }
                                    throw th;
                                }
                                break;
                            case 5:
                                boolean z15 = c8192vv0.Y;
                                EI1 ei17 = (EI1) c8192vv0.W;
                                String str55 = c8192vv0.V;
                                ai12 = (AI1) c8192vv0.U;
                                String str56 = (String) c8192vv0.T;
                                C6216o02 c6216o029 = (C6216o02) c8192vv0.S;
                                str21 = (String) c8192vv0.R;
                                C1438Nv0 c1438Nv09 = (C1438Nv0) c8192vv0.Q;
                                try {
                                    LX2.c(obj4);
                                    c1438Nv05 = c1438Nv09;
                                    str7 = " ";
                                    str6 = "";
                                    z4 = z15;
                                    str24 = str55;
                                    str25 = str56;
                                    str8 = "_reason";
                                    str11 = "message";
                                    str19 = "success";
                                    c6216o024 = c6216o029;
                                    ei13 = ei17;
                                    obj3 = obj5;
                                    str26 = (String) obj4;
                                    if (str26 != null) {
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    z11 = z15;
                                    str2 = str56;
                                    if (z11 != 0) {
                                        AbstractC3184bu0.a.remove(str2);
                                    }
                                    throw th;
                                }
                                break;
                            case 6:
                                z5 = c8192vv0.Y;
                                str27 = (String) c8192vv0.U;
                                ei13 = (EI1) c8192vv0.T;
                                str28 = (String) c8192vv0.S;
                                c6216o024 = (C6216o02) c8192vv0.R;
                                C1438Nv0 c1438Nv010 = (C1438Nv0) c8192vv0.Q;
                                try {
                                    LX2.c(obj4);
                                    str7 = " ";
                                    str6 = "";
                                    c1438Nv05 = c1438Nv010;
                                    obj3 = obj5;
                                    str26 = str27;
                                    z4 = z5;
                                    str29 = str28;
                                    c0573Fm2 = C0573Fm2.a;
                                    ZoneId zoneId22 = GI1.a;
                                    String str402 = c6216o024.b;
                                    String a32 = c6216o024.a();
                                    String str412 = ei13.b;
                                    k = AbstractC5894mj.k(str412.length() <= 0 ? str7.concat(str412) : str6, " Path: ", str26, AbstractC8195vw.o("Image ban gayi aur gallery me save ho gayi - ", str402, ", ", a32, "."));
                                    c8192vv0.Q = str29;
                                    c8192vv0.R = c0573Fm2;
                                    c8192vv0.S = k;
                                    c8192vv0.T = null;
                                    c8192vv0.U = null;
                                    c8192vv0.V = null;
                                    c8192vv0.W = null;
                                    c8192vv0.Y = z4;
                                    z6 = true;
                                    c8192vv0.a0 = 1;
                                    c8192vv0.d0 = 7;
                                    obj4 = c1438Nv05.t(str26, c8192vv0);
                                    if (obj4 != obj3) {
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    z11 = z5;
                                    str2 = str28;
                                    if (z11 != 0) {
                                    }
                                    throw th;
                                }
                                break;
                            case 7:
                                i = c8192vv0.a0;
                                z4 = c8192vv0.Y;
                                k = (String) c8192vv0.S;
                                c0573Fm2 = (C0573Fm2) c8192vv0.R;
                                String str57 = (String) c8192vv0.Q;
                                LX2.c(obj4);
                                z6 = true;
                                str30 = str57;
                                if (i == 0) {
                                }
                                JSONObject c2 = C0573Fm2.c(c0573Fm2, i == 0 ? z6 : false, k + obj4);
                                if (z4) {
                                }
                                return c2;
                            case 8:
                                boolean z16 = c8192vv0.Y;
                                ei1 = (EI1) c8192vv0.W;
                                str22 = c8192vv0.V;
                                AI1 ai16 = (AI1) c8192vv0.U;
                                str23 = (String) c8192vv0.T;
                                C6216o02 c6216o0210 = (C6216o02) c8192vv0.S;
                                str16 = (String) c8192vv0.R;
                                C1438Nv0 c1438Nv011 = (C1438Nv0) c8192vv0.Q;
                                LX2.c(obj4);
                                ((SK1) obj4).getClass();
                                ai13 = ai16;
                                c6216o022 = c6216o0210;
                                str13 = " ";
                                obj = obj5;
                                str14 = "_reason";
                                str15 = "message";
                                str12 = "success";
                                z2 = z16;
                                c1438Nv04 = c1438Nv011;
                                String str452 = str23;
                                ai12 = ai13;
                                str17 = str22;
                                str18 = str452;
                                if (ei1.a != 3) {
                                }
                                break;
                            case 9:
                                z11 = c8192vv0.Y;
                                EI1 ei18 = (EI1) c8192vv0.T;
                                String str58 = (String) c8192vv0.S;
                                str4 = (String) c8192vv0.R;
                                C1438Nv0 c1438Nv012 = (C1438Nv0) c8192vv0.Q;
                                try {
                                    LX2.c(obj4);
                                    obj = obj5;
                                    str32 = str4;
                                    c1438Nv06 = c1438Nv012;
                                    str12 = "success";
                                    str13 = " ";
                                    ei14 = ei18;
                                    str31 = str58;
                                    z11 = z11;
                                    jSONObject = (JSONObject) obj4;
                                    if (ei14.d) {
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    str2 = str4;
                                    if (z11 != 0) {
                                    }
                                    throw th;
                                }
                                break;
                            case 10:
                                boolean z17 = c8192vv0.Y;
                                jSONObject2 = (JSONObject) c8192vv0.U;
                                ei14 = (EI1) c8192vv0.T;
                                String str59 = (String) c8192vv0.S;
                                str34 = (String) c8192vv0.R;
                                c1438Nv06 = (C1438Nv0) c8192vv0.Q;
                                LX2.c(obj4);
                                obj = obj5;
                                str35 = str59;
                                str12 = "success";
                                str13 = " ";
                                z8 = z17;
                                jSONObject = jSONObject2;
                                str31 = str35;
                                ei15 = ei14;
                                str33 = str34;
                                z7 = z8;
                                z9 = z7;
                                if (ei15.e) {
                                }
                                if (ei15.f.length() > 0) {
                                }
                                str36 = ei15.b;
                                if (str36.length() == 0) {
                                }
                                if (z9) {
                                }
                                return jSONObject;
                            case 11:
                                boolean z18 = c8192vv0.Y;
                                jSONObject3 = (JSONObject) c8192vv0.T;
                                ei15 = (EI1) c8192vv0.S;
                                str33 = (String) c8192vv0.R;
                                c1438Nv07 = (C1438Nv0) c8192vv0.Q;
                                LX2.c(obj4);
                                str13 = " ";
                                str12 = "success";
                                z10 = z18;
                                jSONObject = jSONObject3;
                                c1438Nv06 = c1438Nv07;
                                z9 = z10;
                                if (ei15.f.length() > 0) {
                                }
                                str36 = ei15.b;
                                if (str36.length() == 0) {
                                }
                                if (z9) {
                                }
                                return jSONObject;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }
                switch (str2) {
                }
            } catch (Throwable th14) {
                th = th14;
            }
        } catch (Throwable th15) {
            th = th15;
        }
        c8192vv0 = new C8192vv0(this, cs);
        Object obj42 = c8192vv0.b0;
        Object obj52 = EnumC7579tT.N;
        str2 = c8192vv0.d0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00ba: MOVE (r4 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:159:0x00ba */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03d5 A[Catch: all -> 0x0126, TRY_ENTER, TryCatch #0 {all -> 0x0126, blocks: (B:88:0x0111, B:90:0x039d, B:92:0x03a2, B:95:0x03b1, B:100:0x03ca, B:102:0x03d5, B:104:0x03d9), top: B:87:0x0111 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x032d A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #6 {all -> 0x004f, blocks: (B:14:0x0047, B:70:0x00c2, B:115:0x0329, B:117:0x032d, B:123:0x0442, B:124:0x0469, B:134:0x02ce, B:136:0x02e5, B:138:0x02e9, B:144:0x01d6, B:145:0x027e, B:150:0x0259), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x048a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0278 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0524 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #2 {all -> 0x00b9, blocks: (B:16:0x051a, B:19:0x0524, B:21:0x052a, B:22:0x0548, B:27:0x054f, B:33:0x04f9, B:35:0x04fd, B:42:0x04ce, B:44:0x04d5, B:55:0x00aa, B:57:0x0490, B:59:0x0495, B:64:0x04ac, B:65:0x04b5, B:132:0x01a7), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x054f A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:16:0x051a, B:19:0x0524, B:21:0x052a, B:22:0x0548, B:27:0x054f, B:33:0x04f9, B:35:0x04fd, B:42:0x04ce, B:44:0x04d5, B:55:0x00aa, B:57:0x0490, B:59:0x0495, B:64:0x04ac, B:65:0x04b5, B:132:0x01a7), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x04fd A[Catch: all -> 0x00b9, TryCatch #2 {all -> 0x00b9, blocks: (B:16:0x051a, B:19:0x0524, B:21:0x052a, B:22:0x0548, B:27:0x054f, B:33:0x04f9, B:35:0x04fd, B:42:0x04ce, B:44:0x04d5, B:55:0x00aa, B:57:0x0490, B:59:0x0495, B:64:0x04ac, B:65:0x04b5, B:132:0x01a7), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x04d5 A[Catch: all -> 0x00b9, TryCatch #2 {all -> 0x00b9, blocks: (B:16:0x051a, B:19:0x0524, B:21:0x052a, B:22:0x0548, B:27:0x054f, B:33:0x04f9, B:35:0x04fd, B:42:0x04ce, B:44:0x04d5, B:55:0x00aa, B:57:0x0490, B:59:0x0495, B:64:0x04ac, B:65:0x04b5, B:132:0x01a7), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0495 A[Catch: all -> 0x00b9, TryCatch #2 {all -> 0x00b9, blocks: (B:16:0x051a, B:19:0x0524, B:21:0x052a, B:22:0x0548, B:27:0x054f, B:33:0x04f9, B:35:0x04fd, B:42:0x04ce, B:44:0x04d5, B:55:0x00aa, B:57:0x0490, B:59:0x0495, B:64:0x04ac, B:65:0x04b5, B:132:0x01a7), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x04b5 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #2 {all -> 0x00b9, blocks: (B:16:0x051a, B:19:0x0524, B:21:0x052a, B:22:0x0548, B:27:0x054f, B:33:0x04f9, B:35:0x04fd, B:42:0x04ce, B:44:0x04d5, B:55:0x00aa, B:57:0x0490, B:59:0x0495, B:64:0x04ac, B:65:0x04b5, B:132:0x01a7), top: B:8:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0430 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03a2 A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:88:0x0111, B:90:0x039d, B:92:0x03a2, B:95:0x03b1, B:100:0x03ca, B:102:0x03d5, B:104:0x03d9), top: B:87:0x0111 }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(C9184zt0 c9184zt0, String str, String str2, String str3, boolean z, CS cs) {
        C0503Ev0 c0503Ev0;
        Object obj;
        boolean z2;
        String str4;
        String str5;
        String str6;
        C1438Nv0 c1438Nv0;
        C9184zt0 c9184zt02;
        String str7;
        C1438Nv0 c1438Nv02;
        boolean z3;
        String str8;
        String str9;
        String str10;
        Object h;
        String str11;
        AI1 ai1;
        boolean z4;
        C1438Nv0 c1438Nv03;
        String str12;
        long j;
        EI1 d;
        String str13;
        String str14;
        EnumC7579tT enumC7579tT;
        String str15;
        C9184zt0 c9184zt03;
        C1438Nv0 c1438Nv04;
        boolean z5;
        String str16;
        Object h2;
        FI1 fi1;
        long j2;
        boolean z6;
        String str17;
        C1438Nv0 c1438Nv05;
        String str18;
        String str19;
        EI1 ei1;
        C2058Tu0 c2058Tu0;
        EnumC7579tT enumC7579tT2;
        C1438Nv0 c1438Nv06;
        String str20;
        String str21;
        AI1 ai12;
        String str22;
        String str23;
        C2058Tu0 c2058Tu02;
        String str24;
        EI1 ei12;
        String str25;
        C2058Tu0 c2058Tu03;
        EI1 ei13;
        C1438Nv0 c1438Nv07;
        String str26;
        String str27;
        String str28;
        String str29;
        C1438Nv0 c1438Nv08;
        String str30;
        C1438Nv0 c1438Nv09;
        JSONObject jSONObject;
        String str31;
        String str32;
        C1438Nv0 c1438Nv010;
        int length;
        String str33;
        int i;
        ?? r6;
        if (!(cs instanceof C0503Ev0) || (r6 = (i = (c0503Ev0 = (C0503Ev0) cs).e0) & Integer.MIN_VALUE) == 0) {
            c0503Ev0 = new C0503Ev0(this, cs);
        } else {
            c0503Ev0.e0 = i - Integer.MIN_VALUE;
        }
        C0503Ev0 c0503Ev02 = c0503Ev0;
        Object obj2 = c0503Ev02.c0;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        Object obj3 = c0503Ev02.e0;
        String str34 = "_reason";
        try {
            try {
                try {
                    switch (obj3) {
                        case 0:
                            LX2.c(obj2);
                            String f = AbstractC3184bu0.f();
                            AbstractC3184bu0.a.add(f);
                            C2262Vt0 c2262Vt0 = new C2262Vt0(f, "edit: ".concat(AbstractC1564Pa2.p0(1994, str)), "", "edit", 0, 0, System.currentTimeMillis());
                            LV lv = AbstractC7349sY.b;
                            C0607Fv0 c0607Fv0 = new C0607Fv0(this, c2262Vt0, null);
                            c0503Ev02.Q = this;
                            c0503Ev02.R = c9184zt0;
                            c0503Ev02.S = str;
                            c0503Ev02.T = str2;
                            c0503Ev02.U = str3;
                            c0503Ev02.V = f;
                            z2 = z;
                            c0503Ev02.a0 = z2;
                            c0503Ev02.e0 = 1;
                            if (KX2.h(lv, c0607Fv0, c0503Ev02) == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            str4 = str2;
                            str5 = str3;
                            str6 = str;
                            c1438Nv0 = this;
                            c9184zt02 = c9184zt0;
                            str7 = f;
                            LV lv2 = AbstractC7349sY.b;
                            C1127Kv0 c1127Kv0 = new C1127Kv0(str6, c9184zt02, str7, null);
                            c0503Ev02.Q = c1438Nv0;
                            c0503Ev02.R = c9184zt02;
                            c0503Ev02.S = str6;
                            c0503Ev02.T = str4;
                            c0503Ev02.U = str5;
                            c0503Ev02.V = str7;
                            c0503Ev02.a0 = z2;
                            c0503Ev02.e0 = 2;
                            obj2 = KX2.h(lv2, c1127Kv0, c0503Ev02);
                            if (obj2 != enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            boolean z7 = z2;
                            c1438Nv02 = c1438Nv0;
                            z3 = z7;
                            AI1 ai13 = (AI1) obj2;
                            long currentTimeMillis = System.currentTimeMillis();
                            ZoneId zoneId = GI1.a;
                            str8 = "_reason";
                            String localDate = Instant.ofEpochMilli(currentTimeMillis).atZone(GI1.a).toLocalDate().toString();
                            LV lv3 = AbstractC7349sY.b;
                            str9 = "message";
                            str10 = "success";
                            C1334Mv0 c1334Mv0 = new C1334Mv0(c1438Nv02, null);
                            c0503Ev02.Q = c1438Nv02;
                            c0503Ev02.R = c9184zt02;
                            c0503Ev02.S = str6;
                            c0503Ev02.T = str4;
                            c0503Ev02.U = str5;
                            c0503Ev02.V = str7;
                            c0503Ev02.W = ai13;
                            c0503Ev02.X = localDate;
                            c0503Ev02.a0 = z3;
                            c0503Ev02.b0 = currentTimeMillis;
                            c0503Ev02.e0 = 3;
                            h = KX2.h(lv3, c1334Mv0, c0503Ev02);
                            if (h != enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            str11 = localDate;
                            ai1 = ai13;
                            obj2 = h;
                            z4 = z3;
                            c1438Nv03 = c1438Nv02;
                            str12 = str4;
                            j = currentTimeMillis;
                            FI1 fi12 = (FI1) obj2;
                            d = GI1.d(ai1, fi12, j, true, 8);
                            if (d.a == 1 || !(ai1 instanceof C8037vI1)) {
                                str34 = str8;
                                str13 = str9;
                                str14 = str10;
                                enumC7579tT = enumC7579tT3;
                                str15 = str11;
                                c9184zt03 = c9184zt02;
                                String str35 = str6;
                                c1438Nv04 = c1438Nv03;
                                z5 = z4;
                                str16 = str35;
                                c0503Ev02.Q = c1438Nv04;
                                c0503Ev02.R = c9184zt03;
                                c0503Ev02.S = str16;
                                c0503Ev02.T = str7;
                                c0503Ev02.U = str15;
                                c0503Ev02.V = d;
                                c0503Ev02.W = null;
                                c0503Ev02.X = null;
                                c0503Ev02.Y = null;
                                c0503Ev02.Z = null;
                                c0503Ev02.a0 = z5;
                                c0503Ev02.e0 = 8;
                                if (c1438Nv04.s(str7, ai1, c0503Ev02) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                EI1 ei14 = d;
                                str19 = str7;
                                ei1 = ei14;
                                if (ei1.a != 3) {
                                    String str36 = ei1.b;
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put(str14, false);
                                    jSONObject2.put(str13, str36);
                                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                        jSONObject2.put(str34, "blocked_by_policy");
                                    }
                                    AbstractC3184bu0.a.remove(str19);
                                    return jSONObject2;
                                }
                                c0503Ev02.Q = c1438Nv04;
                                c0503Ev02.R = str19;
                                c0503Ev02.S = str15;
                                c0503Ev02.T = ei1;
                                c0503Ev02.U = null;
                                c0503Ev02.V = null;
                                c0503Ev02.e0 = 9;
                                obj2 = c1438Nv04.k(c9184zt03, str16, z5, c0503Ev02);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c1438Nv09 = c1438Nv04;
                                jSONObject = (JSONObject) obj2;
                                if (ei1.d) {
                                    str31 = str15;
                                    c1438Nv010 = c1438Nv09;
                                    if (ei1.e) {
                                    }
                                    length = ei1.f.length();
                                    str33 = ei1.b;
                                    if (length > 0) {
                                        str33 = AbstractC1564Pa2.s0(str33 + " " + ei1.f).toString();
                                    }
                                    if (str33.length() == 0) {
                                    }
                                    AbstractC3184bu0.a.remove(str19);
                                    return jSONObject;
                                }
                                LV lv4 = AbstractC7349sY.b;
                                C0815Hv0 c0815Hv0 = new C0815Hv0(c1438Nv09, str15, null);
                                c0503Ev02.Q = c1438Nv09;
                                c0503Ev02.R = str19;
                                c0503Ev02.S = str15;
                                c0503Ev02.T = ei1;
                                c0503Ev02.U = jSONObject;
                                c0503Ev02.e0 = 10;
                                if (KX2.h(lv4, c0815Hv0, c0503Ev02) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                str32 = str19;
                                str31 = str15;
                                str19 = str32;
                                c1438Nv010 = c1438Nv09;
                                if (ei1.e) {
                                    LV lv5 = AbstractC7349sY.b;
                                    C0919Iv0 c0919Iv0 = new C0919Iv0(c1438Nv010, str31, null);
                                    c0503Ev02.Q = c1438Nv010;
                                    c0503Ev02.R = str19;
                                    c0503Ev02.S = ei1;
                                    c0503Ev02.T = jSONObject;
                                    c0503Ev02.U = null;
                                    c0503Ev02.e0 = 11;
                                    if (KX2.h(lv5, c0919Iv0, c0503Ev02) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                }
                                length = ei1.f.length();
                                str33 = ei1.b;
                                if (length > 0 && jSONObject.optBoolean(str14)) {
                                    str33 = AbstractC1564Pa2.s0(str33 + " " + ei1.f).toString();
                                }
                                if (str33.length() == 0) {
                                    c1438Nv010.getClass();
                                    jSONObject = n(str33, jSONObject);
                                }
                                AbstractC3184bu0.a.remove(str19);
                                return jSONObject;
                            }
                            RV rv = AbstractC7349sY.a;
                            long j3 = j;
                            C1023Jv0 c1023Jv0 = new C1023Jv0(c1438Nv03, (C8037vI1) ai1, null);
                            c0503Ev02.Q = c1438Nv03;
                            c0503Ev02.R = c9184zt02;
                            c0503Ev02.S = str6;
                            c0503Ev02.T = str12;
                            c0503Ev02.U = str5;
                            c0503Ev02.V = str7;
                            c0503Ev02.W = ai1;
                            c0503Ev02.X = str11;
                            c0503Ev02.Y = fi12;
                            c0503Ev02.Z = d;
                            c0503Ev02.a0 = z4;
                            c0503Ev02.b0 = j3;
                            c0503Ev02.e0 = 4;
                            h2 = KX2.h(rv, c1023Jv0, c0503Ev02);
                            enumC7579tT = enumC7579tT3;
                            if (h2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            fi1 = fi12;
                            j2 = j3;
                            z6 = z4;
                            str17 = str5;
                            str15 = str11;
                            c1438Nv05 = c1438Nv03;
                            str18 = str6;
                            c2058Tu0 = (C2058Tu0) h2;
                            if (c2058Tu0 == null) {
                                String p0 = AbstractC1564Pa2.p0(200, str18);
                                C6216o02 c6216o02 = c2058Tu0.b;
                                EnumC7579tT enumC7579tT4 = enumC7579tT;
                                EI1 ei15 = d;
                                C2158Ut0 c2158Ut0 = new C2158Ut0(p0, c6216o02.b, c6216o02.c, c6216o02.d, "edit", ((C8037vI1) ai1).d, str7, ((C8037vI1) ai1).e);
                                LV lv6 = AbstractC7349sY.b;
                                C1230Lv0 c1230Lv0 = new C1230Lv0(c1438Nv05, str18, c2058Tu0, c2158Ut0, null);
                                c0503Ev02.Q = c1438Nv05;
                                c0503Ev02.R = str18;
                                c0503Ev02.S = str12;
                                c0503Ev02.T = str17;
                                c0503Ev02.U = str7;
                                c0503Ev02.V = ai1;
                                c0503Ev02.W = str15;
                                c0503Ev02.X = ei15;
                                c0503Ev02.Y = c2058Tu0;
                                c0503Ev02.Z = null;
                                c0503Ev02.e0 = 5;
                                obj2 = KX2.h(lv6, c1230Lv0, c0503Ev02);
                                enumC7579tT2 = enumC7579tT4;
                                if (obj2 == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                c1438Nv06 = c1438Nv05;
                                str20 = str7;
                                str21 = str17;
                                ai12 = ai1;
                                str22 = str12;
                                str23 = str18;
                                c2058Tu02 = c2058Tu0;
                                str24 = str15;
                                ei12 = ei15;
                                str25 = (String) obj2;
                                if (str25 != null) {
                                    String str37 = ((C8037vI1) ai12).d.length() > 0 ? "Image ban gayi thi par abhi gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me rahegi - wahan se download ho jayegi, aur agli baar main khud bhi save karne ki koshish karungi." : "Edit ban gaya tha par gallery me save nahi hua — isliye abhi koi edited photo NAHI hai.";
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put(str10, false);
                                    jSONObject3.put(str9, str37);
                                    if (!AbstractC2396Xa2.p("error")) {
                                        jSONObject3.put(str8, "error");
                                    }
                                    AbstractC3184bu0.a.remove(str20);
                                    return jSONObject3;
                                }
                                if (ei12.c) {
                                    LV lv7 = AbstractC7349sY.b;
                                    C0711Gv0 c0711Gv0 = new C0711Gv0(c1438Nv06, str24, null);
                                    c0503Ev02.Q = c1438Nv06;
                                    c0503Ev02.R = str23;
                                    c0503Ev02.S = str22;
                                    c0503Ev02.T = str21;
                                    c0503Ev02.U = str20;
                                    c0503Ev02.V = ei12;
                                    c0503Ev02.W = c2058Tu02;
                                    c0503Ev02.X = str25;
                                    c0503Ev02.Y = null;
                                    c0503Ev02.e0 = 6;
                                    if (KX2.h(lv7, c0711Gv0, c0503Ev02) == enumC7579tT2) {
                                        return enumC7579tT2;
                                    }
                                    str28 = str25;
                                    str29 = str20;
                                    c1438Nv08 = c1438Nv06;
                                    ei13 = ei12;
                                    str27 = str29;
                                    str26 = str28;
                                    c2058Tu03 = c2058Tu02;
                                    c1438Nv07 = c1438Nv08;
                                    String str38 = str21;
                                    try {
                                        C6216o02 c6216o022 = c2058Tu03.b;
                                        String str39 = ei13.b;
                                        c0503Ev02.Q = str27;
                                        c0503Ev02.R = null;
                                        c0503Ev02.S = null;
                                        c0503Ev02.T = null;
                                        c0503Ev02.U = null;
                                        c0503Ev02.V = null;
                                        c0503Ev02.W = null;
                                        c0503Ev02.X = null;
                                        c0503Ev02.Y = null;
                                        c0503Ev02.e0 = 7;
                                        obj2 = c1438Nv07.f(str26, c6216o022, "meri apni photo service", str22, str23, str38, str39, c0503Ev02);
                                        if (obj2 == enumC7579tT2) {
                                            return enumC7579tT2;
                                        }
                                        str30 = str27;
                                        AbstractC3184bu0.a.remove(str30);
                                        return obj2;
                                    } catch (Throwable th) {
                                        th = th;
                                        obj3 = str27;
                                        AbstractC3184bu0.a.remove(obj3);
                                        throw th;
                                    }
                                }
                                c2058Tu03 = c2058Tu02;
                                ei13 = ei12;
                                c1438Nv07 = c1438Nv06;
                                str26 = str25;
                                str27 = str20;
                                String str382 = str21;
                                C6216o02 c6216o0222 = c2058Tu03.b;
                                String str392 = ei13.b;
                                c0503Ev02.Q = str27;
                                c0503Ev02.R = null;
                                c0503Ev02.S = null;
                                c0503Ev02.T = null;
                                c0503Ev02.U = null;
                                c0503Ev02.V = null;
                                c0503Ev02.W = null;
                                c0503Ev02.X = null;
                                c0503Ev02.Y = null;
                                c0503Ev02.e0 = 7;
                                obj2 = c1438Nv07.f(str26, c6216o0222, "meri apni photo service", str22, str23, str382, str392, c0503Ev02);
                                if (obj2 == enumC7579tT2) {
                                }
                            } else {
                                str34 = str8;
                                str13 = str9;
                                str14 = str10;
                                c1438Nv04 = c1438Nv05;
                                d = GI1.d(new C6788qI1("not a picture"), fi1, j2, true, 8);
                                c9184zt03 = c9184zt02;
                                str16 = str18;
                                z5 = z6;
                                c0503Ev02.Q = c1438Nv04;
                                c0503Ev02.R = c9184zt03;
                                c0503Ev02.S = str16;
                                c0503Ev02.T = str7;
                                c0503Ev02.U = str15;
                                c0503Ev02.V = d;
                                c0503Ev02.W = null;
                                c0503Ev02.X = null;
                                c0503Ev02.Y = null;
                                c0503Ev02.Z = null;
                                c0503Ev02.a0 = z5;
                                c0503Ev02.e0 = 8;
                                if (c1438Nv04.s(str7, ai1, c0503Ev02) == enumC7579tT) {
                                }
                            }
                            break;
                        case 1:
                            boolean z8 = c0503Ev02.a0;
                            str7 = (String) c0503Ev02.V;
                            str5 = (String) c0503Ev02.U;
                            str4 = (String) c0503Ev02.T;
                            str6 = (String) c0503Ev02.S;
                            c9184zt02 = (C9184zt0) c0503Ev02.R;
                            C1438Nv0 c1438Nv011 = (C1438Nv0) c0503Ev02.Q;
                            LX2.c(obj2);
                            z2 = z8;
                            c1438Nv0 = c1438Nv011;
                            LV lv22 = AbstractC7349sY.b;
                            C1127Kv0 c1127Kv02 = new C1127Kv0(str6, c9184zt02, str7, null);
                            c0503Ev02.Q = c1438Nv0;
                            c0503Ev02.R = c9184zt02;
                            c0503Ev02.S = str6;
                            c0503Ev02.T = str4;
                            c0503Ev02.U = str5;
                            c0503Ev02.V = str7;
                            c0503Ev02.a0 = z2;
                            c0503Ev02.e0 = 2;
                            obj2 = KX2.h(lv22, c1127Kv02, c0503Ev02);
                            if (obj2 != enumC7579tT3) {
                            }
                            break;
                        case 2:
                            z3 = c0503Ev02.a0;
                            str7 = (String) c0503Ev02.V;
                            str5 = (String) c0503Ev02.U;
                            str4 = (String) c0503Ev02.T;
                            str6 = (String) c0503Ev02.S;
                            c9184zt02 = (C9184zt0) c0503Ev02.R;
                            c1438Nv02 = (C1438Nv0) c0503Ev02.Q;
                            LX2.c(obj2);
                            AI1 ai132 = (AI1) obj2;
                            long currentTimeMillis2 = System.currentTimeMillis();
                            ZoneId zoneId2 = GI1.a;
                            str8 = "_reason";
                            String localDate2 = Instant.ofEpochMilli(currentTimeMillis2).atZone(GI1.a).toLocalDate().toString();
                            LV lv32 = AbstractC7349sY.b;
                            str9 = "message";
                            str10 = "success";
                            C1334Mv0 c1334Mv02 = new C1334Mv0(c1438Nv02, null);
                            c0503Ev02.Q = c1438Nv02;
                            c0503Ev02.R = c9184zt02;
                            c0503Ev02.S = str6;
                            c0503Ev02.T = str4;
                            c0503Ev02.U = str5;
                            c0503Ev02.V = str7;
                            c0503Ev02.W = ai132;
                            c0503Ev02.X = localDate2;
                            c0503Ev02.a0 = z3;
                            c0503Ev02.b0 = currentTimeMillis2;
                            c0503Ev02.e0 = 3;
                            h = KX2.h(lv32, c1334Mv02, c0503Ev02);
                            if (h != enumC7579tT3) {
                            }
                            break;
                        case 3:
                            long j4 = c0503Ev02.b0;
                            boolean z9 = c0503Ev02.a0;
                            String str40 = (String) c0503Ev02.X;
                            AI1 ai14 = (AI1) c0503Ev02.W;
                            String str41 = (String) c0503Ev02.V;
                            String str42 = (String) c0503Ev02.U;
                            str12 = (String) c0503Ev02.T;
                            String str43 = (String) c0503Ev02.S;
                            C9184zt0 c9184zt04 = (C9184zt0) c0503Ev02.R;
                            c1438Nv03 = (C1438Nv0) c0503Ev02.Q;
                            LX2.c(obj2);
                            z4 = z9;
                            str8 = "_reason";
                            str9 = "message";
                            str10 = "success";
                            str11 = str40;
                            ai1 = ai14;
                            c9184zt02 = c9184zt04;
                            str6 = str43;
                            j = j4;
                            str7 = str41;
                            str5 = str42;
                            FI1 fi122 = (FI1) obj2;
                            d = GI1.d(ai1, fi122, j, true, 8);
                            if (d.a == 1) {
                                break;
                            }
                            str34 = str8;
                            str13 = str9;
                            str14 = str10;
                            enumC7579tT = enumC7579tT3;
                            str15 = str11;
                            c9184zt03 = c9184zt02;
                            String str352 = str6;
                            c1438Nv04 = c1438Nv03;
                            z5 = z4;
                            str16 = str352;
                            c0503Ev02.Q = c1438Nv04;
                            c0503Ev02.R = c9184zt03;
                            c0503Ev02.S = str16;
                            c0503Ev02.T = str7;
                            c0503Ev02.U = str15;
                            c0503Ev02.V = d;
                            c0503Ev02.W = null;
                            c0503Ev02.X = null;
                            c0503Ev02.Y = null;
                            c0503Ev02.Z = null;
                            c0503Ev02.a0 = z5;
                            c0503Ev02.e0 = 8;
                            if (c1438Nv04.s(str7, ai1, c0503Ev02) == enumC7579tT) {
                            }
                            break;
                        case 4:
                            long j5 = c0503Ev02.b0;
                            boolean z10 = c0503Ev02.a0;
                            EI1 ei16 = c0503Ev02.Z;
                            FI1 fi13 = (FI1) c0503Ev02.Y;
                            String str44 = (String) c0503Ev02.X;
                            AI1 ai15 = (AI1) c0503Ev02.W;
                            String str45 = (String) c0503Ev02.V;
                            String str46 = (String) c0503Ev02.U;
                            String str47 = (String) c0503Ev02.T;
                            String str48 = (String) c0503Ev02.S;
                            C9184zt0 c9184zt05 = (C9184zt0) c0503Ev02.R;
                            C1438Nv0 c1438Nv012 = (C1438Nv0) c0503Ev02.Q;
                            try {
                                LX2.c(obj2);
                                c1438Nv05 = c1438Nv012;
                                fi1 = fi13;
                                str8 = "_reason";
                                str9 = "message";
                                str10 = "success";
                                j2 = j5;
                                ai1 = ai15;
                                str18 = str48;
                                c9184zt02 = c9184zt05;
                                enumC7579tT = enumC7579tT3;
                                str17 = str46;
                                str15 = str44;
                                h2 = obj2;
                                d = ei16;
                                str7 = str45;
                                z6 = z10;
                                str12 = str47;
                                c2058Tu0 = (C2058Tu0) h2;
                                if (c2058Tu0 == null) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj3 = str45;
                                AbstractC3184bu0.a.remove(obj3);
                                throw th;
                            }
                            break;
                        case 5:
                            C2058Tu0 c2058Tu04 = (C2058Tu0) c0503Ev02.Y;
                            EI1 ei17 = (EI1) c0503Ev02.X;
                            String str49 = (String) c0503Ev02.W;
                            ai12 = (AI1) c0503Ev02.V;
                            str20 = (String) c0503Ev02.U;
                            String str50 = (String) c0503Ev02.T;
                            String str51 = (String) c0503Ev02.S;
                            String str52 = (String) c0503Ev02.R;
                            c1438Nv06 = (C1438Nv0) c0503Ev02.Q;
                            try {
                                LX2.c(obj2);
                                str8 = "_reason";
                                str9 = "message";
                                str10 = "success";
                                str21 = str50;
                                str22 = str51;
                                str23 = str52;
                                enumC7579tT2 = enumC7579tT3;
                                c2058Tu02 = c2058Tu04;
                                str24 = str49;
                                ei12 = ei17;
                                str25 = (String) obj2;
                                if (str25 != null) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                obj3 = str20;
                                AbstractC3184bu0.a.remove(obj3);
                                throw th;
                            }
                            break;
                        case 6:
                            str28 = (String) c0503Ev02.X;
                            c2058Tu02 = (C2058Tu0) c0503Ev02.W;
                            ei12 = (EI1) c0503Ev02.V;
                            str29 = (String) c0503Ev02.U;
                            str21 = (String) c0503Ev02.T;
                            str22 = (String) c0503Ev02.S;
                            str23 = (String) c0503Ev02.R;
                            c1438Nv08 = (C1438Nv0) c0503Ev02.Q;
                            LX2.c(obj2);
                            enumC7579tT2 = enumC7579tT3;
                            ei13 = ei12;
                            str27 = str29;
                            str26 = str28;
                            c2058Tu03 = c2058Tu02;
                            c1438Nv07 = c1438Nv08;
                            String str3822 = str21;
                            C6216o02 c6216o02222 = c2058Tu03.b;
                            String str3922 = ei13.b;
                            c0503Ev02.Q = str27;
                            c0503Ev02.R = null;
                            c0503Ev02.S = null;
                            c0503Ev02.T = null;
                            c0503Ev02.U = null;
                            c0503Ev02.V = null;
                            c0503Ev02.W = null;
                            c0503Ev02.X = null;
                            c0503Ev02.Y = null;
                            c0503Ev02.e0 = 7;
                            obj2 = c1438Nv07.f(str26, c6216o02222, "meri apni photo service", str22, str23, str3822, str3922, c0503Ev02);
                            if (obj2 == enumC7579tT2) {
                            }
                            break;
                        case 7:
                            str30 = (String) c0503Ev02.Q;
                            LX2.c(obj2);
                            AbstractC3184bu0.a.remove(str30);
                            return obj2;
                        case 8:
                            z5 = c0503Ev02.a0;
                            ei1 = (EI1) c0503Ev02.V;
                            String str53 = (String) c0503Ev02.U;
                            str19 = (String) c0503Ev02.T;
                            String str54 = (String) c0503Ev02.S;
                            c9184zt03 = (C9184zt0) c0503Ev02.R;
                            c1438Nv04 = (C1438Nv0) c0503Ev02.Q;
                            LX2.c(obj2);
                            ((SK1) obj2).getClass();
                            str15 = str53;
                            str13 = "message";
                            str16 = str54;
                            enumC7579tT = enumC7579tT3;
                            str14 = "success";
                            if (ei1.a != 3) {
                            }
                            break;
                        case 9:
                            EI1 ei18 = (EI1) c0503Ev02.T;
                            String str55 = (String) c0503Ev02.S;
                            String str56 = (String) c0503Ev02.R;
                            C1438Nv0 c1438Nv013 = (C1438Nv0) c0503Ev02.Q;
                            try {
                                LX2.c(obj2);
                                enumC7579tT = enumC7579tT3;
                                str19 = str56;
                                c1438Nv09 = c1438Nv013;
                                str14 = "success";
                                str15 = str55;
                                ei1 = ei18;
                                jSONObject = (JSONObject) obj2;
                                if (ei1.d) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj3 = str56;
                                AbstractC3184bu0.a.remove(obj3);
                                throw th;
                            }
                            break;
                        case 10:
                            jSONObject = (JSONObject) c0503Ev02.U;
                            ei1 = (EI1) c0503Ev02.T;
                            str15 = (String) c0503Ev02.S;
                            str32 = (String) c0503Ev02.R;
                            c1438Nv09 = (C1438Nv0) c0503Ev02.Q;
                            LX2.c(obj2);
                            enumC7579tT = enumC7579tT3;
                            str14 = "success";
                            str31 = str15;
                            str19 = str32;
                            c1438Nv010 = c1438Nv09;
                            if (ei1.e) {
                            }
                            length = ei1.f.length();
                            str33 = ei1.b;
                            if (length > 0) {
                            }
                            if (str33.length() == 0) {
                            }
                            AbstractC3184bu0.a.remove(str19);
                            return jSONObject;
                        case 11:
                            jSONObject = (JSONObject) c0503Ev02.T;
                            EI1 ei19 = (EI1) c0503Ev02.S;
                            String str57 = (String) c0503Ev02.R;
                            c1438Nv010 = (C1438Nv0) c0503Ev02.Q;
                            LX2.c(obj2);
                            str19 = str57;
                            ei1 = ei19;
                            str14 = "success";
                            length = ei1.f.length();
                            str33 = ei1.b;
                            if (length > 0) {
                            }
                            if (str33.length() == 0) {
                            }
                            AbstractC3184bu0.a.remove(str19);
                            return jSONObject;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th5) {
                    th = th5;
                    obj3 = obj;
                }
            } catch (Throwable th6) {
                th = th6;
                obj3 = r6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
