package defpackage;

import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: zg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9134zg2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C0029Ag2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9134zg2(String str, C0029Ag2 c0029Ag2, String str2, String str3, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c0029Ag2;
        this.T = str2;
        this.U = str3;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9134zg2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9134zg2(this.R, this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00e0 A[LOOP:0: B:12:0x0056->B:23:0x00e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c7 A[SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        JSONObject s;
        Charset charset;
        C6510pB1 b;
        LX2.c(obj);
        String str = this.R;
        boolean b2 = TX2.b(str, "telegram_send_message");
        String str2 = "https://api.telegram.org/bot";
        String str3 = "chat_id";
        String str4 = this.U;
        String str5 = this.T;
        C0029Ag2 c0029Ag2 = this.S;
        JSONObject jSONObject = this.V;
        if (!b2) {
            if (!TX2.b(str, "telegram_send_file")) {
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
            }
            String string = jSONObject.getString("path");
            String optString = jSONObject.optString("caption");
            C5744m71 c5744m71 = C0029Ag2.d;
            c0029Ag2.getClass();
            File file = new File(string);
            if (!file.exists() || !file.isFile()) {
                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", string, "' pe koi file nahi hai."), false);
            } else if (file.length() > 52428800) {
                s = AbstractC8195vw.s("success", "message", "File 50 MB se badi hai — Telegram bot itni badi file nahi bhej sakta.", false);
            } else {
                C4526hF2 c4526hF2 = new C4526hF2(27);
                c4526hF2.V(C2866ad1.g);
                c4526hF2.e("chat_id", str4);
                if (!AbstractC2396Xa2.p(optString)) {
                    c4526hF2.e("caption", optString);
                }
                String name = file.getName();
                Pattern pattern = C5744m71.d;
                ((ArrayList) c4526hF2.Q).add(KJ2.b("document", name, new QJ1(AbstractC7583tU.c("application/octet-stream"), file)));
                C2866ad1 h = c4526hF2.h();
                OJ1 oj1 = new OJ1();
                oj1.f("https://api.telegram.org/bot" + str5 + "/sendDocument");
                oj1.d("POST", h);
                C6510pB1 b3 = AbstractC4586hU2.b(c0029Ag2.b, oj1.a());
                s = C0029Ag2.d(b3) ? AbstractC8195vw.s("success", "message", AbstractC5894mj.j(file.getName(), " bhej diya ✅"), true) : C0029Ag2.e(b3, "File bhej nahi paayi.");
            }
            return s;
        }
        String str6 = "text";
        String string2 = jSONObject.getString("text");
        C5744m71 c5744m712 = C0029Ag2.d;
        c0029Ag2.getClass();
        if (AbstractC2396Xa2.p(string2)) {
            JSONObject s2 = AbstractC8195vw.s("success", "message", "Message khali hai.", false);
            if (AbstractC2396Xa2.p("needs_input")) {
                return s2;
            }
            s2.put("_reason", "needs_input");
            return s2;
        }
        ArrayList w = AbstractC1564Pa2.w(4000, string2);
        Iterator it = w.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            JSONObject r = AbstractC8195vw.r(str3, str4, str6, (String) next);
            OJ1 g = AbstractC4244g8.g(AbstractC1815Rl1.g(str2, str5, "/sendMessage"));
            String jSONObject2 = r.toString();
            Charset charset2 = GC.a;
            C5744m71 c5744m713 = C0029Ag2.d;
            if (c5744m713 != null) {
                charset = c5744m713.a(null);
                if (charset == null) {
                    Pattern pattern2 = C5744m71.d;
                    c5744m713 = AbstractC8195vw.c(c5744m713, "; charset=utf-8");
                }
                byte[] bytes = jSONObject2.getBytes(charset);
                int length = bytes.length;
                String str7 = str6;
                String str8 = str2;
                String str9 = str3;
                String str10 = str4;
                String str11 = str5;
                ArrayList arrayList = w;
                AbstractC1013Js2.c(bytes.length, 0, length);
                g.d("POST", new RJ1(c5744m713, length, bytes, 0));
                b = AbstractC4586hU2.b(c0029Ag2.b, g.a());
                if (C0029Ag2.d(b)) {
                    return C0029Ag2.e(b, i == 0 ? "" : AbstractC6454oy.e(arrayList.size(), i, "Message adhoora gaya — ", " me se sirf ", " part gaye."));
                }
                i = i2;
                str6 = str7;
                str2 = str8;
                str3 = str9;
                str4 = str10;
                str5 = str11;
                w = arrayList;
            }
            charset = charset2;
            byte[] bytes2 = jSONObject2.getBytes(charset);
            int length2 = bytes2.length;
            String str72 = str6;
            String str82 = str2;
            String str92 = str3;
            String str102 = str4;
            String str112 = str5;
            ArrayList arrayList2 = w;
            AbstractC1013Js2.c(bytes2.length, 0, length2);
            g.d("POST", new RJ1(c5744m713, length2, bytes2, 0));
            b = AbstractC4586hU2.b(c0029Ag2.b, g.a());
            if (C0029Ag2.d(b)) {
            }
        }
        return AbstractC8195vw.s("success", "message", "Telegram pe bhej diya ✅", true);
    }
}
