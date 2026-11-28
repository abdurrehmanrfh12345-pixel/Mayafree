package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: c62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3236c62 implements InterfaceC6659pm2 {
    public final /* synthetic */ int a;
    public final Context b;
    public final C0021Ae2 c;
    public final List d;

    public C3236c62(Context context, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = context;
                this.c = new C0021Ae2(new C5776mF1(this, 17));
                this.d = Collections.singletonList("post_photo_to_social");
                return;
            default:
                this.b = context;
                this.c = new C0021Ae2(new C5776mF1(this, 16));
                this.d = TK.m("suggest_story_idea", "schedule_post", "list_scheduled_posts", "cancel_scheduled_post", "set_daily_story");
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001f, code lost:
    
        if (r0.get(1) == r2.get(1)) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        boolean z = calendar.get(6) == calendar2.get(6);
        return (z ? "aaj " : "kal ").concat(String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12))}, 2)));
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        switch (this.a) {
            case 0:
                return this.d;
            default:
                return this.d;
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        switch (this.a) {
            case 0:
                return TK.m(C0573Fm2.a("suggest_story_idea"), C0573Fm2.a("schedule_post"), C0573Fm2.a("list_scheduled_posts"), C0573Fm2.a("cancel_scheduled_post"), C0573Fm2.a("set_daily_story"));
            default:
                return Collections.singletonList(C0573Fm2.a("post_photo_to_social"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:235:0x03fd. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0204 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0054  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        String str2;
        String str3;
        C6241o62 c6241o62;
        int i;
        Object next;
        int i2;
        Object obj;
        int i3;
        C1746Qu0 c1746Qu0;
        C1746Qu0 c1746Qu02;
        Uri parse;
        String str4;
        Uri uri;
        C3236c62 c3236c62;
        List<AbstractC7990v62> list;
        String str5;
        C3236c62 c3236c622;
        List list2;
        String sb;
        PB2 pb2;
        JSONObject jSONObject2 = jSONObject;
        int i4 = 0;
        r5 = false;
        boolean z = false;
        int i5 = 0;
        switch (this.a) {
            case 0:
                int hashCode = str.hashCode();
                String str6 = "";
                Context context = this.b;
                String str7 = "success";
                String str8 = "message";
                switch (hashCode) {
                    case -243813344:
                        str2 = "success";
                        str3 = "message";
                        if (str.equals("list_scheduled_posts")) {
                            List b = e().b();
                            if (b.isEmpty()) {
                                return AbstractC8195vw.s(str2, str3, "Koi post schedule nahi hai.", true);
                            }
                            ArrayList arrayList = new ArrayList(UK.t(b, 10));
                            for (Object obj2 : b) {
                                int i6 = i4 + 1;
                                if (i4 < 0) {
                                    TK.s();
                                    throw null;
                                }
                                C3487d62 c3487d62 = (C3487d62) obj2;
                                arrayList.add(i6 + ". " + f(c3487d62.b) + " — " + c3487d62.c + " " + c3487d62.d);
                                i4 = i6;
                            }
                            return AbstractC8195vw.s(str2, str3, "Ye pending hain: ".concat(SK.R(arrayList, "; ", null, null, null, 62)), true);
                        }
                        return AbstractC8195vw.s(str2, str3, "Unknown tool: ".concat(str), false);
                    case 1677706568:
                        if (str.equals("schedule_post")) {
                            Long e = C4239g62.e(0L, 6, AbstractC1564Pa2.s0(jSONObject2.optString("when")).toString());
                            if (e == null) {
                                return AbstractC8195vw.s("success", "message", "Time samajh nahi aaya — jaise 'kal subah 9 baje' bolo.", false);
                            }
                            long longValue = e.longValue();
                            String k = AbstractC8195vw.k("prompt", jSONObject2);
                            if (AbstractC2396Xa2.p(k)) {
                                C1746Qu0 a = C1850Ru0.a.a();
                                String str9 = a != null ? a.a : null;
                                if (str9 != null) {
                                    str6 = str9;
                                }
                            }
                            if (AbstractC2396Xa2.p(k) && AbstractC2396Xa2.p(str6)) {
                                return AbstractC8195vw.s("success", "message", "Kaunsi photo? Ya to abhi ek banwa lo, ya bata do kaisi banani hai.", false);
                            }
                            C3180bt0 c3180bt0 = EnumC7197rw1.P;
                            String optString = jSONObject2.optString("platform");
                            c3180bt0.getClass();
                            List s = C3180bt0.s(optString);
                            String lowerCase = jSONObject2.optString("destination").toLowerCase(Locale.ROOT);
                            int i7 = (AbstractC1564Pa2.x(lowerCase, "story", false) || AbstractC1564Pa2.x(lowerCase, "stories", false) || AbstractC1564Pa2.x(lowerCase, "status", false)) ? 1 : 2;
                            long currentTimeMillis = System.currentTimeMillis();
                            Iterator it = s.iterator();
                            while (it.hasNext()) {
                                Object next2 = it.next();
                                int i8 = i5 + 1;
                                if (i5 < 0) {
                                    TK.s();
                                    throw null;
                                }
                                C3737e62 e2 = e();
                                e2.d(SK.e0(new C3487d62(currentTimeMillis + i5, longValue, ((EnumC7197rw1) next2).name().toLowerCase(Locale.ROOT), AbstractC3830eU.f(i7), str6, k, AbstractC8195vw.k("caption", jSONObject2)), e2.b()));
                                it = it;
                                i5 = i8;
                                str7 = str7;
                                str8 = str8;
                            }
                            AbstractC6966r03.a(context);
                            StringBuilder o = AbstractC8195vw.o("Set kar diya — ", f(longValue), " pe ", SK.R(s, " aur ", null, null, RU1.g0, 30), " ");
                            o.append(AbstractC3830eU.f(i7));
                            o.append(" ke liye taiyaar kar dungi aur tumhe bata dungi. Post tum ek line bol ke karwa dena, kyunki us waqt phone lock hoga.");
                            return AbstractC8195vw.s(str7, str8, o.toString(), true);
                        }
                        str2 = "success";
                        str3 = "message";
                        return AbstractC8195vw.s(str2, str3, "Unknown tool: ".concat(str), false);
                    case 1810635676:
                        if (str.equals("suggest_story_idea")) {
                            return g(jSONObject2, cs);
                        }
                        str2 = "success";
                        str3 = "message";
                        return AbstractC8195vw.s(str2, str3, "Unknown tool: ".concat(str), false);
                    case 1846549234:
                        if (str.equals("set_daily_story")) {
                            boolean optBoolean = jSONObject2.optBoolean("enabled", true);
                            e().a.edit().putBoolean("daily_on", optBoolean).apply();
                            String obj3 = AbstractC1564Pa2.s0(jSONObject2.optString("time")).toString();
                            if (!AbstractC2396Xa2.p(obj3)) {
                                StringBuilder sb2 = new StringBuilder();
                                int length = obj3.length();
                                for (int i9 = 0; i9 < length; i9++) {
                                    char charAt = obj3.charAt(i9);
                                    if (Character.isDigit(charAt) || charAt == ':') {
                                        sb2.append(charAt);
                                    }
                                }
                                C3988f62 g = AbstractC6717q03.g(sb2.toString());
                                if (g != null) {
                                    e().a.edit().putInt("daily_hour", g.a).putInt("daily_min", g.b).apply();
                                }
                            }
                            if (jSONObject2.has("auto_post")) {
                                if (!jSONObject2.optBoolean("auto_post")) {
                                    AbstractC4244g8.p(e().a, "daily_auto", false);
                                    str6 = " Ab main khud post nahi karungi, sirf bata dungi.";
                                } else if (!e().a.getBoolean("daily_auto", false)) {
                                    str6 = " Khud post karne wala option Settings → Social media me on karna padega — bolke nahi ho sakta.";
                                }
                            }
                            AbstractC6966r03.a(context);
                            if (optBoolean) {
                                return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(e().a.getBoolean("daily_auto", false) ? AbstractC1815Rl1.g("Roz ", e().a().a(), " pe naya quote poster bana ke khud daal dungi.") : AbstractC1815Rl1.g("Roz ", e().a().a(), " pe naya quote poster bana ke rakh dungi aur bata dungi — tum bas 'daal do' bol dena."), str6), true);
                            }
                            return AbstractC8195vw.s("success", "message", "Daily story band kar di.".concat(str6), true);
                        }
                        str2 = "success";
                        str3 = "message";
                        return AbstractC8195vw.s(str2, str3, "Unknown tool: ".concat(str), false);
                    case 2141598039:
                        if (str.equals("cancel_scheduled_post")) {
                            String lowerCase2 = AbstractC8195vw.k("which", jSONObject2).toLowerCase(Locale.ROOT);
                            List b2 = e().b();
                            if (b2.isEmpty()) {
                                return AbstractC8195vw.s("success", "message", "Kuch schedule kiya hi nahi hai.", true);
                            }
                            if (lowerCase2.equals("all") || lowerCase2.equals("sab")) {
                                e().d(H30.N);
                                AbstractC6966r03.a(context);
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("success", true);
                                jSONObject3.put("message", "Saare scheduled posts hata diye.");
                                return jSONObject3;
                            }
                            Integer k2 = AbstractC2292Wa2.k(10, lowerCase2);
                            C3487d62 c3487d622 = (C3487d62) SK.N(k2 != null ? k2.intValue() - 1 : 0, b2);
                            if (c3487d622 == null) {
                                return AbstractC8195vw.s("success", "message", "Us number ka koi post nahi hai — list dekh lo.", false);
                            }
                            e().c(c3487d622.a);
                            AbstractC6966r03.a(context);
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(f(c3487d622.b), " wala post cancel kar diya."), true);
                        }
                        str2 = "success";
                        str3 = "message";
                        return AbstractC8195vw.s(str2, str3, "Unknown tool: ".concat(str), false);
                    default:
                        str2 = "success";
                        str3 = "message";
                        return AbstractC8195vw.s(str2, str3, "Unknown tool: ".concat(str), false);
                }
            default:
                if (cs instanceof C6241o62) {
                    c6241o62 = (C6241o62) cs;
                    int i10 = c6241o62.V;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c6241o62.V = i10 - Integer.MIN_VALUE;
                        Object obj4 = c6241o62.T;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i = c6241o62.V;
                        if (i != 0) {
                            LX2.c(obj4);
                            if (!TX2.b(str, "post_photo_to_social")) {
                                return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                            }
                            C3180bt0 c3180bt02 = EnumC7197rw1.P;
                            String optString2 = jSONObject2.optString("platform");
                            c3180bt02.getClass();
                            List<EnumC7197rw1> s2 = C3180bt0.s(optString2);
                            String optString3 = jSONObject2.optString("destination");
                            Locale locale = Locale.ROOT;
                            String lowerCase3 = optString3.toLowerCase(locale);
                            int i11 = (AbstractC1564Pa2.x(lowerCase3, "story", false) || AbstractC1564Pa2.x(lowerCase3, "stories", false) || AbstractC1564Pa2.x(lowerCase3, "status", false)) ? 1 : 2;
                            String k3 = AbstractC8195vw.k("caption", jSONObject2);
                            String k4 = AbstractC8195vw.k("image", jSONObject2);
                            if (AbstractC2396Xa2.u(k4, "content://", false)) {
                                parse = Uri.parse(k4);
                            } else if (AbstractC2396Xa2.u(k4, "/", false)) {
                                parse = d(k4);
                            } else {
                                if (AbstractC2396Xa2.p(k4)) {
                                    c1746Qu02 = C1850Ru0.a.a();
                                } else {
                                    synchronized (C1850Ru0.a) {
                                        try {
                                            if (C1850Ru0.b.isEmpty()) {
                                                c1746Qu02 = null;
                                            } else {
                                                List h = new C6534pH1("\\W+").h(0, k4.toLowerCase(locale));
                                                ArrayList arrayList2 = new ArrayList();
                                                for (Object obj5 : h) {
                                                    if (((String) obj5).length() > 2) {
                                                        arrayList2.add(obj5);
                                                    }
                                                }
                                                if (arrayList2.isEmpty()) {
                                                    c1746Qu0 = (C1746Qu0) C1850Ru0.b.first();
                                                } else {
                                                    Iterator it2 = C1850Ru0.b.iterator();
                                                    if (it2.hasNext()) {
                                                        next = it2.next();
                                                        if (it2.hasNext()) {
                                                            String lowerCase4 = ((C1746Qu0) next).b.toLowerCase(Locale.ROOT);
                                                            if (arrayList2.isEmpty()) {
                                                                i2 = 0;
                                                            } else {
                                                                Iterator it3 = arrayList2.iterator();
                                                                i2 = 0;
                                                                while (it3.hasNext()) {
                                                                    if (AbstractC1564Pa2.x(lowerCase4, (String) it3.next(), false) && (i2 = i2 + 1) < 0) {
                                                                        TK.r();
                                                                        throw null;
                                                                    }
                                                                }
                                                            }
                                                            int i12 = i2;
                                                            do {
                                                                Object next3 = it2.next();
                                                                String lowerCase5 = ((C1746Qu0) next3).b.toLowerCase(Locale.ROOT);
                                                                if (arrayList2.isEmpty()) {
                                                                    obj = next3;
                                                                    i3 = 0;
                                                                } else {
                                                                    Iterator it4 = arrayList2.iterator();
                                                                    int i13 = 0;
                                                                    while (it4.hasNext()) {
                                                                        Object obj6 = next3;
                                                                        if (AbstractC1564Pa2.x(lowerCase5, (String) it4.next(), false) && (i13 = i13 + 1) < 0) {
                                                                            TK.r();
                                                                            throw null;
                                                                        }
                                                                        next3 = obj6;
                                                                    }
                                                                    obj = next3;
                                                                    i3 = i13;
                                                                }
                                                                if (i12 < i3) {
                                                                    next = obj;
                                                                    i12 = i3;
                                                                }
                                                            } while (it2.hasNext());
                                                        }
                                                    } else {
                                                        next = null;
                                                    }
                                                    c1746Qu0 = (C1746Qu0) next;
                                                    if (c1746Qu0 != null) {
                                                        if (!arrayList2.isEmpty()) {
                                                            Iterator it5 = arrayList2.iterator();
                                                            while (it5.hasNext()) {
                                                                if (AbstractC1564Pa2.x(c1746Qu0.b.toLowerCase(Locale.ROOT), (String) it5.next(), false)) {
                                                                    if (c1746Qu0 != null) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        c1746Qu0 = null;
                                                        if (c1746Qu0 != null) {
                                                        }
                                                    }
                                                    c1746Qu0 = (C1746Qu0) C1850Ru0.b.first();
                                                }
                                                c1746Qu02 = c1746Qu0;
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                parse = (c1746Qu02 == null || (str4 = c1746Qu02.a) == null) ? null : AbstractC2396Xa2.u(str4, "content://", false) ? Uri.parse(str4) : d(str4);
                            }
                            if (parse == null) {
                                return AbstractC8195vw.s("success", "message", "Kaunsi photo? Abhi maine koi banayi nahi hai — pehle banwa lo, ya gallery wali ka naam batao.", false);
                            }
                            ArrayList arrayList3 = new ArrayList(UK.t(s2, 10));
                            for (EnumC7197rw1 enumC7197rw1 : s2) {
                                List list3 = C5491l62.j;
                                arrayList3.add(CP0.j(enumC7197rw1, i11));
                            }
                            E62 e62 = (E62) this.c.getValue();
                            c6241o62.Q = this;
                            c6241o62.R = jSONObject2;
                            c6241o62.S = parse;
                            c6241o62.V = 1;
                            obj4 = e62.f(parse, arrayList3, k3, c6241o62);
                            if (obj4 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            uri = parse;
                            c3236c62 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                list2 = (List) c6241o62.R;
                                c3236c622 = c6241o62.Q;
                                LX2.c(obj4);
                                pb2 = (PB2) obj4;
                                if (!(pb2 instanceof OB2)) {
                                    str5 = "WhatsApp status: laga diya.";
                                } else {
                                    if (!(pb2 instanceof NB2)) {
                                        throw new RuntimeException();
                                    }
                                    str5 = AbstractC5894mj.s("WhatsApp status: ", ((NB2) pb2).a);
                                }
                                list = list2;
                                c3236c62 = c3236c622;
                                ArrayList arrayList4 = new ArrayList(UK.t(list, 10));
                                for (AbstractC7990v62 abstractC7990v62 : list) {
                                    c3236c62.getClass();
                                    if (abstractC7990v62 instanceof C7490t62) {
                                        sb = ((C7490t62) abstractC7990v62).b ? AbstractC5894mj.j(abstractC7990v62.a.a(), " pe daal diya — screen dekh ke confirm kar liya.") : AbstractC5894mj.j(abstractC7990v62.a.a(), " pe daal diya lag raha hai, par screen dekh ke pakka nahi kar payi — ek baar app me dekh lena.");
                                    } else if (abstractC7990v62 instanceof C7240s62) {
                                        sb = AbstractC6454oy.g(AbstractC1815Rl1.i(abstractC7990v62.a.a(), ": "), ((C7240s62) abstractC7990v62).b, " (maine post NAHI kiya).");
                                    } else if (abstractC7990v62 instanceof C6491p62) {
                                        sb = AbstractC5894mj.j(abstractC7990v62.a.a.O, " phone me hai hi nahi.");
                                    } else if (abstractC7990v62 instanceof C6990r62) {
                                        sb = AbstractC5894mj.j(abstractC7990v62.a.a(), ": app khuli hi nahi — net slow ho sakta hai, dobara bolo.");
                                    } else if (abstractC7990v62 instanceof C7740u62) {
                                        sb = AbstractC5894mj.j(abstractC7990v62.a.a(), ": share daba to diya par confirm nahi hua. App me khud dekh lo — main dobara nahi dabaungi, warna do baar post ho jayega.");
                                    } else {
                                        if (!(abstractC7990v62 instanceof C6741q62)) {
                                            throw new RuntimeException();
                                        }
                                        StringBuilder i14 = AbstractC1815Rl1.i(abstractC7990v62.a.a(), ": ");
                                        i14.append(((C6741q62) abstractC7990v62).b);
                                        sb = i14.toString();
                                    }
                                    arrayList4.add(sb);
                                }
                                ArrayList d0 = SK.d0(TK.n(str5), arrayList4);
                                if (!list.isEmpty()) {
                                    for (AbstractC7990v62 abstractC7990v622 : list) {
                                        abstractC7990v622.getClass();
                                        if (abstractC7990v622 instanceof C7490t62) {
                                            z = true;
                                            return AbstractC8195vw.s("success", "message", SK.R(d0, " ", null, null, null, 62), z);
                                        }
                                    }
                                }
                                if (str5 != null || !AbstractC2396Xa2.m(str5, "laga diya.", false)) {
                                    if (!list.isEmpty()) {
                                        Iterator it6 = list.iterator();
                                        while (it6.hasNext()) {
                                            if (((AbstractC7990v62) it6.next()) instanceof C7240s62) {
                                            }
                                        }
                                    }
                                    return AbstractC8195vw.s("success", "message", SK.R(d0, " ", null, null, null, 62), z);
                                }
                                z = true;
                                return AbstractC8195vw.s("success", "message", SK.R(d0, " ", null, null, null, 62), z);
                            }
                            uri = c6241o62.S;
                            jSONObject2 = (JSONObject) c6241o62.R;
                            c3236c62 = c6241o62.Q;
                            LX2.c(obj4);
                        }
                        list = (List) obj4;
                        Set set = AbstractC0005Aa2.a;
                        if (AbstractC0005Aa2.a(jSONObject2.optString("platform")).contains(EnumC8860ya2.P)) {
                            str5 = null;
                            ArrayList arrayList42 = new ArrayList(UK.t(list, 10));
                            while (r2.hasNext()) {
                            }
                            ArrayList d02 = SK.d0(TK.n(str5), arrayList42);
                            if (!list.isEmpty()) {
                            }
                            if (str5 != null) {
                            }
                            if (!list.isEmpty()) {
                            }
                            return AbstractC8195vw.s("success", "message", SK.R(d02, " ", null, null, null, 62), z);
                        }
                        C9014zC2 c9014zC2 = new C9014zC2(c3236c62.b);
                        c6241o62.Q = c3236c62;
                        c6241o62.R = list;
                        c6241o62.S = null;
                        c6241o62.V = 2;
                        Object F = c9014zC2.F(uri, "image/jpeg", c6241o62);
                        if (F == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c3236c622 = c3236c62;
                        obj4 = F;
                        list2 = list;
                        pb2 = (PB2) obj4;
                        if (!(pb2 instanceof OB2)) {
                        }
                        list = list2;
                        c3236c62 = c3236c622;
                        ArrayList arrayList422 = new ArrayList(UK.t(list, 10));
                        while (r2.hasNext()) {
                        }
                        ArrayList d022 = SK.d0(TK.n(str5), arrayList422);
                        if (!list.isEmpty()) {
                        }
                        if (str5 != null) {
                        }
                        if (!list.isEmpty()) {
                        }
                        return AbstractC8195vw.s("success", "message", SK.R(d022, " ", null, null, null, 62), z);
                    }
                }
                c6241o62 = new C6241o62(this, cs);
                Object obj42 = c6241o62.T;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c6241o62.V;
                if (i != 0) {
                }
                list = (List) obj42;
                Set set2 = AbstractC0005Aa2.a;
                if (AbstractC0005Aa2.a(jSONObject2.optString("platform")).contains(EnumC8860ya2.P)) {
                }
                break;
        }
    }

    public Uri d(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            Context context = this.b;
            return FileProvider.d(context, context.getPackageName() + ".fileprovider", file);
        } catch (Exception unused) {
            return null;
        }
    }

    public C3737e62 e() {
        return (C3737e62) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(JSONObject jSONObject, CS cs) {
        C2986b62 c2986b62;
        int i;
        C3236c62 c3236c62;
        JSONObject jSONObject2;
        C8683xt c8683xt;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Object obj;
        boolean z;
        String str6;
        String concat;
        if (cs instanceof C2986b62) {
            c2986b62 = (C2986b62) cs;
            int i2 = c2986b62.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2986b62.U = i2 - Integer.MIN_VALUE;
                Object obj2 = c2986b62.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2986b62.U;
                if (i != 0) {
                    LX2.c(obj2);
                    UG ug = UG.T;
                    c2986b62.Q = this;
                    c2986b62.R = jSONObject;
                    c2986b62.U = 1;
                    obj2 = ug.Q(c2986b62, this.b, false);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c3236c62 = this;
                    jSONObject2 = jSONObject;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jSONObject2 = c2986b62.R;
                    c3236c62 = c2986b62.Q;
                    LX2.c(obj2);
                }
                c8683xt = (C8683xt) obj2;
                String str7 = " (";
                str = "";
                String str8 = "message";
                if (c8683xt == null) {
                    int a = C4239g62.a();
                    Y52 b = QX2.b(c8683xt, a);
                    List c = c8683xt.c();
                    String str9 = (String) c.get(Math.floorMod(a, c.size()));
                    boolean equals = AbstractC8195vw.k("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption");
                    String str10 = c8683xt.b;
                    if (!equals) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8195vw.o("Business: ", str10, ". Aaj ka pillar: ", str9, " ("), b.b, "). Quote brief: ", C2735a62.a(b), " Ye line likh ke generate_quote_image ko size=instagram_story ke saath do."), true);
                    }
                    String optString = jSONObject2.optString("platform");
                    if (AbstractC2396Xa2.p(optString)) {
                        optString = "instagram";
                    }
                    String str11 = optString.equalsIgnoreCase("facebook") ? "3 to 5" : "6 to 10";
                    String str12 = c8683xt.h;
                    if (AbstractC2396Xa2.p(str12)) {
                        str12 = "warm, natural";
                    }
                    String str13 = c8683xt.c;
                    String concat2 = AbstractC2396Xa2.p(str13) ? "" : ", a ".concat(str13);
                    String str14 = c8683xt.d;
                    if (AbstractC2396Xa2.p(str14)) {
                        concat = "";
                        str6 = "success";
                    } else {
                        str6 = "success";
                        concat = " in ".concat(str14);
                    }
                    if (AbstractC2396Xa2.p("")) {
                        if (AbstractC2396Xa2.p(str13)) {
                            str13 = "the business";
                        }
                        str = str13;
                    }
                    String b2 = c8683xt.b();
                    StringBuilder sb = new StringBuilder("Write ONE ");
                    sb.append((Object) str12);
                    sb.append(" caption for a ");
                    sb.append(optString);
                    sb.append(" post by ");
                    AbstractC3637di0.o(sb, str10, concat2, concat, ". Subject: ");
                    sb.append((Object) str);
                    sb.append(". Language: ");
                    sb.append(b2);
                    sb.append(", Roman script. 2-4 short lines, then ");
                    String g = AbstractC6454oy.g(sb, str11, " relevant hashtags on the next line. No quotation marks. Do not invent prices, offers or guarantees. Never mention that this was written by an AI.");
                    StringBuilder o = AbstractC8195vw.o("Business: ", str10, ". Aaj ka pillar: ", str9, ". Caption brief: ");
                    o.append(g);
                    return AbstractC8195vw.s(str6, "message", o.toString(), true);
                }
                try {
                    str2 = " Ye line likh ke generate_quote_image ko size=instagram_story ke saath do.";
                } catch (Throwable th) {
                    th = th;
                    str2 = " Ye line likh ke generate_quote_image ko size=instagram_story ke saath do.";
                }
                try {
                    ArrayList v = Z71.r.l(c3236c62.b).v();
                    str3 = "). Quote brief: ";
                    try {
                        ArrayList arrayList = new ArrayList(UK.t(v, 10));
                        Iterator it = v.iterator();
                        while (it.hasNext()) {
                            O71 o71 = (O71) it.next();
                            Iterator it2 = it;
                            str4 = str7;
                            try {
                                str5 = str8;
                                try {
                                    arrayList.add(new X52(o71.b, o71.f, o71.c));
                                    it = it2;
                                    str7 = str4;
                                    str8 = str5;
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj = new RK1(th);
                                    Object obj3 = H30.N;
                                    z = obj instanceof RK1;
                                    Object obj4 = obj;
                                    if (z) {
                                    }
                                    Set set = C2735a62.a;
                                    Y52 b3 = C2735a62.b(C4239g62.a(), (List) obj4);
                                    if (!AbstractC8195vw.k("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str5 = str8;
                                obj = new RK1(th);
                                Object obj32 = H30.N;
                                z = obj instanceof RK1;
                                Object obj42 = obj;
                                if (z) {
                                }
                                Set set2 = C2735a62.a;
                                Y52 b32 = C2735a62.b(C4239g62.a(), (List) obj42);
                                if (!AbstractC8195vw.k("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                                }
                            }
                        }
                        str4 = str7;
                        str5 = str8;
                        obj = arrayList;
                    } catch (Throwable th4) {
                        th = th4;
                        str4 = str7;
                        str5 = str8;
                        obj = new RK1(th);
                        Object obj322 = H30.N;
                        z = obj instanceof RK1;
                        Object obj422 = obj;
                        if (z) {
                        }
                        Set set22 = C2735a62.a;
                        Y52 b322 = C2735a62.b(C4239g62.a(), (List) obj422);
                        if (!AbstractC8195vw.k("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str3 = "). Quote brief: ";
                    str4 = str7;
                    str5 = str8;
                    obj = new RK1(th);
                    Object obj3222 = H30.N;
                    z = obj instanceof RK1;
                    Object obj4222 = obj;
                    if (z) {
                    }
                    Set set222 = C2735a62.a;
                    Y52 b3222 = C2735a62.b(C4239g62.a(), (List) obj4222);
                    if (!AbstractC8195vw.k("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                    }
                }
                Object obj32222 = H30.N;
                z = obj instanceof RK1;
                Object obj42222 = obj;
                if (z) {
                    obj42222 = obj32222;
                }
                Set set2222 = C2735a62.a;
                Y52 b32222 = C2735a62.b(C4239g62.a(), (List) obj42222);
                if (!AbstractC8195vw.k("kind", jSONObject2).toLowerCase(Locale.ROOT).equals("caption")) {
                    return AbstractC8195vw.s("success", str5, AbstractC5894mj.n(AbstractC8232w42.g("Aaj ka subject: ", b32222.a, str4), b32222.b, str3, C2735a62.a(b32222), str2), true);
                }
                String optString2 = jSONObject2.optString("platform");
                if (AbstractC2396Xa2.p(optString2)) {
                    optString2 = "instagram";
                }
                String str15 = b32222.a;
                String string = c3236c62.e().a.getString("caption_tone", "");
                str = string != null ? string : "";
                String str16 = optString2.equalsIgnoreCase("facebook") ? "3 to 5" : "6 to 10";
                String str17 = AbstractC2396Xa2.p(str) ? "warm, natural" : str;
                StringBuilder sb2 = new StringBuilder("Write ONE ");
                sb2.append((Object) str17);
                sb2.append(" caption for a ");
                sb2.append(optString2);
                sb2.append(" post. Subject: ");
                return AbstractC8195vw.s("success", str5, AbstractC3830eU.k("Subject: ", str15, ". Caption brief: ", AbstractC5894mj.n(sb2, str15, ". Keep the caption to 1-2 short lines, then ", str16, " relevant hashtags on the next line. No quotation marks. Never mention that this was written by an AI.")), true);
            }
        }
        c2986b62 = new C2986b62(this, cs);
        Object obj22 = c2986b62.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2986b62.U;
        if (i != 0) {
        }
        c8683xt = (C8683xt) obj22;
        String str72 = " (";
        str = "";
        String str82 = "message";
        if (c8683xt == null) {
        }
    }
}
