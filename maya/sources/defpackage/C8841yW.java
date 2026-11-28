package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.getmaya.android.core.ReminderReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: yW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8841yW implements InterfaceC6659pm2 {
    public static volatile T72 e;
    public final /* synthetic */ int a;
    public final List b;
    public final Object c;
    public final Object d;

    public C8841yW(C9114zb2 c9114zb2, YQ1 yq1) {
        this.a = 4;
        this.c = c9114zb2;
        this.d = yq1;
        this.b = TK.m("translate_text", "get_news");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            case 3:
                return this.b;
            case 4:
                return this.b;
            case 5:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        switch (this.a) {
            case 0:
                return Collections.singletonList(C0573Fm2.a("delegate_task"));
            case 1:
                return TK.m(C0573Fm2.a("list_event_triggers"), C0573Fm2.a("set_event_trigger"));
            case 2:
                return TK.m(C0573Fm2.a("find_files"), C0573Fm2.a("open_file"), C0573Fm2.a("share_file"), C0573Fm2.a("share_text"), C0573Fm2.a("delete_file"));
            case 3:
                return Collections.singletonList(C0573Fm2.a("instagram_reels"));
            case 4:
                return TK.m(C0573Fm2.a("translate_text"), C0573Fm2.a("get_news"));
            case 5:
                return TK.m(C0573Fm2.a("add_reminder"), C0573Fm2.a("list_reminders"), C0573Fm2.a("complete_reminder"));
            default:
                return TK.m(C0573Fm2.a("sos_alert"), C0573Fm2.a("cancel_sos"), C0573Fm2.a("add_favorite"), C0573Fm2.a("remove_favorite"), C0573Fm2.a("list_favorites"), C0573Fm2.a("set_country_code"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0383, code lost:
    
        if (r4.equals("everyday") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03c6, code lost:
    
        r5 = 1440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x038d, code lost:
    
        if (r4.equals("daily") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0396, code lost:
    
        if (r4.equals("week") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x03dd, code lost:
    
        r5 = 10080;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x039f, code lost:
    
        if (r4.equals("once") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x03a8, code lost:
    
        if (r4.equals("none") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x03b1, code lost:
    
        if (r4.equals("hour") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0409, code lost:
    
        r5 = 60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x03ba, code lost:
    
        if (r4.equals("roz") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x03c3, code lost:
    
        if (r4.equals("day") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x03cf, code lost:
    
        if (r4.equals("") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x03da, code lost:
    
        if (r4.equals("weekly") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x03e6, code lost:
    
        if (r4.equals("hourly") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0656, code lost:
    
        if (r0.equals("skip_ads") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0777, code lost:
    
        defpackage.PG1.a.g(r5, true);
        r0 = new org.json.JSONObject();
        r0.put("success", true);
        r0.put("message", "Ad skip ON — Reels me jo bhi ad wali reel aayegi, main use turant aage badha dungi. Ye hamesha chalu rahega, jab tak aap band na karo.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x078a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0660, code lost:
    
        if (r0.equals("auto_scroll_on") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:?, code lost:
    
        return r9.b(true, r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x066d, code lost:
    
        if (r0.equals("auto_off") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:?, code lost:
    
        return r9.b(false, r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0696, code lost:
    
        if (r0.equals("autoscroll") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x06bf, code lost:
    
        if (r0.equals("prev") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x074c, code lost:
    
        r0 = defpackage.EnumC4529hG1.O;
        r9.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:?, code lost:
    
        return r9.z(defpackage.C3700dy0.y(r0), r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0703, code lost:
    
        if (r0.equals("back") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x070c, code lost:
    
        if (r0.equals("auto") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0715, code lost:
    
        if (r0.equals("auto_scroll_off") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0724, code lost:
    
        if (r0.equals("auto_on") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x073b, code lost:
    
        if (r0.equals("auto_scroll") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0749, code lost:
    
        if (r0.equals("previous") == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0760, code lost:
    
        if (r0.equals("skip_ads_on") == false) goto L342;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:288:0x064b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:354:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        boolean z;
        long longValue;
        KI1 ki1;
        KI1 a;
        int size;
        int i = 1;
        switch (this.a) {
            case 0:
                if (!TX2.b(str, "delegate_task")) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                }
                String string = jSONObject.getString("task");
                String obj = AbstractC1564Pa2.s0(jSONObject.optString("context", "")).toString();
                C2638Zj0 c2638Zj0 = new C2638Zj0((String) this.c);
                C2439Xl1 c2439Xl1 = new C2439Xl1((String) this.d);
                if (!c2638Zj0.i() && !c2439Xl1.i()) {
                    return AbstractC8195vw.s("success", "message", "Sub-agent ke liye Groq ya OpenRouter API key Settings > Advanced me daalni padegi — abhi koi set nahi hai.", false);
                }
                if (!AbstractC2396Xa2.p(obj)) {
                    string = AbstractC3830eU.j(string, "\n\nContext:\n", obj);
                }
                return KX2.h(AbstractC7349sY.b, new C8591xW(c2638Zj0, string, c2439Xl1, null), cs);
            case 1:
                boolean b = TX2.b(str, "list_event_triggers");
                I50 i50 = (I50) this.d;
                if (b) {
                    if (!i50.c()) {
                        return AbstractC8195vw.s("success", "message", "Event announcements abhi poori tarah band hain. User bole to set_event_trigger se 'sab' on kar do.", true);
                    }
                    ArrayList b2 = i50.b();
                    if (b2.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", "Abhi koi bhi event announcement on nahi hai.", true);
                    }
                    C2980b50 c2980b50 = EnumC6735q50.n0;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = c2980b50.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (!b2.contains((EnumC6735q50) next)) {
                            arrayList.add(next);
                        }
                    }
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye events main khud bata deti hoon: ", SK.R(b2, ", ", null, null, C4718i10.j0, 30), arrayList.isEmpty() ? "." : AbstractC1815Rl1.g(". Band hain: ", SK.R(arrayList, ", ", null, null, C4718i10.k0, 30), ".")), true);
                }
                if (!TX2.b(str, "set_event_trigger")) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                }
                String k = AbstractC8195vw.k("event", jSONObject);
                boolean optBoolean = jSONObject.optBoolean("on", true);
                r4 = jSONObject.has("level") ? jSONObject.optInt("level", -1) : -1;
                if (k.length() == 0) {
                    return AbstractC8195vw.s("success", "message", "Kaunsa event? User ke shabd me batao — jaise 'charging' ya 'battery'.", false);
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.c;
                if (r4 > 0 && optBoolean) {
                    EnumC6735q50.S.getClass();
                    List<EnumC6735q50> n = C7363sb1.n(k);
                    if (!n.isEmpty()) {
                        for (EnumC6735q50 enumC6735q50 : n) {
                            EnumC6735q50 enumC6735q502 = EnumC6735q50.W;
                            if (enumC6735q50 == enumC6735q502 || enumC6735q50 == EnumC6735q50.X) {
                                i50.a.edit().putInt("_battery_low_pct", BU2.l(r4, 11, 95)).apply();
                                if (i50.c()) {
                                    z = true;
                                } else {
                                    z = true;
                                    i50.d(true);
                                }
                                i50.a.edit().putBoolean(enumC6735q502.N, z).apply();
                                interfaceC0439Ef0.a();
                                int a2 = i50.a();
                                return AbstractC8195vw.s("success", "message", AbstractC8195vw.i("Theek hai — battery ", a2, "% tak girte hi bata dungi", a2 != r4 ? AbstractC6454oy.e(r4, a2, " (", "% ho nahi sakta, ", "% rakha)") : "", ". User ko chhota sa confirm bol do."), true);
                            }
                        }
                    }
                }
                EnumC6735q50.S.getClass();
                List n2 = C7363sb1.n(k);
                if (n2.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k, "' jaisa koi event trigger nahi hai — ye main abhi khud se bata NAHI sakti. User ko seedha sach bolo, jhootha promise mat karo. list_event_triggers se dekh sakte ho kya-kya bata sakti hoon."), false);
                }
                if (n2.size() == EnumC6735q50.n0.d()) {
                    i50.d(optBoolean);
                } else if (optBoolean && !i50.c()) {
                    i50.d(true);
                }
                SharedPreferences.Editor edit = i50.a.edit();
                Iterator it2 = n2.iterator();
                while (it2.hasNext()) {
                    edit.putBoolean(((EnumC6735q50) it2.next()).N, optBoolean);
                }
                edit.apply();
                interfaceC0439Ef0.a();
                String R = SK.R(n2, ", ", null, null, C4718i10.l0, 30);
                return AbstractC8195vw.s("success", "message", optBoolean ? AbstractC1815Rl1.g("Theek hai — ab main ye bataya karungi: ", R, ". User ko chhota sa confirm bol do.") : AbstractC1815Rl1.g("Ho gaya — ab main ye nahi bataungi: ", R, ". User ko chhota sa confirm bol do."), true);
            case 2:
                if (TX2.b(str, "share_text")) {
                    String string2 = jSONObject.getString("text");
                    String optString = jSONObject.optString("app");
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", string2);
                    intent.addFlags(268435456);
                    return d(intent, optString, "text");
                }
                if (((C4493h71) this.d).d()) {
                    return KX2.h(AbstractC7349sY.b, new C1666Qa0(str, this, jSONObject, null), cs);
                }
                JSONObject s = AbstractC8195vw.s("success", "message", "Gallery/files ki permission OFF hai — Settings > Permissions me 'Gallery & files' allow kar do, phir main dhoondh paungi 🥺.", false);
                if (AbstractC2396Xa2.p("needs_permission")) {
                    return s;
                }
                s.put("_reason", "needs_permission");
                return s;
            case 3:
                String lowerCase = AbstractC8195vw.k("action", jSONObject).toLowerCase(Locale.ROOT);
                int hashCode = lowerCase.hashCode();
                Context context = (Context) this.c;
                C3700dy0 c3700dy0 = (C3700dy0) this.d;
                switch (hashCode) {
                    case -1934575986:
                        break;
                    case -1273775369:
                        break;
                    case -1254943907:
                        break;
                    case -840447568:
                        if (lowerCase.equals("unlike")) {
                            return c3700dy0.j(false, cs);
                        }
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "action batao: open, next, previous, like, unlike, comment, auto_scroll_on, auto_scroll_off, skip_ads_on ya skip_ads_off.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s2;
                        }
                        s2.put("_reason", "needs_input");
                        return s2;
                    case -646315409:
                        break;
                    case -188941939:
                        break;
                    case 3005871:
                        break;
                    case 3015911:
                        break;
                    case 3321751:
                        if (lowerCase.equals("like")) {
                            return c3700dy0.j(true, cs);
                        }
                        JSONObject s22 = AbstractC8195vw.s("success", "message", "action batao: open, next, previous, like, unlike, comment, auto_scroll_on, auto_scroll_off, skip_ads_on ya skip_ads_off.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                        }
                        break;
                    case 3377907:
                        if (lowerCase.equals("next")) {
                            EnumC4529hG1 enumC4529hG1 = EnumC4529hG1.N;
                            c3700dy0.getClass();
                            return c3700dy0.z(C3700dy0.y(enumC4529hG1), cs);
                        }
                        JSONObject s222 = AbstractC8195vw.s("success", "message", "action batao: open, next, previous, like, unlike, comment, auto_scroll_on, auto_scroll_off, skip_ads_on ya skip_ads_off.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                        }
                        break;
                    case 3417674:
                        if (lowerCase.equals("open")) {
                            return c3700dy0.n(cs);
                        }
                        JSONObject s2222 = AbstractC8195vw.s("success", "message", "action batao: open, next, previous, like, unlike, comment, auto_scroll_on, auto_scroll_off, skip_ads_on ya skip_ads_off.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                        }
                        break;
                    case 3449395:
                        break;
                    case 157686432:
                        if (lowerCase.equals("skip_ads_off")) {
                            PG1.a.g(context, false);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("success", true);
                            jSONObject2.put("message", "Ad skip OFF — ab ad wali reels bhi chalengi, jab tak dobara chalu na karo.");
                            return jSONObject2;
                        }
                        JSONObject s22222 = AbstractC8195vw.s("success", "message", "action batao: open, next, previous, like, unlike, comment, auto_scroll_on, auto_scroll_off, skip_ads_on ya skip_ads_off.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                        }
                        break;
                    case 517768508:
                        break;
                    case 950398559:
                        if (lowerCase.equals("comment")) {
                            return c3700dy0.g(jSONObject.has("text") ? jSONObject.optString("text") : null, cs);
                        }
                        JSONObject s222222 = AbstractC8195vw.s("success", "message", "action batao: open, next, previous, like, unlike, comment, auto_scroll_on, auto_scroll_off, skip_ads_on ya skip_ads_off.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                        }
                        break;
                    case 1439058655:
                        break;
                    case 1656473089:
                        break;
                    case 2145760752:
                        break;
                    default:
                        JSONObject s2222222 = AbstractC8195vw.s("success", "message", "action batao: open, next, previous, like, unlike, comment, auto_scroll_on, auto_scroll_off, skip_ads_on ya skip_ads_off.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                        }
                        break;
                }
            case 4:
                return TX2.b(str, "translate_text") ? i(AbstractC8195vw.k("text", jSONObject), AbstractC1564Pa2.s0(jSONObject.optString("to_language")).toString(), cs) : TX2.b(str, "get_news") ? f(AbstractC1564Pa2.s0(jSONObject.optString("topic")).toString(), cs) : AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
            case 5:
                int hashCode2 = str.hashCode();
                if (hashCode2 != -222344224) {
                    if (hashCode2 != 1725013584) {
                        if (hashCode2 == 2060980408 && str.equals("complete_reminder")) {
                            String string3 = jSONObject.getString("text");
                            C3455cz1 c3455cz1 = (C3455cz1) this.d;
                            synchronized (c3455cz1.c) {
                                List f = c3455cz1.f();
                                Iterator it3 = f.iterator();
                                int i2 = 0;
                                while (true) {
                                    if (it3.hasNext()) {
                                        KI1 ki12 = (KI1) it3.next();
                                        if (ki12.d || !AbstractC1564Pa2.x(ki12.b, AbstractC1564Pa2.s0(string3).toString(), true)) {
                                            i2++;
                                        } else {
                                            r4 = i2;
                                        }
                                    }
                                }
                                if (r4 < 0) {
                                    a = null;
                                } else {
                                    a = KI1.a((KI1) f.get(r4), 0L, 0L, true, 23);
                                    f.set(r4, a);
                                    c3455cz1.j(f);
                                }
                            }
                            if (a != null && a.c > 0) {
                                Context context2 = (Context) this.c;
                                long j = a.a;
                                try {
                                    AlarmManager alarmManager = (AlarmManager) context2.getSystemService("alarm");
                                    Intent intent2 = new Intent(context2, (Class<?>) ReminderReceiver.class);
                                    intent2.putExtra("reminder_text", "");
                                    intent2.putExtra("reminder_id", j);
                                    intent2.putExtra("reminder_repeat_minutes", 0L);
                                    alarmManager.cancel(PendingIntent.getBroadcast(context2, (int) (j % Reader.READ_DONE), intent2, 201326592));
                                } catch (Throwable unused) {
                                }
                            }
                            return a != null ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Done mark kar diya: \"", a.b, "\" ✅"), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", string3, "\" jaisa koi pending reminder nahi mila."), false);
                        }
                    } else if (str.equals("add_reminder")) {
                        String string4 = jSONObject.getString("text");
                        int optInt = jSONObject.optInt("in_minutes", 0);
                        String optString2 = jSONObject.optString("repeat", "");
                        String obj2 = AbstractC1564Pa2.s0(optString2).toString();
                        Locale locale = Locale.ROOT;
                        String lowerCase2 = obj2.toLowerCase(locale);
                        switch (lowerCase2.hashCode()) {
                            case -1211426191:
                                break;
                            case -791707519:
                                break;
                            case 0:
                                break;
                            case 99228:
                                break;
                            case 113117:
                                break;
                            case 3208676:
                                break;
                            case 3387192:
                                break;
                            case 3415681:
                                break;
                            case 3645428:
                                break;
                            case 95346201:
                                break;
                            case 281966241:
                                break;
                            default:
                                Long l = AbstractC2292Wa2.l(AbstractC1564Pa2.s0(optString2).toString());
                                if (l != null) {
                                    if (l.longValue() <= 0) {
                                        l = null;
                                    }
                                    if (l != null) {
                                        longValue = l.longValue();
                                        break;
                                    }
                                }
                                longValue = 0;
                                break;
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        long j2 = optInt > 0 ? (optInt * 60000) + currentTimeMillis : longValue > 0 ? (60000 * longValue) + currentTimeMillis : 0L;
                        if (j2 == 0) {
                            List list = LI1.a;
                            String c = C8266wD0.c(3, 0L);
                            String obj3 = c != null ? AbstractC1564Pa2.s0(c.toLowerCase(locale)).toString() : null;
                            if (obj3 == null) {
                                obj3 = "";
                            }
                            String str2 = obj3;
                            if (str2.length() != 0) {
                                List list2 = LI1.a;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator it4 = list2.iterator();
                                    while (it4.hasNext()) {
                                        if (AbstractC1564Pa2.x(str2, (String) it4.next(), false)) {
                                            return AbstractC8195vw.s("success", "message", "Reminder abhi set NAHI hua — time nahi mila. Boss se poochho kab yaad dilana hai (jaise '10 minute baad' ya 'shaam 6 baje'), phir in_minutes ke saath dobara add_reminder bulao.", false);
                                        }
                                    }
                                }
                                List list3 = LI1.b;
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    Iterator it5 = list3.iterator();
                                    while (it5.hasNext()) {
                                        if (AbstractC1564Pa2.x(str2, (String) it5.next(), false)) {
                                            return AbstractC8195vw.s("success", "message", "Reminder abhi set NAHI hua — time nahi mila. Boss se poochho kab yaad dilana hai (jaise '10 minute baad' ya 'shaam 6 baje'), phir in_minutes ke saath dobara add_reminder bulao.", false);
                                        }
                                    }
                                }
                            }
                        }
                        C3455cz1 c3455cz12 = (C3455cz1) this.d;
                        synchronized (c3455cz12.c) {
                            try {
                                List f2 = c3455cz12.f();
                                long currentTimeMillis2 = System.currentTimeMillis();
                                HashSet hashSet = new HashSet();
                                Iterator it6 = f2.iterator();
                                while (it6.hasNext()) {
                                    hashSet.add(Long.valueOf(((KI1) it6.next()).a));
                                }
                                long j3 = currentTimeMillis2;
                                while (hashSet.contains(Long.valueOf(j3))) {
                                    j3++;
                                }
                                ki1 = new KI1(j3, j2, longValue, AbstractC1564Pa2.s0(string4).toString(), false);
                                f2.add(ki1);
                                while (f2.size() > 300) {
                                    f2.remove(0);
                                }
                                c3455cz12.j(f2);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (j2 <= 0) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Note save kar liya: \"", string4, "\" 📝"), true);
                        }
                        AX2.d((Context) this.c, ki1, j2);
                        return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("Yaad rakhungi: \"", string4, "\" — ", AbstractC3830eU.i(j2, new SimpleDateFormat(j2 - currentTimeMillis > 72000000 ? "dd MMM, hh:mm a" : "hh:mm a", Locale.getDefault())), " pe yaad dila dungi"), longValue == 0 ? "" : longValue == 60 ? " (har ghante)" : longValue == 1440 ? " (roz)" : longValue == 10080 ? " (har hafte)" : AbstractC1815Rl1.f(longValue, " (har ", " min)"), " ⏰"), true);
                    }
                } else if (str.equals("list_reminders")) {
                    List h = ((C3455cz1) this.d).h();
                    return h.isEmpty() ? AbstractC8195vw.s("success", "message", "Koi pending reminder nahi hai 💕", true) : AbstractC8195vw.s("success", "message", "Pending reminders:\n".concat(SK.R(h, "\n", null, null, new C7147rk(new SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()), 4), 30)), true);
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
            default:
                switch (str.hashCode()) {
                    case -1000560774:
                        if (str.equals("add_favorite")) {
                            String k2 = AbstractC8195vw.k("name", jSONObject);
                            String k3 = AbstractC8195vw.k("number", jSONObject);
                            if (AbstractC2396Xa2.p(k2)) {
                                return AbstractC8195vw.s("success", "message", "Kis ka naam favorite me daalun? Naam batao.", false);
                            }
                            if (!(!AbstractC2396Xa2.p(k3))) {
                                AbstractC4320gR u = L03.u((Context) this.c, k2);
                                if (!(u instanceof C3568dR)) {
                                    if (u instanceof C3317cR) {
                                        return AbstractC8195vw.s("success", "message", AT0.i("'", k2, "' naam ke ek se zyada contact hain — kaunsa? ", SK.R(((C3317cR) u).a, "; ", null, null, RU1.k0, 30), ". Poora naam ya number batao."), false);
                                    }
                                    if (u.equals(C4069fR.a)) {
                                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Contacts me '", k2, "' naam ka koi number nahi mila. Number bol do, ya contact ka poora naam batao."), false);
                                    }
                                    if (u.equals(C3818eR.a)) {
                                        return AbstractC8195vw.s("success", "message", "Contacts padhne ki permission nahi hai — Settings → Permissions me Contacts allow kar do, fir naam se hi favorite add ho jayega.", false);
                                    }
                                    throw new RuntimeException();
                                }
                                k3 = ((C3568dR) u).a.b;
                            }
                            V90 h2 = C3354ca0.e.l((Context) this.c).h(k2, k3, jSONObject.optInt("priority", 5), jSONObject.optBoolean("is_sos", true), jSONObject.optBoolean("sms", true), jSONObject.optBoolean("whatsapp", true), jSONObject.optBoolean("call", true));
                            String str3 = h2.e ? "SOS/emergency contact" : "normal favorite";
                            StringBuilder sb = new StringBuilder("'");
                            sb.append(h2.b);
                            sb.append("' (");
                            AbstractC3637di0.o(sb, h2.c, ") save ho gaya — ", str3, ", priority ");
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(sb, h2.d, "."), true);
                        }
                        break;
                    case -75646541:
                        if (str.equals("set_country_code")) {
                            return g(jSONObject.optString("country"), cs);
                        }
                        break;
                    case 275963060:
                        if (str.equals("sos_alert")) {
                            return h(jSONObject.optBoolean("silent", false), cs);
                        }
                        break;
                    case 1184196598:
                        if (str.equals("list_favorites")) {
                            List a3 = C3354ca0.e.l((Context) this.c).a();
                            if (a3.isEmpty()) {
                                return AbstractC8195vw.s("success", "message", "Abhi koi favorite/SOS contact save nahi hai.", true);
                            }
                            List l0 = SK.l0(a3, 30);
                            String R2 = SK.R(l0, "\n", null, null, RU1.l0, 30);
                            int size2 = a3.size() - l0.size();
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Favorites:\n", R2, size2 > 0 ? AbstractC6454oy.e(size2, a3.size(), "\n…aur ", " aur (total ", ").") : ""), true);
                        }
                        break;
                    case 1248941815:
                        if (str.equals("remove_favorite")) {
                            String optString3 = jSONObject.optString("name");
                            if (AbstractC2396Xa2.p(optString3)) {
                                return AbstractC8195vw.s("success", "message", "Kis favorite ko hataun? Naam batao.", false);
                            }
                            C3354ca0 l2 = C3354ca0.e.l((Context) this.c);
                            synchronized (l2.b) {
                                try {
                                    List c2 = l2.c();
                                    int size3 = c2.size();
                                    C1727Qp1 c1727Qp1 = (C1727Qp1) SK.M(AbstractC8824yR2.k(optString3, SK.q0(c2), 0.55f, C5501l90.W));
                                    V90 v90 = c1727Qp1 != null ? (V90) c1727Qp1.N : null;
                                    if (v90 != null) {
                                        YK.y(c2, new I(v90, 25));
                                    } else {
                                        YK.y(c2, new C80(i, l2, optString3));
                                    }
                                    l2.f(c2);
                                    size = size3 - c2.size();
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            return size > 0 ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString3, "' ko favorites se hata diya."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString3, "' naam ka koi favorite nahi mila."), false);
                        }
                        break;
                    case 1888964178:
                        if (str.equals("cancel_sos")) {
                            return AbstractC8195vw.s("success", "message", ((X62) this.d).e() ? "SOS cancel kar diya — sab rok diya. 😮\u200d💨" : "Abhi koi SOS chalu nahi tha.", true);
                        }
                        break;
                }
                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0029, code lost:
    
        if (r0.equals("gmail") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
    
        r0 = "com.google.android.gm";
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0032, code lost:
    
        if (r0.equals("email") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject d(Intent intent, String str, String str2) {
        String str3;
        String obj = AbstractC1564Pa2.s0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj.toLowerCase(locale);
        switch (lowerCase.hashCode()) {
            case -1360467711:
                if (lowerCase.equals("telegram")) {
                    str3 = "org.telegram.messenger";
                    break;
                }
                str3 = null;
                break;
            case 28903346:
                if (lowerCase.equals("instagram")) {
                    str3 = "com.instagram.android";
                    break;
                }
                str3 = null;
                break;
            case 96619420:
                break;
            case 98466462:
                break;
            case 1934780818:
                if (lowerCase.equals("whatsapp")) {
                    str3 = "com.whatsapp";
                    break;
                }
                str3 = null;
                break;
            default:
                str3 = null;
                break;
        }
        Context context = (Context) this.c;
        if (str3 != null) {
            try {
                intent.setPackage(str3);
                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    context.startActivity(intent);
                    String str4 = str2 + " " + str.toLowerCase(locale) + " pe share kar diya — bhej do.";
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("message", str4);
                    return jSONObject;
                }
                intent.setPackage(null);
            } catch (Exception e2) {
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Share nahi ho paya: ", e2.getMessage()), false);
            }
        }
        context.startActivity(Intent.createChooser(intent, "Share via").addFlags(268435456));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("success", true);
        jSONObject2.put("message", str2 + " share ke liye khol diya — app choose kar lo.");
        return jSONObject2;
    }

    public AbstractC3066bQ2 e(String str, String str2) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        boolean c = V61.c(obj);
        C4493h71 c4493h71 = (C4493h71) this.d;
        if (c) {
            if (V61.b(obj)) {
                JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye file Termux ke private folder me hai (", obj, ") — wahan tak main nahi pahunch sakti. Pehle termux_run se use phone ki storage me copy karo (jaise: cp <file> /sdcard/Maya/), phir naye path ke saath dobara call karo."), false);
                if (!AbstractC2396Xa2.p("blocked_by_os")) {
                    s.put("_reason", "blocked_by_os");
                }
                return new C1562Pa0(s);
            }
            C4242g71 e2 = c4493h71.e(obj);
            if (e2 != null) {
                return new C1458Oa0(e2);
            }
            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Is path pe koi file nahi mili: ", obj, ". Path ek baar check karo, ya file ka naam do."), false);
            if (!AbstractC2396Xa2.p("not_found")) {
                s2.put("_reason", "not_found");
            }
            return new C1562Pa0(s2);
        }
        List list = C4493h71.b;
        C4242g71 c2 = c4493h71.c(obj, AbstractC1417Nq.i(str2));
        if (c2 != null) {
            return new C1458Oa0(c2);
        }
        if (AbstractC2396Xa2.p(obj)) {
            obj = "recent";
        }
        JSONObject s3 = AbstractC8195vw.s("success", "message", "'" + ((Object) obj) + "' naam ka kuch nahi mila.", false);
        if (!AbstractC2396Xa2.p("not_found")) {
            s3.put("_reason", "not_found");
        }
        return new C1562Pa0(s3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(String str, CS cs) {
        C7516tD0 c7516tD0;
        int i;
        List list;
        if (cs instanceof C7516tD0) {
            c7516tD0 = (C7516tD0) cs;
            int i2 = c7516tD0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7516tD0.T = i2 - Integer.MIN_VALUE;
                Object obj = c7516tD0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7516tD0.T;
                if (i != 0) {
                    LX2.c(obj);
                    String concat = AbstractC2396Xa2.p(str) ? "top news headlines today" : str.concat(" latest news");
                    c7516tD0.Q = str;
                    c7516tD0.T = 1;
                    obj = ((YQ1) this.d).a(concat, 6, c7516tD0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c7516tD0.Q;
                    LX2.c(obj);
                }
                list = (List) obj;
                if (list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Latest headlines", AbstractC2396Xa2.p(str) ? "" : AbstractC1815Rl1.g(" on '", str, "'"), " (summarise in your own words, don't read URLs aloud):\n", SK.R(list, "\n• ", "• ", null, C0619Fy0.h0, 28)), true);
                }
                return AbstractC8195vw.s("success", "message", "Abhi news nahi mil paayi — internet check karo.", false);
            }
        }
        c7516tD0 = new C7516tD0(this, cs);
        Object obj2 = c7516tD0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7516tD0.T;
        if (i != 0) {
        }
        list = (List) obj2;
        if (list.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(String str, CS cs) {
        C5495l72 c5495l72;
        int i;
        Object obj;
        String str2;
        String str3;
        if (cs instanceof C5495l72) {
            c5495l72 = (C5495l72) cs;
            int i2 = c5495l72.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5495l72.T = i2 - Integer.MIN_VALUE;
                Object obj2 = c5495l72.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5495l72.T;
                if (i != 0) {
                    LX2.c(obj2);
                    String obj3 = AbstractC1564Pa2.s0(str).toString();
                    if (AbstractC2396Xa2.p(obj3)) {
                        return AbstractC8195vw.s("success", "message", "Kaunsa country/code set karun?", false);
                    }
                    StringBuilder sb = new StringBuilder();
                    int length = obj3.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        char charAt = obj3.charAt(i3);
                        if (Character.isDigit(charAt)) {
                            sb.append(charAt);
                        }
                    }
                    String sb2 = sb.toString();
                    IW1.g.getClass();
                    Iterator it = IW1.S0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        DT dt = (DT) obj;
                        if ((sb2.length() > 0 && TX2.b(dt.a, sb2)) || AbstractC1564Pa2.x(dt.b, obj3, true)) {
                            break;
                        }
                    }
                    DT dt2 = (DT) obj;
                    if (dt2 == null || (str3 = dt2.a) == null) {
                        if (sb2.length() == 0) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", obj3, "' pehchaan nahi paayi. Country ka naam (jaise Nepal, Bangladesh) ya code (977, 880) batao."), false);
                        }
                        str2 = sb2;
                    } else {
                        str2 = str3;
                    }
                    UU1 uu1 = IW1.g;
                    IW1 d = uu1.d((Context) this.c);
                    c5495l72.Q = str2;
                    c5495l72.T = 1;
                    if (DT2.c(UU1.a(uu1, d.a), new NV1(str2, null), c5495l72) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c5495l72.Q;
                    LX2.c(obj2);
                }
                IW1.g.getClass();
                return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Default country code ", UU1.c(str2), " set kar diya. Ab bina code wale number isi hisaab se WhatsApp/message pe jayenge."), true);
            }
        }
        c5495l72 = new C5495l72(this, cs);
        Object obj22 = c5495l72.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5495l72.T;
        if (i != 0) {
        }
        IW1.g.getClass();
        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Default country code ", UU1.c(str2), " set kar diya. Ab bina code wale number isi hisaab se WhatsApp/message pe jayenge."), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(boolean z, CS cs) {
        C5745m72 c5745m72;
        int i;
        boolean z2;
        C8841yW c8841yW;
        boolean z3;
        Object rk1;
        boolean z4;
        X62 x62;
        String str;
        N62 n62;
        if (cs instanceof C5745m72) {
            c5745m72 = (C5745m72) cs;
            int i2 = c5745m72.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5745m72.U = i2 - Integer.MIN_VALUE;
                Object obj = c5745m72.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5745m72.U;
                boolean z5 = true;
                if (i != 0) {
                    LX2.c(obj);
                    String c = C8266wD0.c(3, 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    List list = AbstractC5749m82.e;
                    if (AbstractC5245k72.a[AbstractC8195vw.C(AbstractC5749m82.i(c, list))] == 1) {
                        T72 t72 = e;
                        if (t72 == null || currentTimeMillis - t72.N > 60000 || TX2.b(c, (String) t72.O) || AbstractC5749m82.i(c, SK.d0(AbstractC5749m82.l, list)) != 1) {
                            e = new T72(currentTimeMillis, c == null ? "" : c);
                            if (c == null) {
                                c = "";
                            }
                            JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("SOS NAHI bheja. User ke words me emergency jaisa kuch nahi tha (suna: \"", AbstractC1564Pa2.p0(60, c), "\"). Agar sach me madad chahiye to user se ek baar poocho — 'SOS bhejun?' — aur uske 'haan' ke BAAD hi sos_alert dobara call karo. Agar user ne SOS ka naam hi nahi liya tha to is par kuch mat bolo, normal baat jaari rakho."), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        e = null;
                    } else {
                        e = null;
                    }
                    try {
                        IW1 d = IW1.g.d((Context) this.c);
                        c5745m72.Q = this;
                        z2 = z;
                        try {
                            c5745m72.R = z2;
                            c5745m72.U = 1;
                            obj = AbstractC7070rQ2.i(d.f, c5745m72);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c8841yW = this;
                            z3 = z2;
                        } catch (Throwable th) {
                            th = th;
                            c8841yW = this;
                            rk1 = new RK1(th);
                            z4 = z2;
                            if (rk1 instanceof RK1) {
                            }
                            String str2 = (String) rk1;
                            x62 = (X62) c8841yW.d;
                            synchronized (x62) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = z;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z3 = c5745m72.R;
                    c8841yW = c5745m72.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = z3;
                        rk1 = new RK1(th);
                        z4 = z2;
                        if (rk1 instanceof RK1) {
                        }
                        String str22 = (String) rk1;
                        x62 = (X62) c8841yW.d;
                        synchronized (x62) {
                        }
                    }
                }
                rk1 = ((V41) obj).h;
                z4 = z3;
                if (rk1 instanceof RK1) {
                    rk1 = "";
                }
                String str222 = (String) rk1;
                x62 = (X62) c8841yW.d;
                synchronized (x62) {
                    try {
                        List g = C3354ca0.e.l(x62.a).g();
                        if (g.isEmpty()) {
                            if (z4 || x62.j) {
                                z5 = false;
                            } else {
                                x62.j = true;
                                x62.e = KX2.d(x62.c, null, 0, new P62(x62, null), 3);
                            }
                            n62 = new N62((z5 ? "Siren aur torch chalu kar di, par " : "") + "koi emergency contact set nahi hai — kisi ko message ya call nahi ja sakta. ABHI user se poochho kis number/naam pe SOS bhejna hai, phir add_favorite (is_sos=true) se save karke sos_alert dobara chalao. Settings ka raasta mat batao." + (z5 ? " Siren rokni ho to 'cancel' → cancel_sos." : ""), "needs_input", false);
                        } else if (x62.j) {
                            n62 = new N62("SOS pehle se chal raha hai.");
                        } else {
                            x62.j = true;
                            x62.d = KX2.d(x62.c, null, 0, new O62(null, x62, str222, g, z4), 3);
                            String R = SK.R(SK.l0(g, 4), ", ", null, null, RU1.i0, 30);
                            if (g.size() > 4) {
                                str = " aur " + (g.size() - 4) + " aur";
                            } else {
                                str = "";
                            }
                            n62 = new N62("5 second me SOS ja raha hai (" + (R + str) + " ko). Rokna ho to 'cancel' bolo.");
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                boolean z6 = n62.a;
                String str3 = n62.b;
                String str4 = n62.c;
                JSONObject s2 = AbstractC8195vw.s("success", "message", str3, z6);
                if (str4 != null && !AbstractC2396Xa2.p(str4)) {
                    s2.put("_reason", str4);
                }
                return s2;
            }
        }
        c5745m72 = new C5745m72(this, cs);
        Object obj2 = c5745m72.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5745m72.U;
        boolean z52 = true;
        if (i != 0) {
        }
        rk1 = ((V41) obj2).h;
        z4 = z3;
        if (rk1 instanceof RK1) {
        }
        String str2222 = (String) rk1;
        x62 = (X62) c8841yW.d;
        synchronized (x62) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(String str, String str2, CS cs) {
        C7766uD0 c7766uD0;
        int i;
        if (cs instanceof C7766uD0) {
            c7766uD0 = (C7766uD0) cs;
            int i2 = c7766uD0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7766uD0.T = i2 - Integer.MIN_VALUE;
                Object obj = c7766uD0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7766uD0.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Translate kya karna hai? Text to do.", false);
                    }
                    if (AbstractC2396Xa2.p(str2)) {
                        return AbstractC8195vw.s("success", "message", "Kis language me translate karun?", false);
                    }
                    C9114zb2 c9114zb2 = (C9114zb2) this.c;
                    if (!c9114zb2.l()) {
                        return AbstractC8195vw.s("success", "message", "Translate ke liye sub-agent brain chahiye — Settings me Gemini key daal do.", false);
                    }
                    String k = AbstractC3830eU.k("Translate into ", str2, ":\n\n", str);
                    c7766uD0.Q = str2;
                    c7766uD0.T = 1;
                    obj = C9114zb2.q(c9114zb2, "You are a translator. Output ONLY the translation — no preamble, no explanation, no quotes, no transliteration unless asked. Preserve tone, formatting and line breaks. Keep proper nouns as they are.", k, c7766uD0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c7766uD0.Q;
                    LX2.c(obj);
                }
                String str3 = (String) obj;
                String obj2 = str3 == null ? AbstractC1564Pa2.s0(str3).toString() : null;
                return (obj2 != null || AbstractC2396Xa2.p(obj2)) ? AbstractC8195vw.s("success", "message", "Translate nahi ho paaya, dobara try karo.", false) : AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Translation (", str2, "): ", obj2), true);
            }
        }
        c7766uD0 = new C7766uD0(this, cs);
        Object obj3 = c7766uD0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7766uD0.T;
        if (i != 0) {
        }
        String str32 = (String) obj3;
        if (str32 == null) {
        }
        if (obj2 != null) {
        }
    }

    public C8841yW(String str, String str2) {
        this.a = 0;
        this.c = str;
        this.d = str2;
        this.b = Collections.singletonList("delegate_task");
    }

    public C8841yW(Context context, LW0 lw0) {
        this.a = 1;
        this.c = lw0;
        this.d = I50.b.x(context);
        this.b = TK.m("list_event_triggers", "set_event_trigger");
    }

    public C8841yW(Context context, int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.c = context;
                this.d = new C3700dy0(context);
                this.b = Collections.singletonList("instagram_reels");
                return;
            case 4:
            default:
                this.c = context;
                this.d = new C4493h71(context);
                this.b = TK.m("find_files", "open_file", "share_file", "share_text", "delete_file");
                return;
            case 5:
                this.c = context;
                this.d = C3455cz1.h.n(context);
                this.b = TK.m("add_reminder", "list_reminders", "complete_reminder");
                return;
        }
    }

    public C8841yW(Context context, X62 x62) {
        this.a = 6;
        this.c = context;
        this.d = x62;
        this.b = TK.m("sos_alert", "cancel_sos", "add_favorite", "remove_favorite", "list_favorites", "set_country_code");
    }
}
