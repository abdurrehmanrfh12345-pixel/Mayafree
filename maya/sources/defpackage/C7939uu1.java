package defpackage;

import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.SmsManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URLEncoder;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: uu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7939uu1 implements InterfaceC6659pm2 {
    public static final Set c = AbstractC7835uU1.h(EnumC5955my0.N, EnumC5955my0.O, EnumC5955my0.P);
    public static final Set d = AbstractC7835uU1.h(EnumC0342Dh.N, EnumC0342Dh.O, EnumC0342Dh.P, EnumC0342Dh.Q);
    public static final AtomicInteger e = new AtomicInteger(0);
    public final Context a;
    public final List b = TK.m("make_call", "set_call_sim", "send_sms", "find_contact", "open_app", "open_url", "browser_search", "install_app", "uninstall_app", "set_wallpaper", "storage_status", "licence_status", "check_maya_update");

    public C7939uu1(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (defpackage.AbstractC1144Kz1.a(r11) != defpackage.EnumC1040Jz1.S) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List q(MayaAccessibilityService mayaAccessibilityService, int i) {
        Integer num;
        String obj;
        ArrayList i2 = mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 3));
        ArrayList arrayList = new ArrayList();
        Iterator it = i2.iterator();
        while (true) {
            num = null;
            r4 = null;
            r4 = null;
            r4 = null;
            C0936Iz1 c0936Iz1 = null;
            if (!it.hasNext()) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
            CharSequence text = accessibilityNodeInfo.getText();
            if (text == null) {
                text = accessibilityNodeInfo.getContentDescription();
            }
            if (text != null && (obj = text.toString()) != null) {
                int i3 = 0;
                AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo;
                while (accessibilityNodeInfo2 != null && !accessibilityNodeInfo2.isClickable() && i3 < 3) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo2.getParent();
                    i3++;
                }
                if (accessibilityNodeInfo2 != null) {
                    if (!accessibilityNodeInfo2.isClickable()) {
                        accessibilityNodeInfo2 = null;
                    }
                    if (accessibilityNodeInfo2 != null) {
                        accessibilityNodeInfo = accessibilityNodeInfo2;
                    }
                }
                C1937Sq e2 = MayaAccessibilityService.e(accessibilityNodeInfo);
                if (e2 != null) {
                    c0936Iz1 = new C0936Iz1(e2.a, e2.b, e2.c, e2.d, obj);
                }
            }
            if (c0936Iz1 != null) {
                arrayList.add(c0936Iz1);
            }
        }
        C6534pH1 c6534pH1 = AbstractC1144Kz1.a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C0936Iz1 c0936Iz12 = (C0936Iz1) next;
            if (c0936Iz12.d - c0936Iz12.b >= i * 0.3f) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C0936Iz1 c0936Iz13 = (C0936Iz1) it3.next();
            C6534pH1 c6534pH12 = AbstractC1144Kz1.a;
            EnumC1040Jz1 a = AbstractC1144Kz1.a(c0936Iz13.a);
            C0832Hz1 c0832Hz1 = a != null ? new C0832Hz1(a, c0936Iz13) : null;
            if (c0832Hz1 != null) {
                arrayList3.add(c0832Hz1);
            }
        }
        Iterator it4 = arrayList3.iterator();
        if (it4.hasNext()) {
            Integer valueOf = Integer.valueOf(((C0832Hz1) it4.next()).b.c);
            loop4: while (true) {
                num = valueOf;
                while (it4.hasNext()) {
                    valueOf = Integer.valueOf(((C0832Hz1) it4.next()).b.c);
                    if (num.compareTo(valueOf) > 0) {
                        break;
                    }
                }
            }
        }
        if (num == null) {
            return H30.N;
        }
        int intValue = num.intValue();
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            C0936Iz1 c0936Iz14 = ((C0832Hz1) it5.next()).b;
            int i4 = c0936Iz14.c;
            if (i4 == intValue) {
                int i5 = c0936Iz14.e - i4;
                int i6 = i5 >= 1 ? i5 : 1;
                ArrayList arrayList4 = new ArrayList();
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    Object next2 = it6.next();
                    if (((C0832Hz1) next2).b.c - intValue < i6) {
                        arrayList4.add(next2);
                    }
                }
                return SK.k0(arrayList4, new C8403wl1(10));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object r(long j, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C5440ku1 c5440ku1;
        int i;
        long currentTimeMillis;
        if (cs instanceof C5440ku1) {
            C5440ku1 c5440ku12 = (C5440ku1) cs;
            int i2 = c5440ku12.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5440ku12.T = i2 - Integer.MIN_VALUE;
                c5440ku1 = c5440ku12;
                Object obj = c5440ku1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5440ku1.T;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis() + j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c5440ku1.R;
                    interfaceC0439Ef0 = c5440ku1.Q;
                    LX2.c(obj);
                }
                while (System.currentTimeMillis() < currentTimeMillis) {
                    Object a = interfaceC0439Ef0.a();
                    if (a != null) {
                        return a;
                    }
                    c5440ku1.Q = interfaceC0439Ef0;
                    c5440ku1.R = currentTimeMillis;
                    c5440ku1.T = 1;
                    if (AbstractC4040fJ2.d(300L, c5440ku1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return null;
            }
        }
        c5440ku1 = new DS(cs);
        Object obj2 = c5440ku1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5440ku1.T;
        if (i != 0) {
        }
        while (System.currentTimeMillis() < currentTimeMillis) {
        }
        return null;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("make_call"), C0573Fm2.a("set_call_sim"), C0573Fm2.a("send_sms"), C0573Fm2.a("find_contact"), C0573Fm2.a("open_app"), C0573Fm2.a("open_url"), C0573Fm2.a("browser_search"), C0573Fm2.a("install_app"), C0573Fm2.a("uninstall_app"), C0573Fm2.a("set_wallpaper"), C0573Fm2.a("storage_status"), C0573Fm2.a("licence_status"), C0573Fm2.a("check_maya_update"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x020f, code lost:
    
        if (r1.equals("home+lock") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0219, code lost:
    
        if (r1.equals("homescreen") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0293, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0223, code lost:
    
        if (r1.equals("lockscreen") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0283, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x022f, code lost:
    
        if (r1.equals("home and lock") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0239, code lost:
    
        if (r1.equals("main") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0242, code lost:
    
        if (r1.equals("lock") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x024b, code lost:
    
        if (r1.equals("home") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0254, code lost:
    
        if (r1.equals("dono") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x025d, code lost:
    
        if (r1.equals("both") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0266, code lost:
    
        if (r1.equals("all") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0272, code lost:
    
        if (r1.equals("") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0279, code lost:
    
        if (r1.equals("home screen") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0280, code lost:
    
        if (r1.equals("lock screen") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x028f, code lost:
    
        if (r1.equals("system") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0203, code lost:
    
        if (r1.equals("home,lock") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0269, code lost:
    
        r1 = 3;
     */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        String str2;
        String str3;
        String b;
        Integer num;
        int hashCode = str.hashCode();
        Context context = this.a;
        String str4 = null;
        switch (hashCode) {
            case -1957282400:
                if (str.equals("licence_status")) {
                    C4536hI0 r = C4536hI0.w.r(context);
                    EnumC4787iI0 enumC4787iI0 = (EnumC4787iI0) r.g.getValue();
                    EnumC2336Wl2 u = r.u();
                    C5197jw1 c5197jw1 = (C5197jw1) C1543Ov1.c.N.getValue();
                    long longValue = ((Number) MayaForegroundService.L6.N.getValue()).longValue();
                    AbstractC6829qS2 abstractC6829qS2 = c5197jw1.a;
                    ZoneId systemDefault = ZoneId.systemDefault();
                    EnumC4787iI0 enumC4787iI02 = EnumC4787iI0.P;
                    boolean z = enumC4787iI0 == enumC4787iI02;
                    switch (enumC4787iI0.ordinal()) {
                        case 0:
                            str2 = "Licence abhi check ho raha hai - server ka jawab aana baaki hai, thodi der me phir pucho.";
                            break;
                        case 1:
                            str2 = "Is phone pe koi licence activate nahi hai - free plan chal raha hai.";
                            break;
                        case 2:
                            int i = u == null ? -1 : BH0.a[u.ordinal()];
                            if (i != -1) {
                                if (i == 1) {
                                    str3 = "Pro Max.";
                                } else if (i == 2) {
                                    str3 = "Licensed (paid).";
                                } else if (i != 3) {
                                    throw new RuntimeException();
                                }
                                str2 = "Licence active hai, server se verified. Plan: ".concat(str3);
                                break;
                            }
                            str3 = "paid - Pro Max hai ya nahi, ye server ne is session me abhi nahi bataya.";
                            str2 = "Licence active hai, server se verified. Plan: ".concat(str3);
                        case 3:
                            str2 = "Licence key saved hai par server ne is phone ke liye use nahi maana (locked), isliye free plan chal raha hai. Wajah activate screen pe likhi hai.";
                            break;
                        case 4:
                            str2 = "Licence server tak abhi pahunch nahi pa rahi aur offline chhoot khatam ho gayi - internet chalu karke app ek baar kholo.";
                            break;
                        case 5:
                            str2 = "Is licence ya phone pe rok (suspended) lagi hai - support se baat karni hogi.";
                            break;
                        case 6:
                            str2 = "Ye app version purana ho gaya hai - pehle update chahiye, Upgrade screen pe Update dabao.";
                            break;
                        default:
                            throw new RuntimeException();
                    }
                    ArrayList o = TK.o(str2);
                    if (z) {
                        o.add("Licence ki expiry date ye phone nahi rakhta.");
                    }
                    C1855Rv1 c1855Rv1 = C1855Rv1.e;
                    if (z || !abstractC6829qS2.equals(c1855Rv1)) {
                        if (abstractC6829qS2.equals(c1855Rv1)) {
                            b = "Agentic plan is session me abhi check nahi hua, isliye uska haal pata nahi.";
                        } else if (abstractC6829qS2.equals(C1855Rv1.b)) {
                            StringBuilder sb = new StringBuilder();
                            C4195fw1 c4195fw1 = c5197jw1.b;
                            sb.append((c4195fw1 == null || !c4195fw1.f) ? "Agentic plan active hai" : "Agentic ka free trial chal raha hai");
                            if (c4195fw1 != null) {
                                long j = c4195fw1.a;
                                if (j > 0) {
                                    sb.append(", ");
                                    sb.append(Instant.ofEpochMilli(j).atZone(systemDefault).format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH)));
                                    sb.append(" tak");
                                }
                            }
                            if (c4195fw1 != null) {
                                sb.append(". Aaj ka budget ");
                                sb.append((int) c4195fw1.b);
                                sb.append("% use hua");
                            }
                            sb.append(".");
                            b = sb.toString();
                        } else {
                            b = AbstractC1751Qv1.b(abstractC6829qS2, systemDefault);
                            if (b == null) {
                                b = "Agentic plan ka haal abhi pata nahi.";
                            }
                        }
                        o.add(b);
                    }
                    if (enumC4787iI0 != enumC4787iI02) {
                        str4 = longValue > 0 ? AbstractC1815Rl1.f((longValue + 59999) / 60000, "Aaj ke free minute: lagbhag ", " minute bache hain.") : longValue == 0 ? "Aaj ke free minute khatam ho gaye - kal phir milenge." : "Aaj ke free minute kitne bache hain, ye abhi pata nahi chal raha.";
                    }
                    if (str4 != null) {
                        o.add(str4);
                    }
                    return AbstractC8195vw.s("success", "message", SK.R(o, " ", null, null, null, 62), true);
                }
                break;
            case -1531301275:
                if (str.equals("set_wallpaper")) {
                    String optString = jSONObject.optString("path");
                    String k = AbstractC8195vw.k("target", jSONObject);
                    String lowerCase = k != null ? k.toLowerCase(Locale.ROOT) : null;
                    String str5 = "";
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                    switch (lowerCase.hashCode()) {
                        case -887328209:
                            break;
                        case -459977471:
                            break;
                        case -328742195:
                            break;
                        case 0:
                            break;
                        case 96673:
                            break;
                        case 3029889:
                            break;
                        case 3089292:
                            break;
                        case 3208415:
                            break;
                        case 3327275:
                            break;
                        case 3343801:
                            break;
                        case 1308803061:
                            break;
                        case 1792850263:
                            break;
                        case 1797083659:
                            break;
                        case 2069952087:
                            break;
                        case 2070875608:
                            break;
                        default:
                            num = null;
                            break;
                    }
                    if (num == null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "target 'home', 'lock' ya 'both' hona chahiye.", false);
                        if (AbstractC2396Xa2.p("needs_input")) {
                            return s;
                        }
                        s.put("_reason", "needs_input");
                        return s;
                    }
                    int intValue = num.intValue();
                    String obj = AbstractC1564Pa2.s0(optString).toString();
                    if (obj.length() == 0) {
                        C1746Qu0 a = C1850Ru0.a.a();
                        String str6 = a != null ? a.a : null;
                        if (str6 != null) {
                            str5 = str6;
                        }
                    } else {
                        str5 = obj;
                    }
                    if (str5.length() != 0) {
                        return KX2.h(AbstractC7349sY.b, new C6440ou1(this, str5, intValue, intValue != 1 ? intValue != 2 ? "home aur lock screen dono" : "lock screen" : "home screen", null), cs);
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Wallpaper ke liye koi picture nahi hai: is session me maine koi picture nahi banayi aur path bhi nahi diya. Pehle generate_image se portrait picture banao (ya user se photo ka path lo), phir set_wallpaper chalao. Kuch set NAHI hua.", false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s2;
                    }
                    s2.put("_reason", "needs_input");
                    return s2;
                }
                break;
            case -903481446:
                if (str.equals("find_contact")) {
                    String string = jSONObject.getString("name");
                    if (RQ2.b(context, "android.permission.READ_CONTACTS") != 0) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Contacts ki permission band hai, isliye contact dhoondh NAHI paayi. User ko bolo: phone ki Settings > Apps > Maya > Permissions > Contacts > Allow.", false);
                        if (AbstractC2396Xa2.p("needs_permission")) {
                            return s3;
                        }
                        s3.put("_reason", "needs_permission");
                        return s3;
                    }
                    List k2 = AbstractC8824yR2.k(string, L03.o(context), 0.55f, C0892Io1.r0);
                    if (!k2.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Contacts matching '", string, "' (best first):\n", SK.R(SK.l0(k2, 8), "\n", null, null, C0892Io1.q0, 30)), true);
                    }
                    JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", string, "' naam ka koi contact nahi mila (milte-julte spelling bhi nahi). Kuch NAHI hua. User se ek line me poochho: \"Contact me naam kaise save hai? Ya number bol do.\""), false);
                    if (AbstractC2396Xa2.p("not_found")) {
                        return s4;
                    }
                    s4.put("_reason", "not_found");
                    return s4;
                }
                break;
            case -850404810:
                if (str.equals("storage_status")) {
                    return KX2.h(AbstractC7349sY.b, new C7189ru1(this, null), cs);
                }
                break;
            case -805334716:
                if (str.equals("uninstall_app")) {
                    String optString2 = jSONObject.optString("name");
                    if (AbstractC2396Xa2.p(optString2)) {
                        optString2 = jSONObject.optString("app");
                    }
                    return w(optString2, cs);
                }
                break;
            case -546354509:
                if (str.equals("set_call_sim")) {
                    return u(jSONObject.optString("sim"), cs);
                }
                break;
            case -504325460:
                if (str.equals("open_app")) {
                    String optString3 = jSONObject.optString("app");
                    if (AbstractC2396Xa2.p(optString3)) {
                        optString3 = jSONObject.optString("name");
                    }
                    return n(optString3, jSONObject.optString("package_name"), cs);
                }
                break;
            case -504306182:
                if (str.equals("open_url")) {
                    String string2 = jSONObject.getString("url");
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string2)).addFlags(268435456));
                    return AbstractC8195vw.s("success", "message", "Opened ".concat(string2), true);
                }
                break;
            case 38247957:
                if (str.equals("check_maya_update")) {
                    return f(cs);
                }
                break;
            case 591649439:
                if (str.equals("browser_search")) {
                    return d(jSONObject.optString("query"), jSONObject.optString("app"), cs);
                }
                break;
            case 1247787042:
                if (str.equals("send_sms")) {
                    String optString4 = jSONObject.optString("name_or_number");
                    if (AbstractC2396Xa2.p(optString4)) {
                        optString4 = jSONObject.optString("number");
                    }
                    return t(optString4, jSONObject.getString("message"), cs);
                }
                break;
            case 1265807887:
                if (str.equals("make_call")) {
                    String optString5 = jSONObject.optString("name_or_number");
                    if (AbstractC2396Xa2.p(optString5)) {
                        optString5 = jSONObject.optString("number");
                    }
                    return l(optString5, jSONObject.has("speaker") ? Boolean.valueOf(jSONObject.optBoolean("speaker", true)) : null, cs);
                }
                break;
            case 2143848829:
                if (str.equals("install_app")) {
                    String optString6 = jSONObject.optString("name");
                    if (AbstractC2396Xa2.p(optString6)) {
                        optString6 = jSONObject.optString("app");
                    }
                    return h(optString6, cs);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, String str2, CS cs) {
        C2055Tt1 c2055Tt1;
        int i;
        String obj;
        int ordinal;
        if (cs instanceof C2055Tt1) {
            c2055Tt1 = (C2055Tt1) cs;
            int i2 = c2055Tt1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2055Tt1.U = i2 - Integer.MIN_VALUE;
                Object obj2 = c2055Tt1.S;
                Object obj3 = EnumC7579tT.N;
                i = c2055Tt1.U;
                if (i != 0) {
                    LX2.c(obj2);
                    obj = AbstractC1564Pa2.s0(str).toString();
                    if (obj.length() == 0) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kya search karna hai? Batao.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/search?q=" + Uri.encode(obj)));
                    String lowerCase = AbstractC1564Pa2.s0(str2).toString().toLowerCase(Locale.ROOT);
                    List m = lowerCase.equals("chrome") ? TK.m(new Intent(intent).setPackage("com.android.chrome"), new Intent(intent)) : lowerCase.equals("google") ? TK.m(new Intent("android.intent.action.WEB_SEARCH").putExtra("query", obj).setPackage("com.google.android.googlequicksearchbox"), new Intent(intent)) : Collections.singletonList(new Intent(intent));
                    c2055Tt1.Q = str2;
                    c2055Tt1.R = obj;
                    c2055Tt1.U = 1;
                    obj2 = j(m, c2055Tt1);
                    if (obj2 == obj3) {
                        return obj3;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c2055Tt1.R;
                    str2 = c2055Tt1.Q;
                    LX2.c(obj2);
                }
                EnumC1431Nt1 enumC1431Nt1 = (EnumC1431Nt1) obj2;
                File file = W5.a;
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = "default";
                }
                W5.c("BROWSER search app=" + ((Object) str2) + " chars=" + obj.length() + " -> " + enumC1431Nt1);
                ordinal = enumC1431Nt1.ordinal();
                if (ordinal != 0) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", obj, "\" ke results screen pe khul gaye."), true);
                }
                if (ordinal == 1) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Search kholne ko bheja, par screen pe browser aata nahi dikha (Android ne background se kholna rok diya ho sakta hai). User se kaho screen dekh le.", false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s2;
                    }
                    s2.put("_reason", "error");
                    return s2;
                }
                if (ordinal != 2) {
                    throw new RuntimeException();
                }
                JSONObject s3 = AbstractC8195vw.s("success", "message", "Is phone pe koi browser nahi khula.", false);
                if (AbstractC2396Xa2.p("not_found")) {
                    return s3;
                }
                s3.put("_reason", "not_found");
                return s3;
            }
        }
        c2055Tt1 = new C2055Tt1(this, cs);
        Object obj22 = c2055Tt1.S;
        Object obj32 = EnumC7579tT.N;
        i = c2055Tt1.U;
        if (i != 0) {
        }
        EnumC1431Nt1 enumC1431Nt12 = (EnumC1431Nt1) obj22;
        File file2 = W5.a;
        if (AbstractC2396Xa2.p(str2)) {
        }
        W5.c("BROWSER search app=" + ((Object) str2) + " chars=" + obj.length() + " -> " + enumC1431Nt12);
        ordinal = enumC1431Nt12.ordinal();
        if (ordinal != 0) {
        }
    }

    public final List e() {
        H30 h30 = H30.N;
        try {
            TelecomManager telecomManager = (TelecomManager) this.a.getSystemService(TelecomManager.class);
            List<PhoneAccountHandle> callCapablePhoneAccounts = telecomManager != null ? telecomManager.getCallCapablePhoneAccounts() : null;
            return callCapablePhoneAccounts == null ? h30 : callCapablePhoneAccounts;
        } catch (SecurityException unused) {
            return h30;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        C2159Ut1 c2159Ut1;
        int i;
        String str;
        C7939uu1 c7939uu1;
        Object rk1;
        C2360Wr2 c2360Wr2;
        String str2;
        JZ jz;
        int i2;
        C0905Ir2 c0905Ir2;
        String str3;
        C1727Qp1 c1727Qp1;
        String str4;
        JSONObject s;
        if (cs instanceof C2159Ut1) {
            c2159Ut1 = (C2159Ut1) cs;
            int i3 = c2159Ut1.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2159Ut1.U = i3 - Integer.MIN_VALUE;
                Object obj = c2159Ut1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2159Ut1.U;
                if (i != 0) {
                    LX2.c(obj);
                    str = "5.2.67 (256)";
                    try {
                        C4536hI0 r = C4536hI0.w.r(this.a);
                        c2159Ut1.Q = this;
                        c2159Ut1.R = "5.2.67 (256)";
                        c2159Ut1.U = 1;
                        obj = r.b.k(c2159Ut1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c7939uu1 = this;
                    } catch (Throwable th) {
                        th = th;
                        c7939uu1 = this;
                        rk1 = new RK1(th);
                        Object obj2 = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                        }
                        if (((Boolean) rk1).booleanValue()) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2360Wr2 = (C2360Wr2) c2159Ut1.R;
                        str2 = (String) c2159Ut1.Q;
                        LX2.c(obj);
                        C0801Hr2 c0801Hr2 = (C0801Hr2) obj;
                        jz = (JZ) c2360Wr2.f.getValue();
                        if (jz instanceof HZ) {
                            i2 = jz instanceof DZ ? true : TX2.b(jz, IZ.a) ? 2 : 1;
                        } else {
                            i2 = 3;
                        }
                        boolean z = c2360Wr2.k;
                        c0905Ir2 = c0801Hr2 == null ? new C0905Ir2(c0801Hr2.b, c0801Hr2.a, c0801Hr2.f) : null;
                        if (c0905Ir2 != null) {
                            c1727Qp1 = z ? new C1727Qp1(Boolean.TRUE, AbstractC1815Rl1.g("Maya latest version pe hai: ", str2, ". Koi naya update nahi hai.")) : new C1727Qp1(Boolean.FALSE, AbstractC1815Rl1.g("Update server se abhi jawab nahi mila (internet?) - naya version hai ya nahi, abhi pata nahi. Abhi ka version ", str2, " hai."));
                        } else {
                            String str5 = z ? "" : "Server se abhi taaza jawab nahi aaya, par pehle ki jaankari se: ";
                            String str6 = c0905Ir2.a;
                            if (AbstractC2396Xa2.p(str6)) {
                                str6 = String.valueOf(c0905Ir2.b);
                            }
                            String str7 = c0905Ir2.c ? " Ye zaroori update hai." : "";
                            StringBuilder sb = new StringBuilder();
                            sb.append(str5);
                            sb.append("Naya version aaya hai: ");
                            sb.append((Object) str6);
                            sb.append(" (abhi ");
                            sb.append(str2);
                            String g = AbstractC6454oy.g(sb, " hai).", str7);
                            int C = AbstractC8195vw.C(i2);
                            if (C == 0) {
                                str3 = " Upgrade screen pe Update dabao.";
                            } else if (C == 1) {
                                str3 = " Background me download ho raha hai; ho jaane pe notification aayega, tab Install dabana.";
                            } else {
                                if (C != 2) {
                                    throw new RuntimeException();
                                }
                                str3 = " Download ho chuka hai - notification ya Upgrade screen pe Install dabao.";
                            }
                            c1727Qp1 = new C1727Qp1(Boolean.TRUE, AbstractC3830eU.j(g, str3, " Main khud install nahi karti - Install ka button user hi dabata hai."));
                        }
                        boolean booleanValue = ((Boolean) c1727Qp1.N).booleanValue();
                        String str8 = (String) c1727Qp1.O;
                        str4 = booleanValue ? null : "unreachable";
                        s = AbstractC8195vw.s("success", "message", str8, booleanValue);
                        if (str4 != null && !AbstractC2396Xa2.p(str4)) {
                            s.put("_reason", str4);
                        }
                        return s;
                    }
                    str = (String) c2159Ut1.R;
                    c7939uu1 = (C7939uu1) c2159Ut1.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        rk1 = new RK1(th);
                        Object obj22 = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                        }
                        if (((Boolean) rk1).booleanValue()) {
                        }
                    }
                }
                rk1 = Boolean.valueOf(!AbstractC2396Xa2.p((CharSequence) obj));
                Object obj222 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj222;
                }
                if (((Boolean) rk1).booleanValue()) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Update ka check licence key ke saath hota hai, aur is phone pe key activate nahi hai - isliye check nahi kar sakti. Abhi ka version ", str, " hai."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s2.put("_reason", "needs_input");
                    }
                    return s2;
                }
                C2360Wr2 q = C2360Wr2.m.q(c7939uu1.a);
                LV lv = AbstractC7349sY.b;
                C2263Vt1 c2263Vt1 = new C2263Vt1(q, null);
                c2159Ut1.Q = str;
                c2159Ut1.R = q;
                c2159Ut1.U = 2;
                Object h = KX2.h(lv, c2263Vt1, c2159Ut1);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                c2360Wr2 = q;
                obj = h;
                str2 = str;
                C0801Hr2 c0801Hr22 = (C0801Hr2) obj;
                jz = (JZ) c2360Wr2.f.getValue();
                if (jz instanceof HZ) {
                }
                boolean z2 = c2360Wr2.k;
                if (c0801Hr22 == null) {
                }
                if (c0905Ir2 != null) {
                }
                boolean booleanValue2 = ((Boolean) c1727Qp1.N).booleanValue();
                String str82 = (String) c1727Qp1.O;
                if (booleanValue2) {
                }
                s = AbstractC8195vw.s("success", "message", str82, booleanValue2);
                if (str4 != null) {
                    s.put("_reason", str4);
                }
                return s;
            }
        }
        c2159Ut1 = new C2159Ut1(this, cs);
        Object obj3 = c2159Ut1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2159Ut1.U;
        if (i != 0) {
        }
        rk1 = Boolean.valueOf(!AbstractC2396Xa2.p((CharSequence) obj3));
        Object obj2222 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        if (((Boolean) rk1).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0105 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #3 {all -> 0x0037, blocks: (B:12:0x0032, B:13:0x0101, B:15:0x0105), top: B:11:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(SmsManager smsManager, String str, ArrayList arrayList, CS cs) {
        C2367Wt1 c2367Wt1;
        Object obj;
        int i;
        SmsManager smsManager2;
        String str2;
        ArrayList arrayList2;
        C7939uu1 c7939uu1;
        Context context;
        C2575Yt1 c2575Yt1;
        Object obj2;
        if (cs instanceof C2367Wt1) {
            c2367Wt1 = (C2367Wt1) cs;
            int i2 = c2367Wt1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2367Wt1.W = i2 - Integer.MIN_VALUE;
                obj = c2367Wt1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2367Wt1.W;
                if (i != 0) {
                    LX2.c(obj);
                    ConcurrentHashMap concurrentHashMap = NT1.a;
                    c2367Wt1.Q = this;
                    c2367Wt1.R = smsManager;
                    c2367Wt1.S = str;
                    c2367Wt1.T = arrayList;
                    c2367Wt1.W = 1;
                    Boolean e2 = NT1.e(c2367Wt1);
                    if (e2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    smsManager2 = smsManager;
                    str2 = str;
                    arrayList2 = arrayList;
                    obj = e2;
                    c7939uu1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2575Yt1 = (C2575Yt1) c2367Wt1.S;
                        context = (Context) c2367Wt1.R;
                        try {
                            LX2.c(obj);
                            obj2 = (AbstractC1847Rt1) obj;
                            if (obj2 == null) {
                                obj2 = C1639Pt1.c;
                            }
                            try {
                                context.unregisterReceiver(c2575Yt1);
                            } catch (Throwable unused) {
                            }
                            return obj2;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                context.unregisterReceiver(c2575Yt1);
                            } catch (Throwable unused2) {
                            }
                            throw th;
                        }
                    }
                    ArrayList arrayList3 = c2367Wt1.T;
                    String str3 = (String) c2367Wt1.S;
                    SmsManager smsManager3 = (SmsManager) c2367Wt1.R;
                    C7939uu1 c7939uu12 = c2367Wt1.Q;
                    LX2.c(obj);
                    arrayList2 = arrayList3;
                    str2 = str3;
                    c7939uu1 = c7939uu12;
                    smsManager2 = smsManager3;
                }
                if (((Boolean) obj).booleanValue()) {
                    return C1639Pt1.b;
                }
                Context applicationContext = c7939uu1.a.getApplicationContext();
                String j = AbstractC4244g8.j("com.getmaya.android.SMS_SENT.", e.incrementAndGet());
                NL a = AbstractC6717q03.a();
                C2575Yt1 c2575Yt12 = new C2575Yt1(a, new AtomicInteger(arrayList2.size()));
                try {
                    RQ2.d(applicationContext, c2575Yt12, new IntentFilter(j));
                    ArrayList<PendingIntent> arrayList4 = new ArrayList<>(arrayList2.size());
                    int size = arrayList2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        arrayList4.add(PendingIntent.getBroadcast(applicationContext, i3, new Intent(j).setPackage(applicationContext.getPackageName()).putExtra("part", i3), 201326592));
                    }
                    smsManager2.sendMultipartTextMessage(str2, null, arrayList2, arrayList4, null);
                    try {
                        C2471Xt1 c2471Xt1 = new C2471Xt1(a, null);
                        c2367Wt1.Q = c7939uu1;
                        c2367Wt1.R = applicationContext;
                        c2367Wt1.S = c2575Yt12;
                        c2367Wt1.T = null;
                        c2367Wt1.W = 2;
                        obj = AbstractC6067nP2.e(15000L, c2471Xt1, c2367Wt1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        context = applicationContext;
                        c2575Yt1 = c2575Yt12;
                        obj2 = (AbstractC1847Rt1) obj;
                        if (obj2 == null) {
                        }
                        context.unregisterReceiver(c2575Yt1);
                        return obj2;
                    } catch (Throwable th2) {
                        th = th2;
                        context = applicationContext;
                        c2575Yt1 = c2575Yt12;
                        context.unregisterReceiver(c2575Yt1);
                        throw th;
                    }
                } catch (Exception e3) {
                    try {
                        applicationContext.unregisterReceiver(c2575Yt12);
                    } catch (Throwable unused3) {
                    }
                    String message = e3.getMessage();
                    if (message == null) {
                        message = e3.getClass().getSimpleName();
                    }
                    return new C1743Qt1(message);
                }
            }
        }
        c2367Wt1 = new C2367Wt1(this, cs);
        obj = c2367Wt1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2367Wt1.W;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, CS cs) {
        C2679Zt1 c2679Zt1;
        int i;
        String a;
        C7939uu1 c7939uu1;
        AbstractC6455oy0 abstractC6455oy0;
        boolean z;
        String lowerCase;
        String str2;
        C6705py0 c6705py0;
        C6705py0 c6705py02;
        C6705py0 c6705py03;
        JSONObject jSONObject;
        String str3;
        if (cs instanceof C2679Zt1) {
            c2679Zt1 = (C2679Zt1) cs;
            int i2 = c2679Zt1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2679Zt1.U = i2 - Integer.MIN_VALUE;
                Object obj = c2679Zt1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2679Zt1.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kaunsa app install karna hai? Naam batao.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    a = AbstractC7110ra2.a(str);
                    c2679Zt1.Q = this;
                    c2679Zt1.R = a;
                    c2679Zt1.U = 1;
                    obj = i(a, c2679Zt1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7939uu1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    a = c2679Zt1.R;
                    c7939uu1 = c2679Zt1.Q;
                    LX2.c(obj);
                }
                abstractC6455oy0 = (AbstractC6455oy0) obj;
                File file = W5.a;
                z = abstractC6455oy0 instanceof C6205ny0;
                if (!z) {
                    lowerCase = "your_tap why=".concat(((C6205ny0) abstractC6455oy0).a.name().toLowerCase(Locale.ROOT));
                } else if (abstractC6455oy0 instanceof C5705ly0) {
                    C5705ly0 c5705ly0 = (C5705ly0) abstractC6455oy0;
                    lowerCase = "pressed downloading=" + c5705ly0.a + " open=" + c5705ly0.b;
                } else {
                    lowerCase = abstractC6455oy0.getClass().getSimpleName().toLowerCase(Locale.ROOT);
                }
                YK1.d("STORE outcome=", lowerCase);
                if (z) {
                    if (c.contains(((C6205ny0) abstractC6455oy0).a)) {
                        C3707e c3707e = C3707e.a;
                        str2 = C3707e.e(c7939uu1.a);
                        if (abstractC6455oy0 instanceof C4953iy0) {
                            c6705py0 = new C6705py0(AbstractC6454oy.g(new StringBuilder("'"), ((C4953iy0) abstractC6455oy0).a, "' install ho gaya - phone ki app list me aa gaya hai (check kiya). Kholna ho to open_app_by_name."), null, true);
                        } else if (abstractC6455oy0 instanceof C4453gy0) {
                            C4453gy0 c4453gy0 = (C4453gy0) abstractC6455oy0;
                            c6705py0 = new C6705py0(AbstractC5894mj.n(new StringBuilder("'"), c4453gy0.a, "' is phone pe pehle se installed hai - install karne ki zarurat nahi.", c4453gy0.b ? " Iska update aaya hua hai (Play Store pe Update dikh raha hai)." : "", " Kholna ho to open_app_by_name."), "nothing_to_do", true);
                        } else {
                            if (abstractC6455oy0 instanceof C5705ly0) {
                                C5705ly0 c5705ly02 = (C5705ly0) abstractC6455oy0;
                                c6705py02 = new C6705py0(c5705ly02.b ? AbstractC1815Rl1.g("'", a, "' ka Install daba diya aur Play Store ab Open dikha raha hai, par phone ki app list me ye abhi nahi dikha - 'ho gaya' pakka mat bolo, user se kaho ek baar dekh le.") : c5705ly02.a ? AbstractC1815Rl1.g("'", a, "' ka Install daba diya, download chal raha hai - phone pe abhi tak install NAHI hua. User ko yahi bolo. Thodi der baad wo pooche to install_app dobara chalao, tab pakka bataungi. 'Install ho gaya' mat bolna.") : AbstractC1815Rl1.g("'", a, "' ka Install daba diya, par Play Store ne abhi tak confirm nahi kiya - user screen dekh le (koi sawaal, sign-in ya account ka page to nahi aaya?). 'Install ho gaya' mat bolna."), "unverified", true);
                            } else {
                                if (abstractC6455oy0 instanceof C4704hy0) {
                                    c6705py02 = new C6705py0(AbstractC5894mj.n(AbstractC8195vw.o("CONFIRM_REQUIRED - Play Store me '", a, "' ", ((C4704hy0) abstractC6455oy0).a ? "khol diya" : "kholne ko bheja", ", Install abhi NAHI dabaya: user ke shabdon me install/download ya is app ka naam nahi tha. User se chhota sa poochho \""), a, " install kar dun?\" aur uske 'haan' ke baad install_app (name='", a, "') dobara chalao - tab main khud Install daba ke phone pe check karungi. 'Install ho gaya' mat bolna."), "unverified", true);
                                } else {
                                    if (z) {
                                        C6205ny0 c6205ny0 = (C6205ny0) abstractC6455oy0;
                                        int ordinal = c6205ny0.a.ordinal();
                                        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
                                            String str4 = c6205ny0.b ? "khol diya" : "kholne ko bheja";
                                            if (AbstractC2396Xa2.p(str2)) {
                                                str2 = "Accessibility service nahi chal rahi.";
                                            }
                                            StringBuilder o = AbstractC8195vw.o("Play Store me '", a, "' ", str4, ", par Install main khud nahi daba sakti: ");
                                            o.append((Object) str2);
                                            o.append(" Tab tak user khud Install dabaye. 'Install ho gaya' mat bolna.");
                                            c6705py03 = new C6705py0(o.toString(), "needs_permission", false);
                                        } else if (ordinal == 3) {
                                            c6705py03 = new C6705py0(AbstractC1815Rl1.g("Play Store me '", a, "' kholne ko bheja, par wo screen pe saamne aata nahi dikha (phone lock, ya Android ne background se kholna roka) - maine kuch nahi dabaya. User screen dekhe; Play Store khula ho to wahin Install dabaye. 'Install ho gaya' mat bolna."), "unverified", true);
                                        } else if (ordinal == 4) {
                                            c6705py03 = new C6705py0(AbstractC1815Rl1.g("Play Store me '", a, "' ka page khula hai, par mujhe uska apna Install button pakka nahi dikha (sign-in, 'is device ke liye nahi', ya naya layout ho sakta hai) - maine kuch nahi dabaya. User screen dekh ke bataye ya khud Install dabaye. 'Install ho gaya' mat bolna."), "unverified", true);
                                        } else {
                                            if (ordinal != 5) {
                                                throw new RuntimeException();
                                            }
                                            c6705py03 = new C6705py0(AbstractC1815Rl1.g("Play Store me '", a, "' ka page khula hai aur Install dikh raha hai, par mera dabana laga nahi - user khud Install dabaye. 'Install ho gaya' mat bolna."), "unverified", true);
                                        }
                                    } else if (abstractC6455oy0.equals(C5204jy0.a)) {
                                        c6705py03 = new C6705py0(AbstractC1815Rl1.g("Play Store ki list me '", a, "' naam ka app nahi dikha - naam galat suna ho sakta hai, ya ye app Play Store pe hai hi nahi. Maine kuch install NAHI kiya. Search ki list screen pe khuli hai: user se sahi naam pucho (ya wo list me dekh ke bataye), phir us naam se install_app dobara."), "not_found", false);
                                    } else if (abstractC6455oy0 instanceof C5455ky0) {
                                        c6705py02 = new C6705py0(AbstractC6454oy.g(AbstractC8232w42.g("'", a, "' paid app hai ("), ((C5455ky0) abstractC6455oy0).a, ") - kharidna user khud kare. Maine kuch nahi dabaya."), "blocked_by_policy", false);
                                    } else {
                                        if (!abstractC6455oy0.equals(C5204jy0.b)) {
                                            throw new RuntimeException();
                                        }
                                        c6705py0 = new C6705py0("Is phone pe Play Store ya browser nahi khul paya.", "blocked_by_os", false);
                                    }
                                    c6705py0 = c6705py03;
                                }
                            }
                            c6705py0 = c6705py02;
                        }
                        jSONObject = new JSONObject();
                        jSONObject.put("success", c6705py0.a);
                        jSONObject.put("message", c6705py0.b);
                        str3 = c6705py0.c;
                        if (str3 != null && !AbstractC2396Xa2.p(str3)) {
                            jSONObject.put("_reason", str3);
                        }
                        return jSONObject;
                    }
                }
                str2 = "";
                if (abstractC6455oy0 instanceof C4953iy0) {
                }
                jSONObject = new JSONObject();
                jSONObject.put("success", c6705py0.a);
                jSONObject.put("message", c6705py0.b);
                str3 = c6705py0.c;
                if (str3 != null) {
                    jSONObject.put("_reason", str3);
                }
                return jSONObject;
            }
        }
        c2679Zt1 = new C2679Zt1(this, cs);
        Object obj2 = c2679Zt1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2679Zt1.U;
        if (i != 0) {
        }
        abstractC6455oy0 = (AbstractC6455oy0) obj2;
        File file2 = W5.a;
        z = abstractC6455oy0 instanceof C6205ny0;
        if (!z) {
        }
        YK1.d("STORE outcome=", lowerCase);
        if (z) {
        }
        str2 = "";
        if (abstractC6455oy0 instanceof C4953iy0) {
        }
        jSONObject = new JSONObject();
        jSONObject.put("success", c6705py0.a);
        jSONObject.put("message", c6705py0.b);
        str3 = c6705py0.c;
        if (str3 != null) {
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [uu1, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, CS cs) {
        C2934au1 c2934au1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C7939uu1 c7939uu1;
        AbstractC0550Fh abstractC0550Fh;
        C7939uu1 c7939uu12;
        String str2;
        EnumC1431Nt1 enumC1431Nt1;
        char c2;
        boolean z;
        C6955qy0 c6955qy0;
        int i2;
        MayaAccessibilityService mayaAccessibilityService;
        ?? r1;
        String str3 = str;
        if (cs instanceof C2934au1) {
            c2934au1 = (C2934au1) cs;
            int i3 = c2934au1.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2934au1.V = i3 - Integer.MIN_VALUE;
                obj = c2934au1.T;
                enumC7579tT = EnumC7579tT.N;
                i = c2934au1.V;
                if (i != 0) {
                    LX2.c(obj);
                    C2876ag q = C2876ag.i.q(this.a);
                    c2934au1.Q = this;
                    c2934au1.R = str3;
                    c2934au1.V = 1;
                    obj = q.f(str3, c2934au1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7939uu1 = this;
                } else if (i == 1) {
                    str3 = c2934au1.R;
                    c7939uu1 = c2934au1.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                LX2.c(obj);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i4 = c2934au1.S;
                        str2 = c2934au1.R;
                        c7939uu12 = c2934au1.Q;
                        LX2.c(obj);
                        z = false;
                        i2 = i4;
                        mayaAccessibilityService = (MayaAccessibilityService) obj;
                        if (mayaAccessibilityService != null) {
                            C3707e c3707e = C3707e.a;
                            int ordinal = C3707e.l(c7939uu12.a).ordinal();
                            EnumC5955my0 enumC5955my0 = ordinal != 2 ? ordinal != 3 ? EnumC5955my0.P : EnumC5955my0.N : EnumC5955my0.O;
                            if (i2 != 0) {
                                z = true;
                            }
                            return new C6205ny0(enumC5955my0, z);
                        }
                        if (i2 != 0) {
                            r1 = 0;
                            z = true;
                        } else {
                            r1 = 0;
                        }
                        c2934au1.Q = r1;
                        c2934au1.R = r1;
                        c2934au1.V = 4;
                        obj = c7939uu12.p(mayaAccessibilityService, str2, z, c2934au1);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    str3 = c2934au1.R;
                    c7939uu1 = c2934au1.Q;
                    LX2.c(obj);
                    c7939uu12 = c7939uu1;
                    str2 = str3;
                    enumC1431Nt1 = (EnumC1431Nt1) obj;
                    if (enumC1431Nt1 == EnumC1431Nt1.P) {
                        return C5204jy0.b;
                    }
                    ?? r12 = enumC1431Nt1 == EnumC1431Nt1.N ? 1 : 0;
                    String c3 = C8266wD0.c(3, 0L);
                    List list = AbstractC4202fy0.a;
                    ArrayList b = C8266wD0.b(3, 0L);
                    String obj2 = c3 != null ? AbstractC1564Pa2.s0(c3).toString() : null;
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    if (obj2.length() != 0 && !AbstractC4202fy0.d(obj2).isEmpty()) {
                        if (!AbstractC4202fy0.a(obj2, str2)) {
                            if (!b.isEmpty()) {
                                Iterator it = b.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC4202fy0.a((String) it.next(), str2)) {
                                    }
                                }
                            }
                            c2 = 2;
                        }
                        c2 = 1;
                        break;
                    }
                    c2 = 3;
                    long j = AbstractC0389Ds2.a.get();
                    if (c2 == 2) {
                        long currentTimeMillis = System.currentTimeMillis();
                        C6955qy0 c6955qy02 = LX2.a;
                        if (c6955qy02 != null && TX2.b(c6955qy02.a, AbstractC2396Xa2.s(AbstractC7110ra2.b(AbstractC7110ra2.a(str2)), " ", "", false)) && j > c6955qy02.b && currentTimeMillis - c6955qy02.c <= 180000) {
                            List list2 = AbstractC4202fy0.a;
                            if (c3 == null) {
                                c3 = "";
                            }
                            ArrayList d2 = AbstractC4202fy0.d(c3);
                            if (!d2.isEmpty()) {
                                Iterator it2 = d2.iterator();
                                while (it2.hasNext()) {
                                    if (AbstractC4202fy0.c.contains((String) it2.next())) {
                                    }
                                }
                            }
                            W5.c("STORE install confirmed by the user's answer");
                            c6955qy0 = null;
                            z = false;
                        }
                        LX2.a = new C6955qy0(j, System.currentTimeMillis(), AbstractC2396Xa2.s(AbstractC7110ra2.b(AbstractC7110ra2.a(str2)), " ", "", false));
                        W5.c("STORE install not asked in the user's words - store opened, asking first");
                        return new C4704hy0(r12);
                    }
                    z = false;
                    c6955qy0 = null;
                    LX2.a = c6955qy0;
                    C3707e c3707e2 = C3707e.a;
                    c2934au1.Q = c7939uu12;
                    c2934au1.R = str2;
                    c2934au1.S = r12;
                    c2934au1.V = 3;
                    obj = C3707e.a.a(2500L, c2934au1);
                    i2 = r12;
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService = (MayaAccessibilityService) obj;
                    if (mayaAccessibilityService != null) {
                    }
                }
                abstractC0550Fh = (AbstractC0550Fh) obj;
                if (abstractC0550Fh instanceof C0238Ch) {
                    C0238Ch c0238Ch = (C0238Ch) abstractC0550Fh;
                    if (d.contains(c0238Ch.b)) {
                        return new C4453gy0(c0238Ch.a.b, false);
                    }
                }
                Uri parse = Uri.parse("market://search?q=" + URLEncoder.encode(AbstractC1564Pa2.s0(str3).toString(), "UTF-8") + "&c=apps");
                List m = TK.m(new Intent("android.intent.action.VIEW", parse).setPackage("com.android.vending"), new Intent("android.intent.action.VIEW", parse), new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=" + URLEncoder.encode(AbstractC1564Pa2.s0(str3).toString(), "UTF-8") + "&c=apps")));
                c2934au1.Q = c7939uu1;
                c2934au1.R = str3;
                c2934au1.V = 2;
                obj = c7939uu1.j(m, c2934au1);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c7939uu12 = c7939uu1;
                str2 = str3;
                enumC1431Nt1 = (EnumC1431Nt1) obj;
                if (enumC1431Nt1 == EnumC1431Nt1.P) {
                }
            }
        }
        c2934au1 = new C2934au1(this, cs);
        obj = c2934au1.T;
        enumC7579tT = EnumC7579tT.N;
        i = c2934au1.V;
        if (i != 0) {
        }
        abstractC0550Fh = (AbstractC0550Fh) obj;
        if (abstractC0550Fh instanceof C0238Ch) {
        }
        Uri parse2 = Uri.parse("market://search?q=" + URLEncoder.encode(AbstractC1564Pa2.s0(str3).toString(), "UTF-8") + "&c=apps");
        List m2 = TK.m(new Intent("android.intent.action.VIEW", parse2).setPackage("com.android.vending"), new Intent("android.intent.action.VIEW", parse2), new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=" + URLEncoder.encode(AbstractC1564Pa2.s0(str3).toString(), "UTF-8") + "&c=apps")));
        c2934au1.Q = c7939uu1;
        c2934au1.R = str3;
        c2934au1.V = 2;
        obj = c7939uu1.j(m2, c2934au1);
        if (obj == enumC7579tT) {
        }
        c7939uu12 = c7939uu1;
        str2 = str3;
        enumC1431Nt1 = (EnumC1431Nt1) obj;
        if (enumC1431Nt1 == EnumC1431Nt1.P) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum j(List list, CS cs) {
        C3185bu1 c3185bu1;
        int i;
        MayaAccessibilityService mayaAccessibilityService;
        long elapsedRealtime;
        String str;
        if (cs instanceof C3185bu1) {
            c3185bu1 = (C3185bu1) cs;
            int i2 = c3185bu1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3185bu1.V = i2 - Integer.MIN_VALUE;
                Object obj = c3185bu1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3185bu1.V;
                EnumC1431Nt1 enumC1431Nt1 = EnumC1431Nt1.O;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                    String k = mayaAccessibilityService3 != null ? mayaAccessibilityService3.k() : null;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            try {
                                this.a.startActivity(((Intent) it.next()).addFlags(268435456));
                                C3707e c3707e2 = C3707e.a;
                                MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                                mayaAccessibilityService = MayaAccessibilityService.U;
                                if (mayaAccessibilityService == null) {
                                    return enumC1431Nt1;
                                }
                                elapsedRealtime = SystemClock.elapsedRealtime() + 3000;
                                str = k;
                            } catch (ActivityNotFoundException | SecurityException unused) {
                            }
                        }
                    }
                    return EnumC1431Nt1.P;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                elapsedRealtime = c3185bu1.S;
                mayaAccessibilityService = c3185bu1.R;
                str = c3185bu1.Q;
                LX2.c(obj);
                while (SystemClock.elapsedRealtime() < elapsedRealtime) {
                    String k2 = mayaAccessibilityService.k();
                    if (k2 != null && !k2.equals(str)) {
                        return EnumC1431Nt1.N;
                    }
                    c3185bu1.Q = str;
                    c3185bu1.R = mayaAccessibilityService;
                    c3185bu1.S = elapsedRealtime;
                    c3185bu1.V = 1;
                    if (AbstractC4040fJ2.d(150L, c3185bu1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return enumC1431Nt1;
            }
        }
        c3185bu1 = new C3185bu1(this, cs);
        Object obj2 = c3185bu1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3185bu1.V;
        EnumC1431Nt1 enumC1431Nt12 = EnumC1431Nt1.O;
        if (i != 0) {
        }
        while (SystemClock.elapsedRealtime() < elapsedRealtime) {
        }
        return enumC1431Nt12;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, CS cs) {
        C3435cu1 c3435cu1;
        int i;
        String str2;
        String str3;
        String str4;
        JSONObject b;
        String str5;
        if (cs instanceof C3435cu1) {
            c3435cu1 = (C3435cu1) cs;
            int i2 = c3435cu1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3435cu1.U = i2 - Integer.MIN_VALUE;
                Object obj = c3435cu1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3435cu1.U;
                if (i != 0) {
                    LX2.c(obj);
                    Context context = this.a;
                    if (context.getPackageManager().getLaunchIntentForPackage(str) == null) {
                        return null;
                    }
                    try {
                        str2 = context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0)).toString();
                    } catch (Exception unused) {
                        str2 = str;
                    }
                    C6382og c6382og = C6382og.a;
                    c3435cu1.Q = str;
                    c3435cu1.R = str2;
                    c3435cu1.U = 1;
                    obj = c6382og.b(context, str, str2, c3435cu1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = str;
                    str4 = str2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str4 = c3435cu1.R;
                    str3 = c3435cu1.Q;
                    LX2.c(obj);
                }
                b = BT2.b((AbstractC5632lg) obj, str4);
                str5 = !str3.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : "";
                if (str5.length() > 0 && b.optBoolean("success")) {
                    b.put("message", b.optString("message") + str5);
                }
                return b;
            }
        }
        c3435cu1 = new C3435cu1(this, cs);
        Object obj2 = c3435cu1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3435cu1.U;
        if (i != 0) {
        }
        b = BT2.b((AbstractC5632lg) obj2, str4);
        if (!str3.equals("com.android.vending")) {
        }
        if (str5.length() > 0) {
            b.put("message", b.optString("message") + str5);
        }
        return b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d4, code lost:
    
        if (r5 != null) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0219 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r4v9, types: [UG1] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, Boolean bool, CS cs) {
        C3936eu1 c3936eu1;
        int i;
        String str2;
        Intent addFlags;
        ?? obj;
        C7939uu1 c7939uu1;
        Boolean bool2;
        String str3;
        UG1 ug1;
        String str4;
        String str5;
        int intValue;
        PhoneAccountHandle phoneAccountHandle;
        SubscriptionInfo subscriptionInfo;
        PhoneAccountHandle phoneAccountHandle2;
        SubscriptionInfo subscriptionInfo2;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        Object obj2;
        if (cs instanceof C3936eu1) {
            c3936eu1 = (C3936eu1) cs;
            int i2 = c3936eu1.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3936eu1.Y = i2 - Integer.MIN_VALUE;
                Object obj3 = c3936eu1.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3936eu1.Y;
                if (i != 0) {
                    LX2.c(obj3);
                    if (AbstractC2396Xa2.p(str)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "No name or number given.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    String str6 = str;
                    C7420sp2 s2 = s(str6, true);
                    str2 = (String) s2.N;
                    String str7 = (String) s2.O;
                    String str8 = (String) s2.P;
                    if (str2 == null) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", str7, false);
                        if (str8 != null && !AbstractC2396Xa2.p(str8)) {
                            s3.put("_reason", str8);
                        }
                        return s3;
                    }
                    if (!AbstractC2396Xa2.p(str7)) {
                        str6 = str7;
                    }
                    addFlags = new Intent("android.intent.action.CALL", Uri.parse("tel:" + Uri.encode(str2))).addFlags(268435456);
                    obj = new Object();
                    obj.N = "";
                    if (e().size() <= 1) {
                        c7939uu1 = this;
                        bool2 = bool;
                        str3 = str6;
                        try {
                            c7939uu1.a.startActivity(addFlags);
                            c3936eu1.Q = str2;
                            c3936eu1.R = str3;
                            c3936eu1.S = obj;
                            c3936eu1.T = null;
                            c3936eu1.U = null;
                            c3936eu1.V = null;
                            c3936eu1.Y = 2;
                            obj3 = c7939uu1.v(bool2, c3936eu1);
                            if (obj3 != enumC7579tT) {
                                return enumC7579tT;
                            }
                            ug1 = obj;
                            str4 = str3;
                            str5 = str2;
                            Object obj4 = ug1.N;
                            StringBuilder o = AbstractC8195vw.o("Calling ", str4, " (", str5, ")");
                            o.append(obj4);
                            o.append(". If a SIM-selection dialog still appears, pick one with tap_text.");
                            o.append((String) obj3);
                            return AbstractC8195vw.s("success", "message", o.toString(), true);
                        } catch (SecurityException unused) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "Call NAHI laga: 'Phone' (calls) ki permission band hai. User ko bolo: phone ki Settings > Apps > Maya > Permissions > Phone > Allow, phir dobara bolein.", false);
                            if (!AbstractC2396Xa2.p("needs_permission")) {
                                s4.put("_reason", "needs_permission");
                            }
                            return s4;
                        }
                    }
                    UU1 uu1 = IW1.g;
                    IW1 d2 = uu1.d(this.a);
                    c3936eu1.Q = this;
                    c3936eu1.R = bool;
                    c3936eu1.S = str2;
                    c3936eu1.T = str6;
                    c3936eu1.U = addFlags;
                    c3936eu1.V = obj;
                    c3936eu1.Y = 1;
                    Object i3 = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(uu1, d2.a).O).c(), 15), c3936eu1);
                    if (i3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7939uu1 = this;
                    bool2 = bool;
                    str3 = str6;
                    obj3 = i3;
                    obj = obj;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ug1 = (UG1) c3936eu1.S;
                        str4 = (String) c3936eu1.R;
                        str5 = (String) c3936eu1.Q;
                        LX2.c(obj3);
                        Object obj42 = ug1.N;
                        StringBuilder o2 = AbstractC8195vw.o("Calling ", str4, " (", str5, ")");
                        o2.append(obj42);
                        o2.append(". If a SIM-selection dialog still appears, pick one with tap_text.");
                        o2.append((String) obj3);
                        return AbstractC8195vw.s("success", "message", o2.toString(), true);
                    }
                    UG1 ug12 = c3936eu1.V;
                    addFlags = c3936eu1.U;
                    str3 = c3936eu1.T;
                    str2 = (String) c3936eu1.S;
                    bool2 = (Boolean) c3936eu1.R;
                    c7939uu1 = (C7939uu1) c3936eu1.Q;
                    LX2.c(obj3);
                    obj = ug12;
                }
                intValue = ((Number) obj3).intValue();
                if (intValue != 0) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", "This phone has TWO SIMs and no SIM is chosen for calls yet, so the call would get stuck on a SIM-selection dialog. Ask the user (cutely) whether to call from SIM 1 or SIM 2, then save their answer with set_call_sim and call make_call again. Their choice will be remembered for all future calls.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s5.put("_reason", "needs_input");
                    }
                    return s5;
                }
                List e2 = c7939uu1.e();
                if (e2.size() < 2) {
                    phoneAccountHandle = (PhoneAccountHandle) SK.M(e2);
                } else {
                    try {
                        SubscriptionManager subscriptionManager = (SubscriptionManager) c7939uu1.a.getSystemService(SubscriptionManager.class);
                        if (subscriptionManager == null || (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) == null) {
                            subscriptionInfo = null;
                        } else {
                            Iterator it = activeSubscriptionInfoList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = it.next();
                                Iterator it2 = it;
                                if (((SubscriptionInfo) obj2).getSimSlotIndex() == intValue - 1) {
                                    break;
                                }
                                it = it2;
                            }
                            subscriptionInfo = (SubscriptionInfo) obj2;
                        }
                        if (subscriptionInfo != null) {
                            Iterator it3 = e2.iterator();
                            while (it3.hasNext()) {
                                ?? next = it3.next();
                                PhoneAccountHandle phoneAccountHandle3 = (PhoneAccountHandle) next;
                                Iterator it4 = it3;
                                if (!TX2.b(phoneAccountHandle3.getId(), String.valueOf(subscriptionInfo.getSubscriptionId()))) {
                                    String iccId = subscriptionInfo.getIccId();
                                    if (iccId == null || AbstractC2396Xa2.p(iccId)) {
                                        subscriptionInfo2 = subscriptionInfo;
                                    } else {
                                        subscriptionInfo2 = subscriptionInfo;
                                        if (AbstractC1564Pa2.x(phoneAccountHandle3.getId(), subscriptionInfo.getIccId(), false)) {
                                        }
                                    }
                                    it3 = it4;
                                    subscriptionInfo = subscriptionInfo2;
                                }
                                phoneAccountHandle2 = next;
                            }
                            phoneAccountHandle2 = null;
                            phoneAccountHandle = phoneAccountHandle2;
                        }
                    } catch (SecurityException unused2) {
                    }
                    phoneAccountHandle = (PhoneAccountHandle) SK.N(intValue - 1, e2);
                }
                if (phoneAccountHandle != null) {
                    addFlags.putExtra("android.telecom.extra.PHONE_ACCOUNT_HANDLE", phoneAccountHandle);
                    obj.N = " from SIM " + intValue;
                }
                c7939uu1.a.startActivity(addFlags);
                c3936eu1.Q = str2;
                c3936eu1.R = str3;
                c3936eu1.S = obj;
                c3936eu1.T = null;
                c3936eu1.U = null;
                c3936eu1.V = null;
                c3936eu1.Y = 2;
                obj3 = c7939uu1.v(bool2, c3936eu1);
                if (obj3 != enumC7579tT) {
                }
            }
        }
        c3936eu1 = new C3936eu1(this, cs);
        Object obj32 = c3936eu1.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3936eu1.Y;
        if (i != 0) {
        }
        intValue = ((Number) obj32).intValue();
        if (intValue != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(Set set, String str, CS cs) {
        C4187fu1 c4187fu1;
        int i;
        C7939uu1 c7939uu1;
        Set e2;
        if (cs instanceof C4187fu1) {
            c4187fu1 = (C4187fu1) cs;
            int i2 = c4187fu1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4187fu1.V = i2 - Integer.MIN_VALUE;
                Object obj = c4187fu1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4187fu1.V;
                if (i != 0) {
                    LX2.c(obj);
                    if (set.isEmpty()) {
                        return null;
                    }
                    c4187fu1.Q = this;
                    c4187fu1.R = set;
                    c4187fu1.S = str;
                    c4187fu1.V = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C3685du1(this, null), c4187fu1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7939uu1 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c4187fu1.S;
                    set = c4187fu1.R;
                    c7939uu1 = c4187fu1.Q;
                    LX2.c(obj);
                }
                e2 = AbstractC7835uU1.e((Set) obj, set);
                if (!e2.isEmpty()) {
                    return null;
                }
                LV lv = AbstractC7349sY.b;
                C4438gu1 c4438gu1 = new C4438gu1(c7939uu1, e2, str, null);
                c4187fu1.Q = null;
                c4187fu1.R = null;
                c4187fu1.S = null;
                c4187fu1.V = 2;
                obj = KX2.h(lv, c4438gu1, c4187fu1);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c4187fu1 = new C4187fu1(this, cs);
        Object obj2 = c4187fu1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4187fu1.V;
        if (i != 0) {
        }
        e2 = AbstractC7835uU1.e((Set) obj2, set);
        if (!e2.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, String str2, CS cs) {
        C4689hu1 c4689hu1;
        int i;
        String str3;
        C7939uu1 c7939uu1;
        C7939uu1 c7939uu12;
        String str4;
        String str5;
        String str6;
        String obj;
        C7939uu1 c7939uu13;
        JSONObject jSONObject;
        AbstractC0550Fh abstractC0550Fh;
        JSONObject s;
        AbstractC0550Fh abstractC0550Fh2;
        String str7 = str;
        if (cs instanceof C4689hu1) {
            c4689hu1 = (C4689hu1) cs;
            int i2 = c4689hu1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4689hu1.V = i2 - Integer.MIN_VALUE;
                Object obj2 = c4689hu1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4689hu1.V;
                if (i != 0) {
                    LX2.c(obj2);
                    if (AbstractC2396Xa2.p(str2)) {
                        C8356wZ2 c8356wZ2 = GF.c;
                        c4689hu1.Q = this;
                        c4689hu1.R = str7;
                        str3 = str2;
                        c4689hu1.S = str3;
                        c4689hu1.V = 1;
                        obj2 = c8356wZ2.p(c4689hu1, this.a, str7);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c7939uu1 = this;
                    } else {
                        str3 = str2;
                        c7939uu1 = this;
                        if (!AbstractC2396Xa2.p(str3)) {
                            c4689hu1.Q = c7939uu1;
                            c4689hu1.R = str7;
                            c4689hu1.S = str3;
                            c4689hu1.V = 2;
                            obj2 = c7939uu1.k(str3, c4689hu1);
                            if (obj2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c7939uu12 = c7939uu1;
                            String str8 = str3;
                            str4 = str7;
                            str5 = str8;
                            jSONObject = (JSONObject) obj2;
                            if (jSONObject == null) {
                            }
                        } else {
                            c7939uu12 = c7939uu1;
                            if (AbstractC2396Xa2.p(str7)) {
                            }
                            obj = AbstractC1564Pa2.s0(str7).toString();
                            if (!AbstractC2396Xa2.p(obj)) {
                            }
                        }
                    }
                } else if (i == 1) {
                    String str9 = c4689hu1.S;
                    String str10 = c4689hu1.R;
                    c7939uu1 = (C7939uu1) c4689hu1.Q;
                    LX2.c(obj2);
                    str3 = str9;
                    str7 = str10;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            abstractC0550Fh2 = (AbstractC0550Fh) c4689hu1.Q;
                            LX2.c(obj2);
                            s = (JSONObject) obj2;
                            if (s == null) {
                                s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", ((C0238Ch) abstractC0550Fh2).a.b, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
                                if (!AbstractC2396Xa2.p("blocked_by_os")) {
                                    s.put("_reason", "blocked_by_os");
                                }
                            }
                            return s;
                        }
                        obj = c4689hu1.R;
                        c7939uu13 = (C7939uu1) c4689hu1.Q;
                        LX2.c(obj2);
                        abstractC0550Fh = (AbstractC0550Fh) obj2;
                        if (abstractC0550Fh instanceof C0238Ch) {
                            if (abstractC0550Fh instanceof C0134Bh) {
                                s = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("'", obj, "' pe ek se zyada app fit ho rahe hain: ", SK.R(((C0134Bh) abstractC0550Fh).a, ", ", null, null, C2085Ub.b0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), obj, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
                                if (!AbstractC2396Xa2.p("ambiguous")) {
                                    s.put("_reason", "ambiguous");
                                }
                            } else {
                                if (!(abstractC0550Fh instanceof C0446Eh)) {
                                    throw new RuntimeException();
                                }
                                s = AbstractC8195vw.s("success", "message", LT2.j(obj, ((C0446Eh) abstractC0550Fh).a), false);
                                if (!AbstractC2396Xa2.p("not_found")) {
                                    s.put("_reason", "not_found");
                                }
                            }
                            return s;
                        }
                        String str11 = ((C0238Ch) abstractC0550Fh).a.a;
                        c4689hu1.Q = abstractC0550Fh;
                        c4689hu1.R = null;
                        c4689hu1.V = 4;
                        Object k = c7939uu13.k(str11, c4689hu1);
                        if (k == enumC7579tT) {
                            return enumC7579tT;
                        }
                        obj2 = k;
                        abstractC0550Fh2 = abstractC0550Fh;
                        s = (JSONObject) obj2;
                        if (s == null) {
                        }
                        return s;
                    }
                    str5 = c4689hu1.S;
                    str4 = c4689hu1.R;
                    c7939uu12 = (C7939uu1) c4689hu1.Q;
                    LX2.c(obj2);
                    jSONObject = (JSONObject) obj2;
                    if (jSONObject == null) {
                        return jSONObject;
                    }
                    String str12 = str4;
                    str3 = str5;
                    str7 = str12;
                    if (AbstractC2396Xa2.p(str7)) {
                        str7 = str3;
                    }
                    obj = AbstractC1564Pa2.s0(str7).toString();
                    if (!AbstractC2396Xa2.p(obj)) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Kaunsa app kholu? Naam batao.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    C2876ag q = C2876ag.i.q(c7939uu12.a);
                    c4689hu1.Q = c7939uu12;
                    c4689hu1.R = obj;
                    c4689hu1.S = null;
                    c4689hu1.V = 3;
                    obj2 = q.f(obj, c4689hu1);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7939uu13 = c7939uu12;
                    abstractC0550Fh = (AbstractC0550Fh) obj2;
                    if (abstractC0550Fh instanceof C0238Ch) {
                    }
                }
                str6 = (String) obj2;
                if (str6 != null) {
                    return AbstractC8195vw.s("success", "message", str6, true);
                }
                if (!AbstractC2396Xa2.p(str3)) {
                }
            }
        }
        c4689hu1 = new C4689hu1(this, cs);
        Object obj22 = c4689hu1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4689hu1.V;
        if (i != 0) {
        }
        str6 = (String) obj22;
        if (str6 != null) {
        }
        if (!AbstractC2396Xa2.p(str3)) {
        }
    }

    public final InputStream o(String str) {
        InputStream fileInputStream;
        try {
            if (AbstractC2396Xa2.u(str, "content://", false)) {
                fileInputStream = this.a.getContentResolver().openInputStream(Uri.parse(str));
            } else {
                File file = new File(AbstractC1564Pa2.X("file://", str));
                if (!file.canRead()) {
                    file = null;
                }
                if (file == null) {
                    return null;
                }
                fileInputStream = new FileInputStream(file);
            }
            return fileInputStream;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01be A[LOOP:2: B:101:0x01b8->B:103:0x01be, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x036e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0323 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x036f -> B:12:0x037a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(MayaAccessibilityService mayaAccessibilityService, String str, boolean z, CS cs) {
        C4938iu1 c4938iu1;
        int i;
        int g;
        String str2;
        long j;
        boolean z2;
        C7939uu1 c7939uu1;
        MayaAccessibilityService mayaAccessibilityService2;
        C7939uu1 c7939uu12;
        int i2;
        String str3;
        long j2;
        List list;
        C7939uu1 c7939uu13;
        long j3;
        String str4;
        MayaAccessibilityService mayaAccessibilityService3;
        long j4;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Iterator it;
        Iterator it2;
        Object obj;
        C0832Hz1 c0832Hz1;
        Object obj2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        Iterator it3;
        Set set;
        MayaAccessibilityService mayaAccessibilityService4;
        int i3;
        int i4;
        C7939uu1 c7939uu14;
        long j5;
        long j6;
        String str5;
        long currentTimeMillis;
        String str6;
        Set set2;
        String str7;
        boolean z3;
        long j7;
        Set set3;
        String str8;
        boolean z4;
        int i5;
        String str9;
        EnumC7579tT enumC7579tT;
        long j8;
        C7939uu1 c7939uu15;
        MayaAccessibilityService mayaAccessibilityService5;
        int i6;
        int i7;
        String str10;
        Object m;
        MayaAccessibilityService mayaAccessibilityService6 = mayaAccessibilityService;
        if (cs instanceof C4938iu1) {
            c4938iu1 = (C4938iu1) cs;
            int i8 = c4938iu1.d0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c4938iu1.d0 = i8 - Integer.MIN_VALUE;
                Object obj3 = c4938iu1.b0;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c4938iu1.d0;
                EnumC5955my0 enumC5955my0 = EnumC5955my0.S;
                EnumC1040Jz1 enumC1040Jz1 = EnumC1040Jz1.P;
                EnumC5955my0 enumC5955my02 = EnumC5955my0.R;
                switch (i) {
                    case 0:
                        LX2.c(obj3);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        g = mayaAccessibilityService.K().g();
                        C1477Of c1477Of = new C1477Of(mayaAccessibilityService6, 5);
                        c4938iu1.Q = this;
                        c4938iu1.R = mayaAccessibilityService6;
                        str2 = str;
                        c4938iu1.S = str2;
                        c4938iu1.V = z;
                        c4938iu1.W = currentTimeMillis2;
                        c4938iu1.Z = g;
                        c4938iu1.d0 = 1;
                        Object r = r(7000L, c1477Of, c4938iu1);
                        if (r == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        j = currentTimeMillis2;
                        obj3 = r;
                        z2 = z;
                        c7939uu1 = this;
                        if (obj3 != null) {
                            return new C6205ny0(EnumC5955my0.Q, z2);
                        }
                        C5189ju1 c5189ju1 = new C5189ju1(mayaAccessibilityService6, g, 1);
                        c4938iu1.Q = c7939uu1;
                        c4938iu1.R = mayaAccessibilityService6;
                        c4938iu1.S = str2;
                        c4938iu1.W = j;
                        c4938iu1.Z = g;
                        c4938iu1.d0 = 2;
                        int i9 = g;
                        obj3 = r(1500L, c5189ju1, c4938iu1);
                        if (obj3 == enumC7579tT2) {
                            return enumC7579tT2;
                        }
                        mayaAccessibilityService2 = mayaAccessibilityService6;
                        c7939uu12 = c7939uu1;
                        i2 = i9;
                        str3 = str2;
                        j2 = j;
                        list = (List) obj3;
                        if (list != null) {
                            C8095vX c8095vX = new C8095vX(mayaAccessibilityService2, str3, 2);
                            c4938iu1.Q = c7939uu12;
                            c4938iu1.R = mayaAccessibilityService2;
                            c4938iu1.S = str3;
                            c4938iu1.W = j2;
                            c4938iu1.Z = i2;
                            c4938iu1.d0 = 3;
                            obj3 = r(7000L, c8095vX, c4938iu1);
                            if (obj3 == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            j4 = j2;
                            str4 = str3;
                            mayaAccessibilityService3 = mayaAccessibilityService2;
                            c7939uu13 = c7939uu12;
                            accessibilityNodeInfo = (AccessibilityNodeInfo) obj3;
                            if (accessibilityNodeInfo != null) {
                                W5.c("STORE no result row for the name");
                                return C5204jy0.a;
                            }
                            mayaAccessibilityService3.h(accessibilityNodeInfo);
                            C5189ju1 c5189ju12 = new C5189ju1(mayaAccessibilityService3, i2, 0);
                            c4938iu1.Q = c7939uu13;
                            c4938iu1.R = mayaAccessibilityService3;
                            c4938iu1.S = str4;
                            c4938iu1.W = j4;
                            c4938iu1.Z = i2;
                            c4938iu1.d0 = 4;
                            obj3 = r(7000L, c5189ju12, c4938iu1);
                            if (obj3 == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            list = (List) obj3;
                            if (list != null) {
                                return new C6205ny0(enumC5955my02, true);
                            }
                            j3 = j4;
                            ArrayList arrayList = new ArrayList(UK.t(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((C0832Hz1) it.next()).a);
                            }
                            File file = W5.a;
                            W5.c("STORE page actions=".concat(SK.R(arrayList, ",", null, null, C0892Io1.s0, 30)));
                            it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    obj = null;
                                } else {
                                    obj = it2.next();
                                    it3 = it2;
                                    if (((C0832Hz1) obj).a != EnumC1040Jz1.S) {
                                        it2 = it3;
                                    }
                                }
                            }
                            c0832Hz1 = (C0832Hz1) obj;
                            if (c0832Hz1 == null) {
                                return new C5455ky0(c0832Hz1.b.a);
                            }
                            boolean contains = arrayList.contains(enumC1040Jz1);
                            EnumC1040Jz1 enumC1040Jz12 = EnumC1040Jz1.N;
                            if (contains && !arrayList.contains(enumC1040Jz12)) {
                                return new C4453gy0(str4, arrayList.contains(EnumC1040Jz1.O));
                            }
                            C6534pH1 c6534pH1 = AbstractC1144Kz1.a;
                            Iterator it4 = list.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    obj2 = it4.next();
                                    if (((C0832Hz1) obj2).a == enumC1040Jz12) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            C0832Hz1 c0832Hz12 = (C0832Hz1) obj2;
                            if (c0832Hz12 == null) {
                                return new C6205ny0(enumC5955my02, true);
                            }
                            AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) SK.M(mayaAccessibilityService3.i(new C6916qo1(3, mayaAccessibilityService3, c0832Hz12)));
                            if (accessibilityNodeInfo3 == null) {
                                return new C6205ny0(enumC5955my0, true);
                            }
                            c4938iu1.Q = c7939uu13;
                            c4938iu1.R = mayaAccessibilityService3;
                            c4938iu1.S = str4;
                            c4938iu1.T = accessibilityNodeInfo3;
                            c4938iu1.W = j3;
                            c4938iu1.Z = i2;
                            c4938iu1.d0 = 5;
                            c7939uu13.getClass();
                            obj3 = KX2.h(AbstractC7349sY.b, new C3685du1(c7939uu13, null), c4938iu1);
                            if (obj3 == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            accessibilityNodeInfo2 = accessibilityNodeInfo3;
                            set = (Set) obj3;
                            if (mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                                return new C6205ny0(enumC5955my0, true);
                            }
                            W5.c("STORE install pressed");
                            mayaAccessibilityService4 = mayaAccessibilityService3;
                            i3 = 0;
                            i4 = i2;
                            c7939uu14 = c7939uu13;
                            j5 = j3;
                            j6 = 0;
                            str5 = str4;
                            currentTimeMillis = System.currentTimeMillis() + 45000;
                            str6 = null;
                            if (System.currentTimeMillis() >= currentTimeMillis) {
                                z3 = true;
                                File file2 = W5.a;
                                boolean z5 = str6 != null ? z3 : false;
                                boolean z6 = j6 != 0 ? z3 : false;
                                W5.c("STORE install done=" + z5 + " open=" + z6 + " ms=" + (System.currentTimeMillis() - j5));
                                if (str6 != null) {
                                    try {
                                        C2876ag.i.q(c7939uu14.a).c();
                                    } catch (Throwable unused) {
                                    }
                                    return new C4953iy0(str6);
                                }
                                if (j6 == 0) {
                                    List q = q(mayaAccessibilityService4, i4);
                                    if (!q.isEmpty()) {
                                        Iterator it5 = q.iterator();
                                        while (it5.hasNext()) {
                                            if (((C0832Hz1) it5.next()).a == EnumC1040Jz1.R) {
                                                z4 = z3;
                                                return new C5705ly0(z4, j6 == 0 ? z3 : false);
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                return new C5705ly0(z4, j6 == 0 ? z3 : false);
                            }
                            if (j6 == 0) {
                                List q2 = q(mayaAccessibilityService4, i4);
                                if (!q2.isEmpty()) {
                                    Iterator it6 = q2.iterator();
                                    while (it6.hasNext()) {
                                        long j9 = j6;
                                        if (((C0832Hz1) it6.next()).a == enumC1040Jz1) {
                                            j6 = System.currentTimeMillis();
                                            if (j6 == 0 || i3 % 5 == 0) {
                                                c4938iu1.Q = c7939uu14;
                                                c4938iu1.R = mayaAccessibilityService4;
                                                c4938iu1.S = str5;
                                                c4938iu1.T = set;
                                                c4938iu1.U = null;
                                                c4938iu1.W = j5;
                                                c4938iu1.Z = i4;
                                                c4938iu1.X = currentTimeMillis;
                                                c4938iu1.Y = j6;
                                                c4938iu1.a0 = i3;
                                                c4938iu1.d0 = 6;
                                                m = c7939uu14.m(set, str5, c4938iu1);
                                                if (m != enumC7579tT2) {
                                                    return enumC7579tT2;
                                                }
                                                set2 = set;
                                                obj3 = m;
                                                str7 = (String) obj3;
                                                if (str7 != null) {
                                                    j7 = currentTimeMillis;
                                                    set3 = set2;
                                                    str8 = str7;
                                                    i5 = i4;
                                                    str9 = str5;
                                                    enumC7579tT = enumC7579tT2;
                                                    j8 = j5;
                                                    if (j6 != 0 || System.currentTimeMillis() - j6 <= 4000) {
                                                        c4938iu1.Q = c7939uu14;
                                                        c4938iu1.R = mayaAccessibilityService4;
                                                        c4938iu1.S = str9;
                                                        c4938iu1.T = set3;
                                                        c4938iu1.U = str8;
                                                        c4938iu1.W = j8;
                                                        c4938iu1.Z = i5;
                                                        c7939uu15 = c7939uu14;
                                                        long j10 = j7;
                                                        c4938iu1.X = j10;
                                                        c4938iu1.Y = j6;
                                                        c4938iu1.a0 = i3;
                                                        int i10 = i3;
                                                        c4938iu1.d0 = 7;
                                                        if (AbstractC4040fJ2.d(300L, c4938iu1) != enumC7579tT) {
                                                            return enumC7579tT;
                                                        }
                                                        set = set3;
                                                        mayaAccessibilityService5 = mayaAccessibilityService4;
                                                        i6 = i10;
                                                        i7 = 1;
                                                        str10 = str9;
                                                        i4 = i5;
                                                        str6 = str8;
                                                        currentTimeMillis = j10;
                                                        i3 = i6 + i7;
                                                        c7939uu14 = c7939uu15;
                                                        j5 = j8;
                                                        enumC7579tT2 = enumC7579tT;
                                                        str5 = str10;
                                                        mayaAccessibilityService4 = mayaAccessibilityService5;
                                                        if (System.currentTimeMillis() >= currentTimeMillis) {
                                                        }
                                                    } else {
                                                        j5 = j8;
                                                        i4 = i5;
                                                        z3 = true;
                                                        str6 = str8;
                                                        File file22 = W5.a;
                                                        if (str6 != null) {
                                                        }
                                                        if (j6 != 0) {
                                                        }
                                                        W5.c("STORE install done=" + z5 + " open=" + z6 + " ms=" + (System.currentTimeMillis() - j5));
                                                        if (str6 != null) {
                                                        }
                                                    }
                                                } else {
                                                    z3 = true;
                                                    str6 = str7;
                                                    File file222 = W5.a;
                                                    if (str6 != null) {
                                                    }
                                                    if (j6 != 0) {
                                                    }
                                                    W5.c("STORE install done=" + z5 + " open=" + z6 + " ms=" + (System.currentTimeMillis() - j5));
                                                    if (str6 != null) {
                                                    }
                                                }
                                            } else {
                                                j7 = currentTimeMillis;
                                                str8 = str6;
                                                set3 = set;
                                                i5 = i4;
                                                str9 = str5;
                                                enumC7579tT = enumC7579tT2;
                                                j8 = j5;
                                                if (j6 != 0) {
                                                }
                                                c4938iu1.Q = c7939uu14;
                                                c4938iu1.R = mayaAccessibilityService4;
                                                c4938iu1.S = str9;
                                                c4938iu1.T = set3;
                                                c4938iu1.U = str8;
                                                c4938iu1.W = j8;
                                                c4938iu1.Z = i5;
                                                c7939uu15 = c7939uu14;
                                                long j102 = j7;
                                                c4938iu1.X = j102;
                                                c4938iu1.Y = j6;
                                                c4938iu1.a0 = i3;
                                                int i102 = i3;
                                                c4938iu1.d0 = 7;
                                                if (AbstractC4040fJ2.d(300L, c4938iu1) != enumC7579tT) {
                                                }
                                            }
                                        } else {
                                            j6 = j9;
                                        }
                                    }
                                }
                            }
                            j6 = j6;
                            if (j6 == 0) {
                            }
                            c4938iu1.Q = c7939uu14;
                            c4938iu1.R = mayaAccessibilityService4;
                            c4938iu1.S = str5;
                            c4938iu1.T = set;
                            c4938iu1.U = null;
                            c4938iu1.W = j5;
                            c4938iu1.Z = i4;
                            c4938iu1.X = currentTimeMillis;
                            c4938iu1.Y = j6;
                            c4938iu1.a0 = i3;
                            c4938iu1.d0 = 6;
                            m = c7939uu14.m(set, str5, c4938iu1);
                            if (m != enumC7579tT2) {
                            }
                        } else {
                            MayaAccessibilityService mayaAccessibilityService7 = mayaAccessibilityService2;
                            c7939uu13 = c7939uu12;
                            j3 = j2;
                            str4 = str3;
                            mayaAccessibilityService3 = mayaAccessibilityService7;
                            ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                            }
                            File file3 = W5.a;
                            W5.c("STORE page actions=".concat(SK.R(arrayList2, ",", null, null, C0892Io1.s0, 30)));
                            it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                }
                                it2 = it3;
                            }
                            c0832Hz1 = (C0832Hz1) obj;
                            if (c0832Hz1 == null) {
                            }
                        }
                        break;
                    case 1:
                        int i11 = c4938iu1.Z;
                        long j11 = c4938iu1.W;
                        z2 = c4938iu1.V;
                        String str11 = c4938iu1.S;
                        MayaAccessibilityService mayaAccessibilityService8 = c4938iu1.R;
                        C7939uu1 c7939uu16 = c4938iu1.Q;
                        LX2.c(obj3);
                        j = j11;
                        str2 = str11;
                        c7939uu1 = c7939uu16;
                        g = i11;
                        mayaAccessibilityService6 = mayaAccessibilityService8;
                        if (obj3 != null) {
                        }
                        break;
                    case 2:
                        i2 = c4938iu1.Z;
                        j2 = c4938iu1.W;
                        str3 = c4938iu1.S;
                        mayaAccessibilityService2 = c4938iu1.R;
                        c7939uu12 = c4938iu1.Q;
                        LX2.c(obj3);
                        list = (List) obj3;
                        if (list != null) {
                        }
                        break;
                    case 3:
                        i2 = c4938iu1.Z;
                        j4 = c4938iu1.W;
                        str4 = c4938iu1.S;
                        mayaAccessibilityService3 = c4938iu1.R;
                        c7939uu13 = c4938iu1.Q;
                        LX2.c(obj3);
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj3;
                        if (accessibilityNodeInfo != null) {
                        }
                        break;
                    case 4:
                        i2 = c4938iu1.Z;
                        j4 = c4938iu1.W;
                        str4 = c4938iu1.S;
                        mayaAccessibilityService3 = c4938iu1.R;
                        c7939uu13 = c4938iu1.Q;
                        LX2.c(obj3);
                        list = (List) obj3;
                        if (list != null) {
                        }
                        break;
                    case 5:
                        i2 = c4938iu1.Z;
                        j3 = c4938iu1.W;
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) c4938iu1.T;
                        str4 = c4938iu1.S;
                        mayaAccessibilityService3 = c4938iu1.R;
                        c7939uu13 = c4938iu1.Q;
                        LX2.c(obj3);
                        set = (Set) obj3;
                        if (mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                        }
                        break;
                    case 6:
                        int i12 = c4938iu1.a0;
                        j6 = c4938iu1.Y;
                        currentTimeMillis = c4938iu1.X;
                        i4 = c4938iu1.Z;
                        j5 = c4938iu1.W;
                        set2 = (Set) c4938iu1.T;
                        str5 = c4938iu1.S;
                        mayaAccessibilityService4 = c4938iu1.R;
                        c7939uu14 = c4938iu1.Q;
                        LX2.c(obj3);
                        i3 = i12;
                        str7 = (String) obj3;
                        if (str7 != null) {
                        }
                        break;
                    case 7:
                        int i13 = c4938iu1.a0;
                        j6 = c4938iu1.Y;
                        long j12 = c4938iu1.X;
                        int i14 = c4938iu1.Z;
                        long j13 = c4938iu1.W;
                        String str12 = c4938iu1.U;
                        Set set4 = (Set) c4938iu1.T;
                        String str13 = c4938iu1.S;
                        MayaAccessibilityService mayaAccessibilityService9 = c4938iu1.R;
                        C7939uu1 c7939uu17 = c4938iu1.Q;
                        LX2.c(obj3);
                        mayaAccessibilityService5 = mayaAccessibilityService9;
                        set = set4;
                        i7 = 1;
                        i6 = i13;
                        c7939uu15 = c7939uu17;
                        str6 = str12;
                        currentTimeMillis = j12;
                        str10 = str13;
                        enumC7579tT = enumC7579tT2;
                        i4 = i14;
                        j8 = j13;
                        i3 = i6 + i7;
                        c7939uu14 = c7939uu15;
                        j5 = j8;
                        enumC7579tT2 = enumC7579tT;
                        str5 = str10;
                        mayaAccessibilityService4 = mayaAccessibilityService5;
                        if (System.currentTimeMillis() >= currentTimeMillis) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c4938iu1 = new C4938iu1(this, cs);
        Object obj32 = c4938iu1.b0;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c4938iu1.d0;
        EnumC5955my0 enumC5955my03 = EnumC5955my0.S;
        EnumC1040Jz1 enumC1040Jz13 = EnumC1040Jz1.P;
        EnumC5955my0 enumC5955my022 = EnumC5955my0.R;
        switch (i) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0104, code lost:
    
        if ((((java.lang.Number) r4.O).floatValue() - ((java.lang.Number) r12.O).floatValue()) >= 0.08f) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C7420sp2 s(String str, boolean z) {
        C7420sp2 c7420sp2;
        Object obj;
        V90 v90;
        Object obj2;
        if (Pattern.compile("\\+?\\d{3,15}").matcher(AbstractC1815Rl1.l("[\\s\\-()]", str, "")).matches()) {
            return new C7420sp2(str, "", null);
        }
        Context context = this.a;
        if (z) {
            C3354ca0 l = C3354ca0.e.l(context);
            String obj3 = AbstractC1564Pa2.s0(str).toString();
            if (obj3.length() != 0) {
                List a = l.a();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : a) {
                    if (((V90) obj4).h && (!AbstractC2396Xa2.p(r7.c))) {
                        arrayList.add(obj4);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (AbstractC2396Xa2.o(((V90) obj).b, obj3)) {
                            break;
                        }
                    }
                    v90 = (V90) obj;
                    if (v90 == null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            V90 v902 = (V90) next;
                            if (C3354ca0.b(v902.b, obj3) || C3354ca0.b(obj3, v902.b)) {
                                arrayList2.add(next);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            v90 = (V90) (arrayList2.size() == 1 ? arrayList2.get(0) : null);
                        } else {
                            List k = AbstractC8824yR2.k(obj3, arrayList, 0.8f, C5501l90.U);
                            C1727Qp1 c1727Qp1 = (C1727Qp1) SK.M(k);
                            if (c1727Qp1 != null) {
                                C1727Qp1 c1727Qp12 = (C1727Qp1) SK.N(1, k);
                                Object obj5 = c1727Qp1.N;
                                obj2 = obj5;
                                if (c1727Qp12 != null) {
                                    obj2 = obj5;
                                }
                                v90 = (V90) obj2;
                            }
                            obj2 = null;
                            v90 = (V90) obj2;
                        }
                    }
                    if (v90 != null) {
                        return new C7420sp2(v90.c, v90.b, null);
                    }
                }
            }
            v90 = null;
            if (v90 != null) {
            }
        }
        AbstractC4320gR u = L03.u(context, str);
        if (u instanceof C3818eR) {
            return new C7420sp2(null, "Contacts ki permission band hai, isliye contact dhoondh NAHI paayi. User ko bolo: phone ki Settings > Apps > Maya > Permissions > Contacts > Allow. Tab tak number seedha bol sakte ho.", "needs_permission");
        }
        if (u instanceof C4069fR) {
            c7420sp2 = new C7420sp2(null, AbstractC1815Rl1.g("'", str, "' naam ka koi contact nahi mila (milte-julte spelling bhi nahi). Kuch NAHI hua. User se ek line me poochho: \"Contact me naam kaise save hai? Ya number bol do.\""), "not_found");
        } else {
            if (!(u instanceof C3317cR)) {
                if (!(u instanceof C3568dR)) {
                    throw new RuntimeException();
                }
                C3067bR c3067bR = ((C3568dR) u).a;
                return new C7420sp2(c3067bR.b, c3067bR.a, null);
            }
            C3317cR c3317cR = (C3317cR) u;
            String R = SK.R(c3317cR.a, "; ", null, null, C5690lu1.P, 30);
            List list = c3317cR.a;
            c7420sp2 = new C7420sp2(null, list.size() == 1 ? AbstractC6454oy.g(AbstractC8195vw.o("The nearest saved contact to '", str, "' is ", R, ", and it is not certain that is who was meant. Ask the user whether to use '"), ((C3067bR) list.get(0)).a, "', then call again with that exact name or number.") : AT0.i("Multiple similar contacts match '", str, "': ", R, ". Ask the user which one, then call again with that exact name or number."), "ambiguous");
        }
        return c7420sp2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(String str, String str2, CS cs) {
        C5940mu1 c5940mu1;
        int i;
        ArrayList<String> i2;
        C7939uu1 c7939uu1;
        String str3;
        String str4;
        String str5;
        AbstractC1847Rt1 abstractC1847Rt1;
        if (cs instanceof C5940mu1) {
            c5940mu1 = (C5940mu1) cs;
            int i3 = c5940mu1.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5940mu1.W = i3 - Integer.MIN_VALUE;
                Object obj = c5940mu1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5940mu1.W;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "No name or number given.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    String obj2 = AbstractC1564Pa2.s0(str2).toString();
                    if (obj2.length() == 0) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Message khali hai — kya bhejna hai?", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    C7420sp2 s3 = s(str, false);
                    String str6 = (String) s3.N;
                    String str7 = (String) s3.O;
                    String str8 = (String) s3.P;
                    if (str6 == null) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", str7, false);
                        if (str8 != null && !AbstractC2396Xa2.p(str8)) {
                            s4.put("_reason", str8);
                        }
                        return s4;
                    }
                    if (!AbstractC2396Xa2.p(str7)) {
                        str = str7;
                    }
                    SmsManager smsManager = Build.VERSION.SDK_INT >= 31 ? (SmsManager) this.a.getSystemService(SmsManager.class) : SmsManager.getDefault();
                    if (smsManager == null) {
                        JSONObject s5 = AbstractC8195vw.s("success", "message", "Is phone pe SMS service nahi mili.", false);
                        if (!AbstractC2396Xa2.p("blocked_by_os")) {
                            s5.put("_reason", "blocked_by_os");
                        }
                        return s5;
                    }
                    try {
                        i2 = smsManager.divideMessage(obj2);
                        if (!(!i2.isEmpty())) {
                            i2 = null;
                        }
                        if (i2 == null) {
                            i2 = TK.i(obj2);
                        }
                    } catch (Exception unused) {
                        i2 = TK.i(obj2);
                    }
                    String i4 = i2.size() > 1 ? AbstractC5894mj.i(" (", i2.size(), " parts me gaya)") : "";
                    c5940mu1.Q = this;
                    c5940mu1.R = str6;
                    c5940mu1.S = str;
                    c5940mu1.T = i4;
                    c5940mu1.W = 1;
                    obj = g(smsManager, str6, i2, c5940mu1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7939uu1 = this;
                    str3 = str6;
                    String str9 = i4;
                    str4 = str;
                    str5 = str9;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = c5940mu1.T;
                    str4 = c5940mu1.S;
                    str3 = c5940mu1.R;
                    c7939uu1 = c5940mu1.Q;
                    LX2.c(obj);
                }
                abstractC1847Rt1 = (AbstractC1847Rt1) obj;
                if (!TX2.b(abstractC1847Rt1, C1639Pt1.a)) {
                    return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("SMS bhej diya ", str4, " (", str3, ") ko"), str5, "."), true);
                }
                if (abstractC1847Rt1 instanceof C1535Ot1) {
                    int i5 = ((C1535Ot1) abstractC1847Rt1).a;
                    c7939uu1.getClass();
                    JSONObject s6 = AbstractC8195vw.s("success", "message", i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? AbstractC8195vw.j("SMS ", str4, " ko nahi gaya — carrier ne mana kar diya (code ", i5, "). Bheja NAHI gaya.") : "SMS nahi gaya — phone ne bahut saare SMS ki wajah se rok diya. Thodi der baad." : "SMS nahi gaya — abhi network service nahi mil rahi. Signal aane pe dobara bolo." : "SMS nahi gaya — phone ne message banane se mana kar diya (null PDU)." : "SMS nahi gaya — phone ka network/radio band hai (airplane mode?). On karke bolo.", false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s6;
                    }
                    s6.put("_reason", "error");
                    return s6;
                }
                if (abstractC1847Rt1 instanceof C1743Qt1) {
                    JSONObject s7 = AbstractC8195vw.s("success", "message", AT0.i("SMS bhej nahi payi (", str4, "): ", ((C1743Qt1) abstractC1847Rt1).a, " — bheja NAHI gaya."), false);
                    if (AbstractC2396Xa2.p("error")) {
                        return s7;
                    }
                    s7.put("_reason", "error");
                    return s7;
                }
                if (TX2.b(abstractC1847Rt1, C1639Pt1.c)) {
                    return AbstractC8195vw.s("success", "message", "SMS radio ko de diya par 15 second me sent-report nahi aaya — ho sakta hai chala gaya ho. Dobara MAT bhejna; Messages app me ek baar dekh lo.", false);
                }
                if (TX2.b(abstractC1847Rt1, C1639Pt1.b)) {
                    return AbstractC8195vw.s("success", "message", "User ke kehne pe rok diya — SMS bheja NAHI gaya.", false);
                }
                throw new RuntimeException();
            }
        }
        c5940mu1 = new C5940mu1(this, cs);
        Object obj3 = c5940mu1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5940mu1.W;
        if (i != 0) {
        }
        abstractC1847Rt1 = (AbstractC1847Rt1) obj3;
        if (!TX2.b(abstractC1847Rt1, C1639Pt1.a)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(String str, CS cs) {
        C6190nu1 c6190nu1;
        int i;
        Integer num;
        if (cs instanceof C6190nu1) {
            c6190nu1 = (C6190nu1) cs;
            int i2 = c6190nu1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6190nu1.T = i2 - Integer.MIN_VALUE;
                Object obj = c6190nu1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6190nu1.T;
                if (i != 0) {
                    LX2.c(obj);
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    StringBuilder sb = new StringBuilder();
                    int length = obj2.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        char charAt = obj2.charAt(i3);
                        if (Character.isDigit(charAt)) {
                            sb.append(charAt);
                        }
                    }
                    Integer k = AbstractC2292Wa2.k(10, sb.toString());
                    if ((k == null || k.intValue() != 1) && (k == null || k.intValue() != 2)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Invalid SIM '", str, "' — say '1' or '2'."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    UU1 uu1 = IW1.g;
                    IW1 d2 = uu1.d(this.a);
                    int intValue = k.intValue();
                    c6190nu1.Q = k;
                    c6190nu1.T = 1;
                    if (DT2.c(UU1.a(uu1, d2.a), new C7093rW1(intValue, null), c6190nu1) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    num = k;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    num = c6190nu1.Q;
                    LX2.c(obj);
                }
                return AbstractC8195vw.s("success", "message", "Done — all calls will now go from SIM " + num + ". I'll remember this until the user asks to switch.", true);
            }
        }
        c6190nu1 = new C6190nu1(this, cs);
        Object obj3 = c6190nu1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6190nu1.T;
        if (i != 0) {
        }
        return AbstractC8195vw.s("success", "message", "Done — all calls will now go from SIM " + num + ". I'll remember this until the user asks to switch.", true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|(1:(1:10)(2:57|58))(5:59|(1:61)|62|63|(1:65))|11|12|13|(1:15)(2:17|(4:19|(1:(1:27)(2:28|(1:30)(1:31)))(1:23)|24|25)(2:32|(2:34|(1:(2:37|(1:(2:40|(1:42)(2:43|44))(1:45))(1:46))(1:47))(1:48))(2:49|(1:51)(1:(1:53)(2:54|55)))))))|67|6|7|(0)(0)|11|12|13|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0071, code lost:
    
        defpackage.AbstractC3599dY2.d(r0.O);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(Boolean bool, CS cs) {
        C6690pu1 c6690pu1;
        int i;
        VX vx;
        if (cs instanceof C6690pu1) {
            c6690pu1 = (C6690pu1) cs;
            int i2 = c6690pu1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6690pu1.S = i2 - Integer.MIN_VALUE;
                Object obj = c6690pu1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6690pu1.S;
                vx = null;
                if (i != 0) {
                    LX2.c(obj);
                    C7450sx0 c7450sx0 = new C7450sx0(bool, 25);
                    C0398Dv c0398Dv = C0398Dv.a;
                    Context context = this.a;
                    EnumC0710Gv enumC0710Gv = (EnumC0710Gv) c7450sx0.a();
                    Context applicationContext = context.getApplicationContext();
                    M m = C0398Dv.c;
                    if (m != null) {
                        m.g(null);
                    }
                    C5842mW b = KX2.b(C0398Dv.b, null, new C8691xv(applicationContext, enumC0710Gv, c7450sx0, null), 3);
                    C0398Dv.c = b;
                    C6940qu1 c6940qu1 = new C6940qu1(b, null);
                    c6690pu1.S = 1;
                    obj = AbstractC6067nP2.e(9000L, c6940qu1, c6690pu1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                vx = (VX) obj;
                if (!(vx instanceof UX)) {
                    return " Call loudspeaker pe hai (phone ne khud confirm kiya).";
                }
                if (vx instanceof TX) {
                    TX tx = (TX) vx;
                    boolean z = tx.a;
                    return AbstractC1815Rl1.g(" Loudspeaker on NAHI hua - phone ne speaker pe nahi jaane diya, call earpiece pe hai.", (z && tx.b) ? " Speaker button dabane ke liye Maya ko 'Notification access' aur 'Accessibility' chahiye, dono off hain." : z ? " Speaker button dabane ke liye Maya ko 'Notification access' chahiye, wo off hai." : tx.b ? " Call screen ka Speaker button dabane ke liye Maya ko 'Accessibility' chahiye, wo off hai." : "", " 'Speaker pe hai' mat bolna.");
                }
                if (!(vx instanceof SX)) {
                    if (TX2.b(vx, RX.a)) {
                        return " Speaker on karte waqt gadbad hui; phone ne confirm nahi kiya ki speaker on hai.";
                    }
                    if (vx == null) {
                        return " Phone ne abhi confirm nahi kiya ki call loudspeaker pe hai - 'speaker pe hai' mat bolna.";
                    }
                    throw new RuntimeException();
                }
                int C = AbstractC8195vw.C(((SX) vx).a);
                if (C == 0) {
                    return " Boss ne speaker ke liye mana kiya tha, isliye call earpiece pe hi hai.";
                }
                if (C == 1) {
                    return " Call earpiece pe hai: Settings me 'Maya call lagaye to loudspeaker' band hai.";
                }
                if (C == 2) {
                    return " Earphones / Bluetooth (headset ya car) jude hain, isliye call unhi pe hai, loudspeaker pe nahi daali.";
                }
                if (C == 3) {
                    return " Call abhi connect hoti nahi dikhi, isliye speaker nahi chheda.";
                }
                if (C == 4) {
                    return " Call speaker pe jaane se pehle hi khatam ho gayi.";
                }
                throw new RuntimeException();
            }
        }
        c6690pu1 = new C6690pu1(this, cs);
        Object obj2 = c6690pu1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6690pu1.S;
        vx = null;
        if (i != 0) {
        }
        vx = (VX) obj2;
        if (!(vx instanceof UX)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(String str, CS cs) {
        C7439su1 c7439su1;
        int i;
        String obj;
        C7939uu1 c7939uu1;
        AbstractC0550Fh abstractC0550Fh;
        C7439su1 c7439su12;
        char c2;
        C9127zf c9127zf;
        boolean booleanValue;
        Intent intent;
        C9127zf c9127zf2;
        C9127zf c9127zf3;
        C7939uu1 c7939uu12;
        Intent intent2;
        C9127zf c9127zf4;
        int ordinal;
        if (cs instanceof C7439su1) {
            c7439su1 = (C7439su1) cs;
            int i2 = c7439su1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7439su1.V = i2 - Integer.MIN_VALUE;
                Object obj2 = c7439su1.T;
                Object obj3 = EnumC7579tT.N;
                i = c7439su1.V;
                EnumC1431Nt1 enumC1431Nt1 = EnumC1431Nt1.P;
                if (i != 0) {
                    LX2.c(obj2);
                    obj = AbstractC1564Pa2.s0(str).toString();
                    if (AbstractC2396Xa2.p(obj)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kaunsa app hatana hai? Naam batao.", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    C2876ag q = C2876ag.i.q(this.a);
                    c7439su1.Q = this;
                    c7439su1.R = obj;
                    c7439su1.V = 1;
                    obj2 = q.f(obj, c7439su1);
                    if (obj2 == obj3) {
                        return obj3;
                    }
                    c7939uu1 = this;
                } else if (i == 1) {
                    obj = (String) c7439su1.R;
                    c7939uu1 = (C7939uu1) c7439su1.Q;
                    LX2.c(obj2);
                } else if (i == 2) {
                    c9127zf = (C9127zf) c7439su1.R;
                    c7939uu1 = (C7939uu1) c7439su1.Q;
                    LX2.c(obj2);
                    c7439su12 = c7439su1;
                    booleanValue = ((Boolean) obj2).booleanValue();
                    intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + c9127zf.a));
                    if (!booleanValue) {
                        List singletonList = Collections.singletonList(intent);
                        c7439su12.Q = c9127zf;
                        c7439su12.R = null;
                        c7439su12.V = 3;
                        obj2 = c7939uu1.j(singletonList, c7439su12);
                        if (obj2 == obj3) {
                            return obj3;
                        }
                        c9127zf4 = c9127zf;
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", c9127zf4.b, "' phone ka system app hai - ise uninstall nahi kiya ja sakta, sirf band (Disable) ho sakta hai.", ((EnumC1431Nt1) obj2) != enumC1431Nt1 ? " Uski App info screen khol di hai; user chahe to wahan Disable dabaye." : ""), false);
                        if (!AbstractC2396Xa2.p("blocked_by_os")) {
                        }
                        return s2;
                    }
                    if (RQ2.b(c7939uu1.a, "android.permission.REQUEST_DELETE_PACKAGES") == 0) {
                        List singletonList2 = Collections.singletonList(new Intent("android.intent.action.DELETE", Uri.parse("package:" + c9127zf.a)));
                        c7439su12.Q = c7939uu1;
                        c7439su12.R = c9127zf;
                        c7439su12.S = intent;
                        c7439su12.V = 4;
                        Object j = c7939uu1.j(singletonList2, c7439su12);
                        if (j == obj3) {
                            return obj3;
                        }
                        c9127zf3 = c9127zf;
                        c7939uu12 = c7939uu1;
                        intent2 = intent;
                        obj2 = j;
                        EnumC1431Nt1 enumC1431Nt12 = (EnumC1431Nt1) obj2;
                        intent = intent2;
                        c9127zf2 = c9127zf3;
                        c7939uu1 = c7939uu12;
                        enumC1431Nt1 = enumC1431Nt12;
                        ordinal = enumC1431Nt1.ordinal();
                        if (ordinal == 0) {
                        }
                    } else {
                        c9127zf2 = c9127zf;
                        ordinal = enumC1431Nt1.ordinal();
                        if (ordinal == 0) {
                        }
                    }
                } else {
                    if (i == 3) {
                        c9127zf4 = (C9127zf) c7439su1.Q;
                        LX2.c(obj2);
                        JSONObject s22 = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("'", c9127zf4.b, "' phone ka system app hai - ise uninstall nahi kiya ja sakta, sirf band (Disable) ho sakta hai.", ((EnumC1431Nt1) obj2) != enumC1431Nt1 ? " Uski App info screen khol di hai; user chahe to wahan Disable dabaye." : ""), false);
                        if (!AbstractC2396Xa2.p("blocked_by_os")) {
                            s22.put("_reason", "blocked_by_os");
                        }
                        return s22;
                    }
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c9127zf2 = (C9127zf) c7439su1.Q;
                        LX2.c(obj2);
                        if (AbstractC1951St1.a[((EnumC1431Nt1) obj2).ordinal()] == 3) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", c9127zf2.b, "' ki App info screen khol di - wahan 'Uninstall' dabao, phir OK. Abhi tak kuch HATA NAHI hai."), true);
                        }
                        JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Uninstall screen nahi khul payi. User Settings > Apps > '", c9127zf2.b, "' > Uninstall se hata sakte hain."), false);
                        if (AbstractC2396Xa2.p("blocked_by_os")) {
                            return s3;
                        }
                        s3.put("_reason", "blocked_by_os");
                        return s3;
                    }
                    intent2 = c7439su1.S;
                    c9127zf3 = (C9127zf) c7439su1.R;
                    c7939uu12 = (C7939uu1) c7439su1.Q;
                    LX2.c(obj2);
                    c7439su12 = c7439su1;
                    EnumC1431Nt1 enumC1431Nt122 = (EnumC1431Nt1) obj2;
                    intent = intent2;
                    c9127zf2 = c9127zf3;
                    c7939uu1 = c7939uu12;
                    enumC1431Nt1 = enumC1431Nt122;
                    ordinal = enumC1431Nt1.ordinal();
                    if (ordinal == 0) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", c9127zf2.b, "' ka uninstall dialog khul gaya. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    }
                    if (ordinal == 1) {
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", c9127zf2.b, "' ke uninstall dialog ka command bhej diya, par screen pe aaya ya nahi ye confirm nahi hua. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    }
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    List singletonList3 = Collections.singletonList(intent);
                    c7439su12.Q = c9127zf2;
                    c7439su12.R = null;
                    c7439su12.S = null;
                    c7439su12.V = 5;
                    obj2 = c7939uu1.j(singletonList3, c7439su12);
                    if (obj2 == obj3) {
                        return obj3;
                    }
                    if (AbstractC1951St1.a[((EnumC1431Nt1) obj2).ordinal()] == 3) {
                    }
                }
                abstractC0550Fh = (AbstractC0550Fh) obj2;
                if (abstractC0550Fh instanceof C0238Ch) {
                    if (abstractC0550Fh instanceof C0134Bh) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", AT0.i("'", obj, "' pe ek se zyada app fit ho rahe hain: ", SK.R(((C0134Bh) abstractC0550Fh).a, ", ", null, null, C5690lu1.Q, 30), ". User se pucho kaunsa hatana hai, phir uska poora naam de ke dobara chalao."), false);
                        if (!AbstractC2396Xa2.p("ambiguous")) {
                            s4.put("_reason", "ambiguous");
                        }
                        return s4;
                    }
                    if (!(abstractC0550Fh instanceof C0446Eh)) {
                        throw new RuntimeException();
                    }
                    C0446Eh c0446Eh = (C0446Eh) abstractC0550Fh;
                    JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Is phone pe '", obj, "' naam ka koi app nahi mila, to hatane ko kuch nahi hai.", c0446Eh.a.isEmpty() ? "" : AbstractC1815Rl1.g(" Milte-julte: ", SK.R(c0446Eh.a, ", ", null, null, C5690lu1.R, 30), " - user se pucho inme se koi hai kya.")), false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                        s5.put("_reason", "not_found");
                    }
                    return s5;
                }
                C9127zf c9127zf5 = ((C0238Ch) abstractC0550Fh).a;
                c7439su12 = c7439su1;
                String c3 = C8266wD0.c(3, 0L);
                List list = AbstractC0381Dq2.a;
                List<String> m = TK.m(obj, c9127zf5.b);
                String obj4 = c3 != null ? AbstractC1564Pa2.s0(c3).toString() : null;
                if (obj4 == null) {
                    obj4 = "";
                }
                if (obj4.length() == 0) {
                    c2 = 3;
                } else {
                    List d0 = AbstractC1564Pa2.d0(AbstractC5749m82.h(AbstractC5749m82.e(obj4)), new char[]{' '}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : d0) {
                        if (((String) obj5).length() > 0) {
                            arrayList.add(obj5);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        c2 = 3;
                    } else {
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            loop1: while (it.hasNext()) {
                                String str2 = (String) it.next();
                                List list2 = AbstractC0381Dq2.a;
                                Iterator it2 = it;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        Iterator it4 = it3;
                                        if (AbstractC2396Xa2.u(str2, (String) it3.next(), false)) {
                                            break loop1;
                                        }
                                        it3 = it4;
                                    }
                                }
                                List list3 = AbstractC0381Dq2.b;
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    Iterator it5 = list3.iterator();
                                    while (it5.hasNext()) {
                                        Iterator it6 = it5;
                                        if (AbstractC1564Pa2.x(str2, (String) it5.next(), false)) {
                                            break loop1;
                                        }
                                        it5 = it6;
                                    }
                                }
                                it = it2;
                            }
                        }
                        if (!m.isEmpty()) {
                            for (String str3 : m) {
                                if ((!AbstractC2396Xa2.p(str3)) && AbstractC5749m82.d(str3, arrayList)) {
                                    c2 = 1;
                                }
                            }
                        }
                        c2 = 2;
                    }
                }
                if (c2 == 2) {
                    JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("User ki baat me '"), c9127zf5.b, "' ya uninstall/hatane ka zikr nahi tha, isliye kuch nahi kiya. Agar user ne sach me ye app hatane ko kaha tha to unse naam le ke ek baar phir bolne ko kaho."), false);
                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                        s6.put("_reason", "blocked_by_policy");
                    }
                    return s6;
                }
                if (TX2.b(c9127zf5.a, c7939uu1.a.getPackageName())) {
                    JSONObject s7 = AbstractC8195vw.s("success", "message", "Main khud ko uninstall nahi karti. User chahe to Settings > Apps > Maya se hata sakte hain.", false);
                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                        s7.put("_reason", "blocked_by_policy");
                    }
                    return s7;
                }
                LV lv = AbstractC7349sY.b;
                C7689tu1 c7689tu1 = new C7689tu1(c7939uu1, c9127zf5, null);
                c7439su12.Q = c7939uu1;
                c7439su12.R = c9127zf5;
                c7439su12.V = 2;
                Object h = KX2.h(lv, c7689tu1, c7439su12);
                if (h == obj3) {
                    return obj3;
                }
                c9127zf = c9127zf5;
                obj2 = h;
                booleanValue = ((Boolean) obj2).booleanValue();
                intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + c9127zf.a));
                if (!booleanValue) {
                }
            }
        }
        c7439su1 = new C7439su1(this, cs);
        Object obj22 = c7439su1.T;
        Object obj32 = EnumC7579tT.N;
        i = c7439su1.V;
        EnumC1431Nt1 enumC1431Nt13 = EnumC1431Nt1.P;
        if (i != 0) {
        }
        abstractC0550Fh = (AbstractC0550Fh) obj22;
        if (abstractC0550Fh instanceof C0238Ch) {
        }
    }
}
