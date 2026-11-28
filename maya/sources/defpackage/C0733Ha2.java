package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: Ha2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0733Ha2 implements InterfaceC6659pm2 {
    public static final C9110za2 d = new C9110za2();
    public final Context a;
    public final C1742Qt0 b;
    public final List c = Collections.singletonList("post_story");

    public C0733Ha2(Context context, C1742Qt0 c1742Qt0) {
        this.a = context;
        this.b = c1742Qt0;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return Collections.singletonList(C0573Fm2.a("post_story"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0750 A[Catch: all -> 0x0754, TRY_LEAVE, TryCatch #0 {all -> 0x0754, blocks: (B:16:0x0748, B:18:0x0750), top: B:15:0x0748 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0691 -> B:36:0x069c). Please report as a decompilation issue!!! */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C0213Ca2 c0213Ca2;
        int i;
        String str2;
        Set set;
        Set set2;
        int i2;
        Iterator it;
        String str3;
        String str4;
        boolean o;
        int i3;
        C0733Ha2 c0733Ha2;
        String str5;
        String str6;
        int i4;
        int i5;
        int i6;
        C0109Ba2 c0109Ba2;
        Uri uri;
        ArrayList arrayList;
        Iterator it2;
        C0733Ha2 c0733Ha22;
        C0109Ba2 c0109Ba22;
        Uri uri2;
        String str7;
        int i7;
        boolean z;
        int i8;
        String str8;
        List list;
        int i9;
        Uri uri3;
        String str9;
        C0109Ba2 c0109Ba23;
        ?? r3;
        C1727Qp1 c1727Qp1;
        String str10;
        MayaAccessibilityService mayaAccessibilityService;
        int i10 = 3;
        if (cs instanceof C0213Ca2) {
            c0213Ca2 = (C0213Ca2) cs;
            int i11 = c0213Ca2.Z;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0213Ca2.Z = i11 - Integer.MIN_VALUE;
                C0213Ca2 c0213Ca22 = c0213Ca2;
                Object obj = c0213Ca22.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0213Ca22.Z;
                if (i != 0) {
                    LX2.c(obj);
                    if (!TX2.b(str, "post_story")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                    }
                    String c = C8266wD0.c(3, 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    String k = AbstractC8195vw.k("text", jSONObject);
                    C9110za2 c9110za2 = d;
                    Set set3 = AbstractC0005Aa2.a;
                    Set a = AbstractC0005Aa2.a(jSONObject.optString("apps") + " " + (c == null ? "" : c));
                    synchronized (c9110za2) {
                        if (!a.isEmpty()) {
                            c9110za2.d = a;
                            c9110za2.e = currentTimeMillis;
                            set = a;
                            str2 = k;
                        } else {
                            str2 = k;
                            set = currentTimeMillis - c9110za2.e <= c9110za2.a ? c9110za2.d : M30.N;
                        }
                    }
                    String optString = jSONObject.optString("about");
                    String obj2 = optString != null ? AbstractC1564Pa2.s0(optString.toLowerCase(Locale.ROOT)).toString() : null;
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    String lowerCase = c != null ? c.toLowerCase(Locale.ROOT) : null;
                    List list2 = AbstractC0005Aa2.f;
                    List list3 = AbstractC0005Aa2.g;
                    if (lowerCase != null) {
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                if (AbstractC1564Pa2.x(lowerCase, (String) it3.next(), false)) {
                                    break;
                                }
                            }
                        }
                        List list4 = AbstractC0005Aa2.d;
                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                            Iterator it4 = list4.iterator();
                            while (it4.hasNext()) {
                                if (AbstractC1564Pa2.x(lowerCase, (String) it4.next(), false)) {
                                    i10 = 2;
                                }
                            }
                        }
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it5 = list2.iterator();
                            while (it5.hasNext()) {
                                if (AbstractC1564Pa2.x(lowerCase, (String) it5.next(), false)) {
                                    break;
                                }
                            }
                        }
                        List list5 = AbstractC0005Aa2.c;
                        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                            Iterator it6 = list5.iterator();
                            while (it6.hasNext()) {
                                if (AbstractC1564Pa2.x(lowerCase, (String) it6.next(), false)) {
                                    i10 = 1;
                                }
                            }
                        }
                        ArrayList c2 = AbstractC0005Aa2.c(obj2);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it7 = c2.iterator();
                        while (true) {
                            boolean hasNext = it7.hasNext();
                            set2 = AbstractC0005Aa2.h;
                            if (!hasNext) {
                                break;
                            }
                            Object next = it7.next();
                            String str11 = (String) next;
                            Iterator it8 = it7;
                            if (str11.length() >= 3 && !set2.contains(str11)) {
                                arrayList2.add(next);
                            }
                            it7 = it8;
                        }
                        if ((!arrayList2.isEmpty()) && !arrayList2.isEmpty()) {
                            Iterator it9 = arrayList2.iterator();
                            while (it9.hasNext()) {
                                if (AbstractC1564Pa2.x(lowerCase, (String) it9.next(), false)) {
                                    break;
                                }
                            }
                        }
                        ArrayList c3 = AbstractC0005Aa2.c(lowerCase.toLowerCase(Locale.ROOT));
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it10 = c3.iterator();
                        while (it10.hasNext()) {
                            Object next2 = it10.next();
                            String str12 = (String) next2;
                            if (str12.length() < i10 || set2.contains(str12) || AbstractC0005Aa2.a.contains(str12) || AbstractC0005Aa2.b.contains(str12) || AbstractC2396Xa2.u(str12, "insta", false) || AbstractC2396Xa2.u(str12, "whatsap", false) || AbstractC2396Xa2.u(str12, "watsap", false) || AbstractC2396Xa2.u(str12, "facebook", false) || AbstractC2396Xa2.u(str12, "story", false) || AbstractC2396Xa2.u(str12, "stori", false) || AbstractC1564Pa2.x(str12, "फेसबुक", false) || AbstractC1564Pa2.x(str12, "इंस्टा", false) || AbstractC1564Pa2.x(str12, "व्हाट्स", false) || AbstractC0005Aa2.i.contains(str12)) {
                                it = it10;
                            } else {
                                List list6 = AbstractC0005Aa2.j;
                                if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                    Iterator it11 = list6.iterator();
                                    while (it11.hasNext()) {
                                        it = it10;
                                        if (AbstractC1564Pa2.x(str12, (String) it11.next(), false)) {
                                            break;
                                        }
                                        it10 = it;
                                    }
                                }
                                it = it10;
                                arrayList3.add(next2);
                            }
                            it10 = it;
                            i10 = 3;
                        }
                        i2 = arrayList3.isEmpty() ^ true ? 3 : 0;
                    } else if (obj2.length() == 0) {
                        i2 = 0;
                    } else {
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it12 = list3.iterator();
                            while (it12.hasNext()) {
                                if (AbstractC1564Pa2.x(obj2, (String) it12.next(), false)) {
                                    i2 = 2;
                                    break;
                                }
                            }
                        }
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it13 = list2.iterator();
                            while (it13.hasNext()) {
                                if (AbstractC1564Pa2.x(obj2, (String) it13.next(), false)) {
                                    i2 = 1;
                                    break;
                                }
                            }
                        }
                        i2 = 3;
                    }
                    i10 = i2;
                    if (i10 == 0) {
                        Set set4 = AbstractC0005Aa2.a;
                        if (c != null) {
                            Locale locale = Locale.ROOT;
                            String lowerCase2 = c.toLowerCase(locale);
                            str3 = str2;
                            String lowerCase3 = str2 != null ? str3.toLowerCase(locale) : null;
                            if (lowerCase3 == null) {
                                lowerCase3 = "";
                            }
                            ArrayList b = AbstractC0005Aa2.b(lowerCase3);
                            ArrayList arrayList4 = new ArrayList(UK.t(b, 10));
                            Iterator it14 = b.iterator();
                            while (it14.hasNext()) {
                                arrayList4.add(AbstractC1564Pa2.t0((String) it14.next(), '\"', '\'', ':'));
                            }
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it15 = arrayList4.iterator();
                            while (it15.hasNext()) {
                                Object next3 = it15.next();
                                if (((String) next3).length() >= 3) {
                                    arrayList5.add(next3);
                                }
                            }
                            if (arrayList5.size() >= 2) {
                                if (arrayList5.isEmpty()) {
                                    i6 = 2;
                                    i5 = 0;
                                } else {
                                    Iterator it16 = arrayList5.iterator();
                                    i5 = 0;
                                    while (it16.hasNext()) {
                                        if (AbstractC1564Pa2.x(lowerCase2, (String) it16.next(), false) && (i5 = i5 + 1) < 0) {
                                            TK.r();
                                            throw null;
                                        }
                                    }
                                    i6 = 2;
                                }
                                if (i5 * i6 >= arrayList5.size()) {
                                    i4 = 3;
                                    i10 = i4;
                                }
                            }
                        } else {
                            str3 = str2;
                        }
                        i4 = 0;
                        i10 = i4;
                    } else {
                        str3 = str2;
                    }
                    synchronized (c9110za2) {
                        if (i10 != 0) {
                            c9110za2.b = i10;
                            c9110za2.c = currentTimeMillis;
                        } else {
                            int i12 = c9110za2.b;
                            if (i12 == 0 || currentTimeMillis - c9110za2.c > c9110za2.a) {
                                i12 = 0;
                            }
                            i10 = i12;
                        }
                    }
                    File file = W5.a;
                    String R = SK.R(set, ",", null, null, null, 62);
                    if (R.length() == 0) {
                        R = "-";
                    }
                    String p0 = AbstractC1564Pa2.p0(40, jSONObject.optString("about"));
                    int length = str3.length();
                    if (c == null || (str4 = AbstractC1815Rl1.g("\"", AbstractC1564Pa2.p0(80, c), "\"")) == null) {
                        str4 = "none";
                    }
                    StringBuilder sb = new StringBuilder("STORY gate kind=");
                    sb.append(AbstractC8232w42.q(i10));
                    sb.append(" apps=");
                    sb.append((Object) R);
                    sb.append(" about=\"");
                    AbstractC6454oy.h(length, p0, "\" text=", "ch heard=", sb);
                    AbstractC8195vw.y(sb, str4);
                    if (i10 == 0 || set.isEmpty()) {
                        C5040jJ0 c5040jJ0 = new C5040jJ0();
                        if (i10 == 0) {
                            c5040jJ0.add("story me kya daalun — koi topic (jaise 'Hanuman ji'), 'kuch bhi', ya mere baare me?");
                        }
                        if (set.isEmpty()) {
                            c5040jJ0.add("kahan lagaun — Facebook, Instagram, WhatsApp ya teeno?");
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Abhi kuch NAHI banaya. Pehle Boss se poochho: ", SK.R(AbstractC4716i03.e(c5040jJ0), " Aur ", null, null, null, 62), " Unka jawab aaye tab post_story dobara bulao (unke shabd 'about'/'apps' me)."), false);
                        if (!AbstractC2396Xa2.p("needs_input")) {
                            s.put("_reason", "needs_input");
                        }
                        return s;
                    }
                    if (c != null) {
                        Set set5 = AbstractC0005Aa2.a;
                        String lowerCase4 = c.toLowerCase(Locale.ROOT);
                        ArrayList b2 = AbstractC0005Aa2.b(lowerCase4);
                        if (!b2.isEmpty()) {
                            Iterator it17 = b2.iterator();
                            while (it17.hasNext()) {
                                if (AbstractC0005Aa2.i.contains((String) it17.next())) {
                                    break;
                                }
                            }
                        }
                        if (!AbstractC1564Pa2.x(lowerCase4, "chat gpt", false) && !AbstractC1564Pa2.x(lowerCase4, "ai se", false)) {
                            List list7 = AbstractC0005Aa2.j;
                            if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                                Iterator it18 = list7.iterator();
                                while (it18.hasNext()) {
                                    if (AbstractC1564Pa2.x(lowerCase4, (String) it18.next(), false)) {
                                    }
                                }
                            }
                            o = false;
                        }
                        o = true;
                    } else {
                        o = AbstractC2396Xa2.o(AbstractC1564Pa2.s0(jSONObject.optString("style")).toString(), "image");
                    }
                    boolean z2 = o;
                    if (AbstractC2396Xa2.p(str3) && !z2) {
                        int C = AbstractC8195vw.C(i10);
                        if (C == 0) {
                            str6 = "ek original, uplifting quote";
                        } else if (C == 1) {
                            str6 = "apne baare me ek pyaari line, apni awaaz me";
                        } else {
                            if (C != 2) {
                                throw new RuntimeException();
                            }
                            str6 = "us topic ke baare me kuch achha, respect ke saath";
                        }
                        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Poster ka 'text' khaali hai — Boss se mat poochho, TUM likho (", str6, ") aur post_story dobara bulao."), false);
                    }
                    C6216o02 c6216o02 = C1642Pu0.a;
                    C6216o02 d2 = C1642Pu0.d("3:4", C1642Pu0.b);
                    File file2 = W5.a;
                    String R2 = SK.R(set, ",", null, null, null, 62);
                    String str13 = z2 ? "image" : "text";
                    String a2 = d2.a();
                    StringBuilder g = AbstractC8232w42.g("STORY apps=", R2, " kind=");
                    g.append(AbstractC8232w42.q(i10));
                    g.append(" style=");
                    g.append(str13);
                    g.append(" size=");
                    g.append(a2);
                    W5.c(g.toString());
                    String obj3 = AbstractC1564Pa2.s0(jSONObject.optString("image_prompt")).toString();
                    c0213Ca22.Q = this;
                    c0213Ca22.R = str3;
                    c0213Ca22.S = set;
                    c0213Ca22.Z = 1;
                    i3 = 4;
                    obj = d(str3, z2, obj3, d2, c0213Ca22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0733Ha2 = this;
                    str5 = str3;
                } else if (i != 1) {
                    if (i == 2) {
                        int i13 = c0213Ca22.W;
                        Iterator it19 = c0213Ca22.V;
                        r3 = c0213Ca22.U;
                        uri3 = (Uri) c0213Ca22.T;
                        c0109Ba23 = (C0109Ba2) c0213Ca22.S;
                        String str14 = c0213Ca22.R;
                        c0733Ha22 = c0213Ca22.Q;
                        LX2.c(obj);
                        str9 = str14;
                        it2 = it19;
                        i7 = i13;
                        i3 = 4;
                        i9 = 1;
                        c1727Qp1 = (C1727Qp1) obj;
                    } else if (i == 3) {
                        int i14 = c0213Ca22.W;
                        Iterator it20 = c0213Ca22.V;
                        r3 = c0213Ca22.U;
                        uri3 = (Uri) c0213Ca22.T;
                        c0109Ba23 = (C0109Ba2) c0213Ca22.S;
                        String str15 = c0213Ca22.R;
                        c0733Ha22 = c0213Ca22.Q;
                        LX2.c(obj);
                        str9 = str15;
                        it2 = it20;
                        i7 = i14;
                        i3 = 4;
                        i9 = 1;
                        c1727Qp1 = (C1727Qp1) obj;
                    } else {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i8 = c0213Ca22.W;
                            list = (List) c0213Ca22.T;
                            c0109Ba22 = (C0109Ba2) c0213Ca22.S;
                            String str16 = c0213Ca22.R;
                            LX2.c(obj);
                            str8 = str16;
                            z = true;
                            try {
                                C3707e c3707e = C3707e.a;
                                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                                mayaAccessibilityService = MayaAccessibilityService.U;
                                if (mayaAccessibilityService != null) {
                                    mayaAccessibilityService.performGlobalAction(2);
                                }
                            } catch (Throwable unused) {
                            }
                            str10 = c0109Ba22.b;
                            if (AbstractC2396Xa2.p(str10)) {
                                str10 = "";
                            }
                            String str17 = str10;
                            if (i8 == 0) {
                                z = false;
                            }
                            String R3 = SK.R(list, " ", null, null, null, 62);
                            if (AbstractC2396Xa2.p(str8)) {
                                str8 = "(sirf image)";
                            }
                            return AbstractC8195vw.s("success", "message", R3 + " Poster pe likha: \"" + ((Object) str8) + "\"" + str17, z);
                        }
                        int i15 = c0213Ca22.W;
                        Iterator it21 = c0213Ca22.V;
                        List list8 = c0213Ca22.U;
                        uri3 = (Uri) c0213Ca22.T;
                        c0109Ba23 = (C0109Ba2) c0213Ca22.S;
                        String str18 = c0213Ca22.R;
                        c0733Ha22 = c0213Ca22.Q;
                        LX2.c(obj);
                        str9 = str18;
                        i9 = 1;
                        it2 = it21;
                        i7 = i15;
                        i3 = 4;
                        r3 = list8;
                        c1727Qp1 = (C1727Qp1) obj;
                    }
                    C0109Ba2 c0109Ba24 = c0109Ba23;
                    arrayList = r3;
                    c0109Ba22 = c0109Ba24;
                    boolean booleanValue = ((Boolean) c1727Qp1.N).booleanValue();
                    String str19 = (String) c1727Qp1.O;
                    i7 = (i7 == 0 || booleanValue) ? i9 : 0;
                    arrayList.add(str19);
                    uri2 = uri3;
                    str7 = str9;
                    if (!it2.hasNext()) {
                        z = true;
                        if (i7 != 0) {
                            C9110za2 c9110za22 = d;
                            synchronized (c9110za22) {
                                c9110za22.b = 0;
                                c9110za22.d = M30.N;
                            }
                        }
                        c0213Ca22.Q = c0733Ha22;
                        c0213Ca22.R = str7;
                        c0213Ca22.S = c0109Ba22;
                        c0213Ca22.T = arrayList;
                        c0213Ca22.U = null;
                        c0213Ca22.V = null;
                        c0213Ca22.W = i7;
                        c0213Ca22.Z = 5;
                        if (AbstractC4040fJ2.d(1500L, c0213Ca22) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i8 = i7;
                        str8 = str7;
                        list = arrayList;
                        C3707e c3707e2 = C3707e.a;
                        MayaAccessibilityService mayaAccessibilityService22 = MayaAccessibilityService.U;
                        mayaAccessibilityService = MayaAccessibilityService.U;
                        if (mayaAccessibilityService != null) {
                        }
                        str10 = c0109Ba22.b;
                        if (AbstractC2396Xa2.p(str10)) {
                        }
                        String str172 = str10;
                        if (i8 == 0) {
                        }
                        String R32 = SK.R(list, " ", null, null, null, 62);
                        if (AbstractC2396Xa2.p(str8)) {
                        }
                        return AbstractC8195vw.s("success", "message", R32 + " Poster pe likha: \"" + ((Object) str8) + "\"" + str172, z);
                    }
                    int ordinal = ((EnumC8860ya2) it2.next()).ordinal();
                    if (ordinal != 0) {
                        i9 = 1;
                        if (ordinal == 1) {
                            EnumC7197rw1 enumC7197rw1 = EnumC7197rw1.Q;
                            c0213Ca22.Q = c0733Ha22;
                            c0213Ca22.R = str7;
                            c0213Ca22.S = c0109Ba22;
                            c0213Ca22.T = uri2;
                            c0213Ca22.U = arrayList;
                            c0213Ca22.V = it2;
                            c0213Ca22.W = i7;
                            c0213Ca22.Z = 3;
                            Serializable e = c0733Ha22.e(uri2, enumC7197rw1, c0213Ca22);
                            if (e == enumC7579tT) {
                                return enumC7579tT;
                            }
                            String str20 = str7;
                            uri3 = uri2;
                            str9 = str20;
                            ArrayList arrayList6 = arrayList;
                            c0109Ba23 = c0109Ba22;
                            r3 = arrayList6;
                            c1727Qp1 = (C1727Qp1) e;
                        } else {
                            if (ordinal != 2) {
                                throw new RuntimeException();
                            }
                            c0213Ca22.Q = c0733Ha22;
                            c0213Ca22.R = str7;
                            c0213Ca22.S = c0109Ba22;
                            c0213Ca22.T = uri2;
                            c0213Ca22.U = arrayList;
                            c0213Ca22.V = it2;
                            c0213Ca22.W = i7;
                            c0213Ca22.Z = i3;
                            Serializable f = c0733Ha22.f(uri2, c0213Ca22);
                            if (f == enumC7579tT) {
                                return enumC7579tT;
                            }
                            String str21 = str7;
                            uri3 = uri2;
                            obj = f;
                            str9 = str21;
                            ArrayList arrayList7 = arrayList;
                            c0109Ba23 = c0109Ba22;
                            r3 = arrayList7;
                            c1727Qp1 = (C1727Qp1) obj;
                        }
                    } else {
                        i9 = 1;
                        EnumC7197rw1 enumC7197rw12 = EnumC7197rw1.R;
                        c0213Ca22.Q = c0733Ha22;
                        c0213Ca22.R = str7;
                        c0213Ca22.S = c0109Ba22;
                        c0213Ca22.T = uri2;
                        c0213Ca22.U = arrayList;
                        c0213Ca22.V = it2;
                        c0213Ca22.W = i7;
                        c0213Ca22.Z = 2;
                        Serializable e2 = c0733Ha22.e(uri2, enumC7197rw12, c0213Ca22);
                        if (e2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        String str22 = str7;
                        uri3 = uri2;
                        str9 = str22;
                        ArrayList arrayList8 = arrayList;
                        c0109Ba23 = c0109Ba22;
                        r3 = arrayList8;
                        c1727Qp1 = (C1727Qp1) e2;
                    }
                    C0109Ba2 c0109Ba242 = c0109Ba23;
                    arrayList = r3;
                    c0109Ba22 = c0109Ba242;
                    boolean booleanValue2 = ((Boolean) c1727Qp1.N).booleanValue();
                    String str192 = (String) c1727Qp1.O;
                    if (i7 == 0) {
                    }
                    arrayList.add(str192);
                    uri2 = uri3;
                    str7 = str9;
                    if (!it2.hasNext()) {
                    }
                } else {
                    Set set6 = (Set) c0213Ca22.S;
                    str5 = c0213Ca22.R;
                    c0733Ha2 = c0213Ca22.Q;
                    LX2.c(obj);
                    set = set6;
                    i3 = 4;
                }
                c0109Ba2 = (C0109Ba2) obj;
                if (c0109Ba2 != null) {
                    return AbstractC8195vw.s("success", "message", "Story ka poster ban nahi paya — kuch post NAHI hua.", false);
                }
                String str23 = c0109Ba2.a;
                c0733Ha2.getClass();
                if (AbstractC2396Xa2.u(str23, "content://", false)) {
                    uri = Uri.parse(str23);
                } else {
                    try {
                        File file3 = new File(str23);
                        if (file3.exists()) {
                            Context context = c0733Ha2.a;
                            uri = FileProvider.d(context, context.getPackageName() + ".fileprovider", file3);
                        }
                    } catch (Exception unused2) {
                    }
                    uri = null;
                }
                if (uri == null) {
                    return AbstractC8195vw.s("success", "message", "Poster ban gaya par post karne ke liye khul nahi raha — kuch post NAHI hua.", false);
                }
                arrayList = new ArrayList();
                C2980b50 c2980b50 = EnumC8860ya2.R;
                ArrayList arrayList9 = new ArrayList();
                c2980b50.getClass();
                C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
                while (c2957b0.hasNext()) {
                    Object next4 = c2957b0.next();
                    if (set.contains((EnumC8860ya2) next4)) {
                        arrayList9.add(next4);
                    }
                }
                it2 = arrayList9.iterator();
                c0733Ha22 = c0733Ha2;
                c0109Ba22 = c0109Ba2;
                uri2 = uri;
                str7 = str5;
                i7 = 0;
                if (!it2.hasNext()) {
                }
            }
        }
        c0213Ca2 = new C0213Ca2(this, cs);
        C0213Ca2 c0213Ca222 = c0213Ca2;
        Object obj4 = c0213Ca222.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0213Ca222.Z;
        if (i != 0) {
        }
        c0109Ba2 = (C0109Ba2) obj4;
        if (c0109Ba2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, boolean z, String str2, C6216o02 c6216o02, CS cs) {
        C0317Da2 c0317Da2;
        int i;
        C0733Ha2 c0733Ha2;
        String str3;
        Object obj;
        String str4;
        byte[] bArr;
        Object P;
        byte[] bArr2;
        C0733Ha2 c0733Ha22;
        C6216o02 c6216o022;
        String str5;
        AbstractC1326Mt0 abstractC1326Mt0;
        C6216o02 c6216o023;
        String str6;
        String str7;
        C6216o02 c6216o024 = c6216o02;
        if (cs instanceof C0317Da2) {
            c0317Da2 = (C0317Da2) cs;
            int i2 = c0317Da2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0317Da2.X = i2 - Integer.MIN_VALUE;
                Object obj2 = c0317Da2.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0317Da2.X;
                if (i != 0) {
                    LX2.c(obj2);
                    if (z) {
                        String str8 = AbstractC2396Xa2.p(str2) ? str : str2;
                        c0317Da2.Q = this;
                        c0317Da2.R = str;
                        c0317Da2.S = c6216o024;
                        c0317Da2.T = "";
                        c0317Da2.X = 1;
                        Object i3 = C1742Qt0.i(this.b, str8, c6216o024, c0317Da2);
                        if (i3 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c0733Ha2 = this;
                        str3 = str;
                        obj = i3;
                        str4 = "";
                    } else {
                        str3 = str;
                        c0733Ha2 = this;
                        str4 = "";
                        bArr = null;
                        C0767Hj0 c0767Hj0 = C0767Hj0.h0;
                        Context context = c0733Ha2.a;
                        c0317Da2.Q = c0733Ha2;
                        c0317Da2.R = str3;
                        c0317Da2.S = c6216o024;
                        c0317Da2.T = str4;
                        c0317Da2.U = bArr;
                        c0317Da2.X = 2;
                        P = c0767Hj0.P(c0317Da2, context, "");
                        if (P == enumC7579tT) {
                            return enumC7579tT;
                        }
                        bArr2 = bArr;
                        c0733Ha22 = c0733Ha2;
                        c6216o022 = c6216o024;
                        str5 = str4;
                        obj2 = P;
                        String str9 = (String) obj2;
                        LV lv = AbstractC7349sY.b;
                        C0421Ea2 c0421Ea2 = new C0421Ea2(bArr2, str3, c0733Ha22, str9, c6216o022, null);
                        c0317Da2.Q = str3;
                        c0317Da2.R = c6216o022;
                        c0317Da2.S = str5;
                        c0317Da2.T = null;
                        c0317Da2.U = null;
                        c0317Da2.X = 3;
                        obj2 = KX2.h(lv, c0421Ea2, c0317Da2);
                        if (obj2 != enumC7579tT) {
                        }
                    }
                } else if (i == 1) {
                    String str10 = c0317Da2.T;
                    C6216o02 c6216o025 = (C6216o02) c0317Da2.S;
                    str3 = (String) c0317Da2.R;
                    c0733Ha2 = (C0733Ha2) c0317Da2.Q;
                    LX2.c(obj2);
                    str4 = str10;
                    c6216o024 = c6216o025;
                    obj = obj2;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = (String) c0317Da2.S;
                        c6216o023 = (C6216o02) c0317Da2.R;
                        str6 = (String) c0317Da2.Q;
                        LX2.c(obj2);
                        str7 = (String) obj2;
                        if (str7 != null) {
                            return null;
                        }
                        C1850Ru0.a.b(str7, "story: ".concat(AbstractC1564Pa2.p0(60, str6)), c6216o023);
                        return new C0109Ba2(str7, str5);
                    }
                    byte[] bArr3 = c0317Da2.U;
                    String str11 = c0317Da2.T;
                    c6216o022 = (C6216o02) c0317Da2.S;
                    String str12 = (String) c0317Da2.R;
                    C0733Ha2 c0733Ha23 = (C0733Ha2) c0317Da2.Q;
                    LX2.c(obj2);
                    bArr2 = bArr3;
                    str5 = str11;
                    c0733Ha22 = c0733Ha23;
                    str3 = str12;
                    String str92 = (String) obj2;
                    LV lv2 = AbstractC7349sY.b;
                    C0421Ea2 c0421Ea22 = new C0421Ea2(bArr2, str3, c0733Ha22, str92, c6216o022, null);
                    c0317Da2.Q = str3;
                    c0317Da2.R = c6216o022;
                    c0317Da2.S = str5;
                    c0317Da2.T = null;
                    c0317Da2.U = null;
                    c0317Da2.X = 3;
                    obj2 = KX2.h(lv2, c0421Ea22, c0317Da2);
                    if (obj2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c6216o023 = c6216o022;
                    str6 = str3;
                    str7 = (String) obj2;
                    if (str7 != null) {
                    }
                }
                abstractC1326Mt0 = (AbstractC1326Mt0) obj;
                if (!(abstractC1326Mt0 instanceof C1222Lt0)) {
                    bArr = ((C1222Lt0) abstractC1326Mt0).a;
                    C0767Hj0 c0767Hj02 = C0767Hj0.h0;
                    Context context2 = c0733Ha2.a;
                    c0317Da2.Q = c0733Ha2;
                    c0317Da2.R = str3;
                    c0317Da2.S = c6216o024;
                    c0317Da2.T = str4;
                    c0317Da2.U = bArr;
                    c0317Da2.X = 2;
                    P = c0767Hj02.P(c0317Da2, context2, "");
                    if (P == enumC7579tT) {
                    }
                } else {
                    if (!(abstractC1326Mt0 instanceof C1119Kt0)) {
                        throw new RuntimeException();
                    }
                    str4 = AbstractC1815Rl1.g(" (image nahi bani — ", AbstractC1564Pa2.p0(60, ((C1119Kt0) abstractC1326Mt0).a), ", isliye colourful quote poster lagaya)");
                    bArr = null;
                    C0767Hj0 c0767Hj022 = C0767Hj0.h0;
                    Context context22 = c0733Ha2.a;
                    c0317Da2.Q = c0733Ha2;
                    c0317Da2.R = str3;
                    c0317Da2.S = c6216o024;
                    c0317Da2.T = str4;
                    c0317Da2.U = bArr;
                    c0317Da2.X = 2;
                    P = c0767Hj022.P(c0317Da2, context22, "");
                    if (P == enumC7579tT) {
                    }
                }
            }
        }
        c0317Da2 = new C0317Da2(this, cs);
        Object obj22 = c0317Da2.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0317Da2.X;
        if (i != 0) {
        }
        abstractC1326Mt0 = (AbstractC1326Mt0) obj;
        if (!(abstractC1326Mt0 instanceof C1222Lt0)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable e(Uri uri, EnumC7197rw1 enumC7197rw1, CS cs) {
        C0525Fa2 c0525Fa2;
        int i;
        C5491l62 c5491l62;
        AbstractC7990v62 abstractC7990v62;
        if (cs instanceof C0525Fa2) {
            c0525Fa2 = (C0525Fa2) cs;
            int i2 = c0525Fa2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0525Fa2.T = i2 - Integer.MIN_VALUE;
                C0525Fa2 c0525Fa22 = c0525Fa2;
                Object obj = c0525Fa22.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0525Fa22.T;
                if (i != 0) {
                    LX2.c(obj);
                    List list = C5491l62.j;
                    C5491l62 j = CP0.j(enumC7197rw1, 1);
                    E62 e62 = new E62(this.a);
                    c0525Fa22.Q = j;
                    c0525Fa22.T = 1;
                    obj = E62.e(e62, uri, j, null, c0525Fa22, 4);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5491l62 = j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5491l62 = c0525Fa22.Q;
                    LX2.c(obj);
                }
                abstractC7990v62 = (AbstractC7990v62) obj;
                if (!(abstractC7990v62 instanceof C7490t62)) {
                    return new C1727Qp1(Boolean.TRUE, AbstractC5894mj.j(c5491l62.a(), ": laga di."));
                }
                if (abstractC7990v62 instanceof C7240s62) {
                    return new C1727Qp1(Boolean.FALSE, AbstractC2628Zg2.l(c5491l62.a(), ": ", ((C7240s62) abstractC7990v62).b, " (post NAHI kiya)."));
                }
                if (abstractC7990v62 instanceof C6491p62) {
                    return new C1727Qp1(Boolean.FALSE, AbstractC5894mj.j(c5491l62.a.O, " phone me hai hi nahi."));
                }
                if (abstractC7990v62 instanceof C6990r62) {
                    return new C1727Qp1(Boolean.FALSE, AbstractC5894mj.j(c5491l62.a(), ": app khuli hi nahi — NAHI laga."));
                }
                if (abstractC7990v62 instanceof C7740u62) {
                    return new C1727Qp1(Boolean.FALSE, AbstractC5894mj.j(c5491l62.a(), ": Share daba diya par confirm nahi hua — app me dekh lo, dobara nahi dabaungi."));
                }
                if (abstractC7990v62 instanceof C6741q62) {
                    return new C1727Qp1(Boolean.FALSE, AbstractC3830eU.j(c5491l62.a(), ": ", ((C6741q62) abstractC7990v62).b));
                }
                throw new RuntimeException();
            }
        }
        c0525Fa2 = new C0525Fa2(this, cs);
        C0525Fa2 c0525Fa222 = c0525Fa2;
        Object obj2 = c0525Fa222.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0525Fa222.T;
        if (i != 0) {
        }
        abstractC7990v62 = (AbstractC7990v62) obj2;
        if (!(abstractC7990v62 instanceof C7490t62)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable f(Uri uri, CS cs) {
        C0629Ga2 c0629Ga2;
        int i;
        PB2 pb2;
        if (cs instanceof C0629Ga2) {
            c0629Ga2 = (C0629Ga2) cs;
            int i2 = c0629Ga2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0629Ga2.S = i2 - Integer.MIN_VALUE;
                Object obj = c0629Ga2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0629Ga2.S;
                if (i != 0) {
                    LX2.c(obj);
                    C9014zC2 c9014zC2 = new C9014zC2(this.a);
                    c0629Ga2.S = 1;
                    obj = c9014zC2.F(uri, "image/jpeg", c0629Ga2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                pb2 = (PB2) obj;
                if (!(pb2 instanceof OB2)) {
                    return new C1727Qp1(Boolean.TRUE, "WhatsApp status: laga diya.");
                }
                if (pb2 instanceof NB2) {
                    return new C1727Qp1(Boolean.FALSE, AbstractC5894mj.s("WhatsApp status: ", ((NB2) pb2).a));
                }
                throw new RuntimeException();
            }
        }
        c0629Ga2 = new C0629Ga2(this, cs);
        Object obj2 = c0629Ga2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0629Ga2.S;
        if (i != 0) {
        }
        pb2 = (PB2) obj2;
        if (!(pb2 instanceof OB2)) {
        }
    }
}
