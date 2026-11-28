package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class YG2 implements InterfaceC6659pm2 {
    public final Context a;
    public final List b = TK.m("youtube_search_and_play", "youtube_pause_resume", "youtube_next", "youtube_previous", "youtube_open", "youtube");

    public YG2(Context context) {
        this.a = context;
    }

    public static final AccessibilityNodeInfo e(MayaAccessibilityService mayaAccessibilityService) {
        Object rk1;
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId;
        Object obj;
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            if (rootInActiveWindow == null || (findAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/fullscreen_button")) == null) {
                rk1 = null;
            } else {
                Iterator<T> it = findAccessibilityNodeInfosByViewId.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj)) {
                        break;
                    }
                }
                rk1 = (AccessibilityNodeInfo) obj;
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (AccessibilityNodeInfo) (rk1 instanceof RK1 ? null : rk1);
    }

    public static String i(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        return ((Object) contentDescription) + "|" + accessibilityNodeInfo.isSelected() + "|" + accessibilityNodeInfo.isChecked();
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("youtube_search_and_play"), C0573Fm2.a("youtube_pause_resume"), C0573Fm2.a("youtube_next"), C0573Fm2.a("youtube_previous"), C0573Fm2.a("youtube_open"), C0573Fm2.a("youtube"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015d, code lost:
    
        if (r1.equals("skip_ad") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0184, code lost:
    
        r1 = l(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0178, code lost:
    
        if (r1.equals("fullscreen") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ec, code lost:
    
        r1 = d(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0181, code lost:
    
        if (r1.equals("skip") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x018f, code lost:
    
        if (r1.equals("play") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b2, code lost:
    
        r1 = j(r18.optInt("n", 0), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0198, code lost:
    
        if (r1.equals("list") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c6, code lost:
    
        r1 = g(r18.optString("query"), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01af, code lost:
    
        if (r1.equals("play_result") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01c3, code lost:
    
        if (r1.equals("search") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01d5, code lost:
    
        if (r1.equals("full_screen") == false) goto L99;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0068. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        PG2 pg2;
        int i;
        YG2 yg2;
        Object obj;
        YG2 yg22;
        Intent launchIntentForPackage;
        String str2;
        if (cs instanceof PG2) {
            pg2 = (PG2) cs;
            int i2 = pg2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pg2.T = i2 - Integer.MIN_VALUE;
                Object obj2 = pg2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = pg2.T;
                if (i == 0) {
                    if (i == 1) {
                        LX2.c(obj2);
                    }
                    if (i == 2) {
                        yg22 = pg2.Q;
                        LX2.c(obj2);
                        AG2 ag2 = (AG2) obj2;
                        return ag2 == null ? JU2.d("", ag2) : yg22.h(87, "Skipped to next");
                    }
                    if (i != 3) {
                        if (i == 4) {
                            LX2.c(obj2);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    yg2 = pg2.Q;
                    LX2.c(obj2);
                    AG2 ag22 = (AG2) obj2;
                    return ag22 == null ? JU2.d("", ag22) : yg2.h(88, "Went to previous");
                }
                LX2.c(obj2);
                int hashCode = str.hashCode();
                Context context = this.a;
                switch (hashCode) {
                    case -2147444589:
                        if (str.equals("youtube_previous")) {
                            LG2 lg2 = LG2.a;
                            pg2.Q = this;
                            pg2.T = 3;
                            obj2 = lg2.g(context, -1, pg2);
                            if (obj2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            yg2 = this;
                            AG2 ag222 = (AG2) obj2;
                            if (ag222 == null) {
                            }
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case -1760571854:
                        if (str.equals("youtube_pause_resume")) {
                            return h(85, "Toggled play/pause");
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case -991745245:
                        if (str.equals("youtube")) {
                            pg2.T = 4;
                            String lowerCase = AbstractC8195vw.k("action", jSONObject).toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -1008505828:
                                    break;
                                case -906336856:
                                    break;
                                case -467404920:
                                    break;
                                case 3321751:
                                    if (lowerCase.equals("like")) {
                                        obj = f(pg2);
                                        break;
                                    }
                                    JSONObject s = AbstractC8195vw.s("success", "message", "action batao: search, play_result, like, subscribe, skip_ad ya fullscreen.", false);
                                    obj = s;
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                        s.put("_reason", "needs_input");
                                        obj = s;
                                        break;
                                    }
                                    break;
                                case 3322014:
                                    break;
                                case 3443508:
                                    break;
                                case 3532159:
                                    break;
                                case 110066619:
                                    break;
                                case 514841930:
                                    if (lowerCase.equals("subscribe")) {
                                        obj = m(pg2);
                                        break;
                                    }
                                    JSONObject s2 = AbstractC8195vw.s("success", "message", "action batao: search, play_result, like, subscribe, skip_ad ya fullscreen.", false);
                                    obj = s2;
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                    }
                                    break;
                                case 2147428067:
                                    break;
                                default:
                                    JSONObject s22 = AbstractC8195vw.s("success", "message", "action batao: search, play_result, like, subscribe, skip_ad ya fullscreen.", false);
                                    obj = s22;
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                    }
                                    break;
                            }
                            obj2 = obj;
                            return obj2 == enumC7579tT ? enumC7579tT : obj2;
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case -916857801:
                        if (str.equals("youtube_search_and_play")) {
                            String string = jSONObject.getString("query");
                            pg2.T = 1;
                            obj2 = k(string, pg2);
                            return obj2 == enumC7579tT ? enumC7579tT : obj2;
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case 1921488527:
                        if (str.equals("youtube_next")) {
                            LG2 lg22 = LG2.a;
                            pg2.Q = this;
                            pg2.T = 2;
                            obj2 = lg22.g(context, 1, pg2);
                            if (obj2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            yg22 = this;
                            AG2 ag23 = (AG2) obj2;
                            if (ag23 == null) {
                            }
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    case 1921528294:
                        if (str.equals("youtube_open")) {
                            String optString = jSONObject.optString("url");
                            if (!AbstractC2396Xa2.p(optString)) {
                                launchIntentForPackage = new Intent("android.intent.action.VIEW", Uri.parse(optString));
                                launchIntentForPackage.setPackage("com.google.android.youtube");
                            } else {
                                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.google.android.youtube");
                                if (launchIntentForPackage == null) {
                                    return AbstractC8195vw.s("success", "message", "YouTube app not found.", false);
                                }
                            }
                            launchIntentForPackage.addFlags(268435456);
                            try {
                                context.startActivity(launchIntentForPackage);
                                if (!AbstractC2396Xa2.p(optString)) {
                                    str2 = "Opened " + optString + " in YouTube";
                                } else {
                                    str2 = "Opened YouTube";
                                }
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("success", true);
                                jSONObject2.put("message", str2);
                                return jSONObject2;
                            } catch (Exception unused) {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(optString)).addFlags(268435456));
                                return AbstractC8195vw.s("success", "message", "Opened ".concat(optString), true);
                            }
                        }
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                }
            }
        }
        pg2 = new PG2(this, cs);
        Object obj22 = pg2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = pg2.T;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CS cs) {
        QG2 qg2;
        int i;
        YG2 yg2;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo e;
        Object rk1;
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId;
        Object obj;
        MayaAccessibilityService mayaAccessibilityService2;
        C1937Sq K;
        if (cs instanceof QG2) {
            qg2 = (QG2) cs;
            int i2 = qg2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qg2.U = i2 - Integer.MIN_VALUE;
                Object obj2 = qg2.S;
                Object obj3 = EnumC7579tT.N;
                i = qg2.U;
                if (i != 0) {
                    LX2.c(obj2);
                    qg2.Q = this;
                    qg2.U = 1;
                    obj2 = n(qg2);
                    if (obj2 == obj3) {
                        return obj3;
                    }
                    yg2 = this;
                } else if (i == 1) {
                    yg2 = (YG2) qg2.Q;
                    LX2.c(obj2);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mayaAccessibilityService2 = (MayaAccessibilityService) qg2.Q;
                        LX2.c(obj2);
                        K = mayaAccessibilityService2.K();
                        if (K.g() <= K.f()) {
                            return AbstractC8195vw.s("success", "message", "Video full screen kar diya.", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Full screen daba diya, par screen ghoomi nahi - auto-rotate band ho to video waisa hi rahega.", true);
                        if (AbstractC2396Xa2.p("unverified")) {
                            return s;
                        }
                        s.put("_reason", "unverified");
                        return s;
                    }
                    MayaAccessibilityService mayaAccessibilityService3 = qg2.R;
                    LX2.c(obj2);
                    mayaAccessibilityService = mayaAccessibilityService3;
                    e = e(mayaAccessibilityService);
                    if (e != null) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Full screen ka button nahi dikha.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s2.put("_reason", "not_found");
                        }
                        return s2;
                    }
                    if (!mayaAccessibilityService.h(e)) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Full screen dab nahi paaya.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s3.put("_reason", "error");
                        }
                        return s3;
                    }
                    qg2.Q = mayaAccessibilityService;
                    qg2.R = null;
                    qg2.U = 3;
                    if (AbstractC4040fJ2.d(900L, qg2) == obj3) {
                        return obj3;
                    }
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    K = mayaAccessibilityService2.K();
                    if (K.g() <= K.f()) {
                    }
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj2;
                mayaAccessibilityService = (MayaAccessibilityService) c1727Qp1.N;
                JSONObject jSONObject = (JSONObject) c1727Qp1.O;
                if (mayaAccessibilityService != null) {
                    return jSONObject;
                }
                C1937Sq K2 = mayaAccessibilityService.K();
                if (K2.g() > K2.f()) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Video pehle se full screen hai.", true);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s4.put("_reason", "nothing_to_do");
                    }
                    return s4;
                }
                e = e(mayaAccessibilityService);
                if (e == null) {
                    try {
                        AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
                        if (rootInActiveWindow == null || (findAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/watch_player")) == null) {
                            rk1 = null;
                        } else {
                            Iterator<T> it = findAccessibilityNodeInfosByViewId.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj)) {
                                    break;
                                }
                            }
                            rk1 = (AccessibilityNodeInfo) obj;
                        }
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) rk1;
                    if (accessibilityNodeInfo == null) {
                        JSONObject s5 = AbstractC8195vw.s("success", "message", "Video ka player screen pe nahi hai.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s5.put("_reason", "not_found");
                        }
                        return s5;
                    }
                    mayaAccessibilityService.h(accessibilityNodeInfo);
                    qg2.Q = yg2;
                    qg2.R = mayaAccessibilityService;
                    qg2.U = 2;
                    if (AbstractC4040fJ2.d(400L, qg2) == obj3) {
                        return obj3;
                    }
                    e = e(mayaAccessibilityService);
                }
                if (e != null) {
                }
            }
        }
        qg2 = new QG2(this, cs);
        Object obj22 = qg2.S;
        Object obj32 = EnumC7579tT.N;
        i = qg2.U;
        if (i != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj22;
        mayaAccessibilityService = (MayaAccessibilityService) c1727Qp12.N;
        JSONObject jSONObject2 = (JSONObject) c1727Qp12.O;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        RG2 rg2;
        int i;
        YG2 yg2;
        MayaAccessibilityService mayaAccessibilityService;
        YG2 yg22;
        String str;
        AccessibilityNodeInfo accessibilityNodeInfo;
        if (cs instanceof RG2) {
            rg2 = (RG2) cs;
            int i2 = rg2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rg2.V = i2 - Integer.MIN_VALUE;
                Object obj = rg2.T;
                Object obj2 = EnumC7579tT.N;
                i = rg2.V;
                if (i != 0) {
                    LX2.c(obj);
                    rg2.Q = this;
                    rg2.V = 1;
                    obj = n(rg2);
                    if (obj == obj2) {
                        return obj2;
                    }
                    yg2 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = rg2.S;
                        accessibilityNodeInfo = rg2.R;
                        yg22 = rg2.Q;
                        LX2.c(obj);
                        try {
                            accessibilityNodeInfo.refresh();
                        } catch (Throwable unused) {
                        }
                        File file = W5.a;
                        yg22.getClass();
                        W5.c("YT like changed=" + (!TX2.b(i(accessibilityNodeInfo), str)));
                        if (TX2.b(i(accessibilityNodeInfo), str)) {
                            return AbstractC8195vw.s("success", "message", "Video like kar diya.", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Like daba diya, par screen pe badlaav confirm nahi hua - user ek baar dekh le.", true);
                        if (AbstractC2396Xa2.p("unverified")) {
                            return s;
                        }
                        s.put("_reason", "unverified");
                        return s;
                    }
                    yg2 = rg2.Q;
                    LX2.c(obj);
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                mayaAccessibilityService = (MayaAccessibilityService) c1727Qp1.N;
                JSONObject jSONObject = (JSONObject) c1727Qp1.O;
                if (mayaAccessibilityService != null) {
                    return jSONObject;
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.M(mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 12)));
                if (accessibilityNodeInfo2 == null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Like ka button screen pe nahi dikha - video ka page khula hai? (neeche scroll ho gaya ho to upar lao)", false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                        s2.put("_reason", "not_found");
                    }
                    return s2;
                }
                if (accessibilityNodeInfo2.isSelected() || accessibilityNodeInfo2.isChecked()) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "Ye video pehle se like hai.", true);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s3.put("_reason", "nothing_to_do");
                    }
                    return s3;
                }
                yg2.getClass();
                String i3 = i(accessibilityNodeInfo2);
                if (!mayaAccessibilityService.h(accessibilityNodeInfo2)) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Like dab nahi paaya.", false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s4.put("_reason", "error");
                    }
                    return s4;
                }
                rg2.Q = yg2;
                rg2.R = accessibilityNodeInfo2;
                rg2.S = i3;
                rg2.V = 2;
                if (AbstractC4040fJ2.d(900L, rg2) == obj2) {
                    return obj2;
                }
                yg22 = yg2;
                str = i3;
                accessibilityNodeInfo = accessibilityNodeInfo2;
                accessibilityNodeInfo.refresh();
                File file2 = W5.a;
                yg22.getClass();
                W5.c("YT like changed=" + (!TX2.b(i(accessibilityNodeInfo), str)));
                if (TX2.b(i(accessibilityNodeInfo), str)) {
                }
            }
        }
        rg2 = new RG2(this, cs);
        Object obj3 = rg2.T;
        Object obj22 = EnumC7579tT.N;
        i = rg2.V;
        if (i != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj3;
        mayaAccessibilityService = (MayaAccessibilityService) c1727Qp12.N;
        JSONObject jSONObject2 = (JSONObject) c1727Qp12.O;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, CS cs) {
        SG2 sg2;
        int i;
        List list;
        String str2;
        String str3 = str;
        if (cs instanceof SG2) {
            sg2 = (SG2) cs;
            int i2 = sg2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sg2.T = i2 - Integer.MIN_VALUE;
                Object obj = sg2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = sg2.T;
                int i3 = 0;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "YouTube pe kya dhoondhna hai?", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    LG2 lg2 = LG2.a;
                    sg2.Q = str3;
                    sg2.T = 1;
                    obj = lg2.c(str3, sg2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = sg2.Q;
                    LX2.c(obj);
                }
                list = (List) obj;
                if (list != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "YouTube ke results nahi mil paaye (network?). youtube_search_and_play se seedha chala sakti ho.", false);
                    if (!AbstractC2396Xa2.p("unreachable")) {
                        s2.put("_reason", "unreachable");
                    }
                    return s2;
                }
                File file = W5.a;
                W5.c("YT list n=" + list.size());
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((NG2) it.next()).b);
                }
                List l0 = SK.l0(arrayList, 5);
                ArrayList arrayList2 = new ArrayList(UK.t(l0, 10));
                for (Object obj2 : l0) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        TK.s();
                        throw null;
                    }
                    String str4 = (String) obj2;
                    if (str4 != null) {
                        str2 = AbstractC2396Xa2.p(str4) ^ true ? str4 : null;
                        if (str2 != null) {
                            arrayList2.add(i4 + ". " + str2);
                            i3 = i4;
                        }
                    }
                    str2 = "(naam nahi mila)";
                    arrayList2.add(i4 + ". " + str2);
                    i3 = i4;
                }
                return AbstractC8195vw.s("success", "message", AT0.i("YouTube pe '", str3, "' ke results (abhi kuch chalaya NAHI):\n", SK.R(arrayList2, "\n", null, null, null, 62), "\nUser jo number chune, youtube(action=play_result, n=...) se chalao."), true);
            }
        }
        sg2 = new SG2(this, cs);
        Object obj3 = sg2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = sg2.T;
        int i32 = 0;
        if (i != 0) {
        }
        list = (List) obj3;
        if (list != null) {
        }
    }

    public final JSONObject h(int i, String str) {
        AudioManager audioManager = (AudioManager) this.a.getSystemService("audio");
        audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i));
        audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", true);
        jSONObject.put("message", str);
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(int i, CS cs) {
        TG2 tg2;
        int i2;
        AG2 ag2;
        if (cs instanceof TG2) {
            tg2 = (TG2) cs;
            int i3 = tg2.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tg2.T = i3 - Integer.MIN_VALUE;
                TG2 tg22 = tg2;
                Object obj = tg22.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = tg22.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (i < 1) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Kaunsa number chalaun? n = 1, 2, 3...", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    LG2 lg2 = LG2.a;
                    Context context = this.a;
                    int i4 = i - 1;
                    tg22.Q = i;
                    tg22.T = 1;
                    List list = LG2.c;
                    if (i4 < 0 || i4 >= list.size() || System.currentTimeMillis() - LG2.e > 10800000) {
                        obj = null;
                    } else {
                        LG2.d = i4;
                        LG2.e = System.currentTimeMillis();
                        obj = lg2.e(context, (NG2) list.get(i4), System.currentTimeMillis(), tg22);
                    }
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = tg22.Q;
                    LX2.c(obj);
                }
                ag2 = (AG2) obj;
                if (ag2 == null) {
                    return JU2.d("", ag2);
                }
                JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.i("Pichhli list me ", i, " number nahi hai (ya list purani ho gayi) - pehle youtube(action=search)."), false);
                if (!AbstractC2396Xa2.p("not_found")) {
                    s2.put("_reason", "not_found");
                }
                return s2;
            }
        }
        tg2 = new TG2(this, cs);
        TG2 tg222 = tg2;
        Object obj2 = tg222.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = tg222.T;
        if (i2 != 0) {
        }
        ag2 = (AG2) obj2;
        if (ag2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, CS cs) {
        UG2 ug2;
        int i;
        YG2 yg2;
        AG2 ag2;
        Object rk1;
        Object a;
        String str2;
        MayaAccessibilityService mayaAccessibilityService;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str3;
        int ordinal;
        String str4 = str;
        Object obj = C0589Fq2.a;
        if (cs instanceof UG2) {
            ug2 = (UG2) cs;
            int i2 = ug2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ug2.U = i2 - Integer.MIN_VALUE;
                Object obj2 = ug2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ug2.U;
                C7562tO2 c7562tO2 = C7562tO2.T;
                if (i != 0) {
                    LX2.c(obj2);
                    LG2 lg2 = LG2.a;
                    ug2.Q = this;
                    ug2.R = str4;
                    ug2.U = 1;
                    obj2 = lg2.f(ug2, this.a, str4);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    yg2 = this;
                } else if (i == 1) {
                    str4 = (String) ug2.R;
                    yg2 = (YG2) ug2.Q;
                    LX2.c(obj2);
                } else if (i == 2) {
                    String str5 = (String) ug2.Q;
                    LX2.c(obj2);
                    str2 = str5;
                    mayaAccessibilityService = (MayaAccessibilityService) obj2;
                    if (mayaAccessibilityService != null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC3830eU.k("YouTube pe '", str2, "' ke results khol diye, par video chalu NAHI hua — user ko tap karke chalana hoga. ", C3707e.f()), false);
                        if (!AbstractC2396Xa2.p("needs_permission")) {
                            s.put("_reason", "needs_permission");
                        }
                        return s;
                    }
                    ug2.Q = str2;
                    ug2.R = mayaAccessibilityService;
                    ug2.U = 3;
                    if (AbstractC4040fJ2.d(800L, ug2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    ug2.Q = str2;
                    ug2.R = mayaAccessibilityService2;
                    ug2.U = 4;
                    obj2 = c7562tO2.o(mayaAccessibilityService2, ug2);
                    if (obj2 == enumC7579tT) {
                    }
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                    if (accessibilityNodeInfo == null) {
                    }
                } else if (i == 3) {
                    mayaAccessibilityService2 = (MayaAccessibilityService) ug2.R;
                    str2 = (String) ug2.Q;
                    LX2.c(obj2);
                    ug2.Q = str2;
                    ug2.R = mayaAccessibilityService2;
                    ug2.U = 4;
                    obj2 = c7562tO2.o(mayaAccessibilityService2, ug2);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                    if (accessibilityNodeInfo == null) {
                    }
                } else {
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = (String) ug2.Q;
                        LX2.c(obj2);
                        ordinal = ((W61) obj2).ordinal();
                        if (ordinal != 0) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str3, "' chalu kar diya."), true);
                        }
                        if (ordinal == 1) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ad aaya tha, skip kar diya — ab '", str3, "' chal raha hai."), true);
                        }
                        if (ordinal == 2) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str3, "' laga diya, par pehle ek ad chal raha hai jo skip nahi hota. Khatam hote hi video shuru ho jayega."), true);
                        }
                        throw new RuntimeException();
                    }
                    mayaAccessibilityService2 = (MayaAccessibilityService) ug2.R;
                    str2 = (String) ug2.Q;
                    LX2.c(obj2);
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                    if (accessibilityNodeInfo == null) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("YouTube pe '", str2, "' ke results khule hain, par koi video khud chalu NAHI kar payi. User se kaho screen pe pasand ka video tap kar le."), false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s2.put("_reason", "error");
                        }
                        return s2;
                    }
                    if (!mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Results khule hain par video tap nahi hua — chalu NAHI hua.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s3.put("_reason", "error");
                        }
                        return s3;
                    }
                    ug2.Q = str2;
                    ug2.R = null;
                    ug2.U = 5;
                    obj2 = c7562tO2.u(mayaAccessibilityService2, ug2);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = str2;
                    ordinal = ((W61) obj2).ordinal();
                    if (ordinal != 0) {
                    }
                }
                Object obj3 = obj2;
                String str6 = str4;
                ag2 = (AG2) obj3;
                if (ag2 == null) {
                    return JU2.d(str6, ag2);
                }
                Uri parse = Uri.parse("https://www.youtube.com/results?search_query=" + Uri.encode(str6));
                Intent intent = new Intent("android.intent.action.VIEW", parse);
                intent.setPackage("com.google.android.youtube");
                intent.addFlags(268435456);
                try {
                    yg2.a.startActivity(intent);
                    rk1 = obj;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (!(!(rk1 instanceof RK1))) {
                    try {
                        yg2.a.startActivity(new Intent("android.intent.action.VIEW", parse).addFlags(268435456));
                    } catch (Throwable th2) {
                        obj = new RK1(th2);
                    }
                    if (!(!(obj instanceof RK1))) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("YouTube khul hi nahi paya (na app, na browser) — '", str6, "' chala NAHI. User ko batao ki YouTube app install/enable karna hoga."), false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s4.put("_reason", "not_found");
                        }
                        return s4;
                    }
                }
                C3707e c3707e = C3707e.a;
                ug2.Q = str6;
                ug2.R = null;
                ug2.U = 2;
                a = C3707e.a.a(2500L, ug2);
                if (a == enumC7579tT) {
                    return enumC7579tT;
                }
                str2 = str6;
                obj2 = a;
                mayaAccessibilityService = (MayaAccessibilityService) obj2;
                if (mayaAccessibilityService != null) {
                }
            }
        }
        ug2 = new UG2(this, cs);
        Object obj22 = ug2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ug2.U;
        C7562tO2 c7562tO22 = C7562tO2.T;
        if (i != 0) {
        }
        Object obj32 = obj22;
        String str62 = str4;
        ag2 = (AG2) obj32;
        if (ag2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        VG2 vg2;
        int i;
        MayaAccessibilityService mayaAccessibilityService;
        Object rk1;
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId;
        Object obj;
        if (cs instanceof VG2) {
            vg2 = (VG2) cs;
            int i2 = vg2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vg2.S = i2 - Integer.MIN_VALUE;
                Object obj2 = vg2.Q;
                Object obj3 = EnumC7579tT.N;
                i = vg2.S;
                if (i != 0) {
                    LX2.c(obj2);
                    vg2.getClass();
                    vg2.S = 1;
                    obj2 = n(vg2);
                    if (obj2 == obj3) {
                        return obj3;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj2);
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj2;
                mayaAccessibilityService = (MayaAccessibilityService) c1727Qp1.N;
                JSONObject jSONObject = (JSONObject) c1727Qp1.O;
                if (mayaAccessibilityService != null) {
                    return jSONObject;
                }
                try {
                    AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
                    if (rootInActiveWindow == null || (findAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/skip_ad_button")) == null) {
                        rk1 = null;
                    } else {
                        Iterator<T> it = findAccessibilityNodeInfosByViewId.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                            if (accessibilityNodeInfo.isClickable() && mayaAccessibilityService.y(accessibilityNodeInfo)) {
                                break;
                            }
                        }
                        rk1 = (AccessibilityNodeInfo) obj;
                    }
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) (rk1 instanceof RK1 ? null : rk1);
                if (accessibilityNodeInfo2 == null) {
                    JSONObject s = AbstractC8195vw.s("success", "message", "Abhi 'Skip ad' ka button nahi hai - ya to ad skip nahi hota, ya 5 second baaki hain.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s.put("_reason", "nothing_to_do");
                    }
                    return s;
                }
                if (mayaAccessibilityService.h(accessibilityNodeInfo2)) {
                    return AbstractC8195vw.s("success", "message", "Ad skip kar diya.", true);
                }
                JSONObject s2 = AbstractC8195vw.s("success", "message", "Skip dab nahi paaya.", false);
                if (AbstractC2396Xa2.p("error")) {
                    return s2;
                }
                s2.put("_reason", "error");
                return s2;
            }
        }
        vg2 = new VG2(this, cs);
        Object obj22 = vg2.Q;
        Object obj32 = EnumC7579tT.N;
        i = vg2.S;
        if (i != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj22;
        mayaAccessibilityService = (MayaAccessibilityService) c1727Qp12.N;
        JSONObject jSONObject2 = (JSONObject) c1727Qp12.O;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0203, code lost:
    
        if (r0.length() == 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02f2, code lost:
    
        if (r1.length() == 0) goto L168;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a2 A[EDGE_INSN: B:142:0x01a2->B:143:0x01a2 BREAK  A[LOOP:4: B:128:0x0143->B:171:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[LOOP:4: B:128:0x0143->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[LOOP:1: B:47:0x0293->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(CS cs) {
        WG2 wg2;
        int i;
        YG2 yg2;
        MayaAccessibilityService mayaAccessibilityService;
        Object rk1;
        Object obj;
        String str;
        String str2;
        MayaAccessibilityService mayaAccessibilityService2;
        String obj2;
        String str3;
        String obj3;
        boolean z;
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId;
        ArrayList i2;
        boolean z2;
        String str4;
        boolean z3;
        String obj4;
        if (cs instanceof WG2) {
            wg2 = (WG2) cs;
            int i3 = wg2.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wg2.U = i3 - Integer.MIN_VALUE;
                Object obj5 = wg2.S;
                Object obj6 = EnumC7579tT.N;
                i = wg2.U;
                if (i != 0) {
                    LX2.c(obj5);
                    wg2.Q = this;
                    wg2.U = 1;
                    obj5 = n(wg2);
                    if (obj5 == obj6) {
                        return obj6;
                    }
                    yg2 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = wg2.R;
                        mayaAccessibilityService2 = (MayaAccessibilityService) wg2.Q;
                        LX2.c(obj5);
                        i2 = mayaAccessibilityService2.i(new C1446Nx0(mayaAccessibilityService2, 13));
                        if (!i2.isEmpty()) {
                            Iterator it = i2.iterator();
                            while (it.hasNext()) {
                                CharSequence contentDescription = ((AccessibilityNodeInfo) it.next()).getContentDescription();
                                String obj7 = contentDescription != null ? contentDescription.toString() : null;
                                if (obj7 == null) {
                                    obj7 = "";
                                }
                                String lowerCase = AbstractC1564Pa2.s0(obj7).toString().toLowerCase(Locale.ROOT);
                                if (AbstractC2396Xa2.u(lowerCase, "unsubscribe from", false) || lowerCase.equals("subscribed") || AbstractC2396Xa2.u(lowerCase, "subscribed ", false)) {
                                    break;
                                }
                            }
                        }
                        if (!i2.isEmpty()) {
                            Iterator it2 = i2.iterator();
                            while (it2.hasNext()) {
                                CharSequence contentDescription2 = ((AccessibilityNodeInfo) it2.next()).getContentDescription();
                                String obj8 = contentDescription2 != null ? contentDescription2.toString() : null;
                                if (obj8 == null || (obj4 = AbstractC1564Pa2.s0(obj8).toString()) == null) {
                                    z2 = false;
                                } else {
                                    if (AbstractC2396Xa2.u(obj4, "Subscribe to ", true)) {
                                        z2 = false;
                                        str4 = AbstractC1564Pa2.s0(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(obj4.substring(13)).toString(), '.')).toString();
                                    } else {
                                        str4 = null;
                                        z2 = false;
                                    }
                                    if (!TX2.b(str4, str2)) {
                                        z3 = z2;
                                        break;
                                    }
                                }
                                str4 = null;
                                if (!TX2.b(str4, str2)) {
                                }
                            }
                        }
                        z3 = true;
                        File file = W5.a;
                        AT0.l("YT subscribe done=", z3);
                        if (!z3) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str2, "' subscribe kar diya."), true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Subscribe daba diya, par confirm nahi hua - user ek baar dekh le.", true);
                        if (AbstractC2396Xa2.p("unverified")) {
                            return s;
                        }
                        s.put("_reason", "unverified");
                        return s;
                    }
                    yg2 = (YG2) wg2.Q;
                    LX2.c(obj5);
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj5;
                mayaAccessibilityService = (MayaAccessibilityService) c1727Qp1.N;
                JSONObject jSONObject = (JSONObject) c1727Qp1.O;
                if (mayaAccessibilityService != null) {
                    return jSONObject;
                }
                yg2.getClass();
                try {
                    AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
                    if (rootInActiveWindow != null && (findAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/watch_player")) != null && !findAccessibilityNodeInfosByViewId.isEmpty()) {
                        Iterator<T> it3 = findAccessibilityNodeInfosByViewId.iterator();
                        while (it3.hasNext()) {
                            if (mayaAccessibilityService.y((AccessibilityNodeInfo) it3.next())) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    rk1 = Boolean.valueOf(z);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj9 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj9;
                }
                if (!((Boolean) rk1).booleanValue()) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Pehle video kholo - subscribe usi video ke channel ka hoga.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s2.put("_reason", "nothing_to_do");
                    }
                    return s2;
                }
                ArrayList i4 = mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 14));
                if (!i4.isEmpty()) {
                    Iterator it4 = i4.iterator();
                    while (it4.hasNext()) {
                        CharSequence contentDescription3 = ((AccessibilityNodeInfo) it4.next()).getContentDescription();
                        String obj10 = contentDescription3 != null ? contentDescription3.toString() : null;
                        if (obj10 == null) {
                            obj10 = "";
                        }
                        String lowerCase2 = AbstractC1564Pa2.s0(obj10).toString().toLowerCase(Locale.ROOT);
                        if (AbstractC2396Xa2.u(lowerCase2, "unsubscribe from", false) || lowerCase2.equals("subscribed") || AbstractC2396Xa2.u(lowerCase2, "subscribed ", false)) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Ye channel pehle se subscribed hai.", true);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s3.put("_reason", "nothing_to_do");
                            }
                            return s3;
                        }
                    }
                }
                Iterator it5 = i4.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it5.next();
                    CharSequence contentDescription4 = ((AccessibilityNodeInfo) obj).getContentDescription();
                    String obj11 = contentDescription4 != null ? contentDescription4.toString() : null;
                    if (obj11 != null && (obj3 = AbstractC1564Pa2.s0(obj11).toString()) != null && AbstractC2396Xa2.u(obj3, "Subscribe to ", true)) {
                        str3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(obj3.substring(13)).toString(), '.')).toString();
                        if (str3.length() != 0) {
                            if (str3 == null) {
                                break;
                            }
                        }
                    }
                    str3 = null;
                    if (str3 == null) {
                    }
                }
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo == null) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Subscribe ka button screen pe nahi dikha.", false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                        s4.put("_reason", "not_found");
                    }
                    return s4;
                }
                CharSequence contentDescription5 = accessibilityNodeInfo.getContentDescription();
                String obj12 = contentDescription5 != null ? contentDescription5.toString() : null;
                if (obj12 != null && (obj2 = AbstractC1564Pa2.s0(obj12).toString()) != null && AbstractC2396Xa2.u(obj2, "Subscribe to ", true)) {
                    str = AbstractC1564Pa2.s0(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(obj2.substring(13)).toString(), '.')).toString();
                }
                str = null;
                if (!mayaAccessibilityService.h(accessibilityNodeInfo)) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", "Subscribe dab nahi paaya.", false);
                    if (!AbstractC2396Xa2.p("error")) {
                        s5.put("_reason", "error");
                    }
                    return s5;
                }
                wg2.Q = mayaAccessibilityService;
                wg2.R = str;
                wg2.U = 2;
                if (AbstractC4040fJ2.d(900L, wg2) == obj6) {
                    return obj6;
                }
                str2 = str;
                mayaAccessibilityService2 = mayaAccessibilityService;
                i2 = mayaAccessibilityService2.i(new C1446Nx0(mayaAccessibilityService2, 13));
                if (!i2.isEmpty()) {
                }
                if (!i2.isEmpty()) {
                }
                z3 = true;
                File file2 = W5.a;
                AT0.l("YT subscribe done=", z3);
                if (!z3) {
                }
            }
        }
        wg2 = new WG2(this, cs);
        Object obj52 = wg2.S;
        Object obj62 = EnumC7579tT.N;
        i = wg2.U;
        if (i != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj52;
        mayaAccessibilityService = (MayaAccessibilityService) c1727Qp12.N;
        JSONObject jSONObject2 = (JSONObject) c1727Qp12.O;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable n(CS cs) {
        XG2 xg2;
        int i;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof XG2) {
            xg2 = (XG2) cs;
            int i2 = xg2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xg2.S = i2 - Integer.MIN_VALUE;
                Object obj = xg2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = xg2.S;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    xg2.S = 1;
                    obj = C3707e.a.a(2500L, xg2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    JSONObject s = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                    if (!AbstractC2396Xa2.p("needs_permission")) {
                        s.put("_reason", "needs_permission");
                    }
                    return new C1727Qp1(null, s);
                }
                if (TX2.b(mayaAccessibilityService.k(), "com.google.android.youtube")) {
                    return new C1727Qp1(mayaAccessibilityService, null);
                }
                JSONObject s2 = AbstractC8195vw.s("success", "message", "YouTube screen pe nahi hai - pehle video kholo.", false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    s2.put("_reason", "nothing_to_do");
                }
                return new C1727Qp1(null, s2);
            }
        }
        xg2 = new XG2(this, cs);
        Object obj2 = xg2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = xg2.S;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }
}
