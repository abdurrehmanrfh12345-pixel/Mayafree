package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.automation.MayaNotificationListener;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: zC2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9014zC2 {
    public static final Set c = AbstractC7835uU1.h(EnumC9206zy2.NEVER_TYPED, EnumC9206zy2.BOX_UNREADABLE);
    public static final List d = TK.m("voice", "ptt", "record", "mic");
    public static final List e = TK.m("voice message", "voice note", "record");
    public static final List f = TK.m("voice_note", "ptt", "audio_seekbar", "audio_seek", "seekbar", "duration", "audio_file");
    public static final List g = TK.m("voice message", "voice note", "audio", "play");
    public final Context a;
    public volatile boolean b;

    public C9014zC2(Context context) {
        this.a = context;
    }

    public static void M(int i, String str, QB2 qb2) {
        String lowerCase = qb2.name().toLowerCase(Locale.ROOT);
        StringBuilder l = AbstractC8195vw.l("select try=", i, " how=", str, " state=");
        l.append(lowerCase);
        i(l.toString());
    }

    public static final Exception P(C9014zC2 c9014zC2, MayaAccessibilityService mayaAccessibilityService, Intent intent) {
        Object rk1;
        try {
            try {
                mayaAccessibilityService.startActivity(intent);
                rk1 = C0589Fq2.a;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (SK1.a(rk1) != null) {
                c9014zC2.a.startActivity(intent);
            }
            return null;
        } catch (Exception e2) {
            return e2;
        }
    }

    public static Object W(DS ds) {
        Object a;
        a = C3707e.a.a(2500L, ds);
        return a;
    }

    public static NB2 X() {
        return new NB2(C3707e.f(), false, false, false, "needs_permission", null, 46);
    }

    public static AccessibilityNodeInfo Z(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        String obj;
        C1937Sq K = mayaAccessibilityService.K();
        int i = 0;
        for (AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent(); parent != null && i < 5; parent = parent.getParent()) {
            i++;
            CharSequence className = parent.getClassName();
            if ((className != null && (obj = className.toString()) != null && AbstractC2396Xa2.m(obj, "RadioButton", false)) || parent.isCheckable()) {
                return parent;
            }
            C1937Sq e2 = MayaAccessibilityService.e(parent);
            if (e2 != null && e2.g() >= K.g() * 0.9d && e2.f() <= K.f() / 4) {
                return parent;
            }
        }
        return null;
    }

    public static final AccessibilityNodeInfo a(C9014zC2 c9014zC2, MayaAccessibilityService mayaAccessibilityService) {
        c9014zC2.getClass();
        AccessibilityNodeInfo r = mayaAccessibilityService.r();
        if (r != null) {
            if (MayaAccessibilityService.d(r) == null) {
                return r;
            }
            if (r1.top > mayaAccessibilityService.K().f() * 0.5d) {
                return r;
            }
        }
        return null;
    }

    public static String c0(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        if (AbstractC2396Xa2.u(sb2, "00", false)) {
            sb2 = AbstractC1564Pa2.A(2, sb2);
        }
        StringBuilder sb3 = new StringBuilder();
        int length2 = str2.length();
        for (int i2 = 0; i2 < length2; i2++) {
            char charAt2 = str2.charAt(i2);
            if (Character.isDigit(charAt2)) {
                sb3.append(charAt2);
            }
        }
        String sb4 = sb3.toString();
        if (sb4.length() == 0) {
            sb4 = "91";
        }
        if (sb2.length() >= 10 && AbstractC2396Xa2.u(sb2, "0", false)) {
            sb2 = AbstractC1564Pa2.A(1, sb2);
        }
        int length3 = sb2.length();
        if (9 <= length3 && length3 < 11) {
            return sb4.concat(sb2);
        }
        int length4 = sb2.length();
        if (11 > length4 || length4 >= 16) {
            return null;
        }
        return sb2;
    }

    public static void d0(String str, int i, boolean z) {
        File file = W5.a;
        AbstractC8452wx2.k(AbstractC8195vw.l("WA status tap try=", i, " how=", str, " selected="), z);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0083. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static NB2 g(C9014zC2 c9014zC2, EnumC9206zy2 enumC9206zy2, EnumC8956yy2 enumC8956yy2, String str, String str2, String str3, String str4, int i) {
        String g2;
        String str5;
        StringBuilder o;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        EnumC8956yy2 enumC8956yy22 = (i & 2) != 0 ? EnumC8956yy2.P : enumC8956yy2;
        String str12 = (i & 4) != 0 ? "" : str;
        String str13 = (i & 8) != 0 ? "message" : str2;
        String str14 = (i & 16) != 0 ? "" : str3;
        String str15 = (i & 32) != 0 ? "" : str4;
        c9014zC2.getClass();
        File file = W5.a;
        String name = enumC9206zy2.name();
        Locale locale = Locale.ROOT;
        W5.c("WA fail kind=" + name.toLowerCase(locale) + " job=" + enumC8956yy22.name().toLowerCase(locale));
        StringBuilder sb = new StringBuilder("Ek baar ");
        String str16 = enumC8956yy22.O;
        String g3 = AbstractC6454oy.g(sb, str16, " dobara call karo.");
        int ordinal = enumC9206zy2.ordinal();
        String str17 = enumC8956yy22.N;
        switch (ordinal) {
            case 0:
                g2 = AbstractC1815Rl1.g("Is phone pe WhatsApp (ya WhatsApp Business) install nahi mila — ", str17, ". User ko yahi batao.");
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 1:
                g2 = AbstractC2628Zg2.l(AbstractC2396Xa2.p(str14) ? AbstractC1815Rl1.g("'", str12, "' ka saved number") : AbstractC1815Rl1.g("Number '", str14, "'"), " sahi nahi lag raha — ", str17, ". User se poora number country code ke saath poochho.");
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 2:
                StringBuilder o2 = AbstractC8195vw.o("WhatsApp ka chat link khul nahi paya", AbstractC2396Xa2.p(str14) ? "" : AbstractC1815Rl1.g(" (", str14, ")"), " — ", str17, ". ");
                o2.append(g3);
                g2 = o2.toString();
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 3:
                g2 = AT0.i("'", str12, "' contacts me hai par WhatsApp pe unki chat nahi khuli, shayad wo WhatsApp pe nahi hain — ", str17, ". User ko yahi batao.");
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 4:
                g2 = AT0.i("WhatsApp screen pe aaya hi nahi (Android ne background se kholne nahi diya, ya phone lock hai) — ", str17, ". User se kaho phone unlock karke ek baar WhatsApp khol dein, phir ", str16, " dobara.");
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 5:
                g2 = AbstractC1815Rl1.g("WhatsApp screen pe aaya hi nahi, is phone ki ek permission background se app kholne nahi deti — ", str17, ".");
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 6:
                str5 = "WhatsApp khul gaya par uska search bar nahi mila — ";
                g2 = AbstractC3830eU.k(str5, str17, ". ", g3);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 7:
                str5 = "WhatsApp ka search khula nahi, search box aaya hi nahi — ";
                g2 = AbstractC3830eU.k(str5, str17, ". ", g3);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 8:
                StringBuilder o3 = AbstractC8195vw.o("WhatsApp ke search me '", str12, "' type nahi ho paya — ", str17, ". ");
                o3.append(g3);
                g2 = o3.toString();
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 9:
                g2 = AT0.i("WhatsApp ke search me '", str12, "' naam ki koi chat nahi mili — ", str17, ". User se poochho naam WhatsApp me kaise saved hai.");
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 10:
                StringBuilder o4 = AbstractC8195vw.o("WhatsApp search me '", str12, "' dikha aur tap kiya, par chat khuli nahi — ", str17, ". ");
                o4.append(g3);
                g2 = o4.toString();
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 11:
                o = AbstractC8195vw.o("'", str12, "' dhundha to '", str14, "' ki chat khul gayi, ye wo chat nahi hai — ");
                str6 = ". User se poochho naam WhatsApp me kaise saved hai, phir usi naam se dobara.";
                g2 = AbstractC6454oy.g(o, str17, str6);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 12:
                StringBuilder o5 = AbstractC8195vw.o("'", str12, "' ki chat khuli par message likhne ka box nahi mila — kuch type nahi hua, ", str13, " bheja NAHI. ");
                o5.append(g3);
                g2 = o5.toString();
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case TYPE_UINT32_VALUE:
                StringBuilder o6 = AbstractC8195vw.o("'", str12, "' ki chat khuli par box me text likh nahi payi — ", str13, " bheja NAHI. ");
                o6.append(g3);
                g2 = o6.toString();
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case TYPE_ENUM_VALUE:
                str7 = "Chat khuli par likha hua text box me dikha hi nahi — Send dabaya NAHI, ";
                g2 = AbstractC3830eU.k(str7, str13, " bheja NAHI. ", g3);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 15:
                str7 = "Chat ka message box screen pe padh nahi payi — Send dabaya NAHI, ";
                g2 = AbstractC3830eU.k(str7, str13, " bheja NAHI. ", g3);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 16:
                str8 = "Text box me likh diya par WhatsApp ka Send button nahi mila — dabaya NAHI, ";
                str9 = " bheja NAHI (box me pada hai). ";
                g2 = AT0.i(str8, str13, str9, g3, " Wo isi khuli chat me bhejegi.");
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case TYPE_SINT32_VALUE:
                str8 = "Send dabaya par ";
                str9 = " abhi bhi WhatsApp ke box me pada hai — bheja NAHI gaya. ";
                g2 = AT0.i(str8, str13, str9, g3, " Wo isi khuli chat me bhejegi.");
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case TYPE_SINT64_VALUE:
                str10 = "Send dabaya, par uske baad message box padh nahi payi — ";
                str11 = " gaya ya nahi, pakka NAHI pata. User se kaho WhatsApp me ek baar dekh lein; bina dekhe dobara mat bhejna, warna do baar ja sakta hai.";
                g2 = AbstractC1815Rl1.g(str10, str13, str11);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                str7 = "Send dabane se pehle hi WhatsApp ki screen badal gayi, text box se hat gaya — maine Send dabaya NAHI, ";
                g2 = AbstractC3830eU.k(str7, str13, " bheja NAHI. ", g3);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 20:
                str10 = "Beech me WhatsApp screen se hat gaya (doosra app saamne aa gaya) — Send dabaya hi NAHI, ";
                str11 = " bheja NAHI. Wo WhatsApp ke box me type hua pada ho sakta hai. User ko seedha batao ki nahi gaya; 'bhej diya' mat bolna.";
                g2 = AbstractC1815Rl1.g(str10, str13, str11);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 21:
                str10 = "Send dabaya tha, par uske baad WhatsApp screen se hat gaya — ";
                str11 = " gaya ya nahi, pakka NAHI pata. User ko kaho WhatsApp me dekh le; bina dekhe dobara mat bhejna, warna do baar ja sakta hai.";
                g2 = AbstractC1815Rl1.g(str10, str13, str11);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 22:
                str10 = "User ke kehne pe rok diya — Send dabaya hi NAHI, ";
                str11 = " bheja NAHI.";
                g2 = AbstractC1815Rl1.g(str10, str13, str11);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 23:
                g2 = AbstractC3830eU.k("'", str12, "' ki chat khuli par usme koi message padh nahi payi, screen pe shayad kuch aur aa gaya — ", g3);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                o = AbstractC8195vw.o("'", str12, "' ki chat khuli par WhatsApp ka ", str14, " button nahi mila — ");
                str6 = ". User ko batao; normal call make_call se ho sakti hai.";
                g2 = AbstractC6454oy.g(o, str17, str6);
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            case 25:
                StringBuilder o7 = AbstractC8195vw.o("WhatsApp ka ", str14, " button mila par dab nahi paya — ", str17, ". ");
                o7.append(g3);
                g2 = o7.toString();
                return new NB2(AbstractC5894mj.j(g2, str15), false, enumC9206zy2 != EnumC9206zy2.NO_SUCH_CHAT, false, enumC9206zy2.N, enumC9206zy2, 10);
            default:
                throw new RuntimeException();
        }
    }

    public static void i(String str) {
        File file = W5.a;
        YK1.d("WA file ", str);
    }

    public static String j(AccessibilityNodeInfo accessibilityNodeInfo) {
        String obj;
        String obj2;
        if (accessibilityNodeInfo == null) {
            return null;
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text != null && (obj = text.toString()) != null && (obj2 = AbstractC1564Pa2.s0(obj).toString()) != null) {
            if (obj2.length() <= 0) {
                obj2 = null;
            }
            if (obj2 != null) {
                return obj2;
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i = 0; i < childCount; i++) {
            String j = j(accessibilityNodeInfo.getChild(i));
            if (j != null) {
                return j;
            }
        }
        return null;
    }

    public static final boolean l(C9014zC2 c9014zC2, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        c9014zC2.getClass();
        if (o(accessibilityNodeInfo)) {
            return true;
        }
        if (i >= 3) {
            return false;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (l(c9014zC2, accessibilityNodeInfo.getChild(i2), i + 1)) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        mayaAccessibilityService.getClass();
        Rect d2 = MayaAccessibilityService.d(accessibilityNodeInfo);
        if (d2 == null) {
            return true;
        }
        return ((double) d2.top) > ((double) mayaAccessibilityService.K().f()) * 0.12d;
    }

    public static boolean o(AccessibilityNodeInfo accessibilityNodeInfo) {
        String obj;
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        String str = null;
        String lowerCase = viewIdResourceName != null ? viewIdResourceName.toLowerCase(Locale.ROOT) : null;
        if (lowerCase == null) {
            lowerCase = "";
        }
        String j0 = AbstractC1564Pa2.j0(lowerCase, '/', lowerCase);
        List list = d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(j0, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null && (obj = contentDescription.toString()) != null) {
            str = obj.toLowerCase(Locale.ROOT);
        }
        String str2 = str != null ? str : "";
        if (!(!AbstractC2396Xa2.p(str2))) {
            return false;
        }
        List list2 = e;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (AbstractC1564Pa2.x(str2, (String) it2.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ Object u(C9014zC2 c9014zC2, MayaAccessibilityService mayaAccessibilityService, String str, boolean z, C5366kc c5366kc, EnumC8956yy2 enumC8956yy2, DS ds, int i) {
        return c9014zC2.t(mayaAccessibilityService, str, (i & 4) != 0 ? false : z, (i & 8) != 0, (i & 16) != 0 ? null : c5366kc, (i & 32) != 0 ? EnumC8956yy2.P : enumC8956yy2, ds);
    }

    public final ArrayList A(MayaAccessibilityService mayaAccessibilityService, boolean z) {
        ArrayList B = B(mayaAccessibilityService);
        if (z || (!B.isEmpty())) {
            return B;
        }
        List n = mayaAccessibilityService.n(k().concat(":id/conversations_row_contact_name"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : n) {
            CharSequence text = ((AccessibilityNodeInfo) obj).getText();
            if (!(text == null || AbstractC2396Xa2.p(text))) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        return arrayList != null ? arrayList : mayaAccessibilityService.i(new C6401ok2(14, this, mayaAccessibilityService));
    }

    public final ArrayList B(MayaAccessibilityService mayaAccessibilityService) {
        List n = mayaAccessibilityService.n(k().concat(":id/contactpicker_row_name"));
        ArrayList arrayList = new ArrayList();
        for (Object obj : n) {
            CharSequence text = ((AccessibilityNodeInfo) obj).getText();
            if (!(text == null || AbstractC2396Xa2.p(text))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final AccessibilityNodeInfo C(MayaAccessibilityService mayaAccessibilityService, String str, boolean z) {
        Object obj;
        String obj2;
        String obj3 = AbstractC1564Pa2.s0(str).toString();
        Iterator it = A(mayaAccessibilityService, z).iterator();
        while (true) {
            obj = null;
            r0 = null;
            String str2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            CharSequence text = ((AccessibilityNodeInfo) next).getText();
            if (text != null && (obj2 = text.toString()) != null) {
                str2 = AbstractC1564Pa2.s0(obj2).toString();
            }
            if (AbstractC2396Xa2.o(str2, obj3)) {
                obj = next;
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    public final AccessibilityNodeInfo D(MayaAccessibilityService mayaAccessibilityService) {
        Object obj;
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/search_src_text", mayaAccessibilityService);
        if (e2 != null) {
            return e2;
        }
        AccessibilityNodeInfo e3 = AbstractC8452wx2.e(this, ":id/search_input", mayaAccessibilityService);
        if (e3 != null) {
            return e3;
        }
        int f2 = mayaAccessibilityService.K().f();
        Iterator it = mayaAccessibilityService.i(C4514hC2.P).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Rect d2 = MayaAccessibilityService.d((AccessibilityNodeInfo) obj);
            if (d2 != null && d2.height() > 0 && d2.top < f2 * 0.3f) {
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    public final QB2 E(MayaAccessibilityService mayaAccessibilityService, String str, boolean z, boolean z2) {
        Object rk1;
        boolean booleanValue;
        boolean b = TX2.b(mayaAccessibilityService.J(), k());
        QB2 qb2 = QB2.N;
        if (!b) {
            return qb2;
        }
        String z3 = z(mayaAccessibilityService);
        QB2 qb22 = QB2.O;
        if (z3 != null && !AbstractC2396Xa2.p(z3)) {
            return qb22;
        }
        if (B(mayaAccessibilityService).isEmpty()) {
            return h(mayaAccessibilityService) != null ? QB2.P : qb2;
        }
        if (!z && AbstractC8452wx2.e(this, ":id/send", mayaAccessibilityService) != null) {
            return qb22;
        }
        AccessibilityNodeInfo C = C(mayaAccessibilityService, str, z2);
        if (C == null) {
            return qb2;
        }
        AccessibilityNodeInfo Z = Z(mayaAccessibilityService, C);
        if (Z != null) {
            try {
                Z.refresh();
                rk1 = Boolean.valueOf(Z.isChecked());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            booleanValue = ((Boolean) rk1).booleanValue();
        } else {
            booleanValue = false;
        }
        return booleanValue ? qb22 : qb2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x039f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00c8  */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r0v67, types: [int] */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v23, types: [QG1] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r6v14, types: [SG1, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0438 -> B:12:0x0443). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x034b -> B:13:0x0356). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(Uri uri, String str, CS cs) {
        C4765iC2 c4765iC2;
        Uri uri2;
        String str2;
        Object a;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService;
        Object rk1;
        int i;
        int i2;
        C9014zC2 c9014zC22;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        MayaAccessibilityService mayaAccessibilityService3;
        C9014zC2 c9014zC23;
        int i3;
        MayaAccessibilityService mayaAccessibilityService4;
        C9014zC2 c9014zC24;
        int i4;
        String str3;
        MayaAccessibilityService mayaAccessibilityService5;
        int i5;
        int i6;
        int i7;
        C9014zC2 c9014zC25;
        int i8;
        int i9;
        int i10;
        int i11;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        QG1 qg1;
        SG1 sg1;
        MayaAccessibilityService mayaAccessibilityService6;
        C9014zC2 c9014zC26;
        ?? r15;
        int i12;
        int i13;
        int i14;
        MayaAccessibilityService mayaAccessibilityService7;
        SG1 sg12;
        QG1 qg12;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        int i15;
        SG1 sg13;
        QG1 qg13;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        int i16;
        int i17;
        int i18;
        SG1 sg14;
        QG1 qg14;
        int i19;
        ?? booleanValue;
        int i20;
        int i21;
        int i22;
        if (cs instanceof C4765iC2) {
            c4765iC2 = (C4765iC2) cs;
            int i23 = c4765iC2.b0;
            if ((i23 & Integer.MIN_VALUE) != 0) {
                c4765iC2.b0 = i23 - Integer.MIN_VALUE;
                Object obj = c4765iC2.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c4765iC2.b0) {
                    case 0:
                        LX2.c(obj);
                        c4765iC2.Q = this;
                        uri2 = uri;
                        c4765iC2.R = uri2;
                        str2 = str;
                        c4765iC2.S = str2;
                        c4765iC2.b0 = 1;
                        a = C3707e.a.a(2500L, c4765iC2);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c9014zC2 = this;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                            c9014zC2.getClass();
                            return X();
                        }
                        if (!c9014zC2.p()) {
                            return g(c9014zC2, EnumC9206zy2.NOT_INSTALLED, null, null, "status", null, null, 54);
                        }
                        Intent intent = new Intent("android.intent.action.SEND");
                        if (AbstractC2396Xa2.p(str2)) {
                            str2 = "image/*";
                        }
                        intent.setType(str2);
                        intent.putExtra("android.intent.extra.STREAM", uri2);
                        intent.setPackage(c9014zC2.k());
                        intent.addFlags(268435457);
                        try {
                            try {
                                mayaAccessibilityService.startActivity(intent);
                                rk1 = C0589Fq2.a;
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            if (SK1.a(rk1) != null) {
                                c9014zC2.a.startActivity(intent);
                            }
                            VB2 vb2 = new VB2(c9014zC2, mayaAccessibilityService, 13);
                            c4765iC2.Q = c9014zC2;
                            c4765iC2.R = mayaAccessibilityService;
                            c4765iC2.S = null;
                            c4765iC2.b0 = 2;
                            i = 1;
                            i2 = 2;
                            obj = mayaAccessibilityService.a0(9000L, 250L, vb2, c4765iC2);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c9014zC22 = c9014zC2;
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                            if (accessibilityNodeInfo != null) {
                                File file = W5.a;
                                int size = mayaAccessibilityService2.n(c9014zC22.k().concat(":id/contactpicker_row_name")).size();
                                ?? r152 = i;
                                if (AbstractC8452wx2.e(c9014zC22, ":id/menuitem_search", mayaAccessibilityService2) == null) {
                                    r152 = 0;
                                }
                                String k = mayaAccessibilityService2.k();
                                AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService2.getRootInActiveWindow();
                                W5.c("WA status row missing front=" + k + " root=" + (rootInActiveWindow != null ? rootInActiveWindow.getPackageName() : null) + " rows=" + size + " search=" + r152);
                                return new NB2("WhatsApp ke share screen pe 'My status' nahi mila — status NAHI lagaya, kisi ko kuch bheja bhi nahi.", false, false, false, null, null, 62);
                            }
                            File file2 = W5.a;
                            mayaAccessibilityService2.getClass();
                            AbstractC8195vw.v("WA status row '", AbstractC1564Pa2.p0(20, MayaAccessibilityService.A(accessibilityNodeInfo)), "'");
                            c4765iC2.Q = c9014zC22;
                            c4765iC2.R = mayaAccessibilityService2;
                            c4765iC2.b0 = 3;
                            obj = c9014zC22.L(mayaAccessibilityService2, c4765iC2);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            mayaAccessibilityService3 = mayaAccessibilityService2;
                            c9014zC23 = c9014zC22;
                            i3 = i;
                            if (((Boolean) obj).booleanValue()) {
                                return new NB2("'My status' select nahi hua — status NAHI lagaya, kisi ko kuch bheja bhi nahi.", false, false, false, null, null, 62);
                            }
                            VB2 vb22 = new VB2(mayaAccessibilityService3, c9014zC23, 12);
                            c4765iC2.Q = c9014zC23;
                            c4765iC2.R = mayaAccessibilityService3;
                            c4765iC2.b0 = 4;
                            MayaAccessibilityService mayaAccessibilityService8 = MayaAccessibilityService.U;
                            obj = mayaAccessibilityService3.a0(3000L, 250L, vb22, c4765iC2);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            mayaAccessibilityService4 = mayaAccessibilityService3;
                            c9014zC24 = c9014zC23;
                            i4 = i3;
                            str3 = (String) obj;
                            File file3 = W5.a;
                            W5.c("WA status selected footer=" + (str3 == null ? Boolean.valueOf(OC2.a(str3)) : "none"));
                            if (str3 == null && !OC2.a(str3)) {
                                mayaAccessibilityService4.performGlobalAction(i4);
                                return new NB2("Status ke saath koi aur bhi select ho gaya tha — wapas aa gayi, kuch NAHI bheja.", false, false, false, null, null, 62);
                            }
                            if (str3 != null && AbstractC8452wx2.e(c9014zC24, ":id/conversation_contact_name", mayaAccessibilityService4) != null) {
                                mayaAccessibilityService4.performGlobalAction(i4);
                                return new NB2("Status ki jagah ek chat khul gayi thi, wapas aa gayi — kuch NAHI bheja.", false, false, false, null, null, 62);
                            }
                            ?? obj2 = new Object();
                            mayaAccessibilityService5 = mayaAccessibilityService4;
                            i5 = 0;
                            i6 = i2;
                            ?? r5 = new Object();
                            int i24 = i4;
                            if (i5 >= i6) {
                                return new OB2("WhatsApp status laga diya.", 6, (String) null);
                            }
                            long j = obj2.N == 0 ? 6000L : 3500L;
                            VB2 vb23 = new VB2(c9014zC24, mayaAccessibilityService5, 11);
                            c4765iC2.Q = c9014zC24;
                            c4765iC2.R = mayaAccessibilityService5;
                            c4765iC2.S = obj2;
                            c4765iC2.T = r5;
                            c4765iC2.U = null;
                            c4765iC2.V = i6;
                            c4765iC2.W = i5;
                            c4765iC2.b0 = 5;
                            MayaAccessibilityService mayaAccessibilityService9 = MayaAccessibilityService.U;
                            obj = mayaAccessibilityService5.a0(j, 250L, vb23, c4765iC2);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            int i25 = i6;
                            c9014zC25 = c9014zC24;
                            i7 = i25;
                            qg13 = r5;
                            sg13 = obj2;
                            i8 = i24;
                            accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj;
                            if (accessibilityNodeInfo4 != null) {
                                return !c9014zC25.m(mayaAccessibilityService5) ? c9014zC25.r("status", qg13.N) : sg13.N > 0 ? new OB2("WhatsApp status laga diya.", 6, (String) null) : new NB2("Status ka Send button nahi mila — status NAHI laga.", false, false, false, null, null, 62);
                            }
                            mayaAccessibilityService6 = mayaAccessibilityService5;
                            c9014zC26 = c9014zC25;
                            i16 = 3;
                            qg1 = qg13;
                            sg1 = sg13;
                            accessibilityNodeInfo2 = accessibilityNodeInfo4;
                            i11 = i7;
                            i17 = 0;
                            i10 = i5;
                            i9 = 0;
                            i21 = i8;
                            if (i9 >= i16) {
                                sg14 = sg1;
                                i6 = i11;
                                qg14 = qg1;
                                mayaAccessibilityService5 = mayaAccessibilityService6;
                                i19 = i17;
                                i18 = i21;
                                if (i19 != 0) {
                                    return new NB2("Status ka Send daba to diya par confirm nahi hua — WhatsApp me dekh lo.", false, false, false, null, null, 62);
                                }
                                sg14.N += i18 == true ? 1 : 0;
                                i5 = i10 + 1;
                                c9014zC24 = c9014zC26;
                                r5 = qg14;
                                obj2 = sg14;
                                i24 = i18;
                                if (i5 >= i6) {
                                }
                            } else {
                                if (!c9014zC26.m(mayaAccessibilityService6)) {
                                    File file4 = W5.a;
                                    W5.c("WA status left whatsapp stage=" + (sg1.N + (i21 == true ? 1 : 0)));
                                    return c9014zC26.r("status", qg1.N);
                                }
                                ConcurrentHashMap concurrentHashMap = NT1.a;
                                c4765iC2.Q = c9014zC26;
                                c4765iC2.R = mayaAccessibilityService6;
                                c4765iC2.S = sg1;
                                c4765iC2.T = qg1;
                                c4765iC2.U = accessibilityNodeInfo2;
                                c4765iC2.V = i11;
                                c4765iC2.W = i10;
                                c4765iC2.X = i9;
                                c4765iC2.b0 = 6;
                                obj = NT1.e(c4765iC2);
                                r15 = i21;
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                int i26 = i11;
                                QG1 qg15 = qg1;
                                AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfo2;
                                SG1 sg15 = sg1;
                                C4765iC2 c4765iC22 = c4765iC2;
                                MayaAccessibilityService mayaAccessibilityService10 = mayaAccessibilityService6;
                                int i27 = i9;
                                C9014zC2 c9014zC27 = c9014zC26;
                                int i28 = i10;
                                if (!((Boolean) obj).booleanValue()) {
                                    try {
                                        mayaAccessibilityService10.performGlobalAction(r15 == true ? 1 : 0);
                                    } catch (Throwable unused) {
                                    }
                                    return new NB2("User ke kehne pe rok diya — Send dabaya hi NAHI, status NAHI laga.", false, false, false, "nothing_to_do", EnumC9206zy2.STOPPED, 14);
                                }
                                AccessibilityNodeInfo N = c9014zC27.N(mayaAccessibilityService10);
                                if (N == null) {
                                    N = accessibilityNodeInfo5;
                                }
                                mayaAccessibilityService10.h(N);
                                qg15.N = r15;
                                VB2 vb24 = new VB2(c9014zC27, mayaAccessibilityService10, 10);
                                c4765iC22.Q = c9014zC27;
                                c4765iC22.R = mayaAccessibilityService10;
                                c4765iC22.S = sg15;
                                c4765iC22.T = qg15;
                                c4765iC22.U = accessibilityNodeInfo5;
                                c4765iC22.V = i26;
                                c4765iC22.W = i28;
                                c4765iC22.X = i27;
                                c4765iC22.b0 = 7;
                                Object a0 = mayaAccessibilityService10.a0(2500L, 250L, vb24, c4765iC22);
                                if (a0 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                i15 = i26;
                                obj = a0;
                                c4765iC2 = c4765iC22;
                                i12 = i27;
                                i14 = i28;
                                accessibilityNodeInfo3 = accessibilityNodeInfo5;
                                sg12 = sg15;
                                qg12 = qg15;
                                mayaAccessibilityService7 = mayaAccessibilityService10;
                                c9014zC26 = c9014zC27;
                                i13 = r15;
                                Boolean bool = (Boolean) obj;
                                booleanValue = bool == null ? bool.booleanValue() : 0;
                                if (booleanValue != 0) {
                                    c4765iC2.Q = c9014zC26;
                                    c4765iC2.R = mayaAccessibilityService7;
                                    c4765iC2.S = sg12;
                                    c4765iC2.T = qg12;
                                    c4765iC2.U = accessibilityNodeInfo3;
                                    c4765iC2.V = i15;
                                    c4765iC2.W = i14;
                                    c4765iC2.X = booleanValue;
                                    c4765iC2.Y = i12;
                                    c4765iC2.b0 = 8;
                                    int i29 = booleanValue;
                                    if (AbstractC4040fJ2.d(500L, c4765iC2) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    i20 = i29;
                                    SG1 sg16 = sg12;
                                    mayaAccessibilityService6 = mayaAccessibilityService7;
                                    i10 = i14;
                                    i11 = i15;
                                    accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                    qg1 = qg12;
                                    sg1 = sg16;
                                    i22 = i13;
                                    i9 = i12 + (i22 == true ? 1 : 0);
                                    i16 = 3;
                                    i17 = i20;
                                    i21 = i22;
                                    if (i9 >= i16) {
                                    }
                                } else {
                                    mayaAccessibilityService5 = mayaAccessibilityService7;
                                    i10 = i14;
                                    qg14 = qg12;
                                    i6 = i15;
                                    sg14 = sg12;
                                    i19 = booleanValue;
                                    i18 = i13;
                                    if (i19 != 0) {
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            return new NB2(AbstractC5894mj.s("WhatsApp share khulne me dikkat: ", e2.getMessage()), false, false, false, null, null, 62);
                        }
                        break;
                    case 1:
                        str2 = (String) c4765iC2.S;
                        Uri uri3 = (Uri) c4765iC2.R;
                        C9014zC2 c9014zC28 = c4765iC2.Q;
                        LX2.c(obj);
                        c9014zC2 = c9014zC28;
                        a = obj;
                        uri2 = uri3;
                        mayaAccessibilityService = (MayaAccessibilityService) a;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        mayaAccessibilityService2 = (MayaAccessibilityService) c4765iC2.R;
                        c9014zC22 = c4765iC2.Q;
                        LX2.c(obj);
                        i = 1;
                        i2 = 2;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo != null) {
                        }
                        break;
                    case 3:
                        MayaAccessibilityService mayaAccessibilityService11 = (MayaAccessibilityService) c4765iC2.R;
                        C9014zC2 c9014zC29 = c4765iC2.Q;
                        LX2.c(obj);
                        mayaAccessibilityService3 = mayaAccessibilityService11;
                        c9014zC23 = c9014zC29;
                        i3 = 1;
                        i2 = 2;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 4:
                        MayaAccessibilityService mayaAccessibilityService12 = (MayaAccessibilityService) c4765iC2.R;
                        c9014zC24 = c4765iC2.Q;
                        LX2.c(obj);
                        i4 = 1;
                        i2 = 2;
                        mayaAccessibilityService4 = mayaAccessibilityService12;
                        str3 = (String) obj;
                        File file32 = W5.a;
                        if (str3 == null) {
                        }
                        W5.c("WA status selected footer=" + (str3 == null ? Boolean.valueOf(OC2.a(str3)) : "none"));
                        if (str3 == null) {
                            break;
                        }
                        if (str3 != null) {
                            break;
                        }
                        ?? obj22 = new Object();
                        mayaAccessibilityService5 = mayaAccessibilityService4;
                        i5 = 0;
                        i6 = i2;
                        ?? r52 = new Object();
                        int i242 = i4;
                        if (i5 >= i6) {
                        }
                        break;
                    case 5:
                        i5 = c4765iC2.W;
                        i7 = c4765iC2.V;
                        QG1 qg16 = c4765iC2.T;
                        SG1 sg17 = (SG1) c4765iC2.S;
                        mayaAccessibilityService5 = (MayaAccessibilityService) c4765iC2.R;
                        c9014zC25 = c4765iC2.Q;
                        LX2.c(obj);
                        i8 = 1;
                        qg13 = qg16;
                        sg13 = sg17;
                        accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo4 != null) {
                        }
                        break;
                    case 6:
                        i9 = c4765iC2.X;
                        i10 = c4765iC2.W;
                        i11 = c4765iC2.V;
                        accessibilityNodeInfo2 = c4765iC2.U;
                        qg1 = c4765iC2.T;
                        sg1 = (SG1) c4765iC2.S;
                        mayaAccessibilityService6 = (MayaAccessibilityService) c4765iC2.R;
                        c9014zC26 = c4765iC2.Q;
                        LX2.c(obj);
                        r15 = 1;
                        int i262 = i11;
                        QG1 qg152 = qg1;
                        AccessibilityNodeInfo accessibilityNodeInfo52 = accessibilityNodeInfo2;
                        SG1 sg152 = sg1;
                        C4765iC2 c4765iC222 = c4765iC2;
                        MayaAccessibilityService mayaAccessibilityService102 = mayaAccessibilityService6;
                        int i272 = i9;
                        C9014zC2 c9014zC272 = c9014zC26;
                        int i282 = i10;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 7:
                        i12 = c4765iC2.X;
                        int i30 = c4765iC2.W;
                        int i31 = c4765iC2.V;
                        AccessibilityNodeInfo accessibilityNodeInfo6 = c4765iC2.U;
                        QG1 qg17 = c4765iC2.T;
                        SG1 sg18 = (SG1) c4765iC2.S;
                        MayaAccessibilityService mayaAccessibilityService13 = (MayaAccessibilityService) c4765iC2.R;
                        c9014zC26 = c4765iC2.Q;
                        LX2.c(obj);
                        i13 = 1;
                        i14 = i30;
                        mayaAccessibilityService7 = mayaAccessibilityService13;
                        sg12 = sg18;
                        qg12 = qg17;
                        accessibilityNodeInfo3 = accessibilityNodeInfo6;
                        i15 = i31;
                        Boolean bool2 = (Boolean) obj;
                        if (bool2 == null) {
                        }
                        if (booleanValue != 0) {
                        }
                        break;
                    case 8:
                        i12 = c4765iC2.Y;
                        int i32 = c4765iC2.X;
                        int i33 = c4765iC2.W;
                        int i34 = c4765iC2.V;
                        AccessibilityNodeInfo accessibilityNodeInfo7 = c4765iC2.U;
                        QG1 qg18 = c4765iC2.T;
                        SG1 sg19 = (SG1) c4765iC2.S;
                        MayaAccessibilityService mayaAccessibilityService14 = (MayaAccessibilityService) c4765iC2.R;
                        c9014zC26 = c4765iC2.Q;
                        LX2.c(obj);
                        i20 = i32;
                        i10 = i33;
                        i11 = i34;
                        accessibilityNodeInfo2 = accessibilityNodeInfo7;
                        qg1 = qg18;
                        sg1 = sg19;
                        mayaAccessibilityService6 = mayaAccessibilityService14;
                        i22 = 1;
                        i9 = i12 + (i22 == true ? 1 : 0);
                        i16 = 3;
                        i17 = i20;
                        i21 = i22;
                        if (i9 >= i16) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c4765iC2 = new C4765iC2(this, cs);
        Object obj3 = c4765iC2.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c4765iC2.b0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(MayaAccessibilityService mayaAccessibilityService, String str, String str2, String str3, CS cs) {
        C5014jC2 c5014jC2;
        int i;
        String str4;
        Object obj;
        MayaAccessibilityService mayaAccessibilityService2;
        String str5;
        C9014zC2 c9014zC2;
        String str6;
        String str7;
        Object rk1;
        String str8;
        EnumC7579tT enumC7579tT;
        MayaAccessibilityService mayaAccessibilityService3;
        String str9;
        String str10;
        C9014zC2 c9014zC22;
        String str11;
        int i2;
        C9014zC2 c9014zC23;
        String str12;
        String str13;
        String str14;
        String str15;
        EnumC9206zy2 enumC9206zy2;
        if (cs instanceof C5014jC2) {
            c5014jC2 = (C5014jC2) cs;
            int i3 = c5014jC2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5014jC2.X = i3 - Integer.MIN_VALUE;
                Object obj2 = c5014jC2.V;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c5014jC2.X;
                if (i != 0) {
                    LX2.c(obj2);
                    LV lv = AbstractC7349sY.b;
                    C5265kC2 c5265kC2 = new C5265kC2(this, str, null);
                    c5014jC2.Q = this;
                    c5014jC2.R = mayaAccessibilityService;
                    c5014jC2.S = str;
                    c5014jC2.T = str2;
                    c5014jC2.U = str3;
                    c5014jC2.X = 1;
                    Object h = KX2.h(lv, c5265kC2, c5014jC2);
                    if (h == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    str4 = str;
                    obj = h;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    str5 = str3;
                    c9014zC2 = this;
                    str6 = str2;
                } else if (i == 1) {
                    String str16 = c5014jC2.U;
                    String str17 = c5014jC2.T;
                    String str18 = (String) c5014jC2.S;
                    MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c5014jC2.R;
                    C9014zC2 c9014zC24 = (C9014zC2) c5014jC2.Q;
                    LX2.c(obj2);
                    str5 = str16;
                    obj = obj2;
                    str4 = str18;
                    mayaAccessibilityService2 = mayaAccessibilityService4;
                    c9014zC2 = c9014zC24;
                    str6 = str17;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C9014zC2 c9014zC25 = (C9014zC2) c5014jC2.S;
                        str13 = (String) c5014jC2.R;
                        str12 = (String) c5014jC2.Q;
                        LX2.c(obj2);
                        c9014zC23 = c9014zC25;
                        enumC9206zy2 = (EnumC9206zy2) obj2;
                        c9014zC23.getClass();
                        if (enumC9206zy2 == null) {
                            return g(c9014zC23, enumC9206zy2, null, null, "message", null, null, 54);
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                        C1310Mp0.E(str12);
                        return new OB2(AbstractC1815Rl1.g("Message sent to ", str13, " on WhatsApp."), 4, str13);
                    }
                    String str19 = c5014jC2.U;
                    String str20 = c5014jC2.T;
                    str9 = (String) c5014jC2.S;
                    mayaAccessibilityService3 = (MayaAccessibilityService) c5014jC2.R;
                    C9014zC2 c9014zC26 = (C9014zC2) c5014jC2.Q;
                    LX2.c(obj2);
                    str10 = str20;
                    enumC7579tT = enumC7579tT2;
                    str8 = str19;
                    c9014zC22 = c9014zC26;
                    str11 = (String) obj2;
                    i2 = 0;
                    if (str11 != null) {
                        List list = C7407sm1.a;
                        i2 = C7407sm1.a(str11, SK.E(TK.m(str9, str10)), str9, false, H30.N);
                    }
                    if (i2 == 1) {
                        if (c9014zC22.m(mayaAccessibilityService3)) {
                            AccessibilityNodeInfo e2 = AbstractC8452wx2.e(c9014zC22, ":id/entry", mayaAccessibilityService3);
                            if (e2 == null) {
                                e2 = mayaAccessibilityService3.r();
                            }
                            if (e2 != null) {
                                MayaAccessibilityService.Q(e2, "");
                            }
                        }
                        File file = W5.a;
                        if (i2 != 0) {
                            if (i2 == 1) {
                                str15 = "SAME";
                            } else if (i2 == 2) {
                                str15 = "ALIAS";
                            } else {
                                if (i2 != 3) {
                                    throw null;
                                }
                                str15 = "WRONG";
                            }
                            str14 = str15.toLowerCase(Locale.ROOT);
                        } else {
                            str14 = "no_title";
                        }
                        W5.c("WA quick backed-out verdict=".concat(str14));
                        try {
                            mayaAccessibilityService3.performGlobalAction(1);
                            return null;
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                    W5.c("WA quick hit");
                    c5014jC2.Q = str8;
                    c5014jC2.R = str11;
                    c5014jC2.S = c9014zC22;
                    c5014jC2.T = null;
                    c5014jC2.U = null;
                    c5014jC2.X = 3;
                    Enum U = c9014zC22.U(mayaAccessibilityService3, str8, 4000L, true, c5014jC2);
                    if (U == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC23 = c9014zC22;
                    str12 = str8;
                    str13 = str11;
                    obj2 = U;
                    enumC9206zy2 = (EnumC9206zy2) obj2;
                    c9014zC23.getClass();
                    if (enumC9206zy2 == null) {
                    }
                }
                str7 = (String) obj;
                if (str7 != null) {
                    W5.c("WA quick miss");
                    return null;
                }
                try {
                    c9014zC2.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/" + str7 + "?text=" + Uri.encode(str5))).setPackage(c9014zC2.k()).addFlags(335544320));
                    rk1 = C0589Fq2.a;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (!(!(rk1 instanceof RK1))) {
                    W5.c("WA quick no-open");
                    return null;
                }
                VB2 vb2 = new VB2(c9014zC2, mayaAccessibilityService2, 14);
                c5014jC2.Q = c9014zC2;
                c5014jC2.R = mayaAccessibilityService2;
                c5014jC2.S = str4;
                c5014jC2.T = str6;
                c5014jC2.U = str5;
                c5014jC2.X = 2;
                MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.U;
                C9014zC2 c9014zC27 = c9014zC2;
                String str21 = str6;
                str8 = str5;
                String str22 = str4;
                enumC7579tT = enumC7579tT2;
                Object a0 = mayaAccessibilityService2.a0(5000L, 250L, vb2, c5014jC2);
                if (a0 == enumC7579tT) {
                    return enumC7579tT;
                }
                mayaAccessibilityService3 = mayaAccessibilityService2;
                str9 = str22;
                str10 = str21;
                obj2 = a0;
                c9014zC22 = c9014zC27;
                str11 = (String) obj2;
                i2 = 0;
                if (str11 != null) {
                }
                if (i2 == 1) {
                }
            }
        }
        c5014jC2 = new C5014jC2(this, cs);
        Object obj22 = c5014jC2.V;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i = c5014jC2.X;
        if (i != 0) {
        }
        str7 = (String) obj;
        if (str7 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(String str, CS cs) {
        C5515lC2 c5515lC2;
        int i;
        String str2;
        Object a;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService;
        C9014zC2 c9014zC22;
        MayaAccessibilityService mayaAccessibilityService2;
        String str3;
        PB2 pb2;
        String str4;
        C9014zC2 c9014zC23;
        String str5;
        if (cs instanceof C5515lC2) {
            c5515lC2 = (C5515lC2) cs;
            int i2 = c5515lC2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5515lC2.V = i2 - Integer.MIN_VALUE;
                Object obj = c5515lC2.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5515lC2.V;
                EnumC8956yy2 enumC8956yy2 = EnumC8956yy2.Q;
                if (i != 0) {
                    LX2.c(obj);
                    c5515lC2.Q = this;
                    str2 = str;
                    c5515lC2.R = str2;
                    c5515lC2.V = 1;
                    a = C3707e.a.a(2500L, c5515lC2);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC2 = this;
                } else if (i == 1) {
                    String str6 = (String) c5515lC2.R;
                    C9014zC2 c9014zC24 = c5515lC2.Q;
                    LX2.c(obj);
                    c9014zC2 = c9014zC24;
                    a = obj;
                    str2 = str6;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        String str7 = (String) c5515lC2.S;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c5515lC2.R;
                        C9014zC2 c9014zC25 = c5515lC2.Q;
                        LX2.c(obj);
                        c9014zC23 = c9014zC25;
                        str4 = str7;
                        String str8 = mayaAccessibilityService2.F().a;
                        return !AbstractC2396Xa2.p(str8) ? g(c9014zC23, EnumC9206zy2.READ_NOTHING, enumC8956yy2, str4, null, null, null, 56) : new OB2(AbstractC3830eU.k("Recent messages in chat with ", str4, ":\n", SK.R(SK.m0(30, AbstractC1564Pa2.S(str8)), "\n", null, null, null, 62)), 4, str4);
                    }
                    MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) c5515lC2.S;
                    String str9 = (String) c5515lC2.R;
                    c9014zC22 = c5515lC2.Q;
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    str3 = str9;
                    pb2 = (PB2) obj;
                    if (!(pb2 instanceof NB2)) {
                        return pb2;
                    }
                    OB2 ob2 = pb2 instanceof OB2 ? (OB2) pb2 : null;
                    if (ob2 != null && (str5 = ob2.b) != null) {
                        str3 = str5;
                    }
                    c5515lC2.Q = c9014zC22;
                    c5515lC2.R = mayaAccessibilityService2;
                    c5515lC2.S = str3;
                    c5515lC2.V = 3;
                    if (AbstractC4040fJ2.d(600L, c5515lC2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = str3;
                    c9014zC23 = c9014zC22;
                    String str82 = mayaAccessibilityService2.F().a;
                    if (!AbstractC2396Xa2.p(str82)) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    c9014zC2.getClass();
                    return X();
                }
                c5515lC2.Q = c9014zC2;
                c5515lC2.R = str2;
                c5515lC2.S = mayaAccessibilityService;
                c5515lC2.V = 2;
                Object u = u(c9014zC2, mayaAccessibilityService, str2, false, null, enumC8956yy2, c5515lC2, 28);
                if (u == enumC7579tT) {
                    return enumC7579tT;
                }
                c9014zC22 = c9014zC2;
                mayaAccessibilityService2 = mayaAccessibilityService;
                str3 = str2;
                obj = u;
                pb2 = (PB2) obj;
                if (!(pb2 instanceof NB2)) {
                }
            }
        }
        c5515lC2 = new C5515lC2(this, cs);
        Object obj2 = c5515lC2.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5515lC2.V;
        EnumC8956yy2 enumC8956yy22 = EnumC8956yy2.Q;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    public final AccessibilityNodeInfo I(MayaAccessibilityService mayaAccessibilityService) {
        Object obj;
        Object obj2;
        String obj3;
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/menuitem_search", mayaAccessibilityService);
        if (e2 != null) {
            return e2;
        }
        AccessibilityNodeInfo e3 = AbstractC8452wx2.e(this, ":id/my_search_bar_text_view", mayaAccessibilityService);
        if (e3 != null) {
            return e3;
        }
        AccessibilityNodeInfo e4 = AbstractC8452wx2.e(this, ":id/search_bar", mayaAccessibilityService);
        if (e4 != null) {
            return e4;
        }
        AccessibilityNodeInfo o = mayaAccessibilityService.o("Search");
        if (o != null) {
            return o;
        }
        int f2 = mayaAccessibilityService.K().f();
        Iterator it = mayaAccessibilityService.m("Search").iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
            if (!accessibilityNodeInfo.isEditable()) {
                CharSequence text = accessibilityNodeInfo.getText();
                String obj4 = (text == null || (obj3 = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj3).toString();
                if (obj4 == null) {
                    obj4 = "";
                }
                boolean z = true;
                if (!AbstractC2396Xa2.u(obj4, "Search", true) && !AbstractC2396Xa2.u(obj4, "Ask Meta AI", true)) {
                    z = false;
                }
                Rect d2 = MayaAccessibilityService.d(accessibilityNodeInfo);
                if (z && d2 != null && d2.height() > 0 && d2.top < f2 * 0.3f) {
                    break;
                }
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj2;
        if (accessibilityNodeInfo2 != null) {
            return accessibilityNodeInfo2;
        }
        Iterator it2 = mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 10)).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            Rect d3 = MayaAccessibilityService.d((AccessibilityNodeInfo) next);
            if (d3 != null && d3.height() > 0 && d3.top < f2 * 0.3f) {
                obj = next;
                break;
            }
        }
        return (AccessibilityNodeInfo) obj;
    }

    public final AccessibilityNodeInfo J(MayaAccessibilityService mayaAccessibilityService) {
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/search_input", mayaAccessibilityService);
        if (e2 != null) {
            return e2;
        }
        AccessibilityNodeInfo e3 = AbstractC8452wx2.e(this, ":id/search_src_text", mayaAccessibilityService);
        return e3 == null ? mayaAccessibilityService.r() : e3;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x024b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0094  */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0249 -> B:13:0x024c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum K(MayaAccessibilityService mayaAccessibilityService, String str, boolean z, boolean z2, CS cs) {
        C6015nC2 c6015nC2;
        C9014zC2 c9014zC2;
        int i;
        String str2;
        boolean z3;
        boolean z4;
        C6015nC2 c6015nC22;
        C9014zC2 c9014zC22;
        int i2;
        MayaAccessibilityService mayaAccessibilityService2;
        MayaAccessibilityService mayaAccessibilityService3;
        String str3;
        UG1 ug1;
        boolean z5;
        C9014zC2 c9014zC23;
        boolean z6;
        int i3;
        QB2 qb2;
        boolean z7;
        String str4;
        boolean z8;
        CharSequence charSequence;
        int i4;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        QB2 E;
        String str5;
        String str6;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        UG1 ug12;
        boolean z9;
        C9014zC2 c9014zC24;
        MayaAccessibilityService mayaAccessibilityService4;
        QB2 qb22;
        Object rk1;
        int i5;
        if (cs instanceof C6015nC2) {
            c6015nC2 = (C6015nC2) cs;
            int i6 = c6015nC2.b0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c6015nC2.b0 = i6 - Integer.MIN_VALUE;
                c9014zC2 = this;
                Object obj = c6015nC2.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6015nC2.b0;
                QB2 qb23 = QB2.N;
                int i7 = 4;
                int i8 = 1;
                if (i != 0) {
                    LX2.c(obj);
                    str2 = str;
                    z3 = z;
                    z4 = z2;
                    c6015nC22 = c6015nC2;
                    c9014zC22 = c9014zC2;
                    i2 = 1;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    if (i2 >= i7) {
                    }
                } else if (i == 1) {
                    i3 = c6015nC2.Y;
                    boolean z10 = c6015nC2.X;
                    boolean z11 = c6015nC2.W;
                    String str7 = c6015nC2.S;
                    MayaAccessibilityService mayaAccessibilityService5 = c6015nC2.R;
                    c9014zC22 = c6015nC2.Q;
                    LX2.c(obj);
                    z7 = z10;
                    z8 = z11;
                    str4 = str7;
                    i4 = 4;
                    c6015nC22 = c6015nC2;
                    mayaAccessibilityService2 = mayaAccessibilityService5;
                    i5 = 1;
                    z4 = z7;
                    i8 = i5;
                    i7 = i4;
                    z3 = z8;
                    i2 = i3 + i5;
                    str2 = str4;
                    if (i2 >= i7) {
                    }
                } else if (i == 2) {
                    i3 = c6015nC2.Y;
                    z6 = c6015nC2.X;
                    z9 = c6015nC2.W;
                    ug12 = c6015nC2.V;
                    accessibilityNodeInfo4 = c6015nC2.U;
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) c6015nC2.T;
                    str6 = c6015nC2.S;
                    mayaAccessibilityService4 = c6015nC2.R;
                    c9014zC24 = c6015nC2.Q;
                    LX2.c(obj);
                    qb22 = (QB2) obj;
                    if (qb22 == qb23) {
                    }
                } else if (i == 3) {
                    i3 = c6015nC2.Y;
                    z6 = c6015nC2.X;
                    z5 = c6015nC2.W;
                    ug1 = (UG1) c6015nC2.T;
                    str3 = c6015nC2.S;
                    mayaAccessibilityService3 = c6015nC2.R;
                    c9014zC23 = c6015nC2.Q;
                    LX2.c(obj);
                    qb2 = (QB2) obj;
                    if (qb2 == qb23) {
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c6015nC2.Y;
                    boolean z12 = c6015nC2.X;
                    z8 = c6015nC2.W;
                    str4 = c6015nC2.S;
                    MayaAccessibilityService mayaAccessibilityService6 = c6015nC2.R;
                    c9014zC22 = c6015nC2.Q;
                    LX2.c(obj);
                    z7 = z12;
                    i4 = 4;
                    i5 = 1;
                    MayaAccessibilityService mayaAccessibilityService7 = mayaAccessibilityService6;
                    c6015nC22 = c6015nC2;
                    mayaAccessibilityService2 = mayaAccessibilityService7;
                    z4 = z7;
                    i8 = i5;
                    i7 = i4;
                    z3 = z8;
                    i2 = i3 + i5;
                    str2 = str4;
                    if (i2 >= i7) {
                        return c9014zC22.E(mayaAccessibilityService2, str2, z3, z4);
                    }
                    QB2 E2 = c9014zC22.E(mayaAccessibilityService2, str2, z3, z4);
                    if (E2 != qb23) {
                        return E2;
                    }
                    accessibilityNodeInfo3 = c9014zC22.C(mayaAccessibilityService2, str2, z4);
                    if (accessibilityNodeInfo3 == null) {
                        i("select try=" + i2 + " row gone");
                        c6015nC22.Q = c9014zC22;
                        c6015nC22.R = mayaAccessibilityService2;
                        c6015nC22.S = str2;
                        c6015nC22.W = z3;
                        c6015nC22.X = z4;
                        c6015nC22.Y = i2;
                        c6015nC22.b0 = i8;
                        if (AbstractC4040fJ2.d(500L, c6015nC22) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        int i9 = i2;
                        MayaAccessibilityService mayaAccessibilityService8 = mayaAccessibilityService2;
                        C6015nC2 c6015nC23 = c6015nC22;
                        String str8 = str2;
                        i3 = i9;
                        z7 = z4;
                        z8 = z3;
                        str4 = str8;
                        i4 = i7;
                        c6015nC22 = c6015nC23;
                        mayaAccessibilityService2 = mayaAccessibilityService8;
                        i5 = i8;
                        z4 = z7;
                        i8 = i5;
                        i7 = i4;
                        z3 = z8;
                        i2 = i3 + i5;
                        str2 = str4;
                        if (i2 >= i7) {
                        }
                    } else {
                        accessibilityNodeInfo4 = Z(mayaAccessibilityService2, accessibilityNodeInfo3);
                        ?? obj2 = new Object();
                        obj2.N = "";
                        if (accessibilityNodeInfo4 != null) {
                            try {
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            rk1 = Boolean.valueOf(accessibilityNodeInfo4.performAction(16));
                            Object obj3 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                                rk1 = obj3;
                            }
                            if (((Boolean) rk1).booleanValue()) {
                                obj2.N = "row-click";
                                c6015nC22.Q = c9014zC22;
                                c6015nC22.R = mayaAccessibilityService2;
                                c6015nC22.S = str2;
                                c6015nC22.T = accessibilityNodeInfo3;
                                c6015nC22.U = accessibilityNodeInfo4;
                                c6015nC22.V = obj2;
                                c6015nC22.W = z3;
                                c6015nC22.X = z4;
                                c6015nC22.Y = i2;
                                c6015nC22.b0 = 2;
                                obj = c9014zC22.b(mayaAccessibilityService2, str2, z3, z4, c6015nC22);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                boolean z13 = z3;
                                mayaAccessibilityService4 = mayaAccessibilityService2;
                                c6015nC2 = c6015nC22;
                                z6 = z4;
                                c9014zC24 = c9014zC22;
                                ug12 = obj2;
                                str6 = str2;
                                i3 = i2;
                                z9 = z13;
                                qb22 = (QB2) obj;
                                if (qb22 == qb23) {
                                    String str9 = (String) ug12.N;
                                    c9014zC24.getClass();
                                    M(i3, str9, qb22);
                                    return qb22;
                                }
                                accessibilityNodeInfo2 = accessibilityNodeInfo4;
                                ug1 = ug12;
                                z5 = z9;
                                c9014zC23 = c9014zC24;
                                String str10 = str6;
                                mayaAccessibilityService3 = mayaAccessibilityService4;
                                accessibilityNodeInfo = accessibilityNodeInfo3;
                                str3 = str10;
                                E = c9014zC23.E(mayaAccessibilityService3, str3, z5, z6);
                                if (E != qb23) {
                                    CharSequence charSequence2 = (CharSequence) ug1.N;
                                    if (charSequence2.length() == 0) {
                                        charSequence2 = "late";
                                    }
                                    M(i3, (String) charSequence2, E);
                                    return E;
                                }
                                AccessibilityNodeInfo C = c9014zC23.C(mayaAccessibilityService3, str3, z6);
                                if (C != null) {
                                    accessibilityNodeInfo = C;
                                }
                                if (mayaAccessibilityService3.W(accessibilityNodeInfo) || (accessibilityNodeInfo2 != null && mayaAccessibilityService3.W(accessibilityNodeInfo2))) {
                                    if (((CharSequence) ug1.N).length() == 0) {
                                        str5 = "gesture";
                                    } else {
                                        str5 = ug1.N + "+gesture";
                                    }
                                    ug1.N = str5;
                                    c6015nC2.Q = c9014zC23;
                                    c6015nC2.R = mayaAccessibilityService3;
                                    c6015nC2.S = str3;
                                    c6015nC2.T = ug1;
                                    c6015nC2.U = null;
                                    c6015nC2.V = null;
                                    c6015nC2.W = z5;
                                    c6015nC2.X = z6;
                                    c6015nC2.Y = i3;
                                    c6015nC2.b0 = 3;
                                    obj = c9014zC23.b(mayaAccessibilityService3, str3, z5, z6, c6015nC2);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    qb2 = (QB2) obj;
                                    if (qb2 == qb23) {
                                        String str11 = (String) ug1.N;
                                        c9014zC23.getClass();
                                        M(i3, str11, qb2);
                                        return qb2;
                                    }
                                    z7 = z6;
                                    mayaAccessibilityService6 = mayaAccessibilityService3;
                                    str4 = str3;
                                    z8 = z5;
                                    c9014zC22 = c9014zC23;
                                    charSequence = (CharSequence) ug1.N;
                                    if (charSequence.length() == 0) {
                                        charSequence = "refused";
                                    }
                                    c9014zC22.getClass();
                                    M(i3, (String) charSequence, qb23);
                                    c6015nC2.Q = c9014zC22;
                                    c6015nC2.R = mayaAccessibilityService6;
                                    c6015nC2.S = str4;
                                    c6015nC2.T = null;
                                    c6015nC2.U = null;
                                    c6015nC2.V = null;
                                    c6015nC2.W = z8;
                                    c6015nC2.X = z7;
                                    c6015nC2.Y = i3;
                                    i4 = 4;
                                    c6015nC2.b0 = 4;
                                    if (AbstractC4040fJ2.d(500L, c6015nC2) == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    i5 = 1;
                                    MayaAccessibilityService mayaAccessibilityService72 = mayaAccessibilityService6;
                                    c6015nC22 = c6015nC2;
                                    mayaAccessibilityService2 = mayaAccessibilityService72;
                                    z4 = z7;
                                    i8 = i5;
                                    i7 = i4;
                                    z3 = z8;
                                    i2 = i3 + i5;
                                    str2 = str4;
                                    if (i2 >= i7) {
                                    }
                                } else {
                                    z7 = z6;
                                    mayaAccessibilityService6 = mayaAccessibilityService3;
                                    str4 = str3;
                                    z8 = z5;
                                    c9014zC22 = c9014zC23;
                                    charSequence = (CharSequence) ug1.N;
                                    if (charSequence.length() == 0) {
                                    }
                                    c9014zC22.getClass();
                                    M(i3, (String) charSequence, qb23);
                                    c6015nC2.Q = c9014zC22;
                                    c6015nC2.R = mayaAccessibilityService6;
                                    c6015nC2.S = str4;
                                    c6015nC2.T = null;
                                    c6015nC2.U = null;
                                    c6015nC2.V = null;
                                    c6015nC2.W = z8;
                                    c6015nC2.X = z7;
                                    c6015nC2.Y = i3;
                                    i4 = 4;
                                    c6015nC2.b0 = 4;
                                    if (AbstractC4040fJ2.d(500L, c6015nC2) == enumC7579tT) {
                                    }
                                    i5 = 1;
                                    MayaAccessibilityService mayaAccessibilityService722 = mayaAccessibilityService6;
                                    c6015nC22 = c6015nC2;
                                    mayaAccessibilityService2 = mayaAccessibilityService722;
                                    z4 = z7;
                                    i8 = i5;
                                    i7 = i4;
                                    z3 = z8;
                                    i2 = i3 + i5;
                                    str2 = str4;
                                    if (i2 >= i7) {
                                    }
                                }
                            }
                        }
                        accessibilityNodeInfo2 = accessibilityNodeInfo4;
                        ug1 = obj2;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        c6015nC2 = c6015nC22;
                        z6 = z4;
                        str3 = str2;
                        i3 = i2;
                        c9014zC23 = c9014zC22;
                        z5 = z3;
                        accessibilityNodeInfo = accessibilityNodeInfo3;
                        E = c9014zC23.E(mayaAccessibilityService3, str3, z5, z6);
                        if (E != qb23) {
                        }
                    }
                }
            }
        }
        c9014zC2 = this;
        c6015nC2 = new C6015nC2(c9014zC2, cs);
        Object obj4 = c6015nC2.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6015nC2.b0;
        QB2 qb232 = QB2.N;
        int i72 = 4;
        int i82 = 1;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x007f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x019d -> B:14:0x019f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object L(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        C6265oC2 c6265oC2;
        int i;
        MayaAccessibilityService mayaAccessibilityService2;
        C9014zC2 c9014zC2;
        C9014zC2 c9014zC22;
        int i2;
        MayaAccessibilityService mayaAccessibilityService3;
        C9014zC2 c9014zC23;
        MayaAccessibilityService mayaAccessibilityService4;
        String str;
        MayaAccessibilityService mayaAccessibilityService5;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        Object rk1;
        if (cs instanceof C6265oC2) {
            c6265oC2 = (C6265oC2) cs;
            int i3 = c6265oC2.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6265oC2.Y = i3 - Integer.MIN_VALUE;
                Object obj = c6265oC2.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6265oC2.Y;
                int i4 = 2;
                if (i != 0) {
                    LX2.c(obj);
                    c6265oC2.Q = this;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    c6265oC2.R = mayaAccessibilityService2;
                    c6265oC2.Y = 1;
                    if (AbstractC4040fJ2.d(700L, c6265oC2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC2 = this;
                } else if (i == 1) {
                    MayaAccessibilityService mayaAccessibilityService6 = c6265oC2.R;
                    c9014zC2 = c6265oC2.Q;
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService6;
                } else if (i == 2) {
                    i2 = c6265oC2.V;
                    MayaAccessibilityService mayaAccessibilityService7 = c6265oC2.R;
                    c9014zC22 = c6265oC2.Q;
                    LX2.c(obj);
                    mayaAccessibilityService5 = mayaAccessibilityService7;
                    i2++;
                    mayaAccessibilityService3 = mayaAccessibilityService5;
                    i4 = 2;
                    if (i2 >= 4) {
                    }
                } else if (i == 3) {
                    i2 = c6265oC2.V;
                    str = c6265oC2.U;
                    accessibilityNodeInfo3 = c6265oC2.T;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) c6265oC2.S;
                    mayaAccessibilityService3 = c6265oC2.R;
                    c9014zC22 = c6265oC2.Q;
                    LX2.c(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                } else if (i == 4) {
                    i2 = c6265oC2.V;
                    str = (String) c6265oC2.S;
                    mayaAccessibilityService4 = c6265oC2.R;
                    c9014zC23 = c6265oC2.Q;
                    LX2.c(obj);
                    if (((Boolean) obj).booleanValue()) {
                    }
                    if (str == null) {
                    }
                    c9014zC23.getClass();
                    d0(str, i2, false);
                    c6265oC2.Q = c9014zC23;
                    c6265oC2.R = mayaAccessibilityService4;
                    c6265oC2.S = null;
                    c6265oC2.T = null;
                    c6265oC2.U = null;
                    c6265oC2.V = i2;
                    c6265oC2.Y = 5;
                    if (AbstractC4040fJ2.d(500L, c6265oC2) != enumC7579tT) {
                    }
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = c6265oC2.V;
                    mayaAccessibilityService5 = c6265oC2.R;
                    C9014zC2 c9014zC24 = c6265oC2.Q;
                    LX2.c(obj);
                    c9014zC22 = c9014zC24;
                    i2++;
                    mayaAccessibilityService3 = mayaAccessibilityService5;
                    i4 = 2;
                    if (i2 >= 4) {
                        return Boolean.FALSE;
                    }
                    if (c9014zC22.a0(mayaAccessibilityService3)) {
                        return Boolean.TRUE;
                    }
                    accessibilityNodeInfo = c9014zC22.Y(mayaAccessibilityService3);
                    if (accessibilityNodeInfo != null) {
                        accessibilityNodeInfo3 = Z(mayaAccessibilityService3, accessibilityNodeInfo);
                        if (accessibilityNodeInfo3 != null) {
                            try {
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            rk1 = Boolean.valueOf(accessibilityNodeInfo3.performAction(16));
                            Object obj2 = Boolean.FALSE;
                            if (rk1 instanceof RK1) {
                                rk1 = obj2;
                            }
                            if (((Boolean) rk1).booleanValue()) {
                                c6265oC2.Q = c9014zC22;
                                c6265oC2.R = mayaAccessibilityService3;
                                c6265oC2.S = accessibilityNodeInfo;
                                c6265oC2.T = accessibilityNodeInfo3;
                                str = "row-click";
                                c6265oC2.U = "row-click";
                                c6265oC2.V = i2;
                                c6265oC2.Y = 3;
                                obj = c9014zC22.c(mayaAccessibilityService3, c6265oC2);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                if (!((Boolean) obj).booleanValue()) {
                                    c9014zC22.getClass();
                                    d0(str, i2, true);
                                    return Boolean.TRUE;
                                }
                                accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                mayaAccessibilityService4 = mayaAccessibilityService3;
                                AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo;
                                c9014zC23 = c9014zC22;
                                if (c9014zC23.a0(mayaAccessibilityService4)) {
                                    if (str == null) {
                                        str = "late";
                                    }
                                    d0(str, i2, true);
                                    return Boolean.TRUE;
                                }
                                AccessibilityNodeInfo Y = c9014zC23.Y(mayaAccessibilityService4);
                                if (Y != null) {
                                    accessibilityNodeInfo4 = Y;
                                }
                                if (mayaAccessibilityService4.W(accessibilityNodeInfo4) || (accessibilityNodeInfo2 != null && mayaAccessibilityService4.W(accessibilityNodeInfo2))) {
                                    if (str == null || (str2 = str.concat("+")) == null) {
                                        str2 = "";
                                    }
                                    str = str2.concat("gesture");
                                    c6265oC2.Q = c9014zC23;
                                    c6265oC2.R = mayaAccessibilityService4;
                                    c6265oC2.S = str;
                                    c6265oC2.T = null;
                                    c6265oC2.U = null;
                                    c6265oC2.V = i2;
                                    c6265oC2.Y = 4;
                                    obj = c9014zC23.c(mayaAccessibilityService4, c6265oC2);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    if (((Boolean) obj).booleanValue()) {
                                        c9014zC23.getClass();
                                        d0(str, i2, true);
                                        return Boolean.TRUE;
                                    }
                                }
                                if (str == null) {
                                    str = "refused";
                                }
                                c9014zC23.getClass();
                                d0(str, i2, false);
                                c6265oC2.Q = c9014zC23;
                                c6265oC2.R = mayaAccessibilityService4;
                                c6265oC2.S = null;
                                c6265oC2.T = null;
                                c6265oC2.U = null;
                                c6265oC2.V = i2;
                                c6265oC2.Y = 5;
                                if (AbstractC4040fJ2.d(500L, c6265oC2) != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                mayaAccessibilityService5 = mayaAccessibilityService4;
                                c9014zC24 = c9014zC23;
                                c9014zC22 = c9014zC24;
                                i2++;
                                mayaAccessibilityService3 = mayaAccessibilityService5;
                                i4 = 2;
                                if (i2 >= 4) {
                                }
                            }
                        }
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        str = null;
                        mayaAccessibilityService4 = mayaAccessibilityService3;
                        AccessibilityNodeInfo accessibilityNodeInfo42 = accessibilityNodeInfo;
                        c9014zC23 = c9014zC22;
                        if (c9014zC23.a0(mayaAccessibilityService4)) {
                        }
                    } else {
                        File file = W5.a;
                        AbstractC8195vw.u("WA status tap try=", i2, " row gone");
                        c6265oC2.Q = c9014zC22;
                        c6265oC2.R = mayaAccessibilityService3;
                        c6265oC2.V = i2;
                        c6265oC2.Y = i4;
                        if (AbstractC4040fJ2.d(500L, c6265oC2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService5 = mayaAccessibilityService3;
                        i2++;
                        mayaAccessibilityService3 = mayaAccessibilityService5;
                        i4 = 2;
                        if (i2 >= 4) {
                        }
                    }
                }
                c9014zC22 = c9014zC2;
                i2 = 1;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                if (i2 >= 4) {
                }
            }
        }
        c6265oC2 = new C6265oC2(this, cs);
        Object obj3 = c6265oC2.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6265oC2.Y;
        int i42 = 2;
        if (i != 0) {
        }
        c9014zC22 = c9014zC2;
        i2 = 1;
        mayaAccessibilityService3 = mayaAccessibilityService2;
        if (i2 >= 4) {
        }
    }

    public final AccessibilityNodeInfo N(MayaAccessibilityService mayaAccessibilityService) {
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/send", mayaAccessibilityService);
        if (e2 != null && !o(e2)) {
            return e2;
        }
        AccessibilityNodeInfo e3 = AbstractC8452wx2.e(this, ":id/send_container", mayaAccessibilityService);
        if (e3 != null && !o(e3) && !l(this, e3, 0)) {
            return e3;
        }
        AccessibilityNodeInfo o = mayaAccessibilityService.o("Send");
        if (o == null || o(o)) {
            return null;
        }
        return o;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0f79  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0fce  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0c7b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0cb4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0cb7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x1036  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0f6b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0ed9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0ece  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0dbb  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0e00  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1045 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0e5c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0e64  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0ea9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0e61  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0ebb  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0b46  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x104d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0b79  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0b39  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0afe  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x1053  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x10d5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x1091  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x092a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x1098  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0a72  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x1101  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x10a7  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0987  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x10b2  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0a1a  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x09fd  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x104f  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x07b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x1038  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x100c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0d36  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0ecc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0ed7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0f02  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0f3f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0bb8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0c10  */
    /* JADX WARN: Type inference failed for: r1v128 */
    /* JADX WARN: Type inference failed for: r1v129, types: [int] */
    /* JADX WARN: Type inference failed for: r1v211 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x0cb7 -> B:80:0x0f54). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:185:0x0e8e -> B:59:0x0e9c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(String str, Uri uri, String str2, String str3, boolean z, CS cs) {
        C6515pC2 c6515pC2;
        int i;
        String str4;
        Uri uri2;
        String str5;
        String str6;
        boolean z2;
        Object W;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService;
        Intent intent;
        Object a0;
        boolean z3;
        int i2;
        String str7;
        MayaAccessibilityService mayaAccessibilityService2;
        String str8;
        boolean booleanValue;
        long j;
        long j2;
        Object a02;
        int i3;
        boolean z4;
        MayaAccessibilityService mayaAccessibilityService3;
        String str9;
        String str10;
        C9014zC2 c9014zC22;
        Boolean bool;
        String z5;
        Object x;
        C9014zC2 c9014zC23;
        String str11;
        boolean z6;
        String str12;
        int i4;
        int i5;
        MayaAccessibilityService mayaAccessibilityService4;
        AccessibilityNodeInfo accessibilityNodeInfo;
        List o;
        int i6;
        int i7;
        String str13;
        C9014zC2 c9014zC24;
        String str14;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str15;
        String str16;
        String str17;
        AbstractC7601tY1 abstractC7601tY1;
        C6515pC2 c6515pC22;
        int i8;
        RB2 rb2;
        boolean z7;
        int i9;
        int i10;
        String str18;
        int i11;
        String str19;
        AbstractC7601tY1 abstractC7601tY12;
        C9014zC2 c9014zC25;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        String str20;
        String str21;
        int i12;
        int i13;
        String str22;
        AbstractC7601tY1 abstractC7601tY13;
        C9014zC2 c9014zC26;
        MayaAccessibilityService mayaAccessibilityService5;
        String str23;
        String str24;
        boolean z8;
        List list;
        int i14;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        int i15;
        EnumC7579tT enumC7579tT;
        int i16;
        int i17;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        MayaAccessibilityService mayaAccessibilityService6;
        AbstractC7601tY1 abstractC7601tY14;
        String str25;
        int i18;
        AbstractC7601tY1 abstractC7601tY15;
        List list2;
        int i19;
        AccessibilityNodeInfo accessibilityNodeInfo6;
        int i20;
        String str26;
        String str27;
        MayaAccessibilityService mayaAccessibilityService7;
        boolean z9;
        String str28;
        AbstractC7601tY1 abstractC7601tY16;
        String str29;
        boolean z10;
        String str30;
        String str31;
        EnumC7579tT enumC7579tT2;
        MayaAccessibilityService mayaAccessibilityService8;
        String str32;
        String str33;
        C9014zC2 c9014zC27;
        String str34;
        AbstractC7601tY1 y;
        int i21;
        List list3;
        int i22;
        MayaAccessibilityService mayaAccessibilityService9;
        boolean z11;
        int i23;
        C9014zC2 c9014zC28;
        AbstractC7601tY1 abstractC7601tY17;
        int ordinal;
        String str35;
        int i24;
        int i25;
        int i26;
        int c2;
        String str36;
        MayaAccessibilityService mayaAccessibilityService10;
        String str37;
        String str38;
        C9014zC2 c9014zC29;
        int i27;
        C6515pC2 c6515pC23;
        SG1 sg1;
        int i28;
        int i29;
        int i30;
        String str39;
        int i31;
        int i32;
        int i33;
        SG1 sg12;
        int i34;
        RB2 rb22;
        String str40;
        String str41;
        int i35;
        int i36;
        RB2 rb23;
        int i37;
        String str42;
        String str43;
        int i38;
        int i39;
        int i40;
        RB2 rb24;
        SG1 sg13;
        AccessibilityNodeInfo accessibilityNodeInfo7;
        C9014zC2 c9014zC210;
        C9014zC2 c9014zC211;
        C9014zC2 c9014zC212;
        SG1 sg14;
        int i41;
        int i42;
        RB2 rb25;
        ?? booleanValue2;
        int i43;
        C9014zC2 c9014zC213;
        int i44;
        int i45;
        String str44;
        RB2 rb26;
        int i46;
        SG1 sg15;
        int i47;
        MayaAccessibilityService mayaAccessibilityService11;
        int i48;
        int i49;
        int i50;
        int i51;
        int i52;
        boolean z12;
        int i53;
        MayaAccessibilityService mayaAccessibilityService12;
        Object a03;
        String str45;
        int i54;
        C6515pC2 c6515pC24;
        C9014zC2 c9014zC214;
        String str46;
        SG1 sg16;
        RB2 rb27;
        String str47;
        SG1 sg17;
        int i55;
        String str48;
        boolean z13;
        boolean z14;
        if (cs instanceof C6515pC2) {
            c6515pC2 = (C6515pC2) cs;
            int i56 = c6515pC2.h0;
            if ((i56 & Integer.MIN_VALUE) != 0) {
                c6515pC2.h0 = i56 - Integer.MIN_VALUE;
                Object obj = c6515pC2.f0;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                i = c6515pC2.h0;
                RB2 rb28 = RB2.P;
                String str49 = "";
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        c6515pC2.Q = this;
                        str4 = str;
                        c6515pC2.R = str4;
                        uri2 = uri;
                        c6515pC2.S = uri2;
                        str5 = str2;
                        c6515pC2.T = str5;
                        str6 = str3;
                        c6515pC2.U = str6;
                        z2 = z;
                        c6515pC2.Y = z2;
                        c6515pC2.h0 = 1;
                        W = W(c6515pC2);
                        if (W == enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        c9014zC2 = this;
                        mayaAccessibilityService = (MayaAccessibilityService) W;
                        if (mayaAccessibilityService != null) {
                            c9014zC2.getClass();
                            return X();
                        }
                        if (!c9014zC2.p()) {
                            return g(c9014zC2, EnumC9206zy2.NOT_INSTALLED, null, null, "file", null, null, 54);
                        }
                        intent = new Intent("android.intent.action.SEND");
                        if (AbstractC2396Xa2.p(str5)) {
                            str5 = "*/*";
                        }
                        intent.setType(str5);
                        intent.putExtra("android.intent.extra.STREAM", uri2);
                        intent.setPackage(c9014zC2.k());
                        intent.addFlags(268435457);
                        Exception P = P(c9014zC2, mayaAccessibilityService, intent);
                        if (P != null) {
                            return new NB2(AbstractC1815Rl1.g("WhatsApp ka share khul nahi paya (", P.getMessage(), ") — file bheji NAHI."), false, false, false, null, null, 62);
                        }
                        VB2 vb2 = new VB2(c9014zC2, mayaAccessibilityService, 17);
                        c6515pC2.Q = c9014zC2;
                        c6515pC2.R = str4;
                        c6515pC2.S = str6;
                        c6515pC2.T = mayaAccessibilityService;
                        c6515pC2.U = intent;
                        c6515pC2.Y = z2;
                        c6515pC2.Z = 0;
                        c6515pC2.h0 = 2;
                        a0 = mayaAccessibilityService.a0(4000L, 250L, vb2, c6515pC2);
                        if (a0 == enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        z3 = z2;
                        i2 = 0;
                        str7 = str6;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        str8 = str4;
                        obj = a0;
                        Boolean bool2 = (Boolean) obj;
                        booleanValue = bool2 == null ? bool2.booleanValue() : false;
                        if (booleanValue) {
                            P(c9014zC2, mayaAccessibilityService2, intent);
                            VB2 vb22 = new VB2(c9014zC2, mayaAccessibilityService2, 15);
                            c6515pC2.Q = c9014zC2;
                            c6515pC2.R = str8;
                            c6515pC2.S = str7;
                            c6515pC2.T = mayaAccessibilityService2;
                            c6515pC2.U = null;
                            c6515pC2.Y = z3;
                            c6515pC2.Z = 1;
                            c6515pC2.h0 = 3;
                            j2 = 6000;
                            a02 = mayaAccessibilityService2.a0(6000L, 250L, vb22, c6515pC2);
                            if (a02 == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            i3 = 1;
                            Boolean bool3 = (Boolean) a02;
                            booleanValue = bool3 == null ? bool3.booleanValue() : false;
                            j = j2;
                            i2 = i3;
                            String str50 = "picker front=" + booleanValue + " relaunched=" + (i2 != 0);
                            c9014zC2.getClass();
                            i(str50);
                            if (!booleanValue) {
                                return new NB2("WhatsApp ka share screen saamne aaya hi nahi (screen pe kuch aur khula hai ya phone lock hai) — file bheji NAHI. Phone unlock karke dobara bolo.", false, false, false, null, null, 62);
                            }
                            YD0 yd0 = new YD0(mayaAccessibilityService2, c9014zC2, System.currentTimeMillis(), 2);
                            c6515pC2.Q = c9014zC2;
                            c6515pC2.R = str8;
                            c6515pC2.S = str7;
                            c6515pC2.T = mayaAccessibilityService2;
                            c6515pC2.U = null;
                            c6515pC2.Y = z3;
                            c6515pC2.h0 = 4;
                            obj = mayaAccessibilityService2.a0(9000L, 250L, yd0, c6515pC2);
                            if (obj == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            z4 = z3;
                            mayaAccessibilityService3 = mayaAccessibilityService2;
                            str9 = str7;
                            str10 = str8;
                            c9014zC22 = c9014zC2;
                            bool = (Boolean) obj;
                            if (bool == null ? bool.booleanValue() : false) {
                                boolean b = TX2.b(mayaAccessibilityService3.J(), c9014zC22.k());
                                AccessibilityNodeInfo e2 = AbstractC8452wx2.e(c9014zC22, ":id/menuitem_search", mayaAccessibilityService3);
                                if (e2 == null) {
                                    e2 = mayaAccessibilityService3.o("Search");
                                }
                                i("picker missing front=" + b + " search=" + (e2 != null));
                                return new NB2("WhatsApp khul gaya par 'Send to' wali list nahi aayi — file bheji NAHI. Thodi der baad dobara bolo.", false, false, false, null, null, 62);
                            }
                            c6515pC2.Q = c9014zC22;
                            c6515pC2.R = str10;
                            c6515pC2.S = str9;
                            c6515pC2.T = mayaAccessibilityService3;
                            c6515pC2.Y = z4;
                            c6515pC2.h0 = 5;
                            if (AbstractC4040fJ2.d(700L, c6515pC2) == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            boolean z15 = !c9014zC22.B(mayaAccessibilityService3).isEmpty();
                            i("picker ready rows=" + c9014zC22.A(mayaAccessibilityService3, z15).size() + " by_id=" + z15);
                            int i57 = mayaAccessibilityService3.q(c9014zC22.k().concat(":id/send")) == null ? 1 : 0;
                            z5 = c9014zC22.z(mayaAccessibilityService3);
                            if (z5 != null) {
                                if (!(!AbstractC2396Xa2.p(z5))) {
                                    z5 = null;
                                }
                                if (z5 != null) {
                                    i("picker preselected entries=" + AbstractC8856yZ2.a(z5).size());
                                    c6515pC2.Q = null;
                                    c6515pC2.R = null;
                                    c6515pC2.S = null;
                                    c6515pC2.T = null;
                                    c6515pC2.h0 = 6;
                                    if (c9014zC22.q(mayaAccessibilityService3, c6515pC2) == enumC7579tT3) {
                                        return enumC7579tT3;
                                    }
                                    return new NB2("WhatsApp ki share list me pehle se koi select tha — wapas aa gayi, file kisi ko bheji NAHI. Dobara bolo.", false, false, false, null, null, 62);
                                }
                            }
                            c6515pC2.Q = c9014zC22;
                            c6515pC2.R = str10;
                            c6515pC2.S = str9;
                            c6515pC2.T = mayaAccessibilityService3;
                            c6515pC2.Y = z4;
                            c6515pC2.Z = z15 ? 1 : 0;
                            c6515pC2.a0 = i57;
                            c6515pC2.h0 = 7;
                            x = c9014zC22.x(mayaAccessibilityService3, c6515pC2);
                            if (x != enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            c9014zC23 = c9014zC22;
                            str11 = str9;
                            z6 = z4;
                            str12 = str10;
                            MayaAccessibilityService mayaAccessibilityService13 = mayaAccessibilityService3;
                            i4 = z15 ? 1 : 0;
                            i5 = i57;
                            obj = x;
                            mayaAccessibilityService4 = mayaAccessibilityService13;
                            accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                            o = TK.o(str12);
                            if (z6) {
                                c6515pC2.Q = c9014zC23;
                                c6515pC2.R = str12;
                                c6515pC2.S = str11;
                                c6515pC2.T = mayaAccessibilityService4;
                                c6515pC2.U = accessibilityNodeInfo;
                                c6515pC2.V = o;
                                c6515pC2.Y = z6;
                                c6515pC2.Z = i4;
                                c6515pC2.a0 = i5;
                                i6 = i5;
                                c6515pC2.h0 = 8;
                                c9014zC23.getClass();
                                int i58 = i4;
                                obj = KX2.h(AbstractC7349sY.b, new C5765mC2(c9014zC23, str12, null), c6515pC2);
                                if (obj == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                str13 = str12;
                                c9014zC24 = c9014zC23;
                                i4 = i58;
                                str14 = str11;
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                str19 = (String) obj;
                                String str51 = str13;
                                i7 = 0;
                                if (str19 != null) {
                                    o.add(0, str19);
                                }
                                accessibilityNodeInfo = accessibilityNodeInfo2;
                                str11 = str14;
                                c9014zC23 = c9014zC24;
                                str12 = str51;
                                str15 = "file";
                                str16 = " search=";
                                str17 = "'";
                                abstractC7601tY1 = C7101rY1.a;
                                c6515pC22 = c6515pC2;
                                i8 = i6;
                                rb2 = rb28;
                                z7 = z6;
                                i9 = i7;
                                i10 = i4;
                                str18 = str12;
                                i11 = i9;
                                if (i11 < o.size()) {
                                    str21 = str49;
                                    i12 = i11 + 1;
                                    String str52 = (String) o.get(i11);
                                    if (accessibilityNodeInfo != null) {
                                        mayaAccessibilityService4.getClass();
                                        if (!MayaAccessibilityService.Q(accessibilityNodeInfo, str52)) {
                                            c6515pC22.Q = null;
                                            c6515pC22.R = null;
                                            c6515pC22.S = null;
                                            c6515pC22.T = null;
                                            c6515pC22.U = null;
                                            c6515pC22.V = null;
                                            c6515pC22.W = null;
                                            c6515pC22.X = null;
                                            c6515pC22.h0 = 9;
                                            if (c9014zC23.q(mayaAccessibilityService4, c6515pC22) == enumC7579tT3) {
                                                return enumC7579tT3;
                                            }
                                            return new NB2("WhatsApp ke search me naam type nahi hua — file bheji NAHI.", false, false, false, null, null, 62);
                                        }
                                        c6515pC22.Q = c9014zC23;
                                        c6515pC22.R = str18;
                                        c6515pC22.S = str11;
                                        c6515pC22.T = mayaAccessibilityService4;
                                        c6515pC22.U = accessibilityNodeInfo;
                                        c6515pC22.V = o;
                                        c6515pC22.W = abstractC7601tY1;
                                        c6515pC22.X = str52;
                                        c6515pC22.Y = z7;
                                        c6515pC22.Z = i10;
                                        c6515pC22.a0 = i8;
                                        c6515pC22.b0 = i12;
                                        c6515pC22.c0 = i9;
                                        c6515pC22.h0 = 10;
                                        i13 = i10;
                                        AccessibilityNodeInfo accessibilityNodeInfo8 = accessibilityNodeInfo;
                                        if (AbstractC4040fJ2.d(1500L, c6515pC22) == enumC7579tT3) {
                                            return enumC7579tT3;
                                        }
                                        accessibilityNodeInfo3 = accessibilityNodeInfo8;
                                        str20 = str52;
                                        c9014zC25 = c9014zC23;
                                        abstractC7601tY12 = abstractC7601tY1;
                                        str24 = str11;
                                        z11 = z7;
                                        i22 = i9;
                                        c9014zC28 = c9014zC25;
                                        String str53 = str20;
                                        accessibilityNodeInfo = accessibilityNodeInfo3;
                                        i10 = i13;
                                        i21 = i8;
                                        mayaAccessibilityService9 = mayaAccessibilityService4;
                                        str22 = str53;
                                        int i59 = i12;
                                        str23 = str18;
                                        abstractC7601tY17 = abstractC7601tY12;
                                        list3 = o;
                                        i23 = i59;
                                        EnumC7579tT enumC7579tT4 = enumC7579tT3;
                                        AbstractC7601tY1 abstractC7601tY18 = abstractC7601tY17;
                                        int i60 = i22;
                                        C9014zC2 c9014zC215 = c9014zC28;
                                        int i61 = i23;
                                        int i62 = i21;
                                        z8 = z11;
                                        int i63 = i10;
                                        mayaAccessibilityService5 = mayaAccessibilityService9;
                                        D21 d21 = new D21(c9014zC28, mayaAccessibilityService9, str22, i10 != 0, 2);
                                        c6515pC22.Q = c9014zC215;
                                        c6515pC22.R = str23;
                                        c6515pC22.S = str24;
                                        c6515pC22.T = mayaAccessibilityService5;
                                        c6515pC22.U = accessibilityNodeInfo;
                                        c6515pC22.V = list3;
                                        c6515pC22.W = abstractC7601tY18;
                                        c6515pC22.X = str22;
                                        c6515pC22.Y = z8;
                                        c6515pC22.Z = i63;
                                        i8 = i62;
                                        c6515pC22.a0 = i8;
                                        c6515pC22.b0 = i61;
                                        i9 = i60;
                                        c6515pC22.c0 = i9;
                                        c6515pC22.h0 = 11;
                                        AccessibilityNodeInfo accessibilityNodeInfo9 = accessibilityNodeInfo;
                                        obj = mayaAccessibilityService5.a0(5000L, 250L, d21, c6515pC22);
                                        enumC7579tT = enumC7579tT4;
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        i14 = i61;
                                        accessibilityNodeInfo4 = accessibilityNodeInfo9;
                                        i15 = i63;
                                        c9014zC26 = c9014zC215;
                                        list = list3;
                                        abstractC7601tY13 = abstractC7601tY18;
                                        abstractC7601tY14 = (AbstractC7601tY1) obj;
                                        if (abstractC7601tY14 != null) {
                                            c6515pC22.Q = c9014zC26;
                                            c6515pC22.R = str23;
                                            c6515pC22.S = str24;
                                            c6515pC22.T = mayaAccessibilityService5;
                                            c6515pC22.U = accessibilityNodeInfo4;
                                            c6515pC22.V = str22;
                                            c6515pC22.W = abstractC7601tY14;
                                            c6515pC22.X = null;
                                            c6515pC22.Z = i15;
                                            c6515pC22.a0 = i8;
                                            c6515pC22.b0 = i14;
                                            c6515pC22.h0 = 12;
                                            String str54 = str22;
                                            if (AbstractC4040fJ2.d(400L, c6515pC22) == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            mayaAccessibilityService6 = mayaAccessibilityService5;
                                            accessibilityNodeInfo5 = accessibilityNodeInfo4;
                                            i16 = i8;
                                            i17 = i15;
                                            c6515pC2 = c6515pC22;
                                            str25 = str54;
                                            y = c9014zC26.y(mayaAccessibilityService6, str25, i17 == 0);
                                            if (!(!(y instanceof C7101rY1))) {
                                                y = null;
                                            }
                                            if (y != null) {
                                                abstractC7601tY14 = y;
                                            }
                                            i10 = i17;
                                            str28 = str21;
                                            C9014zC2 c9014zC216 = c9014zC26;
                                            abstractC7601tY16 = abstractC7601tY14;
                                            accessibilityNodeInfo = accessibilityNodeInfo5;
                                            mayaAccessibilityService4 = mayaAccessibilityService6;
                                            c9014zC23 = c9014zC216;
                                            int size = c9014zC23.A(mayaAccessibilityService4, i10 != 0).size();
                                            if (!(abstractC7601tY16 instanceof C7351sY1)) {
                                            }
                                        } else if (i14 == list.size() && i9 == 0 && !z8) {
                                            LV a = AbstractC7349sY.a();
                                            C6765qC2 c6765qC2 = new C6765qC2(c9014zC26, str23, null);
                                            c6515pC22.Q = c9014zC26;
                                            c6515pC22.R = str23;
                                            c6515pC22.S = str24;
                                            c6515pC22.T = mayaAccessibilityService5;
                                            c6515pC22.U = accessibilityNodeInfo4;
                                            c6515pC22.V = list;
                                            c6515pC22.W = abstractC7601tY13;
                                            c6515pC22.X = null;
                                            c6515pC22.Y = z8;
                                            c6515pC22.Z = i15;
                                            c6515pC22.a0 = i8;
                                            c6515pC22.b0 = i14;
                                            c6515pC22.c0 = 1;
                                            c6515pC22.h0 = 13;
                                            obj = KX2.h(a, c6765qC2, c6515pC22);
                                            if (obj == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            i18 = i8;
                                            abstractC7601tY15 = abstractC7601tY13;
                                            c6515pC2 = c6515pC22;
                                            list2 = list;
                                            i19 = 1;
                                            str27 = (String) obj;
                                            if (str27 == null) {
                                                mayaAccessibilityService7 = mayaAccessibilityService5;
                                            } else {
                                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                    Iterator it = list2.iterator();
                                                    while (it.hasNext()) {
                                                        mayaAccessibilityService7 = mayaAccessibilityService5;
                                                        if (AbstractC2396Xa2.o((String) it.next(), str27)) {
                                                            z9 = false;
                                                            if (z9) {
                                                                list2.add(str27);
                                                            }
                                                        } else {
                                                            mayaAccessibilityService5 = mayaAccessibilityService7;
                                                        }
                                                    }
                                                }
                                                mayaAccessibilityService7 = mayaAccessibilityService5;
                                                z9 = true;
                                                if (z9) {
                                                }
                                            }
                                            accessibilityNodeInfo6 = accessibilityNodeInfo4;
                                            c6515pC22 = c6515pC2;
                                            i20 = i15;
                                            str18 = str23;
                                            i8 = i18;
                                            i9 = i19;
                                            list = list2;
                                            c9014zC23 = c9014zC26;
                                            i11 = i14;
                                            str11 = str24;
                                            abstractC7601tY1 = abstractC7601tY15;
                                            mayaAccessibilityService4 = mayaAccessibilityService7;
                                            if (accessibilityNodeInfo6 != null) {
                                            }
                                            str26 = str21;
                                            accessibilityNodeInfo = accessibilityNodeInfo6;
                                            i10 = i20;
                                            str49 = str26;
                                            enumC7579tT3 = enumC7579tT;
                                            o = list;
                                            z7 = z8;
                                            if (i11 < o.size()) {
                                            }
                                        } else {
                                            mayaAccessibilityService4 = mayaAccessibilityService5;
                                            accessibilityNodeInfo6 = accessibilityNodeInfo4;
                                            i20 = i15;
                                            str18 = str23;
                                            AbstractC7601tY1 abstractC7601tY19 = abstractC7601tY13;
                                            c9014zC23 = c9014zC26;
                                            i11 = i14;
                                            str11 = str24;
                                            abstractC7601tY1 = abstractC7601tY19;
                                            if (accessibilityNodeInfo6 != null || i11 >= list.size()) {
                                                str26 = str21;
                                                accessibilityNodeInfo = accessibilityNodeInfo6;
                                                i10 = i20;
                                            } else {
                                                mayaAccessibilityService4.getClass();
                                                str26 = str21;
                                                MayaAccessibilityService.Q(accessibilityNodeInfo6, str26);
                                                c6515pC22.Q = c9014zC23;
                                                c6515pC22.R = str18;
                                                c6515pC22.S = str11;
                                                c6515pC22.T = mayaAccessibilityService4;
                                                c6515pC22.U = accessibilityNodeInfo6;
                                                c6515pC22.V = list;
                                                c6515pC22.W = abstractC7601tY1;
                                                c6515pC22.X = null;
                                                c6515pC22.Y = z8;
                                                c6515pC22.Z = i20;
                                                c6515pC22.a0 = i8;
                                                c6515pC22.b0 = i11;
                                                c6515pC22.c0 = i9;
                                                c6515pC22.h0 = 14;
                                                int i64 = i20;
                                                AccessibilityNodeInfo accessibilityNodeInfo10 = accessibilityNodeInfo6;
                                                if (AbstractC4040fJ2.d(300L, c6515pC22) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                accessibilityNodeInfo = accessibilityNodeInfo10;
                                                i10 = i64;
                                            }
                                            str49 = str26;
                                            enumC7579tT3 = enumC7579tT;
                                            o = list;
                                            z7 = z8;
                                            if (i11 < o.size()) {
                                                enumC7579tT = enumC7579tT3;
                                                str28 = str49;
                                                str23 = str18;
                                                i16 = i8;
                                                c6515pC2 = c6515pC22;
                                                String str55 = str11;
                                                i14 = i11;
                                                abstractC7601tY16 = abstractC7601tY1;
                                                str24 = str55;
                                                int size2 = c9014zC23.A(mayaAccessibilityService4, i10 != 0).size();
                                                if (!(abstractC7601tY16 instanceof C7351sY1)) {
                                                    EnumC7579tT enumC7579tT5 = enumC7579tT;
                                                    str29 = str17;
                                                    String str56 = str16;
                                                    if (abstractC7601tY16 instanceof C6852qY1) {
                                                        int size3 = ((C6852qY1) abstractC7601tY16).a.size();
                                                        z10 = accessibilityNodeInfo != null;
                                                        StringBuilder p = AbstractC5894mj.p(size3, size2, "row ambiguous n=", " rows=", " terms=");
                                                        p.append(i14);
                                                        p.append(str56);
                                                        p.append(z10);
                                                        i(p.toString());
                                                        c6515pC2.Q = str23;
                                                        c6515pC2.R = abstractC7601tY16;
                                                        c6515pC2.S = null;
                                                        c6515pC2.T = null;
                                                        c6515pC2.U = null;
                                                        c6515pC2.V = null;
                                                        c6515pC2.W = null;
                                                        c6515pC2.X = null;
                                                        c6515pC2.h0 = 15;
                                                        if (c9014zC23.q(mayaAccessibilityService4, c6515pC2) == enumC7579tT5) {
                                                            return enumC7579tT5;
                                                        }
                                                        return new NB2(AT0.i(str29, str23, "' naam se WhatsApp me ek se zyada mile: ", SK.R(((C6852qY1) abstractC7601tY16).a, ", ", null, null, null, 62), ". Kisko bhejna hai ye pakka nahi, isliye file kisi ko bheji NAHI. User se poochho kaunsa, phir wahi tool usi exact naam ke saath dobara call karo."), true, false, true, null, null, 52);
                                                    }
                                                    if (!(abstractC7601tY16 instanceof C7101rY1)) {
                                                        throw new TL();
                                                    }
                                                    z10 = accessibilityNodeInfo != null;
                                                    StringBuilder p2 = AbstractC5894mj.p(size2, i14, "row none rows=", " terms=", str56);
                                                    p2.append(z10);
                                                    i(p2.toString());
                                                    c6515pC2.Q = str23;
                                                    c6515pC2.R = null;
                                                    c6515pC2.S = null;
                                                    c6515pC2.T = null;
                                                    c6515pC2.U = null;
                                                    c6515pC2.V = null;
                                                    c6515pC2.W = null;
                                                    c6515pC2.X = null;
                                                    c6515pC2.h0 = 16;
                                                    if (c9014zC23.q(mayaAccessibilityService4, c6515pC2) == enumC7579tT5) {
                                                        return enumC7579tT5;
                                                    }
                                                    str30 = str23;
                                                    return new NB2(AbstractC1815Rl1.g(str29, str30, "' WhatsApp ki share list me nahi mila — file bheji NAHI. User se sahi naam poochho."), true, true, false, null, null, 56);
                                                }
                                                C7351sY1 c7351sY1 = (C7351sY1) abstractC7601tY16;
                                                String b2 = c7351sY1.b();
                                                str31 = str28;
                                                EnumC7579tT enumC7579tT6 = enumC7579tT;
                                                i("row found exact=" + c7351sY1.a() + " rows=" + size2 + " terms=" + i14 + str16 + (accessibilityNodeInfo != null));
                                                boolean z16 = i16 != 0;
                                                boolean z17 = i10 != 0;
                                                c6515pC2.Q = c9014zC23;
                                                c6515pC2.R = str23;
                                                c6515pC2.S = str24;
                                                c6515pC2.T = mayaAccessibilityService4;
                                                c6515pC2.U = b2;
                                                c6515pC2.V = null;
                                                c6515pC2.W = null;
                                                c6515pC2.X = null;
                                                c6515pC2.h0 = 17;
                                                obj = c9014zC23.K(mayaAccessibilityService4, b2, z16, z17, c6515pC2);
                                                enumC7579tT2 = enumC7579tT6;
                                                if (obj == enumC7579tT2) {
                                                    return enumC7579tT2;
                                                }
                                                mayaAccessibilityService8 = mayaAccessibilityService4;
                                                str32 = b2;
                                                str33 = str23;
                                                c9014zC27 = c9014zC23;
                                                str34 = str24;
                                                ordinal = ((QB2) obj).ordinal();
                                                if (ordinal != 0) {
                                                    c6515pC2.Q = str32;
                                                    c6515pC2.R = null;
                                                    c6515pC2.S = null;
                                                    c6515pC2.T = null;
                                                    c6515pC2.U = null;
                                                    c6515pC2.h0 = 18;
                                                    if (c9014zC27.q(mayaAccessibilityService8, c6515pC2) == enumC7579tT2) {
                                                        return enumC7579tT2;
                                                    }
                                                    return new NB2(AbstractC1815Rl1.g(str17, str32, "' share list me dikha par select nahi hua — wapas aa gayi, file bheji NAHI. Dobara try karun?"), false, false, false, null, null, 62);
                                                }
                                                if (ordinal != 1) {
                                                    if (ordinal == 2) {
                                                        c9014zC27.getClass();
                                                        i("selected footer=none moved_on=true");
                                                    }
                                                    SG1 sg18 = new SG1();
                                                    MayaAccessibilityService mayaAccessibilityService14 = mayaAccessibilityService8;
                                                    String str57 = str34;
                                                    str35 = str33;
                                                    C9014zC2 c9014zC217 = c9014zC27;
                                                    C6515pC2 c6515pC25 = c6515pC2;
                                                    int i65 = 0;
                                                    i24 = 0;
                                                    i25 = 8;
                                                    int i66 = 0;
                                                    String str58 = str32;
                                                    i26 = 0;
                                                    if (i26 >= i25) {
                                                        z12 = true;
                                                        mayaAccessibilityService12 = mayaAccessibilityService14;
                                                        i53 = i66;
                                                        c6515pC2 = c6515pC25;
                                                        if (i53 != 0) {
                                                            String str59 = "send unfinished presses=" + sg18.N;
                                                            c9014zC217.getClass();
                                                            i(str59);
                                                            if (sg18.N != 0) {
                                                                return new NB2("Send dabaya par WhatsApp ka Send button abhi bhi saamne hai — file gayi ya nahi, pakka nahi keh sakti. Dobara bhejne se pehle WhatsApp me dekh lo, warna do baar ja sakti hai.", false, false, false, null, null, 62);
                                                            }
                                                            c6515pC2.Q = null;
                                                            c6515pC2.R = null;
                                                            c6515pC2.S = null;
                                                            c6515pC2.T = null;
                                                            c6515pC2.U = null;
                                                            c6515pC2.V = null;
                                                            c6515pC2.W = null;
                                                            c6515pC2.h0 = 30;
                                                            if (c9014zC217.q(mayaAccessibilityService12, c6515pC2) == enumC7579tT2) {
                                                                return enumC7579tT2;
                                                            }
                                                            return new NB2("WhatsApp ka Send button tik nahi raha tha, dabaya hi nahi — wapas aa gayi, file bheji NAHI.", false, false, false, null, null, 62);
                                                        }
                                                        VB2 vb23 = new VB2(c9014zC217, mayaAccessibilityService12, 18);
                                                        c6515pC2.Q = c9014zC217;
                                                        c6515pC2.R = str35;
                                                        c6515pC2.S = str57;
                                                        c6515pC2.T = mayaAccessibilityService12;
                                                        c6515pC2.U = str58;
                                                        c6515pC2.V = sg18;
                                                        c6515pC2.W = null;
                                                        c6515pC2.Z = i65;
                                                        c6515pC2.h0 = 31;
                                                        a03 = mayaAccessibilityService12.a0(1500L, 250L, vb23, c6515pC2);
                                                        if (a03 == enumC7579tT2) {
                                                            return enumC7579tT2;
                                                        }
                                                        str45 = str58;
                                                        i54 = i65;
                                                        c6515pC24 = c6515pC2;
                                                        c9014zC214 = c9014zC217;
                                                        str46 = str57;
                                                        sg16 = sg18;
                                                        obj = a03;
                                                        str47 = (String) obj;
                                                        int i67 = (str47 == null && AbstractC3849eY2.c(str47, str45)) ? z12 ? 1 : 0 : 0;
                                                        if (str47 != null) {
                                                            c6515pC24.Q = c9014zC214;
                                                            c6515pC24.R = str35;
                                                            c6515pC24.S = str46;
                                                            c6515pC24.T = str45;
                                                            c6515pC24.U = sg16;
                                                            c6515pC24.V = str47;
                                                            c6515pC24.Z = i54;
                                                            c6515pC24.a0 = i67;
                                                            c6515pC24.h0 = 32;
                                                            Object g0 = c9014zC214.g0(mayaAccessibilityService12, c6515pC24);
                                                            if (g0 == enumC7579tT2) {
                                                                return enumC7579tT2;
                                                            }
                                                            sg17 = sg16;
                                                            i55 = i67;
                                                            str48 = str47;
                                                            obj = g0;
                                                            if (!((Boolean) obj).booleanValue()) {
                                                                z13 = z12 ? 1 : 0;
                                                                z14 = (AbstractC2396Xa2.p(str46) && i54 == 0) ? false : z12 ? 1 : 0;
                                                                boolean z18 = str48 != null ? z12 ? 1 : 0 : false;
                                                                if (i55 == 0) {
                                                                    z12 = false;
                                                                }
                                                                String str60 = "landed chat=" + z18 + " title_ok=" + z12 + " presses=" + sg17.N + " caption=" + z14 + " retry=" + z13;
                                                                c9014zC214.getClass();
                                                                i(str60);
                                                                StringBuilder sb = new StringBuilder();
                                                                if (!z14) {
                                                                    sb.append(" Caption nahi lag paya — file bina caption ke gayi.");
                                                                }
                                                                if (z13) {
                                                                    sb.append(" Par chat me 'Retry' dikh raha hai — upload atka ho sakta hai. User ko bolo ek baar dekh le; pakka 'pahunch gayi' mat bolna.");
                                                                }
                                                                String sb2 = sb.toString();
                                                                return str48 == null ? new OB2(AbstractC3830eU.k("File '", str45, "' ko WhatsApp pe bhej di.", sb2), 4, str45) : i55 != 0 ? new OB2(AbstractC3830eU.k("File '", str48, "' ko WhatsApp pe bhej di.", sb2), 4, str48) : new OB2(AbstractC5894mj.k(str45, "' chuna tha). User ko seedha yahi naam batao.", sb2, AbstractC8195vw.o("DHYAN DO: file '", str48, "' ki chat me gayi hai, jabki '", str35, "' ko bhejni thi (list me '")), 4, str48);
                                                            }
                                                            i67 = i55;
                                                            str47 = str48;
                                                            sg16 = sg17;
                                                        }
                                                        str48 = str47;
                                                        sg17 = sg16;
                                                        i55 = i67;
                                                        z13 = false;
                                                        if (AbstractC2396Xa2.p(str46)) {
                                                        }
                                                        if (str48 != null) {
                                                        }
                                                        if (i55 == 0) {
                                                        }
                                                        String str602 = "landed chat=" + z18 + " title_ok=" + z12 + " presses=" + sg17.N + " caption=" + z14 + " retry=" + z13;
                                                        c9014zC214.getClass();
                                                        i(str602);
                                                        StringBuilder sb3 = new StringBuilder();
                                                        if (!z14) {
                                                        }
                                                        if (z13) {
                                                        }
                                                        String sb22 = sb3.toString();
                                                        if (str48 == null) {
                                                        }
                                                    } else {
                                                        long j3 = sg18.N == 0 ? j : 3500L;
                                                        C5241k62 c5241k62 = new C5241k62(c9014zC217, mayaAccessibilityService14, sg18, 16);
                                                        c6515pC25.Q = c9014zC217;
                                                        c6515pC25.R = str35;
                                                        c6515pC25.S = str57;
                                                        c6515pC25.T = mayaAccessibilityService14;
                                                        c6515pC25.U = str58;
                                                        c6515pC25.V = sg18;
                                                        c6515pC25.W = null;
                                                        c6515pC25.Z = i65;
                                                        c6515pC25.a0 = i24;
                                                        c6515pC25.b0 = i66;
                                                        c6515pC25.c0 = i26;
                                                        c6515pC25.h0 = 21;
                                                        CS cs2 = c6515pC25;
                                                        i27 = 8;
                                                        C9014zC2 c9014zC218 = c9014zC217;
                                                        int i68 = i66;
                                                        Object a04 = mayaAccessibilityService14.a0(j3, 150L, c5241k62, cs2);
                                                        if (a04 == enumC7579tT2) {
                                                            return enumC7579tT2;
                                                        }
                                                        sg1 = sg18;
                                                        str36 = str58;
                                                        obj = a04;
                                                        mayaAccessibilityService10 = mayaAccessibilityService14;
                                                        str37 = str57;
                                                        str38 = str35;
                                                        c6515pC23 = cs2;
                                                        i30 = i26;
                                                        i28 = i65;
                                                        i29 = i68;
                                                        c9014zC29 = c9014zC218;
                                                        rb27 = (RB2) obj;
                                                        if (rb27 == null) {
                                                            rb22 = rb2;
                                                            str41 = str17;
                                                            str40 = str15;
                                                            if (rb27 == rb22) {
                                                                c6515pC23.Q = c9014zC29;
                                                                c6515pC23.R = str38;
                                                                c6515pC23.S = str37;
                                                                c6515pC23.T = mayaAccessibilityService10;
                                                                c6515pC23.U = str36;
                                                                c6515pC23.V = sg1;
                                                                c6515pC23.Z = i28;
                                                                c6515pC23.a0 = i24;
                                                                c6515pC23.b0 = i29;
                                                                c6515pC23.c0 = i30;
                                                                c6515pC23.h0 = 23;
                                                                i34 = i30;
                                                                int i69 = i29;
                                                                if (AbstractC4040fJ2.d(600L, c6515pC23) == enumC7579tT2) {
                                                                    return enumC7579tT2;
                                                                }
                                                                i32 = i24;
                                                                i33 = i28;
                                                                sg12 = sg1;
                                                                c6515pC2 = c6515pC23;
                                                                i31 = i69;
                                                                if (c9014zC29.S(mayaAccessibilityService10) != rb22) {
                                                                    i65 = i33;
                                                                    sg18 = sg12;
                                                                    str58 = str36;
                                                                    mayaAccessibilityService12 = mayaAccessibilityService10;
                                                                    str35 = str38;
                                                                    i53 = 1;
                                                                    z12 = true;
                                                                    c9014zC217 = c9014zC29;
                                                                    str57 = str37;
                                                                    if (i53 != 0) {
                                                                    }
                                                                } else {
                                                                    sg18 = sg12;
                                                                    str42 = str40;
                                                                    str17 = str41;
                                                                    rb2 = rb22;
                                                                    i51 = 1;
                                                                    mayaAccessibilityService14 = mayaAccessibilityService10;
                                                                    str35 = str38;
                                                                    c9014zC217 = c9014zC29;
                                                                    str57 = str37;
                                                                    i52 = i34;
                                                                    i66 = i31;
                                                                    str58 = str36;
                                                                    c6515pC25 = c6515pC2;
                                                                    int i70 = i33;
                                                                    i24 = i32;
                                                                    i65 = i70;
                                                                    i26 = i52 + i51;
                                                                    i25 = i27;
                                                                    str15 = str42;
                                                                    if (i26 >= i25) {
                                                                    }
                                                                }
                                                            } else {
                                                                int i71 = i30;
                                                                int i72 = i29;
                                                                if (sg1.N >= 4) {
                                                                    z12 = true;
                                                                    sg18 = sg1;
                                                                    c6515pC2 = c6515pC23;
                                                                    str58 = str36;
                                                                    mayaAccessibilityService12 = mayaAccessibilityService10;
                                                                    str35 = str38;
                                                                    c9014zC217 = c9014zC29;
                                                                    str57 = str37;
                                                                    int i73 = i28;
                                                                    i53 = i72;
                                                                    i65 = i73;
                                                                    if (i53 != 0) {
                                                                    }
                                                                } else if (rb27 == RB2.O && (!AbstractC2396Xa2.p(str37)) && i28 == 0 && i24 < 2) {
                                                                    int i74 = i24 + 1;
                                                                    c6515pC23.Q = c9014zC29;
                                                                    c6515pC23.R = str38;
                                                                    c6515pC23.S = str37;
                                                                    c6515pC23.T = mayaAccessibilityService10;
                                                                    c6515pC23.U = str36;
                                                                    c6515pC23.V = sg1;
                                                                    c6515pC23.W = rb27;
                                                                    c6515pC23.Z = i74;
                                                                    c6515pC23.a0 = i72;
                                                                    i37 = i71;
                                                                    c6515pC23.b0 = i37;
                                                                    c6515pC23.h0 = 24;
                                                                    Object f0 = c9014zC29.f0(mayaAccessibilityService10, str37, c6515pC23);
                                                                    if (f0 == enumC7579tT2) {
                                                                        return enumC7579tT2;
                                                                    }
                                                                    rb23 = rb27;
                                                                    obj = f0;
                                                                    i35 = i72;
                                                                    i36 = i74;
                                                                    int i75 = i37;
                                                                    i28 = ((Boolean) obj).booleanValue() ? 1 : 0;
                                                                    RB2 rb29 = rb23;
                                                                    i24 = i36;
                                                                    i46 = i35;
                                                                    i44 = i75;
                                                                    str17 = str41;
                                                                    rb2 = rb22;
                                                                    i49 = 3;
                                                                    i47 = 0;
                                                                    str44 = str36;
                                                                    sg15 = sg1;
                                                                    c6515pC2 = c6515pC23;
                                                                    rb26 = rb29;
                                                                    c9014zC213 = c9014zC29;
                                                                    i50 = 0;
                                                                    if (i50 >= i49) {
                                                                    }
                                                                    int i76 = sg15.N + 1;
                                                                    int i77 = i43;
                                                                    if (i45 == 0) {
                                                                    }
                                                                    RB2 rb210 = RB2.N;
                                                                    int i78 = i44;
                                                                    int i79 = i46;
                                                                    if (rb26 != rb210) {
                                                                    }
                                                                    int i80 = i24;
                                                                    String str61 = "send stage=" + i76 + " gone=" + r13 + " picker=" + (rb26 != rb210);
                                                                    c9014zC213.getClass();
                                                                    i(str61);
                                                                    if (i45 != 0) {
                                                                    }
                                                                } else {
                                                                    i44 = i71;
                                                                    i46 = i72;
                                                                    str17 = str41;
                                                                    rb2 = rb22;
                                                                    i49 = 3;
                                                                    i47 = 0;
                                                                    str44 = str36;
                                                                    sg15 = sg1;
                                                                    c6515pC2 = c6515pC23;
                                                                    rb26 = rb27;
                                                                    c9014zC213 = c9014zC29;
                                                                    i50 = 0;
                                                                    if (i50 >= i49) {
                                                                        str42 = str40;
                                                                        i43 = i28;
                                                                        i45 = i47;
                                                                    } else {
                                                                        AccessibilityNodeInfo h = c9014zC213.h(mayaAccessibilityService10);
                                                                        if (h != null) {
                                                                            if (!c9014zC213.m(mayaAccessibilityService10)) {
                                                                                i("left whatsapp before stage=" + (sg15.N + 1));
                                                                                return c9014zC213.r(str40, sg15.N > 0);
                                                                            }
                                                                            ConcurrentHashMap concurrentHashMap = NT1.a;
                                                                            c6515pC2.Q = c9014zC213;
                                                                            c6515pC2.R = str38;
                                                                            c6515pC2.S = str37;
                                                                            c6515pC2.T = mayaAccessibilityService10;
                                                                            c6515pC2.U = str44;
                                                                            c6515pC2.V = sg15;
                                                                            c6515pC2.W = rb26;
                                                                            c6515pC2.X = h;
                                                                            c6515pC2.Z = i28;
                                                                            c6515pC2.a0 = i24;
                                                                            c6515pC2.b0 = i46;
                                                                            c6515pC2.c0 = i44;
                                                                            c6515pC2.d0 = i50;
                                                                            C9014zC2 c9014zC219 = c9014zC213;
                                                                            c6515pC2.h0 = 25;
                                                                            obj = NT1.e(c6515pC2);
                                                                            if (obj == enumC7579tT2) {
                                                                                return enumC7579tT2;
                                                                            }
                                                                            str42 = str40;
                                                                            str43 = str44;
                                                                            i39 = i44;
                                                                            rb24 = rb26;
                                                                            i40 = i46;
                                                                            sg13 = sg15;
                                                                            c9014zC210 = c9014zC219;
                                                                            accessibilityNodeInfo7 = h;
                                                                            i38 = i50;
                                                                            AccessibilityNodeInfo accessibilityNodeInfo11 = accessibilityNodeInfo7;
                                                                            C6515pC2 c6515pC26 = c6515pC2;
                                                                            int i81 = i24;
                                                                            int i82 = i28;
                                                                            if (((Boolean) obj).booleanValue()) {
                                                                                String str62 = "send stopped by the user before stage=" + (sg13.N + 1);
                                                                                c9014zC210.getClass();
                                                                                i(str62);
                                                                                c6515pC26.Q = c9014zC210;
                                                                                c6515pC26.R = null;
                                                                                c6515pC26.S = null;
                                                                                c6515pC26.T = null;
                                                                                c6515pC26.U = null;
                                                                                c6515pC26.V = null;
                                                                                c6515pC26.W = null;
                                                                                c6515pC26.X = null;
                                                                                c6515pC26.h0 = 26;
                                                                                if (c9014zC210.q(mayaAccessibilityService10, c6515pC26) == enumC7579tT2) {
                                                                                    return enumC7579tT2;
                                                                                }
                                                                                c9014zC211 = c9014zC210;
                                                                                return g(c9014zC211, EnumC9206zy2.STOPPED, null, null, "file", null, null, 54);
                                                                            }
                                                                            mayaAccessibilityService10.h(accessibilityNodeInfo11);
                                                                            C5241k62 c5241k622 = new C5241k62(c9014zC210, mayaAccessibilityService10, rb24, 15);
                                                                            c6515pC26.Q = c9014zC210;
                                                                            c6515pC26.R = str38;
                                                                            c6515pC26.S = str37;
                                                                            c6515pC26.T = mayaAccessibilityService10;
                                                                            c6515pC26.U = str43;
                                                                            c6515pC26.V = sg13;
                                                                            c6515pC26.W = rb24;
                                                                            c6515pC26.X = null;
                                                                            c6515pC26.Z = i82;
                                                                            c6515pC26.a0 = i81;
                                                                            c6515pC26.b0 = i40;
                                                                            c6515pC26.c0 = i39;
                                                                            c6515pC26.d0 = i38;
                                                                            c6515pC26.h0 = 27;
                                                                            RB2 rb211 = rb24;
                                                                            SG1 sg19 = sg13;
                                                                            int i83 = i40;
                                                                            Object a05 = mayaAccessibilityService10.a0(2500L, 150L, c5241k622, c6515pC26);
                                                                            if (a05 == enumC7579tT2) {
                                                                                return enumC7579tT2;
                                                                            }
                                                                            i41 = i38;
                                                                            rb25 = rb211;
                                                                            sg14 = sg19;
                                                                            c6515pC2 = c6515pC26;
                                                                            i28 = i82;
                                                                            i24 = i81;
                                                                            C9014zC2 c9014zC220 = c9014zC210;
                                                                            i42 = i83;
                                                                            obj = a05;
                                                                            c9014zC212 = c9014zC220;
                                                                            Boolean bool4 = (Boolean) obj;
                                                                            booleanValue2 = bool4 == null ? bool4.booleanValue() : 0;
                                                                            if (booleanValue2 != 0) {
                                                                                c6515pC2.Q = c9014zC212;
                                                                                c6515pC2.R = str38;
                                                                                c6515pC2.S = str37;
                                                                                c6515pC2.T = mayaAccessibilityService10;
                                                                                c6515pC2.U = str43;
                                                                                c6515pC2.V = sg14;
                                                                                c6515pC2.W = rb25;
                                                                                c6515pC2.Z = i28;
                                                                                c6515pC2.a0 = i24;
                                                                                c6515pC2.b0 = i42;
                                                                                c6515pC2.c0 = i39;
                                                                                c6515pC2.d0 = booleanValue2;
                                                                                c6515pC2.e0 = i41;
                                                                                c6515pC2.h0 = 28;
                                                                                int i84 = booleanValue2;
                                                                                C9014zC2 c9014zC221 = c9014zC212;
                                                                                if (AbstractC4040fJ2.d(500L, c6515pC2) == enumC7579tT2) {
                                                                                    return enumC7579tT2;
                                                                                }
                                                                                i47 = i84;
                                                                                mayaAccessibilityService11 = mayaAccessibilityService10;
                                                                                c9014zC213 = c9014zC221;
                                                                                i48 = i39;
                                                                                str44 = str43;
                                                                                SG1 sg110 = sg14;
                                                                                rb26 = rb25;
                                                                                i46 = i42;
                                                                                sg15 = sg110;
                                                                                str40 = str42;
                                                                                i49 = 3;
                                                                                int i85 = i48;
                                                                                mayaAccessibilityService10 = mayaAccessibilityService11;
                                                                                i50 = i41 + 1;
                                                                                i44 = i85;
                                                                                if (i50 >= i49) {
                                                                                }
                                                                            } else {
                                                                                int i86 = booleanValue2;
                                                                                C9014zC2 c9014zC222 = c9014zC212;
                                                                                i43 = i28;
                                                                                c9014zC213 = c9014zC222;
                                                                                i44 = i39;
                                                                                i45 = i86;
                                                                                str44 = str43;
                                                                                SG1 sg111 = sg14;
                                                                                rb26 = rb25;
                                                                                i46 = i42;
                                                                                sg15 = sg111;
                                                                            }
                                                                        } else if (i50 != 0) {
                                                                            i43 = i28;
                                                                            str42 = str40;
                                                                            i45 = 1;
                                                                        } else {
                                                                            i52 = i44;
                                                                            str42 = str40;
                                                                            mayaAccessibilityService14 = mayaAccessibilityService10;
                                                                            str58 = str44;
                                                                            i51 = 1;
                                                                            c9014zC217 = c9014zC213;
                                                                            sg18 = sg15;
                                                                            str35 = str38;
                                                                            c6515pC25 = c6515pC2;
                                                                            str57 = str37;
                                                                            i66 = i46;
                                                                            i65 = i28;
                                                                            i26 = i52 + i51;
                                                                            i25 = i27;
                                                                            str15 = str42;
                                                                            if (i26 >= i25) {
                                                                            }
                                                                        }
                                                                    }
                                                                    int i762 = sg15.N + 1;
                                                                    int i772 = i43;
                                                                    boolean z19 = i45 == 0;
                                                                    RB2 rb2102 = RB2.N;
                                                                    int i782 = i44;
                                                                    int i792 = i46;
                                                                    int i802 = i24;
                                                                    String str612 = "send stage=" + i762 + " gone=" + z19 + " picker=" + (rb26 != rb2102);
                                                                    c9014zC213.getClass();
                                                                    i(str612);
                                                                    if (i45 != 0) {
                                                                        if (rb26 != rb2102) {
                                                                            return new NB2("Preview ka Send dabaya par confirm nahi hua ki file gayi — pakka nahi keh sakti. Dobara bhejne se pehle WhatsApp me dekh lo, warna do baar ja sakti hai.", false, false, false, null, null, 62);
                                                                        }
                                                                        c6515pC2.Q = null;
                                                                        c6515pC2.R = null;
                                                                        c6515pC2.S = null;
                                                                        c6515pC2.T = null;
                                                                        c6515pC2.U = null;
                                                                        c6515pC2.V = null;
                                                                        c6515pC2.W = null;
                                                                        c6515pC2.h0 = 29;
                                                                        if (c9014zC213.q(mayaAccessibilityService10, c6515pC2) == enumC7579tT2) {
                                                                            return enumC7579tT2;
                                                                        }
                                                                        return new NB2("Share list ka Send dabaya par WhatsApp aage nahi badha — wapas aa gayi, file bheji NAHI.", false, false, false, null, null, 62);
                                                                    }
                                                                    i51 = 1;
                                                                    sg15.N++;
                                                                    i65 = i772;
                                                                    i52 = i782;
                                                                    i24 = i802;
                                                                    mayaAccessibilityService14 = mayaAccessibilityService10;
                                                                    str58 = str44;
                                                                    c9014zC217 = c9014zC213;
                                                                    sg18 = sg15;
                                                                    str35 = str38;
                                                                    c6515pC25 = c6515pC2;
                                                                    str57 = str37;
                                                                    i66 = i792;
                                                                    i26 = i52 + i51;
                                                                    i25 = i27;
                                                                    str15 = str42;
                                                                    if (i26 >= i25) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if (!c9014zC29.m(mayaAccessibilityService10)) {
                                                                i("left whatsapp presses=" + sg1.N);
                                                                return c9014zC29.r(str15, sg1.N > 0);
                                                            }
                                                            if (sg1.N <= 0) {
                                                                i("send stage=1 button=false");
                                                                c6515pC23.Q = str36;
                                                                c6515pC23.R = null;
                                                                c6515pC23.S = null;
                                                                c6515pC23.T = null;
                                                                c6515pC23.U = null;
                                                                c6515pC23.V = null;
                                                                c6515pC23.h0 = 22;
                                                                if (c9014zC29.q(mayaAccessibilityService10, c6515pC23) == enumC7579tT2) {
                                                                    return enumC7579tT2;
                                                                }
                                                                str39 = str36;
                                                                return new NB2(AbstractC1815Rl1.g(str17, str39, "' select ho gaya par Send button nahi mila — wapas aa gayi, file bheji NAHI."), false, false, false, null, null, 62);
                                                            }
                                                            i65 = i28;
                                                            sg18 = sg1;
                                                            c6515pC2 = c6515pC23;
                                                            str58 = str36;
                                                            mayaAccessibilityService12 = mayaAccessibilityService10;
                                                            str35 = str38;
                                                            i53 = 1;
                                                            z12 = true;
                                                            c9014zC217 = c9014zC29;
                                                            str57 = str37;
                                                            if (i53 != 0) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    VB2 vb24 = new VB2(c9014zC27, mayaAccessibilityService8, 16);
                                                    c6515pC2.Q = c9014zC27;
                                                    c6515pC2.R = str33;
                                                    c6515pC2.S = str34;
                                                    c6515pC2.T = mayaAccessibilityService8;
                                                    c6515pC2.U = str32;
                                                    c6515pC2.h0 = 19;
                                                    obj = mayaAccessibilityService8.a0(3000L, 250L, vb24, c6515pC2);
                                                    if (obj == enumC7579tT2) {
                                                        return enumC7579tT2;
                                                    }
                                                    String str63 = (String) obj;
                                                    c2 = AbstractC8856yZ2.c(str63, str32);
                                                    boolean z20 = c2 != 2;
                                                    String lowerCase = YK1.h(c2).toLowerCase(Locale.ROOT);
                                                    String str64 = "selected footer_ok=" + z20 + " footer=" + lowerCase + " entries=" + AbstractC8856yZ2.a(str63 != null ? str31 : str63).size();
                                                    c9014zC27.getClass();
                                                    i(str64);
                                                    if (c2 == 3) {
                                                        c6515pC2.Q = str32;
                                                        c6515pC2.R = null;
                                                        c6515pC2.S = null;
                                                        c6515pC2.T = null;
                                                        c6515pC2.U = null;
                                                        c6515pC2.h0 = 20;
                                                        if (c9014zC27.q(mayaAccessibilityService8, c6515pC2) == enumC7579tT2) {
                                                            return enumC7579tT2;
                                                        }
                                                        return new NB2(AbstractC1815Rl1.g("Share list me '", str32, "' ki jagah koi aur (ya uske saath koi aur bhi) select ho gaya tha — wapas aa gayi, file kisi ko bheji NAHI. Dobara try karun?"), false, false, false, null, null, 62);
                                                    }
                                                    SG1 sg182 = new SG1();
                                                    MayaAccessibilityService mayaAccessibilityService142 = mayaAccessibilityService8;
                                                    String str572 = str34;
                                                    str35 = str33;
                                                    C9014zC2 c9014zC2172 = c9014zC27;
                                                    C6515pC2 c6515pC252 = c6515pC2;
                                                    int i652 = 0;
                                                    i24 = 0;
                                                    i25 = 8;
                                                    int i662 = 0;
                                                    String str582 = str32;
                                                    i26 = 0;
                                                    if (i26 >= i25) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i21 = i8;
                                        mayaAccessibilityService9 = mayaAccessibilityService4;
                                        str22 = str52;
                                        str23 = str18;
                                        abstractC7601tY17 = abstractC7601tY1;
                                        str24 = str11;
                                        z11 = z7;
                                        i22 = i9;
                                        c9014zC28 = c9014zC23;
                                        list3 = o;
                                        i23 = i12;
                                        EnumC7579tT enumC7579tT42 = enumC7579tT3;
                                        AbstractC7601tY1 abstractC7601tY182 = abstractC7601tY17;
                                        int i602 = i22;
                                        C9014zC2 c9014zC2152 = c9014zC28;
                                        int i612 = i23;
                                        int i622 = i21;
                                        z8 = z11;
                                        int i632 = i10;
                                        mayaAccessibilityService5 = mayaAccessibilityService9;
                                        D21 d212 = new D21(c9014zC28, mayaAccessibilityService9, str22, i10 != 0, 2);
                                        c6515pC22.Q = c9014zC2152;
                                        c6515pC22.R = str23;
                                        c6515pC22.S = str24;
                                        c6515pC22.T = mayaAccessibilityService5;
                                        c6515pC22.U = accessibilityNodeInfo;
                                        c6515pC22.V = list3;
                                        c6515pC22.W = abstractC7601tY182;
                                        c6515pC22.X = str22;
                                        c6515pC22.Y = z8;
                                        c6515pC22.Z = i632;
                                        i8 = i622;
                                        c6515pC22.a0 = i8;
                                        c6515pC22.b0 = i612;
                                        i9 = i602;
                                        c6515pC22.c0 = i9;
                                        c6515pC22.h0 = 11;
                                        AccessibilityNodeInfo accessibilityNodeInfo92 = accessibilityNodeInfo;
                                        obj = mayaAccessibilityService5.a0(5000L, 250L, d212, c6515pC22);
                                        enumC7579tT = enumC7579tT42;
                                        if (obj == enumC7579tT) {
                                        }
                                    }
                                }
                            } else {
                                i6 = i5;
                                i7 = 0;
                                str15 = "file";
                                str16 = " search=";
                                str17 = "'";
                                abstractC7601tY1 = C7101rY1.a;
                                c6515pC22 = c6515pC2;
                                i8 = i6;
                                rb2 = rb28;
                                z7 = z6;
                                i9 = i7;
                                i10 = i4;
                                str18 = str12;
                                i11 = i9;
                                if (i11 < o.size()) {
                                }
                            }
                        } else {
                            j = 6000;
                            if (i2 != 0) {
                            }
                            String str502 = "picker front=" + booleanValue + " relaunched=" + (i2 != 0);
                            c9014zC2.getClass();
                            i(str502);
                            if (!booleanValue) {
                            }
                        }
                        break;
                    case 1:
                        boolean z21 = c6515pC2.Y;
                        String str65 = (String) c6515pC2.U;
                        String str66 = (String) c6515pC2.T;
                        Uri uri3 = (Uri) c6515pC2.S;
                        String str67 = (String) c6515pC2.R;
                        c9014zC2 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        W = obj;
                        str4 = str67;
                        z2 = z21;
                        uri2 = uri3;
                        str6 = str65;
                        str5 = str66;
                        mayaAccessibilityService = (MayaAccessibilityService) W;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        i2 = c6515pC2.Z;
                        z3 = c6515pC2.Y;
                        Intent intent2 = (Intent) c6515pC2.U;
                        MayaAccessibilityService mayaAccessibilityService15 = (MayaAccessibilityService) c6515pC2.T;
                        String str68 = (String) c6515pC2.S;
                        String str69 = (String) c6515pC2.R;
                        C9014zC2 c9014zC223 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        intent = intent2;
                        mayaAccessibilityService2 = mayaAccessibilityService15;
                        str7 = str68;
                        str8 = str69;
                        c9014zC2 = c9014zC223;
                        Boolean bool22 = (Boolean) obj;
                        if (bool22 == null) {
                        }
                        if (booleanValue) {
                        }
                        break;
                    case 3:
                        int i87 = c6515pC2.Z;
                        z3 = c6515pC2.Y;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c6515pC2.T;
                        str7 = (String) c6515pC2.S;
                        str8 = (String) c6515pC2.R;
                        c9014zC2 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        a02 = obj;
                        i3 = i87;
                        j2 = 6000;
                        Boolean bool32 = (Boolean) a02;
                        if (bool32 == null) {
                        }
                        j = j2;
                        i2 = i3;
                        if (i2 != 0) {
                        }
                        String str5022 = "picker front=" + booleanValue + " relaunched=" + (i2 != 0);
                        c9014zC2.getClass();
                        i(str5022);
                        if (!booleanValue) {
                        }
                        break;
                    case 4:
                        z4 = c6515pC2.Y;
                        mayaAccessibilityService3 = (MayaAccessibilityService) c6515pC2.T;
                        str9 = (String) c6515pC2.S;
                        str10 = (String) c6515pC2.R;
                        c9014zC22 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        j = 6000;
                        bool = (Boolean) obj;
                        if (bool == null ? bool.booleanValue() : false) {
                        }
                        break;
                    case 5:
                        z4 = c6515pC2.Y;
                        mayaAccessibilityService3 = (MayaAccessibilityService) c6515pC2.T;
                        str9 = (String) c6515pC2.S;
                        str10 = (String) c6515pC2.R;
                        c9014zC22 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        j = 6000;
                        boolean z152 = !c9014zC22.B(mayaAccessibilityService3).isEmpty();
                        i("picker ready rows=" + c9014zC22.A(mayaAccessibilityService3, z152).size() + " by_id=" + z152);
                        if (mayaAccessibilityService3.q(c9014zC22.k().concat(":id/send")) == null) {
                        }
                        z5 = c9014zC22.z(mayaAccessibilityService3);
                        if (z5 != null) {
                        }
                        c6515pC2.Q = c9014zC22;
                        c6515pC2.R = str10;
                        c6515pC2.S = str9;
                        c6515pC2.T = mayaAccessibilityService3;
                        c6515pC2.Y = z4;
                        c6515pC2.Z = z152 ? 1 : 0;
                        c6515pC2.a0 = i57;
                        c6515pC2.h0 = 7;
                        x = c9014zC22.x(mayaAccessibilityService3, c6515pC2);
                        if (x != enumC7579tT3) {
                        }
                        break;
                    case 6:
                        LX2.c(obj);
                        return new NB2("WhatsApp ki share list me pehle se koi select tha — wapas aa gayi, file kisi ko bheji NAHI. Dobara bolo.", false, false, false, null, null, 62);
                    case 7:
                        int i88 = c6515pC2.a0;
                        i4 = c6515pC2.Z;
                        z6 = c6515pC2.Y;
                        MayaAccessibilityService mayaAccessibilityService16 = (MayaAccessibilityService) c6515pC2.T;
                        str11 = (String) c6515pC2.S;
                        String str70 = (String) c6515pC2.R;
                        c9014zC23 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        i5 = i88;
                        str12 = str70;
                        j = 6000;
                        mayaAccessibilityService4 = mayaAccessibilityService16;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        o = TK.o(str12);
                        if (z6) {
                        }
                        break;
                    case 8:
                        int i89 = c6515pC2.a0;
                        i4 = c6515pC2.Z;
                        z6 = c6515pC2.Y;
                        o = (List) c6515pC2.V;
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) c6515pC2.U;
                        mayaAccessibilityService4 = (MayaAccessibilityService) c6515pC2.T;
                        str14 = (String) c6515pC2.S;
                        i6 = i89;
                        String str71 = (String) c6515pC2.R;
                        c9014zC24 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        str13 = str71;
                        j = 6000;
                        str19 = (String) obj;
                        String str512 = str13;
                        i7 = 0;
                        if (str19 != null) {
                        }
                        accessibilityNodeInfo = accessibilityNodeInfo2;
                        str11 = str14;
                        c9014zC23 = c9014zC24;
                        str12 = str512;
                        str15 = "file";
                        str16 = " search=";
                        str17 = "'";
                        abstractC7601tY1 = C7101rY1.a;
                        c6515pC22 = c6515pC2;
                        i8 = i6;
                        rb2 = rb28;
                        z7 = z6;
                        i9 = i7;
                        i10 = i4;
                        str18 = str12;
                        i11 = i9;
                        if (i11 < o.size()) {
                        }
                        break;
                    case 9:
                        LX2.c(obj);
                        return new NB2("WhatsApp ke search me naam type nahi hua — file bheji NAHI.", false, false, false, null, null, 62);
                    case 10:
                        int i90 = c6515pC2.c0;
                        int i91 = c6515pC2.b0;
                        int i92 = c6515pC2.a0;
                        int i93 = c6515pC2.Z;
                        boolean z22 = c6515pC2.Y;
                        String str72 = (String) c6515pC2.X;
                        abstractC7601tY12 = (AbstractC7601tY1) c6515pC2.W;
                        List list4 = (List) c6515pC2.V;
                        AccessibilityNodeInfo accessibilityNodeInfo12 = (AccessibilityNodeInfo) c6515pC2.U;
                        MayaAccessibilityService mayaAccessibilityService17 = (MayaAccessibilityService) c6515pC2.T;
                        String str73 = (String) c6515pC2.S;
                        String str74 = (String) c6515pC2.R;
                        c9014zC25 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        accessibilityNodeInfo3 = accessibilityNodeInfo12;
                        str20 = str72;
                        str21 = "";
                        str15 = "file";
                        str16 = " search=";
                        str17 = "'";
                        j = 6000;
                        mayaAccessibilityService4 = mayaAccessibilityService17;
                        i12 = i91;
                        i13 = i93;
                        c6515pC22 = c6515pC2;
                        o = list4;
                        str18 = str74;
                        i8 = i92;
                        i9 = i90;
                        rb2 = rb28;
                        z7 = z22;
                        str11 = str73;
                        str24 = str11;
                        z11 = z7;
                        i22 = i9;
                        c9014zC28 = c9014zC25;
                        String str532 = str20;
                        accessibilityNodeInfo = accessibilityNodeInfo3;
                        i10 = i13;
                        i21 = i8;
                        mayaAccessibilityService9 = mayaAccessibilityService4;
                        str22 = str532;
                        int i592 = i12;
                        str23 = str18;
                        abstractC7601tY17 = abstractC7601tY12;
                        list3 = o;
                        i23 = i592;
                        EnumC7579tT enumC7579tT422 = enumC7579tT3;
                        AbstractC7601tY1 abstractC7601tY1822 = abstractC7601tY17;
                        int i6022 = i22;
                        C9014zC2 c9014zC21522 = c9014zC28;
                        int i6122 = i23;
                        int i6222 = i21;
                        z8 = z11;
                        int i6322 = i10;
                        mayaAccessibilityService5 = mayaAccessibilityService9;
                        D21 d2122 = new D21(c9014zC28, mayaAccessibilityService9, str22, i10 != 0, 2);
                        c6515pC22.Q = c9014zC21522;
                        c6515pC22.R = str23;
                        c6515pC22.S = str24;
                        c6515pC22.T = mayaAccessibilityService5;
                        c6515pC22.U = accessibilityNodeInfo;
                        c6515pC22.V = list3;
                        c6515pC22.W = abstractC7601tY1822;
                        c6515pC22.X = str22;
                        c6515pC22.Y = z8;
                        c6515pC22.Z = i6322;
                        i8 = i6222;
                        c6515pC22.a0 = i8;
                        c6515pC22.b0 = i6122;
                        i9 = i6022;
                        c6515pC22.c0 = i9;
                        c6515pC22.h0 = 11;
                        AccessibilityNodeInfo accessibilityNodeInfo922 = accessibilityNodeInfo;
                        obj = mayaAccessibilityService5.a0(5000L, 250L, d2122, c6515pC22);
                        enumC7579tT = enumC7579tT422;
                        if (obj == enumC7579tT) {
                        }
                        break;
                    case 11:
                        int i94 = c6515pC2.c0;
                        int i95 = c6515pC2.b0;
                        int i96 = c6515pC2.a0;
                        int i97 = c6515pC2.Z;
                        boolean z23 = c6515pC2.Y;
                        str22 = (String) c6515pC2.X;
                        abstractC7601tY13 = (AbstractC7601tY1) c6515pC2.W;
                        List list5 = (List) c6515pC2.V;
                        AccessibilityNodeInfo accessibilityNodeInfo13 = (AccessibilityNodeInfo) c6515pC2.U;
                        MayaAccessibilityService mayaAccessibilityService18 = (MayaAccessibilityService) c6515pC2.T;
                        String str75 = (String) c6515pC2.S;
                        String str76 = (String) c6515pC2.R;
                        c9014zC26 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        mayaAccessibilityService5 = mayaAccessibilityService18;
                        str21 = "";
                        str15 = "file";
                        str16 = " search=";
                        str17 = "'";
                        str23 = str76;
                        j = 6000;
                        str24 = str75;
                        z8 = z23;
                        c6515pC22 = c6515pC2;
                        rb2 = rb28;
                        list = list5;
                        i14 = i95;
                        i8 = i96;
                        i9 = i94;
                        accessibilityNodeInfo4 = accessibilityNodeInfo13;
                        i15 = i97;
                        enumC7579tT = enumC7579tT3;
                        abstractC7601tY14 = (AbstractC7601tY1) obj;
                        if (abstractC7601tY14 != null) {
                        }
                        break;
                    case 12:
                        int i98 = c6515pC2.b0;
                        i16 = c6515pC2.a0;
                        i17 = c6515pC2.Z;
                        AbstractC7601tY1 abstractC7601tY110 = (AbstractC7601tY1) c6515pC2.W;
                        String str77 = (String) c6515pC2.V;
                        accessibilityNodeInfo5 = (AccessibilityNodeInfo) c6515pC2.U;
                        mayaAccessibilityService6 = (MayaAccessibilityService) c6515pC2.T;
                        String str78 = (String) c6515pC2.S;
                        String str79 = (String) c6515pC2.R;
                        c9014zC26 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        abstractC7601tY14 = abstractC7601tY110;
                        str25 = str77;
                        enumC7579tT = enumC7579tT3;
                        rb2 = rb28;
                        str21 = "";
                        str15 = "file";
                        str16 = " search=";
                        str17 = "'";
                        j = 6000;
                        i14 = i98;
                        str24 = str78;
                        str23 = str79;
                        y = c9014zC26.y(mayaAccessibilityService6, str25, i17 == 0);
                        if (!(!(y instanceof C7101rY1))) {
                        }
                        if (y != null) {
                        }
                        i10 = i17;
                        str28 = str21;
                        C9014zC2 c9014zC2162 = c9014zC26;
                        abstractC7601tY16 = abstractC7601tY14;
                        accessibilityNodeInfo = accessibilityNodeInfo5;
                        mayaAccessibilityService4 = mayaAccessibilityService6;
                        c9014zC23 = c9014zC2162;
                        int size22 = c9014zC23.A(mayaAccessibilityService4, i10 != 0).size();
                        if (!(abstractC7601tY16 instanceof C7351sY1)) {
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        int i99 = c6515pC2.c0;
                        int i100 = c6515pC2.b0;
                        i18 = c6515pC2.a0;
                        int i101 = c6515pC2.Z;
                        boolean z24 = c6515pC2.Y;
                        abstractC7601tY15 = (AbstractC7601tY1) c6515pC2.W;
                        list2 = (List) c6515pC2.V;
                        AccessibilityNodeInfo accessibilityNodeInfo14 = (AccessibilityNodeInfo) c6515pC2.U;
                        MayaAccessibilityService mayaAccessibilityService19 = (MayaAccessibilityService) c6515pC2.T;
                        String str80 = (String) c6515pC2.S;
                        String str81 = (String) c6515pC2.R;
                        c9014zC26 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        mayaAccessibilityService5 = mayaAccessibilityService19;
                        rb2 = rb28;
                        str21 = "";
                        str15 = "file";
                        str16 = " search=";
                        str17 = "'";
                        j = 6000;
                        i19 = i99;
                        str24 = str80;
                        str23 = str81;
                        z8 = z24;
                        i14 = i100;
                        accessibilityNodeInfo4 = accessibilityNodeInfo14;
                        i15 = i101;
                        enumC7579tT = enumC7579tT3;
                        str27 = (String) obj;
                        if (str27 == null) {
                        }
                        accessibilityNodeInfo6 = accessibilityNodeInfo4;
                        c6515pC22 = c6515pC2;
                        i20 = i15;
                        str18 = str23;
                        i8 = i18;
                        i9 = i19;
                        list = list2;
                        c9014zC23 = c9014zC26;
                        i11 = i14;
                        str11 = str24;
                        abstractC7601tY1 = abstractC7601tY15;
                        mayaAccessibilityService4 = mayaAccessibilityService7;
                        if (accessibilityNodeInfo6 != null) {
                        }
                        str26 = str21;
                        accessibilityNodeInfo = accessibilityNodeInfo6;
                        i10 = i20;
                        str49 = str26;
                        enumC7579tT3 = enumC7579tT;
                        o = list;
                        z7 = z8;
                        if (i11 < o.size()) {
                        }
                        break;
                    case TYPE_ENUM_VALUE:
                        int i102 = c6515pC2.c0;
                        int i103 = c6515pC2.b0;
                        int i104 = c6515pC2.a0;
                        int i105 = c6515pC2.Z;
                        boolean z25 = c6515pC2.Y;
                        AbstractC7601tY1 abstractC7601tY111 = (AbstractC7601tY1) c6515pC2.W;
                        List list6 = (List) c6515pC2.V;
                        AccessibilityNodeInfo accessibilityNodeInfo15 = (AccessibilityNodeInfo) c6515pC2.U;
                        MayaAccessibilityService mayaAccessibilityService20 = (MayaAccessibilityService) c6515pC2.T;
                        String str82 = (String) c6515pC2.S;
                        String str83 = (String) c6515pC2.R;
                        C9014zC2 c9014zC224 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        accessibilityNodeInfo = accessibilityNodeInfo15;
                        i10 = i105;
                        rb2 = rb28;
                        str15 = "file";
                        str16 = " search=";
                        str17 = "'";
                        j = 6000;
                        str11 = str82;
                        list = list6;
                        c6515pC22 = c6515pC2;
                        z8 = z25;
                        abstractC7601tY1 = abstractC7601tY111;
                        mayaAccessibilityService4 = mayaAccessibilityService20;
                        str18 = str83;
                        c9014zC23 = c9014zC224;
                        i11 = i103;
                        i8 = i104;
                        enumC7579tT = enumC7579tT3;
                        str26 = "";
                        i9 = i102;
                        str49 = str26;
                        enumC7579tT3 = enumC7579tT;
                        o = list;
                        z7 = z8;
                        if (i11 < o.size()) {
                        }
                        break;
                    case 15:
                        abstractC7601tY16 = (AbstractC7601tY1) c6515pC2.R;
                        String str84 = (String) c6515pC2.Q;
                        LX2.c(obj);
                        str23 = str84;
                        str29 = "'";
                        return new NB2(AT0.i(str29, str23, "' naam se WhatsApp me ek se zyada mile: ", SK.R(((C6852qY1) abstractC7601tY16).a, ", ", null, null, null, 62), ". Kisko bhejna hai ye pakka nahi, isliye file kisi ko bheji NAHI. User se poochho kaunsa, phir wahi tool usi exact naam ke saath dobara call karo."), true, false, true, null, null, 52);
                    case 16:
                        str30 = (String) c6515pC2.Q;
                        LX2.c(obj);
                        str29 = "'";
                        return new NB2(AbstractC1815Rl1.g(str29, str30, "' WhatsApp ki share list me nahi mila — file bheji NAHI. User se sahi naam poochho."), true, true, false, null, null, 56);
                    case TYPE_SINT32_VALUE:
                        str32 = (String) c6515pC2.U;
                        mayaAccessibilityService8 = (MayaAccessibilityService) c6515pC2.T;
                        str34 = (String) c6515pC2.S;
                        str33 = (String) c6515pC2.R;
                        c9014zC27 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        enumC7579tT2 = enumC7579tT3;
                        rb2 = rb28;
                        str31 = "";
                        str15 = "file";
                        str17 = "'";
                        j = 6000;
                        ordinal = ((QB2) obj).ordinal();
                        if (ordinal != 0) {
                        }
                        break;
                    case TYPE_SINT64_VALUE:
                        str32 = (String) c6515pC2.Q;
                        LX2.c(obj);
                        str17 = "'";
                        return new NB2(AbstractC1815Rl1.g(str17, str32, "' share list me dikha par select nahi hua — wapas aa gayi, file bheji NAHI. Dobara try karun?"), false, false, false, null, null, 62);
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        str32 = (String) c6515pC2.U;
                        mayaAccessibilityService8 = (MayaAccessibilityService) c6515pC2.T;
                        str34 = (String) c6515pC2.S;
                        str33 = (String) c6515pC2.R;
                        c9014zC27 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        enumC7579tT2 = enumC7579tT3;
                        rb2 = rb28;
                        str31 = "";
                        str15 = "file";
                        str17 = "'";
                        j = 6000;
                        String str632 = (String) obj;
                        c2 = AbstractC8856yZ2.c(str632, str32);
                        if (c2 != 2) {
                        }
                        String lowerCase2 = YK1.h(c2).toLowerCase(Locale.ROOT);
                        String str642 = "selected footer_ok=" + z20 + " footer=" + lowerCase2 + " entries=" + AbstractC8856yZ2.a(str632 != null ? str31 : str632).size();
                        c9014zC27.getClass();
                        i(str642);
                        if (c2 == 3) {
                        }
                        SG1 sg1822 = new SG1();
                        MayaAccessibilityService mayaAccessibilityService1422 = mayaAccessibilityService8;
                        String str5722 = str34;
                        str35 = str33;
                        C9014zC2 c9014zC21722 = c9014zC27;
                        C6515pC2 c6515pC2522 = c6515pC2;
                        int i6522 = 0;
                        i24 = 0;
                        i25 = 8;
                        int i6622 = 0;
                        String str5822 = str32;
                        i26 = 0;
                        if (i26 >= i25) {
                        }
                        break;
                    case 20:
                        str32 = (String) c6515pC2.Q;
                        LX2.c(obj);
                        return new NB2(AbstractC1815Rl1.g("Share list me '", str32, "' ki jagah koi aur (ya uske saath koi aur bhi) select ho gaya tha — wapas aa gayi, file kisi ko bheji NAHI. Dobara try karun?"), false, false, false, null, null, 62);
                    case 21:
                        int i106 = c6515pC2.c0;
                        int i107 = c6515pC2.b0;
                        int i108 = c6515pC2.a0;
                        int i109 = c6515pC2.Z;
                        SG1 sg112 = (SG1) c6515pC2.V;
                        str36 = (String) c6515pC2.U;
                        mayaAccessibilityService10 = (MayaAccessibilityService) c6515pC2.T;
                        str37 = (String) c6515pC2.S;
                        str38 = (String) c6515pC2.R;
                        c9014zC29 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        enumC7579tT2 = enumC7579tT3;
                        rb2 = rb28;
                        str15 = "file";
                        str17 = "'";
                        j = 6000;
                        i27 = 8;
                        c6515pC23 = c6515pC2;
                        sg1 = sg112;
                        i28 = i109;
                        i24 = i108;
                        i29 = i107;
                        i30 = i106;
                        rb27 = (RB2) obj;
                        if (rb27 == null) {
                        }
                        break;
                    case 22:
                        str39 = (String) c6515pC2.Q;
                        LX2.c(obj);
                        str17 = "'";
                        return new NB2(AbstractC1815Rl1.g(str17, str39, "' select ho gaya par Send button nahi mila — wapas aa gayi, file bheji NAHI."), false, false, false, null, null, 62);
                    case 23:
                        int i110 = c6515pC2.c0;
                        i31 = c6515pC2.b0;
                        i32 = c6515pC2.a0;
                        i33 = c6515pC2.Z;
                        sg12 = (SG1) c6515pC2.V;
                        str36 = (String) c6515pC2.U;
                        mayaAccessibilityService10 = (MayaAccessibilityService) c6515pC2.T;
                        str37 = (String) c6515pC2.S;
                        str38 = (String) c6515pC2.R;
                        c9014zC29 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        i34 = i110;
                        enumC7579tT2 = enumC7579tT3;
                        j = 6000;
                        i27 = 8;
                        rb22 = rb28;
                        str40 = "file";
                        str41 = "'";
                        if (c9014zC29.S(mayaAccessibilityService10) != rb22) {
                        }
                        break;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        int i111 = c6515pC2.b0;
                        i35 = c6515pC2.a0;
                        i36 = c6515pC2.Z;
                        rb23 = (RB2) c6515pC2.W;
                        SG1 sg113 = (SG1) c6515pC2.V;
                        str36 = (String) c6515pC2.U;
                        mayaAccessibilityService10 = (MayaAccessibilityService) c6515pC2.T;
                        str37 = (String) c6515pC2.S;
                        str38 = (String) c6515pC2.R;
                        c9014zC29 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        enumC7579tT2 = enumC7579tT3;
                        j = 6000;
                        i27 = 8;
                        c6515pC23 = c6515pC2;
                        sg1 = sg113;
                        i37 = i111;
                        rb22 = rb28;
                        str40 = "file";
                        str41 = "'";
                        int i752 = i37;
                        i28 = ((Boolean) obj).booleanValue() ? 1 : 0;
                        RB2 rb292 = rb23;
                        i24 = i36;
                        i46 = i35;
                        i44 = i752;
                        str17 = str41;
                        rb2 = rb22;
                        i49 = 3;
                        i47 = 0;
                        str44 = str36;
                        sg15 = sg1;
                        c6515pC2 = c6515pC23;
                        rb26 = rb292;
                        c9014zC213 = c9014zC29;
                        i50 = 0;
                        if (i50 >= i49) {
                        }
                        int i7622 = sg15.N + 1;
                        int i7722 = i43;
                        if (i45 == 0) {
                        }
                        RB2 rb21022 = RB2.N;
                        int i7822 = i44;
                        int i7922 = i46;
                        if (rb26 != rb21022) {
                        }
                        int i8022 = i24;
                        String str6122 = "send stage=" + i7622 + " gone=" + z19 + " picker=" + (rb26 != rb21022);
                        c9014zC213.getClass();
                        i(str6122);
                        if (i45 != 0) {
                        }
                        break;
                    case 25:
                        int i112 = c6515pC2.d0;
                        int i113 = c6515pC2.c0;
                        int i114 = c6515pC2.b0;
                        i24 = c6515pC2.a0;
                        i28 = c6515pC2.Z;
                        AccessibilityNodeInfo accessibilityNodeInfo16 = (AccessibilityNodeInfo) c6515pC2.X;
                        RB2 rb212 = (RB2) c6515pC2.W;
                        SG1 sg114 = (SG1) c6515pC2.V;
                        String str85 = (String) c6515pC2.U;
                        MayaAccessibilityService mayaAccessibilityService21 = (MayaAccessibilityService) c6515pC2.T;
                        String str86 = (String) c6515pC2.S;
                        String str87 = (String) c6515pC2.R;
                        C9014zC2 c9014zC225 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        enumC7579tT2 = enumC7579tT3;
                        rb2 = rb28;
                        str42 = "file";
                        str43 = str85;
                        str17 = "'";
                        j = 6000;
                        i27 = 8;
                        i38 = i112;
                        str38 = str87;
                        i39 = i113;
                        i40 = i114;
                        rb24 = rb212;
                        sg13 = sg114;
                        mayaAccessibilityService10 = mayaAccessibilityService21;
                        str37 = str86;
                        accessibilityNodeInfo7 = accessibilityNodeInfo16;
                        c9014zC210 = c9014zC225;
                        AccessibilityNodeInfo accessibilityNodeInfo112 = accessibilityNodeInfo7;
                        C6515pC2 c6515pC262 = c6515pC2;
                        int i812 = i24;
                        int i822 = i28;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 26:
                        C9014zC2 c9014zC226 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        c9014zC211 = c9014zC226;
                        return g(c9014zC211, EnumC9206zy2.STOPPED, null, null, "file", null, null, 54);
                    case 27:
                        int i115 = c6515pC2.d0;
                        int i116 = c6515pC2.c0;
                        int i117 = c6515pC2.b0;
                        i24 = c6515pC2.a0;
                        i28 = c6515pC2.Z;
                        RB2 rb213 = (RB2) c6515pC2.W;
                        SG1 sg115 = (SG1) c6515pC2.V;
                        String str88 = (String) c6515pC2.U;
                        MayaAccessibilityService mayaAccessibilityService22 = (MayaAccessibilityService) c6515pC2.T;
                        String str89 = (String) c6515pC2.S;
                        String str90 = (String) c6515pC2.R;
                        c9014zC212 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        enumC7579tT2 = enumC7579tT3;
                        rb2 = rb28;
                        sg14 = sg115;
                        str43 = str88;
                        str42 = "file";
                        mayaAccessibilityService10 = mayaAccessibilityService22;
                        str17 = "'";
                        j = 6000;
                        i27 = 8;
                        str37 = str89;
                        str38 = str90;
                        i39 = i116;
                        i41 = i115;
                        i42 = i117;
                        rb25 = rb213;
                        Boolean bool42 = (Boolean) obj;
                        if (bool42 == null) {
                        }
                        if (booleanValue2 != 0) {
                        }
                        break;
                    case 28:
                        i41 = c6515pC2.e0;
                        int i118 = c6515pC2.d0;
                        i48 = c6515pC2.c0;
                        int i119 = c6515pC2.b0;
                        int i120 = c6515pC2.a0;
                        int i121 = c6515pC2.Z;
                        RB2 rb214 = (RB2) c6515pC2.W;
                        SG1 sg116 = (SG1) c6515pC2.V;
                        String str91 = (String) c6515pC2.U;
                        MayaAccessibilityService mayaAccessibilityService23 = (MayaAccessibilityService) c6515pC2.T;
                        String str92 = (String) c6515pC2.S;
                        String str93 = (String) c6515pC2.R;
                        C9014zC2 c9014zC227 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        c9014zC213 = c9014zC227;
                        enumC7579tT2 = enumC7579tT3;
                        i47 = i118;
                        rb2 = rb28;
                        sg15 = sg116;
                        str42 = "file";
                        str17 = "'";
                        j = 6000;
                        i27 = 8;
                        mayaAccessibilityService11 = mayaAccessibilityService23;
                        str37 = str92;
                        rb26 = rb214;
                        str44 = str91;
                        i46 = i119;
                        str38 = str93;
                        i28 = i121;
                        i24 = i120;
                        str40 = str42;
                        i49 = 3;
                        int i852 = i48;
                        mayaAccessibilityService10 = mayaAccessibilityService11;
                        i50 = i41 + 1;
                        i44 = i852;
                        if (i50 >= i49) {
                        }
                        int i76222 = sg15.N + 1;
                        int i77222 = i43;
                        if (i45 == 0) {
                        }
                        RB2 rb210222 = RB2.N;
                        int i78222 = i44;
                        int i79222 = i46;
                        if (rb26 != rb210222) {
                        }
                        int i80222 = i24;
                        String str61222 = "send stage=" + i76222 + " gone=" + z19 + " picker=" + (rb26 != rb210222);
                        c9014zC213.getClass();
                        i(str61222);
                        if (i45 != 0) {
                        }
                        break;
                    case 29:
                        LX2.c(obj);
                        return new NB2("Share list ka Send dabaya par WhatsApp aage nahi badha — wapas aa gayi, file bheji NAHI.", false, false, false, null, null, 62);
                    case 30:
                        LX2.c(obj);
                        return new NB2("WhatsApp ka Send button tik nahi raha tha, dabaya hi nahi — wapas aa gayi, file bheji NAHI.", false, false, false, null, null, 62);
                    case 31:
                        int i122 = c6515pC2.Z;
                        SG1 sg117 = (SG1) c6515pC2.V;
                        String str94 = (String) c6515pC2.U;
                        mayaAccessibilityService12 = (MayaAccessibilityService) c6515pC2.T;
                        str46 = (String) c6515pC2.S;
                        String str95 = (String) c6515pC2.R;
                        C9014zC2 c9014zC228 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        enumC7579tT2 = enumC7579tT3;
                        str35 = str95;
                        z12 = true;
                        str45 = str94;
                        c6515pC24 = c6515pC2;
                        c9014zC214 = c9014zC228;
                        i54 = i122;
                        sg16 = sg117;
                        str47 = (String) obj;
                        if (str47 == null) {
                            break;
                        }
                        if (str47 != null) {
                        }
                        str48 = str47;
                        sg17 = sg16;
                        i55 = i67;
                        z13 = false;
                        if (AbstractC2396Xa2.p(str46)) {
                        }
                        if (str48 != null) {
                        }
                        if (i55 == 0) {
                        }
                        String str6022 = "landed chat=" + z18 + " title_ok=" + z12 + " presses=" + sg17.N + " caption=" + z14 + " retry=" + z13;
                        c9014zC214.getClass();
                        i(str6022);
                        StringBuilder sb32 = new StringBuilder();
                        if (!z14) {
                        }
                        if (z13) {
                        }
                        String sb222 = sb32.toString();
                        if (str48 == null) {
                        }
                        break;
                    case 32:
                        i55 = c6515pC2.a0;
                        i54 = c6515pC2.Z;
                        str48 = (String) c6515pC2.V;
                        sg17 = (SG1) c6515pC2.U;
                        str45 = (String) c6515pC2.T;
                        str46 = (String) c6515pC2.S;
                        String str96 = (String) c6515pC2.R;
                        c9014zC214 = (C9014zC2) c6515pC2.Q;
                        LX2.c(obj);
                        str35 = str96;
                        z12 = true;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c6515pC2 = new C6515pC2(this, cs);
        Object obj2 = c6515pC2.f0;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        i = c6515pC2.h0;
        RB2 rb282 = RB2.P;
        String str492 = "";
        switch (i) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0025. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0242 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Q(String str, String str2, boolean z, boolean z2, CS cs) {
        C7014rC2 c7014rC2;
        boolean z3;
        Object a;
        C9014zC2 c9014zC2;
        String str3;
        String str4;
        boolean z4;
        MayaAccessibilityService mayaAccessibilityService;
        C9014zC2 c9014zC22;
        String str5;
        String str6;
        MayaAccessibilityService mayaAccessibilityService2;
        MayaAccessibilityService mayaAccessibilityService3;
        boolean z5;
        boolean z6;
        String str7;
        String str8;
        C9014zC2 c9014zC23;
        C9014zC2 c9014zC24;
        String str9;
        MayaAccessibilityService mayaAccessibilityService4;
        C9014zC2 c9014zC25;
        String str10;
        String str11;
        boolean z7;
        MayaAccessibilityService mayaAccessibilityService5;
        C9014zC2 c9014zC26;
        String str12;
        String str13;
        boolean z8;
        Object u;
        boolean z9;
        String str14;
        String str15;
        MayaAccessibilityService mayaAccessibilityService6;
        boolean z10;
        C9014zC2 c9014zC27;
        PB2 pb2;
        PB2 pb22;
        String str16;
        C9014zC2 c9014zC28;
        MayaAccessibilityService mayaAccessibilityService7;
        AbstractC4320gR abstractC4320gR;
        PB2 pb23;
        PB2 pb24;
        OB2 ob2;
        String str17;
        String c0;
        AbstractC4320gR abstractC4320gR2;
        C9014zC2 c9014zC29;
        PB2 pb25;
        if (cs instanceof C7014rC2) {
            c7014rC2 = (C7014rC2) cs;
            int i = c7014rC2.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7014rC2.a0 = i - Integer.MIN_VALUE;
                Object obj = c7014rC2.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                switch (c7014rC2.a0) {
                    case 0:
                        LX2.c(obj);
                        c7014rC2.Q = this;
                        c7014rC2.R = str;
                        c7014rC2.S = str2;
                        z3 = z;
                        c7014rC2.W = z3;
                        c7014rC2.X = z2;
                        c7014rC2.a0 = 1;
                        a = C3707e.a.a(2500L, c7014rC2);
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c9014zC2 = this;
                        str3 = str;
                        obj = a;
                        str4 = str2;
                        z4 = z2;
                        mayaAccessibilityService = (MayaAccessibilityService) obj;
                        if (mayaAccessibilityService != null) {
                            c9014zC2.getClass();
                            return X();
                        }
                        if (!c9014zC2.p()) {
                            return g(c9014zC2, EnumC9206zy2.NOT_INSTALLED, null, null, null, null, null, 62);
                        }
                        String obj2 = AbstractC1564Pa2.s0(str3).toString();
                        int i2 = 0;
                        for (int i3 = 0; i3 < obj2.length(); i3++) {
                            if (Character.isDigit(obj2.charAt(i3))) {
                                i2++;
                            }
                        }
                        if (i2 >= 7) {
                            for (int i4 = 0; i4 < obj2.length(); i4++) {
                                char charAt = obj2.charAt(i4);
                                if (Character.isDigit(charAt) || AbstractC1564Pa2.y("+-() .", charAt)) {
                                }
                            }
                            c7014rC2.Q = null;
                            c7014rC2.R = null;
                            c7014rC2.S = null;
                            c7014rC2.a0 = 2;
                            obj = c9014zC2.R(str3, str4, "", "", c7014rC2);
                            return obj == enumC7579tT ? enumC7579tT : obj;
                        }
                        if (z3) {
                            mayaAccessibilityService3 = mayaAccessibilityService;
                            z5 = z4;
                            z6 = z3;
                            str7 = str4;
                            str8 = null;
                            c9014zC23 = c9014zC2;
                            str5 = str3;
                            c9014zC24 = c9014zC23;
                            if (!z6 || z5 || !c9014zC24.k().equals("com.whatsapp")) {
                                String str18 = str5;
                                str9 = str8;
                                mayaAccessibilityService4 = mayaAccessibilityService3;
                                c9014zC25 = c9014zC24;
                                str10 = str18;
                                str11 = str7;
                                C5366kc c5366kc = new C5366kc(str9);
                                c7014rC2.Q = c9014zC25;
                                c7014rC2.R = str10;
                                c7014rC2.S = str11;
                                c7014rC2.T = mayaAccessibilityService4;
                                c7014rC2.U = null;
                                c7014rC2.W = z6;
                                c7014rC2.X = z5;
                                c7014rC2.a0 = 5;
                                MayaAccessibilityService mayaAccessibilityService8 = mayaAccessibilityService4;
                                String str19 = str11;
                                String str20 = str10;
                                C9014zC2 c9014zC210 = c9014zC25;
                                u = u(c9014zC25, mayaAccessibilityService4, str10, z6, c5366kc, null, c7014rC2, 32);
                                if (u != enumC7579tT) {
                                    return enumC7579tT;
                                }
                                z9 = z6;
                                str14 = str20;
                                str15 = str19;
                                mayaAccessibilityService6 = mayaAccessibilityService8;
                                z10 = z5;
                                obj = u;
                                c9014zC27 = c9014zC210;
                                pb22 = (PB2) obj;
                                if (!(pb22 instanceof OB2)) {
                                    String str21 = ((OB2) pb22).b;
                                    if (str21 == null) {
                                        str21 = str14;
                                    }
                                    c7014rC2.Q = pb22;
                                    c7014rC2.R = null;
                                    c7014rC2.S = null;
                                    c7014rC2.T = null;
                                    c7014rC2.a0 = 6;
                                    Object e0 = c9014zC27.e0(mayaAccessibilityService6, str21, str15, z10, c7014rC2);
                                    if (e0 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    pb23 = pb22;
                                    obj = e0;
                                    pb24 = (PB2) obj;
                                    return (!(pb24 instanceof OB2) || (str17 = (ob2 = (OB2) pb23).c) == null) ? pb24 : new OB2(AT0.i("Message bhej diya — WhatsApp me '", str17, "' ki chat '", ob2.b, "' naam se hai (ek hi insaan, do naam se saved), usi me gaya. User ko ye naam bata do."), ((OB2) pb24).b, ob2.c);
                                }
                                if (z9 || !(pb22 instanceof NB2) || !((NB2) pb22).c) {
                                    return pb22;
                                }
                                try {
                                    mayaAccessibilityService6.performGlobalAction(1);
                                } catch (Throwable unused) {
                                }
                                AbstractC4320gR u2 = L03.u(c9014zC27.a, str14);
                                if (!(u2 instanceof C3568dR)) {
                                    if (!(u2 instanceof C3317cR)) {
                                        return new NB2(AbstractC1815Rl1.g("WhatsApp me '", str14, "' naam NAHI mila, contacts me bhi nahi — kuch bheja NAHI. User se sahi naam ya number poochho."), true, false, false, null, null, 60);
                                    }
                                    List list = ((C3317cR) u2).a;
                                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((C3067bR) it.next()).a);
                                    }
                                    List list2 = TQ.a;
                                    long currentTimeMillis = System.currentTimeMillis();
                                    TQ.a = arrayList;
                                    TQ.b = currentTimeMillis;
                                    return new NB2(AT0.i("WhatsApp search me '", str14, "' naam NAHI mila, kuch bheja NAHI. Contacts me ye mile: ", SK.R(arrayList, ", ", null, null, null, 62), ". User se poochho kisko bhejna hai, phir whatsapp_send_message usi exact naam se dobara bulao."), true, false, false, null, null, 60);
                                }
                                List list3 = TQ.a;
                                C3568dR c3568dR = (C3568dR) u2;
                                String str22 = c3568dR.a.a;
                                if (System.currentTimeMillis() - TQ.b <= 120000) {
                                    String obj3 = AbstractC1564Pa2.s0(str14).toString();
                                    List<String> list4 = TQ.a;
                                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                        for (String str23 : list4) {
                                            if (AbstractC2396Xa2.o(str23, str22) && AbstractC2396Xa2.o(str23, obj3)) {
                                                str16 = c3568dR.a.b;
                                                c7014rC2.Q = c9014zC27;
                                                c7014rC2.R = str15;
                                                c7014rC2.S = mayaAccessibilityService6;
                                                c7014rC2.T = u2;
                                                c7014rC2.U = c9014zC27;
                                                c7014rC2.V = str16;
                                                c7014rC2.a0 = 7;
                                                UU1 uu1 = IW1.g;
                                                Object i5 = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(uu1, uu1.d(c9014zC27.a).a).O).c(), 10), c7014rC2);
                                                if (i5 == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                c9014zC28 = c9014zC27;
                                                mayaAccessibilityService7 = mayaAccessibilityService6;
                                                abstractC4320gR = u2;
                                                obj = i5;
                                                c9014zC27.getClass();
                                                c0 = c0(str16, (String) obj);
                                                if (c0 != null) {
                                                    return g(c9014zC28, EnumC9206zy2.BAD_NUMBER, null, ((C3568dR) abstractC4320gR).a.a, null, null, null, 58);
                                                }
                                                String str24 = ((C3568dR) abstractC4320gR).a.a;
                                                c7014rC2.Q = c9014zC28;
                                                c7014rC2.R = abstractC4320gR;
                                                c7014rC2.S = null;
                                                c7014rC2.T = null;
                                                c7014rC2.U = null;
                                                c7014rC2.V = null;
                                                c7014rC2.a0 = 8;
                                                obj = c9014zC28.V(mayaAccessibilityService7, c0, str15, str24, c7014rC2);
                                                if (obj == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                abstractC4320gR2 = abstractC4320gR;
                                                c9014zC29 = c9014zC28;
                                                pb25 = (PB2) obj;
                                                return ((pb25 instanceof NB2) && SK.D(c, ((NB2) pb25).f)) ? g(c9014zC29, EnumC9206zy2.NO_WHATSAPP_CHAT, null, ((C3568dR) abstractC4320gR2).a.a, null, null, null, 58) : pb25;
                                            }
                                        }
                                    }
                                }
                                List list5 = TQ.a;
                                List singletonList = Collections.singletonList(c3568dR.a.a);
                                long currentTimeMillis2 = System.currentTimeMillis();
                                TQ.a = singletonList;
                                TQ.b = currentTimeMillis2;
                                String str25 = c3568dR.a.a;
                                StringBuilder o = AbstractC8195vw.o("WhatsApp search me '", str14, "' naam NAHI mila, kuch bheja NAHI. Contacts me '", str25, "' hai. User se poochho: \"'");
                                AbstractC3637di0.o(o, str14, "' naam nahi mila — kya '", str25, "' ko bhejun?\" Haan bole to whatsapp_send_message dobara name='");
                                return new NB2(AbstractC6454oy.g(o, str25, "' ke saath bulao."), true, false, false, null, null, 60);
                            }
                            String str26 = str8 == null ? str5 : str8;
                            c7014rC2.Q = c9014zC24;
                            c7014rC2.R = str5;
                            c7014rC2.S = str7;
                            c7014rC2.T = mayaAccessibilityService3;
                            c7014rC2.U = str8;
                            c7014rC2.W = z6;
                            c7014rC2.X = z5;
                            c7014rC2.a0 = 4;
                            String str27 = str5;
                            String str28 = str7;
                            Object G = c9014zC24.G(mayaAccessibilityService3, str26, str5, str7, c7014rC2);
                            if (G == enumC7579tT) {
                                return enumC7579tT;
                            }
                            z7 = z6;
                            str9 = str8;
                            mayaAccessibilityService5 = mayaAccessibilityService3;
                            c9014zC26 = c9014zC24;
                            str12 = str27;
                            str13 = str28;
                            z8 = z5;
                            obj = G;
                            pb2 = (PB2) obj;
                            if (pb2 == null) {
                                return pb2;
                            }
                            z5 = z8;
                            z6 = z7;
                            c9014zC25 = c9014zC26;
                            str10 = str12;
                            str11 = str13;
                            mayaAccessibilityService4 = mayaAccessibilityService5;
                            C5366kc c5366kc2 = new C5366kc(str9);
                            c7014rC2.Q = c9014zC25;
                            c7014rC2.R = str10;
                            c7014rC2.S = str11;
                            c7014rC2.T = mayaAccessibilityService4;
                            c7014rC2.U = null;
                            c7014rC2.W = z6;
                            c7014rC2.X = z5;
                            c7014rC2.a0 = 5;
                            MayaAccessibilityService mayaAccessibilityService82 = mayaAccessibilityService4;
                            String str192 = str11;
                            String str202 = str10;
                            C9014zC2 c9014zC2102 = c9014zC25;
                            u = u(c9014zC25, mayaAccessibilityService4, str10, z6, c5366kc2, null, c7014rC2, 32);
                            if (u != enumC7579tT) {
                            }
                        } else {
                            c7014rC2.Q = c9014zC2;
                            c7014rC2.R = str3;
                            c7014rC2.S = str4;
                            c7014rC2.T = mayaAccessibilityService;
                            c7014rC2.W = z3;
                            c7014rC2.X = z4;
                            c7014rC2.a0 = 3;
                            Object h = KX2.h(AbstractC7349sY.b, new C5765mC2(c9014zC2, str3, null), c7014rC2);
                            if (h == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c9014zC22 = c9014zC2;
                            str5 = str3;
                            str6 = str4;
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            obj = h;
                            str8 = (String) obj;
                            z5 = z4;
                            z6 = z3;
                            mayaAccessibilityService3 = mayaAccessibilityService2;
                            c9014zC23 = c9014zC22;
                            str7 = str6;
                            c9014zC24 = c9014zC23;
                            if (!z6) {
                            }
                            String str182 = str5;
                            str9 = str8;
                            mayaAccessibilityService4 = mayaAccessibilityService3;
                            c9014zC25 = c9014zC24;
                            str10 = str182;
                            str11 = str7;
                            C5366kc c5366kc22 = new C5366kc(str9);
                            c7014rC2.Q = c9014zC25;
                            c7014rC2.R = str10;
                            c7014rC2.S = str11;
                            c7014rC2.T = mayaAccessibilityService4;
                            c7014rC2.U = null;
                            c7014rC2.W = z6;
                            c7014rC2.X = z5;
                            c7014rC2.a0 = 5;
                            MayaAccessibilityService mayaAccessibilityService822 = mayaAccessibilityService4;
                            String str1922 = str11;
                            String str2022 = str10;
                            C9014zC2 c9014zC21022 = c9014zC25;
                            u = u(c9014zC25, mayaAccessibilityService4, str10, z6, c5366kc22, null, c7014rC2, 32);
                            if (u != enumC7579tT) {
                            }
                        }
                        break;
                    case 1:
                        z4 = c7014rC2.X;
                        z3 = c7014rC2.W;
                        str4 = (String) c7014rC2.S;
                        str3 = (String) c7014rC2.R;
                        c9014zC2 = (C9014zC2) c7014rC2.Q;
                        LX2.c(obj);
                        mayaAccessibilityService = (MayaAccessibilityService) obj;
                        if (mayaAccessibilityService != null) {
                        }
                        break;
                    case 2:
                        LX2.c(obj);
                    case 3:
                        z4 = c7014rC2.X;
                        z3 = c7014rC2.W;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c7014rC2.T;
                        str6 = (String) c7014rC2.S;
                        str5 = (String) c7014rC2.R;
                        c9014zC22 = (C9014zC2) c7014rC2.Q;
                        LX2.c(obj);
                        str8 = (String) obj;
                        z5 = z4;
                        z6 = z3;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        c9014zC23 = c9014zC22;
                        str7 = str6;
                        c9014zC24 = c9014zC23;
                        if (!z6) {
                        }
                        String str1822 = str5;
                        str9 = str8;
                        mayaAccessibilityService4 = mayaAccessibilityService3;
                        c9014zC25 = c9014zC24;
                        str10 = str1822;
                        str11 = str7;
                        C5366kc c5366kc222 = new C5366kc(str9);
                        c7014rC2.Q = c9014zC25;
                        c7014rC2.R = str10;
                        c7014rC2.S = str11;
                        c7014rC2.T = mayaAccessibilityService4;
                        c7014rC2.U = null;
                        c7014rC2.W = z6;
                        c7014rC2.X = z5;
                        c7014rC2.a0 = 5;
                        MayaAccessibilityService mayaAccessibilityService8222 = mayaAccessibilityService4;
                        String str19222 = str11;
                        String str20222 = str10;
                        C9014zC2 c9014zC210222 = c9014zC25;
                        u = u(c9014zC25, mayaAccessibilityService4, str10, z6, c5366kc222, null, c7014rC2, 32);
                        if (u != enumC7579tT) {
                        }
                        break;
                    case 4:
                        z8 = c7014rC2.X;
                        z7 = c7014rC2.W;
                        str9 = (String) c7014rC2.U;
                        mayaAccessibilityService5 = (MayaAccessibilityService) c7014rC2.T;
                        str13 = (String) c7014rC2.S;
                        str12 = (String) c7014rC2.R;
                        c9014zC26 = (C9014zC2) c7014rC2.Q;
                        LX2.c(obj);
                        pb2 = (PB2) obj;
                        if (pb2 == null) {
                        }
                        break;
                    case 5:
                        boolean z11 = c7014rC2.X;
                        z9 = c7014rC2.W;
                        mayaAccessibilityService6 = (MayaAccessibilityService) c7014rC2.T;
                        str15 = (String) c7014rC2.S;
                        str14 = (String) c7014rC2.R;
                        C9014zC2 c9014zC211 = (C9014zC2) c7014rC2.Q;
                        LX2.c(obj);
                        z10 = z11;
                        c9014zC27 = c9014zC211;
                        pb22 = (PB2) obj;
                        if (!(pb22 instanceof OB2)) {
                        }
                        break;
                    case 6:
                        pb23 = (PB2) c7014rC2.Q;
                        LX2.c(obj);
                        pb24 = (PB2) obj;
                        if (pb24 instanceof OB2) {
                            return pb24;
                        }
                    case 7:
                        str16 = c7014rC2.V;
                        C9014zC2 c9014zC212 = (C9014zC2) c7014rC2.U;
                        AbstractC4320gR abstractC4320gR3 = (AbstractC4320gR) c7014rC2.T;
                        mayaAccessibilityService7 = (MayaAccessibilityService) c7014rC2.S;
                        String str29 = (String) c7014rC2.R;
                        C9014zC2 c9014zC213 = (C9014zC2) c7014rC2.Q;
                        LX2.c(obj);
                        c9014zC28 = c9014zC213;
                        str15 = str29;
                        c9014zC27 = c9014zC212;
                        abstractC4320gR = abstractC4320gR3;
                        c9014zC27.getClass();
                        c0 = c0(str16, (String) obj);
                        if (c0 != null) {
                        }
                        break;
                    case 8:
                        abstractC4320gR2 = (AbstractC4320gR) c7014rC2.R;
                        c9014zC29 = (C9014zC2) c7014rC2.Q;
                        LX2.c(obj);
                        pb25 = (PB2) obj;
                        if (pb25 instanceof NB2) {
                            return pb25;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c7014rC2 = new C7014rC2(this, cs);
        Object obj4 = c7014rC2.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        switch (c7014rC2.a0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(String str, String str2, String str3, String str4, CS cs) {
        C7264sC2 c7264sC2;
        int i;
        String str5;
        String str6;
        String str7;
        Object a;
        C9014zC2 c9014zC2;
        Object obj;
        String str8;
        MayaAccessibilityService mayaAccessibilityService;
        String str9;
        String str10;
        String str11;
        C9014zC2 c9014zC22;
        String str12;
        MayaAccessibilityService mayaAccessibilityService2;
        String c0;
        if (cs instanceof C7264sC2) {
            c7264sC2 = (C7264sC2) cs;
            int i2 = c7264sC2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7264sC2.X = i2 - Integer.MIN_VALUE;
                C7264sC2 c7264sC22 = c7264sC2;
                Object obj2 = c7264sC22.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7264sC22.X;
                if (i != 0) {
                    LX2.c(obj2);
                    c7264sC22.Q = this;
                    str5 = str;
                    c7264sC22.R = str5;
                    str6 = str2;
                    c7264sC22.S = str6;
                    c7264sC22.T = str3;
                    str7 = str4;
                    c7264sC22.U = str7;
                    c7264sC22.X = 1;
                    a = C3707e.a.a(2500L, c7264sC22);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC2 = this;
                    obj = a;
                    str8 = str3;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                LX2.c(obj2);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mayaAccessibilityService2 = (MayaAccessibilityService) c7264sC22.U;
                        str10 = c7264sC22.T;
                        str11 = c7264sC22.S;
                        str12 = c7264sC22.R;
                        c9014zC22 = c7264sC22.Q;
                        LX2.c(obj2);
                        str9 = str12;
                        c9014zC2 = c9014zC22;
                        str7 = (String) obj2;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        c9014zC2.getClass();
                        c0 = c0(str9, str7);
                        if (c0 == null) {
                            return g(c9014zC2, EnumC9206zy2.BAD_NUMBER, null, null, null, str9, null, 46);
                        }
                        if (!AbstractC2396Xa2.p(str10)) {
                            str9 = str10;
                        }
                        c7264sC22.Q = null;
                        c7264sC22.R = null;
                        c7264sC22.S = null;
                        c7264sC22.T = null;
                        c7264sC22.U = null;
                        c7264sC22.X = 3;
                        obj2 = c9014zC2.V(mayaAccessibilityService, c0, str11, str9, c7264sC22);
                        return obj2 == enumC7579tT ? enumC7579tT : obj2;
                    }
                    String str13 = (String) c7264sC22.U;
                    str8 = c7264sC22.T;
                    String str14 = c7264sC22.S;
                    String str15 = c7264sC22.R;
                    c9014zC2 = c7264sC22.Q;
                    LX2.c(obj2);
                    obj = obj2;
                    str5 = str15;
                    str7 = str13;
                    str6 = str14;
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    c9014zC2.getClass();
                    return X();
                }
                if (!c9014zC2.p()) {
                    return g(c9014zC2, EnumC9206zy2.NOT_INSTALLED, null, null, null, null, null, 62);
                }
                if (AbstractC2396Xa2.p(str7)) {
                    c7264sC22.Q = c9014zC2;
                    c7264sC22.R = str5;
                    c7264sC22.S = str6;
                    c7264sC22.T = str8;
                    c7264sC22.U = mayaAccessibilityService;
                    c7264sC22.X = 2;
                    UU1 uu1 = IW1.g;
                    Object i3 = AbstractC7070rQ2.i(new C4987j6(((FU) UU1.a(uu1, uu1.d(c9014zC2.a).a).O).c(), 10), c7264sC22);
                    if (i3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC22 = c9014zC2;
                    str12 = str5;
                    obj2 = i3;
                    str10 = str8;
                    str11 = str6;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    str9 = str12;
                    c9014zC2 = c9014zC22;
                    str7 = (String) obj2;
                    mayaAccessibilityService = mayaAccessibilityService2;
                    c9014zC2.getClass();
                    c0 = c0(str9, str7);
                    if (c0 == null) {
                    }
                } else {
                    str9 = str5;
                    str10 = str8;
                    str11 = str6;
                    c9014zC2.getClass();
                    c0 = c0(str9, str7);
                    if (c0 == null) {
                    }
                }
            }
        }
        c7264sC2 = new C7264sC2(this, cs);
        C7264sC2 c7264sC222 = c7264sC2;
        Object obj22 = c7264sC222.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7264sC222.X;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj;
        if (mayaAccessibilityService != null) {
        }
    }

    public final RB2 S(MayaAccessibilityService mayaAccessibilityService) {
        if (!TX2.b(mayaAccessibilityService.J(), k())) {
            return null;
        }
        if (h(mayaAccessibilityService) != null) {
            return B(mayaAccessibilityService).isEmpty() ^ true ? RB2.N : RB2.O;
        }
        if (v(mayaAccessibilityService) != null) {
            return RB2.P;
        }
        return null;
    }

    public final EnumC8706xy2 T(MayaAccessibilityService mayaAccessibilityService, String str) {
        String obj;
        if (!m(mayaAccessibilityService)) {
            return EnumC8706xy2.Q;
        }
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/entry", mayaAccessibilityService);
        if (e2 == null && (e2 = mayaAccessibilityService.r()) == null) {
            return EnumC8706xy2.P;
        }
        CharSequence text = e2.getText();
        String obj2 = (text == null || (obj = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj).toString();
        if (obj2 == null) {
            obj2 = "";
        }
        boolean p = AbstractC2396Xa2.p(obj2);
        EnumC8706xy2 enumC8706xy2 = EnumC8706xy2.N;
        if (p) {
            return enumC8706xy2;
        }
        String h = AbstractC8195vw.h(str, 20);
        return (!(AbstractC2396Xa2.p(h) ^ true) || AbstractC1564Pa2.x(obj2, h, true)) ? EnumC8706xy2.O : enumC8706xy2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0032. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /* JADX WARN: Type inference failed for: r10v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0149 -> B:14:0x0221). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0218 -> B:13:0x021b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum U(MayaAccessibilityService mayaAccessibilityService, String str, long j, boolean z, CS cs) {
        C7514tC2 c7514tC2;
        int i;
        boolean z2;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService2;
        int i2;
        MayaAccessibilityService mayaAccessibilityService3;
        C9014zC2 c9014zC22;
        String str2;
        int i3;
        int i4;
        EnumC9206zy2 enumC9206zy2;
        QG1 qg1;
        int i5;
        int i6;
        int i7;
        QG1 qg12;
        MayaAccessibilityService mayaAccessibilityService4;
        String str3;
        C9014zC2 c9014zC23;
        long j2;
        int i8;
        C9014zC2 c9014zC24;
        Boolean bool;
        String str4 = str;
        int i9 = 1;
        ?? r10 = 1;
        int i10 = 2;
        if (cs instanceof C7514tC2) {
            c7514tC2 = (C7514tC2) cs;
            int i11 = c7514tC2.a0;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7514tC2.a0 = i11 - Integer.MIN_VALUE;
                C7514tC2 c7514tC22 = c7514tC2;
                Object obj = c7514tC22.Y;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7514tC22.a0;
                EnumC9206zy2 enumC9206zy22 = EnumC9206zy2.BOX_UNREADABLE;
                EnumC9206zy2 enumC9206zy23 = EnumC9206zy2.LEFT;
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        InterfaceC0439Ef0 c3260cC2 = new C3260cC2(this, mayaAccessibilityService, str4, i10);
                        c7514tC22.Q = this;
                        c7514tC22.R = mayaAccessibilityService;
                        c7514tC22.S = str4;
                        c7514tC22.U = z;
                        c7514tC22.a0 = 1;
                        MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.U;
                        obj = mayaAccessibilityService.a0(j, 250L, c3260cC2, c7514tC22);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z2 = z;
                        c9014zC2 = this;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        if (((EnumC8706xy2) obj) == EnumC8706xy2.O) {
                            EnumC8706xy2 T = c9014zC2.T(mayaAccessibilityService2, str4);
                            File file = W5.a;
                            W5.c("WA send verdict=not_ready state=".concat(T.name().toLowerCase(Locale.ROOT)));
                            int ordinal = T.ordinal();
                            if (ordinal == 0) {
                                i2 = 3;
                                enumC9206zy2 = EnumC9206zy2.NEVER_TYPED;
                            } else if (ordinal == 1) {
                                i2 = 3;
                                enumC9206zy2 = null;
                            } else if (ordinal != 2) {
                                i2 = 3;
                                if (ordinal != 3) {
                                    throw new RuntimeException();
                                }
                                enumC9206zy2 = z2 ? enumC9206zy23 : EnumC9206zy2.NOT_IN_FRONT;
                            } else {
                                i2 = 3;
                                enumC9206zy2 = enumC9206zy22;
                            }
                            if (enumC9206zy2 != null) {
                                return enumC9206zy2;
                            }
                        } else {
                            i2 = 3;
                        }
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        c9014zC22 = c9014zC2;
                        str2 = str4;
                        i3 = 0;
                        i4 = i2;
                        qg1 = new Object();
                        EnumC9206zy2 enumC9206zy24 = EnumC9206zy2.SCREEN_CHANGED;
                        if (i3 >= i4) {
                            EnumC8706xy2 T2 = c9014zC22.T(mayaAccessibilityService3, str2);
                            File file2 = W5.a;
                            W5.c("WA send verdict=end tapped=" + qg1.N + " state=" + T2.name().toLowerCase(Locale.ROOT));
                            boolean z3 = qg1.N;
                            int ordinal2 = T2.ordinal();
                            if (ordinal2 == 0) {
                                if (z3) {
                                    return null;
                                }
                                return enumC9206zy24;
                            }
                            if (ordinal2 == 1) {
                                return z3 ? EnumC9206zy2.PRESS_NOT_TAKEN : EnumC9206zy2.NO_SEND_BUTTON;
                            }
                            if (ordinal2 == 2) {
                                return z3 ? EnumC9206zy2.PRESSED_UNSURE : enumC9206zy22;
                            }
                            if (ordinal2 == 3) {
                                return z3 ? EnumC9206zy2.LEFT_UNSURE : enumC9206zy23;
                            }
                            throw new RuntimeException();
                        }
                        int ordinal3 = c9014zC22.T(mayaAccessibilityService3, str2).ordinal();
                        if (ordinal3 == 0) {
                            File file3 = W5.a;
                            W5.c("WA send verdict=" + (qg1.N ? "sent" : "gone_untapped") + " attempt=" + i3);
                            if (qg1.N) {
                                return null;
                            }
                            return enumC9206zy24;
                        }
                        if (ordinal3 == i9) {
                            j2 = 500;
                            c7514tC22.Q = c9014zC22;
                            c7514tC22.R = mayaAccessibilityService3;
                            c7514tC22.S = str2;
                            c7514tC22.T = qg1;
                            c7514tC22.V = i4;
                            c7514tC22.W = i3;
                            c7514tC22.X = i3;
                            c7514tC22.a0 = i2;
                            int i12 = i4;
                            Object b0 = c9014zC22.b0(mayaAccessibilityService3, 2500L, c7514tC22);
                            if (b0 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i7 = i12;
                            mayaAccessibilityService4 = mayaAccessibilityService3;
                            c9014zC23 = c9014zC22;
                            str3 = str2;
                            qg12 = qg1;
                            obj = b0;
                            i6 = i3;
                            r10 = i9;
                            if (((Boolean) obj).booleanValue()) {
                                qg12.N = r10;
                                InterfaceC0439Ef0 c3260cC22 = new C3260cC2(c9014zC23, mayaAccessibilityService4, str3, r10);
                                c7514tC22.Q = c9014zC23;
                                c7514tC22.R = mayaAccessibilityService4;
                                c7514tC22.S = str3;
                                c7514tC22.T = qg12;
                                c7514tC22.V = i7;
                                c7514tC22.W = i6;
                                c7514tC22.X = i3;
                                c7514tC22.a0 = 4;
                                MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.U;
                                obj = mayaAccessibilityService4.a0(2500L, 250L, c3260cC22, c7514tC22);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                bool = (Boolean) obj;
                                if (bool == null ? bool.booleanValue() : false) {
                                    File file4 = W5.a;
                                    W5.c("WA send verdict=sent attempt=" + i3);
                                    return null;
                                }
                            }
                            ConcurrentHashMap concurrentHashMap = NT1.a;
                            c7514tC22.Q = c9014zC23;
                            c7514tC22.R = mayaAccessibilityService4;
                            c7514tC22.S = str3;
                            c7514tC22.T = qg12;
                            c7514tC22.V = i7;
                            c7514tC22.W = i6;
                            c7514tC22.a0 = 5;
                            obj = NT1.f(c7514tC22);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i3 = i6;
                            i8 = i7;
                            c9014zC24 = c9014zC23;
                            if (!((Boolean) obj).booleanValue()) {
                                return EnumC9206zy2.STOPPED;
                            }
                            c7514tC22.Q = c9014zC24;
                            c7514tC22.R = mayaAccessibilityService4;
                            c7514tC22.S = str3;
                            c7514tC22.T = qg12;
                            c7514tC22.V = i8;
                            c7514tC22.W = i3;
                            c7514tC22.a0 = 6;
                            if (AbstractC4040fJ2.d(j2, c7514tC22) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            qg1 = qg12;
                            str2 = str3;
                            mayaAccessibilityService3 = mayaAccessibilityService4;
                            c9014zC22 = c9014zC24;
                            i4 = i8;
                            i5 = 1;
                            i3 += i5;
                            i9 = i5;
                            i2 = 3;
                            i10 = 2;
                            qg1 = qg1;
                            EnumC9206zy2 enumC9206zy242 = EnumC9206zy2.SCREEN_CHANGED;
                            if (i3 >= i4) {
                            }
                        } else {
                            if (ordinal3 == i10 || ordinal3 == i2) {
                                c7514tC22.Q = c9014zC22;
                                c7514tC22.R = mayaAccessibilityService3;
                                c7514tC22.S = str2;
                                c7514tC22.T = qg1;
                                c7514tC22.V = i4;
                                c7514tC22.W = i3;
                                c7514tC22.a0 = i10;
                                if (AbstractC4040fJ2.d(500L, c7514tC22) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                i5 = i9 == true ? 1 : 0;
                            } else {
                                i5 = i9 == true ? 1 : 0;
                            }
                            i3 += i5;
                            i9 = i5;
                            i2 = 3;
                            i10 = 2;
                            qg1 = qg1;
                            EnumC9206zy2 enumC9206zy2422 = EnumC9206zy2.SCREEN_CHANGED;
                            if (i3 >= i4) {
                            }
                        }
                    case 1:
                        z2 = c7514tC22.U;
                        String str5 = c7514tC22.S;
                        mayaAccessibilityService2 = c7514tC22.R;
                        c9014zC2 = c7514tC22.Q;
                        LX2.c(obj);
                        str4 = str5;
                        if (((EnumC8706xy2) obj) == EnumC8706xy2.O) {
                        }
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        c9014zC22 = c9014zC2;
                        str2 = str4;
                        i3 = 0;
                        i4 = i2;
                        qg1 = new Object();
                        EnumC9206zy2 enumC9206zy24222 = EnumC9206zy2.SCREEN_CHANGED;
                        if (i3 >= i4) {
                        }
                        break;
                    case 2:
                        i3 = c7514tC22.W;
                        int i13 = c7514tC22.V;
                        QG1 qg13 = c7514tC22.T;
                        str2 = c7514tC22.S;
                        mayaAccessibilityService3 = c7514tC22.R;
                        c9014zC22 = c7514tC22.Q;
                        LX2.c(obj);
                        qg1 = qg13;
                        i4 = i13;
                        i5 = 1;
                        i3 += i5;
                        i9 = i5;
                        i2 = 3;
                        i10 = 2;
                        qg1 = qg1;
                        EnumC9206zy2 enumC9206zy242222 = EnumC9206zy2.SCREEN_CHANGED;
                        if (i3 >= i4) {
                        }
                        break;
                    case 3:
                        i3 = c7514tC22.X;
                        i6 = c7514tC22.W;
                        i7 = c7514tC22.V;
                        qg12 = c7514tC22.T;
                        String str6 = c7514tC22.S;
                        MayaAccessibilityService mayaAccessibilityService7 = c7514tC22.R;
                        C9014zC2 c9014zC25 = c7514tC22.Q;
                        LX2.c(obj);
                        mayaAccessibilityService4 = mayaAccessibilityService7;
                        str3 = str6;
                        c9014zC23 = c9014zC25;
                        j2 = 500;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        ConcurrentHashMap concurrentHashMap2 = NT1.a;
                        c7514tC22.Q = c9014zC23;
                        c7514tC22.R = mayaAccessibilityService4;
                        c7514tC22.S = str3;
                        c7514tC22.T = qg12;
                        c7514tC22.V = i7;
                        c7514tC22.W = i6;
                        c7514tC22.a0 = 5;
                        obj = NT1.f(c7514tC22);
                        if (obj == enumC7579tT) {
                        }
                        break;
                    case 4:
                        i3 = c7514tC22.X;
                        i6 = c7514tC22.W;
                        i7 = c7514tC22.V;
                        qg12 = c7514tC22.T;
                        String str7 = c7514tC22.S;
                        MayaAccessibilityService mayaAccessibilityService8 = c7514tC22.R;
                        c9014zC23 = c7514tC22.Q;
                        LX2.c(obj);
                        str3 = str7;
                        mayaAccessibilityService4 = mayaAccessibilityService8;
                        j2 = 500;
                        bool = (Boolean) obj;
                        if (bool == null ? bool.booleanValue() : false) {
                        }
                        ConcurrentHashMap concurrentHashMap22 = NT1.a;
                        c7514tC22.Q = c9014zC23;
                        c7514tC22.R = mayaAccessibilityService4;
                        c7514tC22.S = str3;
                        c7514tC22.T = qg12;
                        c7514tC22.V = i7;
                        c7514tC22.W = i6;
                        c7514tC22.a0 = 5;
                        obj = NT1.f(c7514tC22);
                        if (obj == enumC7579tT) {
                        }
                        break;
                    case 5:
                        i3 = c7514tC22.W;
                        i8 = c7514tC22.V;
                        QG1 qg14 = c7514tC22.T;
                        String str8 = c7514tC22.S;
                        MayaAccessibilityService mayaAccessibilityService9 = c7514tC22.R;
                        C9014zC2 c9014zC26 = c7514tC22.Q;
                        LX2.c(obj);
                        str3 = str8;
                        mayaAccessibilityService4 = mayaAccessibilityService9;
                        qg12 = qg14;
                        c9014zC24 = c9014zC26;
                        j2 = 500;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 6:
                        i3 = c7514tC22.W;
                        i8 = c7514tC22.V;
                        qg12 = c7514tC22.T;
                        String str9 = c7514tC22.S;
                        MayaAccessibilityService mayaAccessibilityService10 = c7514tC22.R;
                        c9014zC24 = c7514tC22.Q;
                        LX2.c(obj);
                        str3 = str9;
                        mayaAccessibilityService4 = mayaAccessibilityService10;
                        qg1 = qg12;
                        str2 = str3;
                        mayaAccessibilityService3 = mayaAccessibilityService4;
                        c9014zC22 = c9014zC24;
                        i4 = i8;
                        i5 = 1;
                        i3 += i5;
                        i9 = i5;
                        i2 = 3;
                        i10 = 2;
                        qg1 = qg1;
                        EnumC9206zy2 enumC9206zy2422222 = EnumC9206zy2.SCREEN_CHANGED;
                        if (i3 >= i4) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c7514tC2 = new C7514tC2(this, cs);
        C7514tC2 c7514tC222 = c7514tC2;
        Object obj2 = c7514tC222.Y;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7514tC222.a0;
        EnumC9206zy2 enumC9206zy222 = EnumC9206zy2.BOX_UNREADABLE;
        EnumC9206zy2 enumC9206zy232 = EnumC9206zy2.LEFT;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object V(MayaAccessibilityService mayaAccessibilityService, String str, String str2, String str3, CS cs) {
        C7764uC2 c7764uC2;
        EnumC7579tT enumC7579tT;
        int i;
        String str4;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService2;
        String str5;
        Enum U;
        String str6;
        String str7;
        C9014zC2 c9014zC22;
        EnumC9206zy2 enumC9206zy2;
        if (cs instanceof C7764uC2) {
            c7764uC2 = (C7764uC2) cs;
            int i2 = c7764uC2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7764uC2.W = i2 - Integer.MIN_VALUE;
                C7764uC2 c7764uC22 = c7764uC2;
                Object obj = c7764uC22.U;
                enumC7579tT = EnumC7579tT.N;
                i = c7764uC22.W;
                if (i != 0) {
                    LX2.c(obj);
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/" + str + "?text=" + Uri.encode(str2)));
                    intent.setPackage(k());
                    intent.addFlags(335544320);
                    try {
                        this.a.startActivity(intent);
                        c7764uC22.Q = this;
                        c7764uC22.R = mayaAccessibilityService;
                        c7764uC22.S = str2;
                        c7764uC22.T = str3;
                        c7764uC22.W = 1;
                        if (AbstractC4040fJ2.d(300L, c7764uC22) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str4 = str3;
                        c9014zC2 = this;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        str5 = str2;
                    } catch (Exception e2) {
                        return g(this, EnumC9206zy2.LINK_FAILED, null, null, null, e2.getClass().getSimpleName(), null, 46);
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c9014zC22 = (C9014zC2) c7764uC22.S;
                        str7 = (String) c7764uC22.R;
                        str6 = (String) c7764uC22.Q;
                        LX2.c(obj);
                        enumC9206zy2 = (EnumC9206zy2) obj;
                        c9014zC22.getClass();
                        if (enumC9206zy2 == null) {
                            return g(c9014zC22, enumC9206zy2, null, null, "message", null, null, 54);
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                        C1310Mp0.E(str6);
                        return new OB2(AbstractC1815Rl1.g("Message ", str7, " ko bhej diya WhatsApp pe."), 6, (String) null);
                    }
                    String str8 = c7764uC22.T;
                    String str9 = (String) c7764uC22.S;
                    mayaAccessibilityService2 = (MayaAccessibilityService) c7764uC22.R;
                    C9014zC2 c9014zC23 = (C9014zC2) c7764uC22.Q;
                    LX2.c(obj);
                    str4 = str8;
                    str5 = str9;
                    c9014zC2 = c9014zC23;
                }
                c7764uC22.Q = str5;
                c7764uC22.R = str4;
                c7764uC22.S = c9014zC2;
                c7764uC22.T = null;
                c7764uC22.W = 2;
                U = c9014zC2.U(mayaAccessibilityService2, str5, 9000L, false, c7764uC22);
                if (U != enumC7579tT) {
                    return enumC7579tT;
                }
                str6 = str5;
                obj = U;
                str7 = str4;
                c9014zC22 = c9014zC2;
                enumC9206zy2 = (EnumC9206zy2) obj;
                c9014zC22.getClass();
                if (enumC9206zy2 == null) {
                }
            }
        }
        c7764uC2 = new C7764uC2(this, cs);
        C7764uC2 c7764uC222 = c7764uC2;
        Object obj2 = c7764uC222.U;
        enumC7579tT = EnumC7579tT.N;
        i = c7764uC222.W;
        if (i != 0) {
        }
        c7764uC222.Q = str5;
        c7764uC222.R = str4;
        c7764uC222.S = c9014zC2;
        c7764uC222.T = null;
        c7764uC222.W = 2;
        U = c9014zC2.U(mayaAccessibilityService2, str5, 9000L, false, c7764uC222);
        if (U != enumC7579tT) {
        }
    }

    public final AccessibilityNodeInfo Y(MayaAccessibilityService mayaAccessibilityService) {
        Object obj;
        Object obj2;
        Object obj3;
        Iterator it = mayaAccessibilityService.n(k().concat(":id/contactpicker_row_name")).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            List list = OC2.a;
            CharSequence text = ((AccessibilityNodeInfo) obj2).getText();
            if (OC2.b(text != null ? text.toString() : null)) {
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        Iterator it2 = TK.m("My status", "Status").iterator();
        while (it2.hasNext()) {
            Iterator it3 = mayaAccessibilityService.m((String) it2.next()).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it3.next();
                List list2 = OC2.a;
                CharSequence text2 = ((AccessibilityNodeInfo) obj3).getText();
                if (OC2.b(text2 != null ? text2.toString() : null)) {
                    break;
                }
            }
            AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj3;
            if (accessibilityNodeInfo2 != null) {
                return accessibilityNodeInfo2;
            }
        }
        ArrayList i = mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 11));
        Iterator it4 = i.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next = it4.next();
            if (!AbstractC2396Xa2.o(AbstractC1564Pa2.s0(MayaAccessibilityService.A((AccessibilityNodeInfo) next)).toString(), "status")) {
                obj = next;
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
        return accessibilityNodeInfo3 == null ? (AccessibilityNodeInfo) SK.M(i) : accessibilityNodeInfo3;
    }

    public final boolean a0(MayaAccessibilityService mayaAccessibilityService) {
        AccessibilityNodeInfo Z;
        Object rk1;
        CharSequence text;
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/recipients", mayaAccessibilityService);
        String obj = (e2 == null || (text = e2.getText()) == null) ? null : text.toString();
        if ((obj != null && !AbstractC2396Xa2.p(obj)) || N(mayaAccessibilityService) != null) {
            return true;
        }
        AccessibilityNodeInfo Y = Y(mayaAccessibilityService);
        if (Y == null || (Z = Z(mayaAccessibilityService, Y)) == null) {
            return false;
        }
        try {
            Z.refresh();
            rk1 = Boolean.valueOf(Z.isChecked());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        return ((Boolean) rk1).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum b(MayaAccessibilityService mayaAccessibilityService, String str, boolean z, boolean z2, CS cs) {
        TB2 tb2;
        int i;
        if (cs instanceof TB2) {
            tb2 = (TB2) cs;
            int i2 = tb2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tb2.S = i2 - Integer.MIN_VALUE;
                TB2 tb22 = tb2;
                Object obj = tb22.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = tb22.S;
                if (i != 0) {
                    LX2.c(obj);
                    InterfaceC0439Ef0 gy1 = new GY1(this, mayaAccessibilityService, str, z, z2);
                    tb22.S = 1;
                    obj = mayaAccessibilityService.a0(1500L, 150L, gy1, tb22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                QB2 qb2 = (QB2) obj;
                return qb2 != null ? QB2.N : qb2;
            }
        }
        tb2 = new TB2(this, cs);
        TB2 tb222 = tb2;
        Object obj2 = tb222.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = tb222.S;
        if (i != 0) {
        }
        QB2 qb22 = (QB2) obj2;
        if (qb22 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b0(MayaAccessibilityService mayaAccessibilityService, long j, CS cs) {
        C8014vC2 c8014vC2;
        int i;
        C9014zC2 c9014zC2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        if (cs instanceof C8014vC2) {
            c8014vC2 = (C8014vC2) cs;
            int i2 = c8014vC2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8014vC2.U = i2 - Integer.MIN_VALUE;
                Object obj = c8014vC2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8014vC2.U;
                if (i != 0) {
                    LX2.c(obj);
                    VB2 vb2 = new VB2(this, mayaAccessibilityService, 19);
                    c8014vC2.Q = this;
                    c8014vC2.R = mayaAccessibilityService;
                    c8014vC2.U = 1;
                    MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                    obj = mayaAccessibilityService.a0(j, 250L, vb2, c8014vC2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC2 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) c8014vC2.R;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c8014vC2.Q;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                            W5.c("WA send stopped by the user before Send");
                            return Boolean.FALSE;
                        }
                        mayaAccessibilityService2.getClass();
                        Rect d2 = MayaAccessibilityService.d(accessibilityNodeInfo2);
                        return Boolean.valueOf((d2 == null || d2.width() <= 0) ? mayaAccessibilityService2.h(accessibilityNodeInfo2) : mayaAccessibilityService2.T(d2.exactCenterX(), d2.exactCenterY()));
                    }
                    mayaAccessibilityService = (MayaAccessibilityService) c8014vC2.R;
                    c9014zC2 = (C9014zC2) c8014vC2.Q;
                    LX2.c(obj);
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo != null) {
                    return Boolean.FALSE;
                }
                if (!c9014zC2.m(mayaAccessibilityService)) {
                    W5.c("WA send not pressed: WhatsApp is not on screen");
                    return Boolean.FALSE;
                }
                ConcurrentHashMap concurrentHashMap = NT1.a;
                c8014vC2.Q = mayaAccessibilityService;
                c8014vC2.R = accessibilityNodeInfo;
                c8014vC2.U = 2;
                obj = NT1.e(c8014vC2);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                if (((Boolean) obj).booleanValue()) {
                }
            }
        }
        c8014vC2 = new C8014vC2(this, cs);
        Object obj2 = c8014vC2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8014vC2.U;
        if (i != 0) {
        }
        accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
        if (accessibilityNodeInfo != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        UB2 ub2;
        int i;
        if (cs instanceof UB2) {
            ub2 = (UB2) cs;
            int i2 = ub2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ub2.S = i2 - Integer.MIN_VALUE;
                UB2 ub22 = ub2;
                Object obj = ub22.Q;
                Object obj2 = EnumC7579tT.N;
                i = ub22.S;
                if (i != 0) {
                    LX2.c(obj);
                    InterfaceC0439Ef0 vb2 = new VB2(this, mayaAccessibilityService, 0);
                    ub22.S = 1;
                    obj = mayaAccessibilityService.a0(1500L, 150L, vb2, ub22);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Boolean bool = (Boolean) obj;
                return Boolean.valueOf(bool == null ? bool.booleanValue() : false);
            }
        }
        ub2 = new UB2(this, cs);
        UB2 ub222 = ub2;
        Object obj3 = ub222.Q;
        Object obj22 = EnumC7579tT.N;
        i = ub222.S;
        if (i != 0) {
        }
        Boolean bool2 = (Boolean) obj3;
        return Boolean.valueOf(bool2 == null ? bool2.booleanValue() : false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00a6 -> B:24:0x00ac). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MayaAccessibilityService mayaAccessibilityService, Intent intent, CS cs) {
        WB2 wb2;
        C9014zC2 c9014zC2;
        int i;
        MayaAccessibilityService mayaAccessibilityService2;
        WB2 wb22;
        C9014zC2 c9014zC22;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i2;
        int i3;
        Intent intent2;
        int i4;
        MayaAccessibilityService mayaAccessibilityService3;
        C9014zC2 c9014zC23;
        int i5;
        int i6 = 2;
        char c2 = 1;
        if (cs instanceof WB2) {
            wb2 = (WB2) cs;
            int i7 = wb2.X;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                wb2.X = i7 - Integer.MIN_VALUE;
                c9014zC2 = this;
                Object obj = wb2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = wb2.X;
                if (i != 0) {
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    wb22 = wb2;
                    c9014zC22 = c9014zC2;
                    accessibilityNodeInfo = null;
                    i2 = 0;
                    i3 = 0;
                    intent2 = intent;
                    if (i3 < 2) {
                    }
                    File file = W5.a;
                    if (i2 == 0) {
                    }
                    if (accessibilityNodeInfo != null) {
                    }
                    W5.c("WA search back n=" + i3 + " relaunched=" + r1 + " found=" + r2 + " front=" + TX2.b(mayaAccessibilityService2.J(), c9014zC22.k()));
                    return accessibilityNodeInfo;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i5 = wb2.U;
                    i4 = wb2.T;
                    mayaAccessibilityService3 = wb2.R;
                    c9014zC23 = wb2.Q;
                    LX2.c(obj);
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    i2 = i5;
                    c9014zC22 = c9014zC23;
                    i3 = i4;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    File file2 = W5.a;
                    boolean z = i2 == 0;
                    boolean z2 = accessibilityNodeInfo != null;
                    W5.c("WA search back n=" + i3 + " relaunched=" + z + " found=" + z2 + " front=" + TX2.b(mayaAccessibilityService2.J(), c9014zC22.k()));
                    return accessibilityNodeInfo;
                }
                int i8 = wb2.U;
                int i9 = wb2.T;
                Intent intent3 = wb2.S;
                MayaAccessibilityService mayaAccessibilityService4 = wb2.R;
                C9014zC2 c9014zC24 = wb2.Q;
                LX2.c(obj);
                WB2 wb23 = wb2;
                MayaAccessibilityService mayaAccessibilityService5 = mayaAccessibilityService4;
                C9014zC2 c9014zC25 = c9014zC24;
                i2 = i8;
                int i10 = i9;
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo != null && !TX2.b(mayaAccessibilityService5.J(), c9014zC25.k())) {
                    try {
                        c9014zC25.a.startActivity(intent3);
                    } catch (Throwable unused) {
                    }
                    VB2 vb2 = new VB2(c9014zC25, mayaAccessibilityService5, i6);
                    wb23.Q = c9014zC25;
                    wb23.R = mayaAccessibilityService5;
                    wb23.S = null;
                    wb23.T = i10;
                    wb23.U = 1;
                    wb23.X = 2;
                    C9014zC2 c9014zC26 = c9014zC25;
                    Object a0 = mayaAccessibilityService5.a0(4000L, 250L, vb2, wb23);
                    if (a0 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i4 = i10;
                    mayaAccessibilityService3 = mayaAccessibilityService5;
                    c9014zC23 = c9014zC26;
                    obj = a0;
                    i5 = 1;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    i2 = i5;
                    c9014zC22 = c9014zC23;
                    i3 = i4;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    File file22 = W5.a;
                    if (i2 == 0) {
                    }
                    if (accessibilityNodeInfo != null) {
                    }
                    W5.c("WA search back n=" + i3 + " relaunched=" + z + " found=" + z2 + " front=" + TX2.b(mayaAccessibilityService2.J(), c9014zC22.k()));
                    return accessibilityNodeInfo;
                }
                c9014zC22 = c9014zC25;
                mayaAccessibilityService2 = mayaAccessibilityService5;
                intent2 = intent3;
                i3 = i10;
                wb22 = wb23;
                if (i3 < 2 && accessibilityNodeInfo == null && TX2.b(mayaAccessibilityService2.J(), c9014zC22.k()) && !mayaAccessibilityService2.b().isEmpty()) {
                    int i11 = i3 + 1;
                    mayaAccessibilityService2.performGlobalAction(1);
                    VB2 vb22 = new VB2(c9014zC22, mayaAccessibilityService2, c2 == true ? 1 : 0);
                    wb22.Q = c9014zC22;
                    wb22.R = mayaAccessibilityService2;
                    wb22.S = intent2;
                    wb22.T = i11;
                    wb22.U = i2;
                    wb22.X = 1;
                    Object a02 = mayaAccessibilityService2.a0(1500L, 250L, vb22, wb22);
                    if (a02 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    wb23 = wb22;
                    i10 = i11;
                    c9014zC25 = c9014zC22;
                    intent3 = intent2;
                    mayaAccessibilityService5 = mayaAccessibilityService2;
                    obj = a02;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    if (accessibilityNodeInfo != null) {
                    }
                    c9014zC22 = c9014zC25;
                    mayaAccessibilityService2 = mayaAccessibilityService5;
                    intent2 = intent3;
                    i3 = i10;
                    wb22 = wb23;
                    if (i3 < 2) {
                        int i112 = i3 + 1;
                        mayaAccessibilityService2.performGlobalAction(1);
                        VB2 vb222 = new VB2(c9014zC22, mayaAccessibilityService2, c2 == true ? 1 : 0);
                        wb22.Q = c9014zC22;
                        wb22.R = mayaAccessibilityService2;
                        wb22.S = intent2;
                        wb22.T = i112;
                        wb22.U = i2;
                        wb22.X = 1;
                        Object a022 = mayaAccessibilityService2.a0(1500L, 250L, vb222, wb22);
                        if (a022 != enumC7579tT) {
                        }
                    }
                }
                File file222 = W5.a;
                if (i2 == 0) {
                }
                if (accessibilityNodeInfo != null) {
                }
                W5.c("WA search back n=" + i3 + " relaunched=" + z + " found=" + z2 + " front=" + TX2.b(mayaAccessibilityService2.J(), c9014zC22.k()));
                return accessibilityNodeInfo;
            }
        }
        c9014zC2 = this;
        wb2 = new WB2(c9014zC2, cs);
        Object obj2 = wb2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = wb2.X;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs, String str, boolean z) {
        XB2 xb2;
        int i;
        String str2;
        Object a;
        C9014zC2 c9014zC2;
        boolean z2;
        MayaAccessibilityService mayaAccessibilityService;
        String str3;
        C9014zC2 c9014zC22;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z3;
        PB2 pb2;
        String str4;
        C9014zC2 c9014zC23;
        MayaAccessibilityService mayaAccessibilityService3;
        String str5;
        String str6;
        AccessibilityNodeInfo accessibilityNodeInfo;
        MayaAccessibilityService mayaAccessibilityService4;
        String str7;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo parent;
        if (cs instanceof XB2) {
            xb2 = (XB2) cs;
            int i2 = xb2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xb2.X = i2 - Integer.MIN_VALUE;
                Object obj = xb2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = xb2.X;
                EnumC8956yy2 enumC8956yy2 = EnumC8956yy2.R;
                if (i != 0) {
                    LX2.c(obj);
                    xb2.Q = this;
                    str2 = str;
                    xb2.R = str2;
                    xb2.U = z;
                    xb2.X = 1;
                    a = C3707e.a.a(2500L, xb2);
                    if (a == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC2 = this;
                    z2 = z;
                } else if (i == 1) {
                    boolean z4 = xb2.U;
                    String str8 = (String) xb2.R;
                    C9014zC2 c9014zC24 = (C9014zC2) xb2.Q;
                    LX2.c(obj);
                    z2 = z4;
                    c9014zC2 = c9014zC24;
                    a = obj;
                    str2 = str8;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str6 = (String) xb2.S;
                            str7 = (String) xb2.R;
                            mayaAccessibilityService4 = (MayaAccessibilityService) xb2.Q;
                            LX2.c(obj);
                            accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.M(mayaAccessibilityService4.m("Call"));
                            if (accessibilityNodeInfo2 != null && (accessibilityNodeInfo2.isClickable() || ((parent = accessibilityNodeInfo2.getParent()) != null && parent.isClickable()))) {
                                mayaAccessibilityService4.h(accessibilityNodeInfo2);
                            }
                            return new OB2(AT0.i("Started WhatsApp ", str6, " with ", str7, "."), 4, str7);
                        }
                        str6 = xb2.T;
                        String str9 = (String) xb2.S;
                        mayaAccessibilityService3 = (MayaAccessibilityService) xb2.R;
                        C9014zC2 c9014zC25 = (C9014zC2) xb2.Q;
                        LX2.c(obj);
                        str5 = str9;
                        c9014zC23 = c9014zC25;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo != null) {
                            return g(c9014zC23, EnumC9206zy2.CALL_BUTTON_MISSING, enumC8956yy2, str5, null, str6, null, 40);
                        }
                        if (!mayaAccessibilityService3.h(accessibilityNodeInfo)) {
                            return g(c9014zC23, EnumC9206zy2.CALL_TAP_FAILED, enumC8956yy2, str5, null, str6, null, 40);
                        }
                        xb2.Q = mayaAccessibilityService3;
                        xb2.R = str5;
                        xb2.S = str6;
                        xb2.T = null;
                        xb2.X = 4;
                        if (AbstractC4040fJ2.d(900L, xb2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        mayaAccessibilityService4 = mayaAccessibilityService3;
                        str7 = str5;
                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.M(mayaAccessibilityService4.m("Call"));
                        if (accessibilityNodeInfo2 != null) {
                            mayaAccessibilityService4.h(accessibilityNodeInfo2);
                        }
                        return new OB2(AT0.i("Started WhatsApp ", str6, " with ", str7, "."), 4, str7);
                    }
                    z3 = xb2.U;
                    MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) xb2.S;
                    str3 = (String) xb2.R;
                    C9014zC2 c9014zC26 = (C9014zC2) xb2.Q;
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService5;
                    c9014zC22 = c9014zC26;
                    pb2 = (PB2) obj;
                    if (!(pb2 instanceof NB2)) {
                        return pb2;
                    }
                    OB2 ob2 = pb2 instanceof OB2 ? (OB2) pb2 : null;
                    if (ob2 == null || (str4 = ob2.b) == null) {
                        str4 = str3;
                    }
                    String str10 = z3 ? "Video call" : "Voice call";
                    C2824aT c2824aT = new C2824aT(z3, mayaAccessibilityService2, c9014zC22, 11);
                    xb2.Q = c9014zC22;
                    xb2.R = mayaAccessibilityService2;
                    xb2.S = str4;
                    xb2.T = str10;
                    xb2.X = 3;
                    MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.U;
                    c9014zC23 = c9014zC22;
                    Object a0 = mayaAccessibilityService2.a0(4000L, 250L, c2824aT, xb2);
                    if (a0 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    str5 = str4;
                    obj = a0;
                    str6 = str10;
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    if (accessibilityNodeInfo != null) {
                    }
                }
                mayaAccessibilityService = (MayaAccessibilityService) a;
                if (mayaAccessibilityService != null) {
                    c9014zC2.getClass();
                    return X();
                }
                xb2.Q = c9014zC2;
                xb2.R = str2;
                xb2.S = mayaAccessibilityService;
                xb2.U = z2;
                xb2.X = 2;
                C9014zC2 c9014zC27 = c9014zC2;
                boolean z5 = z2;
                Object u = u(c9014zC2, mayaAccessibilityService, str2, false, null, enumC8956yy2, xb2, 28);
                if (u == enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = str2;
                obj = u;
                c9014zC22 = c9014zC27;
                mayaAccessibilityService2 = mayaAccessibilityService;
                z3 = z5;
                pb2 = (PB2) obj;
                if (!(pb2 instanceof NB2)) {
                }
            }
        }
        xb2 = new XB2(this, cs);
        Object obj2 = xb2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = xb2.X;
        EnumC8956yy2 enumC8956yy22 = EnumC8956yy2.R;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) a;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x014b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e0(MayaAccessibilityService mayaAccessibilityService, String str, String str2, boolean z, CS cs) {
        C8264wC2 c8264wC2;
        int i;
        String str3;
        boolean z2;
        MayaAccessibilityService mayaAccessibilityService2;
        String str4;
        C9014zC2 c9014zC2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        boolean Q;
        String str5;
        C9014zC2 c9014zC22;
        MayaAccessibilityService mayaAccessibilityService3;
        C9014zC2 c9014zC23;
        String str6;
        String str7;
        MayaAccessibilityService mayaAccessibilityService4;
        C9014zC2 c9014zC24;
        Enum U;
        String str8;
        String str9;
        EnumC9206zy2 enumC9206zy2;
        if (cs instanceof C8264wC2) {
            c8264wC2 = (C8264wC2) cs;
            int i2 = c8264wC2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8264wC2.X = i2 - Integer.MIN_VALUE;
                C8264wC2 c8264wC22 = c8264wC2;
                Object obj = c8264wC22.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8264wC22.X;
                if (i != 0) {
                    LX2.c(obj);
                    VB2 vb2 = new VB2(mayaAccessibilityService, this, 20);
                    c8264wC22.Q = this;
                    c8264wC22.R = mayaAccessibilityService;
                    c8264wC22.S = str;
                    str3 = str2;
                    c8264wC22.T = str3;
                    c8264wC22.U = z;
                    c8264wC22.X = 1;
                    MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.U;
                    obj = mayaAccessibilityService.a0(5000L, 250L, vb2, c8264wC22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    z2 = z;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    str4 = str;
                    c9014zC2 = this;
                } else if (i == 1) {
                    z2 = c8264wC22.U;
                    String str10 = c8264wC22.T;
                    str4 = (String) c8264wC22.S;
                    mayaAccessibilityService2 = (MayaAccessibilityService) c8264wC22.R;
                    C9014zC2 c9014zC25 = (C9014zC2) c8264wC22.Q;
                    LX2.c(obj);
                    str3 = str10;
                    c9014zC2 = c9014zC25;
                } else if (i == 2) {
                    str6 = c8264wC22.T;
                    str5 = (String) c8264wC22.S;
                    mayaAccessibilityService3 = (MayaAccessibilityService) c8264wC22.R;
                    c9014zC23 = (C9014zC2) c8264wC22.Q;
                    LX2.c(obj);
                    Q = ((Boolean) obj).booleanValue();
                    str3 = str6;
                    c9014zC22 = c9014zC23;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    if (!Q) {
                        return g(c9014zC22, EnumC9206zy2.TEXT_NOT_TYPED, null, str5, null, null, null, 58);
                    }
                    c8264wC22.Q = c9014zC22;
                    c8264wC22.R = mayaAccessibilityService2;
                    c8264wC22.S = str5;
                    c8264wC22.T = str3;
                    c8264wC22.X = 3;
                    if (AbstractC4040fJ2.d(400L, c8264wC22) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str7 = str5;
                    mayaAccessibilityService4 = mayaAccessibilityService2;
                    c9014zC24 = c9014zC22;
                    c8264wC22.Q = str7;
                    c8264wC22.R = str3;
                    c8264wC22.S = c9014zC24;
                    c8264wC22.T = null;
                    c8264wC22.X = 4;
                    U = c9014zC24.U(mayaAccessibilityService4, str3, 4000L, true, c8264wC22);
                    if (U != enumC7579tT) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c9014zC24 = (C9014zC2) c8264wC22.S;
                        str9 = (String) c8264wC22.R;
                        str8 = (String) c8264wC22.Q;
                        LX2.c(obj);
                        enumC9206zy2 = (EnumC9206zy2) obj;
                        c9014zC24.getClass();
                        if (enumC9206zy2 == null) {
                            return g(c9014zC24, enumC9206zy2, null, null, "message", null, null, 54);
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                        C1310Mp0.E(str9);
                        return new OB2(AbstractC1815Rl1.g("Message sent to ", str8, " on WhatsApp."), 4, str8);
                    }
                    String str11 = c8264wC22.T;
                    String str12 = (String) c8264wC22.S;
                    mayaAccessibilityService4 = (MayaAccessibilityService) c8264wC22.R;
                    C9014zC2 c9014zC26 = (C9014zC2) c8264wC22.Q;
                    LX2.c(obj);
                    str3 = str11;
                    str7 = str12;
                    c9014zC24 = c9014zC26;
                    c8264wC22.Q = str7;
                    c8264wC22.R = str3;
                    c8264wC22.S = c9014zC24;
                    c8264wC22.T = null;
                    c8264wC22.X = 4;
                    U = c9014zC24.U(mayaAccessibilityService4, str3, 4000L, true, c8264wC22);
                    if (U != enumC7579tT) {
                        return enumC7579tT;
                    }
                    str8 = str7;
                    obj = U;
                    str9 = str3;
                    enumC9206zy2 = (EnumC9206zy2) obj;
                    c9014zC24.getClass();
                    if (enumC9206zy2 == null) {
                    }
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo != null) {
                    return g(c9014zC2, EnumC9206zy2.NO_MESSAGE_BOX, null, str4, null, null, null, 58);
                }
                if (z2) {
                    EnumC3921eq2 enumC3921eq2 = str3.length() > 120 ? EnumC3921eq2.P : EnumC3921eq2.O;
                    c8264wC22.Q = c9014zC2;
                    c8264wC22.R = mayaAccessibilityService2;
                    c8264wC22.S = str4;
                    c8264wC22.T = str3;
                    c8264wC22.X = 2;
                    obj = mayaAccessibilityService2.Z(accessibilityNodeInfo, str3, enumC3921eq2, c8264wC22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str5 = str4;
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    c9014zC23 = c9014zC2;
                    str6 = str3;
                    Q = ((Boolean) obj).booleanValue();
                    str3 = str6;
                    c9014zC22 = c9014zC23;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    if (!Q) {
                    }
                } else {
                    mayaAccessibilityService2.getClass();
                    Q = MayaAccessibilityService.Q(accessibilityNodeInfo, str3);
                    str5 = str4;
                    c9014zC22 = c9014zC2;
                    if (!Q) {
                    }
                }
            }
        }
        c8264wC2 = new C8264wC2(this, cs);
        C8264wC2 c8264wC222 = c8264wC2;
        Object obj2 = c8264wC222.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8264wC222.X;
        if (i != 0) {
        }
        accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
        if (accessibilityNodeInfo != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        YB2 yb2;
        int i;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof YB2) {
            yb2 = (YB2) cs;
            int i2 = yb2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yb2.T = i2 - Integer.MIN_VALUE;
                Object obj = yb2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = yb2.T;
                if (i != 0) {
                    LX2.c(obj);
                    yb2.Q = this;
                    yb2.T = 1;
                    obj = C3707e.a.a(2500L, yb2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9014zC2 = yb2.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    return null;
                }
                return c9014zC2.v(mayaAccessibilityService);
            }
        }
        yb2 = new YB2(this, cs);
        Object obj2 = yb2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = yb2.T;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f0(MayaAccessibilityService mayaAccessibilityService, String str, CS cs) {
        C8514xC2 c8514xC2;
        int i;
        AccessibilityNodeInfo accessibilityNodeInfo;
        if (cs instanceof C8514xC2) {
            c8514xC2 = (C8514xC2) cs;
            int i2 = c8514xC2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8514xC2.U = i2 - Integer.MIN_VALUE;
                Object obj = c8514xC2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8514xC2.U;
                if (i != 0) {
                    LX2.c(obj);
                    VB2 vb2 = new VB2(mayaAccessibilityService, this, 21);
                    c8514xC2.Q = mayaAccessibilityService;
                    c8514xC2.R = str;
                    c8514xC2.U = 1;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    obj = mayaAccessibilityService.a0(2500L, 250L, vb2, c8514xC2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        return Boolean.TRUE;
                    }
                    str = c8514xC2.R;
                    mayaAccessibilityService = c8514xC2.Q;
                    LX2.c(obj);
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo != null) {
                    return Boolean.FALSE;
                }
                mayaAccessibilityService.getClass();
                if (!MayaAccessibilityService.Q(accessibilityNodeInfo, str)) {
                    return Boolean.FALSE;
                }
                c8514xC2.Q = null;
                c8514xC2.R = null;
                c8514xC2.U = 2;
                if (AbstractC4040fJ2.d(300L, c8514xC2) == enumC7579tT) {
                    return enumC7579tT;
                }
                return Boolean.TRUE;
            }
        }
        c8514xC2 = new C8514xC2(this, cs);
        Object obj2 = c8514xC2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8514xC2.U;
        if (i != 0) {
        }
        accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
        if (accessibilityNodeInfo != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g0(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        C8764yC2 c8764yC2;
        int i;
        List m;
        if (cs instanceof C8764yC2) {
            c8764yC2 = (C8764yC2) cs;
            int i2 = c8764yC2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8764yC2.T = i2 - Integer.MIN_VALUE;
                Object obj = c8764yC2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8764yC2.T;
                boolean z = true;
                if (i != 0) {
                    LX2.c(obj);
                    c8764yC2.Q = mayaAccessibilityService;
                    c8764yC2.T = 1;
                    if (AbstractC4040fJ2.d(1200L, c8764yC2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mayaAccessibilityService = c8764yC2.Q;
                    LX2.c(obj);
                }
                m = mayaAccessibilityService.m("Retry");
                if (!m.isEmpty()) {
                    Iterator it = m.iterator();
                    while (it.hasNext()) {
                        if (MayaAccessibilityService.A((AccessibilityNodeInfo) it.next()).equalsIgnoreCase("Retry")) {
                            break;
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        }
        c8764yC2 = new C8764yC2(this, cs);
        Object obj2 = c8764yC2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8764yC2.T;
        boolean z2 = true;
        if (i != 0) {
        }
        m = mayaAccessibilityService.m("Retry");
        if (!m.isEmpty()) {
        }
        z2 = false;
        return Boolean.valueOf(z2);
    }

    public final AccessibilityNodeInfo h(MayaAccessibilityService mayaAccessibilityService) {
        Object obj;
        String obj2;
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/send", mayaAccessibilityService);
        if (e2 != null && !o(e2)) {
            return e2;
        }
        AccessibilityNodeInfo e3 = AbstractC8452wx2.e(this, ":id/send_container", mayaAccessibilityService);
        if (e3 != null && !o(e3) && !l(this, e3, 0)) {
            return e3;
        }
        Iterator it = mayaAccessibilityService.i(C7686tt2.r0).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!o((AccessibilityNodeInfo) obj)) {
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo != null) {
            return accessibilityNodeInfo;
        }
        AccessibilityNodeInfo q = mayaAccessibilityService.q("android:id/button1");
        if (q == null) {
            return null;
        }
        CharSequence text = q.getText();
        if (AbstractC2396Xa2.o((text == null || (obj2 = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj2).toString(), "Send")) {
            return q;
        }
        return null;
    }

    public final String k() {
        PackageManager packageManager = this.a.getPackageManager();
        return (!this.b || packageManager.getLaunchIntentForPackage("com.whatsapp.w4b") == null) ? ((this.b || packageManager.getLaunchIntentForPackage("com.whatsapp") == null) && packageManager.getLaunchIntentForPackage("com.whatsapp") == null && packageManager.getLaunchIntentForPackage("com.whatsapp.w4b") != null) ? "com.whatsapp.w4b" : "com.whatsapp" : "com.whatsapp.w4b";
    }

    public final boolean m(MayaAccessibilityService mayaAccessibilityService) {
        return TX2.b(mayaAccessibilityService.J(), k());
    }

    public final boolean p() {
        return this.a.getPackageManager().getLaunchIntentForPackage(k()) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0079 -> B:10:0x007c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        ZB2 zb2;
        int i;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService2;
        int i2;
        int i3;
        C0589Fq2 c0589Fq2;
        if (cs instanceof ZB2) {
            zb2 = (ZB2) cs;
            int i4 = zb2.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zb2.W = i4 - Integer.MIN_VALUE;
                Object obj = zb2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = zb2.W;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = zb2.T;
                    i3 = zb2.S;
                    MayaAccessibilityService mayaAccessibilityService3 = zb2.R;
                    c9014zC2 = zb2.Q;
                    LX2.c(obj);
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    i2++;
                    c0589Fq2 = C0589Fq2.a;
                    if (i2 >= i3 || !TX2.b(mayaAccessibilityService2.J(), c9014zC2.k()) || (c9014zC2.B(mayaAccessibilityService2).isEmpty() && c9014zC2.D(mayaAccessibilityService2) == null)) {
                        return c0589Fq2;
                    }
                    mayaAccessibilityService2.performGlobalAction(1);
                    zb2.Q = c9014zC2;
                    zb2.R = mayaAccessibilityService2;
                    zb2.S = i3;
                    zb2.T = i2;
                    zb2.W = 1;
                    if (AbstractC4040fJ2.d(350L, zb2) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    i2++;
                    c0589Fq2 = C0589Fq2.a;
                    return i2 >= i3 ? c0589Fq2 : c0589Fq2;
                }
                LX2.c(obj);
                c9014zC2 = this;
                mayaAccessibilityService2 = mayaAccessibilityService;
                i2 = 0;
                i3 = 4;
                c0589Fq2 = C0589Fq2.a;
                if (i2 >= i3) {
                }
            }
        }
        zb2 = new ZB2(this, cs);
        Object obj2 = zb2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = zb2.W;
        if (i == 0) {
        }
    }

    public final NB2 r(String str, boolean z) {
        return g(this, z ? EnumC9206zy2.LEFT_UNSURE : EnumC9206zy2.LEFT, null, null, str, null, null, 54);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(long j, CS cs) {
        C2759aC2 c2759aC2;
        int i;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof C2759aC2) {
            c2759aC2 = (C2759aC2) cs;
            int i2 = c2759aC2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2759aC2.U = i2 - Integer.MIN_VALUE;
                C2759aC2 c2759aC22 = c2759aC2;
                Object obj = c2759aC22.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2759aC22.U;
                if (i != 0) {
                    LX2.c(obj);
                    c2759aC22.Q = this;
                    c2759aC22.R = j;
                    c2759aC22.U = 1;
                    obj = C3707e.a.a(2500L, c2759aC22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = c2759aC22.R;
                    c9014zC2 = c2759aC22.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    return null;
                }
                VB2 vb2 = new VB2(c9014zC2, mayaAccessibilityService, 3);
                c2759aC22.Q = null;
                c2759aC22.U = 2;
                obj = mayaAccessibilityService.a0(j, 250L, vb2, c2759aC22);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c2759aC2 = new C2759aC2(this, cs);
        C2759aC2 c2759aC222 = c2759aC2;
        Object obj2 = c2759aC222.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2759aC222.U;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0031. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0447 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x05f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:151:0x0474 -> B:133:0x0480). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0628 -> B:56:0x062f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(MayaAccessibilityService mayaAccessibilityService, String str, boolean z, boolean z2, C5366kc c5366kc, EnumC8956yy2 enumC8956yy2, CS cs) {
        C3010bC2 c3010bC2;
        String v;
        EnumC8956yy2 enumC8956yy22;
        boolean z3;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService2;
        String str2;
        String str3;
        Intent addFlags;
        Object a0;
        String str4;
        boolean z4;
        long j;
        MayaAccessibilityService mayaAccessibilityService3;
        C9014zC2 c9014zC22;
        EnumC8956yy2 enumC8956yy23;
        String str5;
        boolean z5;
        Intent intent;
        AccessibilityNodeInfo accessibilityNodeInfo;
        EnumC8956yy2 enumC8956yy24;
        String str6;
        MayaAccessibilityService mayaAccessibilityService4;
        C9014zC2 c9014zC23;
        int i;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        EnumC8956yy2 enumC8956yy25;
        C9014zC2 c9014zC24;
        int i2;
        long j2;
        boolean z6;
        boolean z7;
        EnumC8956yy2 enumC8956yy26;
        MayaAccessibilityService mayaAccessibilityService5;
        String str7;
        String str8;
        C9014zC2 c9014zC25;
        int i3;
        boolean z8;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        String str9;
        EnumC7579tT enumC7579tT;
        String str10;
        EnumC7579tT enumC7579tT2;
        String str11;
        String str12;
        EnumC8956yy2 enumC8956yy27;
        String str13;
        C9014zC2 c9014zC26;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        C5040jJ0 c5040jJ0;
        ListIterator listIterator;
        String str14;
        C9014zC2 c9014zC27;
        MB2 mb2;
        MayaAccessibilityService mayaAccessibilityService6;
        C7910un0 c7910un0;
        String str15;
        EnumC8956yy2 enumC8956yy28;
        String str16;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        C3010bC2 c3010bC22;
        MayaAccessibilityService mayaAccessibilityService7;
        C9014zC2 c9014zC28;
        C9014zC2 c9014zC29;
        AccessibilityNodeInfo accessibilityNodeInfo6;
        C5040jJ0 c5040jJ02;
        boolean z9;
        String str17;
        MayaAccessibilityService mayaAccessibilityService8;
        C3010bC2 c3010bC23;
        C5040jJ0 c5040jJ03;
        Object a02;
        C9014zC2 c9014zC210;
        EnumC8956yy2 enumC8956yy29;
        String obj;
        String str18;
        ListIterator listIterator2;
        AccessibilityNodeInfo accessibilityNodeInfo7;
        C5040jJ0 c5040jJ04;
        Object a03;
        C5040jJ0 c5040jJ05;
        C5040jJ0 c5040jJ06;
        C5040jJ0 c5040jJ07;
        EnumC8956yy2 enumC8956yy210;
        MayaAccessibilityService mayaAccessibilityService9;
        String str19;
        List list;
        MB2 mb22;
        C3010bC2 c3010bC24;
        C9014zC2 c9014zC211;
        String str20;
        int i4;
        EnumC8956yy2 enumC8956yy211;
        String str21;
        int i5;
        String str22;
        C9014zC2 c9014zC212;
        String str23;
        String str24;
        int C;
        int a;
        String str25 = str;
        boolean z10 = z;
        if (cs instanceof C3010bC2) {
            c3010bC2 = (C3010bC2) cs;
            int i6 = c3010bC2.e0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c3010bC2.e0 = i6 - Integer.MIN_VALUE;
                Object obj2 = c3010bC2.c0;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                String str26 = "";
                switch (c3010bC2.e0) {
                    case 0:
                        LX2.c(obj2);
                        if (!p()) {
                            return g(this, EnumC9206zy2.NOT_INSTALLED, enumC8956yy2, null, null, null, null, 60);
                        }
                        v = v(mayaAccessibilityService);
                        if (v != null && AbstractC3849eY2.c(v, str25)) {
                            return new OB2(AbstractC1815Rl1.g("Chat with ", v, " already open."), 4, v);
                        }
                        if (z10) {
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            z3 = z2;
                            enumC8956yy22 = enumC8956yy2;
                            c9014zC2 = this;
                            str3 = null;
                        } else if (c5366kc != null) {
                            str3 = c5366kc.N;
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            z3 = z2;
                            enumC8956yy22 = enumC8956yy2;
                            c9014zC2 = this;
                        } else {
                            c3010bC2.Q = this;
                            c3010bC2.R = mayaAccessibilityService;
                            c3010bC2.S = str25;
                            enumC8956yy22 = enumC8956yy2;
                            c3010bC2.T = enumC8956yy22;
                            c3010bC2.U = v;
                            c3010bC2.Y = z10;
                            z3 = z2;
                            c3010bC2.Z = z3;
                            c3010bC2.e0 = 1;
                            Object h = KX2.h(AbstractC7349sY.b, new C5765mC2(this, str25, null), c3010bC2);
                            if (h == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            c9014zC2 = this;
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            str2 = v;
                            obj2 = h;
                            String str27 = (String) obj2;
                            v = str2;
                            str3 = str27;
                        }
                        if (v == null && str3 != null && AbstractC3849eY2.c(v, str3)) {
                            return new OB2(AbstractC1815Rl1.g("Chat with ", v, " already open."), 4, v);
                        }
                        addFlags = c9014zC2.a.getPackageManager().getLaunchIntentForPackage(c9014zC2.k()).addFlags(335544320);
                        long currentTimeMillis = System.currentTimeMillis();
                        try {
                            c9014zC2.a.startActivity(addFlags);
                        } catch (Throwable unused) {
                        }
                        VB2 vb2 = new VB2(c9014zC2, mayaAccessibilityService2, 7);
                        c3010bC2.Q = c9014zC2;
                        c3010bC2.R = mayaAccessibilityService2;
                        c3010bC2.S = str25;
                        c3010bC2.T = enumC8956yy22;
                        c3010bC2.U = str3;
                        c3010bC2.V = addFlags;
                        c3010bC2.Y = z10;
                        c3010bC2.Z = z3;
                        c3010bC2.a0 = currentTimeMillis;
                        c3010bC2.e0 = 2;
                        MayaAccessibilityService mayaAccessibilityService10 = MayaAccessibilityService.U;
                        a0 = mayaAccessibilityService2.a0(4000L, 250L, vb2, c3010bC2);
                        if (a0 != enumC7579tT3) {
                            return enumC7579tT3;
                        }
                        C9014zC2 c9014zC213 = c9014zC2;
                        str4 = str25;
                        z4 = z10;
                        j = currentTimeMillis;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        c9014zC22 = c9014zC213;
                        enumC8956yy23 = enumC8956yy22;
                        str5 = str3;
                        z5 = z3;
                        intent = addFlags;
                        obj2 = a0;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                        if (accessibilityNodeInfo == null && !TX2.b(mayaAccessibilityService3.J(), c9014zC22.k())) {
                            try {
                                c9014zC22.a.startActivity(intent);
                            } catch (Throwable unused2) {
                            }
                        }
                        if (accessibilityNodeInfo == null || !TX2.b(mayaAccessibilityService3.J(), c9014zC22.k())) {
                            enumC8956yy24 = enumC8956yy23;
                            str6 = str4;
                            mayaAccessibilityService4 = mayaAccessibilityService3;
                            c9014zC23 = c9014zC22;
                            if (accessibilityNodeInfo == null) {
                                VB2 vb22 = new VB2(c9014zC23, mayaAccessibilityService4, 4);
                                c3010bC2.Q = c9014zC23;
                                c3010bC2.R = mayaAccessibilityService4;
                                c3010bC2.S = str6;
                                c3010bC2.T = enumC8956yy24;
                                c3010bC2.U = str5;
                                c3010bC2.V = null;
                                c3010bC2.Y = z4;
                                c3010bC2.Z = z5;
                                c3010bC2.a0 = j;
                                c3010bC2.e0 = 4;
                                MayaAccessibilityService mayaAccessibilityService11 = MayaAccessibilityService.U;
                                obj2 = mayaAccessibilityService4.a0(8000L, 250L, vb22, c3010bC2);
                                if (obj2 == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                            }
                            if (accessibilityNodeInfo == null) {
                                if (TX2.b(mayaAccessibilityService4.J(), c9014zC23.k())) {
                                    return g(c9014zC23, EnumC9206zy2.NO_SEARCH_BAR, enumC8956yy24, null, null, null, null, 60);
                                }
                                LV lv = AbstractC7349sY.b;
                                C3511dC2 c3511dC2 = new C3511dC2(c9014zC23, null);
                                c3010bC2.Q = c9014zC23;
                                c3010bC2.R = enumC8956yy24;
                                c3010bC2.S = null;
                                c3010bC2.T = null;
                                c3010bC2.U = null;
                                c3010bC2.V = null;
                                c3010bC2.e0 = 5;
                                obj2 = KX2.h(lv, c3511dC2, c3010bC2);
                                if (obj2 == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                enumC8956yy25 = enumC8956yy24;
                                c9014zC24 = c9014zC23;
                                EnumC0366Dn enumC0366Dn = (EnumC0366Dn) obj2;
                                File file = W5.a;
                                W5.c("WA not in front bg_start=".concat(enumC0366Dn.name().toLowerCase(Locale.ROOT)));
                                String a2 = AbstractC0470En.a(enumC0366Dn);
                                return a2.length() != 0 ? g(c9014zC24, EnumC9206zy2.NOT_IN_FRONT, enumC8956yy25, null, null, null, null, 60) : g(c9014zC24, EnumC9206zy2.NOT_IN_FRONT_SWITCH, enumC8956yy25, null, null, null, a2, 28);
                            }
                            i = 0;
                            accessibilityNodeInfo2 = null;
                            if (accessibilityNodeInfo != null && i < 2) {
                                int i7 = i + 1;
                                mayaAccessibilityService4.h(accessibilityNodeInfo);
                                long j3 = i7 >= 2 ? 2500L : 4000L;
                                VB2 vb23 = new VB2(c9014zC23, mayaAccessibilityService4, 5);
                                c3010bC2.Q = c9014zC23;
                                c3010bC2.R = mayaAccessibilityService4;
                                c3010bC2.S = str6;
                                c3010bC2.T = enumC8956yy24;
                                c3010bC2.U = str5;
                                c3010bC2.V = null;
                                c3010bC2.Y = z4;
                                c3010bC2.Z = z5;
                                c3010bC2.a0 = j;
                                c3010bC2.b0 = i7;
                                c3010bC2.e0 = 6;
                                obj2 = mayaAccessibilityService4.a0(j3, 250L, vb23, c3010bC2);
                                if (obj2 != enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                                str7 = str5;
                                enumC8956yy26 = enumC8956yy24;
                                str8 = str6;
                                mayaAccessibilityService5 = mayaAccessibilityService4;
                                c9014zC25 = c9014zC23;
                                z7 = z4;
                                z6 = z5;
                                j2 = j;
                                i2 = i7;
                                accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj2;
                                if (accessibilityNodeInfo4 != null) {
                                    c3010bC2.Q = c9014zC25;
                                    c3010bC2.R = mayaAccessibilityService5;
                                    c3010bC2.S = str8;
                                    c3010bC2.T = enumC8956yy26;
                                    c3010bC2.U = str7;
                                    c3010bC2.Y = z7;
                                    c3010bC2.Z = z6;
                                    c3010bC2.a0 = j2;
                                    c3010bC2.b0 = i2;
                                    c3010bC2.e0 = 7;
                                    boolean z11 = z6;
                                    if (AbstractC4040fJ2.d(300L, c3010bC2) == enumC7579tT3) {
                                        return enumC7579tT3;
                                    }
                                    z4 = z7;
                                    c9014zC23 = c9014zC25;
                                    mayaAccessibilityService4 = mayaAccessibilityService5;
                                    str6 = str8;
                                    enumC8956yy24 = enumC8956yy26;
                                    str5 = str7;
                                    i = i2;
                                    j = j2;
                                    z5 = z11;
                                    accessibilityNodeInfo2 = c9014zC23.J(mayaAccessibilityService4);
                                    if (accessibilityNodeInfo2 == null) {
                                        accessibilityNodeInfo = c9014zC23.I(mayaAccessibilityService4);
                                        if (accessibilityNodeInfo != null) {
                                            int i72 = i + 1;
                                            mayaAccessibilityService4.h(accessibilityNodeInfo);
                                            if (i72 >= 2) {
                                            }
                                            VB2 vb232 = new VB2(c9014zC23, mayaAccessibilityService4, 5);
                                            c3010bC2.Q = c9014zC23;
                                            c3010bC2.R = mayaAccessibilityService4;
                                            c3010bC2.S = str6;
                                            c3010bC2.T = enumC8956yy24;
                                            c3010bC2.U = str5;
                                            c3010bC2.V = null;
                                            c3010bC2.Y = z4;
                                            c3010bC2.Z = z5;
                                            c3010bC2.a0 = j;
                                            c3010bC2.b0 = i72;
                                            c3010bC2.e0 = 6;
                                            obj2 = mayaAccessibilityService4.a0(j3, 250L, vb232, c3010bC2);
                                            if (obj2 != enumC7579tT3) {
                                            }
                                        }
                                    }
                                } else {
                                    z8 = z6;
                                    z4 = z7;
                                    c9014zC23 = c9014zC25;
                                    mayaAccessibilityService4 = mayaAccessibilityService5;
                                    str6 = str8;
                                    enumC8956yy24 = enumC8956yy26;
                                    str5 = str7;
                                    i3 = i2;
                                    accessibilityNodeInfo3 = accessibilityNodeInfo4;
                                    if (accessibilityNodeInfo3 != null || i3 > 1) {
                                        File file2 = W5.a;
                                        String str28 = accessibilityNodeInfo3 != null ? "opened" : "field missing";
                                        long currentTimeMillis2 = System.currentTimeMillis() - j2;
                                        str9 = "Chat with ";
                                        boolean b = TX2.b(mayaAccessibilityService4.J(), c9014zC23.k());
                                        enumC7579tT = enumC7579tT3;
                                        str10 = str5;
                                        StringBuilder q = AbstractC5894mj.q("WA search ", i3, str28, " taps=", " since_launch_ms=");
                                        q.append(currentTimeMillis2);
                                        q.append(" front=");
                                        q.append(b);
                                        W5.c(q.toString());
                                    } else {
                                        str9 = "Chat with ";
                                        str10 = str5;
                                        enumC7579tT = enumC7579tT3;
                                    }
                                    if (accessibilityNodeInfo3 == null) {
                                        return g(c9014zC23, EnumC9206zy2.NO_SEARCH_FIELD, enumC8956yy24, null, null, null, null, 60);
                                    }
                                    if (z4 || !z8) {
                                        enumC7579tT2 = enumC7579tT;
                                        str11 = str10;
                                        str12 = null;
                                        c5040jJ0 = new C5040jJ0();
                                        if (str11 != null && !str11.equalsIgnoreCase(str6)) {
                                            c5040jJ0.add(str11);
                                        }
                                        c5040jJ0.add(str6);
                                        if (str12 != null) {
                                            if (!c5040jJ0.isEmpty()) {
                                                ListIterator listIterator3 = c5040jJ0.listIterator(0);
                                                do {
                                                    c7910un0 = (C7910un0) listIterator3;
                                                    if (c7910un0.hasNext()) {
                                                    }
                                                } while (!AbstractC2396Xa2.o((String) c7910un0.next(), str12));
                                            }
                                            c5040jJ0.add(str12);
                                        }
                                        C5040jJ0 e2 = AbstractC4716i03.e(c5040jJ0);
                                        if (str11 != null) {
                                            W5.c("WA name respelt");
                                        }
                                        listIterator = e2.listIterator(0);
                                        str14 = str6;
                                        c9014zC27 = c9014zC23;
                                        mb2 = null;
                                        mayaAccessibilityService6 = mayaAccessibilityService4;
                                        c5040jJ05 = e2;
                                        if (listIterator.hasNext()) {
                                            String str29 = (String) listIterator.next();
                                            mayaAccessibilityService6.getClass();
                                            if (!MayaAccessibilityService.Q(accessibilityNodeInfo3, str29)) {
                                                return g(c9014zC27, EnumC9206zy2.NAME_NOT_TYPED, enumC8956yy24, str14, null, null, null, 56);
                                            }
                                            c3010bC2.Q = c9014zC27;
                                            c3010bC2.R = mayaAccessibilityService6;
                                            c3010bC2.S = str14;
                                            c3010bC2.T = enumC8956yy24;
                                            c3010bC2.U = accessibilityNodeInfo3;
                                            c3010bC2.V = c5040jJ05;
                                            c3010bC2.W = listIterator;
                                            c3010bC2.X = str29;
                                            c3010bC2.e0 = 9;
                                            if (AbstractC4040fJ2.d(1800L, c3010bC2) == enumC7579tT2) {
                                                return enumC7579tT2;
                                            }
                                            enumC8956yy28 = enumC8956yy24;
                                            str16 = str14;
                                            mayaAccessibilityService7 = mayaAccessibilityService6;
                                            c9014zC28 = c9014zC27;
                                            c3010bC22 = c3010bC2;
                                            accessibilityNodeInfo5 = accessibilityNodeInfo3;
                                            str15 = str29;
                                            c5040jJ04 = c5040jJ05;
                                            C3260cC2 c3260cC2 = new C3260cC2(c9014zC28, mayaAccessibilityService7, str15, 0);
                                            c3010bC22.Q = c9014zC28;
                                            c3010bC22.R = mayaAccessibilityService7;
                                            c3010bC22.S = str16;
                                            c3010bC22.T = enumC8956yy28;
                                            c3010bC22.U = accessibilityNodeInfo5;
                                            c3010bC22.V = c5040jJ04;
                                            c3010bC22.W = listIterator;
                                            c3010bC22.X = null;
                                            c3010bC22.e0 = 10;
                                            MayaAccessibilityService mayaAccessibilityService12 = MayaAccessibilityService.U;
                                            z9 = false;
                                            C9014zC2 c9014zC214 = c9014zC28;
                                            a03 = mayaAccessibilityService7.a0(5000L, 250L, c3260cC2, c3010bC22);
                                            if (a03 != enumC7579tT2) {
                                                return enumC7579tT2;
                                            }
                                            c3010bC2 = c3010bC22;
                                            mayaAccessibilityService6 = mayaAccessibilityService7;
                                            c9014zC29 = c9014zC214;
                                            accessibilityNodeInfo6 = accessibilityNodeInfo5;
                                            obj2 = a03;
                                            c5040jJ02 = c5040jJ04;
                                            mb2 = (MB2) obj2;
                                            if (mb2 != null) {
                                                mayaAccessibilityService6.getClass();
                                                str18 = str26;
                                                MayaAccessibilityService.Q(accessibilityNodeInfo6, str18);
                                                c3010bC2.Q = c9014zC29;
                                                c3010bC2.R = mayaAccessibilityService6;
                                                c3010bC2.S = str16;
                                                c3010bC2.T = enumC8956yy28;
                                                c3010bC2.U = accessibilityNodeInfo6;
                                                c3010bC2.V = c5040jJ02;
                                                c3010bC2.W = mb2;
                                                c3010bC2.X = listIterator;
                                                c3010bC2.e0 = 11;
                                                if (AbstractC4040fJ2.d(300L, c3010bC2) == enumC7579tT2) {
                                                    return enumC7579tT2;
                                                }
                                                str14 = str16;
                                                enumC8956yy24 = enumC8956yy28;
                                                AccessibilityNodeInfo accessibilityNodeInfo8 = accessibilityNodeInfo6;
                                                listIterator2 = listIterator;
                                                accessibilityNodeInfo7 = accessibilityNodeInfo8;
                                                c5040jJ06 = c5040jJ02;
                                                accessibilityNodeInfo3 = accessibilityNodeInfo7;
                                                listIterator = listIterator2;
                                                str26 = str18;
                                                c9014zC27 = c9014zC29;
                                                c5040jJ05 = c5040jJ06;
                                                if (listIterator.hasNext()) {
                                                    str17 = str26;
                                                    z9 = false;
                                                    enumC8956yy28 = enumC8956yy24;
                                                    c3010bC23 = c3010bC2;
                                                    mayaAccessibilityService8 = mayaAccessibilityService6;
                                                    c5040jJ03 = c5040jJ05;
                                                    if (mb2 != null) {
                                                        return g(c9014zC27, EnumC9206zy2.NO_SUCH_CHAT, enumC8956yy28, str14, null, null, null, 56);
                                                    }
                                                    AccessibilityNodeInfo accessibilityNodeInfo9 = mb2.a;
                                                    CharSequence text = accessibilityNodeInfo9.getText();
                                                    String obj3 = (text == null || (obj = text.toString()) == null) ? null : AbstractC1564Pa2.s0(obj).toString();
                                                    if (obj3 != null) {
                                                        str17 = obj3;
                                                    }
                                                    c9014zC27.getClass();
                                                    AccessibilityNodeInfo accessibilityNodeInfo10 = accessibilityNodeInfo9;
                                                    while (true) {
                                                        if (accessibilityNodeInfo10 == null) {
                                                            accessibilityNodeInfo10 = null;
                                                        } else if (!accessibilityNodeInfo10.isClickable()) {
                                                            accessibilityNodeInfo10 = accessibilityNodeInfo10.getParent();
                                                        }
                                                    }
                                                    if (!(accessibilityNodeInfo10 != null ? mayaAccessibilityService8.h(accessibilityNodeInfo10) : z9)) {
                                                        mayaAccessibilityService8.getClass();
                                                        Rect d2 = MayaAccessibilityService.d(accessibilityNodeInfo9);
                                                        if (d2 != null && d2.width() > 0) {
                                                            mayaAccessibilityService8.T(d2.exactCenterX(), d2.exactCenterY());
                                                        }
                                                    }
                                                    VB2 vb24 = new VB2(mayaAccessibilityService8, c9014zC27, 6);
                                                    c3010bC23.Q = c9014zC27;
                                                    c3010bC23.R = mayaAccessibilityService8;
                                                    c3010bC23.S = str14;
                                                    c3010bC23.T = enumC8956yy28;
                                                    c3010bC23.U = c5040jJ03;
                                                    c3010bC23.V = mb2;
                                                    c3010bC23.W = str17;
                                                    c3010bC23.X = null;
                                                    c3010bC23.e0 = 12;
                                                    MayaAccessibilityService mayaAccessibilityService13 = MayaAccessibilityService.U;
                                                    a02 = mayaAccessibilityService8.a0(6000L, 250L, vb24, c3010bC23);
                                                    if (a02 == enumC7579tT2) {
                                                        return enumC7579tT2;
                                                    }
                                                    c3010bC2 = c3010bC23;
                                                    c9014zC210 = c9014zC27;
                                                    enumC8956yy29 = enumC8956yy28;
                                                    c5040jJ07 = c5040jJ03;
                                                    if (((AccessibilityNodeInfo) a02) != null) {
                                                        return g(c9014zC210, EnumC9206zy2.CHAT_NOT_OPENED, enumC8956yy29, str14, null, null, null, 56);
                                                    }
                                                    VB2 vb25 = new VB2(c9014zC210, mayaAccessibilityService8, 8);
                                                    c3010bC2.Q = c9014zC210;
                                                    c3010bC2.R = mayaAccessibilityService8;
                                                    c3010bC2.S = str14;
                                                    c3010bC2.T = enumC8956yy29;
                                                    c3010bC2.U = c5040jJ07;
                                                    c3010bC2.V = mb2;
                                                    c3010bC2.W = str17;
                                                    c3010bC2.e0 = 13;
                                                    MayaAccessibilityService mayaAccessibilityService14 = MayaAccessibilityService.U;
                                                    Object a04 = mayaAccessibilityService8.a0(1500L, 250L, vb25, c3010bC2);
                                                    if (a04 == enumC7579tT2) {
                                                        return enumC7579tT2;
                                                    }
                                                    enumC8956yy210 = enumC8956yy29;
                                                    mayaAccessibilityService9 = mayaAccessibilityService8;
                                                    str19 = str14;
                                                    list = c5040jJ07;
                                                    mb22 = mb2;
                                                    obj2 = a04;
                                                    c3010bC24 = c3010bC2;
                                                    c9014zC211 = c9014zC210;
                                                    str20 = (String) obj2;
                                                    if (str20 != null) {
                                                        return new OB2(AbstractC1815Rl1.g("Chat opened for '", str19, "' (chat ka naam screen se padh nahi payi)."), 4, str19);
                                                    }
                                                    List list2 = C7407sm1.a;
                                                    int a3 = C7407sm1.a(str20, list, str17, mb22.b, H30.N);
                                                    if (a3 == 3) {
                                                        if (RQ2.b(c9014zC211.a, "android.permission.READ_CONTACTS") == 0) {
                                                            z9 = true;
                                                        }
                                                        if (z9) {
                                                            LV lv2 = AbstractC7349sY.b;
                                                            C3761eC2 c3761eC2 = new C3761eC2(c9014zC211, null);
                                                            c3010bC24.Q = c9014zC211;
                                                            c3010bC24.R = mayaAccessibilityService9;
                                                            c3010bC24.S = str19;
                                                            c3010bC24.T = enumC8956yy210;
                                                            c3010bC24.U = list;
                                                            c3010bC24.V = mb22;
                                                            c3010bC24.W = str17;
                                                            c3010bC24.X = str20;
                                                            c3010bC24.e0 = 14;
                                                            Object h2 = KX2.h(lv2, c3761eC2, c3010bC24);
                                                            if (h2 == enumC7579tT2) {
                                                                return enumC7579tT2;
                                                            }
                                                            str23 = str17;
                                                            obj2 = h2;
                                                            str24 = str20;
                                                            List list3 = C7407sm1.a;
                                                            a = C7407sm1.a(str24, list, str23, mb22.b, (List) obj2);
                                                            i4 = 2;
                                                            if (a == 2) {
                                                                W5.c("WA chat alias why=number");
                                                            }
                                                            enumC8956yy211 = enumC8956yy210;
                                                            str21 = str19;
                                                            c9014zC212 = c9014zC211;
                                                            str22 = str24;
                                                            i5 = a;
                                                            C = AbstractC8195vw.C(i5);
                                                            if (C == 0) {
                                                                return new OB2(AbstractC1815Rl1.g(str9, str22, " opened."), 4, str22);
                                                            }
                                                            if (C == 1) {
                                                                return new OB2(AT0.i("'", str21, "' ki chat khul gayi — WhatsApp me ye '", str22, "' naam se hai (ek hi insaan, do naam se saved)."), str22, str21);
                                                            }
                                                            if (C != i4) {
                                                                throw new RuntimeException();
                                                            }
                                                            File file3 = W5.a;
                                                            W5.c("WA chat wrong row_name=" + mb22.b);
                                                            mayaAccessibilityService9.performGlobalAction(1);
                                                            return g(c9014zC212, EnumC9206zy2.WRONG_CHAT, enumC8956yy211, str21, null, str22, null, 40);
                                                        }
                                                    }
                                                    i4 = 2;
                                                    if (a3 == 2) {
                                                        W5.c("WA chat alias why=row");
                                                    }
                                                    enumC8956yy211 = enumC8956yy210;
                                                    str21 = str19;
                                                    i5 = a3;
                                                    str22 = str20;
                                                    c9014zC212 = c9014zC211;
                                                    C = AbstractC8195vw.C(i5);
                                                    if (C == 0) {
                                                    }
                                                }
                                            } else {
                                                str17 = str26;
                                                str14 = str16;
                                                c3010bC23 = c3010bC2;
                                                mayaAccessibilityService8 = mayaAccessibilityService6;
                                                c9014zC27 = c9014zC29;
                                                c5040jJ03 = c5040jJ02;
                                                if (mb2 != null) {
                                                }
                                            }
                                        }
                                    } else {
                                        LV lv3 = AbstractC7349sY.b;
                                        C4012fC2 c4012fC2 = new C4012fC2(c9014zC23, str6, null);
                                        c3010bC2.Q = c9014zC23;
                                        c3010bC2.R = mayaAccessibilityService4;
                                        c3010bC2.S = str6;
                                        c3010bC2.T = enumC8956yy24;
                                        str11 = str10;
                                        c3010bC2.U = str11;
                                        c3010bC2.V = accessibilityNodeInfo3;
                                        c3010bC2.e0 = 8;
                                        obj2 = KX2.h(lv3, c4012fC2, c3010bC2);
                                        enumC7579tT2 = enumC7579tT;
                                        if (obj2 == enumC7579tT2) {
                                            return enumC7579tT2;
                                        }
                                        enumC8956yy27 = enumC8956yy24;
                                        str13 = str6;
                                        c9014zC26 = c9014zC23;
                                        str12 = (String) obj2;
                                        str6 = str13;
                                        c9014zC23 = c9014zC26;
                                        enumC8956yy24 = enumC8956yy27;
                                        c5040jJ0 = new C5040jJ0();
                                        if (str11 != null) {
                                            c5040jJ0.add(str11);
                                        }
                                        c5040jJ0.add(str6);
                                        if (str12 != null) {
                                        }
                                        C5040jJ0 e22 = AbstractC4716i03.e(c5040jJ0);
                                        if (str11 != null) {
                                        }
                                        listIterator = e22.listIterator(0);
                                        str14 = str6;
                                        c9014zC27 = c9014zC23;
                                        mb2 = null;
                                        mayaAccessibilityService6 = mayaAccessibilityService4;
                                        c5040jJ05 = e22;
                                        if (listIterator.hasNext()) {
                                        }
                                    }
                                }
                            }
                            i3 = i;
                            z8 = z5;
                            j2 = j;
                            accessibilityNodeInfo3 = accessibilityNodeInfo2;
                            if (accessibilityNodeInfo3 != null) {
                            }
                            File file22 = W5.a;
                            if (accessibilityNodeInfo3 != null) {
                            }
                            long currentTimeMillis22 = System.currentTimeMillis() - j2;
                            str9 = "Chat with ";
                            boolean b2 = TX2.b(mayaAccessibilityService4.J(), c9014zC23.k());
                            enumC7579tT = enumC7579tT3;
                            str10 = str5;
                            StringBuilder q2 = AbstractC5894mj.q("WA search ", i3, str28, " taps=", " since_launch_ms=");
                            q2.append(currentTimeMillis22);
                            q2.append(" front=");
                            q2.append(b2);
                            W5.c(q2.toString());
                            if (accessibilityNodeInfo3 == null) {
                            }
                        } else {
                            c3010bC2.Q = c9014zC22;
                            c3010bC2.R = mayaAccessibilityService3;
                            c3010bC2.S = str4;
                            c3010bC2.T = enumC8956yy23;
                            c3010bC2.U = str5;
                            c3010bC2.V = null;
                            c3010bC2.Y = z4;
                            c3010bC2.Z = z5;
                            c3010bC2.a0 = j;
                            c3010bC2.e0 = 3;
                            obj2 = c9014zC22.d(mayaAccessibilityService3, intent, c3010bC2);
                            if (obj2 == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            enumC8956yy24 = enumC8956yy23;
                            str6 = str4;
                            mayaAccessibilityService4 = mayaAccessibilityService3;
                            c9014zC23 = c9014zC22;
                            accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                            if (accessibilityNodeInfo == null) {
                            }
                            if (accessibilityNodeInfo == null) {
                            }
                        }
                        break;
                    case 1:
                        boolean z12 = c3010bC2.Z;
                        z10 = c3010bC2.Y;
                        str2 = (String) c3010bC2.U;
                        enumC8956yy22 = c3010bC2.T;
                        String str30 = c3010bC2.S;
                        mayaAccessibilityService2 = (MayaAccessibilityService) c3010bC2.R;
                        c9014zC2 = c3010bC2.Q;
                        LX2.c(obj2);
                        z3 = z12;
                        str25 = str30;
                        String str272 = (String) obj2;
                        v = str2;
                        str3 = str272;
                        if (v == null) {
                        }
                        addFlags = c9014zC2.a.getPackageManager().getLaunchIntentForPackage(c9014zC2.k()).addFlags(335544320);
                        long currentTimeMillis3 = System.currentTimeMillis();
                        c9014zC2.a.startActivity(addFlags);
                        VB2 vb26 = new VB2(c9014zC2, mayaAccessibilityService2, 7);
                        c3010bC2.Q = c9014zC2;
                        c3010bC2.R = mayaAccessibilityService2;
                        c3010bC2.S = str25;
                        c3010bC2.T = enumC8956yy22;
                        c3010bC2.U = str3;
                        c3010bC2.V = addFlags;
                        c3010bC2.Y = z10;
                        c3010bC2.Z = z3;
                        c3010bC2.a0 = currentTimeMillis3;
                        c3010bC2.e0 = 2;
                        MayaAccessibilityService mayaAccessibilityService102 = MayaAccessibilityService.U;
                        a0 = mayaAccessibilityService2.a0(4000L, 250L, vb26, c3010bC2);
                        if (a0 != enumC7579tT3) {
                        }
                        break;
                    case 2:
                        j = c3010bC2.a0;
                        z5 = c3010bC2.Z;
                        z4 = c3010bC2.Y;
                        Intent intent2 = (Intent) c3010bC2.V;
                        String str31 = (String) c3010bC2.U;
                        enumC8956yy23 = c3010bC2.T;
                        str4 = c3010bC2.S;
                        mayaAccessibilityService3 = (MayaAccessibilityService) c3010bC2.R;
                        c9014zC22 = c3010bC2.Q;
                        LX2.c(obj2);
                        intent = intent2;
                        str5 = str31;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                        if (accessibilityNodeInfo == null) {
                            c9014zC22.a.startActivity(intent);
                            break;
                        }
                        if (accessibilityNodeInfo == null) {
                            break;
                        }
                        enumC8956yy24 = enumC8956yy23;
                        str6 = str4;
                        mayaAccessibilityService4 = mayaAccessibilityService3;
                        c9014zC23 = c9014zC22;
                        if (accessibilityNodeInfo == null) {
                        }
                        if (accessibilityNodeInfo == null) {
                        }
                        break;
                    case 3:
                        j = c3010bC2.a0;
                        z5 = c3010bC2.Z;
                        z4 = c3010bC2.Y;
                        str5 = (String) c3010bC2.U;
                        enumC8956yy24 = c3010bC2.T;
                        str6 = c3010bC2.S;
                        mayaAccessibilityService4 = (MayaAccessibilityService) c3010bC2.R;
                        c9014zC23 = c3010bC2.Q;
                        LX2.c(obj2);
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                        if (accessibilityNodeInfo == null) {
                        }
                        if (accessibilityNodeInfo == null) {
                        }
                        break;
                    case 4:
                        j = c3010bC2.a0;
                        z5 = c3010bC2.Z;
                        z4 = c3010bC2.Y;
                        str5 = (String) c3010bC2.U;
                        enumC8956yy24 = c3010bC2.T;
                        str6 = c3010bC2.S;
                        mayaAccessibilityService4 = (MayaAccessibilityService) c3010bC2.R;
                        c9014zC23 = c3010bC2.Q;
                        LX2.c(obj2);
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                        if (accessibilityNodeInfo == null) {
                        }
                        break;
                    case 5:
                        EnumC8956yy2 enumC8956yy212 = (EnumC8956yy2) c3010bC2.R;
                        C9014zC2 c9014zC215 = c3010bC2.Q;
                        LX2.c(obj2);
                        enumC8956yy25 = enumC8956yy212;
                        c9014zC24 = c9014zC215;
                        EnumC0366Dn enumC0366Dn2 = (EnumC0366Dn) obj2;
                        File file4 = W5.a;
                        W5.c("WA not in front bg_start=".concat(enumC0366Dn2.name().toLowerCase(Locale.ROOT)));
                        String a22 = AbstractC0470En.a(enumC0366Dn2);
                        if (a22.length() != 0) {
                        }
                        break;
                    case 6:
                        i2 = c3010bC2.b0;
                        j2 = c3010bC2.a0;
                        z6 = c3010bC2.Z;
                        boolean z13 = c3010bC2.Y;
                        String str32 = (String) c3010bC2.U;
                        EnumC8956yy2 enumC8956yy213 = c3010bC2.T;
                        String str33 = c3010bC2.S;
                        MayaAccessibilityService mayaAccessibilityService15 = (MayaAccessibilityService) c3010bC2.R;
                        C9014zC2 c9014zC216 = c3010bC2.Q;
                        LX2.c(obj2);
                        z7 = z13;
                        enumC8956yy26 = enumC8956yy213;
                        mayaAccessibilityService5 = mayaAccessibilityService15;
                        str7 = str32;
                        str8 = str33;
                        c9014zC25 = c9014zC216;
                        accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj2;
                        if (accessibilityNodeInfo4 != null) {
                        }
                        break;
                    case 7:
                        int i8 = c3010bC2.b0;
                        long j4 = c3010bC2.a0;
                        boolean z14 = c3010bC2.Z;
                        boolean z15 = c3010bC2.Y;
                        String str34 = (String) c3010bC2.U;
                        EnumC8956yy2 enumC8956yy214 = c3010bC2.T;
                        String str35 = c3010bC2.S;
                        MayaAccessibilityService mayaAccessibilityService16 = (MayaAccessibilityService) c3010bC2.R;
                        C9014zC2 c9014zC217 = c3010bC2.Q;
                        LX2.c(obj2);
                        i = i8;
                        j = j4;
                        z5 = z14;
                        z4 = z15;
                        c9014zC23 = c9014zC217;
                        mayaAccessibilityService4 = mayaAccessibilityService16;
                        str6 = str35;
                        enumC8956yy24 = enumC8956yy214;
                        str5 = str34;
                        accessibilityNodeInfo2 = c9014zC23.J(mayaAccessibilityService4);
                        if (accessibilityNodeInfo2 == null) {
                        }
                        i3 = i;
                        z8 = z5;
                        j2 = j;
                        accessibilityNodeInfo3 = accessibilityNodeInfo2;
                        if (accessibilityNodeInfo3 != null) {
                        }
                        File file222 = W5.a;
                        if (accessibilityNodeInfo3 != null) {
                        }
                        long currentTimeMillis222 = System.currentTimeMillis() - j2;
                        str9 = "Chat with ";
                        boolean b22 = TX2.b(mayaAccessibilityService4.J(), c9014zC23.k());
                        enumC7579tT = enumC7579tT3;
                        str10 = str5;
                        StringBuilder q22 = AbstractC5894mj.q("WA search ", i3, str28, " taps=", " since_launch_ms=");
                        q22.append(currentTimeMillis222);
                        q22.append(" front=");
                        q22.append(b22);
                        W5.c(q22.toString());
                        if (accessibilityNodeInfo3 == null) {
                        }
                        break;
                    case 8:
                        accessibilityNodeInfo3 = (AccessibilityNodeInfo) c3010bC2.V;
                        String str36 = (String) c3010bC2.U;
                        enumC8956yy27 = c3010bC2.T;
                        str13 = c3010bC2.S;
                        MayaAccessibilityService mayaAccessibilityService17 = (MayaAccessibilityService) c3010bC2.R;
                        c9014zC26 = c3010bC2.Q;
                        LX2.c(obj2);
                        str9 = "Chat with ";
                        mayaAccessibilityService4 = mayaAccessibilityService17;
                        str11 = str36;
                        enumC7579tT2 = enumC7579tT3;
                        str12 = (String) obj2;
                        str6 = str13;
                        c9014zC23 = c9014zC26;
                        enumC8956yy24 = enumC8956yy27;
                        c5040jJ0 = new C5040jJ0();
                        if (str11 != null) {
                        }
                        c5040jJ0.add(str6);
                        if (str12 != null) {
                        }
                        C5040jJ0 e222 = AbstractC4716i03.e(c5040jJ0);
                        if (str11 != null) {
                        }
                        listIterator = e222.listIterator(0);
                        str14 = str6;
                        c9014zC27 = c9014zC23;
                        mb2 = null;
                        mayaAccessibilityService6 = mayaAccessibilityService4;
                        c5040jJ05 = e222;
                        if (listIterator.hasNext()) {
                        }
                        break;
                    case 9:
                        str15 = (String) c3010bC2.X;
                        ?? r1 = (Iterator) c3010bC2.W;
                        ?? r2 = (List) c3010bC2.V;
                        AccessibilityNodeInfo accessibilityNodeInfo11 = (AccessibilityNodeInfo) c3010bC2.U;
                        enumC8956yy28 = c3010bC2.T;
                        str16 = c3010bC2.S;
                        MayaAccessibilityService mayaAccessibilityService18 = (MayaAccessibilityService) c3010bC2.R;
                        C9014zC2 c9014zC218 = c3010bC2.Q;
                        LX2.c(obj2);
                        accessibilityNodeInfo5 = accessibilityNodeInfo11;
                        str9 = "Chat with ";
                        c3010bC22 = c3010bC2;
                        listIterator = r1;
                        enumC7579tT2 = enumC7579tT3;
                        mayaAccessibilityService7 = mayaAccessibilityService18;
                        c9014zC28 = c9014zC218;
                        c5040jJ04 = r2;
                        C3260cC2 c3260cC22 = new C3260cC2(c9014zC28, mayaAccessibilityService7, str15, 0);
                        c3010bC22.Q = c9014zC28;
                        c3010bC22.R = mayaAccessibilityService7;
                        c3010bC22.S = str16;
                        c3010bC22.T = enumC8956yy28;
                        c3010bC22.U = accessibilityNodeInfo5;
                        c3010bC22.V = c5040jJ04;
                        c3010bC22.W = listIterator;
                        c3010bC22.X = null;
                        c3010bC22.e0 = 10;
                        MayaAccessibilityService mayaAccessibilityService122 = MayaAccessibilityService.U;
                        z9 = false;
                        C9014zC2 c9014zC2142 = c9014zC28;
                        a03 = mayaAccessibilityService7.a0(5000L, 250L, c3260cC22, c3010bC22);
                        if (a03 != enumC7579tT2) {
                        }
                        break;
                    case 10:
                        ?? r0 = (Iterator) c3010bC2.W;
                        ?? r12 = (List) c3010bC2.V;
                        AccessibilityNodeInfo accessibilityNodeInfo12 = (AccessibilityNodeInfo) c3010bC2.U;
                        EnumC8956yy2 enumC8956yy215 = c3010bC2.T;
                        String str37 = c3010bC2.S;
                        MayaAccessibilityService mayaAccessibilityService19 = (MayaAccessibilityService) c3010bC2.R;
                        C9014zC2 c9014zC219 = c3010bC2.Q;
                        LX2.c(obj2);
                        str9 = "Chat with ";
                        c9014zC29 = c9014zC219;
                        accessibilityNodeInfo6 = accessibilityNodeInfo12;
                        mayaAccessibilityService6 = mayaAccessibilityService19;
                        c5040jJ02 = r12;
                        str16 = str37;
                        enumC7579tT2 = enumC7579tT3;
                        enumC8956yy28 = enumC8956yy215;
                        listIterator = r0;
                        z9 = false;
                        mb2 = (MB2) obj2;
                        if (mb2 != null) {
                        }
                        break;
                    case 11:
                        ?? r02 = (Iterator) c3010bC2.X;
                        MB2 mb23 = (MB2) c3010bC2.W;
                        ?? r22 = (List) c3010bC2.V;
                        accessibilityNodeInfo7 = (AccessibilityNodeInfo) c3010bC2.U;
                        EnumC8956yy2 enumC8956yy216 = c3010bC2.T;
                        String str38 = c3010bC2.S;
                        mayaAccessibilityService6 = (MayaAccessibilityService) c3010bC2.R;
                        c9014zC29 = c3010bC2.Q;
                        LX2.c(obj2);
                        mb2 = mb23;
                        str9 = "Chat with ";
                        str14 = str38;
                        enumC7579tT2 = enumC7579tT3;
                        str18 = str26;
                        listIterator2 = r02;
                        enumC8956yy24 = enumC8956yy216;
                        c5040jJ06 = r22;
                        accessibilityNodeInfo3 = accessibilityNodeInfo7;
                        listIterator = listIterator2;
                        str26 = str18;
                        c9014zC27 = c9014zC29;
                        c5040jJ05 = c5040jJ06;
                        if (listIterator.hasNext()) {
                        }
                        break;
                    case 12:
                        String str39 = (String) c3010bC2.W;
                        MB2 mb24 = (MB2) c3010bC2.V;
                        ?? r23 = (List) c3010bC2.U;
                        enumC8956yy29 = c3010bC2.T;
                        String str40 = c3010bC2.S;
                        mayaAccessibilityService8 = (MayaAccessibilityService) c3010bC2.R;
                        c9014zC210 = c3010bC2.Q;
                        LX2.c(obj2);
                        str17 = str39;
                        a02 = obj2;
                        str9 = "Chat with ";
                        str14 = str40;
                        z9 = false;
                        mb2 = mb24;
                        enumC7579tT2 = enumC7579tT3;
                        c5040jJ07 = r23;
                        if (((AccessibilityNodeInfo) a02) != null) {
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        String str41 = (String) c3010bC2.W;
                        MB2 mb25 = (MB2) c3010bC2.V;
                        List list4 = (List) c3010bC2.U;
                        EnumC8956yy2 enumC8956yy217 = c3010bC2.T;
                        String str42 = c3010bC2.S;
                        MayaAccessibilityService mayaAccessibilityService20 = (MayaAccessibilityService) c3010bC2.R;
                        C9014zC2 c9014zC220 = c3010bC2.Q;
                        LX2.c(obj2);
                        str17 = str41;
                        str9 = "Chat with ";
                        mayaAccessibilityService9 = mayaAccessibilityService20;
                        c3010bC24 = c3010bC2;
                        c9014zC211 = c9014zC220;
                        z9 = false;
                        str19 = str42;
                        enumC8956yy210 = enumC8956yy217;
                        list = list4;
                        mb22 = mb25;
                        enumC7579tT2 = enumC7579tT3;
                        str20 = (String) obj2;
                        if (str20 != null) {
                        }
                        break;
                    case TYPE_ENUM_VALUE:
                        str24 = (String) c3010bC2.X;
                        str23 = (String) c3010bC2.W;
                        mb22 = (MB2) c3010bC2.V;
                        list = (List) c3010bC2.U;
                        enumC8956yy210 = c3010bC2.T;
                        str19 = c3010bC2.S;
                        mayaAccessibilityService9 = (MayaAccessibilityService) c3010bC2.R;
                        c9014zC211 = c3010bC2.Q;
                        LX2.c(obj2);
                        str9 = "Chat with ";
                        List list32 = C7407sm1.a;
                        a = C7407sm1.a(str24, list, str23, mb22.b, (List) obj2);
                        i4 = 2;
                        if (a == 2) {
                        }
                        enumC8956yy211 = enumC8956yy210;
                        str21 = str19;
                        c9014zC212 = c9014zC211;
                        str22 = str24;
                        i5 = a;
                        C = AbstractC8195vw.C(i5);
                        if (C == 0) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c3010bC2 = new C3010bC2(this, cs);
        Object obj22 = c3010bC2.c0;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        String str262 = "";
        switch (c3010bC2.e0) {
        }
    }

    public final String v(MayaAccessibilityService mayaAccessibilityService) {
        String j;
        String obj;
        CharSequence text;
        if (!TX2.b(mayaAccessibilityService.J(), k()) || AbstractC8452wx2.e(this, ":id/entry", mayaAccessibilityService) == null) {
            return null;
        }
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/conversation_contact_name", mayaAccessibilityService);
        if (e2 == null || (text = e2.getText()) == null || (j = text.toString()) == null) {
            j = j(mayaAccessibilityService.q(k().concat(":id/toolbar")));
        }
        if (j == null || (obj = AbstractC1564Pa2.s0(j).toString()) == null || obj.length() <= 0) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(CS cs, String str, boolean z) {
        C4263gC2 c4263gC2;
        int i;
        C9014zC2 c9014zC2;
        MayaAccessibilityService mayaAccessibilityService;
        if (cs instanceof C4263gC2) {
            c4263gC2 = (C4263gC2) cs;
            int i2 = c4263gC2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4263gC2.V = i2 - Integer.MIN_VALUE;
                C4263gC2 c4263gC22 = c4263gC2;
                Object obj = c4263gC22.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4263gC22.V;
                if (i != 0) {
                    LX2.c(obj);
                    c4263gC22.Q = this;
                    c4263gC22.R = str;
                    c4263gC22.S = z;
                    c4263gC22.V = 1;
                    obj = C3707e.a.a(2500L, c4263gC22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c9014zC2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c4263gC22.S;
                    str = c4263gC22.R;
                    c9014zC2 = c4263gC22.Q;
                    LX2.c(obj);
                }
                String str2 = str;
                boolean z2 = z;
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    c9014zC2.getClass();
                    return X();
                }
                EnumC8956yy2 enumC8956yy2 = EnumC8956yy2.S;
                c4263gC22.Q = null;
                c4263gC22.R = null;
                c4263gC22.V = 2;
                obj = u(c9014zC2, mayaAccessibilityService, str2, z2, null, enumC8956yy2, c4263gC22, 24);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c4263gC2 = new C4263gC2(this, cs);
        C4263gC2 c4263gC222 = c4263gC2;
        Object obj2 = c4263gC222.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4263gC222.V;
        if (i != 0) {
        }
        String str22 = str;
        boolean z22 = z;
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    public final Object x(MayaAccessibilityService mayaAccessibilityService, C6515pC2 c6515pC2) {
        if (!TX2.b(mayaAccessibilityService.J(), k())) {
            return null;
        }
        AccessibilityNodeInfo D = D(mayaAccessibilityService);
        if (D != null) {
            return D;
        }
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/menuitem_search", mayaAccessibilityService);
        if (e2 == null) {
            e2 = mayaAccessibilityService.o("Search");
        }
        if (e2 == null) {
            return null;
        }
        mayaAccessibilityService.h(e2);
        return mayaAccessibilityService.a0(4000L, 250L, new VB2(mayaAccessibilityService, this, 9), c6515pC2);
    }

    public final AbstractC7601tY1 y(MayaAccessibilityService mayaAccessibilityService, String str, boolean z) {
        Object obj;
        boolean b = TX2.b(mayaAccessibilityService.J(), k());
        C7101rY1 c7101rY1 = C7101rY1.a;
        if (!b) {
            return c7101rY1;
        }
        ArrayList A = A(mayaAccessibilityService, z);
        ArrayList arrayList = new ArrayList(UK.t(A, 10));
        Iterator it = A.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CharSequence text = ((AccessibilityNodeInfo) it.next()).getText();
            obj = text != null ? text.toString() : null;
            if (obj == null) {
                obj = "";
            }
            arrayList.add(obj);
        }
        String d2 = AbstractC8856yZ2.d(str);
        if (d2.length() == 0) {
            return c7101rY1;
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            arrayList2.add(new C1727Qp1(Integer.valueOf(i), AbstractC1564Pa2.s0((String) next).toString()));
            i = i2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            C1727Qp1 c1727Qp1 = (C1727Qp1) next2;
            if (((CharSequence) c1727Qp1.O).length() > 0) {
                List list = OC2.a;
                if (!OC2.b((String) c1727Qp1.O)) {
                    arrayList3.add(next2);
                }
            }
        }
        Iterator it4 = arrayList3.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next3 = it4.next();
            List d0 = AbstractC1564Pa2.d0(((String) ((C1727Qp1) next3).O).toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n', 160}, 0, 6);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : d0) {
                if (((String) obj2).length() > 0) {
                    arrayList4.add(obj2);
                }
            }
            if (SK.R(arrayList4, " ", null, null, null, 62).equals(d2)) {
                obj = next3;
                break;
            }
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
        if (c1727Qp12 != null) {
            return new C7351sY1((String) c1727Qp12.O, ((Number) c1727Qp12.N).intValue(), true);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            C1727Qp1 c1727Qp13 = (C1727Qp1) it5.next();
            int intValue = ((Number) c1727Qp13.N).intValue();
            String str2 = (String) c1727Qp13.O;
            if (hashSet.add(AbstractC8856yZ2.d(str2))) {
                float l = AbstractC3849eY2.c(str2, str) ? 2.0f : AbstractC8824yR2.l(new WW(str, 8), str2);
                if (l >= 0.7f) {
                    arrayList5.add(new C7420sp2(Integer.valueOf(intValue), str2, Float.valueOf(l)));
                }
            }
        }
        int size = arrayList5.size();
        if (size == 0) {
            return c7101rY1;
        }
        if (size == 1) {
            C7420sp2 c7420sp2 = (C7420sp2) arrayList5.get(0);
            return new C7351sY1((String) c7420sp2.O, ((Number) c7420sp2.N).intValue(), false);
        }
        List k0 = SK.k0(arrayList5, new C8403wl1(27));
        ArrayList arrayList6 = new ArrayList(UK.t(k0, 10));
        Iterator it6 = k0.iterator();
        while (it6.hasNext()) {
            arrayList6.add((String) ((C7420sp2) it6.next()).O);
        }
        return new C6852qY1(SK.l0(arrayList6, 4));
    }

    public final String z(MayaAccessibilityService mayaAccessibilityService) {
        CharSequence text;
        AccessibilityNodeInfo e2 = AbstractC8452wx2.e(this, ":id/recipients", mayaAccessibilityService);
        if (e2 == null || (text = e2.getText()) == null) {
            return null;
        }
        return text.toString();
    }
}
