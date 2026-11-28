package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class W52 implements InterfaceC6659pm2 {
    public final Context a;
    public final List b = TK.m("instagram", "facebook");

    public W52(Context context) {
        this.a = context;
    }

    public static JSONObject d(String str) {
        JSONObject s = AbstractC8195vw.s("success", "message", str.concat(" is phone pe nahi hai ya khul nahi paaya."), false);
        if (!AbstractC2396Xa2.p("not_found")) {
            s.put("_reason", "not_found");
        }
        return s;
    }

    public static AccessibilityNodeInfo e(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object rk1;
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId;
        Object obj;
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            if (rootInActiveWindow == null || (findAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(str)) == null) {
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

    public static AccessibilityNodeInfo q(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object rk1;
        int f = mayaAccessibilityService.K().f() / 2;
        Object obj = null;
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            rk1 = rootInActiveWindow != null ? rootInActiveWindow.findAccessibilityNodeInfosByViewId(str) : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        List<AccessibilityNodeInfo> list = (List) rk1;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj2)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            obj = it.next();
            if (it.hasNext()) {
                C1937Sq e = MayaAccessibilityService.e((AccessibilityNodeInfo) obj);
                int abs = e != null ? Math.abs(((e.b + e.d) / 2) - f) : Integer.MAX_VALUE;
                do {
                    Object next = it.next();
                    C1937Sq e2 = MayaAccessibilityService.e((AccessibilityNodeInfo) next);
                    int abs2 = e2 != null ? Math.abs(((e2.b + e2.d) / 2) - f) : Integer.MAX_VALUE;
                    if (abs > abs2) {
                        obj = next;
                        abs = abs2;
                    }
                } while (it.hasNext());
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("instagram"), C0573Fm2.a("facebook"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r10.equals("open_profile") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        return n(r11.optString("username"), r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r10.equals("dm") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r10.equals("profile") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r10.equals("search_user") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        r10 = r11.optString("query");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009c, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r10) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        r10 = r11.optString("username");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a6, code lost:
    
        return o(r10, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        if (r10.equals("search") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e6, code lost:
    
        if (r10.equals("open_reels") == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f5, code lost:
    
        return i(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ef, code lost:
    
        if (r10.equals("reels") != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0030, code lost:
    
        if (r10.equals("message") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x006d, code lost:
    
        return m(r11.optString("text"), r12);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:47:0x00dc. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0027. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        if (TX2.b(str, "instagram")) {
            String lowerCase = AbstractC8195vw.k("action", jSONObject).toLowerCase(Locale.ROOT);
            switch (lowerCase.hashCode()) {
                case -1268958287:
                    if (lowerCase.equals("follow")) {
                        return k(cs);
                    }
                    JSONObject s = AbstractC8195vw.s("success", "message", "action batao: open_profile, search_user, follow, message, like ya comment.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        return s;
                    }
                    s.put("_reason", "needs_input");
                    return s;
                case -906336856:
                    break;
                case -539195390:
                    break;
                case -309425751:
                    break;
                case 3209:
                    break;
                case 3321751:
                    if (lowerCase.equals("like")) {
                        return l(cs);
                    }
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "action batao: open_profile, search_user, follow, message, like ya comment.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                    break;
                case 177499316:
                    break;
                case 950398559:
                    if (lowerCase.equals("comment")) {
                        return j(jSONObject.optString("text"), cs);
                    }
                    JSONObject s22 = AbstractC8195vw.s("success", "message", "action batao: open_profile, search_user, follow, message, like ya comment.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                    break;
                case 954925063:
                    break;
                default:
                    JSONObject s222 = AbstractC8195vw.s("success", "message", "action batao: open_profile, search_user, follow, message, like ya comment.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                    }
                    break;
            }
        } else {
            if (!TX2.b(str, "facebook")) {
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
            }
            String lowerCase2 = AbstractC8195vw.k("action", jSONObject).toLowerCase(Locale.ROOT);
            switch (lowerCase2.hashCode()) {
                case 3321751:
                    if (lowerCase2.equals("like")) {
                        return g(cs);
                    }
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "action batao: open_reels, next ya like.", false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                        return s3;
                    }
                    s3.put("_reason", "needs_input");
                    return s3;
                case 3377907:
                    if (lowerCase2.equals("next")) {
                        return h(cs);
                    }
                    JSONObject s32 = AbstractC8195vw.s("success", "message", "action batao: open_reels, next ya like.", false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                    }
                    break;
                case 108390809:
                    break;
                case 689902436:
                    break;
                default:
                    JSONObject s322 = AbstractC8195vw.s("success", "message", "action batao: open_reels, next ya like.", false);
                    if (AbstractC2396Xa2.p("needs_input")) {
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        J52 j52;
        int i;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        MayaAccessibilityService mayaAccessibilityService2;
        if (cs instanceof J52) {
            j52 = (J52) cs;
            int i2 = j52.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j52.T = i2 - Integer.MIN_VALUE;
                Object obj = j52.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = j52.T;
                if (i != 0) {
                    LX2.c(obj);
                    j52.Q = this;
                    j52.T = 1;
                    obj = C3707e.a.a(2500L, j52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    w52 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mayaAccessibilityService2 = (MayaAccessibilityService) j52.Q;
                        LX2.c(obj);
                        if (((Boolean) obj) == null) {
                            return mayaAccessibilityService2;
                        }
                        return null;
                    }
                    w52 = (W52) j52.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    return null;
                }
                if (TX2.b(mayaAccessibilityService.k(), "com.facebook.katana")) {
                    return mayaAccessibilityService;
                }
                Intent launchIntentForPackage = w52.a.getPackageManager().getLaunchIntentForPackage("com.facebook.katana");
                if (launchIntentForPackage == null) {
                    return null;
                }
                try {
                    w52.a.startActivity(launchIntentForPackage.addFlags(268435456));
                } catch (Throwable unused) {
                }
                C1477Of c1477Of = new C1477Of(mayaAccessibilityService, 6);
                j52.Q = mayaAccessibilityService;
                j52.T = 2;
                Object p = w52.p(7000L, c1477Of, j52);
                if (p == enumC7579tT) {
                    return enumC7579tT;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                obj = p;
                if (((Boolean) obj) == null) {
                }
            }
        }
        j52 = new J52(this, cs);
        Object obj2 = j52.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = j52.T;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        K52 k52;
        int i;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        Object next;
        boolean z;
        MayaAccessibilityService mayaAccessibilityService2;
        String str;
        C1937Sq c1937Sq;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str2;
        if (cs instanceof K52) {
            k52 = (K52) cs;
            int i2 = k52.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k52.W = i2 - Integer.MIN_VALUE;
                Object obj = k52.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = k52.W;
                if (i != 0) {
                    LX2.c(obj);
                    k52.Q = this;
                    k52.W = 1;
                    obj = f(k52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    w52 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c1937Sq = k52.T;
                        str = k52.S;
                        mayaAccessibilityService2 = k52.R;
                        LX2.c(obj);
                        z = false;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) SK.M(mayaAccessibilityService2.i(new C2382Wx0(mayaAccessibilityService2, c1937Sq, 1)));
                        if (accessibilityNodeInfo == null) {
                            try {
                                accessibilityNodeInfo.refresh();
                            } catch (Throwable unused) {
                            }
                            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                            str2 = ((Object) contentDescription) + "|" + accessibilityNodeInfo.isSelected() + "|" + accessibilityNodeInfo.isChecked();
                        } else {
                            str2 = null;
                        }
                        File file = W5.a;
                        if (str2 != null && !str2.equals(str)) {
                            z = true;
                        }
                        AT0.l("FB like changed=", z);
                        if (str2 == null && !str2.equals(str)) {
                            return AbstractC8195vw.s("success", "message", "Like kar diya.", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Like daba diya, par confirm nahi hua - dekh lo.", true);
                        if (!AbstractC2396Xa2.p("unverified")) {
                            return s;
                        }
                        s.put("_reason", "unverified");
                        return s;
                    }
                    w52 = k52.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    w52.getClass();
                    return d("Facebook");
                }
                int f = mayaAccessibilityService.K().f() / 2;
                Iterator it = mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 5)).iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        C1937Sq e = MayaAccessibilityService.e((AccessibilityNodeInfo) next);
                        int abs = e != null ? Math.abs(((e.b + e.d) / 2) - f) : Integer.MAX_VALUE;
                        do {
                            Object next2 = it.next();
                            C1937Sq e2 = MayaAccessibilityService.e((AccessibilityNodeInfo) next2);
                            int abs2 = e2 != null ? Math.abs(((e2.b + e2.d) / 2) - f) : Integer.MAX_VALUE;
                            if (abs > abs2) {
                                abs = abs2;
                                next = next2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) next;
                if (accessibilityNodeInfo2 == null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "Screen pe kisi post ka Like button nahi dikha.", false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                        s2.put("_reason", "not_found");
                    }
                    return s2;
                }
                z = false;
                CharSequence contentDescription2 = accessibilityNodeInfo2.getContentDescription();
                String str3 = ((Object) contentDescription2) + "|" + accessibilityNodeInfo2.isSelected() + "|" + accessibilityNodeInfo2.isChecked();
                C1937Sq e3 = MayaAccessibilityService.e(accessibilityNodeInfo2);
                mayaAccessibilityService.h(accessibilityNodeInfo2);
                k52.Q = w52;
                k52.R = mayaAccessibilityService;
                k52.S = str3;
                k52.T = e3;
                k52.W = 2;
                if (AbstractC4040fJ2.d(1000L, k52) == enumC7579tT) {
                    return enumC7579tT;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                str = str3;
                c1937Sq = e3;
                accessibilityNodeInfo = (AccessibilityNodeInfo) SK.M(mayaAccessibilityService2.i(new C2382Wx0(mayaAccessibilityService2, c1937Sq, 1)));
                if (accessibilityNodeInfo == null) {
                }
                File file2 = W5.a;
                if (str2 != null) {
                    z = true;
                }
                AT0.l("FB like changed=", z);
                if (str2 == null) {
                }
                JSONObject s3 = AbstractC8195vw.s("success", "message", "Like daba diya, par confirm nahi hua - dekh lo.", true);
                if (!AbstractC2396Xa2.p("unverified")) {
                }
            }
        }
        k52 = new K52(this, cs);
        Object obj2 = k52.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = k52.W;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(CS cs) {
        L52 l52;
        int i;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        C5331kT0 c5331kT0;
        if (cs instanceof L52) {
            l52 = (L52) cs;
            int i2 = l52.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l52.T = i2 - Integer.MIN_VALUE;
                Object obj = l52.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = l52.T;
                if (i != 0) {
                    LX2.c(obj);
                    l52.Q = this;
                    l52.T = 1;
                    obj = f(l52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    w52 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        c5331kT0 = (C5331kT0) obj;
                        File file = W5.a;
                        W5.c("FB next move=".concat(IB0.q(c5331kT0.a)));
                        if (c5331kT0.a != 1) {
                            return AbstractC8195vw.s("success", "message", "Agla dikha diya.", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Aage nahi badha - feed ka end ya screen atki hui hai.", false);
                        if (AbstractC2396Xa2.p("nothing_to_do")) {
                            return s;
                        }
                        s.put("_reason", "nothing_to_do");
                        return s;
                    }
                    w52 = l52.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    w52.getClass();
                    return d("Facebook");
                }
                l52.Q = null;
                l52.T = 2;
                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                obj = mayaAccessibilityService.O(true, false, null, l52);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c5331kT0 = (C5331kT0) obj;
                File file2 = W5.a;
                W5.c("FB next move=".concat(IB0.q(c5331kT0.a)));
                if (c5331kT0.a != 1) {
                }
            }
        }
        l52 = new L52(this, cs);
        Object obj2 = l52.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = l52.T;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        M52 m52;
        int i;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        if (cs instanceof M52) {
            m52 = (M52) cs;
            int i2 = m52.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m52.T = i2 - Integer.MIN_VALUE;
                Object obj = m52.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = m52.T;
                if (i != 0) {
                    LX2.c(obj);
                    m52.Q = this;
                    m52.T = 1;
                    obj = f(m52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    w52 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj);
                            return AbstractC8195vw.s("success", "message", "Facebook Reels khol diye.", true);
                        }
                        mayaAccessibilityService2 = (MayaAccessibilityService) m52.Q;
                        LX2.c(obj);
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo != null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Facebook me Reels ka tab nahi mila.", false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s.put("_reason", "not_found");
                            }
                            return s;
                        }
                        mayaAccessibilityService2.h(accessibilityNodeInfo);
                        m52.Q = null;
                        m52.T = 3;
                        if (AbstractC4040fJ2.d(600L, m52) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return AbstractC8195vw.s("success", "message", "Facebook Reels khol diye.", true);
                    }
                    w52 = (W52) m52.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    w52.getClass();
                    return d("Facebook");
                }
                C1477Of c1477Of = new C1477Of(mayaAccessibilityService, 7);
                m52.Q = mayaAccessibilityService;
                m52.T = 2;
                Object p = w52.p(7000L, c1477Of, m52);
                if (p == enumC7579tT) {
                    return enumC7579tT;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                obj = p;
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo != null) {
                }
            }
        }
        m52 = new M52(this, cs);
        Object obj2 = m52.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = m52.T;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0145 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        N52 n52;
        int i;
        String str2;
        Object a;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        String concat;
        AccessibilityNodeInfo e;
        String str3;
        Object R;
        String str4;
        MayaAccessibilityService mayaAccessibilityService2;
        MayaAccessibilityService mayaAccessibilityService3;
        String str5;
        String str6;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Boolean bool;
        int i2 = 0;
        if (cs instanceof N52) {
            n52 = (N52) cs;
            int i3 = n52.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                n52.W = i3 - Integer.MIN_VALUE;
                Object obj = n52.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = n52.W;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Comment me kya likhna hai?", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    n52.Q = this;
                    str2 = str;
                    n52.R = str2;
                    n52.W = 1;
                    a = C3707e.a.a(2500L, n52);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    w52 = this;
                } else if (i == 1) {
                    String str7 = n52.R;
                    W52 w522 = n52.Q;
                    LX2.c(obj);
                    w52 = w522;
                    a = obj;
                    str2 = str7;
                } else if (i == 2) {
                    concat = n52.T;
                    mayaAccessibilityService = n52.S;
                    str3 = n52.R;
                    w52 = n52.Q;
                    LX2.c(obj);
                    e = (AccessibilityNodeInfo) obj;
                    if (e != null) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Comments khule par likhne ka box nahi mila.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s2.put("_reason", "not_found");
                        }
                        return s2;
                    }
                    str2 = str3;
                    AccessibilityNodeInfo accessibilityNodeInfo2 = e;
                    n52.Q = w52;
                    n52.R = str2;
                    n52.S = mayaAccessibilityService;
                    n52.T = concat;
                    n52.W = 3;
                    R = mayaAccessibilityService.R(accessibilityNodeInfo2, str2, n52);
                    if (R != enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = str2;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    obj = R;
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else if (i == 3) {
                    concat = n52.T;
                    mayaAccessibilityService2 = n52.S;
                    str4 = n52.R;
                    W52 w523 = n52.Q;
                    LX2.c(obj);
                    w52 = w523;
                    if (((Boolean) obj).booleanValue()) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Comment box me likh nahi paayi.", false);
                        if (!AbstractC2396Xa2.p("error")) {
                            s3.put("_reason", "error");
                        }
                        return s3;
                    }
                    P52 p52 = new P52(w52, mayaAccessibilityService2, i2);
                    n52.Q = w52;
                    n52.R = str4;
                    n52.S = mayaAccessibilityService2;
                    n52.T = concat;
                    n52.W = 4;
                    MayaAccessibilityService mayaAccessibilityService4 = mayaAccessibilityService2;
                    Object p = w52.p(4000L, p52, n52);
                    if (p == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService4;
                    str5 = concat;
                    str6 = str4;
                    obj = p;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    if (accessibilityNodeInfo != null) {
                    }
                } else {
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        bool = (Boolean) obj;
                        File file = W5.a;
                        AT0.l("IG comment posted=", bool == null);
                        if (bool == null) {
                            return AbstractC8195vw.s("success", "message", "Comment post kar diya.", true);
                        }
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Post dabaya par comment box khaali nahi hua - confirm nahi. Dekh lo.", false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s4;
                        }
                        s4.put("_reason", "error");
                        return s4;
                    }
                    String str8 = n52.T;
                    mayaAccessibilityService3 = n52.S;
                    String str9 = n52.R;
                    w52 = n52.Q;
                    LX2.c(obj);
                    str5 = str8;
                    str6 = str9;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    if (accessibilityNodeInfo != null) {
                        JSONObject s5 = AbstractC8195vw.s("success", "message", "Comment likh diya par Post ka button nahi mila - post NAHI hua.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s5.put("_reason", "not_found");
                        }
                        return s5;
                    }
                    mayaAccessibilityService3.h(accessibilityNodeInfo);
                    C6614pb1 c6614pb1 = new C6614pb1(w52, mayaAccessibilityService3, str5, str6, 11);
                    n52.Q = null;
                    n52.R = null;
                    n52.S = null;
                    n52.T = null;
                    n52.W = 5;
                    obj = w52.p(4000L, c6614pb1, n52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bool = (Boolean) obj;
                    File file2 = W5.a;
                    AT0.l("IG comment posted=", bool == null);
                    if (bool == null) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    JSONObject s6 = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                    if (!AbstractC2396Xa2.p("needs_permission")) {
                        s6.put("_reason", "needs_permission");
                    }
                    return s6;
                }
                concat = "com.instagram.android:id/".concat("layout_comment_thread_edittext_multiline");
                w52.getClass();
                e = e(mayaAccessibilityService, concat);
                if (e != null) {
                    AccessibilityNodeInfo accessibilityNodeInfo22 = e;
                    n52.Q = w52;
                    n52.R = str2;
                    n52.S = mayaAccessibilityService;
                    n52.T = concat;
                    n52.W = 3;
                    R = mayaAccessibilityService.R(accessibilityNodeInfo22, str2, n52);
                    if (R != enumC7579tT) {
                    }
                } else {
                    AccessibilityNodeInfo q = q(mayaAccessibilityService, "com.instagram.android:id/".concat("row_feed_button_comment"));
                    if (q == null) {
                        JSONObject s7 = AbstractC8195vw.s("success", "message", "Screen pe kisi post ka Comment button nahi hai (reel ho to instagram_reels).", false);
                        if (!AbstractC2396Xa2.p("nothing_to_do")) {
                            s7.put("_reason", "nothing_to_do");
                        }
                        return s7;
                    }
                    mayaAccessibilityService.h(q);
                    O52 o52 = new O52(w52, mayaAccessibilityService, concat, i2);
                    n52.Q = w52;
                    n52.R = str2;
                    n52.S = mayaAccessibilityService;
                    n52.T = concat;
                    n52.W = 2;
                    str3 = str2;
                    obj = w52.p(7000L, o52, n52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    e = (AccessibilityNodeInfo) obj;
                    if (e != null) {
                    }
                }
            }
        }
        n52 = new N52(this, cs);
        Object obj2 = n52.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = n52.W;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b9, code lost:
    
        if (r12.equals("follow back") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        r12 = defpackage.EnumC3951ey0.N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00da, code lost:
    
        if (r12.equals("follow") == false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(CS cs) {
        Q52 q52;
        int i;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        EnumC3951ey0 enumC3951ey0;
        EnumC3951ey0 enumC3951ey02;
        int i2;
        String name;
        int i3 = 1;
        if (cs instanceof Q52) {
            q52 = (Q52) cs;
            int i4 = q52.T;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                q52.T = i4 - Integer.MIN_VALUE;
                Object obj = q52.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = q52.T;
                String str = null;
                if (i != 0) {
                    LX2.c(obj);
                    q52.Q = this;
                    q52.T = 1;
                    obj = C3707e.a.a(2500L, q52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    w52 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        enumC3951ey02 = (EnumC3951ey0) obj;
                        File file = W5.a;
                        if (enumC3951ey02 != null && (name = enumC3951ey02.name()) != null) {
                            str = name.toLowerCase(Locale.ROOT);
                        }
                        YK1.d("IG follow result=", str);
                        i2 = enumC3951ey02 != null ? -1 : I52.a[enumC3951ey02.ordinal()];
                        if (i2 != 1) {
                            return AbstractC8195vw.s("success", "message", "Follow kar diya.", true);
                        }
                        if (i2 == 2) {
                            return AbstractC8195vw.s("success", "message", "Private account hai - follow request bhej di.", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Follow dabaya par screen pe 'Following' nahi aaya - dekh lo.", false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s;
                        }
                        s.put("_reason", "error");
                        return s;
                    }
                    w52 = q52.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                    if (!AbstractC2396Xa2.p("needs_permission")) {
                        s2.put("_reason", "needs_permission");
                    }
                    return s2;
                }
                String concat = "com.instagram.android:id/".concat("profile_header_follow_button");
                w52.getClass();
                AccessibilityNodeInfo e = e(mayaAccessibilityService, concat);
                if (e == null) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "Screen pe kisi profile ka Follow button nahi hai - pehle profile kholo.", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s3.put("_reason", "nothing_to_do");
                    }
                    return s3;
                }
                CharSequence text = e.getText();
                String obj2 = text != null ? text.toString() : null;
                if (obj2 == null) {
                    obj2 = "";
                }
                String lowerCase = AbstractC1564Pa2.s0(obj2).toString().toLowerCase(Locale.ROOT);
                switch (lowerCase.hashCode()) {
                    case -1268958287:
                        break;
                    case 693933934:
                        if (lowerCase.equals("requested")) {
                            enumC3951ey0 = EnumC3951ey0.P;
                            break;
                        }
                        enumC3951ey0 = EnumC3951ey0.Q;
                        break;
                    case 765915793:
                        if (lowerCase.equals("following")) {
                            enumC3951ey0 = EnumC3951ey0.O;
                            break;
                        }
                        enumC3951ey0 = EnumC3951ey0.Q;
                        break;
                    case 1537892342:
                        break;
                    default:
                        enumC3951ey0 = EnumC3951ey0.Q;
                        break;
                }
                int ordinal = enumC3951ey0.ordinal();
                if (ordinal == 1) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Ise pehle se follow kar rahe ho.", true);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s4.put("_reason", "nothing_to_do");
                    }
                    return s4;
                }
                if (ordinal == 2) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", "Follow request pehle se bheji hui hai.", true);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s5.put("_reason", "nothing_to_do");
                    }
                    return s5;
                }
                mayaAccessibilityService.h(e);
                P52 p52 = new P52(w52, mayaAccessibilityService, i3);
                q52.Q = null;
                q52.T = 2;
                obj = w52.p(4000L, p52, q52);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                enumC3951ey02 = (EnumC3951ey0) obj;
                File file2 = W5.a;
                if (enumC3951ey02 != null) {
                    str = name.toLowerCase(Locale.ROOT);
                }
                YK1.d("IG follow result=", str);
                if (enumC3951ey02 != null) {
                }
                if (i2 != 1) {
                }
            }
        }
        q52 = new Q52(this, cs);
        Object obj3 = q52.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = q52.T;
        String str2 = null;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj3;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c9, code lost:
    
        if (r10.equals("liked") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e2, code lost:
    
        r5 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00de, code lost:
    
        if (r10.equals("unlike") == false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        R52 r52;
        int i;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        if (cs instanceof R52) {
            r52 = (R52) cs;
            int i2 = r52.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r52.T = i2 - Integer.MIN_VALUE;
                Object obj = r52.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = r52.T;
                if (i != 0) {
                    LX2.c(obj);
                    r52.Q = this;
                    r52.T = 1;
                    obj = C3707e.a.a(2500L, r52);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    w52 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        bool2 = (Boolean) obj;
                        File file = W5.a;
                        bool3 = Boolean.TRUE;
                        W5.c("IG like done=" + TX2.b(bool2, bool3));
                        if (!TX2.b(bool2, bool3)) {
                            return AbstractC8195vw.s("success", "message", "Post like kar diya.", true);
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", "Like daba diya, par 'Liked' confirm nahi hua - dekh lo.", true);
                        if (AbstractC2396Xa2.p("unverified")) {
                            return s;
                        }
                        s.put("_reason", "unverified");
                        return s;
                    }
                    w52 = r52.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                    if (!AbstractC2396Xa2.p("needs_permission")) {
                        s2.put("_reason", "needs_permission");
                    }
                    return s2;
                }
                String concat = "com.instagram.android:id/".concat("row_feed_button_like");
                w52.getClass();
                AccessibilityNodeInfo q = q(mayaAccessibilityService, concat);
                if (q == null) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "Screen pe kisi post ka Like button nahi hai (reel ho to instagram_reels).", false);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s3.put("_reason", "nothing_to_do");
                    }
                    return s3;
                }
                CharSequence contentDescription = q.getContentDescription();
                String obj2 = contentDescription != null ? contentDescription.toString() : null;
                if (obj2 == null) {
                    obj2 = "";
                }
                String lowerCase = AbstractC1564Pa2.s0(obj2).toString().toLowerCase(Locale.ROOT);
                int hashCode = lowerCase.hashCode();
                if (hashCode != -840447568) {
                    if (hashCode != 3321751) {
                        if (hashCode == 102974381) {
                        }
                    } else if (lowerCase.equals("like")) {
                        bool = Boolean.FALSE;
                    }
                    bool = null;
                }
                if (TX2.b(bool, Boolean.TRUE)) {
                    JSONObject s4 = AbstractC8195vw.s("success", "message", "Ye post pehle se like hai.", true);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s4.put("_reason", "nothing_to_do");
                    }
                    return s4;
                }
                C1937Sq e = MayaAccessibilityService.e(q);
                mayaAccessibilityService.h(q);
                GR0 gr0 = new GR0(mayaAccessibilityService, concat, e, w52);
                r52.Q = null;
                r52.T = 2;
                obj = w52.p(4000L, gr0, r52);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                bool2 = (Boolean) obj;
                File file2 = W5.a;
                bool3 = Boolean.TRUE;
                W5.c("IG like done=" + TX2.b(bool2, bool3));
                if (!TX2.b(bool2, bool3)) {
                }
            }
        }
        r52 = new R52(this, cs);
        Object obj3 = r52.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = r52.T;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj3;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0198 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, CS cs) {
        S52 s52;
        String str2;
        Object a;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo e;
        String str3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Boolean bool;
        int i = 2;
        if (cs instanceof S52) {
            s52 = (S52) cs;
            int i2 = s52.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s52.V = i2 - Integer.MIN_VALUE;
                Object obj = s52.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (s52.V) {
                    case 0:
                        LX2.c(obj);
                        if (AbstractC2396Xa2.p(str)) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Message me kya likhna hai?", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        s52.Q = this;
                        str2 = str;
                        s52.R = str2;
                        s52.V = 1;
                        a = C3707e.a.a(2500L, s52);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        w52 = this;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                            if (!AbstractC2396Xa2.p("needs_permission")) {
                                s2.put("_reason", "needs_permission");
                            }
                            return s2;
                        }
                        String concat = "com.instagram.android:id/".concat("row_thread_composer_edittext");
                        w52.getClass();
                        e = e(mayaAccessibilityService, concat);
                        if (e == null) {
                            AccessibilityNodeInfo e2 = e(mayaAccessibilityService, "com.instagram.android:id/".concat("button_container"));
                            if (e2 != null) {
                                CharSequence contentDescription = e2.getContentDescription();
                                if (!AbstractC2396Xa2.o(contentDescription != null ? contentDescription.toString() : null, "Message")) {
                                    e2 = null;
                                }
                                if (e2 != null) {
                                    mayaAccessibilityService.h(e2);
                                    P52 p52 = new P52(w52, mayaAccessibilityService, i);
                                    s52.Q = w52;
                                    s52.R = str2;
                                    s52.S = mayaAccessibilityService;
                                    s52.V = 2;
                                    Object p = w52.p(7000L, p52, s52);
                                    if (p == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    str3 = str2;
                                    obj = p;
                                    e = (AccessibilityNodeInfo) obj;
                                    if (e != null) {
                                        JSONObject s3 = AbstractC8195vw.s("success", "message", "DM nahi khula.", false);
                                        if (!AbstractC2396Xa2.p("error")) {
                                            s3.put("_reason", "error");
                                        }
                                        return s3;
                                    }
                                    str2 = str3;
                                }
                            }
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "Screen pe na DM khula hai na kisi profile ka Message button - pehle profile kholo.", false);
                            if (!AbstractC2396Xa2.p("nothing_to_do")) {
                                s4.put("_reason", "nothing_to_do");
                            }
                            return s4;
                        }
                        s52.Q = w52;
                        s52.R = mayaAccessibilityService;
                        s52.S = null;
                        s52.V = 3;
                        obj = mayaAccessibilityService.R(e, str2, s52);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        if (((Boolean) obj).booleanValue()) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", "Message box me likh nahi paayi.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s5.put("_reason", "error");
                            }
                            return s5;
                        }
                        s52.Q = w52;
                        s52.R = mayaAccessibilityService;
                        s52.V = 4;
                        if (AbstractC4040fJ2.d(600L, s52) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        C1477Of c1477Of = new C1477Of(mayaAccessibilityService, 8);
                        s52.Q = w52;
                        s52.R = mayaAccessibilityService;
                        s52.V = 5;
                        obj = w52.p(4000L, c1477Of, s52);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo == null) {
                            JSONObject s6 = AbstractC8195vw.s("success", "message", "Message likh diya par Send ka button nahi mila - bheja NAHI. User Send daba de.", false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s6.put("_reason", "not_found");
                            }
                            return s6;
                        }
                        mayaAccessibilityService.h(accessibilityNodeInfo);
                        P52 p522 = new P52(w52, mayaAccessibilityService, 3);
                        s52.Q = null;
                        s52.R = null;
                        s52.V = 6;
                        obj = w52.p(4000L, p522, s52);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        bool = (Boolean) obj;
                        File file = W5.a;
                        AT0.l("IG dm sent=", bool == null);
                        if (bool == null) {
                            return AbstractC8195vw.s("success", "message", "Instagram pe message bhej diya.", true);
                        }
                        JSONObject s7 = AbstractC8195vw.s("success", "message", "Send dabaya par message box khaali nahi hua - bheja gaya ya nahi, confirm nahi. Screen dekh lo.", false);
                        if (AbstractC2396Xa2.p("error")) {
                            return s7;
                        }
                        s7.put("_reason", "error");
                        return s7;
                    case 1:
                        String str4 = (String) s52.R;
                        w52 = s52.Q;
                        LX2.c(obj);
                        a = obj;
                        str2 = str4;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        MayaAccessibilityService mayaAccessibilityService2 = s52.S;
                        String str5 = (String) s52.R;
                        w52 = s52.Q;
                        LX2.c(obj);
                        str3 = str5;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        e = (AccessibilityNodeInfo) obj;
                        if (e != null) {
                        }
                        break;
                    case 3:
                        MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) s52.R;
                        W52 w522 = s52.Q;
                        LX2.c(obj);
                        w52 = w522;
                        mayaAccessibilityService = mayaAccessibilityService3;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 4:
                        MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) s52.R;
                        W52 w523 = s52.Q;
                        LX2.c(obj);
                        w52 = w523;
                        mayaAccessibilityService = mayaAccessibilityService4;
                        C1477Of c1477Of2 = new C1477Of(mayaAccessibilityService, 8);
                        s52.Q = w52;
                        s52.R = mayaAccessibilityService;
                        s52.V = 5;
                        obj = w52.p(4000L, c1477Of2, s52);
                        if (obj == enumC7579tT) {
                        }
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo == null) {
                        }
                        break;
                    case 5:
                        MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) s52.R;
                        W52 w524 = s52.Q;
                        LX2.c(obj);
                        w52 = w524;
                        mayaAccessibilityService = mayaAccessibilityService5;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo == null) {
                        }
                        break;
                    case 6:
                        LX2.c(obj);
                        bool = (Boolean) obj;
                        File file2 = W5.a;
                        AT0.l("IG dm sent=", bool == null);
                        if (bool == null) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        s52 = new S52(this, cs);
        Object obj2 = s52.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (s52.V) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, CS cs) {
        T52 t52;
        int i;
        Object a;
        W52 w52;
        String str2;
        MayaAccessibilityService mayaAccessibilityService;
        Object rk1;
        String str3;
        String str4;
        int i2 = 1;
        if (cs instanceof T52) {
            t52 = (T52) cs;
            int i3 = t52.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                t52.U = i3 - Integer.MIN_VALUE;
                Object obj = t52.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = t52.U;
                if (i != 0) {
                    LX2.c(obj);
                    String g = KX2.g(str);
                    if (g == null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Username chahiye (jaise natgeo). Naam se dhoondhna ho to instagram(action=search_user).", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    t52.Q = this;
                    t52.R = g;
                    t52.U = 1;
                    a = C3707e.a.a(2500L, t52);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    w52 = this;
                    str2 = g;
                    obj = a;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = (String) t52.Q;
                        LX2.c(obj);
                        str4 = (String) obj;
                        File file = W5.a;
                        AT0.l("IG profile open found=", str4 == null);
                        if (str4 == null) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("@", str3, " ki profile khol di."), true);
                        }
                        JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("@", str3, " ki profile nahi khuli - username sahi hai? (search_user se dhoondh lo)"), false);
                        if (AbstractC2396Xa2.p("not_found")) {
                            return s2;
                        }
                        s2.put("_reason", "not_found");
                        return s2;
                    }
                    str2 = t52.R;
                    w52 = (W52) t52.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                    if (!AbstractC2396Xa2.p("needs_permission")) {
                        s3.put("_reason", "needs_permission");
                    }
                    return s3;
                }
                try {
                    w52.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("instagram://user?username=" + str2)).setPackage("com.instagram.android").addFlags(268435456));
                    rk1 = C0589Fq2.a;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (!(!(rk1 instanceof RK1))) {
                    w52.getClass();
                    return d("Instagram");
                }
                O52 o52 = new O52(w52, mayaAccessibilityService, str2, i2);
                t52.Q = str2;
                t52.R = null;
                t52.U = 2;
                obj = w52.p(7000L, o52, t52);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = str2;
                str4 = (String) obj;
                File file2 = W5.a;
                AT0.l("IG profile open found=", str4 == null);
                if (str4 == null) {
                }
            }
        }
        t52 = new T52(this, cs);
        Object obj2 = t52.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = t52.U;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x017f, code lost:
    
        if (r1 == null) goto L70;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0193 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(String str, CS cs) {
        U52 u52;
        String str2;
        Object a;
        W52 w52;
        MayaAccessibilityService mayaAccessibilityService;
        String str3;
        MayaAccessibilityService mayaAccessibilityService2;
        W52 w522;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        W52 w523;
        MayaAccessibilityService mayaAccessibilityService3;
        AccessibilityNodeInfo e;
        String str4;
        String str5;
        List list;
        int i = 5;
        if (cs instanceof U52) {
            u52 = (U52) cs;
            int i2 = u52.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u52.V = i2 - Integer.MIN_VALUE;
                Object obj = u52.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i3 = 0;
                switch (u52.V) {
                    case 0:
                        LX2.c(obj);
                        if (AbstractC2396Xa2.p(str)) {
                            JSONObject s = AbstractC8195vw.s("success", "message", "Kisko dhoondhna hai?", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s.put("_reason", "needs_input");
                            }
                            return s;
                        }
                        u52.Q = this;
                        str2 = str;
                        u52.R = str2;
                        u52.V = 1;
                        a = C3707e.a.a(2500L, u52);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        w52 = this;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                            if (!AbstractC2396Xa2.p("needs_permission")) {
                                s2.put("_reason", "needs_permission");
                            }
                            return s2;
                        }
                        Intent launchIntentForPackage = w52.a.getPackageManager().getLaunchIntentForPackage("com.instagram.android");
                        if (launchIntentForPackage == null) {
                            return d("Instagram");
                        }
                        try {
                            w52.a.startActivity(launchIntentForPackage.addFlags(268435456));
                        } catch (Throwable unused) {
                        }
                        P52 p52 = new P52(w52, mayaAccessibilityService, i);
                        u52.Q = w52;
                        u52.R = str2;
                        u52.S = mayaAccessibilityService;
                        u52.V = 2;
                        Object p = w52.p(7000L, p52, u52);
                        if (p == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str3 = str2;
                        obj = p;
                        W52 w524 = w52;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        w522 = w524;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo != null) {
                            w522.getClass();
                            return d("Instagram");
                        }
                        mayaAccessibilityService2.h(accessibilityNodeInfo);
                        P52 p522 = new P52(w522, mayaAccessibilityService2, 4);
                        u52.Q = w522;
                        u52.R = str3;
                        u52.S = mayaAccessibilityService2;
                        u52.V = 3;
                        obj = w522.p(7000L, p522, u52);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo2 != null) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", "Instagram ka search box nahi mila.", false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s3.put("_reason", "not_found");
                            }
                            return s3;
                        }
                        mayaAccessibilityService2.h(accessibilityNodeInfo2);
                        u52.Q = w522;
                        u52.R = str3;
                        u52.S = mayaAccessibilityService2;
                        u52.V = 4;
                        if (AbstractC4040fJ2.d(600L, u52) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        MayaAccessibilityService mayaAccessibilityService4 = mayaAccessibilityService2;
                        w523 = w522;
                        mayaAccessibilityService3 = mayaAccessibilityService4;
                        String concat = "com.instagram.android:id/".concat("action_bar_search_edit_text");
                        w523.getClass();
                        e = e(mayaAccessibilityService3, concat);
                        if (e != null) {
                            if (!e.isEditable()) {
                                e = null;
                                break;
                            }
                        }
                        e = mayaAccessibilityService3.r();
                        u52.Q = w523;
                        u52.R = str3;
                        u52.S = mayaAccessibilityService3;
                        u52.V = 5;
                        obj = mayaAccessibilityService3.R(e, str3, u52);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        str4 = str3;
                        if (((Boolean) obj).booleanValue()) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "Search box me likh nahi paayi.", false);
                            if (!AbstractC2396Xa2.p("error")) {
                                s4.put("_reason", "error");
                            }
                            return s4;
                        }
                        C1477Of c1477Of = new C1477Of(mayaAccessibilityService3, 9);
                        u52.Q = str4;
                        u52.R = null;
                        u52.S = null;
                        u52.V = 6;
                        obj = w523.p(7000L, c1477Of, u52);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str5 = str4;
                        list = (List) obj;
                        if (list != null) {
                            JSONObject s5 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str5, "' ke liye koi account nahi dikha."), false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s5.put("_reason", "not_found");
                            }
                            return s5;
                        }
                        File file = W5.a;
                        W5.c("IG search results=" + list.size());
                        List l0 = SK.l0(list, 6);
                        ArrayList arrayList = new ArrayList(UK.t(l0, 10));
                        for (Object obj2 : l0) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                TK.s();
                                throw null;
                            }
                            C1727Qp1 c1727Qp1 = (C1727Qp1) obj2;
                            arrayList.add(i4 + ". @" + ((String) c1727Qp1.N) + " (" + ((String) c1727Qp1.O) + ")");
                            i3 = i4;
                        }
                        return AbstractC8195vw.s("success", "message", AT0.i("Instagram pe '", str5, "' ke accounts:\n", SK.R(arrayList, "\n", null, null, null, 62), "\nSahi wala chun ke instagram(action=open_profile, username=...)."), true);
                    case 1:
                        String str6 = u52.R;
                        w52 = (W52) u52.Q;
                        LX2.c(obj);
                        a = obj;
                        str2 = str6;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        MayaAccessibilityService mayaAccessibilityService5 = u52.S;
                        String str7 = u52.R;
                        W52 w525 = (W52) u52.Q;
                        LX2.c(obj);
                        str3 = str7;
                        mayaAccessibilityService2 = mayaAccessibilityService5;
                        w522 = w525;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo != null) {
                        }
                        break;
                    case 3:
                        mayaAccessibilityService2 = u52.S;
                        String str8 = u52.R;
                        w522 = (W52) u52.Q;
                        LX2.c(obj);
                        str3 = str8;
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo2 != null) {
                        }
                        break;
                    case 4:
                        mayaAccessibilityService3 = u52.S;
                        String str9 = u52.R;
                        W52 w526 = (W52) u52.Q;
                        LX2.c(obj);
                        str3 = str9;
                        w523 = w526;
                        String concat2 = "com.instagram.android:id/".concat("action_bar_search_edit_text");
                        w523.getClass();
                        e = e(mayaAccessibilityService3, concat2);
                        if (e != null) {
                        }
                        e = mayaAccessibilityService3.r();
                        u52.Q = w523;
                        u52.R = str3;
                        u52.S = mayaAccessibilityService3;
                        u52.V = 5;
                        obj = mayaAccessibilityService3.R(e, str3, u52);
                        if (obj != enumC7579tT) {
                        }
                        break;
                    case 5:
                        mayaAccessibilityService3 = u52.S;
                        str4 = u52.R;
                        w523 = (W52) u52.Q;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 6:
                        str5 = (String) u52.Q;
                        LX2.c(obj);
                        list = (List) obj;
                        if (list != null) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        u52 = new U52(this, cs);
        Object obj3 = u52.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i32 = 0;
        switch (u52.V) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(long j, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        V52 v52;
        int i;
        long currentTimeMillis;
        if (cs instanceof V52) {
            v52 = (V52) cs;
            int i2 = v52.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                v52.U = i2 - Integer.MIN_VALUE;
                Object obj = v52.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = v52.U;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis() + j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = v52.R;
                    interfaceC0439Ef0 = v52.Q;
                    LX2.c(obj);
                }
                while (System.currentTimeMillis() < currentTimeMillis) {
                    Object a = interfaceC0439Ef0.a();
                    if (a != null) {
                        return a;
                    }
                    v52.Q = interfaceC0439Ef0;
                    v52.R = currentTimeMillis;
                    v52.U = 1;
                    if (AbstractC4040fJ2.d(300L, v52) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return null;
            }
        }
        v52 = new V52(this, cs);
        Object obj2 = v52.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = v52.U;
        if (i != 0) {
        }
        while (System.currentTimeMillis() < currentTimeMillis) {
        }
        return null;
    }
}
