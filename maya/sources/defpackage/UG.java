package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public class UG implements InterfaceC4486h52, InterfaceC5330kT, InterfaceC2421Xh, InterfaceC4197fx, InterfaceC5352kY1, KR {
    public static volatile List P;
    public static volatile long Q;
    public static volatile boolean R;
    public static volatile C0538Fe X;
    public final /* synthetic */ int N;
    public static final UG O = new UG(1);
    public static final UG S = new UG(2);
    public static final UG T = new UG(3);
    public static final UG U = new UG(5);
    public static final UG V = new UG(7);
    public static final UG W = new UG(8);
    public static final UG Y = new UG(9);
    public static final UG Z = new UG(10);
    public static final /* synthetic */ UG a0 = new UG(11);
    public static final UG b0 = new UG(13);
    public static final UG c0 = new UG(15);
    public static final UG d0 = new UG(17);

    public /* synthetic */ UG(int i) {
        this.N = i;
    }

    public static String A(C6823qR0 c6823qR0) {
        int i = c6823qR0.f;
        if (i <= 0) {
            return "";
        }
        C6909qm2 c6909qm2 = C6909qm2.a;
        String c = C6909qm2.c("contentDurationLine", new C1727Qp1("days", String.valueOf(i)));
        return c == null ? "" : c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.ArrayList] */
    public static List B(Context context) {
        ?? rk1;
        List historicalProcessExitReasons;
        long timestamp;
        int reason;
        String description;
        String processName;
        List list = P;
        if (list != null) {
            return list;
        }
        int i = Build.VERSION.SDK_INT;
        List list2 = H30.N;
        if (i >= 30) {
            try {
                historicalProcessExitReasons = ((ActivityManager) context.getSystemService(ActivityManager.class)).getHistoricalProcessExitReasons(context.getPackageName(), 0, 16);
                ArrayList arrayList = new ArrayList();
                for (Object obj : historicalProcessExitReasons) {
                    processName = AbstractC4209g.d(obj).getProcessName();
                    if (TX2.b(processName, context.getPackageName())) {
                        arrayList.add(obj);
                    }
                }
                rk1 = new ArrayList(UK.t(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ApplicationExitInfo d = AbstractC4209g.d(it.next());
                    timestamp = d.getTimestamp();
                    reason = d.getReason();
                    description = d.getDescription();
                    rk1.add(new C5739m60(timestamp, reason, description));
                }
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (!(rk1 instanceof RK1)) {
                list2 = rk1;
            }
            list2 = list2;
        }
        P = list2;
        return list2;
    }

    public static String D(Boolean bool) {
        if (TX2.b(bool, Boolean.TRUE)) {
            return "y";
        }
        if (TX2.b(bool, Boolean.FALSE)) {
            return "n";
        }
        if (bool == null) {
            return "?";
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d6, code lost:
    
        if (r1 == null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ER E(C6823qR0 c6823qR0, C8683xt c8683xt, C7571tR c7571tR) {
        String str;
        String str2;
        DR dr;
        EnumC7821uR enumC7821uR;
        String str3;
        C6909qm2 c6909qm2 = C6909qm2.a;
        String c = C6909qm2.c("contentSystem", new C1727Qp1("brief", NX2.e(c8683xt)));
        int i = c6823qR0.a;
        int C = AbstractC8195vw.C(i);
        EnumC7821uR enumC7821uR2 = c6823qR0.d;
        String str4 = c6823qR0.e;
        String str5 = c6823qR0.h;
        DR dr2 = c6823qR0.c;
        String str6 = c6823qR0.b;
        switch (C) {
            case 0:
                String P2 = P(c, "contentPlanFormat");
                C6909qm2 c6909qm22 = C6909qm2.a;
                return R(P2, C6909qm2.c("contentPlanUser", new C1727Qp1("topic", str6), new C1727Qp1("budget", r(c6823qR0, "contentPlanNoBudget")), new C1727Qp1("duration", A(c6823qR0))));
            case 1:
                String P3 = P(c, "contentFormat");
                C6909qm2 c6909qm23 = C6909qm2.a;
                C1727Qp1 c1727Qp1 = new C1727Qp1("kind", enumC7821uR2.N);
                C1727Qp1 c1727Qp12 = new C1727Qp1("platform", dr2.O);
                C1727Qp1 c1727Qp13 = new C1727Qp1("topic", str6);
                C1727Qp1 c1727Qp14 = new C1727Qp1("pillarLine", O(str4));
                int ordinal = dr2.ordinal();
                String c2 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? C6909qm2.c("contentCaptionDefault", new C1727Qp1[0]) : C6909qm2.c("contentCaptionWhatsapp", new C1727Qp1[0]) : C6909qm2.c("contentCaptionX", new C1727Qp1[0]) : C6909qm2.c("contentCaptionLinkedin", new C1727Qp1[0]);
                if (c2 == null) {
                    c2 = "";
                }
                return R(P3, C6909qm2.c("contentPostUser", c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, new C1727Qp1("caption", c2), new C1727Qp1("tags", a0(dr2))));
            case 2:
                String P4 = P(c, "contentFormat");
                C6909qm2 c6909qm24 = C6909qm2.a;
                return R(P4, C6909qm2.c("contentReelUser", new C1727Qp1("platform", dr2.O), new C1727Qp1("topic", str6), new C1727Qp1("pillarLine", O(str4)), new C1727Qp1("seconds", String.valueOf(BU2.l(c6823qR0.j, 15, 60))), new C1727Qp1("tags", a0(dr2))));
            case 3:
                String P5 = P(c, "contentFormat");
                C6909qm2 c6909qm25 = C6909qm2.a;
                return R(P5, C6909qm2.c("contentCarouselUser", new C1727Qp1("platform", dr2.O), new C1727Qp1("topic", str6), new C1727Qp1("pillarLine", O(str4)), new C1727Qp1("slides", String.valueOf(BU2.l(c6823qR0.k, 4, 10))), new C1727Qp1("tags", a0(dr2))));
            case 4:
                String P6 = P(c, "contentFormat");
                C6909qm2 c6909qm26 = C6909qm2.a;
                return R(P6, C6909qm2.c("contentRepurposeUser", new C1727Qp1("platform", dr2.O), new C1727Qp1("source", AbstractC1564Pa2.p0(14000, str5))));
            case 5:
                return u(c6823qR0, c8683xt, 0, Math.min(7, c6823qR0.f), H30.N);
            case 6:
                String P7 = P(c, "contentFormat");
                C6909qm2 c6909qm27 = C6909qm2.a;
                if (c7571tR == null || (enumC7821uR = c7571tR.c) == null || (str = enumC7821uR.N) == null) {
                    str = enumC7821uR2.N;
                }
                C1727Qp1 c1727Qp15 = new C1727Qp1("kind", str);
                C1727Qp1 c1727Qp16 = new C1727Qp1("platform", ((c7571tR == null || (dr = c7571tR.d) == null) ? dr2 : dr).N);
                String str7 = c7571tR != null ? c7571tR.m : null;
                if (str7 == null) {
                    str7 = "";
                }
                C1727Qp1 c1727Qp17 = new C1727Qp1("pillar", str7);
                String str8 = c7571tR != null ? c7571tR.e : null;
                if (str8 == null) {
                    str8 = "";
                }
                C1727Qp1 c1727Qp18 = new C1727Qp1("title", str8);
                str2 = c7571tR != null ? c7571tR.f : null;
                return R(P7, C6909qm2.c("contentExpandUser", c1727Qp15, c1727Qp16, c1727Qp17, c1727Qp18, new C1727Qp1("hook", str2 == null ? "" : str2)));
            case 7:
                String P8 = P(P(c, "contentFormat"), "contentBlogFormat");
                C6909qm2 c6909qm28 = C6909qm2.a;
                return R(P8, C6909qm2.c("contentBlogUser", new C1727Qp1("topic", str6)));
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(AbstractC3637di0.s(i).concat(" is run by MarketResearch, not by a content prompt").toString());
            case 12:
                C6909qm2 c6909qm29 = C6909qm2.a;
                String c3 = C6909qm2.c("contentReviewSystem", new C1727Qp1("brief", NX2.e(c8683xt)));
                String str9 = c6823qR0.o;
                if (AbstractC2396Xa2.p(str9)) {
                    str9 = "neutral";
                }
                int i2 = c6823qR0.n;
                String f = i2 > 0 ? AbstractC8195vw.f(i2, "/5") : "not given";
                if (AbstractC2396Xa2.p(str6)) {
                    str6 = "not given";
                }
                return R(c3, "TONE: " + ((Object) str9) + "\nRATING: " + f + "\nREVIEWER: " + ((Object) str6) + "\nREVIEW:\n" + AbstractC1564Pa2.p0(2000, str5));
            case TYPE_UINT32_VALUE:
                C6909qm2 c6909qm210 = C6909qm2.a;
                return R(C6909qm2.c("contentReviewThemesSystem", new C1727Qp1("brief", NX2.e(c8683xt))), "REVIEWS:\n".concat(AbstractC1564Pa2.p0(14000, str5)));
            case TYPE_ENUM_VALUE:
                String P9 = P(c, "contentAdsFormat");
                C6909qm2 c6909qm211 = C6909qm2.a;
                return R(P9, C6909qm2.c("contentAdsUser", new C1727Qp1("topic", str6), new C1727Qp1("budget", r(c6823qR0, "contentAdsNoBudget")), new C1727Qp1("duration", A(c6823qR0))));
            case 15:
                String P10 = P(c, "contentLandingFormat");
                C6909qm2 c6909qm212 = C6909qm2.a;
                C1727Qp1 c1727Qp19 = new C1727Qp1("topic", str6);
                String str10 = c8683xt != null ? c8683xt.o : null;
                if (str10 != null && !AbstractC2396Xa2.p(str10)) {
                    str2 = c8683xt != null ? c8683xt.o : null;
                    str3 = C6909qm2.c("contentLandingLead", new C1727Qp1("phone", str2 == null ? "" : str2));
                    break;
                }
                str3 = "";
                return R(P10, C6909qm2.c("contentLandingUser", c1727Qp19, new C1727Qp1("lead", str3)));
            case 16:
                Map map = AbstractC0020Ae1.a;
                C6909qm2 c6909qm213 = C6909qm2.a;
                String c4 = C6909qm2.c("n8nSystem", new C1727Qp1[0]);
                if (AbstractC2396Xa2.p(str5)) {
                    str5 = str6;
                }
                return R(c4, "WORKFLOW TO BUILD:\n" + ((Object) str5));
            case TYPE_SINT32_VALUE:
                C6909qm2 c6909qm214 = C6909qm2.a;
                return R(C6909qm2.c("contentKpiSystem", new C1727Qp1("brief", NX2.e(c8683xt))), AbstractC1564Pa2.p0(6000, str5));
            default:
                throw new RuntimeException();
        }
    }

    public static EnumC7496t80 F(String str) {
        Object obj;
        C2980b50 c2980b50 = EnumC7496t80.U;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((EnumC7496t80) obj).N, str)) {
                break;
            }
        }
        EnumC7496t80 enumC7496t80 = (EnumC7496t80) obj;
        return enumC7496t80 == null ? EnumC7496t80.R : enumC7496t80;
    }

    public static C2158Ut0 J(String str, byte[] bArr) {
        Object obj;
        String str2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } catch (Throwable unused) {
        }
        int i = options.outWidth;
        int i2 = i < 0 ? 0 : i;
        int i3 = options.outHeight;
        int i4 = i3 < 0 ? 0 : i3;
        List list = AbstractC7660tn0.a;
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        Iterator it = AbstractC7660tn0.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC2396Xa2.u(obj2.toLowerCase(Locale.ROOT), (String) obj, false)) {
                break;
            }
        }
        String str3 = (String) obj;
        String obj3 = AbstractC1564Pa2.s0((str3 != null ? obj2.substring(str3.length()) : obj2).replace('_', ' ')).toString();
        String obj4 = obj3.length() == 0 ? AbstractC1564Pa2.s0(obj2.replace('_', ' ')).toString() : obj3;
        if (i2 <= 0 || i4 <= 0) {
            str2 = "";
        } else {
            str2 = i2 + "x" + i4;
        }
        String str4 = str2;
        List list2 = AbstractC7660tn0.a;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        return new C2158Ut0(i2, i4, obj4, str4, (AbstractC2396Xa2.u(lowerCase, "quote_", false) || AbstractC2396Xa2.u(lowerCase, "story", false) || AbstractC2396Xa2.u(lowerCase, "daily_quote", false)) ? "poster" : AbstractC2396Xa2.u(lowerCase, "edit_", false) ? "edit" : "other");
    }

    public static OI0 L(int i, long j, List list) {
        if ((i & 4) != 0) {
            j = 9187343241974906880L;
        }
        return new OI0(list, null, 0L, j, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0488 A[LOOP:9: B:210:0x0482->B:212:0x0488, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String N(BB2 bb2, String str) {
        int i;
        StringBuilder sb;
        ArrayList arrayList;
        String str2;
        Iterator it;
        int length;
        StringBuilder sb2;
        StringBuilder sb3 = new StringBuilder();
        if (!AbstractC2396Xa2.p(str)) {
            sb3.append(AbstractC1564Pa2.s0(str).toString());
            sb3.append('\n');
        }
        sb3.append("PAGE: \"");
        String str3 = bb2.b;
        if (AbstractC2396Xa2.p(str3)) {
            str3 = bb2.b();
        }
        sb3.append(S(str3));
        sb3.append("\" - ");
        sb3.append(bb2.b());
        String str4 = bb2.d;
        if (str4.length() > 0 && !str4.equals("complete")) {
            sb3.append(" (abhi load ho raha hai)");
        }
        sb3.append('\n');
        ArrayList arrayList2 = new ArrayList();
        List list = bb2.f;
        for (Object obj : list) {
            if (((C3507dB2) obj).b()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (((C3507dB2) obj2).c() == 4) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list) {
            if (((C3507dB2) obj3).c() == 5) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (X((C3507dB2) next, bb2) != null) {
                arrayList5.add(next);
            }
        }
        int e = CP0.e(UK.t(arrayList3, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            C3507dB2 c3507dB2 = (C3507dB2) it3.next();
            linkedHashMap.put(Integer.valueOf(c3507dB2.a), AbstractC3108bb0.a(c3507dB2, bb2));
        }
        ArrayList arrayList6 = new ArrayList();
        if (!arrayList5.isEmpty()) {
            arrayList6.add("PROTECTED fields (" + SK.R(arrayList5, ", ", null, null, C7686tt2.o0, 30) + ") user khud bharega - inki value kabhi mat poochho, mat bolo, aur kabhi mat bharo.");
        }
        if (!arrayList2.isEmpty()) {
            Iterator it4 = arrayList2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                C3507dB2 c3507dB22 = (C3507dB2) it4.next();
                C4608ha0 c4608ha0 = C4608ha0.a;
                if (C4608ha0.c(c3507dB22)) {
                    arrayList6.add("PASSWORD: user khud bole tabhi web_fill karo, aur use kabhi dohrana mat. Nahi bola to user ko bolo field pe tap karke apne password manager (autofill) se bhar le.");
                    break;
                }
            }
        }
        Set set = AbstractC3108bb0.a;
        Set set2 = AbstractC4510hB2.a;
        if (!AbstractC4510hB2.a(bb2.a).equals("accounts.google.com")) {
            Collection values = linkedHashMap.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator it5 = values.iterator();
                while (it5.hasNext()) {
                    if (((C2857ab0) it5.next()).a == 3) {
                        break;
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    if (AbstractC3108bb0.b((C3507dB2) it6.next())) {
                    }
                }
            }
            i = bb2.h;
            if (i > 0) {
                arrayList6.add("Is page pe " + i + " frame hai jiske andar ke fields mujhe nahi dikhte (aksar payment ka card box) - wo user khud bharega.");
            }
            if (list.isEmpty()) {
                arrayList6.add("Is page pe koi field ya button nahi mila.");
            }
            StringBuilder sb4 = new StringBuilder();
            String str5 = "(bina naam)";
            if (!arrayList2.isEmpty()) {
                sb = sb3;
                arrayList = arrayList6;
                str2 = "(bina naam)";
            } else {
                sb4.append("FIELDS (web_fill id + text):\n");
                for (C3507dB2 c3507dB23 : SK.l0(arrayList2, 40)) {
                    StringBuilder sb5 = new StringBuilder("#");
                    String str6 = str5;
                    sb5.append(c3507dB23.a);
                    sb5.append(' ');
                    String str7 = c3507dB23.c;
                    if (AbstractC2396Xa2.p(str7)) {
                        str7 = c3507dB23.b;
                    }
                    sb5.append(str7);
                    sb5.append(" \"");
                    String a = c3507dB23.a();
                    if (AbstractC2396Xa2.p(a)) {
                        a = str6;
                    }
                    sb5.append(S(a));
                    sb5.append('\"');
                    if (c3507dB23.o) {
                        sb5.append(" *zaroori");
                    }
                    if (c3507dB23.q || c3507dB23.r) {
                        sb5.append(" (band)");
                    }
                    sb5.append(" = ");
                    EnumC4357ga0 X2 = X(c3507dB23, bb2);
                    ArrayList arrayList7 = arrayList6;
                    boolean z = c3507dB23.m;
                    if (X2 != null) {
                        sb5.append("PROTECTED (");
                        sb5.append(X2.N);
                        sb5.append("): user khud bharega");
                        sb5.append(z ? " [bhara hua]" : " [khaali]");
                    } else {
                        C4608ha0 c4608ha02 = C4608ha0.a;
                        if (C4608ha0.c(c3507dB23)) {
                            sb5.append("PASSWORD ");
                            sb5.append(z ? "[bhara hua]" : "[khaali]");
                        } else if (c3507dB23.c() == 2) {
                            sb5.append(TX2.b(c3507dB23.n, Boolean.TRUE) ? "[x]" : "[ ]");
                        } else {
                            sb2 = sb3;
                            if (c3507dB23.c() == 3) {
                                List list2 = c3507dB23.w;
                                String str8 = (String) SK.N(c3507dB23.x, list2);
                                if (str8 == null) {
                                    str8 = "";
                                }
                                sb5.append(c3507dB23.e() ? AbstractC1815Rl1.g("\"", S(str8), "\"") : "khaali");
                                if (!list2.isEmpty()) {
                                    sb5.append(" | options: ");
                                    sb5.append(SK.R(SK.l0(list2, 12), ", ", null, null, C7686tt2.n0, 30));
                                    if (list2.size() > 12) {
                                        sb5.append(" (+");
                                        sb5.append(list2.size() - 12);
                                        sb5.append(")");
                                    }
                                }
                            } else {
                                String str9 = c3507dB23.l;
                                if (AbstractC2396Xa2.p(str9)) {
                                    sb5.append("khaali");
                                } else {
                                    sb5.append('\"');
                                    sb5.append(S(AbstractC1564Pa2.p0(80, str9)));
                                    sb5.append('\"');
                                }
                            }
                            sb4.append(sb5.toString());
                            sb4.append('\n');
                            str5 = str6;
                            arrayList6 = arrayList7;
                            sb3 = sb2;
                        }
                    }
                    sb2 = sb3;
                    sb4.append(sb5.toString());
                    sb4.append('\n');
                    str5 = str6;
                    arrayList6 = arrayList7;
                    sb3 = sb2;
                }
                sb = sb3;
                arrayList = arrayList6;
                str2 = str5;
                if (arrayList2.size() > 40) {
                    sb4.append("(+");
                    sb4.append(arrayList2.size() - 40);
                    sb4.append(" aur fields)\n");
                }
            }
            if (!arrayList3.isEmpty()) {
                sb4.append("BUTTONS (web_click; FINAL = web_submit):\n");
                for (C3507dB2 c3507dB24 : SK.l0(arrayList3, 25)) {
                    C2857ab0 c2857ab0 = (C2857ab0) linkedHashMap.get(Integer.valueOf(c3507dB24.a));
                    StringBuilder sb6 = new StringBuilder("#");
                    sb6.append(c3507dB24.a);
                    sb6.append(" \"");
                    String a2 = c3507dB24.a();
                    if (AbstractC2396Xa2.p(a2)) {
                        a2 = str2;
                    }
                    sb6.append(S(a2));
                    sb6.append('\"');
                    if (c3507dB24.q) {
                        sb6.append(" (disabled)");
                    }
                    if (c2857ab0 != null) {
                        if (c2857ab0.a == 3) {
                            sb6.append(" = GOOGLE sign-in: yahan nahi chalega");
                        } else if (c2857ab0.a() && c2857ab0.b) {
                            sb6.append(" = FINAL: web_submit, pehle user ki haan");
                        } else if (c2857ab0.a()) {
                            sb6.append(" = FINAL (cash on delivery: bina poochhe daba sakti ho)");
                        }
                    }
                    sb4.append(sb6.toString());
                    sb4.append('\n');
                }
                if (arrayList3.size() > 25) {
                    sb4.append("(+");
                    sb4.append(arrayList3.size() - 25);
                    sb4.append(" aur buttons)\n");
                }
            }
            if (!arrayList4.isEmpty()) {
                sb4.append("LINKS (web_click): ");
                sb4.append(SK.R(SK.l0(arrayList4, 20), " | ", null, null, new C0121Bd2(bb2, 8), 30));
                if (arrayList4.size() > 20) {
                    sb4.append(" (+");
                    sb4.append(arrayList4.size() - 20);
                    sb4.append(")");
                }
                sb4.append('\n');
            }
            StringBuilder sb7 = new StringBuilder(sb);
            it = arrayList.iterator();
            while (it.hasNext()) {
                String str10 = (String) it.next();
                sb7.append("NOTE: ");
                sb7.append(str10);
                sb7.append('\n');
            }
            length = ((3800 - sb7.length()) - sb4.length()) - 14;
            if (length >= 300) {
                sb7.append((CharSequence) sb4);
                return AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(3800, sb7.toString())).toString();
            }
            sb7.append((CharSequence) sb4);
            String str11 = bb2.e;
            if (!AbstractC2396Xa2.p(str11)) {
                sb7.append("PAGE TEXT: ");
                sb7.append(AbstractC1564Pa2.p0(length, str11));
                sb7.append('\n');
            }
            return AbstractC1564Pa2.u0(sb7.toString()).toString();
        }
        arrayList6.add("GOOGLE SIGN-IN is browser ke andar nahi chalta (Google embedded browser ko mana karta hai). User se poochho 'Chrome me kholun?'; haan pe web_open(in_chrome=true). Chrome me main sirf normal screen tools se madad kar sakti hun.");
        i = bb2.h;
        if (i > 0) {
        }
        if (list.isEmpty()) {
        }
        StringBuilder sb42 = new StringBuilder();
        String str52 = "(bina naam)";
        if (!arrayList2.isEmpty()) {
        }
        if (!arrayList3.isEmpty()) {
        }
        if (!arrayList4.isEmpty()) {
        }
        StringBuilder sb72 = new StringBuilder(sb);
        it = arrayList.iterator();
        while (it.hasNext()) {
        }
        length = ((3800 - sb72.length()) - sb42.length()) - 14;
        if (length >= 300) {
        }
    }

    public static String O(String str) {
        if (AbstractC2396Xa2.p(str)) {
            return "";
        }
        C6909qm2 c6909qm2 = C6909qm2.a;
        String c = C6909qm2.c("contentPillarLine", new C1727Qp1("pillar", str));
        return c == null ? "" : c;
    }

    public static String P(String str, String str2) {
        C6909qm2 c6909qm2 = C6909qm2.a;
        String c = C6909qm2.c(str2, new C1727Qp1[0]);
        if (c == null || str == null) {
            return null;
        }
        return str.concat(c);
    }

    public static ER R(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return new ER(str, str2);
    }

    public static String S(String str) {
        return AbstractC1564Pa2.s0(str.replace('\"', '\'').replace('\n', ' ')).toString();
    }

    public static C8771yE1 T(List list, long j, float f, int i) {
        if ((i & 2) != 0) {
            j = 9205357640488583168L;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        return new C8771yE1(list, null, j2, f, 0);
    }

    public static int U(long j, Context context) {
        try {
            String string = context.getApplicationContext().getSharedPreferences("maya_restart_guard", 0).getString("creates", null);
            if (string == null) {
                string = "";
            }
            List d02 = AbstractC1564Pa2.d0(string, new char[]{','}, 0, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = d02.iterator();
            while (it.hasNext()) {
                Long l = AbstractC2292Wa2.l(AbstractC1564Pa2.s0((String) it.next()).toString());
                if (l != null) {
                    arrayList.add(l);
                }
            }
            if (arrayList.isEmpty()) {
                return 0;
            }
            Iterator it2 = arrayList.iterator();
            int i = 0;
            while (it2.hasNext()) {
                if (j - ((Number) it2.next()).longValue() < 3600000 && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
            return i;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String W(Context context, String str, byte[] bArr, C2158Ut0 c2158Ut0) {
        String str2;
        C0589Fq2 c0589Fq2;
        String t0 = AbstractC1564Pa2.t0(AbstractC1815Rl1.l("[^A-Za-z0-9]+", AbstractC1564Pa2.p0(30, str), "_"), '_');
        if (AbstractC2396Xa2.p(t0)) {
            t0 = "image";
        }
        StringBuilder n = AbstractC8195vw.n("maya_", t0, "_", System.currentTimeMillis());
        n.append(".jpg");
        String sb = n.toString();
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", sb);
            contentValues.put("mime_type", "image/jpeg");
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/Maya");
            Uri insert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (insert != null) {
                OutputStream openOutputStream = context.getContentResolver().openOutputStream(insert);
                if (openOutputStream != null) {
                    try {
                        openOutputStream.write(bArr);
                        PZ2.s(openOutputStream, null);
                        c0589Fq2 = C0589Fq2.a;
                    } finally {
                    }
                } else {
                    c0589Fq2 = null;
                }
                if (c0589Fq2 != null) {
                    str2 = insert.toString();
                }
            }
            str2 = null;
        } else {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Maya");
            file.mkdirs();
            File file2 = new File(file, sb);
            AbstractC1250Ma0.n(file2, bArr);
            str2 = file2.getAbsolutePath();
        }
        if (str2 == null) {
            return null;
        }
        try {
            ConcurrentHashMap.KeySetView keySetView = AbstractC3184bu0.a;
            if (c2158Ut0 == null) {
                c2158Ut0 = J(str, bArr);
            }
            AbstractC3184bu0.e(context, new C2609Zc(str2, c2158Ut0, System.currentTimeMillis(), 1));
        } catch (Throwable unused) {
        }
        return str2;
    }

    public static EnumC4357ga0 X(C3507dB2 c3507dB2, BB2 bb2) {
        C4608ha0 c4608ha0 = C4608ha0.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : bb2.f) {
            if (((C3507dB2) obj).b()) {
                arrayList.add(obj);
            }
        }
        if (c3507dB2.t >= 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C3507dB2) next).t == c3507dB2.t) {
                    arrayList2.add(next);
                }
            }
            arrayList = arrayList2;
        }
        return C4608ha0.b(c3507dB2, arrayList);
    }

    public static String Y(String str, String str2) {
        String obj = AbstractC1564Pa2.s0(str2).toString();
        if (obj.length() == 0) {
            obj = "Boss";
        }
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        if (obj2.length() == 0) {
            obj2 = "{name} abhi drive kar rahe hain, isliye call nahi utha paye. Free hote hi call back karenge. - Maya (auto reply)";
        }
        String obj3 = AbstractC1564Pa2.s0(AbstractC2396Xa2.s(obj2, "{name}", obj, false)).toString();
        String concat = AbstractC1564Pa2.x(obj3, "- Maya (auto reply)", true) ? obj3 : obj3.concat(" - Maya (auto reply)");
        return concat.length() <= 320 ? concat : AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(297, obj3)).toString(), "... - Maya (auto reply)");
    }

    public static boolean Z(Context context) {
        return U(System.currentTimeMillis(), context) >= 6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(Object obj, SG1 sg1, ML ml, Object obj2) {
        synchronized (obj) {
            sg1.N--;
            if (!((C5004jA0) ml).d0()) {
                if (obj2 != null) {
                    ((NL) ml).h0(obj2);
                } else if (sg1.N == 0) {
                    ((NL) ml).h0(null);
                }
            }
        }
    }

    public static String a0(DR dr) {
        int ordinal = dr.ordinal();
        return (ordinal == 1 || ordinal == 2) ? "3 to 5" : ordinal != 3 ? ordinal != 4 ? "6 to 10" : "none" : "1 to 2";
    }

    public static int b0(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_restart_guard", 0);
            if (sharedPreferences.getLong("day", -1L) == currentTimeMillis / 86400000) {
                return sharedPreferences.getInt("day_count", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String c0(AbstractC3639di2 abstractC3639di2, boolean z) {
        if (abstractC3639di2.equals(C3138bi2.e)) {
            return "";
        }
        if (abstractC3639di2.equals(C3138bi2.d)) {
            return "Termux me command chalane ki permission ka popup aaya tha, par allow nahi hua. User ko bolo ki dobara kehne pe popup phir aayega aur 'Allow' dabana hai.";
        }
        if (abstractC3639di2.equals(C3138bi2.b)) {
            return (z ? "Android ab is permission ka popup nahi dikha raha, isliye maine Maya ki app settings khol di hai. User ko bolo: " : "Android ab is permission ka popup nahi dikha raha, aur settings ka page bhi mujhse khula nahi. User ko bolo: phone ki Settings → Apps → Maya → ").concat("Permissions → Additional permissions → 'Run commands in Termux environment' → Allow, phir dobara bole.");
        }
        if (abstractC3639di2.equals(C3138bi2.c)) {
            return "Termux ki permission ka popup main abhi dikha nahi payi. User ko bolo: Maya app kholo → Settings → Advanced → Permissions → 'Termux commands' → Allow.";
        }
        if (abstractC3639di2.equals(C3138bi2.f)) {
            return "Termux is phone pe install nahi hai (ya main use dekh nahi pa rahi). Main khud la sakti hoon: termux_get_app chalao — wo owner ke Turmux-setup release se Termux.apk (~114 MB) download karke installer kholta hai, user ko sirf Install dabana hai. User ko pehle size bata do. Play Store wala version mat lena — wo chalega nahi.";
        }
        if (abstractC3639di2 instanceof C3388ci2) {
            return (((C3388ci2) abstractC3639di2).b ? "Is phone pe Termux ka Play Store wala version hai. " : "Is phone pe Termux ka aisa version hai jo bahut purana ya badla hua hai. ").concat("Is version me doosri app se command chalane ka raasta hi nahi hai, isliye permission ka popup aa hi nahi sakta — ye kisi permission ya setting se theek nahi hoga, aur 'Allow kar do' mat bolna. User ko saaf batao: is Termux ko uninstall karna padega (uske andar jo kuch hai wo chala jayega), phir F-Droid se Termux install karna hai. Maya app me Settings → Advanced → Permissions → 'Termux commands' pe iske button hain.");
        }
        throw new RuntimeException();
    }

    public static String d0(String str, AbstractC3639di2 abstractC3639di2, long j, C2887ai2 c2887ai2, C2320Wh2 c2320Wh2) {
        String j2;
        String str2 = "";
        if (c2887ai2.a) {
            String x = x(c2887ai2.b);
            if (x.length() == 0) {
                x = "?";
            }
            String x2 = x(c2887ai2.c);
            j2 = AbstractC3830eU.j(c2887ai2.a() ? "play:" : "other:", x, x2.length() == 0 ? "" : "@".concat(x2));
        } else {
            j2 = "none";
        }
        String D = D(c2887ai2.d);
        String D2 = D(c2887ai2.e);
        if (c2320Wh2 != null) {
            str2 = " rb=" + (c2320Wh2.c ? 1 : 0) + " ra=" + (c2320Wh2.d ? 1 : 0) + " again=" + c2320Wh2.e;
        }
        StringBuilder g = AbstractC8232w42.g("TERMUX permission ", str, " -> ");
        g.append(abstractC3639di2.a);
        g.append(" in ");
        g.append(j);
        AbstractC3637di0.o(g, "ms build=", j2, " defined=", D);
        return AbstractC5894mj.k(" service=", D2, str2, g);
    }

    public static void f0(Context context) {
        Object rk1;
        if (R) {
            return;
        }
        R = true;
        try {
            rk1 = Long.valueOf(context.getApplicationContext().getSharedPreferences("maya_a11y", 0).getLong("connected_at", 0L));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = 0L;
        }
        C5739m60 g = AbstractC5821mQ2.g(B(context), ((Number) rk1).longValue());
        File file = W5.a;
        EnumC3958f a = g != null ? AbstractC5821mQ2.a(g) : EnumC3958f.S;
        String valueOf = g != null ? Integer.valueOf(g.b) : "-";
        String str = g != null ? g.c : null;
        if (str == null) {
            str = "";
        }
        W5.c("A11Y stopped cause=" + a + " exit=" + valueOf + " '" + AbstractC1564Pa2.p0(60, str) + "' can_write=" + (context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0));
    }

    public static OI0 g0(List list, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = Float.POSITIVE_INFINITY;
        }
        return new OI0(list, null, HO2.a(0.0f, f), HO2.a(0.0f, f2), 0);
    }

    public static final boolean h() {
        Class cls = C4105fa.m1;
        try {
            if (C4105fa.m1 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C4105fa.m1 = cls2;
                C4105fa.n1 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C4105fa.n1;
            Object invoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = invoke instanceof Boolean ? (Boolean) invoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static OI0 h0(C1727Qp1[] c1727Qp1Arr, float f, int i) {
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        C1727Qp1[] c1727Qp1Arr2 = (C1727Qp1[]) Arrays.copyOf(c1727Qp1Arr, c1727Qp1Arr.length);
        long a = HO2.a(0.0f, 0.0f);
        long a2 = HO2.a(0.0f, f);
        ArrayList arrayList = new ArrayList(c1727Qp1Arr2.length);
        for (C1727Qp1 c1727Qp1 : c1727Qp1Arr2) {
            arrayList.add(new ZK(((ZK) c1727Qp1.O).a));
        }
        ArrayList arrayList2 = new ArrayList(c1727Qp1Arr2.length);
        for (C1727Qp1 c1727Qp12 : c1727Qp1Arr2) {
            arrayList2.add(Float.valueOf(((Number) c1727Qp12.N).floatValue()));
        }
        return new OI0(arrayList, arrayList2, a, a2, 0);
    }

    public static final EnumC1385Ni j0(long j, long j2) {
        Set set = AbstractC1489Oi.a;
        long j3 = j - 500;
        ArrayList a = C1091Km0.a.a(j3);
        EnumC1385Ni enumC1385Ni = EnumC1385Ni.Q;
        if (j <= 0 || j2 < j) {
            return enumC1385Ni;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = a.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C0987Jm0 c0987Jm0 = (C0987Jm0) next;
            if (Math.min(c0987Jm0.b, j2) - Math.max(c0987Jm0.a, j) >= 300) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((C0987Jm0) it2.next()).c == 1) {
                    return EnumC1385Ni.N;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            C0987Jm0 c0987Jm02 = (C0987Jm0) next2;
            if (c0987Jm02.a >= j3) {
                if (c0987Jm02.b <= j2 + 500) {
                    arrayList2.add(next2);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return enumC1385Ni;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                if (((C0987Jm0) it4.next()).c == 4) {
                    return enumC1385Ni;
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                if (((C0987Jm0) it5.next()).c != 3) {
                    return EnumC1385Ni.O;
                }
            }
        }
        return EnumC1385Ni.P;
    }

    public static final C1727Qp1 k(Context context) {
        C3707e c3707e = C3707e.a;
        ComponentName c = C3707e.c(context);
        return new C1727Qp1(c.flattenToString(), c.flattenToShortString());
    }

    public static final List l(JSONArray jSONArray) {
        C6540pJ c6540pJ = C6790qJ.c;
        if (jSONArray == null) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArray.optString(i));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!AbstractC2396Xa2.p((String) next)) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m(long j, CS cs) {
        C6212o c6212o;
        int i;
        long currentTimeMillis;
        long j2;
        if (cs instanceof C6212o) {
            C6212o c6212o2 = (C6212o) cs;
            int i2 = c6212o2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6212o2.T = i2 - Integer.MIN_VALUE;
                c6212o = c6212o2;
                Object obj = c6212o.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6212o.T;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis();
                    j2 = j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c6212o.R;
                    j2 = c6212o.Q;
                    LX2.c(obj);
                }
                while (System.currentTimeMillis() - currentTimeMillis < j2) {
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    if (MayaAccessibilityService.U != null) {
                        return Boolean.TRUE;
                    }
                    c6212o.Q = j2;
                    c6212o.R = currentTimeMillis;
                    c6212o.T = 1;
                    if (AbstractC4040fJ2.d(100L, c6212o) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                return Boolean.valueOf(MayaAccessibilityService.U != null);
            }
        }
        c6212o = new DS(cs);
        Object obj2 = c6212o.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6212o.T;
        if (i != 0) {
        }
        while (System.currentTimeMillis() - currentTimeMillis < j2) {
        }
        MayaAccessibilityService mayaAccessibilityService22 = MayaAccessibilityService.U;
        return Boolean.valueOf(MayaAccessibilityService.U != null);
    }

    public static C2216Vh2 p(AbstractC3639di2 abstractC3639di2) {
        if (abstractC3639di2.equals(C3138bi2.e)) {
            return new C2216Vh2("Allowed. Termux also has one switch of its own, set once inside Termux. Tap Test to see whether a command reaches it.", 7, "Test");
        }
        if (abstractC3639di2.equals(C3138bi2.d)) {
            return new C2216Vh2("Not allowed yet. Tap the button and choose Allow when Android asks.", 2, "Ask again");
        }
        if (abstractC3639di2.equals(C3138bi2.b)) {
            return new C2216Vh2("Android is not showing the question on this phone, so it has to be allowed from Maya's page in Settings: Permissions, then Additional permissions, then \"Run commands in Termux environment\", then Allow.", 3, "Open settings");
        }
        if (abstractC3639di2.equals(C3138bi2.c)) {
            return new C2216Vh2("The question could not be put on screen. Tap the button to ask now.", 2, "Ask again");
        }
        if (abstractC3639di2.equals(C3138bi2.f)) {
            return new C2216Vh2("Termux is not on this phone. Tap Download Termux: Maya gets it (about 114 MB, the version she works with) and Android's installer opens; you only tap Install. The Play Store version will not do: other apps cannot run commands in it.", 5, "Download Termux");
        }
        if (abstractC3639di2 instanceof C3388ci2) {
            return new C2216Vh2((((C3388ci2) abstractC3639di2).b ? "This phone has the Play Store version of Termux. That version " : "This version of Termux is too old, or a changed build. It ").concat("has no way for another app to run commands, so there is no permission to give and no question to show. Uninstall it (what is inside it will be deleted), then install Termux from F-Droid."), 6, "Remove this Termux");
        }
        throw new RuntimeException();
    }

    public static AbstractC3639di2 q(C2887ai2 c2887ai2) {
        if (!c2887ai2.a) {
            return C3138bi2.f;
        }
        if (c2887ai2.f) {
            return C3138bi2.e;
        }
        if (TX2.b(c2887ai2.d, Boolean.FALSE)) {
            return new C3388ci2(c2887ai2.a(), c2887ai2.b);
        }
        return null;
    }

    public static String r(C6823qR0 c6823qR0, String str) {
        String c;
        if (!AbstractC2396Xa2.p(c6823qR0.g)) {
            C6909qm2 c6909qm2 = C6909qm2.a;
            c = C6909qm2.c("contentBudgetLine", new C1727Qp1("budget", c6823qR0.g));
            if (c == null) {
                return "";
            }
        } else {
            C6909qm2 c6909qm22 = C6909qm2.a;
            c = C6909qm2.c(str, new C1727Qp1[0]);
            if (c == null) {
                return "";
            }
        }
        return c;
    }

    public static ER u(C6823qR0 c6823qR0, C8683xt c8683xt, int i, int i2, List list) {
        List list2;
        String str;
        String c;
        if (c8683xt == null || (list2 = c8683xt.c()) == null) {
            list2 = C8683xt.r;
        }
        String R2 = SK.R(list2, ", ", null, null, null, 62);
        String R3 = SK.R(c8683xt != null ? c8683xt.d() : Collections.singletonList("instagram"), ", ", null, null, null, 62);
        C6909qm2 c6909qm2 = C6909qm2.a;
        String P2 = P(C6909qm2.c("contentSystem", new C1727Qp1("brief", NX2.e(c8683xt))), "contentFormat");
        C6909qm2 c6909qm22 = C6909qm2.a;
        C1727Qp1 c1727Qp1 = new C1727Qp1("first", String.valueOf((i * 7) + 1));
        C1727Qp1 c1727Qp12 = new C1727Qp1("last", String.valueOf((r2 + i2) - 1));
        String str2 = c6823qR0.b;
        String str3 = "";
        if (!(!AbstractC2396Xa2.p(str2)) || (str = C6909qm2.c("contentCalendarFocus", new C1727Qp1("topic", str2))) == null) {
            str = "";
        }
        C1727Qp1 c1727Qp13 = new C1727Qp1("focus", str);
        C1727Qp1 c1727Qp14 = new C1727Qp1("count", String.valueOf(i2));
        C1727Qp1 c1727Qp15 = new C1727Qp1("platforms", R3);
        C1727Qp1 c1727Qp16 = new C1727Qp1("pillars", R2);
        if (!list.isEmpty() && (c = C6909qm2.c("contentCalendarAvoid", new C1727Qp1("titles", SK.R(SK.m0(30, list), "; ", null, null, BR.R, 30)))) != null) {
            str3 = c;
        }
        return R(P2, C6909qm2.c("contentCalendarUser", c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, new C1727Qp1("avoid", str3)));
    }

    public static EnumC3958f w(Context context) {
        Object rk1;
        try {
            rk1 = Long.valueOf(context.getApplicationContext().getSharedPreferences("maya_a11y", 0).getLong("connected_at", 0L));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = 0L;
        }
        C5739m60 g = AbstractC5821mQ2.g(B(context), ((Number) rk1).longValue());
        return g != null ? AbstractC5821mQ2.a(g) : EnumC3958f.S;
    }

    public static String x(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt) || charAt == '.' || charAt == '_' || charAt == '+' || charAt == '-') {
                sb.append(charAt);
            }
        }
        return AbstractC1564Pa2.p0(40, sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0097 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, SG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object C(InterfaceC7329sT interfaceC7329sT, long j, C7136rh0 c7136rh0, C7136rh0 c7136rh02, CS cs) {
        C2905an0 c2905an0;
        Object obj;
        int i;
        NL a;
        Object obj2;
        InterfaceC7329sT interfaceC7329sT2;
        SG1 sg1;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        if (cs instanceof C2905an0) {
            c2905an0 = (C2905an0) cs;
            int i2 = c2905an0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2905an0.X = i2 - Integer.MIN_VALUE;
                obj = c2905an0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2905an0.X;
                boolean z = true;
                if (i != 0) {
                    LX2.c(obj);
                    a = AbstractC6717q03.a();
                    obj2 = new Object();
                    ?? obj3 = new Object();
                    obj3.N = 1;
                    KX2.d(interfaceC7329sT, null, 0, new C3406cn0(c7136rh0, obj2, obj3, a, null), 3);
                    C3156bn0 c3156bn0 = new C3156bn0(a, null);
                    c2905an0.Q = interfaceC7329sT;
                    c2905an0.R = c7136rh02;
                    c2905an0.S = a;
                    c2905an0.T = obj2;
                    c2905an0.U = obj3;
                    c2905an0.X = 1;
                    Object e = AbstractC6067nP2.e(j, c3156bn0, c2905an0);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    interfaceC7329sT2 = interfaceC7329sT;
                    sg1 = obj3;
                    obj = e;
                    interfaceC0543Ff0 = c7136rh02;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sg1 = c2905an0.U;
                    obj2 = c2905an0.T;
                    a = c2905an0.S;
                    interfaceC0543Ff0 = c2905an0.R;
                    interfaceC7329sT2 = c2905an0.Q;
                    LX2.c(obj);
                }
                if (obj == null) {
                    return obj;
                }
                synchronized (obj2) {
                    if (a.d0()) {
                        z = false;
                    } else {
                        sg1.N++;
                    }
                }
                if (z) {
                    KX2.d(interfaceC7329sT2, null, 0, new C3406cn0(interfaceC0543Ff0, obj2, sg1, a, null), 3);
                }
                c2905an0.Q = null;
                c2905an0.R = null;
                c2905an0.S = null;
                c2905an0.T = null;
                c2905an0.U = null;
                c2905an0.X = 2;
                obj = a.x(c2905an0);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c2905an0 = new C2905an0(this, cs);
        obj = c2905an0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2905an0.X;
        boolean z2 = true;
        if (i != 0) {
        }
        if (obj == null) {
        }
    }

    public C6648pk G(Context context) {
        C6648pk c6648pk = C6648pk.c;
        if (c6648pk == null) {
            synchronized (this) {
                c6648pk = C6648pk.c;
                if (c6648pk == null) {
                    c6648pk = new C6648pk(context);
                    C6648pk.c = c6648pk;
                }
            }
        }
        return c6648pk;
    }

    public C4804iM1 H(Context context) {
        C4804iM1 c4804iM1 = C4804iM1.T;
        if (c4804iM1 == null) {
            synchronized (this) {
                c4804iM1 = C4804iM1.T;
                if (c4804iM1 == null) {
                    c4804iM1 = new C4804iM1(context.getApplicationContext());
                    C4804iM1.T = c4804iM1;
                }
            }
        }
        return c4804iM1;
    }

    public Signature[] I(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object K(CS cs, Context context, String str) {
        C5299kL0 c5299kL0;
        int i;
        Object c0746He;
        UG ug;
        Context context2;
        String str2;
        UK0 uk0;
        File file;
        C0018Ae c0018Ae;
        Context context3;
        File file2;
        UG ug2;
        C0018Ae c0018Ae2;
        C0538Fe c0538Fe;
        C0226Ce c0226Ce;
        C0018Ae c0018Ae3;
        UG ug3;
        C0122Be c0122Be;
        File file3;
        Object c0330De;
        C0226Ce c0226Ce2;
        C0538Fe c0538Fe2;
        boolean z;
        if (cs instanceof C5299kL0) {
            c5299kL0 = (C5299kL0) cs;
            int i2 = c5299kL0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5299kL0.W = i2 - Integer.MIN_VALUE;
                C5299kL0 c5299kL02 = c5299kL0;
                Object obj = c5299kL02.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5299kL02.W;
                if (i != 0) {
                    LX2.c(obj);
                    Context applicationContext = context.getApplicationContext();
                    String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', '\'', '`')).toString();
                    if (AbstractC2396Xa2.u(obj2, "file://", false)) {
                        obj2 = AbstractC1564Pa2.X("file://", obj2);
                    }
                    int length = obj2.length();
                    C0642Ge c0642Ge = C0642Ge.a;
                    if (length == 0) {
                        c0746He = c0642Ge;
                    } else {
                        if (obj2.equals("~") || AbstractC2396Xa2.u(obj2, "~/", false)) {
                            obj2 = "/data/data/com.termux/files/home".concat(AbstractC1564Pa2.X("~", obj2));
                        } else if (AbstractC2396Xa2.u(obj2, "$HOME/", false)) {
                            obj2 = "/data/data/com.termux/files/home".concat(AbstractC1564Pa2.X("$HOME", obj2));
                        } else if (AbstractC2396Xa2.u(obj2, "/sdcard/", false)) {
                            obj2 = "/storage/emulated/0".concat(AbstractC1564Pa2.X("/sdcard", obj2));
                        } else if (AbstractC2396Xa2.u(obj2, "/storage/self/primary/", false)) {
                            obj2 = "/storage/emulated/0".concat(AbstractC1564Pa2.X("/storage/self/primary", obj2));
                        } else if (AbstractC2396Xa2.u(obj2, "/mnt/sdcard/", false)) {
                            obj2 = "/storage/emulated/0".concat(AbstractC1564Pa2.X("/mnt/sdcard", obj2));
                        } else if (AbstractC2396Xa2.u(obj2, "/data/user/0/com.termux/", false)) {
                            obj2 = "/data/data/com.termux/".concat(AbstractC1564Pa2.X("/data/user/0/com.termux/", obj2));
                        } else if (!AbstractC2396Xa2.u(obj2, "/", false)) {
                            obj2 = AbstractC1564Pa2.y(obj2, '/') ? "/storage/emulated/0/".concat(obj2) : "/storage/emulated/0/Download/".concat(obj2);
                        }
                        while (AbstractC1564Pa2.x(obj2, "//", false)) {
                            obj2 = AbstractC2396Xa2.s(obj2, "//", "/", false);
                        }
                        List<String> d02 = AbstractC1564Pa2.d0(obj2, new char[]{'/'}, 0, 6);
                        if (!d02.isEmpty()) {
                            for (String str3 : d02) {
                                if (TX2.b(str3, "..") || TX2.b(str3, ".")) {
                                    c0746He = new C0954Je(obj2);
                                    break;
                                }
                            }
                        }
                        c0746He = (AbstractC2396Xa2.u(obj2, "/storage/emulated/0/", false) || AbstractC2396Xa2.u(obj2, "/data/data/com.termux/files/", false)) ? (!AbstractC2396Xa2.m(obj2.toLowerCase(Locale.ROOT), ".apk", false) || AbstractC1564Pa2.j0(obj2, '/', obj2).length() <= 4) ? new C0746He(obj2) : new C0850Ie(obj2) : new C0954Je(obj2);
                    }
                    if (c0746He.equals(c0642Ge)) {
                        return XK0.a;
                    }
                    if (c0746He instanceof C0746He) {
                        return new C2793aL0(((C0746He) c0746He).a);
                    }
                    if (c0746He instanceof C0954Je) {
                        return new C4046fL0(((C0954Je) c0746He).a);
                    }
                    if (!(c0746He instanceof C0850Ie)) {
                        throw new RuntimeException();
                    }
                    String str4 = ((C0850Ie) c0746He).a;
                    LV lv = AbstractC7349sY.b;
                    C5799mL0 c5799mL0 = new C5799mL0(null, applicationContext, str4);
                    c5299kL02.Q = this;
                    c5299kL02.R = applicationContext;
                    c5299kL02.S = str4;
                    c5299kL02.W = 1;
                    Object h = KX2.h(lv, c5799mL0, c5299kL02);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ug = this;
                    context2 = applicationContext;
                    str2 = str4;
                    obj = h;
                } else if (i == 1) {
                    String str5 = (String) c5299kL02.S;
                    context2 = c5299kL02.R;
                    ug = c5299kL02.Q;
                    LX2.c(obj);
                    str2 = str5;
                } else if (i == 2) {
                    file = (File) c5299kL02.T;
                    str2 = (String) c5299kL02.S;
                    context2 = c5299kL02.R;
                    ug = c5299kL02.Q;
                    LX2.c(obj);
                    c0018Ae = (C0018Ae) obj;
                    if (c0018Ae != null) {
                        C2793aL0 c2793aL0 = new C2793aL0(str2);
                        File file4 = W5.a;
                        W5.c("APK install: not a package (" + file.length() + " bytes)");
                        return c2793aL0;
                    }
                    LV lv2 = AbstractC7349sY.b;
                    C6049nL0 c6049nL0 = new C6049nL0(context2, c0018Ae, null);
                    c5299kL02.Q = ug;
                    c5299kL02.R = context2;
                    c5299kL02.S = file;
                    c5299kL02.T = c0018Ae;
                    c5299kL02.W = 3;
                    Object h2 = KX2.h(lv2, c6049nL0, c5299kL02);
                    if (h2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    context3 = context2;
                    file2 = file;
                    ug2 = ug;
                    c0018Ae2 = c0018Ae;
                    obj = h2;
                    C1058Ke c1058Ke = (C1058Ke) obj;
                    long currentTimeMillis = System.currentTimeMillis();
                    c0538Fe = X;
                    long j = c0018Ae2.c;
                    C0434Ee c0434Ee = C0434Ee.a;
                    C0122Be c0122Be2 = C0122Be.a;
                    C0226Ce c0226Ce3 = C0226Ce.a;
                    if (c0538Fe == null) {
                    }
                    c0330De = new C0330De(c1058Ke == null && c1058Ke.a == j);
                    c0226Ce2 = c0226Ce;
                    if (!c0330De.equals(c0226Ce2)) {
                    }
                } else {
                    if (i != 3) {
                        if (i == 4) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0018Ae2 = (C0018Ae) c5299kL02.T;
                    File file5 = (File) c5299kL02.S;
                    context3 = c5299kL02.R;
                    UG ug4 = c5299kL02.Q;
                    LX2.c(obj);
                    file2 = file5;
                    ug2 = ug4;
                    C1058Ke c1058Ke2 = (C1058Ke) obj;
                    long currentTimeMillis2 = System.currentTimeMillis();
                    c0538Fe = X;
                    long j2 = c0018Ae2.c;
                    C0434Ee c0434Ee2 = C0434Ee.a;
                    C0122Be c0122Be22 = C0122Be.a;
                    C0226Ce c0226Ce32 = C0226Ce.a;
                    if (c0538Fe == null) {
                        C0018Ae c0018Ae4 = c0538Fe.a;
                        file3 = file2;
                        if (TX2.b(c0018Ae4.b, c0018Ae2.b) && c0018Ae4.c == j2) {
                            long j3 = c0538Fe.b;
                            if (c1058Ke2 != null) {
                                ug3 = ug2;
                                c0122Be = c0122Be22;
                                if (c1058Ke2.a == j2) {
                                    c0226Ce = c0226Ce32;
                                    c0018Ae3 = c0018Ae2;
                                    if (c1058Ke2.b >= j3 - 5000) {
                                        c0226Ce2 = c0226Ce;
                                        c0330De = c0226Ce2;
                                        if (!c0330De.equals(c0226Ce2)) {
                                            X = null;
                                            File file6 = W5.a;
                                            C0018Ae c0018Ae5 = c0018Ae3;
                                            StringBuilder n = AbstractC8195vw.n("APK install: ", c0018Ae5.b, " v", c0018Ae5.c);
                                            n.append(" installed (seen by the package manager)");
                                            W5.c(n.toString());
                                            return new YK0(c0018Ae5);
                                        }
                                        C0018Ae c0018Ae6 = c0018Ae3;
                                        if (c0330De.equals(c0434Ee2)) {
                                            C0538Fe c0538Fe3 = X;
                                            return new C4297gL0(c0018Ae6, c0538Fe3 != null && c0538Fe3.d);
                                        }
                                        if (!c0330De.equals(c0122Be)) {
                                            if (!(c0330De instanceof C0330De)) {
                                                throw new RuntimeException();
                                            }
                                            boolean z2 = ((C0330De) c0330De).a;
                                            c5299kL02.Q = null;
                                            c5299kL02.R = null;
                                            c5299kL02.S = null;
                                            c5299kL02.T = null;
                                            c5299kL02.W = 4;
                                            obj = ug3.M(context3, c0018Ae6, file3, z2, c5299kL02);
                                            return obj == enumC7579tT ? enumC7579tT : obj;
                                        }
                                        C0538Fe c0538Fe4 = X;
                                        if (c0538Fe4 != null) {
                                            z = true;
                                            if (c0538Fe4.d) {
                                                c0538Fe2 = null;
                                                X = c0538Fe2;
                                                File file7 = W5.a;
                                                W5.c("APK install: " + c0018Ae6.b + " backed out of the installer");
                                                return new VK0(c0018Ae6, z);
                                            }
                                        }
                                        c0538Fe2 = null;
                                        z = false;
                                        X = c0538Fe2;
                                        File file72 = W5.a;
                                        W5.c("APK install: " + c0018Ae6.b + " backed out of the installer");
                                        return new VK0(c0018Ae6, z);
                                    }
                                } else {
                                    c0226Ce = c0226Ce32;
                                    c0018Ae3 = c0018Ae2;
                                }
                            } else {
                                c0226Ce = c0226Ce32;
                                c0018Ae3 = c0018Ae2;
                                ug3 = ug2;
                                c0122Be = c0122Be22;
                            }
                            Long l = c0538Fe.c;
                            if (l == null || l.longValue() <= j3) {
                                long j4 = currentTimeMillis2 - j3;
                                if (0 <= j4 && j4 < 180000) {
                                    c0330De = c0434Ee2;
                                }
                            } else {
                                c0330De = c0122Be;
                            }
                            c0226Ce2 = c0226Ce;
                            if (!c0330De.equals(c0226Ce2)) {
                            }
                        } else {
                            c0226Ce = c0226Ce32;
                            c0018Ae3 = c0018Ae2;
                            ug3 = ug2;
                            c0122Be = c0122Be22;
                        }
                    } else {
                        c0226Ce = c0226Ce32;
                        c0018Ae3 = c0018Ae2;
                        ug3 = ug2;
                        c0122Be = c0122Be22;
                        file3 = file2;
                    }
                    c0330De = new C0330De(c1058Ke2 == null && c1058Ke2.a == j2);
                    c0226Ce2 = c0226Ce;
                    if (!c0330De.equals(c0226Ce2)) {
                    }
                }
                uk0 = (UK0) obj;
                if (uk0 instanceof SK0) {
                    if (uk0 instanceof RK0) {
                        return new C3044bL0(str2);
                    }
                    if (uk0 instanceof TK0) {
                        return new C4548hL0(str2, ((TK0) uk0).a);
                    }
                    throw new RuntimeException();
                }
                file = ((SK0) uk0).a;
                LV lv3 = AbstractC7349sY.b;
                C5549lL0 c5549lL0 = new C5549lL0(context2, str2, file, null);
                c5299kL02.Q = ug;
                c5299kL02.R = context2;
                c5299kL02.S = str2;
                c5299kL02.T = file;
                c5299kL02.W = 2;
                obj = KX2.h(lv3, c5549lL0, c5299kL02);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c0018Ae = (C0018Ae) obj;
                if (c0018Ae != null) {
                }
            }
        }
        c5299kL0 = new C5299kL0(this, cs);
        C5299kL0 c5299kL022 = c5299kL0;
        Object obj3 = c5299kL022.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5299kL022.W;
        if (i != 0) {
        }
        uk0 = (UK0) obj3;
        if (uk0 instanceof SK0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object M(Context context, C0018Ae c0018Ae, File file, boolean z, CS cs) {
        C6299oL0 c6299oL0;
        int i;
        boolean z2;
        Object rk1;
        UG ug;
        C0018Ae c0018Ae2;
        UG ug2;
        boolean booleanValue;
        C0018Ae c0018Ae3;
        boolean z3;
        C0018Ae c0018Ae4;
        boolean z4 = z;
        if (cs instanceof C6299oL0) {
            c6299oL0 = (C6299oL0) cs;
            int i2 = c6299oL0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6299oL0.W = i2 - Integer.MIN_VALUE;
                Object obj = c6299oL0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6299oL0.W;
                z2 = false;
                if (i != 0) {
                    LX2.c(obj);
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    boolean z5 = MainActivity.l0;
                    if (!context.getPackageManager().canRequestPackageInstalls() && z5) {
                        RV rv = AbstractC7349sY.a;
                        C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                        C6549pL0 c6549pL0 = new C6549pL0(context, null);
                        c6299oL0.Q = this;
                        c6299oL0.W = 1;
                        if (KX2.h(c2646Zl0, c6549pL0, c6299oL0) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ug2 = this;
                        c6299oL0.Q = null;
                        c6299oL0.W = 2;
                        obj = ug2.z(c6299oL0);
                        if (obj == enumC7579tT) {
                        }
                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                        File file2 = W5.a;
                        W5.c("APK install: permission screen opened=" + booleanValue2);
                        return new ZK0(booleanValue2);
                    }
                    try {
                        rk1 = FileProvider.d(context, context.getPackageName() + ".fileprovider", file);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Throwable a = SK1.a(rk1);
                    if (a != null) {
                        File file3 = W5.a;
                        W5.c("APK install: no content uri (" + a.getClass().getSimpleName() + ")");
                        return new C4548hL0(c0018Ae.a, 5);
                    }
                    Uri uri = (Uri) rk1;
                    if (!z5) {
                        if (!AbstractC9137zh1.a(new C0136Bh1(context).a)) {
                            File file4 = W5.a;
                            W5.c("APK install: " + c0018Ae.b + " not offered (app behind, notifications off)");
                            return new WK0(c0018Ae);
                        }
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        try {
                            NotificationChannel notificationChannel = new NotificationChannel("maya_apk_install", AbstractC8320wQ2.h(context, R.string.toolsui_term_channel, new Object[0]), 4);
                            notificationChannel.setSound(null, null);
                            notificationManager.createNotificationChannel(notificationChannel);
                        } catch (Throwable unused) {
                        }
                        PendingIntent activity = PendingIntent.getActivity(context, 7363, AbstractC8082vT2.p(context, uri).addFlags(268435456), 201326592);
                        C6888qh1 c6888qh1 = new C6888qh1(context, "maya_apk_install");
                        c6888qh1.v.icon = R.drawable.ic_stat_maya;
                        c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.toolsui_term_get_install, new Object[0]));
                        c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.toolsui_apk_ready, c0018Ae.d));
                        c6888qh1.d(16);
                        c6888qh1.g = activity;
                        try {
                            notificationManager.notify(7363, c6888qh1.b());
                        } catch (Throwable unused2) {
                        }
                        X = new C0538Fe(c0018Ae, System.currentTimeMillis(), true, 4);
                        File file5 = W5.a;
                        W5.c("APK install: " + c0018Ae.b + " offered as a notification (app not in front)");
                        return context.getPackageManager().canRequestPackageInstalls() ? new C3545dL0(c0018Ae, z4) : new ZK0(false);
                    }
                    RV rv2 = AbstractC7349sY.a;
                    C2646Zl0 c2646Zl02 = AbstractC5315kP0.a;
                    C6799qL0 c6799qL0 = new C6799qL0(context, uri, null);
                    c6299oL0.Q = this;
                    c6299oL0.R = c0018Ae;
                    c6299oL0.S = z4;
                    c6299oL0.W = 3;
                    obj = KX2.h(c2646Zl02, c6799qL0, c6299oL0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ug = this;
                    c0018Ae2 = c0018Ae;
                    booleanValue = ((Boolean) obj).booleanValue();
                    if (booleanValue) {
                    }
                    c0018Ae4 = c0018Ae2;
                } else {
                    if (i == 1) {
                        ug2 = c6299oL0.Q;
                        LX2.c(obj);
                        c6299oL0.Q = null;
                        c6299oL0.W = 2;
                        obj = ug2.z(c6299oL0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        boolean booleanValue22 = ((Boolean) obj).booleanValue();
                        File file22 = W5.a;
                        W5.c("APK install: permission screen opened=" + booleanValue22);
                        return new ZK0(booleanValue22);
                    }
                    if (i == 2) {
                        LX2.c(obj);
                        boolean booleanValue222 = ((Boolean) obj).booleanValue();
                        File file222 = W5.a;
                        W5.c("APK install: permission screen opened=" + booleanValue222);
                        return new ZK0(booleanValue222);
                    }
                    if (i == 3) {
                        boolean z6 = c6299oL0.S;
                        c0018Ae2 = c6299oL0.R;
                        ug = c6299oL0.Q;
                        LX2.c(obj);
                        z4 = z6;
                        booleanValue = ((Boolean) obj).booleanValue();
                        if (booleanValue) {
                            c6299oL0.Q = ug;
                            c6299oL0.R = c0018Ae2;
                            c6299oL0.S = z4;
                            c6299oL0.T = booleanValue;
                            c6299oL0.W = 4;
                            obj = ug.z(c6299oL0);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c0018Ae3 = c0018Ae2;
                            z3 = z4;
                            if (((Boolean) obj).booleanValue()) {
                            }
                        }
                        c0018Ae4 = c0018Ae2;
                    } else {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        booleanValue = c6299oL0.T;
                        z3 = c6299oL0.S;
                        c0018Ae3 = c6299oL0.R;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                            c0018Ae2 = c0018Ae3;
                            z4 = z3;
                            c0018Ae4 = c0018Ae2;
                        } else {
                            c0018Ae4 = c0018Ae3;
                            z4 = z3;
                            z2 = true;
                        }
                    }
                }
                File file6 = W5.a;
                StringBuilder n = AbstractC8195vw.n("APK install: ", c0018Ae4.b, " v", c0018Ae4.c);
                n.append(" installer launched=");
                n.append(booleanValue);
                n.append(" seen=");
                n.append(z2);
                W5.c(n.toString());
                if (z2) {
                    return new C3294cL0(c0018Ae4);
                }
                X = new C0538Fe(c0018Ae4, System.currentTimeMillis(), false, 12);
                return new C3795eL0(c0018Ae4, z4);
            }
        }
        c6299oL0 = new C6299oL0(this, cs);
        Object obj2 = c6299oL0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6299oL0.W;
        z2 = false;
        if (i != 0) {
        }
        File file62 = W5.a;
        StringBuilder n2 = AbstractC8195vw.n("APK install: ", c0018Ae4.b, " v", c0018Ae4.c);
        n2.append(" installer launched=");
        n2.append(booleanValue);
        n2.append(" seen=");
        n2.append(z2);
        W5.c(n2.toString());
        if (z2) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:3|(10:5|6|7|(1:(1:(4:11|12|(1:14)|(1:20)(2:17|18))(2:22|23))(2:24|25))(2:39|(1:41)(2:42|(2:44|(1:46))(6:47|27|28|(1:30)|31|(1:33)(2:34|(1:36)(4:37|12|(0)|(1:20)(1:21))))))|26|27|28|(0)|31|(0)(0)))|50|6|7|(0)(0)|26|27|28|(0)|31|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003d, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x007c, code lost:
    
        r9 = new defpackage.RK1(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Q(CS cs, Context context, boolean z) {
        C8183vt c8183vt;
        int i;
        Object rk1;
        boolean booleanValue;
        boolean z2;
        boolean s;
        if (cs instanceof C8183vt) {
            c8183vt = (C8183vt) cs;
            int i2 = c8183vt.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8183vt.U = i2 - Integer.MIN_VALUE;
                Object obj = c8183vt.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8183vt.U;
                if (i != 0) {
                    LX2.c(obj);
                    context = context.getApplicationContext();
                    if (!context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("use_for_personal_social", false)) {
                        return null;
                    }
                    C4536hI0 r = C4536hI0.w.r(context);
                    if (!z) {
                        s = r.s();
                        rk1 = Boolean.valueOf(s);
                        Object obj2 = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                            rk1 = obj2;
                        }
                        booleanValue = ((Boolean) rk1).booleanValue();
                        if (!booleanValue) {
                            return null;
                        }
                        LV lv = AbstractC7349sY.b;
                        C8433wt c8433wt = new C8433wt(context, null);
                        c8183vt.Q = null;
                        c8183vt.R = booleanValue;
                        c8183vt.U = 2;
                        Object h = KX2.h(lv, c8433wt, c8183vt);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        z2 = booleanValue;
                        obj = h;
                        C8683xt c8683xt = (C8683xt) obj;
                        if (c8683xt != null) {
                        }
                        return !z2 ? null : null;
                    }
                    c8183vt.Q = context;
                    c8183vt.U = 1;
                    obj = r.t(c8183vt);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z2 = c8183vt.R;
                        LX2.c(obj);
                        C8683xt c8683xt2 = (C8683xt) obj;
                        boolean z3 = c8683xt2 != null;
                        if (!z2 && z3) {
                            return c8683xt2;
                        }
                    }
                    context = c8183vt.Q;
                    LX2.c(obj);
                }
                s = ((Boolean) obj).booleanValue();
                rk1 = Boolean.valueOf(s);
                Object obj22 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                }
                booleanValue = ((Boolean) rk1).booleanValue();
                if (!booleanValue) {
                }
            }
        }
        c8183vt = new C8183vt(this, cs);
        Object obj3 = c8183vt.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8183vt.U;
        if (i != 0) {
        }
        s = ((Boolean) obj3).booleanValue();
        rk1 = Boolean.valueOf(s);
        Object obj222 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        booleanValue = ((Boolean) rk1).booleanValue();
        if (!booleanValue) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r4v3, types: [Nj1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object V(E40 e40, J40 j40, Object obj, String str, String str2, long j, long j2, CS cs) {
        C2119Uj1 c2119Uj1;
        int i;
        J40 j402;
        Object j3;
        D40 d40;
        if (cs instanceof C2119Uj1) {
            c2119Uj1 = (C2119Uj1) cs;
            int i2 = c2119Uj1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2119Uj1.T = i2 - Integer.MIN_VALUE;
                C2119Uj1 c2119Uj12 = c2119Uj1;
                Object obj2 = c2119Uj12.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2119Uj12.T;
                if (i != 0) {
                    LX2.c(obj2);
                    Map map = C1395Nk1.a;
                    InterfaceC1188Lk1 e = C1395Nk1.e(str, str2, j40.c());
                    if (!(e instanceof C0876Ik1)) {
                        if (e.equals(C1084Kk1.a)) {
                            return new C1911Sj1(0);
                        }
                        if (e instanceof C0980Jk1) {
                            return new C1911Sj1(((C0980Jk1) e).a.size());
                        }
                        throw new RuntimeException();
                    }
                    MR0 mr0 = new MR0(8, (ArrayList) ((C0876Ik1) e).a);
                    j402 = j40;
                    c2119Uj12.Q = j402;
                    c2119Uj12.T = 1;
                    j3 = ((GA1) e40).j(j40, obj, j, j2, mr0, c2119Uj12);
                    if (j3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    J40 j403 = c2119Uj12.Q;
                    LX2.c(obj2);
                    j3 = obj2;
                    j402 = j403;
                }
                d40 = (D40) j3;
                if (!TX2.b(d40, A40.a)) {
                    return C1495Oj1.a;
                }
                if (d40 instanceof C40) {
                    return new C1599Pj1(((C40) d40).a);
                }
                if (!(d40 instanceof B40)) {
                    throw new RuntimeException();
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) ((B40) d40).a;
                D72 d72 = (D72) c1727Qp1.N;
                byte[] bArr = (byte[]) c1727Qp1.O;
                if (d72 instanceof A72) {
                    return new C1703Qj1(((A72) d72).a);
                }
                if (d72 instanceof C8994z72) {
                    return new C1703Qj1("cut");
                }
                if (bArr.length == 0) {
                    return new C1911Sj1(0);
                }
                int i3 = j402.getEngine().d;
                ?? obj3 = new Object();
                obj3.a = bArr;
                obj3.b = i3;
                return new C1807Rj1(obj3);
            }
        }
        c2119Uj1 = new C2119Uj1(this, cs);
        C2119Uj1 c2119Uj122 = c2119Uj1;
        Object obj22 = c2119Uj122.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2119Uj122.T;
        if (i != 0) {
        }
        d40 = (D40) j3;
        if (!TX2.b(d40, A40.a)) {
        }
    }

    @Override // defpackage.InterfaceC4197fx
    public C8380wf2 d() {
        return C8380wf2.b;
    }

    @Override // defpackage.InterfaceC4197fx
    public long e() {
        return -1L;
    }

    @Override // defpackage.InterfaceC4486h52
    public boolean f(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.KR
    public long g(long j, long j2) {
        float d = C5716m02.d(j2) / C5716m02.d(j);
        return AbstractC5102jY2.a(d, d);
    }

    @Override // defpackage.InterfaceC2421Xh
    public void i(PW pw, int i, int[] iArr, HD0 hd0, int[] iArr2) {
        AbstractC3385ci.b(iArr, iArr2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x009d -> B:10:0x00a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Enum i0(long j, long j2, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C1593Pi c1593Pi;
        int i;
        R72 r72;
        long j3;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        Future future;
        C1593Pi c1593Pi2;
        long j4;
        if (cs instanceof C1593Pi) {
            c1593Pi = (C1593Pi) cs;
            int i2 = c1593Pi.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1593Pi.W = i2 - Integer.MIN_VALUE;
                Object obj = c1593Pi.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1593Pi.W;
                EnumC1385Ni enumC1385Ni = EnumC1385Ni.N;
                EnumC1385Ni enumC1385Ni2 = EnumC1385Ni.Q;
                if (i != 0) {
                    LX2.c(obj);
                    if (!C2172Uw2.z() || !C2172Uw2.t()) {
                        return EnumC1385Ni.R;
                    }
                    if (j <= 0 || (r72 = R72.s) == null) {
                        return enumC1385Ni2;
                    }
                    if (j0(j, j2) == enumC1385Ni) {
                        return enumC1385Ni;
                    }
                    Future b = r72.b();
                    if (b == null) {
                        return j0(j, j2);
                    }
                    j3 = j2;
                    interfaceC0439Ef02 = interfaceC0439Ef0;
                    future = b;
                    c1593Pi2 = c1593Pi;
                    j4 = j;
                    if (!future.isDone()) {
                    }
                    EnumC1385Ni j0 = j0(j4, j3);
                    if (future.isDone()) {
                    }
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = c1593Pi.R;
                long j5 = c1593Pi.Q;
                Future future2 = c1593Pi.T;
                InterfaceC0439Ef0 interfaceC0439Ef03 = c1593Pi.S;
                LX2.c(obj);
                c1593Pi2 = c1593Pi;
                future = future2;
                j4 = j5;
                interfaceC0439Ef02 = interfaceC0439Ef03;
                if (j0(j4, j3) == enumC1385Ni) {
                    return enumC1385Ni;
                }
                if (!future.isDone() || !((Boolean) interfaceC0439Ef02.a()).booleanValue()) {
                    EnumC1385Ni j02 = j0(j4, j3);
                    return (!future.isDone() || j02 == enumC1385Ni) ? j02 : enumC1385Ni2;
                }
                c1593Pi2.S = interfaceC0439Ef02;
                c1593Pi2.T = future;
                c1593Pi2.Q = j4;
                c1593Pi2.R = j3;
                c1593Pi2.W = 1;
                if (AbstractC4040fJ2.d(40L, c1593Pi2) == enumC7579tT) {
                    return enumC7579tT;
                }
                if (j0(j4, j3) == enumC1385Ni) {
                }
                if (!future.isDone()) {
                }
                EnumC1385Ni j022 = j0(j4, j3);
                if (future.isDone()) {
                }
            }
        }
        c1593Pi = new C1593Pi(this, cs);
        Object obj2 = c1593Pi.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1593Pi.W;
        EnumC1385Ni enumC1385Ni3 = EnumC1385Ni.N;
        EnumC1385Ni enumC1385Ni22 = EnumC1385Ni.Q;
        if (i != 0) {
        }
    }

    @Override // defpackage.InterfaceC5352kY1
    public AbstractC3661do1 j(long j, HD0 hd0, PW pw) {
        float T2 = pw.T(SG.a);
        return new C3161bo1(new WF1(0.0f, -T2, C5716m02.d(j), C5716m02.b(j) + T2));
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3445cx n() {
        return EnumC3445cx.N;
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3946ex o() {
        return EnumC3946ex.N;
    }

    @Override // defpackage.InterfaceC4197fx
    public int s() {
        return 1;
    }

    public String toString() {
        switch (this.N) {
            case 9:
                return "NeverEqualPolicy";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "AbsoluteArrangement#Left";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3695dx v() {
        return EnumC3695dx.N;
    }

    public void y(X30 x30) {
        x30.a(VR2.class, UM2.a);
        x30.a(C8586xU2.class, C7066rP2.a);
        x30.a(YR2.class, WM2.a);
        x30.a(AbstractC5579lS2.class, C2803aN2.a);
        x30.a(AbstractC4327gS2.class, YM2.a);
        x30.a(AbstractC5078jS2.class, C3304cN2.a);
        x30.a(RQ2.class, C3801eM2.a);
        x30.a(PQ2.class, C3300cM2.a);
        x30.a(AbstractC8824yR2.class, HM2.a);
        x30.a(AbstractC4586hU2.class, ZO2.a);
        x30.a(NQ2.class, C2799aM2.a);
        x30.a(KQ2.class, YL2.a);
        x30.a(HS2.class, C8058vN2.a);
        x30.a(AbstractC5591lV2.class, C8554xM2.a);
        x30.a(AbstractC7074rR2.class, CM2.a);
        x30.a(AbstractC5325kR2.class, C8304wM2.a);
        x30.a(JS2.class, C8558xN2.a);
        x30.a(AbstractC3082bU2.class, TO2.a);
        x30.a(AbstractC3583dU2.class, VO2.a);
        x30.a(ZT2.class, RO2.a);
        x30.a(AbstractC8078vS2.class, C5058jN2.a);
        x30.a(AbstractC5090jV2.class, C8300wL2.a);
        x30.a(AbstractC8828yS2.class, C5309kN2.a);
        x30.a(AbstractC3579dT2.class, LN2.a);
        x30.a(AbstractC5333kT2.class, UN2.a);
        x30.a(AbstractC4833iT2.class, RN2.a);
        x30.a(AbstractC4331gT2.class, ON2.a);
        x30.a(FT2.class, C6313oO2.a);
        x30.a(HT2.class, C6813qO2.a);
        x30.a(LT2.class, C8812yO2.a);
        x30.a(JT2.class, C8062vO2.a);
        x30.a(AbstractC7578tS2.class, C4809iN2.a);
        x30.a(NT2.class, AO2.a);
        x30.a(PT2.class, DO2.a);
        x30.a(RT2.class, GO2.a);
        x30.a(TT2.class, IO2.a);
        x30.a(XT2.class, LO2.a);
        x30.a(VT2.class, OO2.a);
        x30.a(DT2.class, C3559dO2.a);
        x30.a(LR2.class, QM2.a);
        x30.a(AbstractC9082zT2.class, C5062jO2.a);
        x30.a(AbstractC8582xT2.class, C4311gO2.a);
        x30.a(BT2.class, C5813mO2.a);
        x30.a(AbstractC4084fU2.class, XO2.a);
        x30.a(JU2.class, MP2.a);
        x30.a(AbstractC5321kQ2.class, FL2.a);
        x30.a(AbstractC4068fQ2.class, DL2.a);
        x30.a(AbstractC3567dQ2.class, CL2.a);
        x30.a(AbstractC4570hQ2.class, EL2.a);
        x30.a(AbstractC6571pQ2.class, IL2.a);
        x30.a(AbstractC5821mQ2.class, GL2.a);
        x30.a(AbstractC7070rQ2.class, KL2.a);
        x30.a(AbstractC7820uQ2.class, LL2.a);
        x30.a(AbstractC8320wQ2.class, ML2.a);
        x30.a(AbstractC9070zQ2.class, OL2.a);
        x30.a(BQ2.class, QL2.a);
        x30.a(AbstractC4797iK2.class, C6801qL2.a);
        x30.a(AbstractC5797mK2.class, C7800uL2.a);
        x30.a(AbstractC5297kK2.class, C7300sL2.a);
        x30.a(HR2.class, NM2.a);
        x30.a(H2.class, C4554hM2.a);
        x30.a(AbstractC4040fJ2.class, C6797qK2.a);
        x30.a(AbstractC3539dJ2.class, C7296sK2.a);
        x30.a(AbstractC4574hR2.class, C6555pM2.a);
        x30.a(AbstractC5042jJ2.class, C7796uK2.a);
        x30.a(AbstractC4793iJ2.class, C8296wK2.a);
        x30.a(AbstractC8292wJ2.class, JK2.a);
        x30.a(AbstractC7792uJ2.class, LK2.a);
        x30.a(AbstractC6293oJ2.class, C8546xK2.a);
        x30.a(AbstractC5543lJ2.class, C8796yK2.a);
        x30.a(NJ2.class, TK2.a);
        x30.a(MJ2.class, VK2.a);
        x30.a(UJ2.class, ZK2.a);
        x30.a(SJ2.class, C2795aL2.a);
        x30.a(AbstractC4044fK2.class, C5801mL2.a);
        x30.a(AbstractC3292cK2.class, C6301oL2.a);
        x30.a(WJ2.class, C3547dL2.a);
        x30.a(VJ2.class, C4048fL2.a);
        x30.a(AbstractC3042bK2.class, C4550hL2.a);
        x30.a(YJ2.class, C5050jL2.a);
        x30.a(ZU2.class, C4064fP2.a);
        x30.a(LU2.class, C4805iM2.a);
        x30.a(TU2.class, C4558hN2.a);
        x30.a(RU2.class, C4307gN2.a);
        x30.a(NU2.class, C9054zM2.a);
        x30.a(XU2.class, C3563dP2.a);
        x30.a(VU2.class, C3062bP2.a);
        x30.a(AbstractC3086bV2.class, C4566hP2.a);
        x30.a(PU2.class, JM2.a);
        x30.a(AbstractC4590hV2.class, QP2.a);
        x30.a(AbstractC4088fV2.class, TP2.a);
        x30.a(AbstractC3587dV2.class, OP2.a);
        x30.a(AbstractC5086jU2.class, C5317kP2.a);
        x30.a(FR2.class, LM2.a);
        x30.a(OR2.class, SM2.a);
        x30.a(AbstractC3066bQ2.class, C8800yL2.a);
        x30.a(AbstractC7574tR2.class, EM2.a);
        x30.a(JR2.class, OM2.a);
        x30.a(C0493Es2.class, C7054rM2.a);
        x30.a(AbstractC2819aR2.class, C5305kM2.a);
        x30.a(AbstractC3571dR2.class, C5805mM2.a);
        x30.a(YQ2.class, C5054jM2.a);
        x30.a(AbstractC4072fR2.class, C6055nM2.a);
        x30.a(AbstractC6829qS2.class, C4056fN2.a);
        x30.a(AbstractC6329oS2.class, C3805eN2.a);
        x30.a(AbstractC2787aJ2.class, C6297oK2.a);
        x30.a(DU2.class, AP2.a);
        x30.a(HU2.class, GP2.a);
        x30.a(FU2.class, DP2.a);
        x30.a(YP2.class, C8050vL2.a);
        x30.a(IQ2.class, WL2.a);
        x30.a(GQ2.class, UL2.a);
        x30.a(DQ2.class, SL2.a);
        x30.a(AS2.class, C6809qN2.a);
        x30.a(FS2.class, C7558tN2.a);
        x30.a(DS2.class, C7308sN2.a);
        x30.a(AbstractC7542tJ2.class, GK2.a);
        x30.a(AbstractC6793qJ2.class, HK2.a);
        x30.a(MS2.class, C9058zN2.a);
        x30.a(TS2.class, FN2.a);
        x30.a(OS2.class, BN2.a);
        x30.a(RS2.class, DN2.a);
        x30.a(HJ2.class, MK2.a);
        x30.a(GJ2.class, NK2.a);
        x30.a(AbstractC6087nU2.class, C6567pP2.a);
        x30.a(AbstractC5587lU2.class, C5817mP2.a);
        x30.a(AbstractC9086zU2.class, C7816uP2.a);
        x30.a(BU2.class, C8566xP2.a);
        x30.a(AbstractC5833mT2.class, XN2.a);
        x30.a(AbstractC8082vT2.class, C3058bO2.a);
        x30.a(C6035nH2.class, YN2.a);
        x30.a(AbstractC7582tT2.class, ZN2.a);
        x30.a(QJ2.class, XK2.a);
        x30.a(OJ2.class, YK2.a);
        x30.a(AbstractC8324wR2.class, GM2.a);
        x30.a(AbstractC5825mR2.class, AM2.a);
        x30.a(VS2.class, GN2.a);
        x30.a(AbstractC2827aT2.class, JN2.a);
        x30.a(YS2.class, IN2.a);
        x30.a(KJ2.class, OK2.a);
        x30.a(IJ2.class, QK2.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object z(CS cs) {
        C5048jL0 c5048jL0;
        int i;
        long currentTimeMillis;
        if (cs instanceof C5048jL0) {
            c5048jL0 = (C5048jL0) cs;
            int i2 = c5048jL0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5048jL0.T = i2 - Integer.MIN_VALUE;
                Object obj = c5048jL0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5048jL0.T;
                if (i != 0) {
                    LX2.c(obj);
                    currentTimeMillis = System.currentTimeMillis() + 2500;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c5048jL0.Q;
                    LX2.c(obj);
                }
                while (System.currentTimeMillis() < currentTimeMillis) {
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    if (!MainActivity.l0) {
                        return Boolean.TRUE;
                    }
                    c5048jL0.Q = currentTimeMillis;
                    c5048jL0.T = 1;
                    if (AbstractC4040fJ2.d(100L, c5048jL0) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                C1310Mp0 c1310Mp02 = MainActivity.k0;
                return Boolean.valueOf(!MainActivity.l0);
            }
        }
        c5048jL0 = new C5048jL0(this, cs);
        Object obj2 = c5048jL0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5048jL0.T;
        if (i != 0) {
        }
        while (System.currentTimeMillis() < currentTimeMillis) {
        }
        C1310Mp0 c1310Mp022 = MainActivity.k0;
        return Boolean.valueOf(!MainActivity.l0);
    }

    public UG(C4526hF2 c4526hF2) {
        this.N = 29;
        new CopyOnWriteArrayList();
    }
}
