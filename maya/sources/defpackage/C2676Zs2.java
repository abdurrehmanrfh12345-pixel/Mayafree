package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: Zs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2676Zs2 implements InterfaceC6659pm2 {
    public final Context a;
    public final List b = TK.m("set_torch", "set_volume", "adjust_volume", "get_sound_status", "set_brightness", "set_auto_brightness", "set_ringer_mode", "type_text", "fill_form", "press_keys", "lock_device", "get_battery_status", "read_clipboard", "write_clipboard", "take_screenshot", "open_wifi_settings", "open_bluetooth_settings", "open_hotspot_settings", "disable_battery_optimization", "open_settings", "settings_toggle", "compose_email", "wait");
    public volatile IX1 c;

    public C2676Zs2(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x006e -> B:10:0x0071). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m(C2676Zs2 c2676Zs2, AccessibilityNodeInfo accessibilityNodeInfo, String str, MayaAccessibilityService mayaAccessibilityService, String str2, CS cs) {
        C2052Ts2 c2052Ts2;
        int i;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        C2676Zs2 c2676Zs22;
        long currentTimeMillis;
        C2052Ts2 c2052Ts22;
        String str3;
        String str4;
        Object rk1;
        CharSequence text;
        if (cs instanceof C2052Ts2) {
            C2052Ts2 c2052Ts23 = (C2052Ts2) cs;
            int i2 = c2052Ts23.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2052Ts23.X = i2 - Integer.MIN_VALUE;
                c2052Ts2 = c2052Ts23;
                Object obj = c2052Ts2.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2052Ts2.X;
                if (i != 0) {
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    c2676Zs22 = c2676Zs2;
                    currentTimeMillis = System.currentTimeMillis() + 2500;
                    c2052Ts22 = c2052Ts2;
                    str3 = str2;
                    str4 = str;
                    if (System.currentTimeMillis() >= currentTimeMillis) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c2052Ts2.V;
                    String str5 = c2052Ts2.U;
                    MayaAccessibilityService mayaAccessibilityService3 = c2052Ts2.T;
                    str4 = c2052Ts2.S;
                    AccessibilityNodeInfo accessibilityNodeInfo3 = c2052Ts2.R;
                    C2676Zs2 c2676Zs23 = c2052Ts2.Q;
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    accessibilityNodeInfo2 = accessibilityNodeInfo3;
                    c2052Ts22 = c2052Ts2;
                    str3 = str5;
                    c2676Zs22 = c2676Zs23;
                    try {
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = Boolean.valueOf(accessibilityNodeInfo2.refresh());
                    Object obj2 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    boolean booleanValue = ((Boolean) rk1).booleanValue();
                    String str6 = null;
                    if (booleanValue && (text = accessibilityNodeInfo2.getText()) != null) {
                        str6 = text.toString();
                    }
                    List list = AbstractC1672Qb2.a;
                    boolean z = !booleanValue;
                    boolean z2 = !mayaAccessibilityService2.L().equals(str3);
                    if (!z) {
                        if (str6 == null) {
                            str6 = "";
                        }
                        if (!AbstractC2396Xa2.p(str6)) {
                            if (AbstractC1672Qb2.d(str4, str6) || (!TX2.b(AbstractC1564Pa2.s0(str6).toString(), AbstractC1564Pa2.s0(str4).toString()) && AbstractC1564Pa2.x(str6, AbstractC1564Pa2.s0(str4).toString(), false))) {
                                z2 = false;
                            }
                            if (z2) {
                                return Boolean.TRUE;
                            }
                            if (System.currentTimeMillis() >= currentTimeMillis) {
                                return Boolean.FALSE;
                            }
                            c2052Ts22.Q = c2676Zs22;
                            c2052Ts22.R = accessibilityNodeInfo2;
                            c2052Ts22.S = str4;
                            c2052Ts22.T = mayaAccessibilityService2;
                            c2052Ts22.U = str3;
                            c2052Ts22.V = currentTimeMillis;
                            c2052Ts22.X = 1;
                            if (AbstractC4040fJ2.d(150L, c2052Ts22) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            rk1 = Boolean.valueOf(accessibilityNodeInfo2.refresh());
                            Object obj22 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                            }
                            boolean booleanValue2 = ((Boolean) rk1).booleanValue();
                            String str62 = null;
                            if (booleanValue2) {
                                str62 = text.toString();
                            }
                            List list2 = AbstractC1672Qb2.a;
                            boolean z3 = !booleanValue2;
                            boolean z22 = !mayaAccessibilityService2.L().equals(str3);
                            if (!z3) {
                            }
                        }
                    }
                    z22 = true;
                    if (z22) {
                    }
                    if (System.currentTimeMillis() >= currentTimeMillis) {
                    }
                }
            }
        }
        c2052Ts2 = new DS(cs);
        Object obj3 = c2052Ts2.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2052Ts2.X;
        if (i != 0) {
        }
    }

    public static JSONObject n(HX1 hx1, boolean z, AbstractC2871ae2 abstractC2871ae2) {
        C3122be2 c3122be2;
        String i;
        List list = AbstractC3873ee2.a;
        String str = z ? "on" : "off";
        boolean z2 = abstractC2871ae2 instanceof C2096Ud2;
        String str2 = hx1.N;
        if (z2) {
            StringBuilder h = AbstractC8232w42.h(str2, " ", str, " kar diya - phone khud bata raha hai ki ab ", str);
            h.append(" hai.");
            c3122be2 = new C3122be2(h.toString(), null, true);
        } else if (abstractC2871ae2 instanceof C1992Td2) {
            c3122be2 = ((C1992Td2) abstractC2871ae2).a ? new C3122be2(AbstractC2628Zg2.l(str2, " ka switch screen pe pehle se ", str, " dikh raha hai, isliye kuch dabaya nahi."), "nothing_to_do", true) : new C3122be2(AbstractC2628Zg2.l(str2, " pehle se ", str, " hai, kuch badalna nahi pada."), "nothing_to_do", true);
        } else if (abstractC2871ae2.equals(C2512Yd2.a)) {
            StringBuilder h2 = AbstractC8232w42.h(str2, " ", str, " NAHI hua: uska switch main khud nahi daba paayi. ", str2);
            AbstractC3637di0.o(h2, " ka page screen pe khula hai - user se bolo wahan ", str2, " wala switch khud ", str);
            h2.append(" kar de. 'Kar diya' mat bolo.");
            c3122be2 = new C3122be2(h2.toString(), "opened_panel", false);
        } else {
            if (abstractC2871ae2 instanceof C2616Zd2) {
                i = ((C2616Zd2) abstractC2871ae2).a.a(z) ? AbstractC1815Rl1.g(" (screen pe switch ", str, " dikh raha hai, par phone ne maana nahi)") : "";
                StringBuilder h3 = AbstractC8232w42.h(str2, " ", str, " karne ki koshish ki, par phone abhi bhi ", str);
                AbstractC3637di0.o(h3, " nahi bata raha - ", str, " NAHI hua", i);
                h3.append(". Ho sakta hai phone ne screen pe kuch poocha ho ya mana kiya ho: user ek baar screen dekh le. Dobara mat dabana, 'kar diya' mat bolo.");
                c3122be2 = new C3122be2(h3.toString(), "pressed_not_confirmed", false);
            } else if (abstractC2871ae2.equals(C2512Yd2.c)) {
                c3122be2 = new C3122be2(AbstractC2628Zg2.l(str2, " ka switch dabaya aur screen pe ab ", str, " dikh raha hai, par is phone pe system se pakka nahi kar saki. User ko bolo ek nazar dekh le; pakka 'ho gaya' mat bolo."), "unverified", true);
            } else if (abstractC2871ae2.equals(C2512Yd2.b)) {
                c3122be2 = new C3122be2(AbstractC2628Zg2.l(str2, " ka switch dabaya, par is phone pe na system se pata chal raha hai na screen se ki ", str, " hua ya nahi. User ko bolo dekh ke bata de; 'ho gaya' mat bolo, aur dobara mat dabana."), "unverified", true);
            } else if (abstractC2871ae2 instanceof C2304Wd2) {
                C2304Wd2 c2304Wd2 = (C2304Wd2) abstractC2871ae2;
                i = c2304Wd2.b ? AT0.i(" Tab tak ", str2, " ka page kholne ko bhej diya hai: dikhe to user wahan khud ", str, " kar le.") : "";
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                sb.append(" NAHI hua. ");
                c3122be2 = new C3122be2(AbstractC6454oy.g(sb, c2304Wd2.c, i), "needs_permission", false);
            } else if (abstractC2871ae2 instanceof C2200Vd2) {
                StringBuilder h4 = AbstractC8232w42.h(str2, " ", str, " NAHI hua: phone lock hai (ya screen band hai), switch tak nahi pahunch sakti. ", ((C2200Vd2) abstractC2871ae2).a ? AbstractC5894mj.j(str2, " ka page kholne ko bhej diya hai, unlock karte hi saamne hoga. ") : "");
                h4.append("Unlock karke phir bolo.");
                c3122be2 = new C3122be2(h4.toString(), "needs_permission", false);
            } else {
                if (!(abstractC2871ae2 instanceof C2408Xd2)) {
                    throw new RuntimeException();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                sb2.append(" NAHI hua: ");
                c3122be2 = new C3122be2(AbstractC6454oy.g(sb2, ((C2408Xd2) abstractC2871ae2).a, " Kuch badla nahi."), "blocked_by_os", false);
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", c3122be2.a);
        jSONObject.put("message", c3122be2.b);
        String str3 = c3122be2.c;
        if (str3 != null && !AbstractC2396Xa2.p(str3)) {
            jSONObject.put("_reason", str3);
        }
        return jSONObject;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("set_torch"), C0573Fm2.a("set_volume"), C0573Fm2.a("adjust_volume"), C0573Fm2.a("get_sound_status"), C0573Fm2.a("set_brightness"), C0573Fm2.a("set_auto_brightness"), C0573Fm2.a("set_ringer_mode"), C0573Fm2.a("type_text"), C0573Fm2.a("fill_form"), C0573Fm2.a("press_keys"), C0573Fm2.a("get_battery_status"), C0573Fm2.a("read_clipboard"), C0573Fm2.a("write_clipboard"), C0573Fm2.a("lock_device"), C0573Fm2.a("take_screenshot"), C0573Fm2.a("open_wifi_settings"), C0573Fm2.a("open_bluetooth_settings"), C0573Fm2.a("open_hotspot_settings"), C0573Fm2.a("disable_battery_optimization"), C0573Fm2.a("open_settings"), C0573Fm2.a("settings_toggle"), C0573Fm2.a("compose_email"), C0573Fm2.a("wait"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x06d1, code lost:
    
        if (r1.equals("decrease") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x074c, code lost:
    
        r1 = r7 - java.lang.Math.round(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x072f, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x077e, code lost:
    
        r1 = defpackage.BU2.l(r1, r4, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0784, code lost:
    
        r3.setStreamVolume(3, r1, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0787, code lost:
    
        if (r6 <= 0) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0789, code lost:
    
        r1 = (r1 * 100) / r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0793, code lost:
    
        r2 = new org.json.JSONObject();
        r2.put("success", true);
        r2.put("message", "Media volume " + r1 + "% 🔊");
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0792, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x07b4, code lost:
    
        r2 = defpackage.AbstractC8195vw.s("success", "message", "Volume change ke liye Do-Not-Disturb access chahiye ho sakta hai.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x06db, code lost:
    
        if (r1.equals("raise") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x06df, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0776, code lost:
    
        r1 = java.lang.Math.round(r2) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x06e8, code lost:
    
        if (r1.equals("lower") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x06f2, code lost:
    
        if (r1.equals("increase") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x06fc, code lost:
    
        if (r1.equals("mute") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0763, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0706, code lost:
    
        if (r1.equals("full") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x072e, code lost:
    
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0710, code lost:
    
        if (r1.equals("down") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0719, code lost:
    
        if (r1.equals("max") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0722, code lost:
    
        if (r1.equals("kam") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x072b, code lost:
    
        if (r1.equals("100") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0737, code lost:
    
        if (r1.equals("up") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0740, code lost:
    
        if (r1.equals("0") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0749, code lost:
    
        if (r1.equals("-") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0759, code lost:
    
        if (r1.equals("+") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0760, code lost:
    
        if (r1.equals("silent") == false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x076b, code lost:
    
        if (r1.equals("badhao") == false) goto L347;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:290:0x06c6. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x00b3. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04c4 A[PHI: r3
      0x04c4: PHI (r3v78 java.lang.Object) = (r3v40 java.lang.Object), (r3v1 java.lang.Object) binds: [B:217:0x04c1, B:58:0x0077] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C1117Ks2 c1117Ks2;
        JSONObject jSONObject2;
        C2676Zs2 c2676Zs2;
        C2676Zs2 c2676Zs22;
        int i;
        boolean z;
        String g;
        C2676Zs2 c2676Zs23;
        boolean z2;
        String str2;
        if (cs instanceof C1117Ks2) {
            c1117Ks2 = (C1117Ks2) cs;
            int i2 = c1117Ks2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1117Ks2.T = i2 - Integer.MIN_VALUE;
                Object obj = c1117Ks2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c1117Ks2.T) {
                    case 0:
                        LX2.c(obj);
                        int hashCode = str.hashCode();
                        Context context = this.a;
                        switch (hashCode) {
                            case -1340725962:
                                if (str.equals("write_clipboard")) {
                                    ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya", jSONObject.getString("text")));
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("success", true);
                                    jSONObject3.put("message", "Clipboard pe copy kar diya.");
                                    return jSONObject3;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -1116288512:
                                if (str.equals("fill_form")) {
                                    String optString = jSONObject.optString("fields");
                                    c1117Ks2.T = 2;
                                    obj = d(optString, c1117Ks2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -1088367209:
                                if (str.equals("set_volume")) {
                                    int i3 = jSONObject.getInt("percent");
                                    AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                                    int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                                    int l = BU2.l(i3, 0, 100);
                                    try {
                                        audioManager.setStreamVolume(3, Math.round((streamMaxVolume * l) / 100.0f), 1);
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", true);
                                        jSONObject2.put("message", "Media volume " + l + "% kar diya 🔊");
                                        return jSONObject2;
                                    } catch (SecurityException unused) {
                                        return AbstractC8195vw.s("success", "message", "Volume change ke liye Do-Not-Disturb access chahiye ho sakta hai.", false);
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -886186550:
                                if (str.equals("adjust_volume")) {
                                    String optString2 = jSONObject.optString("direction");
                                    int optInt = jSONObject.optInt("step", 15);
                                    AudioManager audioManager2 = (AudioManager) context.getSystemService("audio");
                                    int streamMaxVolume2 = audioManager2.getStreamMaxVolume(3);
                                    int streamVolume = audioManager2.getStreamVolume(3);
                                    float e = BU2.e((BU2.l(optInt, 1, 100) * streamMaxVolume2) / 100.0f, 1.0f);
                                    String obj2 = AbstractC1564Pa2.s0(optString2.toLowerCase(Locale.ROOT)).toString();
                                    switch (obj2.hashCode()) {
                                        case -1396646799:
                                            break;
                                        case -902327211:
                                            break;
                                        case 43:
                                            break;
                                        case 45:
                                            break;
                                        case ZT2.f /* 48 */:
                                            break;
                                        case 3739:
                                            break;
                                        case 48625:
                                            break;
                                        case 105943:
                                            break;
                                        case 107876:
                                            break;
                                        case 3089570:
                                            break;
                                        case 3154575:
                                            break;
                                        case 3363353:
                                            break;
                                        case 95321666:
                                            break;
                                        case 103164673:
                                            break;
                                        case 108275692:
                                            break;
                                        case 573606046:
                                            break;
                                        default:
                                            return AbstractC8195vw.s("success", "message", "Direction 'up', 'down', 'mute' ya 'max' hona chahiye.", false);
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -809287702:
                                if (str.equals("lock_device")) {
                                    c1117Ks2.T = 4;
                                    obj = e(c1117Ks2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -760635664:
                                if (str.equals("settings_toggle")) {
                                    String optString3 = jSONObject.optString("setting");
                                    Boolean valueOf = jSONObject.has("on") ? Boolean.valueOf(jSONObject.optBoolean("on")) : null;
                                    c1117Ks2.T = 12;
                                    obj = k(optString3, valueOf, c1117Ks2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -728586583:
                                if (str.equals("open_bluetooth_settings")) {
                                    HX1 hx1 = HX1.BLUETOOTH;
                                    c1117Ks2.Q = this;
                                    c1117Ks2.T = 8;
                                    obj = o(hx1, str, c1117Ks2);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c2676Zs2 = this;
                                    jSONObject2 = (JSONObject) obj;
                                    if (jSONObject2 == null) {
                                        c1117Ks2.Q = null;
                                        c1117Ks2.T = 9;
                                        obj = c2676Zs2.f("android.settings.BLUETOOTH_SETTINGS", "Bluetooth", c1117Ks2);
                                        return obj == enumC7579tT ? enumC7579tT : obj;
                                    }
                                    return jSONObject2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -660630312:
                                if (str.equals("open_wifi_settings")) {
                                    HX1 hx12 = HX1.WIFI;
                                    c1117Ks2.Q = this;
                                    c1117Ks2.T = 7;
                                    obj = o(hx12, str, c1117Ks2);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c2676Zs22 = this;
                                    jSONObject2 = (JSONObject) obj;
                                    if (jSONObject2 == null) {
                                        c2676Zs22.getClass();
                                        c2676Zs22.a.startActivity((Build.VERSION.SDK_INT >= 29 ? new Intent("android.settings.panel.action.WIFI") : new Intent("android.settings.WIFI_SETTINGS")).addFlags(268435456));
                                        JSONObject jSONObject4 = new JSONObject();
                                        jSONObject4.put("success", true);
                                        jSONObject4.put("message", "Wi-Fi settings khol di.");
                                        return jSONObject4;
                                    }
                                    return jSONObject2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case -650560904:
                                if (str.equals("open_settings")) {
                                    String optString4 = jSONObject.optString("section", "");
                                    c1117Ks2.T = 11;
                                    obj = g(optString4, c1117Ks2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 3641717:
                                if (str.equals("wait")) {
                                    int optInt2 = jSONObject.optInt("seconds", 5);
                                    c1117Ks2.T = 13;
                                    obj = s(optInt2, c1117Ks2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 167226925:
                                if (str.equals("read_clipboard")) {
                                    c1117Ks2.T = 5;
                                    obj = i(c1117Ks2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 270541160:
                                if (str.equals("set_ringer_mode")) {
                                    String string = jSONObject.getString("mode");
                                    AudioManager audioManager3 = (AudioManager) context.getSystemService("audio");
                                    String lowerCase = string.toLowerCase(Locale.ROOT);
                                    int hashCode2 = lowerCase.hashCode();
                                    if (hashCode2 == -1039745817) {
                                        if (lowerCase.equals("normal")) {
                                            i = 2;
                                            audioManager3.setRingerMode(i);
                                            jSONObject2 = new JSONObject();
                                            jSONObject2.put("success", true);
                                            jSONObject2.put("message", "Phone ko " + string + " mode pe set kar diya.");
                                            return jSONObject2;
                                        }
                                        return AbstractC8195vw.s("success", "message", "Mode normal, vibrate ya silent hona chahiye.", false);
                                    }
                                    if (hashCode2 == -902327211) {
                                        if (lowerCase.equals("silent")) {
                                            i = 0;
                                            audioManager3.setRingerMode(i);
                                            jSONObject2 = new JSONObject();
                                            jSONObject2.put("success", true);
                                            jSONObject2.put("message", "Phone ko " + string + " mode pe set kar diya.");
                                            return jSONObject2;
                                        }
                                        return AbstractC8195vw.s("success", "message", "Mode normal, vibrate ya silent hona chahiye.", false);
                                    }
                                    if (hashCode2 == 451310959 && lowerCase.equals("vibrate")) {
                                        i = 1;
                                        try {
                                            audioManager3.setRingerMode(i);
                                            jSONObject2 = new JSONObject();
                                            jSONObject2.put("success", true);
                                            jSONObject2.put("message", "Phone ko " + string + " mode pe set kar diya.");
                                        } catch (SecurityException unused2) {
                                            context.startActivity(new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS").addFlags(268435456));
                                            jSONObject2 = new JSONObject();
                                            jSONObject2.put("success", false);
                                            jSONObject2.put("message", "Silent/DND ke liye 'Do Not Disturb access' chahiye — maine settings khol di, Maya ko allow karke dobara bolo.");
                                        }
                                        return jSONObject2;
                                    }
                                    return AbstractC8195vw.s("success", "message", "Mode normal, vibrate ya silent hona chahiye.", false);
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 519365394:
                                if (str.equals("type_text")) {
                                    String string2 = jSONObject.getString("text");
                                    if (jSONObject.optBoolean("realistic", false)) {
                                        List list = AbstractC3420cq2.a;
                                        String c = C8266wD0.c(3, 0L);
                                        String e2 = c != null ? AbstractC5749m82.e(c) : null;
                                        String obj3 = e2 != null ? AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(e2.toLowerCase(Locale.ROOT)).replaceAll(" ")).toString() : null;
                                        String str3 = obj3 == null ? "" : obj3;
                                        if (str3.length() != 0) {
                                            if (!AbstractC1564Pa2.x(str3, "realistic", false)) {
                                                List list2 = AbstractC3420cq2.b;
                                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                    Iterator it = list2.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (AbstractC1564Pa2.x(str3, (String) it.next(), false)) {
                                                                List list3 = AbstractC3420cq2.a;
                                                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                                    Iterator it2 = list3.iterator();
                                                                    while (it2.hasNext()) {
                                                                        if (AbstractC1564Pa2.x(str3, (String) it2.next(), false)) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z = true;
                                            boolean optBoolean = jSONObject.optBoolean("submit", false);
                                            c1117Ks2.T = 1;
                                            obj = r(string2, z, optBoolean, c1117Ks2);
                                            return obj != enumC7579tT ? enumC7579tT : obj;
                                        }
                                    }
                                    z = false;
                                    boolean optBoolean2 = jSONObject.optBoolean("submit", false);
                                    c1117Ks2.T = 1;
                                    obj = r(string2, z, optBoolean2, c1117Ks2);
                                    if (obj != enumC7579tT) {
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 777739294:
                                if (str.equals("take_screenshot")) {
                                    c1117Ks2.T = 6;
                                    obj = p(c1117Ks2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 805777005:
                                if (str.equals("get_battery_status")) {
                                    C1617Po e3 = AbstractC3587dV2.e(context);
                                    String str4 = e3.c;
                                    String g2 = str4.length() > 0 ? AbstractC1815Rl1.g(" (", str4, ")") : "";
                                    int C = AbstractC8195vw.C(e3.b);
                                    if (C == 0) {
                                        g = AbstractC1815Rl1.g("charger laga hai", g2, ", charge ho rahi hai");
                                    } else if (C == 1) {
                                        g = AbstractC1815Rl1.g("charger laga hai", g2, ", battery full hai");
                                    } else if (C == 2) {
                                        g = AbstractC1815Rl1.g("charger laga hai", g2, " par battery charge nahi le rahi - cable ya adapter dheela/kamzor ho sakta hai, ya phone ne khud charging rok rakhi hai");
                                    } else if (C == 3) {
                                        g = "charger nahi laga";
                                    } else {
                                        if (C != 4) {
                                            throw new RuntimeException();
                                        }
                                        g = "charger ka pata nahi chal raha";
                                    }
                                    return AbstractC8195vw.s("success", "message", "Battery " + e3.a + "% hai, " + g + ".", true);
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 932880863:
                                if (str.equals("set_torch")) {
                                    return j(jSONObject.getBoolean("on"));
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1101243222:
                                if (str.equals("disable_battery_optimization")) {
                                    if (((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName())) {
                                        return AbstractC8195vw.s("success", "message", "Battery optimization pehle se hi off hai Maya ke liye — main background me chalti rahungi 🔋", true);
                                    }
                                    try {
                                        context.startActivity(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS").setData(Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", true);
                                        jSONObject2.put("message", "Battery optimization off karne ka dialog khol diya — 'Allow' kar do taaki main screen off me bhi chalti rahun.");
                                    } catch (Exception unused3) {
                                        context.startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS").addFlags(268435456));
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", true);
                                        jSONObject2.put("message", "Battery settings khol di — Maya ko 'Don't optimize' pe set kar do.");
                                    }
                                    return jSONObject2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1251516164:
                                if (str.equals("set_auto_brightness")) {
                                    boolean z3 = jSONObject.getBoolean("on");
                                    if (Settings.System.canWrite(context)) {
                                        Settings.System.putInt(context.getContentResolver(), "screen_brightness_mode", z3 ? 1 : 0);
                                        return AbstractC8195vw.s("success", "message", z3 ? "Auto-brightness on kar diya ☀️" : "Auto-brightness off kar diya.", true);
                                    }
                                    context.startActivity(new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                                    JSONObject jSONObject5 = new JSONObject();
                                    jSONObject5.put("success", false);
                                    jSONObject5.put("message", "Brightness mode change karne ke liye 'Modify system settings' allow karna padega — maine wo screen khol di hai, allow karke dobara bolo.");
                                    if (AbstractC2396Xa2.p("needs_permission")) {
                                        return jSONObject5;
                                    }
                                    jSONObject5.put("_reason", "needs_permission");
                                    return jSONObject5;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1387997871:
                                if (str.equals("compose_email")) {
                                    String optString5 = jSONObject.optString("to", "");
                                    String optString6 = jSONObject.optString("subject", "");
                                    String optString7 = jSONObject.optString("body", "");
                                    Intent intent = new Intent("android.intent.action.SENDTO");
                                    intent.setData(Uri.parse("mailto:"));
                                    if (!AbstractC2396Xa2.p(optString5)) {
                                        intent.putExtra("android.intent.extra.EMAIL", new String[]{optString5});
                                    }
                                    if (!AbstractC2396Xa2.p(optString6)) {
                                        intent.putExtra("android.intent.extra.SUBJECT", optString6);
                                    }
                                    if (!AbstractC2396Xa2.p(optString7)) {
                                        intent.putExtra("android.intent.extra.TEXT", optString7);
                                    }
                                    intent.addFlags(268435456);
                                    try {
                                        context.startActivity(intent);
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", true);
                                        jSONObject2.put("message", "Email draft khol diya — review karke send kar do.");
                                        return jSONObject2;
                                    } catch (Exception unused4) {
                                        return AbstractC8195vw.s("success", "message", "Koi email app nahi mila.", false);
                                    }
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1726144744:
                                if (str.equals("open_hotspot_settings")) {
                                    HX1 hx13 = HX1.HOTSPOT;
                                    c1117Ks2.Q = this;
                                    c1117Ks2.T = 10;
                                    obj = o(hx13, str, c1117Ks2);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c2676Zs23 = this;
                                    jSONObject2 = (JSONObject) obj;
                                    if (jSONObject2 == null) {
                                        Context context2 = c2676Zs23.a;
                                        try {
                                            context2.startActivity(new Intent("android.intent.action.MAIN").setClassName("com.android.settings", "com.android.settings.TetherSettings").addFlags(268435456));
                                            JSONObject jSONObject6 = new JSONObject();
                                            jSONObject6.put("success", true);
                                            jSONObject6.put("message", "Hotspot/tethering settings khol di — wahan se on kar do.");
                                            return jSONObject6;
                                        } catch (Exception unused5) {
                                            context2.startActivity(new Intent("android.settings.WIRELESS_SETTINGS").addFlags(268435456));
                                            JSONObject jSONObject7 = new JSONObject();
                                            jSONObject7.put("success", true);
                                            jSONObject7.put("message", "Wireless settings khol di — 'Hotspot & tethering' me jaake on karo.");
                                            return jSONObject7;
                                        }
                                    }
                                    return jSONObject2;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1870822251:
                                if (str.equals("get_sound_status")) {
                                    AudioManager audioManager4 = (AudioManager) context.getSystemService("audio");
                                    int streamMaxVolume3 = audioManager4.getStreamMaxVolume(3);
                                    int streamVolume2 = streamMaxVolume3 > 0 ? (audioManager4.getStreamVolume(3) * 100) / streamMaxVolume3 : 0;
                                    int ringerMode = audioManager4.getRingerMode();
                                    if (ringerMode != 0) {
                                        z2 = true;
                                        str2 = ringerMode != 1 ? "normal" : "vibrate";
                                    } else {
                                        z2 = true;
                                        str2 = "silent";
                                    }
                                    return AbstractC8195vw.s("success", "message", AbstractC8195vw.i("Media volume abhi ", streamVolume2, "% hai, aur phone ", str2, " mode pe hai."), z2);
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1871213680:
                                if (str.equals("press_keys")) {
                                    String optString8 = jSONObject.optString("keys");
                                    c1117Ks2.T = 3;
                                    obj = h(optString8, c1117Ks2);
                                    return obj == enumC7579tT ? enumC7579tT : obj;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            case 1951568974:
                                if (str.equals("set_brightness")) {
                                    int i4 = jSONObject.getInt("percent");
                                    if (Settings.System.canWrite(context)) {
                                        int l2 = (BU2.l(i4, 0, 100) * 255) / 100;
                                        Settings.System.putInt(context.getContentResolver(), "screen_brightness_mode", 0);
                                        Settings.System.putInt(context.getContentResolver(), "screen_brightness", l2);
                                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.i("Brightness ", BU2.l(i4, 0, 100), "% kar diya."), true);
                                    }
                                    context.startActivity(new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                                    JSONObject jSONObject8 = new JSONObject();
                                    jSONObject8.put("success", false);
                                    jSONObject8.put("message", "Brightness change karne ke liye 'Modify system settings' allow karna padega — maine wo screen khol di hai, allow karke dobara bolo.");
                                    if (AbstractC2396Xa2.p("needs_permission")) {
                                        return jSONObject8;
                                    }
                                    jSONObject8.put("_reason", "needs_permission");
                                    return jSONObject8;
                                }
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                            default:
                                return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
                        }
                    case 1:
                        LX2.c(obj);
                    case 2:
                        LX2.c(obj);
                    case 3:
                        LX2.c(obj);
                    case 4:
                        LX2.c(obj);
                    case 5:
                        LX2.c(obj);
                    case 6:
                        LX2.c(obj);
                    case 7:
                        c2676Zs22 = c1117Ks2.Q;
                        LX2.c(obj);
                        jSONObject2 = (JSONObject) obj;
                        if (jSONObject2 == null) {
                        }
                        return jSONObject2;
                    case 8:
                        c2676Zs2 = c1117Ks2.Q;
                        LX2.c(obj);
                        jSONObject2 = (JSONObject) obj;
                        if (jSONObject2 == null) {
                        }
                        return jSONObject2;
                    case 9:
                        LX2.c(obj);
                    case 10:
                        c2676Zs23 = c1117Ks2.Q;
                        LX2.c(obj);
                        jSONObject2 = (JSONObject) obj;
                        if (jSONObject2 == null) {
                        }
                        return jSONObject2;
                    case 11:
                        LX2.c(obj);
                    case 12:
                        LX2.c(obj);
                    case TYPE_UINT32_VALUE:
                        LX2.c(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1117Ks2 = new C1117Ks2(this, cs);
        Object obj4 = c1117Ks2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c1117Ks2.T) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0848 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013d  */
    /* JADX WARN: Type inference failed for: r2v66, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v67, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v69, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v79, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v80, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v82, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0849 -> B:12:0x0858). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, CS cs) {
        C1220Ls2 c1220Ls2;
        int i;
        String str2;
        Object a;
        C2676Zs2 c2676Zs2;
        MayaAccessibilityService mayaAccessibilityService;
        String str3;
        String str4;
        ArrayList arrayList;
        ArrayList arrayList2;
        List list;
        ArrayList arrayList3;
        Iterator it;
        ArrayList arrayList4;
        String str5;
        String str6;
        int i2;
        long j;
        C2676Zs2 c2676Zs22;
        MayaAccessibilityService mayaAccessibilityService2;
        C1220Ls2 c1220Ls22;
        String str7;
        ArrayList arrayList5;
        String str8;
        ArrayList arrayList6;
        ArrayList arrayList7;
        Iterator it2;
        ArrayList arrayList8;
        C5875me0 c5875me0;
        int i3;
        Iterator it3;
        String str9;
        int i4;
        int i5;
        Object rk1;
        Object rk12;
        ArrayList arrayList9;
        int i6;
        MayaAccessibilityService mayaAccessibilityService3;
        int i7;
        C1220Ls2 c1220Ls23;
        String str10;
        String str11;
        Iterator it4;
        Object next;
        ArrayList arrayList10;
        Object next2;
        String str12;
        CharSequence text;
        boolean z;
        int X;
        C2676Zs2 c2676Zs23;
        C5875me0 c5875me02;
        ArrayList arrayList11;
        ArrayList arrayList12;
        int i8;
        C5875me0 c5875me03;
        String str13;
        List list2;
        Iterator it5;
        long j2;
        EnumC7579tT enumC7579tT;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C2676Zs2 c2676Zs24;
        ArrayList arrayList13;
        EnumC7579tT enumC7579tT2;
        long j3;
        MayaAccessibilityService mayaAccessibilityService4;
        C1220Ls2 c1220Ls24;
        C5875me0 c5875me04;
        ArrayList arrayList14;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        ArrayList arrayList15;
        ArrayList arrayList16;
        String str14;
        int i9;
        ArrayList arrayList17;
        long j4;
        Object R;
        ArrayList arrayList18;
        String str15;
        String str16;
        String str17;
        JSONObject s;
        long j5;
        ArrayList arrayList19;
        ArrayList arrayList20;
        if (cs instanceof C1220Ls2) {
            c1220Ls2 = (C1220Ls2) cs;
            int i10 = c1220Ls2.i0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1220Ls2.i0 = i10 - Integer.MIN_VALUE;
                Object obj = c1220Ls2.g0;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                i = c1220Ls2.i0;
                String str18 = "not_found";
                String str19 = "_reason";
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    c1220Ls2.Q = this;
                    str2 = str;
                    c1220Ls2.R = str2;
                    c1220Ls2.i0 = 1;
                    a = C3707e.a.a(2500L, c1220Ls2);
                    if (a == enumC7579tT3) {
                        return enumC7579tT3;
                    }
                    c2676Zs2 = this;
                } else if (i == 1) {
                    String str20 = (String) c1220Ls2.R;
                    c2676Zs2 = c1220Ls2.Q;
                    LX2.c(obj);
                    a = obj;
                    str2 = str20;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i11 = c1220Ls2.f0;
                        long j6 = c1220Ls2.e0;
                        AccessibilityNodeInfo accessibilityNodeInfo3 = c1220Ls2.d0;
                        C5875me0 c5875me05 = c1220Ls2.c0;
                        Iterator it6 = c1220Ls2.b0;
                        ArrayList arrayList21 = c1220Ls2.a0;
                        ArrayList arrayList22 = c1220Ls2.Z;
                        ArrayList arrayList23 = c1220Ls2.Y;
                        ArrayList arrayList24 = c1220Ls2.X;
                        List list3 = c1220Ls2.W;
                        ?? r2 = c1220Ls2.V;
                        ?? r22 = c1220Ls2.U;
                        String str21 = c1220Ls2.T;
                        ?? r23 = c1220Ls2.S;
                        MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) c1220Ls2.R;
                        C2676Zs2 c2676Zs25 = c1220Ls2.Q;
                        LX2.c(obj);
                        str3 = "not_found";
                        str4 = "_reason";
                        AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                        arrayList18 = arrayList23;
                        arrayList5 = r2;
                        C2676Zs2 c2676Zs26 = c2676Zs25;
                        C1220Ls2 c1220Ls25 = c1220Ls2;
                        C5875me0 c5875me06 = c5875me05;
                        arrayList7 = r22;
                        arrayList4 = r23;
                        mayaAccessibilityService2 = mayaAccessibilityService5;
                        j4 = j6;
                        str6 = "success";
                        arrayList14 = arrayList22;
                        list2 = list3;
                        int i12 = i11;
                        str8 = " pkg=";
                        str7 = str21;
                        arrayList6 = arrayList21;
                        str5 = "message";
                        arrayList16 = arrayList24;
                        it5 = it6;
                        if (!((Boolean) obj).booleanValue() || mayaAccessibilityService2.I(accessibilityNodeInfo4, c5875me06.b)) {
                            arrayList16.add(c5875me06.a);
                        } else {
                            arrayList6.add(c5875me06.a);
                        }
                        arrayList = arrayList16;
                        arrayList2 = arrayList14;
                        i2 = i12;
                        it = it5;
                        list = list2;
                        c2676Zs22 = c2676Zs26;
                        arrayList3 = arrayList18;
                        c1220Ls22 = c1220Ls25;
                        j = j4;
                        while (it.hasNext()) {
                            enumC7579tT2 = enumC7579tT3;
                            i8 = i2 + 1;
                            C5875me0 c5875me07 = (C5875me0) it.next();
                            Integer num = (Integer) list.get(i2);
                            if (num == null) {
                                arrayList3.add(c5875me07.a);
                                arrayList20 = arrayList3;
                                arrayList19 = arrayList6;
                                j5 = j;
                            } else {
                                j5 = j;
                                C6125ne0 c6125ne0 = (C6125ne0) arrayList5.get(num.intValue());
                                AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) arrayList7.get(num.intValue());
                                List list4 = C7124re0.a;
                                String str22 = c6125ne0.b;
                                arrayList19 = arrayList6;
                                String str23 = c6125ne0.c;
                                if (str23 == null) {
                                    str23 = c6125ne0.f;
                                }
                                arrayList20 = arrayList3;
                                EnumC6875qe0 c = C7124re0.c(str22, str23, c6125ne0.d, c6125ne0.e);
                                if (c != null) {
                                    arrayList2.add(c5875me07.a + " (" + c.N + ")");
                                } else if (mayaAccessibilityService2.y(accessibilityNodeInfo5)) {
                                    it5 = it;
                                    String str24 = str7;
                                    list2 = list;
                                    arrayList6 = arrayList19;
                                    arrayList15 = arrayList20;
                                    arrayList17 = arrayList4;
                                    j3 = j5;
                                    mayaAccessibilityService4 = mayaAccessibilityService2;
                                    c1220Ls24 = c1220Ls22;
                                    c5875me04 = c5875me07;
                                    accessibilityNodeInfo2 = accessibilityNodeInfo5;
                                    arrayList14 = arrayList2;
                                    arrayList16 = arrayList;
                                    str14 = str24;
                                    i9 = i8;
                                    String str25 = c5875me04.b;
                                    c1220Ls24.Q = c2676Zs22;
                                    c1220Ls24.R = mayaAccessibilityService4;
                                    c1220Ls24.S = arrayList17;
                                    c1220Ls24.T = str14;
                                    c1220Ls24.U = arrayList7;
                                    c1220Ls24.V = arrayList5;
                                    c1220Ls24.W = list2;
                                    c1220Ls24.X = arrayList16;
                                    c1220Ls24.Y = arrayList15;
                                    c1220Ls24.Z = arrayList14;
                                    c1220Ls24.a0 = arrayList6;
                                    c1220Ls24.b0 = it5;
                                    c1220Ls24.c0 = c5875me04;
                                    c1220Ls24.d0 = accessibilityNodeInfo2;
                                    ArrayList arrayList25 = arrayList17;
                                    String str26 = str14;
                                    long j7 = j3;
                                    c1220Ls24.e0 = j7;
                                    j4 = j7;
                                    int i13 = i9;
                                    c1220Ls24.f0 = i13;
                                    c1220Ls24.i0 = 3;
                                    R = mayaAccessibilityService4.R(accessibilityNodeInfo2, str25, c1220Ls24);
                                    arrayList18 = arrayList15;
                                    enumC7579tT3 = enumC7579tT2;
                                    if (R == enumC7579tT3) {
                                    }
                                } else {
                                    accessibilityNodeInfo5.performAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN.getId());
                                    c1220Ls22.Q = c2676Zs22;
                                    c1220Ls22.R = mayaAccessibilityService2;
                                    c1220Ls22.S = arrayList4;
                                    c1220Ls22.T = str7;
                                    c1220Ls22.U = arrayList7;
                                    c1220Ls22.V = arrayList5;
                                    c1220Ls22.W = list;
                                    c1220Ls22.X = arrayList;
                                    arrayList13 = arrayList20;
                                    c1220Ls22.Y = arrayList13;
                                    c1220Ls22.Z = arrayList2;
                                    arrayList6 = arrayList19;
                                    c1220Ls22.a0 = arrayList6;
                                    it5 = it;
                                    c1220Ls22.b0 = it5;
                                    c1220Ls22.c0 = c5875me07;
                                    c1220Ls22.d0 = accessibilityNodeInfo5;
                                    list2 = list;
                                    j2 = j5;
                                    c1220Ls22.e0 = j2;
                                    c5875me03 = c5875me07;
                                    c1220Ls22.f0 = i8;
                                    c1220Ls22.i0 = 2;
                                    str13 = str7;
                                    enumC7579tT = enumC7579tT2;
                                    if (AbstractC4040fJ2.d(250L, c1220Ls22) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    accessibilityNodeInfo = accessibilityNodeInfo5;
                                    arrayList11 = arrayList4;
                                    arrayList12 = arrayList5;
                                    c2676Zs24 = c2676Zs22;
                                    c2676Zs22 = c2676Zs24;
                                    enumC7579tT2 = enumC7579tT;
                                    j3 = j2;
                                    mayaAccessibilityService4 = mayaAccessibilityService2;
                                    c1220Ls24 = c1220Ls22;
                                    c5875me04 = c5875me03;
                                    arrayList5 = arrayList12;
                                    arrayList14 = arrayList2;
                                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                                    arrayList15 = arrayList13;
                                    arrayList16 = arrayList;
                                    str14 = str13;
                                    i9 = i8;
                                    arrayList17 = arrayList11;
                                    String str252 = c5875me04.b;
                                    c1220Ls24.Q = c2676Zs22;
                                    c1220Ls24.R = mayaAccessibilityService4;
                                    c1220Ls24.S = arrayList17;
                                    c1220Ls24.T = str14;
                                    c1220Ls24.U = arrayList7;
                                    c1220Ls24.V = arrayList5;
                                    c1220Ls24.W = list2;
                                    c1220Ls24.X = arrayList16;
                                    c1220Ls24.Y = arrayList15;
                                    c1220Ls24.Z = arrayList14;
                                    c1220Ls24.a0 = arrayList6;
                                    c1220Ls24.b0 = it5;
                                    c1220Ls24.c0 = c5875me04;
                                    c1220Ls24.d0 = accessibilityNodeInfo2;
                                    ArrayList arrayList252 = arrayList17;
                                    String str262 = str14;
                                    long j72 = j3;
                                    c1220Ls24.e0 = j72;
                                    j4 = j72;
                                    int i132 = i9;
                                    c1220Ls24.f0 = i132;
                                    c1220Ls24.i0 = 3;
                                    R = mayaAccessibilityService4.R(accessibilityNodeInfo2, str252, c1220Ls24);
                                    arrayList18 = arrayList15;
                                    enumC7579tT3 = enumC7579tT2;
                                    if (R == enumC7579tT3) {
                                        return enumC7579tT3;
                                    }
                                    c1220Ls25 = c1220Ls24;
                                    accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                    str7 = str262;
                                    c2676Zs26 = c2676Zs22;
                                    c5875me06 = c5875me04;
                                    mayaAccessibilityService2 = mayaAccessibilityService4;
                                    arrayList4 = arrayList252;
                                    i12 = i132;
                                    obj = R;
                                    if (((Boolean) obj).booleanValue()) {
                                    }
                                    arrayList16.add(c5875me06.a);
                                    arrayList = arrayList16;
                                    arrayList2 = arrayList14;
                                    i2 = i12;
                                    it = it5;
                                    list = list2;
                                    c2676Zs22 = c2676Zs26;
                                    arrayList3 = arrayList18;
                                    c1220Ls22 = c1220Ls25;
                                    j = j4;
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                            enumC7579tT3 = enumC7579tT2;
                            i2 = i8;
                            j = j5;
                            arrayList6 = arrayList19;
                            arrayList3 = arrayList20;
                        }
                        String str27 = str7;
                        File file = W5.a;
                        int size = arrayList4.size();
                        int size2 = arrayList.size();
                        int size3 = arrayList3.size();
                        int size4 = arrayList2.size();
                        int size5 = arrayList6.size();
                        int size6 = arrayList7.size();
                        long currentTimeMillis = System.currentTimeMillis();
                        StringBuilder p = AbstractC5894mj.p(size, size2, "FORM fill asked=", " filled=", " missing=");
                        AbstractC8195vw.x(p, size3, " refused=", size4, " failed=");
                        AbstractC8195vw.x(p, size5, " fields=", size6, " ms=");
                        p.append(currentTimeMillis - j);
                        p.append(str8);
                        p.append(str27);
                        W5.c(p.toString());
                        StringBuilder sb = new StringBuilder();
                        if (!arrayList.isEmpty()) {
                            sb.append("Bhar diya: ");
                            sb.append(SK.R(arrayList, ", ", null, null, null, 62));
                            sb.append(". ");
                        }
                        if (!arrayList2.isEmpty()) {
                            sb.append("Ye user khud bhare (main nahi bharti): ");
                            sb.append(SK.R(arrayList2, ", ", null, null, null, 62));
                            sb.append(". ");
                        }
                        if (!arrayList3.isEmpty()) {
                            sb.append("Screen pe ye field nahi mile: ");
                            sb.append(SK.R(arrayList3, ", ", null, null, null, 62));
                            sb.append(" — read_screen_elements se dekh lo. ");
                        }
                        if (!arrayList6.isEmpty()) {
                            sb.append("In me likha par check pe match nahi hua: ");
                            sb.append(SK.R(arrayList6, ", ", null, null, null, 62));
                            sb.append(". ");
                        }
                        sb.append("Submit NAHI dabaya.");
                        boolean z2 = !(arrayList.isEmpty() ^ true) && arrayList6.isEmpty();
                        String l = AbstractC4244g8.l(sb);
                        if (arrayList.isEmpty()) {
                            str15 = str5;
                            str16 = str6;
                            str17 = null;
                        } else {
                            str15 = str5;
                            str16 = str6;
                            str17 = str3;
                        }
                        s = AbstractC8195vw.s(str16, str15, l, z2);
                        if (str17 != null && !AbstractC2396Xa2.p(str17)) {
                            s.put(str4, str17);
                        }
                        return s;
                    }
                    int i14 = c1220Ls2.f0;
                    long j8 = c1220Ls2.e0;
                    AccessibilityNodeInfo accessibilityNodeInfo6 = c1220Ls2.d0;
                    C5875me0 c5875me08 = c1220Ls2.c0;
                    Iterator it7 = c1220Ls2.b0;
                    ArrayList arrayList26 = c1220Ls2.a0;
                    ArrayList arrayList27 = c1220Ls2.Z;
                    ArrayList arrayList28 = c1220Ls2.Y;
                    ArrayList arrayList29 = c1220Ls2.X;
                    List list5 = c1220Ls2.W;
                    arrayList12 = c1220Ls2.V;
                    ?? r24 = c1220Ls2.U;
                    String str28 = c1220Ls2.T;
                    arrayList11 = c1220Ls2.S;
                    MayaAccessibilityService mayaAccessibilityService6 = (MayaAccessibilityService) c1220Ls2.R;
                    c2676Zs24 = c1220Ls2.Q;
                    LX2.c(obj);
                    str3 = "not_found";
                    str4 = "_reason";
                    arrayList13 = arrayList28;
                    arrayList = arrayList29;
                    str13 = str28;
                    c5875me03 = c5875me08;
                    str6 = "success";
                    i8 = i14;
                    list2 = list5;
                    j2 = j8;
                    str8 = " pkg=";
                    arrayList6 = arrayList26;
                    c1220Ls22 = c1220Ls2;
                    enumC7579tT = enumC7579tT3;
                    arrayList7 = r24;
                    accessibilityNodeInfo = accessibilityNodeInfo6;
                    str5 = "message";
                    arrayList2 = arrayList27;
                    it5 = it7;
                    mayaAccessibilityService2 = mayaAccessibilityService6;
                    c2676Zs22 = c2676Zs24;
                    enumC7579tT2 = enumC7579tT;
                    j3 = j2;
                    mayaAccessibilityService4 = mayaAccessibilityService2;
                    c1220Ls24 = c1220Ls22;
                    c5875me04 = c5875me03;
                    arrayList5 = arrayList12;
                    arrayList14 = arrayList2;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    arrayList15 = arrayList13;
                    arrayList16 = arrayList;
                    str14 = str13;
                    i9 = i8;
                    arrayList17 = arrayList11;
                    String str2522 = c5875me04.b;
                    c1220Ls24.Q = c2676Zs22;
                    c1220Ls24.R = mayaAccessibilityService4;
                    c1220Ls24.S = arrayList17;
                    c1220Ls24.T = str14;
                    c1220Ls24.U = arrayList7;
                    c1220Ls24.V = arrayList5;
                    c1220Ls24.W = list2;
                    c1220Ls24.X = arrayList16;
                    c1220Ls24.Y = arrayList15;
                    c1220Ls24.Z = arrayList14;
                    c1220Ls24.a0 = arrayList6;
                    c1220Ls24.b0 = it5;
                    c1220Ls24.c0 = c5875me04;
                    c1220Ls24.d0 = accessibilityNodeInfo2;
                    ArrayList arrayList2522 = arrayList17;
                    String str2622 = str14;
                    long j722 = j3;
                    c1220Ls24.e0 = j722;
                    j4 = j722;
                    int i1322 = i9;
                    c1220Ls24.f0 = i1322;
                    c1220Ls24.i0 = 3;
                    R = mayaAccessibilityService4.R(accessibilityNodeInfo2, str2522, c1220Ls24);
                    arrayList18 = arrayList15;
                    enumC7579tT3 = enumC7579tT2;
                    if (R == enumC7579tT3) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                    if (!AbstractC2396Xa2.p("needs_permission")) {
                        s2.put("_reason", "needs_permission");
                    }
                    return s2;
                }
                List list6 = AbstractC6375oe0.a;
                if (str2 == null) {
                    str2 = "";
                }
                int i15 = 6;
                List d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(str2, "\r", "", false), new char[]{'\n'}, 0, 6);
                ArrayList arrayList30 = new ArrayList();
                Iterator it8 = d0.iterator();
                while (it8.hasNext()) {
                    YK.w(AbstractC1564Pa2.e0((String) it8.next(), new String[]{" | "}), arrayList30);
                }
                ArrayList arrayList31 = new ArrayList();
                Iterator it9 = arrayList30.iterator();
                while (it9.hasNext()) {
                    String str29 = (String) it9.next();
                    Iterator it10 = it9;
                    List m = TK.m(Integer.valueOf(AbstractC1564Pa2.K(str29, '=', 0, false, i15)), Integer.valueOf(AbstractC1564Pa2.K(str29, ':', 0, false, i15)));
                    ArrayList arrayList32 = new ArrayList();
                    for (Object obj2 : m) {
                        if (((Number) obj2).intValue() > 0) {
                            arrayList32.add(obj2);
                        }
                    }
                    Integer num2 = (Integer) SK.Z(arrayList32);
                    if (num2 != null) {
                        int intValue = num2.intValue();
                        c2676Zs23 = c2676Zs2;
                        String x0 = AbstractC1564Pa2.x0(AbstractC1564Pa2.s0(str29.substring(0, intValue)).toString(), '#');
                        String obj3 = AbstractC1564Pa2.s0(str29.substring(intValue + 1)).toString();
                        if (x0.length() != 0 && obj3.length() != 0) {
                            c5875me02 = new C5875me0(x0, obj3);
                            if (c5875me02 == null) {
                                arrayList31.add(c5875me02);
                            }
                            it9 = it10;
                            c2676Zs2 = c2676Zs23;
                            i15 = 6;
                        }
                    } else {
                        c2676Zs23 = c2676Zs2;
                    }
                    c5875me02 = null;
                    if (c5875me02 == null) {
                    }
                    it9 = it10;
                    c2676Zs2 = c2676Zs23;
                    i15 = 6;
                }
                C2676Zs2 c2676Zs27 = c2676Zs2;
                if (arrayList31.isEmpty()) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", "fields me har line pe 'Label = value' do, jaise 'Name = Hunter'.", false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s3.put("_reason", "needs_input");
                    }
                    return s3;
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                MayaAccessibilityService mayaAccessibilityService7 = MayaAccessibilityService.U;
                String str30 = MayaAccessibilityService.V;
                String str31 = str30 != null ? str30 : "";
                ArrayList i16 = mayaAccessibilityService.i(C5917mo2.a0);
                if (i16.isEmpty()) {
                    InterfaceC3192bw0 h = mayaAccessibilityService.s().h();
                    boolean z3 = h instanceof C2686Zv0;
                    if (!z3 && (1 > (X = MayaAccessibilityService.X(mayaAccessibilityService)) || X >= 4)) {
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Screen pe koi form field nahi mila — pehle form wala page kholo.", false);
                        if (!AbstractC2396Xa2.p("not_found")) {
                            s4.put("_reason", "not_found");
                        }
                        return s4;
                    }
                    if (!z3) {
                        C2941aw0 c2941aw0 = h instanceof C2941aw0 ? (C2941aw0) h : null;
                        if ((c2941aw0 != null ? c2941aw0.a : 0) != 3) {
                            z = false;
                            File file2 = W5.a;
                            W5.c("FORM fill hidden_fields blind=" + z + " pkg=" + str31);
                            JSONObject s5 = AbstractC8195vw.s("success", "message", "Is screen ke form fields accessibility me nahi dikhte, isliye fill_form unhe label se dhundh nahi sakta - kuch NAHI bhara. ".concat(!z ? "Ek-ek field karo: screen dekh ke field pe tap_coordinates, keyboard khulne do, phir type_text (keyboard wale field me seedha likhti hoon)." : "Is phone pe chhupe field me type nahi hota: write_clipboard se value copy karo aur user se Paste karwao."), false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s5.put("_reason", "not_found");
                            }
                            return s5;
                        }
                    }
                    z = true;
                    File file22 = W5.a;
                    W5.c("FORM fill hidden_fields blind=" + z + " pkg=" + str31);
                    JSONObject s52 = AbstractC8195vw.s("success", "message", "Is screen ke form fields accessibility me nahi dikhte, isliye fill_form unhe label se dhundh nahi sakta - kuch NAHI bhara. ".concat(!z ? "Ek-ek field karo: screen dekh ke field pe tap_coordinates, keyboard khulne do, phir type_text (keyboard wale field me seedha likhti hoon)." : "Is phone pe chhupe field me type nahi hota: write_clipboard se value copy karo aur user se Paste karwao."), false);
                    if (!AbstractC2396Xa2.p("not_found")) {
                    }
                    return s52;
                }
                ArrayList i17 = mayaAccessibilityService.i(C5917mo2.b0);
                ArrayList arrayList33 = new ArrayList();
                Iterator it11 = i17.iterator();
                while (it11.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfo7 = (AccessibilityNodeInfo) it11.next();
                    C1937Sq e = MayaAccessibilityService.e(accessibilityNodeInfo7);
                    C1727Qp1 c1727Qp1 = e != null ? new C1727Qp1(e, accessibilityNodeInfo7.getText().toString()) : null;
                    if (c1727Qp1 != null) {
                        arrayList33.add(c1727Qp1);
                    }
                }
                ArrayList arrayList34 = new ArrayList(UK.t(i16, 10));
                Iterator it12 = i16.iterator();
                int i18 = 0;
                while (it12.hasNext()) {
                    Object next3 = it12.next();
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        TK.s();
                        throw null;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) next3;
                    try {
                        CharSequence hintText = accessibilityNodeInfo8.getHintText();
                        rk1 = hintText != null ? hintText.toString() : null;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str32 = (String) rk1;
                    try {
                        AccessibilityNodeInfo labeledBy = accessibilityNodeInfo8.getLabeledBy();
                        rk12 = (labeledBy == null || (text = labeledBy.getText()) == null) ? null : text.toString();
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    String str33 = (String) rk12;
                    String viewIdResourceName = accessibilityNodeInfo8.getViewIdResourceName();
                    String j0 = viewIdResourceName != null ? AbstractC1564Pa2.j0(viewIdResourceName, '/', viewIdResourceName) : null;
                    CharSequence contentDescription = accessibilityNodeInfo8.getContentDescription();
                    String obj4 = contentDescription != null ? contentDescription.toString() : null;
                    C1937Sq e2 = MayaAccessibilityService.e(accessibilityNodeInfo8);
                    if (e2 == null) {
                        arrayList9 = i16;
                        mayaAccessibilityService3 = mayaAccessibilityService;
                        c1220Ls23 = c1220Ls2;
                        str10 = str31;
                        arrayList10 = arrayList33;
                        str11 = str18;
                        it4 = it12;
                        str12 = null;
                    } else {
                        ArrayList arrayList35 = new ArrayList();
                        Iterator it13 = arrayList33.iterator();
                        while (true) {
                            boolean hasNext = it13.hasNext();
                            arrayList9 = i16;
                            i6 = e2.a;
                            mayaAccessibilityService3 = mayaAccessibilityService;
                            i7 = e2.b;
                            if (!hasNext) {
                                break;
                            }
                            C1220Ls2 c1220Ls26 = c1220Ls2;
                            Object next4 = it13.next();
                            String str34 = str31;
                            C1937Sq c1937Sq = (C1937Sq) ((C1727Qp1) next4).N;
                            String str35 = str18;
                            int i20 = c1937Sq.d;
                            Iterator it14 = it12;
                            if (i20 <= i7 + 12 && i20 >= i7 - 260 && c1937Sq.c > i6 && c1937Sq.a < e2.c) {
                                arrayList35.add(next4);
                            }
                            i16 = arrayList9;
                            mayaAccessibilityService = mayaAccessibilityService3;
                            c1220Ls2 = c1220Ls26;
                            str31 = str34;
                            str18 = str35;
                            it12 = it14;
                        }
                        c1220Ls23 = c1220Ls2;
                        str10 = str31;
                        str11 = str18;
                        it4 = it12;
                        Iterator it15 = arrayList35.iterator();
                        if (it15.hasNext()) {
                            next = it15.next();
                            if (it15.hasNext()) {
                                int i21 = ((C1937Sq) ((C1727Qp1) next).N).d;
                                do {
                                    Object next5 = it15.next();
                                    int i22 = ((C1937Sq) ((C1727Qp1) next5).N).d;
                                    if (i21 < i22) {
                                        next = next5;
                                        i21 = i22;
                                    }
                                } while (it15.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        C1727Qp1 c1727Qp12 = (C1727Qp1) next;
                        ArrayList arrayList36 = new ArrayList();
                        Iterator it16 = arrayList33.iterator();
                        while (it16.hasNext()) {
                            Object next6 = it16.next();
                            C1937Sq c1937Sq2 = (C1937Sq) ((C1727Qp1) next6).N;
                            Iterator it17 = it16;
                            int i23 = c1937Sq2.c;
                            ArrayList arrayList37 = arrayList33;
                            if (i23 <= i6 + 12 && i23 >= i6 - 260 && c1937Sq2.d > i7 && c1937Sq2.b < e2.d) {
                                arrayList36.add(next6);
                            }
                            it16 = it17;
                            arrayList33 = arrayList37;
                        }
                        arrayList10 = arrayList33;
                        Iterator it18 = arrayList36.iterator();
                        if (it18.hasNext()) {
                            next2 = it18.next();
                            if (it18.hasNext()) {
                                int i24 = ((C1937Sq) ((C1727Qp1) next2).N).c;
                                do {
                                    Object next7 = it18.next();
                                    int i25 = ((C1937Sq) ((C1727Qp1) next7).N).c;
                                    if (i24 < i25) {
                                        next2 = next7;
                                        i24 = i25;
                                    }
                                } while (it18.hasNext());
                            }
                        } else {
                            next2 = null;
                        }
                        C1727Qp1 c1727Qp13 = (C1727Qp1) next2;
                        if (c1727Qp12 == null) {
                            c1727Qp12 = c1727Qp13;
                        }
                        str12 = c1727Qp12 != null ? (String) c1727Qp12.O : null;
                    }
                    arrayList34.add(new C6125ne0(i18, str32, str33, j0, obj4, str12));
                    i18 = i19;
                    i16 = arrayList9;
                    mayaAccessibilityService = mayaAccessibilityService3;
                    c1220Ls2 = c1220Ls23;
                    str31 = str10;
                    str18 = str11;
                    it12 = it4;
                    arrayList33 = arrayList10;
                }
                ArrayList arrayList38 = i16;
                MayaAccessibilityService mayaAccessibilityService8 = mayaAccessibilityService;
                C1220Ls2 c1220Ls27 = c1220Ls2;
                String str36 = str31;
                str3 = str18;
                List list7 = AbstractC6375oe0.a;
                ArrayList arrayList39 = new ArrayList();
                Iterator it19 = arrayList31.iterator();
                int i26 = 0;
                while (it19.hasNext()) {
                    int i27 = i26 + 1;
                    C5875me0 c5875me09 = (C5875me0) it19.next();
                    Iterator it20 = arrayList34.iterator();
                    while (it20.hasNext()) {
                        C6125ne0 c6125ne02 = (C6125ne0) it20.next();
                        ArrayList a2 = AbstractC6375oe0.a(c5875me09.a);
                        if (a2.isEmpty()) {
                            it2 = it19;
                            arrayList8 = arrayList34;
                            c5875me0 = c5875me09;
                            i3 = i27;
                            it3 = it20;
                            str9 = str19;
                            i4 = 0;
                        } else {
                            Set s0 = SK.s0(a2);
                            Iterator it21 = a2.iterator();
                            while (it21.hasNext()) {
                                String str37 = (String) it21.next();
                                for (Set set : AbstractC6375oe0.a) {
                                    Iterator it22 = it19;
                                    if (set.contains(str37)) {
                                        YK.w(set, s0);
                                    }
                                    it19 = it22;
                                }
                            }
                            it2 = it19;
                            arrayList8 = arrayList34;
                            c5875me0 = c5875me09;
                            i3 = i27;
                            it3 = it20;
                            str9 = str19;
                            i4 = 0;
                            for (C1727Qp1 c1727Qp14 : TK.m(new C1727Qp1(c6125ne02.c, 4), new C1727Qp1(c6125ne02.b, 4), new C1727Qp1(c6125ne02.f, 3), new C1727Qp1(c6125ne02.d, 3), new C1727Qp1(c6125ne02.e, 2))) {
                                String str38 = (String) c1727Qp14.N;
                                int intValue2 = ((Number) c1727Qp14.O).intValue();
                                ArrayList a3 = AbstractC6375oe0.a(str38);
                                if (!a3.isEmpty()) {
                                    String R2 = SK.R(a3, " ", null, null, null, 62);
                                    String R3 = SK.R(a2, " ", null, null, null, 62);
                                    if (R2.equals(R3)) {
                                        i5 = 10;
                                    } else if (AbstractC1564Pa2.x(R2, R3, false)) {
                                        i5 = 8;
                                    } else {
                                        if (!a3.isEmpty()) {
                                            Iterator it23 = a3.iterator();
                                            while (it23.hasNext()) {
                                                if (s0.contains((String) it23.next())) {
                                                    i5 = 5;
                                                    break;
                                                }
                                            }
                                        }
                                        i5 = 0;
                                    }
                                    if (i5 > 0) {
                                        i4 = Math.max(i4, i5 * intValue2);
                                    }
                                }
                            }
                        }
                        if (i4 > 0) {
                            arrayList39.add(new C7420sp2(Integer.valueOf(i26), Integer.valueOf(c6125ne02.a), Integer.valueOf(i4)));
                        }
                        it19 = it2;
                        arrayList34 = arrayList8;
                        c5875me09 = c5875me0;
                        i27 = i3;
                        it20 = it3;
                        str19 = str9;
                    }
                    i26 = i27;
                }
                ArrayList arrayList40 = arrayList34;
                str4 = str19;
                if (arrayList39.size() > 1) {
                    XK.v(arrayList39, new IT(15));
                }
                Integer[] numArr = new Integer[arrayList31.size()];
                HashSet hashSet = new HashSet();
                Iterator it24 = arrayList39.iterator();
                while (it24.hasNext()) {
                    C7420sp2 c7420sp2 = (C7420sp2) it24.next();
                    int intValue3 = ((Number) c7420sp2.N).intValue();
                    int intValue4 = ((Number) c7420sp2.O).intValue();
                    if (numArr[intValue3] == null && !hashSet.contains(Integer.valueOf(intValue4))) {
                        numArr[intValue3] = Integer.valueOf(intValue4);
                        hashSet.add(Integer.valueOf(intValue4));
                    }
                }
                List K = AbstractC6140ni.K(numArr);
                arrayList = new ArrayList();
                ArrayList arrayList41 = new ArrayList();
                arrayList2 = new ArrayList();
                ArrayList arrayList42 = new ArrayList();
                list = K;
                arrayList3 = arrayList41;
                it = arrayList31.iterator();
                arrayList4 = arrayList31;
                str5 = "message";
                str6 = "success";
                i2 = 0;
                j = currentTimeMillis2;
                c2676Zs22 = c2676Zs27;
                mayaAccessibilityService2 = mayaAccessibilityService8;
                c1220Ls22 = c1220Ls27;
                str7 = str36;
                arrayList5 = arrayList40;
                str8 = " pkg=";
                arrayList6 = arrayList42;
                arrayList7 = arrayList38;
                while (it.hasNext()) {
                }
                String str272 = str7;
                File file3 = W5.a;
                int size7 = arrayList4.size();
                int size22 = arrayList.size();
                int size32 = arrayList3.size();
                int size42 = arrayList2.size();
                int size52 = arrayList6.size();
                int size62 = arrayList7.size();
                long currentTimeMillis3 = System.currentTimeMillis();
                StringBuilder p2 = AbstractC5894mj.p(size7, size22, "FORM fill asked=", " filled=", " missing=");
                AbstractC8195vw.x(p2, size32, " refused=", size42, " failed=");
                AbstractC8195vw.x(p2, size52, " fields=", size62, " ms=");
                p2.append(currentTimeMillis3 - j);
                p2.append(str8);
                p2.append(str272);
                W5.c(p2.toString());
                StringBuilder sb2 = new StringBuilder();
                if (!arrayList.isEmpty()) {
                }
                if (!arrayList2.isEmpty()) {
                }
                if (!arrayList3.isEmpty()) {
                }
                if (!arrayList6.isEmpty()) {
                }
                sb2.append("Submit NAHI dabaya.");
                if (arrayList.isEmpty() ^ true) {
                }
                String l2 = AbstractC4244g8.l(sb2);
                if (arrayList.isEmpty()) {
                }
                s = AbstractC8195vw.s(str16, str15, l2, z2);
                if (str17 != null) {
                    s.put(str4, str17);
                }
                return s;
            }
        }
        c1220Ls2 = new C1220Ls2(this, cs);
        Object obj5 = c1220Ls2.g0;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        i = c1220Ls2.i0;
        String str182 = "not_found";
        String str192 = "_reason";
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs) {
        C1324Ms2 c1324Ms2;
        int i;
        String str;
        if (cs instanceof C1324Ms2) {
            c1324Ms2 = (C1324Ms2) cs;
            int i2 = c1324Ms2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1324Ms2.S = i2 - Integer.MIN_VALUE;
                Object obj = c1324Ms2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1324Ms2.S;
                if (i != 0) {
                    LX2.c(obj);
                    String c = C8266wD0.c(3, 0L);
                    if (c == null) {
                        c = "";
                    }
                    if (!AbstractC2396Xa2.p(c)) {
                        ArrayList g = W70.g(c);
                        Iterator it = g.iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            i3++;
                            String str2 = (String) it.next();
                            if (TX2.b(str2, "facelock") || TX2.b(str2, "faceunlock") || ((str = (String) SK.N(i3, g)) != null && W70.c(str2) && (W70.H.contains(str) || W70.I.contains(str)))) {
                                return AbstractC8195vw.s("success", "message", "Phone lock NAHI kiya: user Maya ke Face Lock ki baat kar raha hai. Face Lock Settings → Advanced → Faces me hai, awaaz se nahi badalta.", false);
                            }
                        }
                    }
                    if (Build.VERSION.SDK_INT < 28) {
                        return AbstractC8195vw.s("success", "message", "Phone lock karne ke liye Android 9+ chahiye.", false);
                    }
                    C3707e c3707e = C3707e.a;
                    c1324Ms2.S = 1;
                    obj = C3707e.a.a(2500L, c1324Ms2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) obj;
                return mayaAccessibilityService != null ? AbstractC8195vw.s("success", "message", C3707e.f(), false) : mayaAccessibilityService.performGlobalAction(8) ? AbstractC8195vw.s("success", "message", "Phone lock kar diya 🔒", true) : AbstractC8195vw.s("success", "message", "Lock nahi ho paya.", false);
            }
        }
        c1324Ms2 = new C1324Ms2(this, cs);
        Object obj2 = c1324Ms2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1324Ms2.S;
        if (i != 0) {
        }
        MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, String str2, CS cs) {
        C1428Ns2 c1428Ns2;
        int i;
        String k;
        String str3;
        Object a;
        MayaAccessibilityService mayaAccessibilityService;
        int i2;
        String str4;
        C1428Ns2 c1428Ns22;
        String str5;
        MayaAccessibilityService mayaAccessibilityService2;
        int i3;
        long currentTimeMillis;
        int i4;
        if (cs instanceof C1428Ns2) {
            c1428Ns2 = (C1428Ns2) cs;
            int i5 = c1428Ns2.X;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c1428Ns2.X = i5 - Integer.MIN_VALUE;
                Object obj = c1428Ns2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1428Ns2.X;
                if (i != 0) {
                    LX2.c(obj);
                    AbstractC3562dP1.b();
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                    k = mayaAccessibilityService4 != null ? mayaAccessibilityService4.k() : null;
                    this.a.startActivity(new Intent(str).addFlags(268435456));
                    str3 = str2;
                    c1428Ns2.Q = str3;
                    c1428Ns2.R = k;
                    c1428Ns2.X = 1;
                    a = C3707e.a.a(2500L, c1428Ns2);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i4 = c1428Ns2.T;
                            str4 = c1428Ns2.Q;
                            LX2.c(obj);
                            str3 = str4;
                            i2 = i4;
                            return i2 != 0 ? AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str3, " settings screen pe aa gayi. [NOTE — ye user ko mat bolo] Ab switch khud dabao: read_screen_elements → toggle ka [currently ON/OFF] dekho → zarurat ho to tap_element(id=N). Panel khol dena kaam poora nahi hai; user ko sirf final natija batao."), true) : AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str3, " settings launch kar di par wo abhi screen pe nahi dikhi. [NOTE — ye user ko mat bolo] Kuch tap mat karo, pehle read_screen_elements se confirm karo."), true);
                        }
                        currentTimeMillis = c1428Ns2.U;
                        i3 = c1428Ns2.T;
                        mayaAccessibilityService2 = c1428Ns2.S;
                        str5 = c1428Ns2.R;
                        String str6 = c1428Ns2.Q;
                        LX2.c(obj);
                        c1428Ns22 = c1428Ns2;
                        str4 = str6;
                        do {
                            if (System.currentTimeMillis() < currentTimeMillis) {
                                String k2 = mayaAccessibilityService2.k();
                                if (k2 == null || k2.equals(str5)) {
                                    c1428Ns22.Q = str4;
                                    c1428Ns22.R = str5;
                                    c1428Ns22.S = mayaAccessibilityService2;
                                    c1428Ns22.T = i3;
                                    c1428Ns22.U = currentTimeMillis;
                                    c1428Ns22.X = 2;
                                } else {
                                    i3 = 1;
                                }
                            }
                            if (i3 == 0) {
                                c1428Ns22.Q = str4;
                                c1428Ns22.R = null;
                                c1428Ns22.S = null;
                                c1428Ns22.T = i3;
                                c1428Ns22.X = 3;
                                if (AbstractC4040fJ2.d(350L, c1428Ns22) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                i4 = i3;
                                str3 = str4;
                                i2 = i4;
                                if (i2 != 0) {
                                }
                            } else {
                                str3 = str4;
                                i2 = i3;
                                if (i2 != 0) {
                                }
                            }
                        } while (AbstractC4040fJ2.d(150L, c1428Ns22) != enumC7579tT);
                        return enumC7579tT;
                    }
                    k = c1428Ns2.R;
                    String str7 = c1428Ns2.Q;
                    LX2.c(obj);
                    a = obj;
                    str3 = str7;
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                i2 = 0;
                if (mayaAccessibilityService != null) {
                    C1428Ns2 c1428Ns23 = c1428Ns2;
                    str4 = str3;
                    c1428Ns22 = c1428Ns23;
                    str5 = k;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    i3 = 0;
                    currentTimeMillis = System.currentTimeMillis() + 3000;
                    do {
                        if (System.currentTimeMillis() < currentTimeMillis) {
                        }
                        if (i3 == 0) {
                        }
                    } while (AbstractC4040fJ2.d(150L, c1428Ns22) != enumC7579tT);
                    return enumC7579tT;
                }
                if (i2 != 0) {
                }
            }
        }
        c1428Ns2 = new C1428Ns2(this, cs);
        Object obj2 = c1428Ns2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1428Ns2.X;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        i2 = 0;
        if (mayaAccessibilityService != null) {
        }
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0096, code lost:
    
        if (r7.equals("location") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e0, code lost:
    
        r7 = "android.settings.LOCATION_SOURCE_SETTINGS";
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r7.equals("display") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        r7 = "android.settings.DISPLAY_SETTINGS";
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00aa, code lost:
    
        if (r7.equals("brightness") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b6, code lost:
    
        if (r7.equals("wi-fi") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        r7 = "android.settings.WIFI_SETTINGS";
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bf, code lost:
    
        if (r7.equals("sound") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0106, code lost:
    
        r7 = "android.settings.SOUND_SETTINGS";
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        if (r7.equals("wifi") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d4, code lost:
    
        if (r7.equals("apps") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ec, code lost:
    
        r7 = "android.settings.APPLICATION_SETTINGS";
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dd, code lost:
    
        if (r7.equals("gps") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e9, code lost:
    
        if (r7.equals("app") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0101, code lost:
    
        if (r7.equals("volume") == false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0126 A[PHI: r7
      0x0126: PHI (r7v34 java.lang.Object) = (r7v29 java.lang.Object), (r7v1 java.lang.Object) binds: [B:28:0x0123, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, CS cs) {
        C1532Os2 c1532Os2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        C2676Zs2 c2676Zs2;
        String obj2;
        String str2;
        String obj3;
        JSONObject jSONObject;
        if (cs instanceof C1532Os2) {
            c1532Os2 = (C1532Os2) cs;
            int i2 = c1532Os2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1532Os2.U = i2 - Integer.MIN_VALUE;
                obj = c1532Os2.S;
                enumC7579tT = EnumC7579tT.N;
                i = c1532Os2.U;
                if (i != 0) {
                    LX2.c(obj);
                    HX1 e = JX1.e(str);
                    if (e == null) {
                        c2676Zs2 = this;
                        C8356wZ2.E("settings: " + str);
                        obj2 = AbstractC1564Pa2.s0(str.toLowerCase(Locale.ROOT)).toString();
                        switch (obj2.hashCode()) {
                            case -810883302:
                                break;
                            case -331239923:
                                if (obj2.equals("battery")) {
                                    str2 = "android.settings.BATTERY_SAVER_SETTINGS";
                                    break;
                                }
                                str2 = "android.settings.SETTINGS";
                                break;
                            case 96801:
                                break;
                            case 102570:
                                break;
                            case 3000946:
                                break;
                            case 3649301:
                                break;
                            case 109627663:
                                break;
                            case 113073566:
                                break;
                            case 648162385:
                                break;
                            case 1671764162:
                                break;
                            case 1901043637:
                                break;
                            case 1968882350:
                                if (obj2.equals("bluetooth")) {
                                    str2 = "android.settings.BLUETOOTH_SETTINGS";
                                    break;
                                }
                                str2 = "android.settings.SETTINGS";
                                break;
                            default:
                                str2 = "android.settings.SETTINGS";
                                break;
                        }
                        obj3 = AbstractC1564Pa2.s0(str).toString();
                        if (obj3.length() == 0) {
                            obj3 = "Settings";
                        }
                        c1532Os2.Q = null;
                        c1532Os2.R = null;
                        c1532Os2.U = 2;
                        obj = c2676Zs2.f(str2, obj3, c1532Os2);
                        return obj == enumC7579tT ? enumC7579tT : obj;
                    }
                    c1532Os2.Q = this;
                    c1532Os2.R = str;
                    c1532Os2.U = 1;
                    obj = o(e, "open_settings", c1532Os2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2676Zs2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c1532Os2.R;
                    c2676Zs2 = c1532Os2.Q;
                    LX2.c(obj);
                }
                jSONObject = (JSONObject) obj;
                if (jSONObject != null) {
                    return jSONObject;
                }
                C8356wZ2.E("settings: " + str);
                obj2 = AbstractC1564Pa2.s0(str.toLowerCase(Locale.ROOT)).toString();
                switch (obj2.hashCode()) {
                    case -810883302:
                        break;
                    case -331239923:
                        break;
                    case 96801:
                        break;
                    case 102570:
                        break;
                    case 3000946:
                        break;
                    case 3649301:
                        break;
                    case 109627663:
                        break;
                    case 113073566:
                        break;
                    case 648162385:
                        break;
                    case 1671764162:
                        break;
                    case 1901043637:
                        break;
                    case 1968882350:
                        break;
                }
                obj3 = AbstractC1564Pa2.s0(str).toString();
                if (obj3.length() == 0) {
                }
                c1532Os2.Q = null;
                c1532Os2.R = null;
                c1532Os2.U = 2;
                obj = c2676Zs2.f(str2, obj3, c1532Os2);
                if (obj == enumC7579tT) {
                }
            }
        }
        c1532Os2 = new C1532Os2(this, cs);
        obj = c1532Os2.S;
        enumC7579tT = EnumC7579tT.N;
        i = c1532Os2.U;
        if (i != 0) {
        }
        jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
        }
        C8356wZ2.E("settings: " + str);
        obj2 = AbstractC1564Pa2.s0(str.toLowerCase(Locale.ROOT)).toString();
        switch (obj2.hashCode()) {
            case -810883302:
                break;
            case -331239923:
                break;
            case 96801:
                break;
            case 102570:
                break;
            case 3000946:
                break;
            case 3649301:
                break;
            case 109627663:
                break;
            case 113073566:
                break;
            case 648162385:
                break;
            case 1671764162:
                break;
            case 1901043637:
                break;
            case 1968882350:
                break;
        }
        obj3 = AbstractC1564Pa2.s0(str).toString();
        if (obj3.length() == 0) {
        }
        c1532Os2.Q = null;
        c1532Os2.R = null;
        c1532Os2.U = 2;
        obj = c2676Zs2.f(str2, obj3, c1532Os2);
        if (obj == enumC7579tT) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:38:0x0293. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0323 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Type inference failed for: r15v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0324 -> B:12:0x0326). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, CS cs) {
        C1636Ps2 c1636Ps2;
        int i;
        String str2;
        Object a;
        MayaAccessibilityService mayaAccessibilityService;
        ArrayList arrayList;
        ZB0 zb0;
        Iterator it;
        int i2;
        Integer k;
        String str3;
        int i3;
        ArrayList arrayList2;
        int i4;
        ArrayList arrayList3;
        ZB0 zb02;
        Iterator it2;
        C3505dB0 c3505dB0;
        int ordinal;
        C3505dB0 c3505dB02;
        C3505dB0 c3505dB03;
        int i5;
        int i6;
        ArrayList arrayList4;
        ArrayList arrayList5;
        if (cs instanceof C1636Ps2) {
            c1636Ps2 = (C1636Ps2) cs;
            int i7 = c1636Ps2.Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c1636Ps2.Z = i7 - Integer.MIN_VALUE;
                Object obj = c1636Ps2.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1636Ps2.Z;
                String str4 = "message";
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    str2 = str;
                    c1636Ps2.Q = str2;
                    c1636Ps2.Z = 1;
                    a = C3707e.a.a(2500L, c1636Ps2);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (i == 1) {
                    String str5 = (String) c1636Ps2.Q;
                    LX2.c(obj);
                    a = obj;
                    str2 = str5;
                } else if (i == 2) {
                    i6 = c1636Ps2.W;
                    i5 = c1636Ps2.V;
                    c3505dB03 = c1636Ps2.U;
                    it = c1636Ps2.T;
                    arrayList2 = c1636Ps2.S;
                    zb0 = c1636Ps2.R;
                    ?? r15 = (List) c1636Ps2.Q;
                    LX2.c(obj);
                    str3 = "message";
                    arrayList4 = r15;
                    C3505dB0 c3505dB04 = c3505dB03;
                    arrayList3 = arrayList4;
                    c3505dB0 = c3505dB04;
                    Iterator it3 = it;
                    i4 = i6;
                    it2 = it3;
                    ZB0 zb03 = zb0;
                    i3 = i5;
                    zb02 = zb03;
                    EnumC3254cB0 enumC3254cB0 = c3505dB0.a;
                    c1636Ps2.Q = arrayList3;
                    c1636Ps2.R = zb02;
                    c1636Ps2.S = arrayList2;
                    c1636Ps2.T = it2;
                    c1636Ps2.U = c3505dB0;
                    c1636Ps2.V = i3;
                    c1636Ps2.W = i4;
                    c1636Ps2.Z = 3;
                    zb02.getClass();
                    ordinal = enumC3254cB0.ordinal();
                    int i8 = c3505dB0.b;
                    switch (ordinal) {
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = c1636Ps2.W;
                    i3 = c1636Ps2.V;
                    C3505dB0 c3505dB05 = c1636Ps2.U;
                    it2 = c1636Ps2.T;
                    arrayList2 = c1636Ps2.S;
                    zb02 = c1636Ps2.R;
                    ?? r3 = (List) c1636Ps2.Q;
                    LX2.c(obj);
                    str3 = "message";
                    ArrayList arrayList6 = r3;
                    JB0 jb0 = (JB0) obj;
                    boolean z = jb0.a;
                    String str6 = jb0.b;
                    if (z) {
                        File file = W5.a;
                        String lowerCase = c3505dB05.a.name().toLowerCase(Locale.ROOT);
                        int size = arrayList2.size();
                        int size2 = arrayList6.size();
                        StringBuilder q = AbstractC5894mj.q("KEYS stop at=", size, lowerCase, " done=", "/");
                        q.append(size2);
                        q.append(" reason=");
                        String str7 = jb0.c;
                        q.append(str7);
                        W5.c(q.toString());
                        StringBuilder sb = new StringBuilder();
                        if (!arrayList2.isEmpty()) {
                            sb.append("Ho gaya: ");
                            sb.append(SK.R(arrayList2, ", ", null, null, null, 62));
                            sb.append(". ");
                        }
                        sb.append("'");
                        sb.append(c3505dB05.c);
                        sb.append("' pe ruki: ");
                        sb.append(str6);
                        sb.append('.');
                        if (i4 < TK.l(arrayList6)) {
                            sb.append(" Baaki keys nahi dabayi.");
                        }
                        JSONObject s = AbstractC8195vw.s("success", str3, sb.toString(), false);
                        if (str7 != null && !AbstractC2396Xa2.p(str7)) {
                            s.put("_reason", str7);
                        }
                        return s;
                    }
                    arrayList2.add(str6);
                    it = it2;
                    str4 = str3;
                    arrayList = arrayList2;
                    i2 = i3;
                    zb0 = zb02;
                    arrayList5 = arrayList6;
                    if (it.hasNext()) {
                        File file2 = W5.a;
                        W5.c("KEYS ok ".concat(SK.R(arrayList5, " ", null, null, C5917mo2.c0, 30)));
                        return AbstractC8195vw.s("success", str4, AbstractC1815Rl1.g("Ho gaya: ", SK.R(arrayList, ", ", null, null, null, 62), "."), true);
                    }
                    int i9 = i2 + 1;
                    C3505dB0 c3505dB06 = (C3505dB0) it.next();
                    if (i2 > 0) {
                        c1636Ps2.Q = arrayList5;
                        c1636Ps2.R = zb0;
                        c1636Ps2.S = arrayList;
                        c1636Ps2.T = it;
                        c1636Ps2.U = c3505dB06;
                        c1636Ps2.V = i9;
                        c1636Ps2.W = i2;
                        c1636Ps2.Z = 2;
                        str3 = str4;
                        if (AbstractC4040fJ2.d(80L, c1636Ps2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        arrayList2 = arrayList;
                        i6 = i2;
                        arrayList4 = arrayList5;
                        c3505dB03 = c3505dB06;
                        i5 = i9;
                        C3505dB0 c3505dB042 = c3505dB03;
                        arrayList3 = arrayList4;
                        c3505dB0 = c3505dB042;
                        Iterator it32 = it;
                        i4 = i6;
                        it2 = it32;
                        ZB0 zb032 = zb0;
                        i3 = i5;
                        zb02 = zb032;
                        EnumC3254cB0 enumC3254cB02 = c3505dB0.a;
                        c1636Ps2.Q = arrayList3;
                        c1636Ps2.R = zb02;
                        c1636Ps2.S = arrayList2;
                        c1636Ps2.T = it2;
                        c1636Ps2.U = c3505dB0;
                        c1636Ps2.V = i3;
                        c1636Ps2.W = i4;
                        c1636Ps2.Z = 3;
                        zb02.getClass();
                        ordinal = enumC3254cB02.ordinal();
                        int i82 = c3505dB0.b;
                        switch (ordinal) {
                            case 0:
                                c3505dB02 = c3505dB0;
                                obj = zb02.o(1, i82, c1636Ps2);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c3505dB05 = c3505dB02;
                                arrayList6 = arrayList3;
                                JB0 jb02 = (JB0) obj;
                                boolean z2 = jb02.a;
                                String str62 = jb02.b;
                                if (z2) {
                                }
                                break;
                            case 1:
                                c3505dB02 = c3505dB0;
                                obj = zb02.o(-1, i82, c1636Ps2);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 2:
                                c3505dB02 = c3505dB0;
                                obj = zb02.u(i82, new YE(zb02, null, 3), c1636Ps2);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 3:
                                c3505dB02 = c3505dB0;
                                obj = zb02.v(c1636Ps2);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 4:
                                c3505dB02 = c3505dB0;
                                obj = zb02.j(16384, c1636Ps2, "copy");
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 5:
                                c3505dB02 = c3505dB0;
                                obj = zb02.t(c1636Ps2);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 6:
                                c3505dB02 = c3505dB0;
                                obj = zb02.j(65536, c1636Ps2, "cut");
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 7:
                                c3505dB02 = c3505dB0;
                                obj = zb02.b(i82, c1636Ps2);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 8:
                                c3505dB02 = c3505dB0;
                                obj = zb02.i(c1636Ps2);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 9:
                                c3505dB02 = c3505dB0;
                                obj = zb02.u(i82, new WB0(zb02, null, 0), c1636Ps2);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 10:
                            case 11:
                            case 12:
                            case TYPE_UINT32_VALUE:
                                c3505dB02 = c3505dB0;
                                obj = zb02.a(enumC3254cB02, i82, c1636Ps2);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case TYPE_ENUM_VALUE:
                            case 15:
                                c3505dB02 = c3505dB0;
                                obj = zb02.s(i82, c1636Ps2, enumC3254cB02 == EnumC3254cB0.PAGE_DOWN);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            case 16:
                                c3505dB02 = c3505dB0;
                                obj = new JB0("undo (ctrl+z) phone pe app ke bahar se nahi hota — galat likha ho to 'ctrl+a' ke baad type_text se sahi text likho", "blocked_by_os", false);
                                if (obj == enumC7579tT) {
                                }
                                break;
                            default:
                                throw new RuntimeException();
                        }
                    } else {
                        str3 = str4;
                        arrayList2 = arrayList;
                        it2 = it;
                        i4 = i2;
                        c3505dB0 = c3505dB06;
                        zb02 = zb0;
                        i3 = i9;
                        arrayList3 = arrayList5;
                        EnumC3254cB0 enumC3254cB022 = c3505dB0.a;
                        c1636Ps2.Q = arrayList3;
                        c1636Ps2.R = zb02;
                        c1636Ps2.S = arrayList2;
                        c1636Ps2.T = it2;
                        c1636Ps2.U = c3505dB0;
                        c1636Ps2.V = i3;
                        c1636Ps2.W = i4;
                        c1636Ps2.Z = 3;
                        zb02.getClass();
                        ordinal = enumC3254cB022.ordinal();
                        int i822 = c3505dB0.b;
                        switch (ordinal) {
                        }
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                    if (!AbstractC2396Xa2.p("needs_permission")) {
                        s2.put("_reason", "needs_permission");
                    }
                    return s2;
                }
                Map map = AbstractC3755eB0.a;
                String str8 = "";
                if (str2 == null) {
                    str2 = "";
                }
                String g = AbstractC1815Rl1.g(" ", AbstractC1564Pa2.s0(Pattern.compile("\\s*\\*\\s*").matcher(AbstractC1815Rl1.l("\\s*\\+\\s*", AbstractC2396Xa2.s(AbstractC2396Xa2.s(str2.toLowerCase(Locale.ROOT), "control", "ctrl", false), "cmd", "ctrl", false), "+")).replaceAll("*").replace(',', ' ')).toString(), " ");
                Map map2 = AbstractC3755eB0.a;
                Set keySet = map2.keySet();
                ArrayList arrayList7 = new ArrayList();
                for (Object obj2 : keySet) {
                    String str9 = g;
                    String str10 = str8;
                    if (AbstractC1564Pa2.y((String) obj2, ' ')) {
                        arrayList7.add(obj2);
                    }
                    g = str9;
                    str8 = str10;
                }
                String str11 = g;
                String str12 = str8;
                String str13 = str11;
                for (Iterator it4 = SK.k0(arrayList7, new IT(28)).iterator(); it4.hasNext(); it4 = it4) {
                    String str14 = (String) it4.next();
                    str13 = AbstractC2396Xa2.s(str13, AbstractC1815Rl1.g(" ", str14, " "), AbstractC1815Rl1.g(" ", str14.replace(' ', '_'), " "), false);
                }
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                List p = AbstractC8195vw.p("\\s+", 0, AbstractC1564Pa2.s0(str13).toString());
                ArrayList arrayList10 = new ArrayList();
                for (Object obj3 : p) {
                    if (((String) obj3).length() > 0) {
                        arrayList10.add(obj3);
                    }
                }
                Iterator it5 = arrayList10.iterator();
                while (it5.hasNext()) {
                    String str15 = (String) it5.next();
                    Iterator it6 = it5;
                    int P = AbstractC1564Pa2.P(str15, '*', 0, 6);
                    C1636Ps2 c1636Ps22 = c1636Ps2;
                    String replace = (P > 0 ? str15.substring(0, P) : str15).replace('_', ' ');
                    int intValue = (P <= 0 || (k = AbstractC2292Wa2.k(10, str15.substring(P + 1))) == null) ? 1 : k.intValue();
                    EnumC3254cB0 enumC3254cB03 = (EnumC3254cB0) map2.get(replace);
                    if (enumC3254cB03 == null) {
                        arrayList9.add(replace);
                        c1636Ps2 = c1636Ps22;
                        it5 = it6;
                    } else {
                        arrayList8.add(new C3505dB0(enumC3254cB03, BU2.l(intValue, 1, 20), replace));
                        c1636Ps2 = c1636Ps22;
                        it5 = it6;
                    }
                }
                C1636Ps2 c1636Ps23 = c1636Ps2;
                if ((!arrayList9.isEmpty()) || arrayList8.isEmpty()) {
                    JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(arrayList9.isEmpty() ^ true ? AbstractC1815Rl1.g("Ye keys samajh nahi aayi: ", SK.R(arrayList9, ", ", null, null, null, 62), ". ") : str12, "Koi key nahi dabayi. Chalne wali keys: tab, shift+tab, enter, ctrl+a, ctrl+c, ctrl+x, ctrl+v, backspace, clear, esc, up/down/left/right, page down, page up; repeat ke liye key*N."), false);
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s3.put("_reason", "needs_input");
                    }
                    return s3;
                }
                ZB0 zb04 = new ZB0(mayaAccessibilityService);
                arrayList = new ArrayList();
                zb0 = zb04;
                it = arrayList8.iterator();
                c1636Ps2 = c1636Ps23;
                i2 = 0;
                arrayList5 = arrayList8;
                if (it.hasNext()) {
                }
            }
        }
        c1636Ps2 = new C1636Ps2(this, cs);
        Object obj4 = c1636Ps2.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1636Ps2.Z;
        String str42 = "message";
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        C1740Qs2 c1740Qs2;
        int i;
        String str;
        String str2;
        ClipData.Item itemAt;
        CharSequence text;
        MayaAccessibilityService mayaAccessibilityService;
        CharSequence text2;
        String obj;
        String obj2;
        if (cs instanceof C1740Qs2) {
            c1740Qs2 = (C1740Qs2) cs;
            int i2 = c1740Qs2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1740Qs2.S = i2 - Integer.MIN_VALUE;
                Object obj3 = c1740Qs2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1740Qs2.S;
                str = null;
                if (i != 0) {
                    LX2.c(obj3);
                    ClipData primaryClip = ((ClipboardManager) this.a.getSystemService("clipboard")).getPrimaryClip();
                    if (primaryClip != null) {
                        if (primaryClip.getItemCount() <= 0) {
                            primaryClip = null;
                        }
                        if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null && (text = itemAt.getText()) != null) {
                            str2 = text.toString();
                            if (str2 == null && !AbstractC2396Xa2.p(str2)) {
                                return AbstractC8195vw.s("success", "message", "Clipboard me yeh hai: ".concat(str2), true);
                            }
                            C3707e c3707e = C3707e.a;
                            c1740Qs2.S = 1;
                            obj3 = C3707e.a.a(2500L, c1740Qs2);
                            if (obj3 == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                    }
                    str2 = null;
                    if (str2 == null) {
                    }
                    C3707e c3707e2 = C3707e.a;
                    c1740Qs2.S = 1;
                    obj3 = C3707e.a.a(2500L, c1740Qs2);
                    if (obj3 == enumC7579tT) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj3);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj3;
                if (mayaAccessibilityService != null) {
                    AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
                    AccessibilityNodeInfo findFocus = rootInActiveWindow != null ? rootInActiveWindow.findFocus(1) : null;
                    if (findFocus != null && (text2 = findFocus.getText()) != null && (obj = text2.toString()) != null && (obj2 = AbstractC1564Pa2.s0(obj).toString()) != null && obj2.length() != 0) {
                        str = obj2;
                    }
                }
                if (str == null && !AbstractC2396Xa2.p(str)) {
                    return AbstractC8195vw.s("success", "message", "Jo field abhi select hai usme yeh hai: ".concat(str), true);
                }
                JSONObject s = AbstractC8195vw.s("success", "message", "Clipboard khaali hai (ya background me Android ne read block kar diya). Maya app saamne rakh ke copy karo, phir bolo — ya text select karke.", false);
                if (!AbstractC2396Xa2.p("blocked_by_os")) {
                    s.put("_reason", "blocked_by_os");
                }
                return s;
            }
        }
        c1740Qs2 = new C1740Qs2(this, cs);
        Object obj32 = c1740Qs2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1740Qs2.S;
        str = null;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj32;
        if (mayaAccessibilityService != null) {
        }
        if (str == null) {
        }
        JSONObject s2 = AbstractC8195vw.s("success", "message", "Clipboard khaali hai (ya background me Android ne read block kar diya). Maya app saamne rakh ke copy karo, phir bolo — ya text select karke.", false);
        if (!AbstractC2396Xa2.p("blocked_by_os")) {
        }
        return s2;
    }

    public final JSONObject j(boolean z) {
        String str;
        try {
            CameraManager cameraManager = (CameraManager) this.a.getSystemService("camera");
            String[] cameraIdList = cameraManager.getCameraIdList();
            int length = cameraIdList.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    str = null;
                    break;
                }
                str = cameraIdList[i];
                if (TX2.b(cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                    break;
                }
                i++;
            }
            if (str == null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("message", "Is phone me torch nahi mila.");
                return jSONObject;
            }
            cameraManager.setTorchMode(str, z);
            String str2 = z ? "Torch on kar di 🔦" : "Torch off kar di.";
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("message", str2);
            return jSONObject2;
        } catch (Exception e) {
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Torch toggle fail: ", e.getMessage()), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, Boolean bool, CS cs) {
        C1844Rs2 c1844Rs2;
        int i;
        boolean booleanValue;
        int i2;
        boolean z;
        HX1 hx1;
        C2676Zs2 c2676Zs2;
        if (cs instanceof C1844Rs2) {
            c1844Rs2 = (C1844Rs2) cs;
            int i3 = c1844Rs2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1844Rs2.V = i3 - Integer.MIN_VALUE;
                C1844Rs2 c1844Rs22 = c1844Rs2;
                Object obj = c1844Rs22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1844Rs22.V;
                if (i != 0) {
                    LX2.c(obj);
                    ArrayList f = JX1.f(str);
                    if (!f.isEmpty()) {
                        Iterator it = f.iterator();
                        while (it.hasNext()) {
                            if (JX1.c.contains((String) it.next())) {
                                break;
                            }
                        }
                    }
                    List<C1727Qp1> x0 = SK.x0(f);
                    if (!x0.isEmpty()) {
                        for (C1727Qp1 c1727Qp1 : x0) {
                            String str2 = (String) c1727Qp1.N;
                            String str3 = (String) c1727Qp1.O;
                            if (TX2.b(str2, "flash") && TX2.b(str3, "light")) {
                                if (bool != null) {
                                    return j(bool.booleanValue());
                                }
                                JSONObject s = AbstractC8195vw.s("success", "message", "Torch on karun ya off?", false);
                                if (AbstractC2396Xa2.p("needs_input")) {
                                    return s;
                                }
                                s.put("_reason", "needs_input");
                                return s;
                            }
                        }
                    }
                    HX1 e = JX1.e(str);
                    if (e == null) {
                        JSONObject s2 = AbstractC8195vw.s("success", "message", "Kaunsi setting? wifi, bluetooth, mobile data, airplane mode, location, NFC, hotspot, dark mode, auto-rotate, battery saver ya DND. (Koi aur switch ho to open_settings se uska page kholo.)", false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s2.put("_reason", "needs_input");
                        }
                        return s2;
                    }
                    String c = C8266wD0.c(3, 0L);
                    Boolean g = JX1.g(c, e);
                    if (g != null) {
                        booleanValue = g.booleanValue();
                    } else {
                        if (bool == null) {
                            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(e.N, " on karun ya off?"), false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                s3.put("_reason", "needs_input");
                            }
                            return s3;
                        }
                        booleanValue = bool.booleanValue();
                    }
                    String str4 = booleanValue ? "on" : "off";
                    if (g != null && bool != null && !g.equals(bool)) {
                        File file = W5.a;
                        AbstractC8195vw.z(AbstractC8195vw.o("SETTINGS toggle ", e.name().toLowerCase(Locale.ROOT), " words=", str4, " model="), bool.booleanValue() ? "on" : "off", " -> words");
                    }
                    long j = AbstractC0389Ds2.a.get();
                    long currentTimeMillis = System.currentTimeMillis();
                    IX1 ix1 = this.c;
                    ArrayList f2 = JX1.f(c);
                    if (f2.isEmpty()) {
                        i2 = 1;
                    } else {
                        ArrayList a = JX1.a(f2);
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = a.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            Iterator it3 = it2;
                            if (((C1727Qp1) next).O == e) {
                                arrayList.add(next);
                            }
                            it2 = it3;
                        }
                        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add((C9204zy0) ((C1727Qp1) it4.next()).N);
                        }
                        if (!arrayList2.isEmpty()) {
                            i2 = 2;
                        } else {
                            if (ix1 != null && ix1.a == e && ix1.b == booleanValue && j > ix1.c) {
                                long j2 = currentTimeMillis - ix1.d;
                                if (0 <= j2 && j2 < 90001 && f2.size() <= 12) {
                                    if (!f2.isEmpty()) {
                                        Iterator it5 = f2.iterator();
                                        while (it5.hasNext()) {
                                            if (JX1.i.contains((String) it5.next())) {
                                                break;
                                            }
                                        }
                                    }
                                    if (!f2.isEmpty()) {
                                        Iterator it6 = f2.iterator();
                                        while (it6.hasNext()) {
                                            String str5 = (String) it6.next();
                                            if (JX1.g.contains(str5) || JX1.e.contains(str5) || JX1.f.contains(str5) || JX1.h.contains(str5)) {
                                                i2 = 3;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            i2 = 4;
                        }
                    }
                    int C = AbstractC8195vw.C(i2);
                    if (C == 2) {
                        this.c = null;
                    } else if (C == 3) {
                        this.c = new IX1(e, booleanValue, j, currentTimeMillis);
                        File file2 = W5.a;
                        W5.c("SETTINGS toggle " + e.name().toLowerCase(Locale.ROOT) + " want=" + str4 + " outcome=not_asked done=false src=settings_toggle");
                        String str6 = e.N;
                        JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("User ki abhi ki baat me ", str6, " ka zikr nahi tha, isliye kuch nahi badla. Chahiye to ek baar pooch lo: '", str6, " "), str4, " kar doon?' - unki haan ke baad yahi call dobara karo."), false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s4.put("_reason", "blocked_by_policy");
                        }
                        return s4;
                    }
                    C1888Sd2 c1888Sd2 = C1888Sd2.a;
                    Context context = this.a;
                    c1844Rs22.Q = this;
                    c1844Rs22.R = e;
                    c1844Rs22.S = booleanValue;
                    c1844Rs22.V = 1;
                    z = booleanValue;
                    Object e2 = c1888Sd2.e(context, e, z, "settings_toggle", c1844Rs22);
                    if (e2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    hx1 = e;
                    obj = e2;
                    c2676Zs2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c1844Rs22.S;
                    hx1 = c1844Rs22.R;
                    c2676Zs2 = c1844Rs22.Q;
                    LX2.c(obj);
                }
                c2676Zs2.getClass();
                return n(hx1, z, (AbstractC2871ae2) obj);
            }
        }
        c1844Rs2 = new C1844Rs2(this, cs);
        C1844Rs2 c1844Rs222 = c1844Rs2;
        Object obj2 = c1844Rs222.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1844Rs222.V;
        if (i != 0) {
        }
        c2676Zs2.getClass();
        return n(hx1, z, (AbstractC2871ae2) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04f4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x03e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x047c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x038a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2, CS cs) {
        C1948Ss2 c1948Ss2;
        int i;
        Object rk1;
        String str3;
        ArrayList arrayList;
        EnumC7579tT enumC7579tT;
        C2177Uy c2177Uy;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        String str10;
        String str11;
        C4831iT0 c4831iT0;
        String str12;
        EnumC7579tT enumC7579tT2;
        String str13;
        C2676Zs2 c2676Zs2;
        C1937Sq c1937Sq;
        String str14;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        String str15;
        String str16;
        String str17;
        Object obj;
        C2177Uy next;
        EnumC7579tT enumC7579tT3;
        boolean booleanValue;
        Object rk12;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        boolean z2;
        MayaAccessibilityService mayaAccessibilityService2;
        C1937Sq c1937Sq2;
        String str18;
        AccessibilityNodeInfo accessibilityNodeInfo6;
        C2676Zs2 c2676Zs22;
        String str19;
        boolean z3;
        AccessibilityNodeInfo accessibilityNodeInfo7;
        EnumC7579tT enumC7579tT4;
        String str20;
        String str21;
        Object m;
        String str22;
        Object obj2;
        MayaAccessibilityService mayaAccessibilityService3 = mayaAccessibilityService;
        String str23 = str;
        String str24 = str2;
        if (cs instanceof C1948Ss2) {
            c1948Ss2 = (C1948Ss2) cs;
            int i2 = c1948Ss2.b0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1948Ss2.b0 = i2 - Integer.MIN_VALUE;
                C1948Ss2 c1948Ss22 = c1948Ss2;
                Object obj3 = c1948Ss22.Z;
                EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
                i = c1948Ss22.b0;
                String str25 = "success";
                if (i != 0) {
                    LX2.c(obj3);
                    String L = mayaAccessibilityService.L();
                    try {
                        accessibilityNodeInfo.refresh();
                        rk1 = MayaAccessibilityService.e(accessibilityNodeInfo);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    C1937Sq c1937Sq3 = (C1937Sq) rk1;
                    ArrayList b = mayaAccessibilityService.b();
                    str3 = "button:unlabeled";
                    ArrayList arrayList2 = new ArrayList(UK.t(b, 10));
                    Iterator it = b.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((C4831iT0) it.next()).b);
                    }
                    if (c1937Sq3 != null) {
                        List list = AbstractC1672Qb2.a;
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ArrayList arrayList4 = arrayList2;
                            Object next2 = it2.next();
                            Iterator it3 = it2;
                            C2177Uy c2177Uy2 = (C2177Uy) next2;
                            if (!c2177Uy2.f || !c2177Uy2.h || c2177Uy2.g || TX2.b(c2177Uy2.e, c1937Sq3) || !AbstractC1672Qb2.b(c1937Sq3, c2177Uy2) || AbstractC1672Qb2.c(c2177Uy2)) {
                                enumC7579tT3 = enumC7579tT5;
                            } else {
                                List list2 = AbstractC1672Qb2.a;
                                enumC7579tT3 = enumC7579tT5;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator it4 = list2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            Iterator it5 = it4;
                                            if (AbstractC1672Qb2.a(AbstractC1672Qb2.f(c2177Uy2), (String) it4.next())) {
                                                arrayList3.add(next2);
                                                break;
                                            }
                                            it4 = it5;
                                        }
                                    }
                                }
                            }
                            arrayList2 = arrayList4;
                            it2 = it3;
                            enumC7579tT5 = enumC7579tT3;
                        }
                        arrayList = arrayList2;
                        enumC7579tT = enumC7579tT5;
                        Iterator it6 = arrayList3.iterator();
                        if (it6.hasNext()) {
                            next = it6.next();
                            if (it6.hasNext()) {
                                C2177Uy c2177Uy3 = (C2177Uy) next;
                                int d = c2177Uy3.e.d();
                                int i3 = c1937Sq3.c;
                                int abs = Math.abs(d - i3) + (c2177Uy3.e.d() >= c1937Sq3.d() ? 0 : 10000);
                                Object obj4 = next;
                                while (true) {
                                    Object next3 = it6.next();
                                    Object obj5 = obj4;
                                    C2177Uy c2177Uy4 = (C2177Uy) next3;
                                    int i4 = i3;
                                    int abs2 = Math.abs(c2177Uy4.e.d() - i3) + (c2177Uy4.e.d() >= c1937Sq3.d() ? 0 : 10000);
                                    if (abs > abs2) {
                                        abs = abs2;
                                        next = next3;
                                    } else {
                                        next = obj5;
                                    }
                                    if (!it6.hasNext()) {
                                        break;
                                    }
                                    i3 = i4;
                                    obj4 = next;
                                }
                            }
                        } else {
                            next = 0;
                        }
                        c2177Uy = next;
                    } else {
                        arrayList = arrayList2;
                        enumC7579tT = enumC7579tT5;
                        c2177Uy = null;
                    }
                    if (c2177Uy != null) {
                        List list3 = C7124re0.a;
                        if (C7124re0.n.contains(str24)) {
                            String c = c2177Uy.c();
                            if (!C7124re0.a(c) ? false : !BT2.e(BT2.d(c), C7124re0.l) ? true : !BT2.a(BT2.d(mayaAccessibilityService.F().a), C7124re0.m)) {
                                File file = W5.a;
                                W5.c("TYPE submit held final=" + AbstractC1564Pa2.p0(30, c2177Uy.c()) + " pkg=" + str24);
                                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(AbstractC8195vw.o("Type kar diya: \"", str23, "\". Bhejne wala button '", c2177Uy.c(), "' aakhri button hai (form jayega / paisa lagega), isliye khud NAHI dabaya. User se poochho, haan pe tap_text('"), c2177Uy.c(), "') karo."), true);
                            }
                        }
                    }
                    if (c2177Uy != null) {
                        Iterator it7 = b.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it7.next();
                            if (((C4831iT0) obj).b == c2177Uy) {
                                break;
                            }
                        }
                        C4831iT0 c4831iT02 = (C4831iT0) obj;
                        if (c4831iT02 != null) {
                            accessibilityNodeInfo2 = c4831iT02.a;
                            if (accessibilityNodeInfo2 == null && mayaAccessibilityService3.h(accessibilityNodeInfo2)) {
                                String str26 = c2177Uy.d;
                                if (str26 == null) {
                                    str26 = c2177Uy.c();
                                }
                                String concat = "button:".concat(AbstractC1564Pa2.p0(40, str26));
                                c1948Ss22.Q = str23;
                                c1948Ss22.R = str24;
                                c1948Ss22.S = concat;
                                c1948Ss22.b0 = 1;
                                str4 = "message";
                                str5 = "none";
                                str16 = " pkg=";
                                str17 = "Type kar diya: \"";
                                Object m2 = m(this, accessibilityNodeInfo, str, mayaAccessibilityService, L, c1948Ss22);
                                EnumC7579tT enumC7579tT6 = enumC7579tT;
                                if (m2 == enumC7579tT6) {
                                    return enumC7579tT6;
                                }
                                str9 = concat;
                                obj3 = m2;
                                z = ((Boolean) obj3).booleanValue();
                                str6 = str17;
                                str8 = str23;
                                str7 = str16;
                            } else {
                                str4 = "message";
                                str5 = "none";
                                EnumC7579tT enumC7579tT7 = enumC7579tT;
                                if (MayaAccessibilityService.v(accessibilityNodeInfo)) {
                                    str6 = "Type kar diya: \"";
                                    if (c1937Sq3 != null) {
                                        C2177Uy e = AbstractC1672Qb2.e(c1937Sq3, arrayList);
                                        if (e != null) {
                                            Iterator it8 = b.iterator();
                                            while (true) {
                                                if (!it8.hasNext()) {
                                                    c4831iT0 = null;
                                                    break;
                                                }
                                                ?? next4 = it8.next();
                                                if (((C4831iT0) next4).b == e) {
                                                    c4831iT0 = next4;
                                                    break;
                                                }
                                            }
                                            C4831iT0 c4831iT03 = c4831iT0;
                                            if (c4831iT03 != null) {
                                                accessibilityNodeInfo3 = c4831iT03.a;
                                                if (accessibilityNodeInfo3 != null && mayaAccessibilityService3.h(accessibilityNodeInfo3)) {
                                                    c1948Ss22.Q = str23;
                                                    c1948Ss22.R = str24;
                                                    c1948Ss22.S = str3;
                                                    c1948Ss22.b0 = 5;
                                                    str7 = " pkg=";
                                                    obj3 = m(this, accessibilityNodeInfo, str, mayaAccessibilityService, L, c1948Ss22);
                                                    if (obj3 != enumC7579tT7) {
                                                        return enumC7579tT7;
                                                    }
                                                    str10 = str23;
                                                    str11 = str3;
                                                    z = ((Boolean) obj3).booleanValue();
                                                    str8 = str10;
                                                    str9 = str11;
                                                }
                                            }
                                        }
                                        accessibilityNodeInfo3 = null;
                                        if (accessibilityNodeInfo3 != null) {
                                            c1948Ss22.Q = str23;
                                            c1948Ss22.R = str24;
                                            c1948Ss22.S = str3;
                                            c1948Ss22.b0 = 5;
                                            str7 = " pkg=";
                                            obj3 = m(this, accessibilityNodeInfo, str, mayaAccessibilityService, L, c1948Ss22);
                                            if (obj3 != enumC7579tT7) {
                                            }
                                        }
                                    }
                                    str7 = " pkg=";
                                    str8 = str23;
                                    str9 = str5;
                                    z = false;
                                } else {
                                    c1948Ss22.Q = this;
                                    c1948Ss22.R = mayaAccessibilityService3;
                                    c1948Ss22.S = accessibilityNodeInfo;
                                    c1948Ss22.T = str23;
                                    c1948Ss22.U = str24;
                                    c1948Ss22.V = L;
                                    c1948Ss22.W = c1937Sq3;
                                    c1948Ss22.X = "ime";
                                    c1948Ss22.b0 = 2;
                                    str12 = " pkg=";
                                    str6 = "Type kar diya: \"";
                                    enumC7579tT2 = enumC7579tT7;
                                    str13 = "ime_newline";
                                    Object m3 = m(this, accessibilityNodeInfo, str, mayaAccessibilityService, L, c1948Ss22);
                                    if (m3 == enumC7579tT2) {
                                        return enumC7579tT2;
                                    }
                                    c2676Zs2 = this;
                                    c1937Sq = c1937Sq3;
                                    obj3 = m3;
                                    str14 = "ime";
                                    accessibilityNodeInfo4 = accessibilityNodeInfo;
                                    str8 = str23;
                                    str15 = L;
                                    booleanValue = ((Boolean) obj3).booleanValue();
                                    if (!booleanValue) {
                                    }
                                    str18 = str24;
                                    String str27 = str15;
                                    accessibilityNodeInfo6 = accessibilityNodeInfo4;
                                    mayaAccessibilityService2 = mayaAccessibilityService3;
                                    c2676Zs22 = c2676Zs2;
                                    str19 = str27;
                                    if (booleanValue) {
                                    }
                                    z3 = booleanValue;
                                    str24 = str18;
                                    str7 = str12;
                                    str25 = "success";
                                    str9 = str14;
                                    z = z3;
                                }
                            }
                        }
                    }
                    accessibilityNodeInfo2 = null;
                    if (accessibilityNodeInfo2 == null) {
                    }
                    str4 = "message";
                    str5 = "none";
                    EnumC7579tT enumC7579tT72 = enumC7579tT;
                    if (MayaAccessibilityService.v(accessibilityNodeInfo)) {
                    }
                } else if (i == 1) {
                    String str28 = (String) c1948Ss22.S;
                    String str29 = (String) c1948Ss22.R;
                    String str30 = (String) c1948Ss22.Q;
                    LX2.c(obj3);
                    str4 = "message";
                    str5 = "none";
                    str16 = " pkg=";
                    str24 = str29;
                    str23 = str30;
                    str9 = str28;
                    str17 = "Type kar diya: \"";
                    z = ((Boolean) obj3).booleanValue();
                    str6 = str17;
                    str8 = str23;
                    str7 = str16;
                } else if (i == 2) {
                    String str31 = c1948Ss22.X;
                    C1937Sq c1937Sq4 = c1948Ss22.W;
                    str15 = c1948Ss22.V;
                    str24 = c1948Ss22.U;
                    str8 = c1948Ss22.T;
                    AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) c1948Ss22.S;
                    MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c1948Ss22.R;
                    C2676Zs2 c2676Zs23 = (C2676Zs2) c1948Ss22.Q;
                    LX2.c(obj3);
                    str4 = "message";
                    str12 = " pkg=";
                    str6 = "Type kar diya: \"";
                    str13 = "ime_newline";
                    str3 = "button:unlabeled";
                    enumC7579tT2 = enumC7579tT5;
                    str14 = str31;
                    c2676Zs2 = c2676Zs23;
                    str5 = "none";
                    c1937Sq = c1937Sq4;
                    accessibilityNodeInfo4 = accessibilityNodeInfo8;
                    mayaAccessibilityService3 = mayaAccessibilityService4;
                    booleanValue = ((Boolean) obj3).booleanValue();
                    if (!booleanValue) {
                        try {
                            accessibilityNodeInfo4.refresh();
                            CharSequence text = accessibilityNodeInfo4.getText();
                            rk12 = text != null ? text.toString() : null;
                        } catch (Throwable th2) {
                            rk12 = new RK1(th2);
                        }
                        if (rk12 instanceof RK1) {
                            rk12 = null;
                        }
                        if (AbstractC1672Qb2.d(str8, (String) rk12)) {
                            c1948Ss22.Q = c2676Zs2;
                            c1948Ss22.R = mayaAccessibilityService3;
                            c1948Ss22.S = accessibilityNodeInfo4;
                            c1948Ss22.T = str8;
                            c1948Ss22.U = str24;
                            c1948Ss22.V = str15;
                            c1948Ss22.W = c1937Sq;
                            c1948Ss22.X = null;
                            c1948Ss22.Y = booleanValue;
                            c1948Ss22.b0 = 3;
                            if (mayaAccessibilityService3.R(accessibilityNodeInfo4, str8, c1948Ss22) == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            accessibilityNodeInfo5 = accessibilityNodeInfo4;
                            z2 = booleanValue;
                            mayaAccessibilityService2 = mayaAccessibilityService3;
                            c1937Sq2 = c1937Sq;
                            c1937Sq = c1937Sq2;
                            booleanValue = z2;
                            str14 = str13;
                            c2676Zs22 = c2676Zs2;
                            str19 = str15;
                            accessibilityNodeInfo6 = accessibilityNodeInfo5;
                            str18 = str24;
                            if (booleanValue) {
                            }
                            z3 = booleanValue;
                            str24 = str18;
                            str7 = str12;
                            str25 = "success";
                            str9 = str14;
                            z = z3;
                        }
                    }
                    str18 = str24;
                    String str272 = str15;
                    accessibilityNodeInfo6 = accessibilityNodeInfo4;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    c2676Zs22 = c2676Zs2;
                    str19 = str272;
                    if (booleanValue) {
                    }
                    z3 = booleanValue;
                    str24 = str18;
                    str7 = str12;
                    str25 = "success";
                    str9 = str14;
                    z = z3;
                } else if (i == 3) {
                    boolean z4 = c1948Ss22.Y;
                    c1937Sq2 = c1948Ss22.W;
                    str15 = c1948Ss22.V;
                    str24 = c1948Ss22.U;
                    str8 = c1948Ss22.T;
                    z2 = z4;
                    AccessibilityNodeInfo accessibilityNodeInfo9 = (AccessibilityNodeInfo) c1948Ss22.S;
                    MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) c1948Ss22.R;
                    C2676Zs2 c2676Zs24 = (C2676Zs2) c1948Ss22.Q;
                    LX2.c(obj3);
                    accessibilityNodeInfo5 = accessibilityNodeInfo9;
                    str4 = "message";
                    str12 = " pkg=";
                    str6 = "Type kar diya: \"";
                    str13 = "ime_newline";
                    str3 = "button:unlabeled";
                    enumC7579tT2 = enumC7579tT5;
                    c2676Zs2 = c2676Zs24;
                    str5 = "none";
                    mayaAccessibilityService2 = mayaAccessibilityService5;
                    c1937Sq = c1937Sq2;
                    booleanValue = z2;
                    str14 = str13;
                    c2676Zs22 = c2676Zs2;
                    str19 = str15;
                    accessibilityNodeInfo6 = accessibilityNodeInfo5;
                    str18 = str24;
                    if (!booleanValue || c1937Sq == null) {
                        z3 = booleanValue;
                    } else {
                        List list4 = AbstractC1672Qb2.a;
                        ArrayList b2 = mayaAccessibilityService2.b();
                        z3 = booleanValue;
                        ArrayList arrayList5 = new ArrayList(UK.t(b2, 10));
                        Iterator it9 = b2.iterator();
                        while (it9.hasNext()) {
                            arrayList5.add(((C4831iT0) it9.next()).b);
                        }
                        C2177Uy e2 = AbstractC1672Qb2.e(c1937Sq, arrayList5);
                        if (e2 != null) {
                            Iterator it10 = mayaAccessibilityService2.b().iterator();
                            while (true) {
                                if (!it10.hasNext()) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = it10.next();
                                Iterator it11 = it10;
                                if (TX2.b(((C4831iT0) obj2).b.e, e2.e)) {
                                    break;
                                }
                                it10 = it11;
                            }
                            C4831iT0 c4831iT04 = (C4831iT0) obj2;
                            if (c4831iT04 != null) {
                                accessibilityNodeInfo7 = c4831iT04.a;
                                if (accessibilityNodeInfo7 != null && TX2.b(str14, str13) && mayaAccessibilityService2.h(accessibilityNodeInfo7)) {
                                    c1948Ss22.Q = str8;
                                    c1948Ss22.R = str18;
                                    String str32 = str3;
                                    c1948Ss22.S = str32;
                                    c1948Ss22.T = null;
                                    c1948Ss22.U = null;
                                    c1948Ss22.V = null;
                                    c1948Ss22.W = null;
                                    c1948Ss22.X = null;
                                    c1948Ss22.b0 = 4;
                                    enumC7579tT4 = enumC7579tT2;
                                    str20 = str12;
                                    str21 = "success";
                                    m = m(c2676Zs22, accessibilityNodeInfo6, str8, mayaAccessibilityService2, str19, c1948Ss22);
                                    if (m != enumC7579tT4) {
                                        return enumC7579tT4;
                                    }
                                    str22 = str32;
                                    str24 = str18;
                                    str7 = str20;
                                    str9 = str22;
                                    z = ((Boolean) m).booleanValue();
                                    str25 = str21;
                                }
                            }
                        }
                        accessibilityNodeInfo7 = null;
                        if (accessibilityNodeInfo7 != null) {
                            c1948Ss22.Q = str8;
                            c1948Ss22.R = str18;
                            String str322 = str3;
                            c1948Ss22.S = str322;
                            c1948Ss22.T = null;
                            c1948Ss22.U = null;
                            c1948Ss22.V = null;
                            c1948Ss22.W = null;
                            c1948Ss22.X = null;
                            c1948Ss22.b0 = 4;
                            enumC7579tT4 = enumC7579tT2;
                            str20 = str12;
                            str21 = "success";
                            m = m(c2676Zs22, accessibilityNodeInfo6, str8, mayaAccessibilityService2, str19, c1948Ss22);
                            if (m != enumC7579tT4) {
                            }
                        }
                    }
                    str24 = str18;
                    str7 = str12;
                    str25 = "success";
                    str9 = str14;
                    z = z3;
                } else if (i == 4) {
                    str22 = (String) c1948Ss22.S;
                    String str33 = (String) c1948Ss22.R;
                    String str34 = (String) c1948Ss22.Q;
                    LX2.c(obj3);
                    str4 = "message";
                    str5 = "none";
                    str20 = " pkg=";
                    str6 = "Type kar diya: \"";
                    str8 = str34;
                    str21 = "success";
                    m = obj3;
                    str18 = str33;
                    str24 = str18;
                    str7 = str20;
                    str9 = str22;
                    z = ((Boolean) m).booleanValue();
                    str25 = str21;
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str11 = (String) c1948Ss22.S;
                    String str35 = (String) c1948Ss22.R;
                    str10 = (String) c1948Ss22.Q;
                    LX2.c(obj3);
                    str24 = str35;
                    str4 = "message";
                    str5 = "none";
                    str7 = " pkg=";
                    str6 = "Type kar diya: \"";
                    z = ((Boolean) obj3).booleanValue();
                    str8 = str10;
                    str9 = str11;
                }
                File file2 = W5.a;
                W5.c("TYPE submit how=" + str9 + " sent=" + z + " len=" + str8.length() + str7 + str24);
                if (!z) {
                    return AbstractC8195vw.s(str25, str4, AbstractC1815Rl1.g("Type karke bhej diya: \"", str8, "\" (box khaali ho gaya / screen aage badh gayi)."), true);
                }
                if (TX2.b(str9, str5)) {
                    return AbstractC8195vw.s(str25, str4, AbstractC1815Rl1.g(str6, str8, "\" — par bhejne/search ka koi button ya keyboard ka send nahi mila, isliye kuch dabaya NAHI, BHEJA NAHI. Dobara type MAT karo. Search box tha to results shayad likhte hi aa gaye: screen padh lo. Bhejna tha to read_screen_elements se send ka #id lo aur tap_element karo."), true).put("typed", true).put("sent", false);
                }
                JSONObject s = AbstractC8195vw.s(str25, str4, AbstractC1815Rl1.g("Type kiya aur send dabaya (", str9, "), par box me text ab bhi hai aur screen nahi badli — gaya ya nahi, pakka nahi. Dobara send MAT dabana (do baar ja sakta hai); screen padh ke dekho."), false);
                if (AbstractC2396Xa2.p("unverified")) {
                    return s;
                }
                s.put("_reason", "unverified");
                return s;
            }
        }
        c1948Ss2 = new C1948Ss2(this, cs);
        C1948Ss2 c1948Ss222 = c1948Ss2;
        Object obj32 = c1948Ss222.Z;
        EnumC7579tT enumC7579tT52 = EnumC7579tT.N;
        i = c1948Ss222.b0;
        String str252 = "success";
        if (i != 0) {
        }
        File file22 = W5.a;
        W5.c("TYPE submit how=" + str9 + " sent=" + z + " len=" + str8.length() + str7 + str24);
        if (!z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(HX1 hx1, String str, CS cs) {
        C2156Us2 c2156Us2;
        int i;
        Boolean g;
        boolean booleanValue;
        Object e;
        C2676Zs2 c2676Zs2;
        if (cs instanceof C2156Us2) {
            c2156Us2 = (C2156Us2) cs;
            int i2 = c2156Us2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2156Us2.V = i2 - Integer.MIN_VALUE;
                C2156Us2 c2156Us22 = c2156Us2;
                Object obj = c2156Us22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2156Us22.V;
                if (i != 0) {
                    LX2.c(obj);
                    String c = C8266wD0.c(3, 0L);
                    if (c == null || (g = JX1.g(c, hx1)) == null) {
                        return null;
                    }
                    booleanValue = g.booleanValue();
                    C1888Sd2 c1888Sd2 = C1888Sd2.a;
                    c2156Us22.Q = this;
                    c2156Us22.R = hx1;
                    c2156Us22.S = booleanValue;
                    c2156Us22.V = 1;
                    e = c1888Sd2.e(this.a, hx1, booleanValue, str, c2156Us22);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2676Zs2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z = c2156Us22.S;
                    HX1 hx12 = c2156Us22.R;
                    c2676Zs2 = c2156Us22.Q;
                    LX2.c(obj);
                    booleanValue = z;
                    hx1 = hx12;
                    e = obj;
                }
                c2676Zs2.getClass();
                return n(hx1, booleanValue, (AbstractC2871ae2) e);
            }
        }
        c2156Us2 = new C2156Us2(this, cs);
        C2156Us2 c2156Us222 = c2156Us2;
        Object obj2 = c2156Us222.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2156Us222.V;
        if (i != 0) {
        }
        c2676Zs2.getClass();
        return n(hx1, booleanValue, (AbstractC2871ae2) e);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(CS cs) {
        C2260Vs2 c2260Vs2;
        int i;
        AP1 ap1;
        if (cs instanceof C2260Vs2) {
            c2260Vs2 = (C2260Vs2) cs;
            int i2 = c2260Vs2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2260Vs2.S = i2 - Integer.MIN_VALUE;
                Object obj = c2260Vs2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2260Vs2.S;
                if (i != 0) {
                    LX2.c(obj);
                    CP1 cp1 = CP1.a;
                    c2260Vs2.S = 1;
                    obj = cp1.a(this.a, c2260Vs2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                ap1 = (AP1) obj;
                if (!(ap1 instanceof C9065zP1)) {
                    return AbstractC8195vw.s("success", "message", "Screenshot le liya 📷 — gallery me save ho gaya. Kisi ko bhejna ho to bata do.", true);
                }
                if (!(ap1 instanceof C8815yP1)) {
                    throw new RuntimeException();
                }
                int C = AbstractC8195vw.C(((C8815yP1) ap1).a);
                if (C == 0) {
                    return AbstractC8195vw.s("success", "message", C3707e.f(), false);
                }
                if (C == 1) {
                    return AbstractC8195vw.s("success", "message", "Is phone pe screenshot support nahi (Android version purana hai).", false);
                }
                if (C != 2) {
                    if (C == 3) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Screenshot save NAHI hua — gallery/photos permission OFF hai. Settings > Permissions me 'Gallery & files' allow kar do, phir dobara bolo.", false);
                        if (AbstractC2396Xa2.p("needs_permission")) {
                            return s;
                        }
                        s.put("_reason", "needs_permission");
                        return s;
                    }
                    if (C != 4) {
                        throw new RuntimeException();
                    }
                }
                return AbstractC8195vw.s("success", "message", "Screenshot lene ki koshish ki par gallery me file nahi mili — dobara try karo.", false);
            }
        }
        c2260Vs2 = new C2260Vs2(this, cs);
        Object obj2 = c2260Vs2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2260Vs2.S;
        if (i != 0) {
        }
        ap1 = (AP1) obj2;
        if (!(ap1 instanceof C9065zP1)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x01e0, code lost:
    
        if (r0 != 4) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(MayaAccessibilityService mayaAccessibilityService, C2037Tp c2037Tp, String str, boolean z, long j, CS cs) {
        C2364Ws2 c2364Ws2;
        int i;
        String str2;
        long j2;
        boolean z2;
        C3841eW2 c3841eW2;
        Object obj;
        String str3;
        MayaAccessibilityService mayaAccessibilityService2;
        C2037Tp c2037Tp2;
        EnumC6875qe0 enumC6875qe0;
        String name;
        int ordinal;
        C2037Tp c2037Tp3;
        MayaAccessibilityService mayaAccessibilityService3;
        C2364Ws2 c2364Ws22;
        C1933Sp c1933Sp;
        Integer valueOf;
        String str4;
        String str5;
        Boolean bool;
        if (cs instanceof C2364Ws2) {
            c2364Ws2 = (C2364Ws2) cs;
            int i2 = c2364Ws2.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2364Ws2.Z = i2 - Integer.MIN_VALUE;
                Object obj2 = c2364Ws2.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2364Ws2.Z;
                if (i != 0) {
                    LX2.c(obj2);
                    C3841eW2 c3841eW22 = C3841eW2.P;
                    str2 = c2037Tp.f;
                    if (str2 == null) {
                        MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                        str2 = MayaAccessibilityService.V;
                        if (str2 == null) {
                            str2 = "";
                        }
                    }
                    InterfaceC2245Vp s = C3841eW2.s(c2037Tp);
                    if (!s.equals(C7562tO2.P)) {
                        C2141Up c2141Up = s instanceof C2141Up ? (C2141Up) s : null;
                        String lowerCase = (c2141Up == null || (enumC6875qe0 = c2141Up.N) == null || (name = enumC6875qe0.name()) == null) ? "password" : name.toLowerCase(Locale.ROOT);
                        File file = W5.a;
                        W5.c("TYPE blind refused field=" + lowerCase + " pkg=" + str2);
                        JSONObject s2 = AbstractC8195vw.s("success", "message", C3841eW2.G(s), false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s2.put("_reason", "blocked_by_policy");
                        }
                        return s2;
                    }
                    C4696hw0 s3 = mayaAccessibilityService.s();
                    c2364Ws2.Q = mayaAccessibilityService;
                    c2364Ws2.R = c2037Tp;
                    c2364Ws2.S = str;
                    c2364Ws2.T = c3841eW22;
                    c2364Ws2.U = str2;
                    c2364Ws2.V = z;
                    j2 = j;
                    c2364Ws2.W = j2;
                    c2364Ws2.Z = 1;
                    Object i3 = s3.i(str, c2364Ws2);
                    if (i3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    z2 = z;
                    c3841eW2 = c3841eW22;
                    obj = i3;
                    str3 = str;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    c2037Tp2 = c2037Tp;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = (String) c2364Ws2.R;
                        str4 = (String) c2364Ws2.Q;
                        LX2.c(obj2);
                        bool = (Boolean) obj2;
                        File file2 = W5.a;
                        W5.c("TYPE blind submit=ime sent=" + bool + " pkg=" + str5);
                        if (!TX2.b(bool, Boolean.TRUE)) {
                            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Type karke bhej diya: \"", str4, "\" (keyboard ka send/search dabaya, field khaali ho gaya)."), true);
                        }
                        JSONObject s4 = AbstractC8195vw.s("success", "message", "Type kiya aur keyboard ka send/search dabaya, par pakka nahi ki gaya (field ab bhi bhara hai ya padha nahi ja saka). Dobara send MAT dabana (do baar ja sakta hai); screen dekh ke confirm karo.", false);
                        if (!AbstractC2396Xa2.p("unverified")) {
                            s4.put("_reason", "unverified");
                        }
                        return s4.put("typed", true);
                    }
                    long j3 = c2364Ws2.W;
                    z2 = c2364Ws2.V;
                    String str6 = c2364Ws2.U;
                    C3841eW2 c3841eW23 = c2364Ws2.T;
                    str3 = c2364Ws2.S;
                    c2037Tp2 = (C2037Tp) c2364Ws2.R;
                    mayaAccessibilityService2 = (MayaAccessibilityService) c2364Ws2.Q;
                    LX2.c(obj2);
                    obj = obj2;
                    c3841eW2 = c3841eW23;
                    str2 = str6;
                    j2 = j3;
                }
                EnumC2349Wp enumC2349Wp = (EnumC2349Wp) obj;
                c3841eW2.getClass();
                ordinal = enumC2349Wp.ordinal();
                if (ordinal == 0) {
                    c2364Ws22 = c2364Ws2;
                    if (ordinal == 1) {
                        c2037Tp3 = c2037Tp2;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        c1933Sp = new C1933Sp(AbstractC1815Rl1.g("Type kar diya: \"", str3, "\" - par field me pehle se likha kuch text bhi abhi hai (poora replace nahi hua). Dobara type MAT karo. Bhejne se pehle screen dekh lo; purana hatana ho to press_keys('clear') karke ek baar type_text."), true, false);
                    } else if (ordinal == 2) {
                        c2037Tp3 = c2037Tp2;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        c1933Sp = new C1933Sp("Keyboard wale field me likhne ki koshish ki, par field me ye text nahi dikha. Screen dekho: text nahi hai to field pe tap_coordinates karke ek baar aur type_text; hai to aage badho. Bhejna MAT abhi.", false, true);
                    } else {
                        if (ordinal != 3) {
                            throw new RuntimeException();
                        }
                        c2037Tp3 = c2037Tp2;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        c1933Sp = new C1933Sp("Keyboard wale field me likh diya, par ye app field ka text wapas padhne nahi deta - pakka nahi ki poora gaya. Dobara type MAT karo (do baar likh jayega). Screen dekh ke confirm karo, phir aage badho; user ko 'ho gaya' tabhi bolo.", false, true);
                    }
                } else {
                    c2037Tp3 = c2037Tp2;
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    c2364Ws22 = c2364Ws2;
                    c1933Sp = new C1933Sp(AbstractC1815Rl1.g("Type kar diya: \"", str3, "\" ✍️ (ye screen field chhupati hai, isliye keyboard wale field me seedha likha, aur field padh ke check kiya)."), true, false);
                }
                File file3 = W5.a;
                String lowerCase2 = enumC2349Wp.name().toLowerCase(Locale.ROOT);
                int length = str3.length();
                long currentTimeMillis = System.currentTimeMillis() - j2;
                String str7 = str3;
                StringBuilder q = AbstractC5894mj.q("TYPE blind read=", length, lowerCase2, " len=", " submit=");
                q.append(z2);
                q.append(" wait_ms=");
                q.append(currentTimeMillis);
                AbstractC8195vw.z(q, " pkg=", str2);
                if (c1933Sp.a) {
                    JSONObject s5 = AbstractC8195vw.s("success", "message", c1933Sp.b, false);
                    if (!AbstractC2396Xa2.p("unverified")) {
                        s5.put("_reason", "unverified");
                    }
                    return s5.put("typed", true).put("verified", false);
                }
                if (!z2) {
                    return AbstractC8195vw.s("success", "message", c1933Sp.b, true);
                }
                int i4 = c2037Tp3.b;
                if ((1073741824 & i4) == 0) {
                    int i5 = i4 & 255;
                    valueOf = Integer.valueOf(i5);
                    if (i5 != 2) {
                        if (i5 != 3) {
                        }
                    }
                    if (valueOf != null || C7124re0.n.contains(str2)) {
                        W5.c("TYPE blind submit=none pkg=" + str2);
                        return AbstractC8195vw.s("success", "message", "Type kar diya: \"" + str7 + "\" - par is field ke keyboard pe Send/Search/Go key nahi hai, isliye kuch dabaya NAHI, BHEJA NAHI. Dobara type MAT karo. Bhejna ho to screen dekh ke uska button tap_coordinates se dabao.", true).put("typed", true).put("sent", false);
                    }
                    C4696hw0 s6 = mayaAccessibilityService3.s();
                    C2364Ws2 c2364Ws23 = c2364Ws22;
                    c2364Ws23.Q = str7;
                    c2364Ws23.R = str2;
                    c2364Ws23.S = null;
                    c2364Ws23.T = null;
                    c2364Ws23.U = null;
                    c2364Ws23.Z = 2;
                    Object e = s6.e(valueOf, c2364Ws23);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = str7;
                    String str8 = str2;
                    obj2 = e;
                    str5 = str8;
                    bool = (Boolean) obj2;
                    File file22 = W5.a;
                    W5.c("TYPE blind submit=ime sent=" + bool + " pkg=" + str5);
                    if (!TX2.b(bool, Boolean.TRUE)) {
                    }
                }
                valueOf = null;
                if (valueOf != null) {
                }
                W5.c("TYPE blind submit=none pkg=" + str2);
                return AbstractC8195vw.s("success", "message", "Type kar diya: \"" + str7 + "\" - par is field ke keyboard pe Send/Search/Go key nahi hai, isliye kuch dabaya NAHI, BHEJA NAHI. Dobara type MAT karo. Bhejna ho to screen dekh ke uska button tap_coordinates se dabao.", true).put("typed", true).put("sent", false);
            }
        }
        c2364Ws2 = new C2364Ws2(this, cs);
        Object obj22 = c2364Ws2.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2364Ws2.Z;
        if (i != 0) {
        }
        EnumC2349Wp enumC2349Wp2 = (EnumC2349Wp) obj;
        c3841eW2.getClass();
        ordinal = enumC2349Wp2.ordinal();
        if (ordinal == 0) {
        }
        File file32 = W5.a;
        String lowerCase22 = enumC2349Wp2.name().toLowerCase(Locale.ROOT);
        int length2 = str3.length();
        long currentTimeMillis2 = System.currentTimeMillis() - j2;
        String str72 = str3;
        StringBuilder q2 = AbstractC5894mj.q("TYPE blind read=", length2, lowerCase22, " len=", " submit=");
        q2.append(z2);
        q2.append(" wait_ms=");
        q2.append(currentTimeMillis2);
        AbstractC8195vw.z(q2, " pkg=", str2);
        if (c1933Sp.a) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0777 A[Catch: all -> 0x077e, TRY_LEAVE, TryCatch #4 {all -> 0x077e, blocks: (B:16:0x0766, B:18:0x0777), top: B:15:0x0766 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x080c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, UG1, java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(String str, boolean z, boolean z2, CS cs) {
        C2468Xs2 c2468Xs2;
        String str2;
        boolean z3;
        boolean z4;
        Object a;
        C2676Zs2 c2676Zs2;
        MayaAccessibilityService mayaAccessibilityService;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i;
        String str8;
        MayaAccessibilityService mayaAccessibilityService2;
        C2676Zs2 c2676Zs22;
        boolean z5;
        boolean z6;
        String str9;
        UG1 ug1;
        UG1 ug12;
        long j;
        String str10;
        String str11;
        boolean z7;
        EnumC7579tT enumC7579tT;
        C2676Zs2 c2676Zs23;
        MayaAccessibilityService mayaAccessibilityService3;
        long j2;
        long j3;
        EnumC7579tT enumC7579tT2;
        String str12;
        boolean z8;
        MayaAccessibilityService mayaAccessibilityService4;
        boolean z9;
        C2676Zs2 c2676Zs24;
        String str13;
        UG1 ug13;
        C4831iT0 c4831iT0;
        String str14;
        String str15;
        Object obj;
        String str16;
        long j4;
        Object rk1;
        Object rk12;
        boolean z10;
        String str17;
        EnumC7579tT enumC7579tT3;
        String str18;
        UG1 ug14;
        String str19;
        String str20;
        long j5;
        boolean z11;
        boolean z12;
        C2676Zs2 c2676Zs25;
        CharSequence text;
        Object rk13;
        boolean booleanValue;
        String str21;
        int i2;
        String j6;
        String str22;
        String g;
        List<AccessibilityWindowInfo> windows;
        boolean z13;
        String str23;
        EnumC3670dq2 enumC3670dq2;
        String str24;
        Iterator it;
        EnumC3670dq2 enumC3670dq22;
        boolean booleanValue2;
        EnumC3670dq2 enumC3670dq23;
        boolean z14;
        String str25;
        UG1 ug15;
        boolean z15;
        boolean z16;
        C2676Zs2 c2676Zs26;
        boolean z17;
        C2676Zs2 c2676Zs27;
        MayaAccessibilityService mayaAccessibilityService5;
        EnumC7579tT enumC7579tT4;
        Object rk14;
        CharSequence text2;
        int i3;
        if (cs instanceof C2468Xs2) {
            c2468Xs2 = (C2468Xs2) cs;
            int i4 = c2468Xs2.d0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2468Xs2.d0 = i4 - Integer.MIN_VALUE;
                Object obj2 = c2468Xs2.b0;
                EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
                switch (c2468Xs2.d0) {
                    case 0:
                        LX2.c(obj2);
                        C3707e c3707e = C3707e.a;
                        c2468Xs2.Q = this;
                        str2 = str;
                        c2468Xs2.R = str2;
                        z3 = z;
                        c2468Xs2.X = z3;
                        z4 = z2;
                        c2468Xs2.Y = z4;
                        c2468Xs2.d0 = 1;
                        a = C3707e.a.a(2500L, c2468Xs2);
                        if (a == enumC7579tT5) {
                            return enumC7579tT5;
                        }
                        c2676Zs2 = this;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                            JSONObject s = AbstractC8195vw.s("success", "message", C3707e.f(), false);
                            if (!AbstractC2396Xa2.p("needs_permission")) {
                                s.put("_reason", "needs_permission");
                            }
                            return s;
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        ?? obj3 = new Object();
                        C1477Of c1477Of = new C1477Of(mayaAccessibilityService, 11);
                        c2468Xs2.Q = c2676Zs2;
                        c2468Xs2.R = str2;
                        c2468Xs2.S = mayaAccessibilityService;
                        c2468Xs2.T = "none";
                        c2468Xs2.U = obj3;
                        c2468Xs2.V = obj3;
                        c2468Xs2.X = z3;
                        c2468Xs2.Y = z4;
                        c2468Xs2.a0 = currentTimeMillis;
                        c2468Xs2.d0 = 2;
                        boolean z18 = z3;
                        str3 = "_reason";
                        str4 = "message";
                        str5 = " pkg=";
                        str6 = "no_unique_control";
                        str7 = " search=";
                        boolean z19 = z4;
                        i = 0;
                        Object a0 = mayaAccessibilityService.a0(2500L, 200L, c1477Of, c2468Xs2);
                        if (a0 == enumC7579tT5) {
                            return enumC7579tT5;
                        }
                        str8 = str2;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        c2676Zs22 = c2676Zs2;
                        obj2 = a0;
                        z5 = z19;
                        z6 = z18;
                        str9 = "none";
                        ug1 = obj3;
                        ug12 = ug1;
                        j = currentTimeMillis;
                        ug12.N = obj2;
                        if (ug1.N != null) {
                            InterfaceC3192bw0 h = mayaAccessibilityService2.s().h();
                            C2686Zv0 c2686Zv0 = h instanceof C2686Zv0 ? (C2686Zv0) h : null;
                            if (c2686Zv0 != null) {
                                C2037Tp c2037Tp = c2686Zv0.a;
                                c2468Xs2.Q = null;
                                c2468Xs2.R = null;
                                c2468Xs2.S = null;
                                c2468Xs2.T = null;
                                c2468Xs2.U = null;
                                c2468Xs2.V = null;
                                c2468Xs2.d0 = 3;
                                obj2 = c2676Zs22.q(mayaAccessibilityService2, c2037Tp, str8, z5, j, c2468Xs2);
                                return obj2 == enumC7579tT5 ? enumC7579tT5 : obj2;
                            }
                            j3 = j;
                            enumC7579tT2 = enumC7579tT5;
                            ArrayList b = mayaAccessibilityService2.b();
                            ArrayList arrayList = new ArrayList(UK.t(b, 10));
                            Iterator it2 = b.iterator();
                            int i5 = i;
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    TK.s();
                                    throw null;
                                }
                                C4831iT0 c4831iT02 = (C4831iT0) next;
                                arrayList.add(new C4831iT0(c4831iT02.a, C2177Uy.a(c4831iT02.b, i5)));
                                i5 = i6;
                            }
                            List list = AbstractC5574lR1.a;
                            ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                arrayList2.add(((C4831iT0) it3.next()).b);
                            }
                            Set set = AbstractC4767iD0.a;
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                Object next2 = it4.next();
                                C2177Uy c2177Uy = (C2177Uy) next2;
                                List list2 = AbstractC5574lR1.a;
                                Iterator it5 = it4;
                                if (c2177Uy.g || c2177Uy.i || !c2177Uy.h || c2177Uy.e.i()) {
                                    str14 = str3;
                                    str15 = str4;
                                } else {
                                    String str26 = c2177Uy.d;
                                    str14 = str3;
                                    if (str26 != null) {
                                        String lowerCase = str26.toLowerCase(Locale.ROOT);
                                        str15 = str4;
                                        if (AbstractC1564Pa2.x(lowerCase, "search", false)) {
                                            List list3 = AbstractC5574lR1.c;
                                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                Iterator it6 = list3.iterator();
                                                while (it6.hasNext()) {
                                                    Iterator it7 = it6;
                                                    if (!AbstractC1564Pa2.x(lowerCase, (String) it6.next(), false)) {
                                                        it6 = it7;
                                                    }
                                                }
                                            }
                                            arrayList3.add(next2);
                                        }
                                    } else {
                                        str15 = str4;
                                    }
                                    if (!AbstractC5574lR1.a(c2177Uy.b) && !AbstractC5574lR1.a(c2177Uy.c)) {
                                    }
                                    arrayList3.add(next2);
                                }
                                it4 = it5;
                                str3 = str14;
                                str4 = str15;
                            }
                            str10 = str3;
                            str11 = str4;
                            C2177Uy b2 = AbstractC4767iD0.b(arrayList3);
                            AccessibilityNodeInfo accessibilityNodeInfo = (b2 == null || (c4831iT0 = (C4831iT0) SK.N(b2.a, arrayList)) == null) ? null : c4831iT0.a;
                            String str27 = b2 == null ? str6 : accessibilityNodeInfo == null ? "control_gone" : mayaAccessibilityService2.h(accessibilityNodeInfo) ? "tapped" : "tap_refused";
                            if (str27.equals("tapped")) {
                                C1477Of c1477Of2 = new C1477Of(mayaAccessibilityService2, 10);
                                c2468Xs2.Q = c2676Zs22;
                                c2468Xs2.R = str8;
                                c2468Xs2.S = mayaAccessibilityService2;
                                c2468Xs2.T = str27;
                                c2468Xs2.U = ug1;
                                c2468Xs2.V = ug1;
                                c2468Xs2.X = z6;
                                c2468Xs2.Y = z5;
                                c2468Xs2.a0 = j3;
                                c2468Xs2.d0 = 4;
                                boolean z20 = z6;
                                str12 = str8;
                                z8 = z5;
                                mayaAccessibilityService4 = mayaAccessibilityService2;
                                C2676Zs2 c2676Zs28 = c2676Zs22;
                                Object a02 = mayaAccessibilityService2.a0(2000L, 200L, c1477Of2, c2468Xs2);
                                if (a02 == enumC7579tT2) {
                                    return enumC7579tT2;
                                }
                                z9 = z20;
                                c2676Zs24 = c2676Zs28;
                                str13 = str27;
                                obj2 = a02;
                                ug13 = ug1;
                                ug13.N = obj2;
                                c2676Zs23 = c2676Zs24;
                                str8 = str12;
                                enumC7579tT = enumC7579tT2;
                                z7 = z9;
                                mayaAccessibilityService3 = mayaAccessibilityService4;
                                z5 = z8;
                                j2 = j3;
                                str9 = str13;
                            } else {
                                z7 = z6;
                                MayaAccessibilityService mayaAccessibilityService6 = mayaAccessibilityService2;
                                c2676Zs23 = c2676Zs22;
                                enumC7579tT = enumC7579tT2;
                                mayaAccessibilityService3 = mayaAccessibilityService6;
                                j2 = j3;
                                str9 = str27;
                            }
                        } else {
                            str10 = str3;
                            str11 = str4;
                            z7 = z6;
                            MayaAccessibilityService mayaAccessibilityService7 = mayaAccessibilityService2;
                            enumC7579tT = enumC7579tT5;
                            c2676Zs23 = c2676Zs22;
                            mayaAccessibilityService3 = mayaAccessibilityService7;
                            j2 = j;
                        }
                        if (ug1.N == null) {
                            ug1.N = mayaAccessibilityService3.r();
                        }
                        MayaAccessibilityService mayaAccessibilityService8 = MayaAccessibilityService.U;
                        String str28 = MayaAccessibilityService.V;
                        String str29 = str28 == null ? "" : str28;
                        obj = ug1.N;
                        if (obj == null) {
                            InterfaceC3192bw0 h2 = mayaAccessibilityService3.s().h();
                            if (h2 instanceof C2686Zv0) {
                                C2037Tp c2037Tp2 = ((C2686Zv0) h2).a;
                                c2468Xs2.Q = null;
                                c2468Xs2.R = null;
                                c2468Xs2.S = null;
                                c2468Xs2.T = null;
                                c2468Xs2.U = null;
                                c2468Xs2.V = null;
                                c2468Xs2.d0 = 5;
                                EnumC7579tT enumC7579tT6 = enumC7579tT;
                                obj2 = c2676Zs23.q(mayaAccessibilityService3, c2037Tp2, str8, z5, j2, c2468Xs2);
                                return obj2 == enumC7579tT6 ? enumC7579tT6 : obj2;
                            }
                            int i7 = ((C2941aw0) h2).a;
                            try {
                                windows = mayaAccessibilityService3.getWindows();
                            } catch (Throwable th) {
                                rk13 = new RK1(th);
                            }
                            if (!windows.isEmpty()) {
                                Iterator<T> it8 = windows.iterator();
                                while (it8.hasNext()) {
                                    if (((AccessibilityWindowInfo) it8.next()).getType() == 2) {
                                        z13 = true;
                                        rk13 = Boolean.valueOf(z13);
                                        Object obj4 = Boolean.FALSE;
                                        if (rk13 instanceof RK1) {
                                            rk13 = obj4;
                                        }
                                        booleanValue = ((Boolean) rk13).booleanValue();
                                        File file = W5.a;
                                        long currentTimeMillis2 = System.currentTimeMillis() - j2;
                                        if (i7 != 1) {
                                            str21 = "OLD_ANDROID";
                                        } else if (i7 == 2) {
                                            str21 = "NOT_GRANTED";
                                        } else {
                                            if (i7 != 3) {
                                                throw null;
                                            }
                                            str21 = "NO_KEYBOARD";
                                        }
                                        String lowerCase2 = str21.toLowerCase(Locale.ROOT);
                                        StringBuilder m = AbstractC8195vw.m("TYPE no_field wait_ms=", currentTimeMillis2, str7, str9);
                                        m.append(" ime=");
                                        m.append(lowerCase2);
                                        m.append(" kb=");
                                        m.append(booleanValue);
                                        m.append(str5);
                                        m.append(str29);
                                        W5.c(m.toString());
                                        String g2 = AbstractC1815Rl1.g("Screen pe koi text field nahi mila (2.5 s ruki", !TX2.b(str9, str6) ? ", aur ek akela search button bhi nahi tha" : "", ") - kuch type NAHI hua. ");
                                        if (booleanValue) {
                                            i2 = 3;
                                            j6 = AbstractC3830eU.j(g2, "Pehle jahan likhna hai us field ya search pe tap karo (read_screen_elements -> tap_element), phir type_text.", i7 == 3 ? " Ye app apne fields chhupata ho (read_screen_elements kuch nahi deta) to: screen dekh ke likhne wale field pe tap_coordinates karo, keyboard khulne do, phir type_text - keyboard wale field me main seedha likh deti hoon." : "");
                                        } else {
                                            int C = AbstractC8195vw.C(i7);
                                            if (C == 0 || C == 1) {
                                                g = AbstractC1815Rl1.g("Keyboard khula hai, par ye screen apna text field chhupa rahi hai (accessibility ko field dikhta hi nahi), aur is phone pe ", i7 == 1 ? "Android 12 ya purana hai, jo " : "Android ", "keyboard wale field me seedha likhne nahi deta - keyboard khula ho to bhi main yahan type nahi kar sakti. Field pe baar baar tap karna aur type_text dohrana bekaar hai. User ko sach batao, aur rasta do: write_clipboard se text copy kar do, wo field pe long-press karke Paste kar le.");
                                            } else {
                                                if (C != 2) {
                                                    throw new RuntimeException();
                                                }
                                                g = "Keyboard khula dikh raha hai par us field tak meri pahunch abhi nahi bani. Keyboard band karo (press_keys('esc')), field pe ek baar phir tap_coordinates karo taaki keyboard naye sire se khule, phir ek baar type_text. Tab bhi na ho to user ko sach batao.";
                                            }
                                            j6 = AbstractC5894mj.j(g2, g);
                                            i2 = 3;
                                        }
                                        str22 = (booleanValue || i7 == i2) ? "not_found" : "blocked_by_os";
                                        JSONObject s2 = AbstractC8195vw.s("success", str11, j6, false);
                                        if (!AbstractC2396Xa2.p(str22)) {
                                            s2.put(str10, str22);
                                        }
                                        return s2;
                                    }
                                }
                            }
                            z13 = false;
                            rk13 = Boolean.valueOf(z13);
                            Object obj42 = Boolean.FALSE;
                            if (rk13 instanceof RK1) {
                            }
                            booleanValue = ((Boolean) rk13).booleanValue();
                            File file2 = W5.a;
                            long currentTimeMillis22 = System.currentTimeMillis() - j2;
                            if (i7 != 1) {
                            }
                            String lowerCase22 = str21.toLowerCase(Locale.ROOT);
                            StringBuilder m2 = AbstractC8195vw.m("TYPE no_field wait_ms=", currentTimeMillis22, str7, str9);
                            m2.append(" ime=");
                            m2.append(lowerCase22);
                            m2.append(" kb=");
                            m2.append(booleanValue);
                            m2.append(str5);
                            m2.append(str29);
                            W5.c(m2.toString());
                            String g22 = AbstractC1815Rl1.g("Screen pe koi text field nahi mila (2.5 s ruki", !TX2.b(str9, str6) ? ", aur ek akela search button bhi nahi tha" : "", ") - kuch type NAHI hua. ");
                            if (booleanValue) {
                            }
                            if (booleanValue) {
                            }
                            JSONObject s22 = AbstractC8195vw.s("success", str11, j6, false);
                            if (!AbstractC2396Xa2.p(str22)) {
                            }
                            return s22;
                        }
                        EnumC7579tT enumC7579tT7 = enumC7579tT;
                        String str30 = str10;
                        String str31 = str11;
                        str16 = str5;
                        List list4 = C7124re0.a;
                        try {
                            CharSequence hintText = ((AccessibilityNodeInfo) obj).getHintText();
                            j4 = j2;
                            rk1 = hintText != null ? hintText.toString() : null;
                        } catch (Throwable th2) {
                            j4 = j2;
                            rk1 = new RK1(th2);
                        }
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        String str32 = (String) rk1;
                        try {
                            AccessibilityNodeInfo labeledBy = ((AccessibilityNodeInfo) ug1.N).getLabeledBy();
                            rk12 = (labeledBy == null || (text = labeledBy.getText()) == null) ? null : text.toString();
                        } catch (Throwable th3) {
                            rk12 = new RK1(th3);
                        }
                        if (rk12 instanceof RK1) {
                            rk12 = null;
                        }
                        String str33 = (String) rk12;
                        String viewIdResourceName = ((AccessibilityNodeInfo) ug1.N).getViewIdResourceName();
                        boolean z21 = z5;
                        String j0 = viewIdResourceName != null ? AbstractC1564Pa2.j0(viewIdResourceName, '/', viewIdResourceName) : null;
                        CharSequence contentDescription = ((AccessibilityNodeInfo) ug1.N).getContentDescription();
                        EnumC6875qe0 c = C7124re0.c(str32, str33, j0, contentDescription != null ? contentDescription.toString() : null);
                        if (c != null) {
                            File file3 = W5.a;
                            IB0.l("TYPE refused field=", c.name().toLowerCase(Locale.ROOT), str16, str29);
                            JSONObject s3 = AbstractC8195vw.s("success", str31, AbstractC1815Rl1.g("Ye ", c.N, " wala field hai — ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho); baaki form main bhar sakti hoon."), false);
                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                s3.put(str30, "blocked_by_policy");
                            }
                            return s3;
                        }
                        boolean isPassword = ((AccessibilityNodeInfo) ug1.N).isPassword();
                        IW1 d = IW1.g.d(c2676Zs23.a);
                        c2468Xs2.Q = c2676Zs23;
                        c2468Xs2.R = str8;
                        c2468Xs2.S = mayaAccessibilityService3;
                        c2468Xs2.T = str9;
                        c2468Xs2.U = ug1;
                        c2468Xs2.V = str29;
                        c2468Xs2.X = z7;
                        z10 = z21;
                        c2468Xs2.Y = z10;
                        String str34 = str29;
                        str17 = str9;
                        long j7 = j4;
                        c2468Xs2.a0 = j7;
                        c2468Xs2.Z = isPassword;
                        c2468Xs2.d0 = 6;
                        obj2 = AbstractC7070rQ2.i(d.f, c2468Xs2);
                        enumC7579tT3 = enumC7579tT7;
                        if (obj2 == enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        str18 = str31;
                        ug14 = ug1;
                        str19 = str30;
                        str20 = str34;
                        j5 = j7;
                        z11 = isPassword;
                        C2676Zs2 c2676Zs29 = c2676Zs23;
                        z12 = z7;
                        c2676Zs25 = c2676Zs29;
                        V41 v41 = (V41) obj2;
                        c2676Zs25.getClass();
                        str23 = "success";
                        enumC3670dq2 = EnumC3670dq2.O;
                        if (z12) {
                            boolean z22 = v41.e0;
                            EnumC3670dq2 enumC3670dq24 = EnumC3670dq2.N;
                            if (z22) {
                                str24 = str16;
                                List e0 = AbstractC1564Pa2.e0(v41.f0, new String[]{","});
                                if (!e0.isEmpty()) {
                                    Iterator it9 = e0.iterator();
                                    while (it9.hasNext()) {
                                        String str35 = (String) it9.next();
                                        if (AbstractC1564Pa2.s0(str35).toString().length() > 0) {
                                            it = it9;
                                            if (AbstractC2396Xa2.u(str20, AbstractC1564Pa2.s0(str35).toString(), false)) {
                                                enumC3670dq22 = enumC3670dq2;
                                            }
                                        } else {
                                            it = it9;
                                        }
                                        it9 = it;
                                    }
                                }
                            } else {
                                str24 = str16;
                            }
                            enumC3670dq22 = enumC3670dq24;
                        } else {
                            enumC3670dq22 = enumC3670dq2;
                            str24 = str16;
                        }
                        if (enumC3670dq22 != enumC3670dq2) {
                            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) ug14.N;
                            String lowerCase3 = v41.g0.toLowerCase(Locale.ROOT);
                            EnumC3921eq2 enumC3921eq2 = lowerCase3.equals("slow") ? EnumC3921eq2.N : lowerCase3.equals("fast") ? EnumC3921eq2.P : EnumC3921eq2.O;
                            c2468Xs2.Q = c2676Zs25;
                            c2468Xs2.R = str8;
                            c2468Xs2.S = mayaAccessibilityService3;
                            c2468Xs2.T = str17;
                            c2468Xs2.U = ug14;
                            c2468Xs2.V = str20;
                            c2468Xs2.W = enumC3670dq22;
                            c2468Xs2.X = z10;
                            c2468Xs2.a0 = j5;
                            c2468Xs2.Y = z11;
                            c2468Xs2.d0 = 7;
                            obj2 = mayaAccessibilityService3.Z(accessibilityNodeInfo2, str8, enumC3921eq2, c2468Xs2);
                            if (obj2 == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            booleanValue2 = ((Boolean) obj2).booleanValue();
                            enumC3670dq23 = enumC3670dq22;
                            z14 = z10;
                            str25 = str20;
                            if (booleanValue2) {
                                c2468Xs2.Q = c2676Zs25;
                                c2468Xs2.R = str8;
                                c2468Xs2.S = mayaAccessibilityService3;
                                c2468Xs2.T = str17;
                                c2468Xs2.U = ug14;
                                c2468Xs2.V = str25;
                                c2468Xs2.W = enumC3670dq23;
                                c2468Xs2.X = z14;
                                c2468Xs2.a0 = j5;
                                c2468Xs2.Y = z11;
                                c2468Xs2.d0 = 9;
                                ug15 = ug14;
                                if (AbstractC4040fJ2.d(400L, c2468Xs2) == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                c2676Zs27 = c2676Zs25;
                                mayaAccessibilityService5 = mayaAccessibilityService3;
                                z15 = mayaAccessibilityService5.I((AccessibilityNodeInfo) ug15.N, str8);
                                z16 = z15;
                                mayaAccessibilityService3 = mayaAccessibilityService5;
                                z17 = z14;
                                c2676Zs26 = c2676Zs27;
                                try {
                                    ((AccessibilityNodeInfo) ug15.N).refresh();
                                    text2 = ((AccessibilityNodeInfo) ug15.N).getText();
                                    if (text2 != null) {
                                        i3 = text2.length();
                                        enumC7579tT4 = enumC7579tT3;
                                    } else {
                                        enumC7579tT4 = enumC7579tT3;
                                        i3 = 0;
                                    }
                                    try {
                                        rk14 = new Integer(i3);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        rk14 = new RK1(th);
                                        MayaAccessibilityService mayaAccessibilityService9 = mayaAccessibilityService3;
                                        Object num = new Integer(-1);
                                        if (rk14 instanceof RK1) {
                                        }
                                        int intValue = ((Number) rk14).intValue();
                                        File file4 = W5.a;
                                        int length = str8.length();
                                        if (intValue > 0) {
                                        }
                                        String str36 = str8;
                                        String lowerCase4 = enumC3670dq23.name().toLowerCase(Locale.ROOT);
                                        long currentTimeMillis3 = System.currentTimeMillis() - j5;
                                        C2676Zs2 c2676Zs210 = c2676Zs26;
                                        StringBuilder sb = new StringBuilder("TYPE ok=");
                                        sb.append(z15);
                                        sb.append(" reread=");
                                        sb.append(z16);
                                        sb.append(" len=");
                                        AbstractC8195vw.x(sb, length, " got_len=", intValue, " empty=");
                                        sb.append(r12);
                                        sb.append(" pwd=");
                                        sb.append(z11);
                                        sb.append(" mode=");
                                        AbstractC3637di0.o(sb, lowerCase4, str7, str17, " wait_ms=");
                                        sb.append(currentTimeMillis3);
                                        sb.append(str24);
                                        sb.append(str25);
                                        W5.c(sb.toString());
                                        if (z15) {
                                        }
                                        if (!z15) {
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    enumC7579tT4 = enumC7579tT3;
                                }
                                MayaAccessibilityService mayaAccessibilityService92 = mayaAccessibilityService3;
                                Object num2 = new Integer(-1);
                                if (rk14 instanceof RK1) {
                                    rk14 = num2;
                                }
                                int intValue2 = ((Number) rk14).intValue();
                                File file42 = W5.a;
                                int length2 = str8.length();
                                boolean z23 = intValue2 > 0;
                                String str362 = str8;
                                String lowerCase42 = enumC3670dq23.name().toLowerCase(Locale.ROOT);
                                long currentTimeMillis32 = System.currentTimeMillis() - j5;
                                C2676Zs2 c2676Zs2102 = c2676Zs26;
                                StringBuilder sb2 = new StringBuilder("TYPE ok=");
                                sb2.append(z15);
                                sb2.append(" reread=");
                                sb2.append(z16);
                                sb2.append(" len=");
                                AbstractC8195vw.x(sb2, length2, " got_len=", intValue2, " empty=");
                                sb2.append(z23);
                                sb2.append(" pwd=");
                                sb2.append(z11);
                                sb2.append(" mode=");
                                AbstractC3637di0.o(sb2, lowerCase42, str7, str17, " wait_ms=");
                                sb2.append(currentTimeMillis32);
                                sb2.append(str24);
                                sb2.append(str25);
                                W5.c(sb2.toString());
                                if (z15 || !z17) {
                                    if (!z15) {
                                        return AbstractC8195vw.s(str23, str18, AbstractC1815Rl1.g("Type kar diya: \"", str362, "\" ✍️"), true);
                                    }
                                    String str37 = str23;
                                    String str38 = str18;
                                    if (z11 && intValue2 <= 0) {
                                        return AbstractC8195vw.s(str37, str38, "Password field me type kiya, par Android password field padhne nahi deta, isliye confirm nahi kar sakti ki poora gaya. Aage badhne se pehle user se screen pe check karwa lo.", true);
                                    }
                                    JSONObject s4 = AbstractC8195vw.s(str37, str38, "Type to kiya par field me poora match nahi hua — ho sakta hai kuch chars miss hue. Bhejna MAT; pehle screen padh ke dekho field me kya likha hai, ya user se check karwa lo.", false);
                                    if (!AbstractC2396Xa2.p("unverified")) {
                                        s4.put(str19, "unverified");
                                    }
                                    return s4;
                                }
                                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) ug15.N;
                                c2468Xs2.Q = null;
                                c2468Xs2.R = null;
                                c2468Xs2.S = null;
                                c2468Xs2.T = null;
                                c2468Xs2.U = null;
                                c2468Xs2.V = null;
                                c2468Xs2.W = null;
                                c2468Xs2.d0 = 10;
                                EnumC7579tT enumC7579tT8 = enumC7579tT4;
                                obj2 = c2676Zs2102.l(mayaAccessibilityService92, accessibilityNodeInfo3, str362, str25, c2468Xs2);
                                return obj2 == enumC7579tT8 ? enumC7579tT8 : obj2;
                            }
                            ug15 = ug14;
                            z15 = booleanValue2;
                            z16 = false;
                            c2676Zs26 = c2676Zs25;
                            z17 = z14;
                            ((AccessibilityNodeInfo) ug15.N).refresh();
                            text2 = ((AccessibilityNodeInfo) ug15.N).getText();
                            if (text2 != null) {
                            }
                            rk14 = new Integer(i3);
                            MayaAccessibilityService mayaAccessibilityService922 = mayaAccessibilityService3;
                            Object num22 = new Integer(-1);
                            if (rk14 instanceof RK1) {
                            }
                            int intValue22 = ((Number) rk14).intValue();
                            File file422 = W5.a;
                            int length22 = str8.length();
                            if (intValue22 > 0) {
                            }
                            String str3622 = str8;
                            String lowerCase422 = enumC3670dq23.name().toLowerCase(Locale.ROOT);
                            long currentTimeMillis322 = System.currentTimeMillis() - j5;
                            C2676Zs2 c2676Zs21022 = c2676Zs26;
                            StringBuilder sb22 = new StringBuilder("TYPE ok=");
                            sb22.append(z15);
                            sb22.append(" reread=");
                            sb22.append(z16);
                            sb22.append(" len=");
                            AbstractC8195vw.x(sb22, length22, " got_len=", intValue22, " empty=");
                            sb22.append(z23);
                            sb22.append(" pwd=");
                            sb22.append(z11);
                            sb22.append(" mode=");
                            AbstractC3637di0.o(sb22, lowerCase422, str7, str17, " wait_ms=");
                            sb22.append(currentTimeMillis322);
                            sb22.append(str24);
                            sb22.append(str25);
                            W5.c(sb22.toString());
                            if (z15) {
                            }
                            if (!z15) {
                            }
                        } else {
                            AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) ug14.N;
                            c2468Xs2.Q = c2676Zs25;
                            c2468Xs2.R = str8;
                            c2468Xs2.S = mayaAccessibilityService3;
                            c2468Xs2.T = str17;
                            c2468Xs2.U = ug14;
                            c2468Xs2.V = str20;
                            c2468Xs2.W = enumC3670dq22;
                            c2468Xs2.X = z10;
                            c2468Xs2.a0 = j5;
                            c2468Xs2.Y = z11;
                            c2468Xs2.d0 = 8;
                            obj2 = mayaAccessibilityService3.R(accessibilityNodeInfo4, str8, c2468Xs2);
                            if (obj2 == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            booleanValue2 = ((Boolean) obj2).booleanValue();
                            enumC3670dq23 = enumC3670dq22;
                            z14 = z10;
                            str25 = str20;
                            if (booleanValue2) {
                            }
                        }
                        break;
                    case 1:
                        boolean z24 = c2468Xs2.Y;
                        boolean z25 = c2468Xs2.X;
                        String str39 = c2468Xs2.R;
                        c2676Zs2 = c2468Xs2.Q;
                        LX2.c(obj2);
                        a = obj2;
                        str2 = str39;
                        z4 = z24;
                        z3 = z25;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        long j8 = c2468Xs2.a0;
                        boolean z26 = c2468Xs2.Y;
                        boolean z27 = c2468Xs2.X;
                        ug12 = (UG1) c2468Xs2.V;
                        UG1 ug16 = c2468Xs2.U;
                        String str40 = c2468Xs2.T;
                        MayaAccessibilityService mayaAccessibilityService10 = c2468Xs2.S;
                        String str41 = c2468Xs2.R;
                        C2676Zs2 c2676Zs211 = c2468Xs2.Q;
                        LX2.c(obj2);
                        str3 = "_reason";
                        str6 = "no_unique_control";
                        str5 = " pkg=";
                        str7 = " search=";
                        z5 = z26;
                        mayaAccessibilityService2 = mayaAccessibilityService10;
                        str8 = str41;
                        z6 = z27;
                        ug1 = ug16;
                        c2676Zs22 = c2676Zs211;
                        str4 = "message";
                        str9 = str40;
                        j = j8;
                        i = 0;
                        ug12.N = obj2;
                        if (ug1.N != null) {
                        }
                        if (ug1.N == null) {
                        }
                        MayaAccessibilityService mayaAccessibilityService82 = MayaAccessibilityService.U;
                        String str282 = MayaAccessibilityService.V;
                        if (str282 == null) {
                        }
                        obj = ug1.N;
                        if (obj == null) {
                        }
                        break;
                    case 3:
                        LX2.c(obj2);
                    case 4:
                        long j9 = c2468Xs2.a0;
                        boolean z28 = c2468Xs2.Y;
                        z9 = c2468Xs2.X;
                        UG1 ug17 = (UG1) c2468Xs2.V;
                        UG1 ug18 = c2468Xs2.U;
                        String str42 = c2468Xs2.T;
                        MayaAccessibilityService mayaAccessibilityService11 = c2468Xs2.S;
                        String str43 = c2468Xs2.R;
                        c2676Zs24 = c2468Xs2.Q;
                        LX2.c(obj2);
                        str13 = str42;
                        j3 = j9;
                        z8 = z28;
                        str11 = "message";
                        str6 = "no_unique_control";
                        str5 = " pkg=";
                        str7 = " search=";
                        enumC7579tT2 = enumC7579tT5;
                        ug1 = ug18;
                        mayaAccessibilityService4 = mayaAccessibilityService11;
                        ug13 = ug17;
                        str12 = str43;
                        str10 = "_reason";
                        ug13.N = obj2;
                        c2676Zs23 = c2676Zs24;
                        str8 = str12;
                        enumC7579tT = enumC7579tT2;
                        z7 = z9;
                        mayaAccessibilityService3 = mayaAccessibilityService4;
                        z5 = z8;
                        j2 = j3;
                        str9 = str13;
                        if (ug1.N == null) {
                        }
                        MayaAccessibilityService mayaAccessibilityService822 = MayaAccessibilityService.U;
                        String str2822 = MayaAccessibilityService.V;
                        if (str2822 == null) {
                        }
                        obj = ug1.N;
                        if (obj == null) {
                        }
                        break;
                    case 5:
                        LX2.c(obj2);
                    case 6:
                        boolean z29 = c2468Xs2.Z;
                        long j10 = c2468Xs2.a0;
                        boolean z30 = c2468Xs2.Y;
                        z12 = c2468Xs2.X;
                        String str44 = (String) c2468Xs2.V;
                        UG1 ug19 = c2468Xs2.U;
                        String str45 = c2468Xs2.T;
                        MayaAccessibilityService mayaAccessibilityService12 = c2468Xs2.S;
                        String str46 = c2468Xs2.R;
                        c2676Zs25 = c2468Xs2.Q;
                        LX2.c(obj2);
                        str19 = "_reason";
                        str18 = "message";
                        str16 = " pkg=";
                        str7 = " search=";
                        ug14 = ug19;
                        enumC7579tT3 = enumC7579tT5;
                        str17 = str45;
                        mayaAccessibilityService3 = mayaAccessibilityService12;
                        z10 = z30;
                        str20 = str44;
                        str8 = str46;
                        j5 = j10;
                        z11 = z29;
                        V41 v412 = (V41) obj2;
                        c2676Zs25.getClass();
                        str23 = "success";
                        enumC3670dq2 = EnumC3670dq2.O;
                        if (z12) {
                        }
                        if (enumC3670dq22 != enumC3670dq2) {
                        }
                        break;
                    case 7:
                        boolean z31 = c2468Xs2.Y;
                        long j11 = c2468Xs2.a0;
                        boolean z32 = c2468Xs2.X;
                        enumC3670dq22 = c2468Xs2.W;
                        String str47 = (String) c2468Xs2.V;
                        UG1 ug110 = c2468Xs2.U;
                        String str48 = c2468Xs2.T;
                        MayaAccessibilityService mayaAccessibilityService13 = c2468Xs2.S;
                        String str49 = c2468Xs2.R;
                        c2676Zs25 = c2468Xs2.Q;
                        LX2.c(obj2);
                        str19 = "_reason";
                        str18 = "message";
                        str24 = " pkg=";
                        str7 = " search=";
                        ug14 = ug110;
                        enumC7579tT3 = enumC7579tT5;
                        str17 = str48;
                        mayaAccessibilityService3 = mayaAccessibilityService13;
                        z10 = z32;
                        str20 = str47;
                        str8 = str49;
                        j5 = j11;
                        z11 = z31;
                        str23 = "success";
                        booleanValue2 = ((Boolean) obj2).booleanValue();
                        enumC3670dq23 = enumC3670dq22;
                        z14 = z10;
                        str25 = str20;
                        if (booleanValue2) {
                        }
                        break;
                    case 8:
                        boolean z33 = c2468Xs2.Y;
                        long j12 = c2468Xs2.a0;
                        boolean z34 = c2468Xs2.X;
                        enumC3670dq22 = c2468Xs2.W;
                        String str50 = (String) c2468Xs2.V;
                        UG1 ug111 = c2468Xs2.U;
                        String str51 = c2468Xs2.T;
                        MayaAccessibilityService mayaAccessibilityService14 = c2468Xs2.S;
                        String str52 = c2468Xs2.R;
                        c2676Zs25 = c2468Xs2.Q;
                        LX2.c(obj2);
                        str19 = "_reason";
                        str18 = "message";
                        str24 = " pkg=";
                        str7 = " search=";
                        ug14 = ug111;
                        enumC7579tT3 = enumC7579tT5;
                        str17 = str51;
                        mayaAccessibilityService3 = mayaAccessibilityService14;
                        z10 = z34;
                        str20 = str50;
                        str8 = str52;
                        j5 = j12;
                        z11 = z33;
                        str23 = "success";
                        booleanValue2 = ((Boolean) obj2).booleanValue();
                        enumC3670dq23 = enumC3670dq22;
                        z14 = z10;
                        str25 = str20;
                        if (booleanValue2) {
                        }
                        break;
                    case 9:
                        boolean z35 = c2468Xs2.Y;
                        long j13 = c2468Xs2.a0;
                        z14 = c2468Xs2.X;
                        EnumC3670dq2 enumC3670dq25 = c2468Xs2.W;
                        str25 = (String) c2468Xs2.V;
                        UG1 ug112 = c2468Xs2.U;
                        String str53 = c2468Xs2.T;
                        MayaAccessibilityService mayaAccessibilityService15 = c2468Xs2.S;
                        String str54 = c2468Xs2.R;
                        C2676Zs2 c2676Zs212 = c2468Xs2.Q;
                        LX2.c(obj2);
                        c2676Zs27 = c2676Zs212;
                        str19 = "_reason";
                        str18 = "message";
                        str24 = " pkg=";
                        str7 = " search=";
                        enumC7579tT3 = enumC7579tT5;
                        str17 = str53;
                        mayaAccessibilityService5 = mayaAccessibilityService15;
                        ug15 = ug112;
                        j5 = j13;
                        z11 = z35;
                        str23 = "success";
                        enumC3670dq23 = enumC3670dq25;
                        str8 = str54;
                        z15 = mayaAccessibilityService5.I((AccessibilityNodeInfo) ug15.N, str8);
                        z16 = z15;
                        mayaAccessibilityService3 = mayaAccessibilityService5;
                        z17 = z14;
                        c2676Zs26 = c2676Zs27;
                        ((AccessibilityNodeInfo) ug15.N).refresh();
                        text2 = ((AccessibilityNodeInfo) ug15.N).getText();
                        if (text2 != null) {
                        }
                        rk14 = new Integer(i3);
                        MayaAccessibilityService mayaAccessibilityService9222 = mayaAccessibilityService3;
                        Object num222 = new Integer(-1);
                        if (rk14 instanceof RK1) {
                        }
                        int intValue222 = ((Number) rk14).intValue();
                        File file4222 = W5.a;
                        int length222 = str8.length();
                        if (intValue222 > 0) {
                        }
                        String str36222 = str8;
                        String lowerCase4222 = enumC3670dq23.name().toLowerCase(Locale.ROOT);
                        long currentTimeMillis3222 = System.currentTimeMillis() - j5;
                        C2676Zs2 c2676Zs210222 = c2676Zs26;
                        StringBuilder sb222 = new StringBuilder("TYPE ok=");
                        sb222.append(z15);
                        sb222.append(" reread=");
                        sb222.append(z16);
                        sb222.append(" len=");
                        AbstractC8195vw.x(sb222, length222, " got_len=", intValue222, " empty=");
                        sb222.append(z23);
                        sb222.append(" pwd=");
                        sb222.append(z11);
                        sb222.append(" mode=");
                        AbstractC3637di0.o(sb222, lowerCase4222, str7, str17, " wait_ms=");
                        sb222.append(currentTimeMillis3222);
                        sb222.append(str24);
                        sb222.append(str25);
                        W5.c(sb222.toString());
                        if (z15) {
                        }
                        if (!z15) {
                        }
                        break;
                    case 10:
                        LX2.c(obj2);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c2468Xs2 = new C2468Xs2(this, cs);
        Object obj22 = c2468Xs2.b0;
        EnumC7579tT enumC7579tT52 = EnumC7579tT.N;
        switch (c2468Xs2.d0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(int i, CS cs) {
        C2572Ys2 c2572Ys2;
        int i2;
        int l;
        if (cs instanceof C2572Ys2) {
            c2572Ys2 = (C2572Ys2) cs;
            int i3 = c2572Ys2.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2572Ys2.T = i3 - Integer.MIN_VALUE;
                Object obj = c2572Ys2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c2572Ys2.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    l = BU2.l(i, 1, 120);
                    c2572Ys2.Q = l;
                    c2572Ys2.T = 1;
                    if (AbstractC4040fJ2.d(l * 1000, c2572Ys2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l = c2572Ys2.Q;
                    LX2.c(obj);
                }
                return AbstractC8195vw.s("success", "message", AbstractC5894mj.i("Ruk gayi ", l, " second — ab aage ka kaam kar sakti ho."), true);
            }
        }
        c2572Ys2 = new C2572Ys2(this, cs);
        Object obj2 = c2572Ys2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c2572Ys2.T;
        if (i2 != 0) {
        }
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.i("Ruk gayi ", l, " second — ab aage ka kaam kar sakti ho."), true);
    }
}
