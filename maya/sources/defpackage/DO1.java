package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class DO1 implements InterfaceC6659pm2 {
    public final /* synthetic */ int a;
    public final List b;
    public final Object c;
    public final Object d;
    public volatile Object e;

    public DO1(Context context) {
        this.a = 0;
        this.c = context;
        this.d = C9061zO1.e.w(context);
        this.b = TK.m("schedule_task", "list_scheduled_tasks", "cancel_scheduled_task");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0508, code lost:
    
        if (r9.equals("everyday") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x056e, code lost:
    
        r11 = 1440L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0512, code lost:
    
        if (r9.equals("hafte") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x055e, code lost:
    
        r11 = 10080L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x051c, code lost:
    
        if (r9.equals("hafta") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0526, code lost:
    
        if (r9.equals("daily") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x0530, code lost:
    
        if (r9.equals("week") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0539, code lost:
    
        if (r9.equals("hour") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x0591, code lost:
    
        r11 = 60L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0542, code lost:
    
        if (r9.equals("roz") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x054b, code lost:
    
        if (r9.equals("din") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x0552, code lost:
    
        if (r9.equals("day") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x055b, code lost:
    
        if (r9.equals("weekly") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x056b, code lost:
    
        if (r9.equals("rozana") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x057b, code lost:
    
        if (r9.equals("hourly") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0584, code lost:
    
        if (r9.equals("ghante") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x058d, code lost:
    
        if (r9.equals("ghanta") == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:634:0x0465, code lost:
    
        r10 = defpackage.AbstractC4812iO1.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x0469, code lost:
    
        if ((r10 instanceof java.util.Collection) == false) goto L673;
     */
    /* JADX WARN: Code restructure failed: missing block: B:637:0x046f, code lost:
    
        if (r10.isEmpty() == false) goto L675;
     */
    /* JADX WARN: Code restructure failed: missing block: B:639:0x0472, code lost:
    
        r10 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:641:0x047a, code lost:
    
        if (r10.hasNext() == false) goto L680;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x047c, code lost:
    
        r11 = defpackage.AbstractC1564Pa2.x(r9, (java.lang.String) r10.next(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:643:0x0486, code lost:
    
        if (r11 == false) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x0438, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x0438, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0b19  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JSONObject d(DO1 do1, JSONObject jSONObject) {
        int i;
        Long l;
        String str;
        String str2;
        Object c7311sO1;
        long longValue;
        boolean u;
        boolean u2;
        int i2;
        boolean u3;
        boolean u4;
        boolean u5;
        CharSequence charSequence;
        String str3;
        long j;
        long round;
        String str4;
        String str5;
        boolean m;
        boolean m2;
        String str6;
        String str7;
        int i3;
        boolean z;
        boolean z2;
        List d0;
        LocalTime localTime;
        AbstractC6603pY2 c8061vO1;
        Object rk1;
        String obj;
        Integer k;
        int intValue;
        int intValue2;
        Object obj2;
        ZoneId zoneId;
        Object rk12;
        boolean booleanValue;
        Object rk13;
        boolean z3;
        String g;
        String str8;
        String s;
        String obj3;
        String str9;
        String str10;
        Object obj4;
        Object rk14;
        int i4;
        String str11;
        boolean x;
        boolean x2;
        boolean x3;
        boolean z4;
        Object rk15;
        boolean m3;
        do1.getClass();
        String str12 = ")";
        String str13 = "id";
        if (!jSONObject.optBoolean("unlock_ok", false) || (((C1836Rq2) do1.e) == null && !(!AbstractC2396Xa2.p(jSONObject.optString("task_id"))))) {
            String k2 = AbstractC8195vw.k("task", jSONObject);
            if (k2.length() == 0) {
                JSONObject s2 = AbstractC8195vw.s("success", "message", "Kya karna hai wo nahi aaya. 'task' me Boss ke shabd bhejo.", false);
                if (AbstractC2396Xa2.p("needs_input")) {
                    return s2;
                }
                s2.put("_reason", "needs_input");
                return s2;
            }
            String str14 = k2;
            ArrayList e0 = SK.e0(C8266wD0.e(2, 90000L), SK.d0(C8266wD0.b(3, 0L), Collections.singletonList(C8266wD0.c(3, 0L))));
            boolean z5 = AbstractC4812iO1.b;
            if (AbstractC4812iO1.a(AbstractC0389Ds2.a.get())) {
                i = 4;
            } else {
                ArrayList I = SK.I(e0);
                ArrayList arrayList = new ArrayList(UK.t(I, 10));
                Iterator it = I.iterator();
                while (it.hasNext()) {
                    AbstractC8195vw.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        arrayList2.add(next);
                    }
                }
                if (arrayList2.isEmpty()) {
                    i = 3;
                } else {
                    if (!arrayList2.isEmpty()) {
                        Iterator it3 = arrayList2.iterator();
                        loop11: while (it3.hasNext()) {
                            String g2 = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e((String) it3.next())), " ");
                            int i5 = 0;
                            while (true) {
                                if (i5 >= g2.length()) {
                                    break;
                                }
                                if (Character.isDigit(g2.charAt(i5))) {
                                    break loop11;
                                }
                                i5++;
                            }
                            i = 1;
                        }
                    }
                    i = 2;
                }
            }
            int C = AbstractC8195vw.C(i);
            if (C == 1) {
                W5.c("TASK schedule refused: no time in the user's words");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", false);
                jSONObject2.put("message", "Boss ki baat me koi time ya schedule nahi suna, isliye kuch schedule NAHI kiya. Agar unhone sach me kaha tha to poochho kab karna hai.");
                if (AbstractC2396Xa2.p("nothing_to_do")) {
                    return jSONObject2;
                }
                jSONObject2.put("_reason", "nothing_to_do");
                return jSONObject2;
            }
            if (C == 3) {
                W5.c("TASK schedule refused: inside a scheduled run, nobody spoke");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("success", false);
                jSONObject3.put("message", "Ye ek scheduled kaam chal raha hai, Boss ne abhi kuch nahi kaha. Naya kaam schedule NAHI kiya. Wahi karo jo is kaam me likha hai.");
                if (AbstractC2396Xa2.p("blocked_by_policy")) {
                    return jSONObject3;
                }
                jSONObject3.put("_reason", "blocked_by_policy");
                return jSONObject3;
            }
            Map map = AbstractC8311wO1.a;
            String optString = jSONObject.optString("repeat");
            String lowerCase = (optString == null || (obj3 = AbstractC1564Pa2.s0(optString).toString()) == null) ? null : obj3.toLowerCase(Locale.ROOT);
            if (lowerCase == null) {
                lowerCase = "";
            }
            String obj5 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("har ", AbstractC1564Pa2.X("every ", lowerCase))).toString();
            int length = obj5.length();
            C6812qO1 c6812qO1 = C6812qO1.a;
            if (length == 0 || TX2.b(obj5, "none") || TX2.b(obj5, "once") || TX2.b(obj5, "0") || TX2.b(obj5, "no")) {
                str = "";
            } else {
                switch (obj5.hashCode()) {
                    case -1247119429:
                        break;
                    case -1247119425:
                        break;
                    case -1211426191:
                        break;
                    case -925002025:
                        break;
                    case -791707519:
                        break;
                    case 99228:
                        break;
                    case 99465:
                        break;
                    case 113117:
                        break;
                    case 3208676:
                        break;
                    case 3645428:
                        break;
                    case 95346201:
                        break;
                    case 99037626:
                        break;
                    case 99037630:
                        break;
                    case 281966241:
                        break;
                    default:
                        l = null;
                        break;
                }
                if (l != null) {
                    longValue = l.longValue();
                    str = "";
                } else {
                    int length2 = obj5.length();
                    str = "";
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length2) {
                            str2 = obj5;
                        } else if (Character.isDigit(obj5.charAt(i6))) {
                            i6++;
                            length2 = length2;
                        } else {
                            str2 = obj5.substring(0, i6);
                        }
                    }
                    Long l2 = AbstractC2292Wa2.l(str2);
                    if (l2 != null) {
                        longValue = l2.longValue();
                        String obj6 = AbstractC1564Pa2.s0(AbstractC1564Pa2.A(str2.length(), obj5)).toString();
                        if (obj6.length() != 0) {
                            u = AbstractC2396Xa2.u(obj6, "m", false);
                            if (!u) {
                                u2 = AbstractC2396Xa2.u(obj6, "h", false);
                                if (!u2) {
                                    u3 = AbstractC2396Xa2.u(obj6, "g", false);
                                    if (!u3) {
                                        u4 = AbstractC2396Xa2.u(obj6, "d", false);
                                        if (u4) {
                                            i2 = 1440;
                                        } else {
                                            u5 = AbstractC2396Xa2.u(obj6, "w", false);
                                            if (u5) {
                                                i2 = 10080;
                                            } else {
                                                if (optString == null) {
                                                    optString = str;
                                                }
                                                c7311sO1 = new C7311sO1(optString);
                                            }
                                        }
                                        longValue *= i2;
                                    }
                                }
                                i2 = 60;
                                longValue *= i2;
                            }
                        }
                    } else {
                        if (optString == null) {
                            optString = str;
                        }
                        c7311sO1 = new C7311sO1(optString);
                    }
                    if (c7311sO1 instanceof C6562pO1) {
                        j = ((C6562pO1) c7311sO1).a;
                        charSequence = "nothing_to_do";
                        str3 = "_reason";
                    } else {
                        if (!c7311sO1.equals(c6812qO1)) {
                            if (c7311sO1 instanceof C7061rO1) {
                                JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.f(((C7061rO1) c7311sO1).a, "Har ", " minute bahut jaldi hai: har baar mujhe jagna padta hai, mic aur net chalta hai. Kam se kam har 15 minute rakh sakti hoon. Boss se poochho kitna rakhun."), false);
                                if (AbstractC2396Xa2.p("needs_input")) {
                                    return s3;
                                }
                                s3.put("_reason", "needs_input");
                                return s3;
                            }
                            if (!(c7311sO1 instanceof C7311sO1)) {
                                throw new RuntimeException();
                            }
                            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Repeat '", ((C7311sO1) c7311sO1).a, "' samajh nahi aaya. 'daily', 'hourly', 'weekly' ya minutes bhejo (jaise 120)."), false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s4;
                            }
                            s4.put("_reason", "needs_input");
                            return s4;
                        }
                        charSequence = "nothing_to_do";
                        str3 = "_reason";
                        j = 0;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    ZoneId systemDefault = ZoneId.systemDefault();
                    String str15 = str3;
                    double optDouble = jSONObject.optDouble("in_minutes", 0.0d);
                    round = Double.isNaN(optDouble) ? 0L : Math.round(optDouble);
                    Map map2 = AbstractC8311wO1.a;
                    String optString2 = jSONObject.optString("at");
                    String optString3 = jSONObject.optString("day");
                    if (round > 0) {
                        c8061vO1 = round > 527040 ? new C8061vO1("Itna aage ka time nahi rakh sakti — ek saal ke andar ka batao.") : new C7811uO1((round * 60000) + currentTimeMillis);
                    } else {
                        if (optString2 == null || (str4 = AbstractC1564Pa2.s0(optString2).toString()) == null || str4.length() <= 0) {
                            str4 = null;
                        }
                        if (str4 == null) {
                            c8061vO1 = j > 0 ? new C7811uO1((60000 * j) + currentTimeMillis) : new C8061vO1("Time nahi mila, isliye kuch schedule NAHI kiya. Boss se poochho kab karna hai (jaise 'shaam 7 baje' ya '20 minute baad'), phir at ya in_minutes ke saath dobara bulao.");
                        } else {
                            String obj7 = AbstractC1564Pa2.s0(str4).toString();
                            Locale locale = Locale.ROOT;
                            str5 = "message";
                            String replace = obj7.toLowerCase(locale).replace('.', ':');
                            m = AbstractC2396Xa2.m(replace, "pm", false);
                            if (m) {
                                replace = AbstractC1564Pa2.s0(AbstractC1564Pa2.Z(replace, "pm")).toString();
                                str6 = " ";
                                str7 = ")";
                                i3 = 1;
                                z = true;
                            } else {
                                m2 = AbstractC2396Xa2.m(replace, "am", false);
                                if (m2) {
                                    replace = AbstractC1564Pa2.s0(AbstractC1564Pa2.Z(replace, "am")).toString();
                                    str6 = " ";
                                    str7 = ")";
                                    i3 = 1;
                                    z = false;
                                    z2 = true;
                                    char[] cArr = new char[i3];
                                    cArr[0] = ':';
                                    d0 = AbstractC1564Pa2.d0(replace, cArr, 0, 6);
                                    if (!d0.isEmpty() && d0.size() <= 2 && (k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0((String) d0.get(0)).toString())) != null) {
                                        intValue = k.intValue();
                                        if (d0.size() != 2) {
                                            Integer k3 = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0((String) d0.get(1)).toString());
                                            intValue2 = k3 != null ? k3.intValue() : 0;
                                        }
                                        if (!z || z2) {
                                            if (1 <= intValue && intValue < 13) {
                                                if (z && intValue != 12) {
                                                    intValue += 12;
                                                }
                                                if (z2 && intValue == 12) {
                                                    intValue = 0;
                                                }
                                            }
                                        }
                                        if (intValue >= 0 && intValue < 24 && intValue2 >= 0 && intValue2 < 60) {
                                            localTime = LocalTime.of(intValue, intValue2);
                                            if (localTime != null) {
                                                c8061vO1 = new C8061vO1(AbstractC1815Rl1.g("'", str4, "' samajh nahi aaya. at ko 24-hour 'HH:mm' me bhejo, jaise 19:30."));
                                            } else {
                                                LocalDate localDate = Instant.ofEpochMilli(currentTimeMillis).atZone(systemDefault).toLocalDate();
                                                String lowerCase2 = (optString3 == null || (obj = AbstractC1564Pa2.s0(optString3).toString()) == null) ? null : obj.toLowerCase(locale);
                                                if (lowerCase2 == null) {
                                                    lowerCase2 = str;
                                                }
                                                if (lowerCase2.length() != 0 && !lowerCase2.equals("today") && !lowerCase2.equals("aaj")) {
                                                    if (lowerCase2.equals("tomorrow") || lowerCase2.equals("kal")) {
                                                        localDate = localDate.plusDays(1L);
                                                    } else if (lowerCase2.equals("parso") || lowerCase2.equals("day after tomorrow")) {
                                                        localDate = localDate.plusDays(2L);
                                                    } else {
                                                        DayOfWeek dayOfWeek = (DayOfWeek) AbstractC8311wO1.a.get(lowerCase2);
                                                        if (dayOfWeek != null) {
                                                            localDate = localDate.plusDays(1L);
                                                            while (localDate.getDayOfWeek() != dayOfWeek) {
                                                                localDate = localDate.plusDays(1L);
                                                            }
                                                        } else {
                                                            try {
                                                                rk1 = LocalDate.parse(lowerCase2);
                                                            } catch (Throwable th) {
                                                                rk1 = new RK1(th);
                                                            }
                                                            if (rk1 instanceof RK1) {
                                                                rk1 = null;
                                                            }
                                                            localDate = (LocalDate) rk1;
                                                        }
                                                    }
                                                }
                                                if (localDate == null) {
                                                    if (optString3 == null) {
                                                        optString3 = str;
                                                    }
                                                    c8061vO1 = new C8061vO1(AbstractC1815Rl1.g("Din '", optString3, "' samajh nahi aaya. 'today', 'tomorrow' ya YYYY-MM-DD bhejo."));
                                                } else {
                                                    long epochMilli = ZonedDateTime.of(localDate, localTime, systemDefault).toInstant().toEpochMilli();
                                                    if (epochMilli <= currentTimeMillis) {
                                                        if (optString3 == null || AbstractC2396Xa2.p(optString3)) {
                                                            epochMilli = ZonedDateTime.of(localDate.plusDays(1L), localTime, systemDefault).toInstant().toEpochMilli();
                                                        } else {
                                                            c8061vO1 = new C8061vO1("Ye time to nikal chuka hai. Aage ka time batao.");
                                                        }
                                                    }
                                                    c8061vO1 = epochMilli - currentTimeMillis > 31622400000L ? new C8061vO1("Itna aage ka time nahi rakh sakti — ek saal ke andar ka batao.") : new C7811uO1(epochMilli);
                                                }
                                            }
                                            if (!(c8061vO1 instanceof C7811uO1)) {
                                                String str16 = str5;
                                                if (!(c8061vO1 instanceof C8061vO1)) {
                                                    throw new RuntimeException();
                                                }
                                                JSONObject s5 = AbstractC8195vw.s("success", str16, ((C8061vO1) c8061vO1).a, false);
                                                if (AbstractC2396Xa2.p("needs_input")) {
                                                    return s5;
                                                }
                                                s5.put(str15, "needs_input");
                                                return s5;
                                            }
                                            long j2 = ((C7811uO1) c8061vO1).a;
                                            Iterator it4 = ((C9061zO1) do1.d).a().iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    obj2 = it4.next();
                                                    C8811yO1 c8811yO1 = (C8811yO1) obj2;
                                                    if (c8811yO1.b == EnumC8561xO1.P) {
                                                        String str17 = str14;
                                                        str14 = str17;
                                                        if (TX2.b(c8811yO1.c, str17) && c8811yO1.d == j2 && c8811yO1.e == j) {
                                                        }
                                                    }
                                                } else {
                                                    obj2 = null;
                                                }
                                            }
                                            C8811yO1 c8811yO12 = (C8811yO1) obj2;
                                            if (c8811yO12 != null) {
                                                C1836Rq2 c1836Rq2 = (C1836Rq2) do1.e;
                                                if (c1836Rq2 != null) {
                                                    long j3 = c1836Rq2.a;
                                                    long j4 = c8811yO12.a;
                                                    if (j3 == j4 && !c8811yO12.o) {
                                                        String h = h(j4);
                                                        C6909qm2 c6909qm2 = C6909qm2.a;
                                                        String c = C6909qm2.c("appLockTaskUnlockAsk", new C1727Qp1("id", h));
                                                        str8 = (c == null || (s = AbstractC5894mj.s(str6, AbstractC1564Pa2.s0(c).toString())) == null) ? AbstractC1815Rl1.g(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", h, str7) : s;
                                                        return AbstractC8195vw.s("success", str5, AbstractC5894mj.j(i(c8811yO12, currentTimeMillis, systemDefault, true), str8), true);
                                                    }
                                                }
                                                str8 = str;
                                                return AbstractC8195vw.s("success", str5, AbstractC5894mj.j(i(c8811yO12, currentTimeMillis, systemDefault, true), str8), true);
                                            }
                                            String str18 = str5;
                                            String str19 = str7;
                                            String str20 = str6;
                                            C8266wD0 c8266wD0 = C8266wD0.a;
                                            long j5 = C8266wD0.f;
                                            if (j5 <= 0 || currentTimeMillis - j5 > 90000 || !WZ2.a((Context) do1.c)) {
                                                try {
                                                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                                                    rk12 = Boolean.valueOf(C2172Uw2.K("GUARD proof").a());
                                                    zoneId = systemDefault;
                                                } catch (Throwable th2) {
                                                    zoneId = systemDefault;
                                                    rk12 = new RK1(th2);
                                                }
                                                Object obj8 = Boolean.FALSE;
                                                if (rk12 instanceof RK1) {
                                                    rk12 = obj8;
                                                }
                                                booleanValue = ((Boolean) rk12).booleanValue();
                                            } else {
                                                zoneId = systemDefault;
                                                booleanValue = true;
                                            }
                                            ZoneId zoneId2 = zoneId;
                                            C8811yO1 b = ((C9061zO1) do1.d).b(new CO1(j2, j, currentTimeMillis, str14, booleanValue));
                                            if (b == null) {
                                                JSONObject s6 = AbstractC8195vw.s("success", str18, "Pehle se 20 kaam schedule hain, naya NAHI joda. Boss se poochho koi purana hata dun?", false);
                                                if (AbstractC2396Xa2.p(charSequence)) {
                                                    return s6;
                                                }
                                                s6.put(str15, charSequence);
                                                return s6;
                                            }
                                            AbstractC6293oJ2.b((Context) do1.c, b, b.d);
                                            File file = W5.a;
                                            long j6 = b.a;
                                            long j7 = (b.d - currentTimeMillis) / 1000;
                                            StringBuilder f = AbstractC8232w42.f(j6, "TASK scheduled id=", " in_s=");
                                            f.append(j7);
                                            f.append(" repeat_min=");
                                            f.append(j);
                                            W5.c(f.toString());
                                            Boolean valueOf = jSONObject.has("needs_unlock") ? Boolean.valueOf(jSONObject.optBoolean("needs_unlock")) : null;
                                            List list = AbstractC1940Sq2.a;
                                            try {
                                                C7131rg c7131rg = C7131rg.a;
                                                rk13 = Boolean.valueOf(C7131rg.b.c());
                                            } catch (Throwable th3) {
                                                rk13 = new RK1(th3);
                                            }
                                            Object obj9 = Boolean.FALSE;
                                            if (rk13 instanceof RK1) {
                                                rk13 = obj9;
                                            }
                                            boolean booleanValue2 = ((Boolean) rk13).booleanValue();
                                            boolean e = do1.e();
                                            EnumC8561xO1 enumC8561xO1 = b.b;
                                            String str21 = b.c;
                                            if (booleanValue2 && e && enumC8561xO1 == EnumC8561xO1.P) {
                                                if (valueOf != null) {
                                                    z3 = valueOf.booleanValue();
                                                } else {
                                                    String g3 = AbstractC1815Rl1.g(str20, AbstractC5749m82.h(AbstractC5749m82.e(str21)), str20);
                                                    List list2 = AbstractC1940Sq2.a;
                                                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                        Iterator it5 = list2.iterator();
                                                        while (it5.hasNext()) {
                                                            if (AbstractC1564Pa2.x(g3, (String) it5.next(), false)) {
                                                                z3 = true;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (z3) {
                                                    return AbstractC8195vw.s("success", str18, i(b, currentTimeMillis, zoneId2, false), true);
                                                }
                                                do1.e = new C1836Rq2(b.a, AbstractC0389Ds2.a.get(), currentTimeMillis);
                                                File file2 = W5.a;
                                                W5.c("TASK unlock consent asked id=" + b.a);
                                                String i7 = i(b, currentTimeMillis, zoneId2, false);
                                                String h2 = h(b.a);
                                                C6909qm2 c6909qm22 = C6909qm2.a;
                                                String c2 = C6909qm2.c("appLockTaskUnlockAsk", new C1727Qp1("id", h2));
                                                if (c2 == null || (g = AbstractC5894mj.s(str20, AbstractC1564Pa2.s0(c2).toString())) == null) {
                                                    g = AbstractC1815Rl1.g(" Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", h2, str19);
                                                }
                                                return AbstractC8195vw.s("success", str18, AbstractC5894mj.j(i7, g), true);
                                            }
                                            z3 = false;
                                            if (z3) {
                                            }
                                        }
                                    }
                                    localTime = null;
                                    if (localTime != null) {
                                    }
                                    if (!(c8061vO1 instanceof C7811uO1)) {
                                    }
                                } else {
                                    str6 = " ";
                                    str7 = ")";
                                    i3 = 1;
                                    z = false;
                                }
                            }
                            z2 = false;
                            char[] cArr2 = new char[i3];
                            cArr2[0] = ':';
                            d0 = AbstractC1564Pa2.d0(replace, cArr2, 0, 6);
                            if (!d0.isEmpty()) {
                                intValue = k.intValue();
                                if (d0.size() != 2) {
                                }
                                if (!z) {
                                }
                                if (1 <= intValue) {
                                    if (z) {
                                        intValue += 12;
                                    }
                                    if (z2) {
                                        intValue = 0;
                                    }
                                    if (intValue >= 0) {
                                        localTime = LocalTime.of(intValue, intValue2);
                                        if (localTime != null) {
                                        }
                                        if (!(c8061vO1 instanceof C7811uO1)) {
                                        }
                                    }
                                }
                            }
                            localTime = null;
                            if (localTime != null) {
                            }
                            if (!(c8061vO1 instanceof C7811uO1)) {
                            }
                        }
                    }
                    str6 = " ";
                    str7 = ")";
                    str5 = "message";
                    if (!(c8061vO1 instanceof C7811uO1)) {
                    }
                }
                long j8 = longValue;
                if (j8 > 0) {
                    c7311sO1 = j8 < 15 ? new C7061rO1(j8) : new C6562pO1(j8);
                    if (c7311sO1 instanceof C6562pO1) {
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    ZoneId systemDefault2 = ZoneId.systemDefault();
                    String str152 = str3;
                    double optDouble2 = jSONObject.optDouble("in_minutes", 0.0d);
                    if (Double.isNaN(optDouble2)) {
                    }
                    Map map22 = AbstractC8311wO1.a;
                    String optString22 = jSONObject.optString("at");
                    String optString32 = jSONObject.optString("day");
                    if (round > 0) {
                    }
                    str6 = " ";
                    str7 = ")";
                    str5 = "message";
                    if (!(c8061vO1 instanceof C7811uO1)) {
                    }
                }
            }
            c7311sO1 = c6812qO1;
            if (c7311sO1 instanceof C6562pO1) {
            }
            long currentTimeMillis22 = System.currentTimeMillis();
            ZoneId systemDefault22 = ZoneId.systemDefault();
            String str1522 = str3;
            double optDouble22 = jSONObject.optDouble("in_minutes", 0.0d);
            if (Double.isNaN(optDouble22)) {
            }
            Map map222 = AbstractC8311wO1.a;
            String optString222 = jSONObject.optString("at");
            String optString322 = jSONObject.optString("day");
            if (round > 0) {
            }
            str6 = " ";
            str7 = ")";
            str5 = "message";
            if (!(c8061vO1 instanceof C7811uO1)) {
            }
        } else {
            C1836Rq2 c1836Rq22 = (C1836Rq2) do1.e;
            long currentTimeMillis3 = System.currentTimeMillis();
            String x0 = AbstractC1564Pa2.x0(AbstractC8195vw.k("task_id", jSONObject), '#');
            Iterator it6 = ((C9061zO1) do1.d).a().iterator();
            while (true) {
                if (!it6.hasNext()) {
                    str9 = str13;
                    str10 = str12;
                    obj4 = null;
                    break;
                }
                obj4 = it6.next();
                C8811yO1 c8811yO13 = (C8811yO1) obj4;
                str9 = str13;
                str10 = str12;
                if (x0.length() <= 0) {
                    if (c1836Rq22 != null && c8811yO13.a == c1836Rq22.a) {
                        break;
                    }
                    str12 = str10;
                    str13 = str9;
                } else {
                    if (TX2.b(String.valueOf(c8811yO13.a), x0)) {
                        break;
                    }
                    m3 = AbstractC2396Xa2.m(String.valueOf(c8811yO13.a), x0, false);
                    if (m3) {
                        break;
                    }
                    str12 = str10;
                    str13 = str9;
                }
            }
            C8811yO1 c8811yO14 = (C8811yO1) obj4;
            if (c8811yO14 == null) {
                JSONObject s7 = AbstractC8195vw.s("success", "message", "Aisa koi scheduled kaam nahi mila. list_scheduled_tasks se dekh lo.", false);
                if (AbstractC2396Xa2.p("not_found")) {
                    return s7;
                }
                s7.put("_reason", "not_found");
                return s7;
            }
            if (c8811yO14.o) {
                String str22 = c8811yO14.c;
                C6909qm2 c6909qm23 = C6909qm2.a;
                String c3 = C6909qm2.c("appLockTaskConsentStored", new C1727Qp1("task", str22));
                return AbstractC8195vw.s("success", "message", c3 != null ? c3 : "Phone kholne ki haan save ho gayi.", true);
            }
            String c4 = C8266wD0.c(3, 0L);
            if (c4 == null) {
                c4 = C8266wD0.e(3, 0L);
            }
            String str23 = c4;
            List list3 = AbstractC1940Sq2.a;
            long j9 = c8811yO14.a;
            long j10 = AbstractC0389Ds2.a.get();
            try {
                C7131rg c7131rg2 = C7131rg.a;
            } catch (Throwable th4) {
                th = th4;
                obj4 = "appLockTaskConsentStored";
            }
            if (C7131rg.b.c() && C7131rg.b.e()) {
                TL0 tl0 = TL0.a;
                if (!TL0.b.c && !C7131rg.b.d()) {
                    if (!TL0.a(currentTimeMillis3)) {
                        try {
                            try {
                                C2172Uw2 c2172Uw22 = C2172Uw2.a;
                                rk15 = Boolean.valueOf(C2172Uw2.z() && C2172Uw2.t());
                                obj4 = "appLockTaskConsentStored";
                            } catch (Throwable th5) {
                                obj4 = "appLockTaskConsentStored";
                                rk15 = new RK1(th5);
                            }
                            Object obj10 = Boolean.FALSE;
                            if (rk15 instanceof RK1) {
                                rk15 = obj10;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            rk14 = new RK1(th);
                            Object obj11 = Boolean.FALSE;
                            if (rk14 instanceof RK1) {
                            }
                            boolean booleanValue3 = ((Boolean) rk14).booleanValue();
                            if (c1836Rq22 == null) {
                            }
                            i4 = 2;
                            File file3 = W5.a;
                            long j11 = c8811yO14.a;
                            switch (i4) {
                            }
                            W5.c("TASK unlock consent id=" + j11 + " outcome=" + str11);
                            switch (AbstractC8195vw.C(i4)) {
                            }
                        }
                        if (((Boolean) rk15).booleanValue()) {
                            C2172Uw2 c2172Uw23 = C2172Uw2.a;
                            if (C2172Uw2.K("GUARD private-proof") == EnumC2668Zq2.OWNER) {
                                z4 = true;
                                rk14 = Boolean.valueOf(z4);
                                Object obj112 = Boolean.FALSE;
                                if (rk14 instanceof RK1) {
                                    rk14 = obj112;
                                }
                                boolean booleanValue32 = ((Boolean) rk14).booleanValue();
                                if (c1836Rq22 == null && c1836Rq22.a == j9) {
                                    long j12 = c1836Rq22.c;
                                    if (currentTimeMillis3 - j12 > 300000 || currentTimeMillis3 < j12) {
                                        i4 = 3;
                                    } else if (j10 <= c1836Rq22.b) {
                                        i4 = 4;
                                    } else {
                                        if (str23 != null && !AbstractC2396Xa2.p(str23)) {
                                            String g4 = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(str23)), " ");
                                            List list4 = AbstractC1940Sq2.d;
                                            Iterator it7 = list4.iterator();
                                            while (it7.hasNext()) {
                                                g4 = AbstractC2396Xa2.s(g4, (String) it7.next(), " ", false);
                                            }
                                            List list5 = AbstractC1940Sq2.c;
                                            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                                Iterator it8 = list5.iterator();
                                                while (it8.hasNext()) {
                                                    x = AbstractC1564Pa2.x(g4, (String) it8.next(), false);
                                                    if (x) {
                                                        i4 = 5;
                                                        break;
                                                    }
                                                }
                                            }
                                            String g5 = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(str23)), " ");
                                            List list6 = AbstractC1940Sq2.b;
                                            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                                Iterator it9 = list6.iterator();
                                                while (it9.hasNext()) {
                                                    x2 = AbstractC1564Pa2.x(g5, (String) it9.next(), false);
                                                    if (x2) {
                                                        break;
                                                    }
                                                }
                                            }
                                            if (!list4.isEmpty()) {
                                                Iterator it10 = list4.iterator();
                                                while (it10.hasNext()) {
                                                    x3 = AbstractC1564Pa2.x(g5, (String) it10.next(), false);
                                                    if (x3) {
                                                        i4 = !booleanValue32 ? 7 : 1;
                                                    }
                                                }
                                            }
                                        }
                                        i4 = 6;
                                    }
                                } else {
                                    i4 = 2;
                                }
                                File file32 = W5.a;
                                long j112 = c8811yO14.a;
                                switch (i4) {
                                    case 1:
                                        str11 = "stored";
                                        break;
                                    case 2:
                                        str11 = "not_asked";
                                        break;
                                    case 3:
                                        str11 = "expired";
                                        break;
                                    case 4:
                                        str11 = "not_answered";
                                        break;
                                    case 5:
                                        str11 = "said_no";
                                        break;
                                    case 6:
                                        str11 = "not_a_yes";
                                        break;
                                    case 7:
                                        str11 = "not_owner";
                                        break;
                                    default:
                                        throw null;
                                }
                                W5.c("TASK unlock consent id=" + j112 + " outcome=" + str11);
                                switch (AbstractC8195vw.C(i4)) {
                                    case 0:
                                        ((C9061zO1) do1.d).h(c8811yO14.a, C8307wN1.k0);
                                        do1.e = null;
                                        String str24 = c8811yO14.c;
                                        C6909qm2 c6909qm24 = C6909qm2.a;
                                        String c5 = C6909qm2.c(obj4, new C1727Qp1("task", str24));
                                        return AbstractC8195vw.s("success", "message", c5 == null ? "Phone kholne ki haan save ho gayi." : c5, true);
                                    case 1:
                                    case 2:
                                        do1.e = new C1836Rq2(c8811yO14.a, AbstractC0389Ds2.a.get(), currentTimeMillis3);
                                        String h3 = h(c8811yO14.a);
                                        C6909qm2 c6909qm25 = C6909qm2.a;
                                        String c6 = C6909qm2.c("appLockTaskConsentNotAsked", new C1727Qp1(str9, h3));
                                        if (c6 == null) {
                                            c6 = AbstractC1815Rl1.g("Boss se poochho: is kaam ke liye phone unlock karna padega, haan kahoge tabhi karungi. (task_id ", h3, str10);
                                        }
                                        JSONObject s8 = AbstractC8195vw.s("success", "message", c6, false);
                                        if (AbstractC2396Xa2.p("needs_input")) {
                                            return s8;
                                        }
                                        s8.put("_reason", "needs_input");
                                        return s8;
                                    case 3:
                                        C6909qm2 c6909qm26 = C6909qm2.a;
                                        String c7 = C6909qm2.c("appLockTaskConsentNotYet", new C1727Qp1[0]);
                                        JSONObject s9 = AbstractC8195vw.s("success", "message", c7 != null ? c7 : "Phone kholne ki haan save NAHI hui.", false);
                                        if (AbstractC2396Xa2.p("needs_input")) {
                                            return s9;
                                        }
                                        s9.put("_reason", "needs_input");
                                        return s9;
                                    case 4:
                                    case 5:
                                        do1.e = null;
                                        C6909qm2 c6909qm27 = C6909qm2.a;
                                        String c8 = C6909qm2.c("appLockTaskConsentNo", new C1727Qp1[0]);
                                        JSONObject s10 = AbstractC8195vw.s("success", "message", c8 != null ? c8 : "Phone kholne ki haan save NAHI hui.", false);
                                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                                            return s10;
                                        }
                                        s10.put("_reason", "nothing_to_do");
                                        return s10;
                                    case 6:
                                        C6909qm2 c6909qm28 = C6909qm2.a;
                                        String c9 = C6909qm2.c("appLockTaskConsentNotOwner", new C1727Qp1[0]);
                                        JSONObject s11 = AbstractC8195vw.s("success", "message", c9 != null ? c9 : "Phone kholne ki haan save NAHI hui.", false);
                                        if (AbstractC2396Xa2.p("blocked_by_policy")) {
                                            return s11;
                                        }
                                        s11.put("_reason", "blocked_by_policy");
                                        return s11;
                                    default:
                                        throw new RuntimeException();
                                }
                            }
                        }
                        z4 = false;
                        rk14 = Boolean.valueOf(z4);
                        Object obj1122 = Boolean.FALSE;
                        if (rk14 instanceof RK1) {
                        }
                        boolean booleanValue322 = ((Boolean) rk14).booleanValue();
                        if (c1836Rq22 == null) {
                        }
                        i4 = 2;
                        File file322 = W5.a;
                        long j1122 = c8811yO14.a;
                        switch (i4) {
                        }
                        W5.c("TASK unlock consent id=" + j1122 + " outcome=" + str11);
                        switch (AbstractC8195vw.C(i4)) {
                        }
                    }
                }
            }
            obj4 = "appLockTaskConsentStored";
            z4 = true;
            rk14 = Boolean.valueOf(z4);
            Object obj11222 = Boolean.FALSE;
            if (rk14 instanceof RK1) {
            }
            boolean booleanValue3222 = ((Boolean) rk14).booleanValue();
            if (c1836Rq22 == null) {
            }
            i4 = 2;
            File file3222 = W5.a;
            long j11222 = c8811yO14.a;
            switch (i4) {
            }
            W5.c("TASK unlock consent id=" + j11222 + " outcome=" + str11);
            switch (AbstractC8195vw.C(i4)) {
            }
        }
    }

    public static String h(long j) {
        return AbstractC1564Pa2.U(String.valueOf(j % 10000), 4, '0');
    }

    public static String i(C8811yO1 c8811yO1, long j, ZoneId zoneId, boolean z) {
        Map map = AbstractC8311wO1.a;
        String d = AbstractC8311wO1.d(c8811yO1.d, j, zoneId);
        String s = c8811yO1.b() ? AbstractC5894mj.s(", phir ", AbstractC8311wO1.b(c8811yO1.e)) : "";
        return AbstractC5894mj.n(AbstractC8232w42.h(z ? "Ye pehle se schedule hai" : "Schedule kar diya", ": ", d, s, " — \""), c8811yO1.c, "\" (id ", h(c8811yO1.a), "). Us time main khud uth ke ye kar dungi. Boss ko exact time bata do.");
    }

    public static Object j(Context context, JSONObject jSONObject, DS ds) {
        IG1 ig1 = IG1.i;
        Set set = AbstractC3526dG1.a;
        String optString = jSONObject.optString("video");
        String optString2 = jSONObject.optString("media_hint");
        String optString3 = jSONObject.optString("path");
        String obj = AbstractC1564Pa2.s0(optString).toString();
        if (obj.length() == 0) {
            obj = AbstractC1564Pa2.s0(optString2).toString();
        }
        if (obj.length() == 0) {
            obj = AbstractC1564Pa2.s0(optString3).toString();
        }
        return KX2.h(AbstractC7349sY.b, new C5029jG1(null, context, obj), ds);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        switch (this.a) {
            case 0:
                return TK.m(C0573Fm2.a("schedule_task"), C0573Fm2.a("list_scheduled_tasks"), C0573Fm2.a("cancel_scheduled_task"));
            default:
                return TK.m(C0573Fm2.a("post_to_social"), C0573Fm2.a("reel_editor"));
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        switch (this.a) {
            case 0:
                return KX2.h(AbstractC7349sY.b, new BO1(str, this, jSONObject, null), cs);
            default:
                return TX2.b(str, "post_to_social") ? g(jSONObject, cs) : TX2.b(str, "reel_editor") ? f(jSONObject, cs) : AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r0 != false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e() {
        Object rk1;
        boolean z;
        boolean z2;
        KeyguardManager keyguardManager;
        Context context = (Context) this.c;
        boolean z3 = true;
        try {
            try {
                Object systemService = context.getSystemService("keyguard");
                keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (keyguardManager != null) {
            if (keyguardManager.isDeviceSecure()) {
                z = true;
                if (z && C0900Iq1.a.h(context)) {
                    try {
                        z2 = context.getApplicationContext().getSharedPreferences("maya_lock", 0).getBoolean("auto_unlock", true);
                    } catch (Exception unused2) {
                        z2 = true;
                    }
                }
                z3 = false;
                rk1 = Boolean.valueOf(z3);
                Object obj = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                return ((Boolean) rk1).booleanValue();
            }
        }
        z = false;
        if (z) {
            z2 = context.getApplicationContext().getSharedPreferences("maya_lock", 0).getBoolean("auto_unlock", true);
        }
        z3 = false;
        rk1 = Boolean.valueOf(z3);
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        return ((Boolean) rk1).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x012a, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r14.c) < 8000) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0172 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:12:0x003f, B:14:0x016e, B:16:0x0172, B:19:0x0189, B:25:0x019b, B:26:0x0180, B:30:0x01a8), top: B:11:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01a8 A[Catch: all -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:12:0x003f, B:14:0x016e, B:16:0x0172, B:19:0x0189, B:25:0x019b, B:26:0x0180, B:30:0x01a8), top: B:11:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(JSONObject jSONObject, CS cs) {
        C5741m62 c5741m62;
        int i;
        DO1 do1;
        Context context;
        EnumC7197rw1 enumC7197rw1;
        AbstractC6530pG1 abstractC6530pG1;
        String str;
        DO1 do12;
        C6280oG1 c6280oG1;
        String str2;
        AbstractC7990v62 abstractC7990v62;
        if (cs instanceof C5741m62) {
            c5741m62 = (C5741m62) cs;
            int i2 = c5741m62.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5741m62.W = i2 - Integer.MIN_VALUE;
                Object obj = c5741m62.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5741m62.W;
                if (i != 0) {
                    LX2.c(obj);
                    if (((WW0) this.c).e()) {
                        return AbstractC8195vw.s("success", "message", "Ek post ya task pehle se chal raha hai — usko hone do ya cancel karo, phir reel editor kholungi.", false);
                    }
                    Context context2 = MayaApplication.N;
                    Context context3 = MayaApplication.N;
                    if (context3 == null) {
                        return AbstractC8195vw.s("success", "message", "App abhi poori tarah chalu nahi hui — ek second baad dobara bolo.", false);
                    }
                    String d = AbstractC6467p03.d(jSONObject.optString("platform", "instagram"));
                    if (d.equals("both")) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Reel editor ek baar me ek hi app ka khulta hai — platform me 'instagram' ya 'facebook' do. Dono pe seedha daalna ho to post_to_social use karo.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    EnumC7197rw1 enumC7197rw12 = d.equals("facebook") ? EnumC7197rw1.R : EnumC7197rw1.Q;
                    c5741m62.Q = this;
                    c5741m62.R = context3;
                    c5741m62.S = enumC7197rw12;
                    c5741m62.W = 1;
                    Object j = j(context3, jSONObject, c5741m62);
                    if (j == enumC7579tT) {
                        return enumC7579tT;
                    }
                    do1 = this;
                    EnumC7197rw1 enumC7197rw13 = enumC7197rw12;
                    obj = j;
                    context = context3;
                    enumC7197rw1 = enumC7197rw13;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = c5741m62.T;
                        c6280oG1 = (C6280oG1) c5741m62.S;
                        enumC7197rw1 = (EnumC7197rw1) c5741m62.R;
                        do12 = c5741m62.Q;
                        try {
                            LX2.c(obj);
                            str = "_reason";
                            abstractC7990v62 = (AbstractC7990v62) obj;
                            if (abstractC7990v62 != null) {
                                String d2 = AbstractC3587dV2.d(enumC7197rw1, c6280oG1.a.b, c6280oG1.b);
                                do12.e = new C1954Su0(str2, System.currentTimeMillis(), d2);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("success", true);
                                jSONObject2.put("message", d2);
                                ((AtomicBoolean) do12.d).set(false);
                                return jSONObject2;
                            }
                            String c = AbstractC3587dV2.c(abstractC7990v62);
                            do12.getClass();
                            String str3 = abstractC7990v62 instanceof C6491p62 ? "not_found" : abstractC7990v62 instanceof C6741q62 ? "needs_permission" : "error";
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("success", false);
                            jSONObject3.put("message", c);
                            if (!AbstractC2396Xa2.p(str3)) {
                                jSONObject3.put(str, str3);
                            }
                            ((AtomicBoolean) do12.d).set(false);
                            return jSONObject3;
                        } catch (Throwable th) {
                            th = th;
                            ((AtomicBoolean) do12.d).set(false);
                            throw th;
                        }
                    }
                    EnumC7197rw1 enumC7197rw14 = (EnumC7197rw1) c5741m62.S;
                    Context context4 = (Context) c5741m62.R;
                    do1 = c5741m62.Q;
                    LX2.c(obj);
                    enumC7197rw1 = enumC7197rw14;
                    context = context4;
                }
                abstractC6530pG1 = (AbstractC6530pG1) obj;
                if (!(abstractC6530pG1 instanceof C6030nG1)) {
                    C6030nG1 c6030nG1 = (C6030nG1) abstractC6530pG1;
                    String str4 = c6030nG1.a;
                    String str5 = c6030nG1.b;
                    JSONObject s2 = AbstractC8195vw.s("success", "message", str4, false);
                    if (str5 != null && !AbstractC2396Xa2.p(str5)) {
                        s2.put("_reason", str5);
                    }
                    return s2;
                }
                if (!(abstractC6530pG1 instanceof C6280oG1)) {
                    throw new RuntimeException();
                }
                C6280oG1 c6280oG12 = (C6280oG1) abstractC6530pG1;
                String str6 = enumC7197rw1.name() + "|" + c6280oG12.a.a;
                C1954Su0 c1954Su0 = (C1954Su0) do1.e;
                if (c1954Su0 != null) {
                    if (TX2.b(c1954Su0.a, str6)) {
                        str = "_reason";
                    } else {
                        str = "_reason";
                    }
                    c1954Su0 = null;
                    if (c1954Su0 != null) {
                        return AbstractC8195vw.s("success", "message", c1954Su0.b, true);
                    }
                } else {
                    str = "_reason";
                }
                if (!((AtomicBoolean) do1.d).compareAndSet(false, true)) {
                    return AbstractC8195vw.s("success", "message", "Reel editor khul hi raha hai — dobara nahi khol rahi. Pehli call ke result ka intezaar karo.", true);
                }
                try {
                    IG1 ig1 = IG1.i;
                    C7029rG1 c7029rG1 = c6280oG12.a;
                    c5741m62.Q = do1;
                    c5741m62.R = enumC7197rw1;
                    c5741m62.S = c6280oG12;
                    c5741m62.T = str6;
                    c5741m62.W = 2;
                    Object h = KX2.h(AbstractC7349sY.a, new C5280kG1(enumC7197rw1, c7029rG1, context, null), c5741m62);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6280oG1 = c6280oG12;
                    do12 = do1;
                    obj = h;
                    str2 = str6;
                    abstractC7990v62 = (AbstractC7990v62) obj;
                    if (abstractC7990v62 != null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    do12 = do1;
                    ((AtomicBoolean) do12.d).set(false);
                    throw th;
                }
            }
        }
        c5741m62 = new C5741m62(this, cs);
        Object obj2 = c5741m62.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5741m62.W;
        if (i != 0) {
        }
        abstractC6530pG1 = (AbstractC6530pG1) obj2;
        if (!(abstractC6530pG1 instanceof C6030nG1)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(JSONObject jSONObject, CS cs) {
        C5991n62 c5991n62;
        int i;
        Context context;
        String d;
        List e;
        DO1 do1;
        String str;
        String str2;
        AbstractC6530pG1 abstractC6530pG1;
        String g;
        if (cs instanceof C5991n62) {
            c5991n62 = (C5991n62) cs;
            int i2 = c5991n62.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5991n62.Y = i2 - Integer.MIN_VALUE;
                Object obj = c5991n62.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5991n62.Y;
                if (i != 0) {
                    LX2.c(obj);
                    if (((WW0) this.c).e()) {
                        return AbstractC8195vw.s("success", "message", "Ek post pehle se ho rahi hai — usko hone do ya cancel karo.", false);
                    }
                    Context context2 = MayaApplication.N;
                    context = MayaApplication.N;
                    if (context == null) {
                        return AbstractC8195vw.s("success", "message", "App abhi poori tarah chalu nahi hui — ek second baad dobara bolo.", false);
                    }
                    d = AbstractC6467p03.d(jSONObject.optString("platform", "instagram"));
                    C4278gG1 c4278gG1 = C4278gG1.h;
                    e = AbstractC4088fV2.e(d);
                    String obj2 = AbstractC1564Pa2.s0(jSONObject.optString("caption", "")).toString();
                    String obj3 = AbstractC1564Pa2.s0(jSONObject.optString("caption_style", "funny")).toString();
                    c5991n62.Q = this;
                    c5991n62.R = context;
                    c5991n62.S = d;
                    c5991n62.T = e;
                    c5991n62.U = obj2;
                    c5991n62.V = obj3;
                    c5991n62.Y = 1;
                    Object j = j(context, jSONObject, c5991n62);
                    if (j == enumC7579tT) {
                        return enumC7579tT;
                    }
                    do1 = this;
                    str = obj2;
                    str2 = obj3;
                    obj = j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str3 = c5991n62.V;
                    String str4 = c5991n62.U;
                    e = c5991n62.T;
                    d = c5991n62.S;
                    context = c5991n62.R;
                    do1 = c5991n62.Q;
                    LX2.c(obj);
                    str2 = str3;
                    str = str4;
                }
                String str5 = d;
                List list = e;
                abstractC6530pG1 = (AbstractC6530pG1) obj;
                if (!(abstractC6530pG1 instanceof C6030nG1)) {
                    C6030nG1 c6030nG1 = (C6030nG1) abstractC6530pG1;
                    String str6 = c6030nG1.a;
                    String str7 = c6030nG1.b;
                    JSONObject s = AbstractC8195vw.s("success", "message", str6, false);
                    if (str7 != null && !AbstractC2396Xa2.p(str7)) {
                        s.put("_reason", str7);
                    }
                    return s;
                }
                if (!(abstractC6530pG1 instanceof C6280oG1)) {
                    throw new RuntimeException();
                }
                C6280oG1 c6280oG1 = (C6280oG1) abstractC6530pG1;
                if (str.length() == 0) {
                    boolean z = c6280oG1.b instanceof C2774aG1;
                }
                IG1 ig1 = IG1.i;
                C7029rG1 c7029rG1 = c6280oG1.a;
                IG1 ig12 = IG1.i;
                if (ig12 != null) {
                    ig12.r();
                }
                IG1 ig13 = new IG1(context.getApplicationContext(), list, c7029rG1);
                Iterator it = ig13.d.iterator();
                while (it.hasNext()) {
                    C4780iG1 c4780iG1 = (C4780iG1) it.next();
                    ConcurrentHashMap concurrentHashMap = AbstractC5110ja2.a;
                    String str8 = c4780iG1.c;
                    C5780mG1 c5780mG1 = new C5780mG1(ig13, c4780iG1);
                    String b = AbstractC5110ja2.b(str8);
                    if (b.length() > 0) {
                        AbstractC5110ja2.a.put(b, c5780mG1);
                    }
                }
                IG1.i = ig13;
                File file = W5.a;
                W5.c("SOCIAL reel staged apps=" + list.size() + " mime=" + c7029rG1.c);
                WW0 ww0 = (WW0) do1.c;
                S5 s5 = ww0.a.C1;
                if (s5 == null) {
                    g = "Abhi session ready nahi hai — ek sec baad try karo.";
                } else if (s5.m()) {
                    g = "Ek task pehle se chal raha hai.";
                } else {
                    ww0.a.R1 = true;
                    MayaForegroundService mayaForegroundService = ww0.a;
                    KX2.d(mayaForegroundService.N, null, 0, new C11(mayaForegroundService, str5, str, str2, null), 3);
                    g = AbstractC1815Rl1.g("Theek hai — ", str5.equals("facebook") ? "Facebook reel" : str5.equals("both") ? "Instagram + Facebook reel" : "Instagram reel", " taiyaar kar rahi hoon, caption screen pe dikhega, confirm karna.");
                }
                if (((WW0) do1.c).e()) {
                    String str9 = c6280oG1.a.b;
                    String g2 = c6280oG1.b instanceof C2774aG1 ? AbstractC1815Rl1.g("Sabse nayi video '", str9, "'") : AbstractC1815Rl1.g("Video '", str9, "'");
                    String R = SK.R(list, " aur ", null, null, XD1.U, 30);
                    StringBuilder h = AbstractC8232w42.h(g2, " ki reel ", R, " ke liye taiyaar kar rahi hoon. Caption screen pe dikhega — user confirm karega tabhi video app ko dungi aur post karungi. Ye background me chalega aur nateeja main khud bataungi; tab tak ", R);
                    h.append(" me khud tap mat karna. User ko video ka naam batao.");
                    return AbstractC8195vw.s("success", "message", h.toString(), true);
                }
                IG1 ig14 = IG1.i;
                ig13.r();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", false);
                jSONObject2.put("message", g);
                return jSONObject2;
            }
        }
        c5991n62 = new C5991n62(this, cs);
        Object obj4 = c5991n62.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5991n62.Y;
        if (i != 0) {
        }
        String str52 = d;
        List list2 = e;
        abstractC6530pG1 = (AbstractC6530pG1) obj4;
        if (!(abstractC6530pG1 instanceof C6030nG1)) {
        }
    }

    public DO1(WW0 ww0) {
        this.a = 1;
        this.c = ww0;
        this.b = TK.m("post_to_social", "reel_editor");
        this.d = new AtomicBoolean(false);
    }
}
