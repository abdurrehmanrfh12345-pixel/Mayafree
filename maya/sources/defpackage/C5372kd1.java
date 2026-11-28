package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: kd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5372kd1 implements InterfaceC6659pm2 {
    public static final Map c = CP0.f(new C1727Qp1("youtube_music", new C3117bd1("YT Music", "com.google.android.apps.youtube.music", C3995f81.c0, C3995f81.d0)), new C1727Qp1("spotify", new C3117bd1("Spotify", "com.spotify.music", C3995f81.e0, C3995f81.f0)), new C1727Qp1("gaana", new C3117bd1("Gaana", "com.gaana", C3995f81.g0, C3995f81.h0)), new C1727Qp1("youtube", new C3117bd1("YouTube", "com.google.android.youtube", C3995f81.i0, C3995f81.j0)));
    public static final Map d = CP0.f(new C1727Qp1("yt music", "youtube_music"), new C1727Qp1("ytmusic", "youtube_music"), new C1727Qp1("youtube music", "youtube_music"), new C1727Qp1("yt", "youtube"));
    public final Context a;
    public final List b = TK.m("play_song", "play_favorite_song", "set_music_preferences");

    public C5372kd1(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("play_song"), C0573Fm2.a("play_favorite_song"), C0573Fm2.a("set_music_preferences"));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        int hashCode = str.hashCode();
        if (hashCode != -1877540032) {
            if (hashCode != -1786955763) {
                if (hashCode == 782249281 && str.equals("set_music_preferences")) {
                    return i(jSONObject.optString("default_app"), jSONObject.optString("favorite_song"), cs);
                }
            } else if (str.equals("play_favorite_song")) {
                return f(cs);
            }
        } else if (str.equals("play_song")) {
            return h(jSONObject.getString("query"), cs);
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    public final IW1 d() {
        return IW1.g.d(this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01ce A[Catch: Exception -> 0x01ee, TryCatch #0 {Exception -> 0x01ee, blocks: (B:20:0x01c6, B:22:0x01ce, B:25:0x01f4, B:28:0x01fe, B:29:0x022d, B:52:0x0216), top: B:19:0x01c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01fe A[Catch: Exception -> 0x01ee, TRY_ENTER, TryCatch #0 {Exception -> 0x01ee, blocks: (B:20:0x01c6, B:22:0x01ce, B:25:0x01f4, B:28:0x01fe, B:29:0x022d, B:52:0x0216), top: B:19:0x01c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0297 A[Catch: Exception -> 0x029b, TRY_LEAVE, TryCatch #1 {Exception -> 0x029b, blocks: (B:38:0x024b, B:42:0x0297), top: B:37:0x024b }] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0216 A[Catch: Exception -> 0x01ee, TryCatch #0 {Exception -> 0x01ee, blocks: (B:20:0x01c6, B:22:0x01ce, B:25:0x01f4, B:28:0x01fe, B:29:0x022d, B:52:0x0216), top: B:19:0x01c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, String str2, boolean z, CS cs) {
        C3367cd1 c3367cd1;
        int i;
        C5372kd1 c5372kd1;
        C3117bd1 c3117bd1;
        String str3;
        String str4;
        CharSequence charSequence;
        String str5;
        C3117bd1 c3117bd12;
        String str6;
        C3117bd1 c3117bd13;
        String str7;
        String str8;
        CharSequence charSequence2;
        C5372kd1 c5372kd12;
        AG2 ag2;
        boolean b;
        String str9;
        String str10 = str;
        String str11 = str2;
        if (cs instanceof C3367cd1) {
            c3367cd1 = (C3367cd1) cs;
            int i2 = c3367cd1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3367cd1.V = i2 - Integer.MIN_VALUE;
                Object obj = c3367cd1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3367cd1.V;
                if (i != 0) {
                    LX2.c(obj);
                    if (z) {
                        LV lv = AbstractC7349sY.b;
                        C3618dd1 c3618dd1 = new C3618dd1(this, str11, str10, null);
                        c3367cd1.Q = this;
                        c3367cd1.R = str10;
                        c3367cd1.S = str11;
                        c3367cd1.V = 1;
                        if (KX2.h(lv, c3618dd1, c3367cd1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    c5372kd1 = this;
                } else if (i == 1) {
                    String str12 = (String) c3367cd1.S;
                    String str13 = c3367cd1.R;
                    c5372kd1 = (C5372kd1) c3367cd1.Q;
                    LX2.c(obj);
                    str11 = str12;
                    str10 = str13;
                } else {
                    if (i == 2) {
                        c3117bd13 = (C3117bd1) c3367cd1.S;
                        str11 = c3367cd1.R;
                        str6 = (String) c3367cd1.Q;
                        LX2.c(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(c3117bd13.a, " pe '", str11, "' chalu kar diya 🎶"), true);
                        }
                        File file = W5.a;
                        YK1.d("MUSIC play-from-search unconfirmed app=", str6);
                        String str14 = c3117bd13.a;
                        StringBuilder h = AbstractC8232w42.h(str14, " ko '", str11, "' chalane ko bol diya, par awaaz shuru hoti abhi tak nahi dikhi — 'chal raha hai' mat bolna. User se poochho baj raha hai ya nahi; nahi to ", str14);
                        h.append(" me khud play daba dein.");
                        JSONObject s = AbstractC8195vw.s("success", "message", h.toString(), true);
                        if (!AbstractC2396Xa2.p("unverified")) {
                            s.put("_reason", "unverified");
                        }
                        return s;
                    }
                    if (i == 3) {
                        c3117bd12 = (C3117bd1) c3367cd1.S;
                        str11 = c3367cd1.R;
                        c5372kd1 = (C5372kd1) c3367cd1.Q;
                        LX2.c(obj);
                        str4 = "YouTube pe '";
                        charSequence = "error";
                        str5 = "android.intent.action.VIEW";
                        ag2 = (AG2) obj;
                        if (ag2 != null) {
                            return JU2.d(str11, ag2);
                        }
                        str7 = str5;
                        Intent intent = new Intent(str7, Uri.parse((String) c3117bd12.c.l(str11)));
                        str8 = c3117bd12.b;
                        try {
                            c5372kd1.a.startActivity(intent.setPackage(str8).addFlags(268435456));
                            if (TX2.b(str8, "com.google.android.youtube")) {
                                try {
                                    C7562tO2 c7562tO2 = C7562tO2.T;
                                    c3367cd1.Q = c5372kd1;
                                    c3367cd1.R = str11;
                                    c3367cd1.S = c3117bd12;
                                    c3367cd1.V = 4;
                                    obj = c7562tO2.N(c3367cd1);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c5372kd12 = c5372kd1;
                                    if (((Boolean) obj).booleanValue()) {
                                    }
                                    b = TX2.b(c3117bd12.b, "com.google.android.youtube");
                                    String str15 = c3117bd12.a;
                                    if (b) {
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("success", false);
                                    jSONObject.put("message", str9);
                                    if (AbstractC2396Xa2.p(charSequence)) {
                                    }
                                } catch (Exception unused) {
                                    c5372kd12 = c5372kd1;
                                    charSequence2 = charSequence;
                                    c5372kd12.a.startActivity(new Intent(str7, Uri.parse((String) c3117bd12.d.l(str11))).addFlags(268435456));
                                    String str16 = c3117bd12.a + " app is phone pe nahi mila, isliye browser me '" + str11 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", false);
                                    jSONObject2.put("message", str16);
                                    if (AbstractC2396Xa2.p("not_found")) {
                                    }
                                }
                            } else {
                                c5372kd12 = c5372kd1;
                                b = TX2.b(c3117bd12.b, "com.google.android.youtube");
                                String str152 = c3117bd12.a;
                                if (b) {
                                }
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("success", false);
                                jSONObject3.put("message", str9);
                                if (AbstractC2396Xa2.p(charSequence)) {
                                }
                            }
                        } catch (Exception unused2) {
                            charSequence2 = charSequence;
                            c5372kd12 = c5372kd1;
                            c5372kd12.a.startActivity(new Intent(str7, Uri.parse((String) c3117bd12.d.l(str11))).addFlags(268435456));
                            String str162 = c3117bd12.a + " app is phone pe nahi mila, isliye browser me '" + str11 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                            JSONObject jSONObject22 = new JSONObject();
                            jSONObject22.put("success", false);
                            jSONObject22.put("message", str162);
                            if (AbstractC2396Xa2.p("not_found")) {
                            }
                        }
                    } else {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3117bd12 = (C3117bd1) c3367cd1.S;
                        str11 = c3367cd1.R;
                        c5372kd12 = (C5372kd1) c3367cd1.Q;
                        try {
                            LX2.c(obj);
                            str4 = "YouTube pe '";
                            charSequence = "error";
                            str7 = "android.intent.action.VIEW";
                            try {
                                if (((Boolean) obj).booleanValue()) {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("success", true);
                                    jSONObject4.put("message", str4 + str11 + "' ka pehla video chala diya 🎶");
                                    return jSONObject4;
                                }
                                b = TX2.b(c3117bd12.b, "com.google.android.youtube");
                                String str1522 = c3117bd12.a;
                                if (b) {
                                    str9 = str1522 + " pe '" + str11 + "' search khol diya — pehla video khud tap nahi kar payi (accessibility service ON hai to next time chala dungi), tap karke chala lo.";
                                } else {
                                    str9 = str1522 + " pe '" + str11 + "' khol diya 🎶 — gaana tap karke chala lo.";
                                }
                                JSONObject jSONObject32 = new JSONObject();
                                jSONObject32.put("success", false);
                                jSONObject32.put("message", str9);
                                if (AbstractC2396Xa2.p(charSequence)) {
                                    return jSONObject32;
                                }
                                charSequence2 = charSequence;
                                try {
                                    jSONObject32.put("_reason", charSequence2);
                                    return jSONObject32;
                                } catch (Exception unused3) {
                                    try {
                                        c5372kd12.a.startActivity(new Intent(str7, Uri.parse((String) c3117bd12.d.l(str11))).addFlags(268435456));
                                        String str1622 = c3117bd12.a + " app is phone pe nahi mila, isliye browser me '" + str11 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                                        JSONObject jSONObject222 = new JSONObject();
                                        jSONObject222.put("success", false);
                                        jSONObject222.put("message", str1622);
                                        if (AbstractC2396Xa2.p("not_found")) {
                                        }
                                    } catch (Exception e) {
                                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Music khol nahi paya (", e.getClass().getSimpleName(), ") — gaana chala NAHI."), false);
                                        if (!AbstractC2396Xa2.p(charSequence2)) {
                                            s2.put("_reason", charSequence2);
                                        }
                                        return s2;
                                    }
                                }
                            } catch (Exception unused4) {
                                charSequence2 = charSequence;
                                c5372kd12.a.startActivity(new Intent(str7, Uri.parse((String) c3117bd12.d.l(str11))).addFlags(268435456));
                                String str16222 = c3117bd12.a + " app is phone pe nahi mila, isliye browser me '" + str11 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                                JSONObject jSONObject2222 = new JSONObject();
                                jSONObject2222.put("success", false);
                                jSONObject2222.put("message", str16222);
                                if (AbstractC2396Xa2.p("not_found")) {
                                    return jSONObject2222;
                                }
                                jSONObject2222.put("_reason", "not_found");
                                return jSONObject2222;
                            }
                        } catch (Exception unused5) {
                            charSequence2 = "error";
                            str7 = "android.intent.action.VIEW";
                            c5372kd12.a.startActivity(new Intent(str7, Uri.parse((String) c3117bd12.d.l(str11))).addFlags(268435456));
                            String str162222 = c3117bd12.a + " app is phone pe nahi mila, isliye browser me '" + str11 + "' ka search khol diya — gaana abhi chala NAHI. User ko batao; YouTube pe chahiye to youtube_search_and_play.";
                            JSONObject jSONObject22222 = new JSONObject();
                            jSONObject22222.put("success", false);
                            jSONObject22222.put("message", str162222);
                            if (AbstractC2396Xa2.p("not_found")) {
                            }
                        }
                    }
                }
                Map map = c;
                c3117bd1 = (C3117bd1) map.get(str10);
                if (c3117bd1 == null) {
                    c3117bd1 = (C3117bd1) map.get("youtube");
                }
                str3 = c3117bd1.b;
                if (!TX2.b(str3, "com.google.android.youtube")) {
                    Context context = c5372kd1.a;
                    if (!AbstractC2396Xa2.p(str11)) {
                        charSequence = "error";
                        str4 = "YouTube pe '";
                        Intent intent2 = new Intent("android.media.action.MEDIA_PLAY_FROM_SEARCH");
                        intent2.putExtra("query", str11);
                        str5 = "android.intent.action.VIEW";
                        intent2.putExtra("android.intent.extra.focus", "vnd.android.cursor.item/*");
                        if (str3 != null) {
                            intent2.setPackage(str3);
                        }
                        intent2.addFlags(268435456);
                        try {
                            context.startActivity(intent2);
                            LG2 lg2 = LG2.a;
                            c3367cd1.Q = str10;
                            c3367cd1.R = str11;
                            c3367cd1.S = c3117bd1;
                            c3367cd1.V = 2;
                            obj = lg2.b(c5372kd1.a, 8000L, c3367cd1);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            str6 = str10;
                            c3117bd13 = c3117bd1;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        } catch (Exception unused6) {
                        }
                    }
                }
                str4 = "YouTube pe '";
                charSequence = "error";
                str5 = "android.intent.action.VIEW";
                if (TX2.b(str3, "com.google.android.youtube")) {
                    c3117bd12 = c3117bd1;
                    str7 = str5;
                    Intent intent3 = new Intent(str7, Uri.parse((String) c3117bd12.c.l(str11)));
                    str8 = c3117bd12.b;
                    c5372kd1.a.startActivity(intent3.setPackage(str8).addFlags(268435456));
                    if (TX2.b(str8, "com.google.android.youtube")) {
                    }
                } else {
                    LG2 lg22 = LG2.a;
                    Context context2 = c5372kd1.a;
                    c3367cd1.Q = c5372kd1;
                    c3367cd1.R = str11;
                    c3367cd1.S = c3117bd1;
                    c3367cd1.V = 3;
                    obj = lg22.f(c3367cd1, context2, str11);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3117bd12 = c3117bd1;
                    ag2 = (AG2) obj;
                    if (ag2 != null) {
                    }
                    str7 = str5;
                    Intent intent32 = new Intent(str7, Uri.parse((String) c3117bd12.c.l(str11)));
                    str8 = c3117bd12.b;
                    c5372kd1.a.startActivity(intent32.setPackage(str8).addFlags(268435456));
                    if (TX2.b(str8, "com.google.android.youtube")) {
                    }
                }
            }
        }
        c3367cd1 = new C3367cd1(this, cs);
        Object obj2 = c3367cd1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3367cd1.V;
        if (i != 0) {
        }
        Map map2 = c;
        c3117bd1 = (C3117bd1) map2.get(str10);
        if (c3117bd1 == null) {
        }
        str3 = c3117bd1.b;
        if (!TX2.b(str3, "com.google.android.youtube")) {
        }
        str4 = "YouTube pe '";
        charSequence = "error";
        str5 = "android.intent.action.VIEW";
        if (TX2.b(str3, "com.google.android.youtube")) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012b A[EDGE_INSN: B:103:0x012b->B:104:0x012b BREAK  A[LOOP:0: B:69:0x00ba->B:76:0x0120], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0406 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r1v14, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        C3868ed1 c3868ed1;
        EnumC7579tT enumC7579tT;
        int i;
        C5372kd1 c5372kd1;
        Object h;
        C5372kd1 c5372kd12;
        V41 v41;
        long longValue;
        List<X90> list;
        String str;
        Iterator it;
        boolean hasNext;
        List list2;
        Iterator it2;
        ArrayList arrayList;
        Iterator it3;
        Iterator it4;
        Object next;
        Z90 z90;
        V41 v412;
        boolean z;
        String lowerCase;
        EnumC7579tT enumC7579tT2;
        V41 v413;
        Object obj;
        Iterator it5;
        EnumC7579tT enumC7579tT3;
        V41 v414;
        String obj2;
        C7420sp2 c7420sp2;
        int i2;
        boolean z2;
        int i3;
        Object obj3;
        W90 w90;
        String str2;
        int i4;
        W90 w902;
        if (cs instanceof C3868ed1) {
            c3868ed1 = (C3868ed1) cs;
            int i5 = c3868ed1.W;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c3868ed1.W = i5 - Integer.MIN_VALUE;
                Object obj4 = c3868ed1.U;
                enumC7579tT = EnumC7579tT.N;
                i = c3868ed1.W;
                if (i != 0) {
                    LX2.c(obj4);
                    IW1 d2 = d();
                    c3868ed1.Q = this;
                    c3868ed1.W = 1;
                    obj4 = AbstractC7070rQ2.i(d2.f, c3868ed1);
                    if (obj4 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5372kd1 = this;
                } else if (i == 1) {
                    c5372kd1 = (C5372kd1) c3868ed1.Q;
                    LX2.c(obj4);
                } else {
                    if (i == 2) {
                        v41 = c3868ed1.R;
                        C5372kd1 c5372kd13 = (C5372kd1) c3868ed1.Q;
                        LX2.c(obj4);
                        c5372kd12 = c5372kd13;
                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj4;
                        longValue = ((Number) c1727Qp1.N).longValue();
                        list = (List) c1727Qp1.O;
                        str = v41.K;
                        List list3 = AbstractC3104ba0.a;
                        ArrayList arrayList2 = new ArrayList();
                        it = list.iterator();
                        while (true) {
                            hasNext = it.hasNext();
                            list2 = AbstractC3104ba0.b;
                            if (hasNext) {
                                break;
                            }
                            Object next2 = it.next();
                            String str3 = ((X90) next2).a;
                            String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                            List list4 = AbstractC3104ba0.a;
                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                Iterator it6 = list4.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        break;
                                    }
                                    if (AbstractC1564Pa2.x(lowerCase2, (String) it6.next(), false)) {
                                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                            Iterator it7 = list2.iterator();
                                            while (true) {
                                                if (!it7.hasNext()) {
                                                    break;
                                                }
                                                if (AbstractC1564Pa2.x(lowerCase2, (String) it7.next(), false)) {
                                                    if (!AbstractC3104ba0.a(str3)) {
                                                        arrayList2.add(next2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            X90 x90 = (X90) it2.next();
                            String str4 = x90.a;
                            C8954yy0 it8 = BU2.v(0, str4.length()).iterator();
                            while (true) {
                                if (!it8.P) {
                                    obj = null;
                                    break;
                                }
                                obj = it8.next();
                                if (AbstractC3104ba0.b(((Number) obj).intValue(), str4)) {
                                    break;
                                }
                            }
                            Integer num = (Integer) obj;
                            int intValue = num != null ? num.intValue() : -1;
                            if (intValue >= 0) {
                                int i6 = intValue + 1;
                                C8954yy0 it9 = BU2.v(i6, str4.length()).iterator();
                                while (true) {
                                    if (!it9.P) {
                                        it5 = it2;
                                        obj3 = null;
                                        break;
                                    }
                                    obj3 = it9.next();
                                    it5 = it2;
                                    if (AbstractC3104ba0.b(((Number) obj3).intValue(), str4)) {
                                        break;
                                    }
                                    it2 = it5;
                                }
                                Integer num2 = (Integer) obj3;
                                int intValue2 = num2 != null ? num2.intValue() : -1;
                                if (intValue2 > i6) {
                                    obj2 = AbstractC1564Pa2.s0(str4.substring(i6, intValue2)).toString();
                                    int length = obj2.length();
                                    if (2 > length || length >= 81) {
                                        obj2 = null;
                                    }
                                    enumC7579tT3 = enumC7579tT;
                                    v414 = v41;
                                    if (obj2 != null) {
                                        List d0 = AbstractC1564Pa2.d0(x90.a.toLowerCase(Locale.ROOT), new char[]{' ', ',', '.', ':'}, 0, 6);
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj5 : d0) {
                                            if (!AbstractC2396Xa2.p((String) obj5)) {
                                                arrayList4.add(obj5);
                                            }
                                        }
                                        Iterator it10 = arrayList4.iterator();
                                        int i7 = 0;
                                        while (it10.hasNext()) {
                                            String str5 = (String) it10.next();
                                            Iterator it11 = it10;
                                            if (AbstractC2396Xa2.u(str5, "favourite", false) || AbstractC2396Xa2.u(str5, "favorite", false) || AbstractC2396Xa2.u(str5, "pasandida", false)) {
                                                i2 = i7;
                                                break;
                                            }
                                            i7++;
                                            it10 = it11;
                                        }
                                        i2 = -1;
                                        if (i2 >= 0 && (i3 = i2 + 1) < arrayList4.size()) {
                                            String str6 = (String) arrayList4.get(i3);
                                            boolean z3 = list2 instanceof Collection;
                                            if (!z3 || !list2.isEmpty()) {
                                                Iterator it12 = list2.iterator();
                                                while (it12.hasNext()) {
                                                    Iterator it13 = it12;
                                                    if (AbstractC2396Xa2.u(str6, AbstractC1564Pa2.s0((String) it12.next()).toString(), false)) {
                                                        break;
                                                    }
                                                    it12 = it13;
                                                }
                                            }
                                            int i8 = i2 + 2;
                                            if (i8 < arrayList4.size() && (!z3 || !list2.isEmpty())) {
                                                Iterator it14 = list2.iterator();
                                                while (it14.hasNext()) {
                                                    Iterator it15 = it14;
                                                    if (AbstractC2396Xa2.u((String) arrayList4.get(i8), AbstractC1564Pa2.s0((String) it14.next()).toString(), false)) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                    it14 = it15;
                                                }
                                            }
                                        }
                                        z2 = false;
                                        c7420sp2 = new C7420sp2(x90, obj2, Boolean.valueOf(z2));
                                    } else {
                                        c7420sp2 = null;
                                    }
                                    if (c7420sp2 != null) {
                                        arrayList3.add(c7420sp2);
                                    }
                                    it2 = it5;
                                    enumC7579tT = enumC7579tT3;
                                    v41 = v414;
                                }
                            } else {
                                it5 = it2;
                            }
                            String lowerCase3 = str4.toLowerCase(Locale.ROOT);
                            Iterator it16 = list2.iterator();
                            int i9 = 0;
                            int i10 = -1;
                            while (it16.hasNext()) {
                                String str7 = (String) it16.next();
                                Iterator it17 = it16;
                                EnumC7579tT enumC7579tT4 = enumC7579tT;
                                V41 v415 = v41;
                                int L = AbstractC1564Pa2.L(lowerCase3, AbstractC1564Pa2.s0(str7).toString(), 0, false, 6);
                                if (L >= 0 && (i10 < 0 || L < i10)) {
                                    i9 = AbstractC1564Pa2.s0(str7).toString().length();
                                    i10 = L;
                                }
                                enumC7579tT = enumC7579tT4;
                                it16 = it17;
                                v41 = v415;
                            }
                            enumC7579tT3 = enumC7579tT;
                            v414 = v41;
                            if (i10 >= 0) {
                                String x0 = AbstractC1564Pa2.x0(AbstractC1564Pa2.s0(str4.substring(i10 + i9)).toString(), ':', '-', ' ');
                                for (String str8 : TK.m("ab ", "is ", "hai ")) {
                                    if (AbstractC2396Xa2.u(x0.toLowerCase(Locale.ROOT), str8, false)) {
                                        x0 = x0.substring(str8.length());
                                    }
                                }
                                for (String str9 : TK.m(" hai.", " hai", ".")) {
                                    if (AbstractC2396Xa2.m(x0.toLowerCase(Locale.ROOT), str9, false)) {
                                        x0 = AbstractC1564Pa2.B(str9.length(), x0);
                                    }
                                }
                                obj2 = AbstractC1564Pa2.s0(x0).toString();
                                int length2 = obj2.length();
                                if (2 <= length2 && length2 < 81) {
                                    List d02 = AbstractC1564Pa2.d0(obj2.toLowerCase(Locale.ROOT), new char[]{' '}, 0, 6);
                                    ArrayList arrayList5 = new ArrayList();
                                    for (Object obj6 : d02) {
                                        if (!AbstractC2396Xa2.p((String) obj6)) {
                                            arrayList5.add(obj6);
                                        }
                                    }
                                    if (!arrayList5.isEmpty()) {
                                        Iterator it18 = arrayList5.iterator();
                                        while (it18.hasNext()) {
                                            if (AbstractC3104ba0.c.contains((String) it18.next())) {
                                            }
                                        }
                                    }
                                    if (obj2 != null) {
                                    }
                                    if (c7420sp2 != null) {
                                    }
                                    it2 = it5;
                                    enumC7579tT = enumC7579tT3;
                                    v41 = v414;
                                }
                            }
                            obj2 = null;
                            if (obj2 != null) {
                            }
                            if (c7420sp2 != null) {
                            }
                            it2 = it5;
                            enumC7579tT = enumC7579tT3;
                            v41 = v414;
                        }
                        EnumC7579tT enumC7579tT5 = enumC7579tT;
                        V41 v416 = v41;
                        arrayList = new ArrayList();
                        it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            Object next3 = it3.next();
                            if (!((Boolean) ((C7420sp2) next3).P).booleanValue()) {
                                arrayList.add(next3);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            arrayList3 = arrayList;
                        }
                        it4 = arrayList3.iterator();
                        if (it4.hasNext()) {
                            next = null;
                        } else {
                            next = it4.next();
                            if (it4.hasNext()) {
                                long j = ((X90) ((C7420sp2) next).N).b;
                                do {
                                    Object next4 = it4.next();
                                    long j2 = ((X90) ((C7420sp2) next4).N).b;
                                    if (j < j2) {
                                        next = next4;
                                        j = j2;
                                    }
                                } while (it4.hasNext());
                            }
                        }
                        C7420sp2 c7420sp22 = (C7420sp2) next;
                        z90 = c7420sp22 == null ? new Z90(((X90) c7420sp22.N).b, (String) c7420sp22.O) : null;
                        if ((!AbstractC2396Xa2.p(str)) && longValue == 0) {
                            List list5 = AbstractC3104ba0.a;
                            lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
                            if (lowerCase.length() != 0 && !list.isEmpty()) {
                                for (X90 x902 : list) {
                                    List list6 = AbstractC3104ba0.a;
                                    if (AbstractC3104ba0.a(x902.a)) {
                                        z = false;
                                        if (AbstractC1564Pa2.x(x902.a.toLowerCase(Locale.ROOT), lowerCase, false)) {
                                            W5.c("MUSIC favourite: dropped a cached guess that memory disowns");
                                            try {
                                                IW1 d3 = c5372kd12.d();
                                                c3868ed1.Q = c5372kd12;
                                                v412 = v416;
                                                try {
                                                    c3868ed1.R = v412;
                                                    c3868ed1.S = z90;
                                                    c3868ed1.T = longValue;
                                                    c3868ed1.W = 3;
                                                    obj4 = DT2.c(UU1.a(IW1.g, d3.a), new AbstractC8122vd2(2, null), c3868ed1);
                                                    enumC7579tT = enumC7579tT5;
                                                    if (obj4 == enumC7579tT) {
                                                        return enumC7579tT;
                                                    }
                                                } catch (Throwable unused) {
                                                    enumC7579tT = enumC7579tT5;
                                                    str = "";
                                                    List list7 = AbstractC3104ba0.a;
                                                    if (z90 != null) {
                                                    }
                                                    if (w90 == null) {
                                                    }
                                                }
                                            } catch (Throwable unused2) {
                                                enumC7579tT = enumC7579tT5;
                                                v412 = v416;
                                            }
                                        } else {
                                            enumC7579tT2 = enumC7579tT5;
                                            v413 = v416;
                                        }
                                    } else {
                                        enumC7579tT2 = enumC7579tT5;
                                        v413 = v416;
                                    }
                                    enumC7579tT5 = enumC7579tT2;
                                    v416 = v413;
                                }
                            }
                        }
                        enumC7579tT = enumC7579tT5;
                        v412 = v416;
                        z = false;
                        List list72 = AbstractC3104ba0.a;
                        w90 = (z90 != null || z90.b <= longValue) ? AbstractC2396Xa2.p(str) ^ true ? new W90(AbstractC1564Pa2.s0(str).toString(), 1) : z90 != null ? new W90(z90.a, 2) : null : new W90(z90.a, 2);
                        if (w90 == null) {
                            String str10 = v412.J;
                            str2 = AbstractC2396Xa2.p(str10) ? "youtube" : str10;
                            c3868ed1.Q = null;
                            c3868ed1.R = null;
                            c3868ed1.S = null;
                            c3868ed1.W = 4;
                            obj4 = c5372kd12.g(str2, c3868ed1);
                            return obj4 == enumC7579tT ? enumC7579tT : obj4;
                        }
                        File file = W5.a;
                        boolean z4 = !AbstractC2396Xa2.p(str);
                        boolean z5 = z90 != null ? true : z;
                        StringBuilder sb = new StringBuilder("MUSIC favourite from=");
                        sb.append(AbstractC3830eU.p(w90.b));
                        sb.append(" saved=");
                        sb.append(z4);
                        sb.append(" memory=");
                        AbstractC8452wx2.k(sb, z5);
                        String str11 = v412.J;
                        str2 = AbstractC2396Xa2.p(str11) ? "youtube" : str11;
                        c3868ed1.Q = w90;
                        c3868ed1.R = null;
                        c3868ed1.S = null;
                        c3868ed1.W = 5;
                        i4 = 1;
                        obj4 = c5372kd12.e(str2, w90.a, true, c3868ed1);
                        if (obj4 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        w902 = w90;
                        JSONObject jSONObject = (JSONObject) obj4;
                        if (w902.b != i4) {
                        }
                        return new JSONObject(jSONObject.toString()).put("message", jSONObject.optString("message") + " [Favourite gaana (" + r0 + "): \"" + w902.a + "\". User ko yahi naam batao. Agar wo bole ye galat hai, sahi naam set_music_preferences(favorite_song=…) se save karo.]");
                    }
                    if (i != 3) {
                        if (i == 4) {
                            LX2.c(obj4);
                        }
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        w902 = (W90) c3868ed1.Q;
                        LX2.c(obj4);
                        i4 = 1;
                        JSONObject jSONObject2 = (JSONObject) obj4;
                        String str12 = w902.b != i4 ? "Settings me save kiya hua" : "jo user ne bataya tha";
                        return new JSONObject(jSONObject2.toString()).put("message", jSONObject2.optString("message") + " [Favourite gaana (" + str12 + "): \"" + w902.a + "\". User ko yahi naam batao. Agar wo bole ye galat hai, sahi naam set_music_preferences(favorite_song=…) se save karo.]");
                    }
                    longValue = c3868ed1.T;
                    z90 = c3868ed1.S;
                    v412 = c3868ed1.R;
                    c5372kd12 = (C5372kd1) c3868ed1.Q;
                    try {
                        LX2.c(obj4);
                        z = false;
                        try {
                        } catch (Throwable unused3) {
                            str = "";
                            List list722 = AbstractC3104ba0.a;
                            if (z90 != null) {
                            }
                            if (w90 == null) {
                            }
                        }
                    } catch (Throwable unused4) {
                        z = false;
                        str = "";
                        List list7222 = AbstractC3104ba0.a;
                        if (z90 != null) {
                        }
                        if (w90 == null) {
                        }
                    }
                }
                V41 v417 = (V41) obj4;
                LV lv = AbstractC7349sY.b;
                C4119fd1 c4119fd1 = new C4119fd1(c5372kd1, null);
                c3868ed1.Q = c5372kd1;
                c3868ed1.R = v417;
                c3868ed1.W = 2;
                h = KX2.h(lv, c4119fd1, c3868ed1);
                if (h != enumC7579tT) {
                    return enumC7579tT;
                }
                c5372kd12 = c5372kd1;
                v41 = v417;
                obj4 = h;
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj4;
                longValue = ((Number) c1727Qp12.N).longValue();
                list = (List) c1727Qp12.O;
                str = v41.K;
                List list32 = AbstractC3104ba0.a;
                ArrayList arrayList22 = new ArrayList();
                it = list.iterator();
                while (true) {
                    hasNext = it.hasNext();
                    list2 = AbstractC3104ba0.b;
                    if (hasNext) {
                    }
                }
                ArrayList arrayList32 = new ArrayList();
                it2 = arrayList22.iterator();
                while (it2.hasNext()) {
                }
                EnumC7579tT enumC7579tT52 = enumC7579tT;
                V41 v4162 = v41;
                arrayList = new ArrayList();
                it3 = arrayList32.iterator();
                while (it3.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
                it4 = arrayList32.iterator();
                if (it4.hasNext()) {
                }
                C7420sp2 c7420sp222 = (C7420sp2) next;
                if (c7420sp222 == null) {
                }
                if (!AbstractC2396Xa2.p(str)) {
                    List list52 = AbstractC3104ba0.a;
                    lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0) {
                        while (r1.hasNext()) {
                        }
                    }
                }
                enumC7579tT = enumC7579tT52;
                v412 = v4162;
                z = false;
                List list72222 = AbstractC3104ba0.a;
                if (z90 != null) {
                }
                if (w90 == null) {
                }
            }
        }
        c3868ed1 = new C3868ed1(this, cs);
        Object obj42 = c3868ed1.U;
        enumC7579tT = EnumC7579tT.N;
        i = c3868ed1.W;
        if (i != 0) {
        }
        V41 v4172 = (V41) obj42;
        LV lv2 = AbstractC7349sY.b;
        C4119fd1 c4119fd12 = new C4119fd1(c5372kd1, null);
        c3868ed1.Q = c5372kd1;
        c3868ed1.R = v4172;
        c3868ed1.W = 2;
        h = KX2.h(lv2, c4119fd12, c3868ed1);
        if (h != enumC7579tT) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, CS cs) {
        C4370gd1 c4370gd1;
        int i;
        String str2;
        C5372kd1 c5372kd1;
        ArrayList arrayList;
        Object next;
        C5372kd1 c5372kd12;
        Object next2;
        Y90 y90;
        Y90 y902;
        if (cs instanceof C4370gd1) {
            c4370gd1 = (C4370gd1) cs;
            int i2 = c4370gd1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4370gd1.U = i2 - Integer.MIN_VALUE;
                Object obj = c4370gd1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4370gd1.U;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C4621hd1 c4621hd1 = new C4621hd1(this, null);
                    c4370gd1.Q = this;
                    c4370gd1.R = str;
                    c4370gd1.U = 1;
                    obj = KX2.h(lv, c4621hd1, c4370gd1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = str;
                    c5372kd1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y902 = (Y90) c4370gd1.Q;
                        LX2.c(obj);
                        JSONObject jSONObject = (JSONObject) obj;
                        String m = !y902.c ? AbstractC5894mj.m(new StringBuilder("sabse zyada chalaya gaana ("), y902.b, " baar)") : "pichhli baar chalaya gaana";
                        String str3 = !jSONObject.optBoolean("success") ? "ye lagaya" : "ye chalane ki koshish ki (upar likha hai chala ya nahi)";
                        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                        String optString = jSONObject.optString("message");
                        StringBuilder sb = new StringBuilder();
                        sb.append(optString);
                        sb.append(" [Favourite save NAHI hai, isliye ye tumhara ");
                        sb.append(m);
                        sb.append(" hai: \"");
                        return jSONObject2.put("message", AbstractC5894mj.n(sb, y902.a, "\". User ko seedha batao ki favourite pata nahi tha isliye ", str3, "; unka favourite kaunsa hai poochh lo aur bataayein to set_music_preferences(favorite_song=…) se save karo.]"));
                    }
                    str2 = c4370gd1.R;
                    c5372kd1 = (C5372kd1) c4370gd1.Q;
                    LX2.c(obj);
                }
                List list = (List) obj;
                List list2 = AbstractC3104ba0.a;
                long currentTimeMillis = System.currentTimeMillis();
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    C2853aa0 c2853aa0 = (C2853aa0) obj2;
                    if (!AbstractC2396Xa2.p(c2853aa0.a)) {
                        long j = currentTimeMillis - 5184000000L;
                        long j2 = c2853aa0.b;
                        if (j <= j2 && j2 <= currentTimeMillis) {
                            arrayList.add(obj2);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next3 = it.next();
                        String R = SK.R(AbstractC8195vw.p("\\s+", 0, AbstractC1564Pa2.s0(((C2853aa0) next3).a).toString().toLowerCase(Locale.ROOT)), " ", null, null, null, 62);
                        Object obj3 = linkedHashMap.get(R);
                        if (obj3 == null) {
                            obj3 = new ArrayList();
                            linkedHashMap.put(R, obj3);
                        }
                        ((List) obj3).add(next3);
                    }
                    List list3 = (List) SK.Y(linkedHashMap.values(), new C7107ra(new IT(12), 6));
                    Iterator it2 = list3.iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            long j3 = ((C2853aa0) next).b;
                            while (true) {
                                Object next4 = it2.next();
                                c5372kd12 = c5372kd1;
                                long j4 = ((C2853aa0) next4).b;
                                if (j3 < j4) {
                                    j3 = j4;
                                    next = next4;
                                }
                                if (!it2.hasNext()) {
                                    break;
                                }
                                c5372kd1 = c5372kd12;
                            }
                        } else {
                            c5372kd12 = c5372kd1;
                        }
                    } else {
                        c5372kd12 = c5372kd1;
                        next = null;
                    }
                    C2853aa0 c2853aa02 = (C2853aa0) next;
                    if (list3.size() >= 2) {
                        y90 = new Y90(AbstractC1564Pa2.s0(c2853aa02.a).toString(), list3.size(), true);
                    } else {
                        Iterator it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (it3.hasNext()) {
                                long j5 = ((C2853aa0) next2).b;
                                do {
                                    Object next5 = it3.next();
                                    long j6 = ((C2853aa0) next5).b;
                                    if (j5 < j6) {
                                        next2 = next5;
                                        j5 = j6;
                                    }
                                } while (it3.hasNext());
                            }
                        } else {
                            next2 = null;
                        }
                        y90 = new Y90(AbstractC1564Pa2.s0(((C2853aa0) next2).a).toString(), 1, false);
                    }
                } else {
                    c5372kd12 = c5372kd1;
                    y90 = null;
                }
                File file = W5.a;
                W5.c("MUSIC favourite none history=" + list.size() + " pick=" + (y90 == null ? y90.c ? "most_played" : "last_played" : "none"));
                if (y90 != null) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "Tumhara favourite gaana mujhe pata nahi — na Settings me set hai, na tumne bataya hai, aur abhi tak koi gaana bhi nahi chalaya. User se poochho kaunsa chalau; agar unhone bas 'koi gaana' maanga tha to unki pasand ka koi mashhoor gaana play_song se khud chala do. Favourite bataayein to set_music_preferences(favorite_song=…) se save karo.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s.put("_reason", "needs_input");
                    }
                    return s;
                }
                c4370gd1.Q = y90;
                c4370gd1.R = null;
                c4370gd1.U = 2;
                obj = c5372kd12.e(str2, y90.a, false, c4370gd1);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                y902 = y90;
                JSONObject jSONObject3 = (JSONObject) obj;
                if (!y902.c) {
                }
                if (!jSONObject3.optBoolean("success")) {
                }
                JSONObject jSONObject22 = new JSONObject(jSONObject3.toString());
                String optString2 = jSONObject3.optString("message");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(optString2);
                sb2.append(" [Favourite save NAHI hai, isliye ye tumhara ");
                sb2.append(m);
                sb2.append(" hai: \"");
                return jSONObject22.put("message", AbstractC5894mj.n(sb2, y902.a, "\". User ko seedha batao ki favourite pata nahi tha isliye ", str3, "; unka favourite kaunsa hai poochh lo aur bataayein to set_music_preferences(favorite_song=…) se save karo.]"));
            }
        }
        c4370gd1 = new C4370gd1(this, cs);
        Object obj4 = c4370gd1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4370gd1.U;
        if (i != 0) {
        }
        List list4 = (List) obj4;
        List list22 = AbstractC3104ba0.a;
        long currentTimeMillis2 = System.currentTimeMillis();
        arrayList = new ArrayList();
        while (r14.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
        File file2 = W5.a;
        if (y90 == null) {
        }
        W5.c("MUSIC favourite none history=" + list4.size() + " pick=" + (y90 == null ? y90.c ? "most_played" : "last_played" : "none"));
        if (y90 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008b A[PHI: r8
      0x008b: PHI (r8v14 java.lang.Object) = (r8v12 java.lang.Object), (r8v1 java.lang.Object) binds: [B:20:0x0088, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, CS cs) {
        C4872id1 c4872id1;
        int i;
        C5372kd1 c5372kd1;
        String str2;
        if (cs instanceof C4872id1) {
            c4872id1 = (C4872id1) cs;
            int i2 = c4872id1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4872id1.U = i2 - Integer.MIN_VALUE;
                Object obj = c4872id1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4872id1.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kaunsa gaana chalau? Naam batao.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    IW1 d2 = d();
                    c4872id1.Q = this;
                    c4872id1.R = str;
                    c4872id1.U = 1;
                    obj = AbstractC7070rQ2.i(d2.f, c4872id1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5372kd1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c4872id1.R;
                    c5372kd1 = c4872id1.Q;
                    LX2.c(obj);
                }
                str2 = ((V41) obj).J;
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = "youtube";
                }
                c4872id1.Q = null;
                c4872id1.R = null;
                c4872id1.U = 2;
                obj = c5372kd1.e(str2, str, true, c4872id1);
                return obj != enumC7579tT ? enumC7579tT : obj;
            }
        }
        c4872id1 = new C4872id1(this, cs);
        Object obj2 = c4872id1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4872id1.U;
        if (i != 0) {
        }
        str2 = ((V41) obj2).J;
        if (AbstractC2396Xa2.p(str2)) {
        }
        c4872id1.Q = null;
        c4872id1.R = null;
        c4872id1.U = 2;
        obj2 = c5372kd1.e(str2, str, true, c4872id1);
        if (obj2 != enumC7579tT2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, String str2, CS cs) {
        C5121jd1 c5121jd1;
        int i;
        ArrayList arrayList;
        String str3;
        C5372kd1 c5372kd1;
        Object obj;
        String str4;
        ArrayList arrayList2;
        String str5;
        if (cs instanceof C5121jd1) {
            c5121jd1 = (C5121jd1) cs;
            int i2 = c5121jd1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5121jd1.W = i2 - Integer.MIN_VALUE;
                Object obj2 = c5121jd1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5121jd1.W;
                Map map = c;
                if (i != 0) {
                    LX2.c(obj2);
                    arrayList = new ArrayList();
                    String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
                    if (!AbstractC2396Xa2.p(lowerCase)) {
                        Iterator it = map.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (TX2.b((String) obj, lowerCase)) {
                                break;
                            }
                        }
                        String str6 = (String) obj;
                        str4 = str6 == null ? (String) d.get(lowerCase) : str6;
                        if (str4 == null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Music app youtube_music, spotify, gaana ya youtube me se hona chahiye.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        IW1 d2 = d();
                        c5121jd1.Q = this;
                        c5121jd1.R = str2;
                        c5121jd1.S = arrayList;
                        c5121jd1.T = str4;
                        c5121jd1.W = 1;
                        if (DT2.c(UU1.a(IW1.g, d2.a), new OV1(str4, null), c5121jd1) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str3 = str2;
                        c5372kd1 = this;
                    } else {
                        str3 = str2;
                        c5372kd1 = this;
                        if (!AbstractC2396Xa2.p(str3)) {
                            IW1 d3 = c5372kd1.d();
                            String obj3 = AbstractC1564Pa2.s0(str3).toString();
                            c5121jd1.Q = str3;
                            c5121jd1.R = arrayList;
                            c5121jd1.S = null;
                            c5121jd1.T = null;
                            c5121jd1.W = 2;
                            if (DT2.c(UU1.a(IW1.g, d3.a), new SV1(obj3, null), c5121jd1) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            arrayList2 = arrayList;
                            str5 = str3;
                            arrayList2.add("favorite gaana \"" + AbstractC1564Pa2.s0(str5).toString() + "\"");
                            arrayList = arrayList2;
                        }
                        if (arrayList.isEmpty()) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ?? r3 = (List) c5121jd1.R;
                        str5 = (String) c5121jd1.Q;
                        LX2.c(obj2);
                        arrayList2 = r3;
                        arrayList2.add("favorite gaana \"" + AbstractC1564Pa2.s0(str5).toString() + "\"");
                        arrayList = arrayList2;
                        if (arrayList.isEmpty()) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Set kar diya: ", SK.R(arrayList, " aur ", null, null, null, 62), " ✅"), true);
                        }
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Kya set karu — default app ya favorite gaana?", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    str4 = c5121jd1.T;
                    arrayList = c5121jd1.S;
                    str3 = (String) c5121jd1.R;
                    c5372kd1 = (C5372kd1) c5121jd1.Q;
                    LX2.c(obj2);
                }
                arrayList.add("default app " + ((C3117bd1) map.get(str4)).a);
                if (!AbstractC2396Xa2.p(str3)) {
                }
                if (arrayList.isEmpty()) {
                }
            }
        }
        c5121jd1 = new C5121jd1(this, cs);
        Object obj22 = c5121jd1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5121jd1.W;
        Map map2 = c;
        if (i != 0) {
        }
        arrayList.add("default app " + ((C3117bd1) map2.get(str4)).a);
        if (!AbstractC2396Xa2.p(str3)) {
        }
        if (arrayList.isEmpty()) {
        }
    }
}
