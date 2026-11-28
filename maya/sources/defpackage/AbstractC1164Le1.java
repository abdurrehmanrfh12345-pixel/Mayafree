package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/* renamed from: Le1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1164Le1 {
    public static final List a = TK.m("whatsapp", "youtube", "instagram", "facebook", "telegram", "twitter", "snapchat", "linkedin", "google", "gmail", "chrome", "netflix", "hotstar", "spotify", "amazon", "flipkart", "paytm", "phonepe", "zomato", "swiggy", "truecaller", "chatgpt", "gemini", "claude", "copilot", "deepseek", "openai", "jarvis", "bluetooth", "hotspot", "ethernet", "router", "modem", "charger", "adapter", "earphone", "headphone", "earbuds", "speaker", "microphone", "keyboard", "monitor", "printer", "laptop", "computer", "motherboard", "processor", "graphics", "gigabyte", "megabyte", "terabyte", "nvidia", "intel", "ryzen", "geforce", "radeon", "android", "windows", "linux", "github", "python", "javascript", "kotlin", "screenshot", "recording", "brightness", "flashlight", "wallpaper", "ringtone", "notification", "thumbnail", "download", "upload", "install", "uninstall", "update", "version", "license", "premium", "subscription", "password", "account", "profile", "settings", "reminder", "calendar", "schedule", "recharge", "cashback", "discount", "delivery", "refund", "payment", "wallet", "balance", "aadhaar", "transcription", "website", "domain", "hosting", "server", "agentic", "prompt", "token", "bitcoin", "crypto", "nifty", "sensex", "mutual");

    /* JADX WARN: Code restructure failed: missing block: B:269:0x0536, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x034b, code lost:
    
        if (defpackage.AbstractC2396Xa2.m(r6, "sh", false) == false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x07c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(SG1 sg1, HashSet hashSet, C2893ak0 c2893ak0, SG1 sg12, SG1 sg13, SG1 sg14, LinkedHashSet linkedHashSet, String str, boolean z) {
        LinkedHashSet linkedHashSet2;
        Integer valueOf;
        Iterator it;
        int i;
        boolean z2;
        List list;
        int i2;
        int i3;
        LinkedHashSet linkedHashSet3;
        ArrayList arrayList;
        Object obj;
        int i4;
        int i5;
        int i6;
        int i7;
        Object obj2;
        String str2;
        Object obj3;
        Object obj4;
        String str3;
        InterfaceC0543Ff0 interfaceC0543Ff0 = c2893ak0;
        SG1 sg15 = sg12;
        SG1 sg16 = sg13;
        SG1 sg17 = sg14;
        LinkedHashSet linkedHashSet4 = linkedHashSet;
        int i8 = 2;
        int i9 = 1;
        int i10 = sg1.N;
        if (i10 >= 2000) {
            return;
        }
        sg1.N = i10 + 1;
        Iterator it2 = SQ.g(str).iterator();
        while (it2.hasNext()) {
            String str4 = (String) it2.next();
            if (hashSet.add(str4)) {
                for (int i11 = 0; i11 < str4.length(); i11 += i9) {
                    char charAt = str4.charAt(i11);
                    if ('a' > charAt || charAt >= '{') {
                        for (int i12 = 0; i12 < str4.length(); i12 += i9) {
                            char charAt2 = str4.charAt(i12);
                            if (2304 > charAt2 || charAt2 >= 2432) {
                                for (int i13 = 0; i13 < str4.length(); i13 += i9) {
                                    char charAt3 = str4.charAt(i13);
                                    if (2432 > charAt3 || charAt3 >= 2560) {
                                        valueOf = null;
                                        break;
                                    }
                                }
                                valueOf = Integer.valueOf(i8);
                                if (valueOf != null) {
                                    int intValue = valueOf.intValue();
                                    if (str4.length() >= 3) {
                                        Double d = (Double) interfaceC0543Ff0.l(str4);
                                        if (d == null || d.doubleValue() <= -4.0d) {
                                            sg16.N += i9;
                                            if (z) {
                                                sg17.N += i9;
                                            }
                                            linkedHashSet4.add(str4);
                                            if (intValue == i9) {
                                                List list2 = AbstractC0956Je1.a;
                                                String lowerCase = AbstractC1564Pa2.s0(str4).toString().toLowerCase(Locale.ROOT);
                                                if (lowerCase.length() >= i8) {
                                                    int i14 = 0;
                                                    while (true) {
                                                        if (i14 < lowerCase.length()) {
                                                            char charAt4 = lowerCase.charAt(i14);
                                                            if (((('a' > charAt4 || charAt4 >= '{') ? 0 : i9) ^ i9) != 0) {
                                                                break;
                                                            } else {
                                                                i14 += i9;
                                                            }
                                                        } else {
                                                            int i15 = 0;
                                                            while (i15 < lowerCase.length()) {
                                                                if (AbstractC1564Pa2.y("aeiouy", lowerCase.charAt(i15))) {
                                                                    LinkedHashSet linkedHashSet5 = new LinkedHashSet();
                                                                    String str5 = (String) AbstractC0956Je1.f.get(lowerCase);
                                                                    if (str5 != null) {
                                                                        linkedHashSet5.add(str5);
                                                                    }
                                                                    ArrayList arrayList2 = new ArrayList();
                                                                    int length = lowerCase.length() - 1;
                                                                    String str6 = "aeiou";
                                                                    if (length >= 0) {
                                                                        while (true) {
                                                                            int i16 = length - 1;
                                                                            if (AbstractC1564Pa2.y("aeiou", lowerCase.charAt(length))) {
                                                                                break;
                                                                            } else if (i16 < 0) {
                                                                                break;
                                                                            } else {
                                                                                length = i16;
                                                                            }
                                                                        }
                                                                        int i17 = 0;
                                                                        for (i2 = 0; i2 < lowerCase.length(); i2 += i9) {
                                                                            if (AbstractC1564Pa2.y("aeiou", lowerCase.charAt(i2))) {
                                                                                i17 += i9;
                                                                            }
                                                                        }
                                                                        int i18 = i17 != i9 ? i9 : 0;
                                                                        it = it2;
                                                                        String str7 = "";
                                                                        int i19 = 0;
                                                                        i3 = 0;
                                                                        int i20 = 0;
                                                                        while (i3 < lowerCase.length()) {
                                                                            int length2 = lowerCase.length() - i3;
                                                                            char charAt5 = lowerCase.charAt(i3);
                                                                            Iterator it3 = AbstractC0956Je1.e.iterator();
                                                                            while (true) {
                                                                                if (it3.hasNext()) {
                                                                                    obj = it3.next();
                                                                                    if (lowerCase.startsWith((String) ((C7420sp2) obj).N, i3)) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    obj = null;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            C7420sp2 c7420sp2 = (C7420sp2) obj;
                                                                            if (lowerCase.startsWith("ai", i3)) {
                                                                                if (length2 == 2 && i19 == 1) {
                                                                                    arrayList2.add(new C0852Ie1(2, TK.m("ाई", "ाय", "ै", "य")));
                                                                                } else {
                                                                                    AbstractC0956Je1.c(i19 != 1 ? "ऐ" : "ै", arrayList2);
                                                                                }
                                                                                i3 += 2;
                                                                                i20++;
                                                                            } else {
                                                                                int i21 = 1;
                                                                                if (c7420sp2 != null) {
                                                                                    AbstractC0956Je1.c((String) (i19 == 1 ? c7420sp2.O : c7420sp2.P), arrayList2);
                                                                                    i4 = 2;
                                                                                    i3 += 2;
                                                                                    i20++;
                                                                                } else {
                                                                                    i4 = 2;
                                                                                    if (i19 == 1 && length2 == 2) {
                                                                                        if (lowerCase.startsWith("ey", i3)) {
                                                                                            AbstractC0956Je1.c("े", arrayList2);
                                                                                            i3 += 2;
                                                                                            i20++;
                                                                                        } else {
                                                                                            i21 = 1;
                                                                                        }
                                                                                    }
                                                                                    if (i19 != i21 || length2 != 2) {
                                                                                        i5 = i21;
                                                                                    } else if (lowerCase.startsWith("ie", i3)) {
                                                                                        AbstractC0956Je1.c("ी", arrayList2);
                                                                                        i3 += 2;
                                                                                        i20++;
                                                                                    } else {
                                                                                        i5 = 1;
                                                                                    }
                                                                                    if (charAt5 == 'y' && i19 == i5 && length2 == i5) {
                                                                                        AbstractC0956Je1.c("ी", arrayList2);
                                                                                        i3 += i5;
                                                                                        i20++;
                                                                                    } else {
                                                                                        boolean y = AbstractC1564Pa2.y(str6, charAt5);
                                                                                        List list3 = AbstractC0956Je1.a;
                                                                                        String str8 = str6;
                                                                                        if (y) {
                                                                                            boolean z3 = length2 == 1;
                                                                                            boolean z4 = i19 == 1;
                                                                                            LinkedHashSet linkedHashSet6 = linkedHashSet5;
                                                                                            boolean z5 = i20 == 0;
                                                                                            if (charAt5 == 'a') {
                                                                                                if (!z4) {
                                                                                                    arrayList2.add(new C0852Ie1(1, TK.m("अ", "आ")));
                                                                                                } else if (z3) {
                                                                                                    arrayList2.add(new C0852Ie1(3, TK.m("ा", "")));
                                                                                                } else {
                                                                                                    if (i18 != 0) {
                                                                                                        int i22 = i3 + 1;
                                                                                                        Iterator it4 = list3.iterator();
                                                                                                        while (true) {
                                                                                                            if (it4.hasNext()) {
                                                                                                                obj2 = it4.next();
                                                                                                                if (lowerCase.startsWith((String) ((C1727Qp1) obj2).N, i22)) {
                                                                                                                    break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                obj2 = null;
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                        C1727Qp1 c1727Qp1 = (C1727Qp1) obj2;
                                                                                                        if (c1727Qp1 != null && (str2 = (String) c1727Qp1.N) != null && str2.length() + i22 == lowerCase.length() && !str2.equals("y") && !str2.equals("sh")) {
                                                                                                            arrayList2.add(new C0852Ie1(1, TK.m("ा", "")));
                                                                                                        }
                                                                                                    }
                                                                                                    arrayList2.add(new C0852Ie1((z5 || i3 == length) ? 1 : 2, TK.m("", "ा")));
                                                                                                }
                                                                                                i7 = 1;
                                                                                            } else {
                                                                                                if (charAt5 != 'i') {
                                                                                                    i6 = 2;
                                                                                                    if (charAt5 == 'u') {
                                                                                                        if (!z4) {
                                                                                                            arrayList2.add(new C0852Ie1(3, TK.m("उ", "ऊ")));
                                                                                                        } else if (z3) {
                                                                                                            arrayList2.add(new C0852Ie1(3, TK.m("ू", "ु")));
                                                                                                        } else {
                                                                                                            arrayList2.add(new C0852Ie1(3, TK.m("ु", "ू")));
                                                                                                        }
                                                                                                    } else if (charAt5 == 'e') {
                                                                                                        AbstractC0956Je1.c(z4 ? "े" : "ए", arrayList2);
                                                                                                    } else {
                                                                                                        AbstractC0956Je1.c(z4 ? "ो" : "ओ", arrayList2);
                                                                                                    }
                                                                                                } else if (!z4) {
                                                                                                    arrayList2.add(new C0852Ie1(3, TK.m("इ", "ई")));
                                                                                                    i7 = 1;
                                                                                                } else if (z3) {
                                                                                                    i6 = 2;
                                                                                                    arrayList2.add(new C0852Ie1(2, TK.m("ी", "ि")));
                                                                                                } else {
                                                                                                    i6 = 2;
                                                                                                    boolean z6 = length2 == 3 ? false : false;
                                                                                                    if (length2 != 2 || !AbstractC2396Xa2.m(lowerCase, "m", z6)) {
                                                                                                        arrayList2.add(new C0852Ie1(2, TK.m("ि", "ी")));
                                                                                                        i7 = 1;
                                                                                                        i3 += i7;
                                                                                                        i20++;
                                                                                                        if (charAt5 != 'i' && i3 < lowerCase.length()) {
                                                                                                            if (lowerCase.charAt(i3) == 'a') {
                                                                                                                AbstractC0956Je1.c("य", arrayList2);
                                                                                                                str7 = "y";
                                                                                                                i19 = 1;
                                                                                                                str6 = str8;
                                                                                                                linkedHashSet5 = linkedHashSet6;
                                                                                                            }
                                                                                                        }
                                                                                                        i19 = i6;
                                                                                                        str6 = str8;
                                                                                                        linkedHashSet5 = linkedHashSet6;
                                                                                                    }
                                                                                                    arrayList2.add(new C0852Ie1(2, TK.m("ी", "ि")));
                                                                                                    i7 = 1;
                                                                                                    i3 += i7;
                                                                                                    i20++;
                                                                                                    if (charAt5 != 'i') {
                                                                                                    }
                                                                                                    i19 = i6;
                                                                                                    str6 = str8;
                                                                                                    linkedHashSet5 = linkedHashSet6;
                                                                                                }
                                                                                                i7 = 1;
                                                                                                i3 += i7;
                                                                                                i20++;
                                                                                                if (charAt5 != 'i') {
                                                                                                }
                                                                                                i19 = i6;
                                                                                                str6 = str8;
                                                                                                linkedHashSet5 = linkedHashSet6;
                                                                                            }
                                                                                            i6 = 2;
                                                                                            i3 += i7;
                                                                                            i20++;
                                                                                            if (charAt5 != 'i') {
                                                                                            }
                                                                                            i19 = i6;
                                                                                            str6 = str8;
                                                                                            linkedHashSet5 = linkedHashSet6;
                                                                                        } else {
                                                                                            linkedHashSet3 = linkedHashSet5;
                                                                                            if (charAt5 != 'c' || lowerCase.startsWith("ch", i3) || lowerCase.startsWith("ck", i3)) {
                                                                                                String str9 = str7;
                                                                                                Iterator it5 = list3.iterator();
                                                                                                while (true) {
                                                                                                    if (it5.hasNext()) {
                                                                                                        obj3 = it5.next();
                                                                                                        if (lowerCase.startsWith((String) ((C1727Qp1) obj3).N, i3)) {
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        obj3 = null;
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                                C1727Qp1 c1727Qp12 = (C1727Qp1) obj3;
                                                                                                if (c1727Qp12 != null) {
                                                                                                    String str10 = (String) c1727Qp12.N;
                                                                                                    int length3 = str10.length() + i3;
                                                                                                    Iterator it6 = list3.iterator();
                                                                                                    while (true) {
                                                                                                        if (!it6.hasNext()) {
                                                                                                            obj4 = null;
                                                                                                            break;
                                                                                                        }
                                                                                                        obj4 = it6.next();
                                                                                                        C1727Qp1 c1727Qp13 = (C1727Qp1) obj4;
                                                                                                        if (length3 < lowerCase.length() && lowerCase.startsWith((String) c1727Qp13.N, length3)) {
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    C1727Qp1 c1727Qp14 = (C1727Qp1) obj4;
                                                                                                    if (c1727Qp14 == null || (str3 = (String) c1727Qp14.N) == null || (str3.equals("y") && length3 == lowerCase.length() - 1)) {
                                                                                                        str3 = null;
                                                                                                    }
                                                                                                    if (i19 == 0 || !((str10.equals("n") && SK.D(AbstractC0956Je1.b, str3)) || (str10.equals("m") && SK.D(AbstractC0956Je1.c, str3)))) {
                                                                                                        boolean z7 = false;
                                                                                                        AbstractC0956Je1.b(arrayList2, i19, str9, str10, z7);
                                                                                                        List list4 = (List) c1727Qp12.O;
                                                                                                        if (str10.equals("n") && i19 == 0) {
                                                                                                            AbstractC0956Je1.c((String) list4.get(0), arrayList2);
                                                                                                        } else {
                                                                                                            arrayList2.add(new C0852Ie1(str10.equals("sh") ? 2 : str10.equals("dh") ? 5 : 4, list4));
                                                                                                        }
                                                                                                        str7 = str10;
                                                                                                        i3 = length3;
                                                                                                        str6 = str8;
                                                                                                        linkedHashSet5 = linkedHashSet3;
                                                                                                        i19 = 1;
                                                                                                    } else if (i19 != 1) {
                                                                                                        AbstractC0956Je1.c("ं", arrayList2);
                                                                                                        i3++;
                                                                                                        str7 = str9;
                                                                                                        str6 = str8;
                                                                                                        linkedHashSet5 = linkedHashSet3;
                                                                                                    }
                                                                                                }
                                                                                                arrayList = null;
                                                                                                break;
                                                                                            }
                                                                                            i3++;
                                                                                            boolean z8 = i3 < lowerCase.length() && AbstractC1564Pa2.y("eiy", lowerCase.charAt(i3));
                                                                                            AbstractC0956Je1.b(arrayList2, i19, str7, z8 ? "s" : "k", i20 == 0);
                                                                                            AbstractC0956Je1.c(z8 ? "स" : "क", arrayList2);
                                                                                            str7 = z8 ? "s" : "k";
                                                                                            str6 = str8;
                                                                                            linkedHashSet5 = linkedHashSet3;
                                                                                            i19 = 1;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i19 = i4;
                                                                            }
                                                                            i19 = 2;
                                                                        }
                                                                        linkedHashSet3 = linkedHashSet5;
                                                                        arrayList = arrayList2;
                                                                        if (arrayList != null) {
                                                                            list = SK.q0(linkedHashSet3);
                                                                        } else {
                                                                            int[] iArr = new int[arrayList.size()];
                                                                            LinkedHashSet linkedHashSet7 = linkedHashSet3;
                                                                            linkedHashSet7.add(AbstractC0956Je1.a(arrayList, iArr));
                                                                            ArrayList arrayList3 = new ArrayList();
                                                                            int size = arrayList.size();
                                                                            for (int i23 = 0; i23 < size; i23++) {
                                                                                int size2 = ((C0852Ie1) arrayList.get(i23)).a.size();
                                                                                for (int i24 = 1; i24 < size2; i24++) {
                                                                                    arrayList3.add(new C7420sp2(Integer.valueOf(((C0852Ie1) arrayList.get(i23)).b), Integer.valueOf(i23), Integer.valueOf(i24)));
                                                                                }
                                                                            }
                                                                            if (arrayList3.size() > 1) {
                                                                                XK.v(arrayList3, new C4528hG0(25));
                                                                            }
                                                                            Iterator it7 = arrayList3.iterator();
                                                                            while (it7.hasNext()) {
                                                                                C7420sp2 c7420sp22 = (C7420sp2) it7.next();
                                                                                int intValue2 = ((Number) c7420sp22.O).intValue();
                                                                                int intValue3 = ((Number) c7420sp22.P).intValue();
                                                                                if (linkedHashSet7.size() >= 48) {
                                                                                    list = SK.q0(linkedHashSet7);
                                                                                } else {
                                                                                    iArr[intValue2] = intValue3;
                                                                                    linkedHashSet7.add(AbstractC0956Je1.a(arrayList, iArr));
                                                                                    iArr[intValue2] = 0;
                                                                                }
                                                                            }
                                                                            ArrayList arrayList4 = new ArrayList();
                                                                            int size3 = arrayList3.size();
                                                                            int i25 = 0;
                                                                            while (i25 < size3) {
                                                                                int i26 = i25 + 1;
                                                                                int size4 = arrayList3.size();
                                                                                for (int i27 = i26; i27 < size4; i27++) {
                                                                                    if (((Number) ((C7420sp2) arrayList3.get(i25)).O).intValue() != ((Number) ((C7420sp2) arrayList3.get(i27)).O).intValue()) {
                                                                                        arrayList4.add(new C1727Qp1(Integer.valueOf(((Number) ((C7420sp2) arrayList3.get(i27)).N).intValue() + ((Number) ((C7420sp2) arrayList3.get(i25)).N).intValue()), new C1727Qp1(Integer.valueOf(i25), Integer.valueOf(i27))));
                                                                                    }
                                                                                }
                                                                                i25 = i26;
                                                                            }
                                                                            if (arrayList4.size() > 1) {
                                                                                XK.v(arrayList4, new C4528hG0(26));
                                                                            }
                                                                            Iterator it8 = arrayList4.iterator();
                                                                            while (it8.hasNext()) {
                                                                                C1727Qp1 c1727Qp15 = (C1727Qp1) ((C1727Qp1) it8.next()).O;
                                                                                if (linkedHashSet7.size() >= 48) {
                                                                                    break;
                                                                                }
                                                                                C7420sp2 c7420sp23 = (C7420sp2) arrayList3.get(((Number) c1727Qp15.N).intValue());
                                                                                C7420sp2 c7420sp24 = (C7420sp2) arrayList3.get(((Number) c1727Qp15.O).intValue());
                                                                                Number number = (Number) c7420sp23.O;
                                                                                iArr[number.intValue()] = ((Number) c7420sp23.P).intValue();
                                                                                Number number2 = (Number) c7420sp24.O;
                                                                                iArr[number2.intValue()] = ((Number) c7420sp24.P).intValue();
                                                                                linkedHashSet7.add(AbstractC0956Je1.a(arrayList, iArr));
                                                                                iArr[number.intValue()] = 0;
                                                                                iArr[number2.intValue()] = 0;
                                                                            }
                                                                            z2 = false;
                                                                            list = SK.q0(linkedHashSet7);
                                                                            i = 2;
                                                                        }
                                                                        i = 2;
                                                                        z2 = false;
                                                                        break;
                                                                    }
                                                                    length = -1;
                                                                    int i172 = 0;
                                                                    while (i2 < lowerCase.length()) {
                                                                    }
                                                                    if (i172 != i9) {
                                                                    }
                                                                    it = it2;
                                                                    String str72 = "";
                                                                    int i192 = 0;
                                                                    i3 = 0;
                                                                    int i202 = 0;
                                                                    while (i3 < lowerCase.length()) {
                                                                    }
                                                                    linkedHashSet3 = linkedHashSet5;
                                                                    arrayList = arrayList2;
                                                                    if (arrayList != null) {
                                                                    }
                                                                    i = 2;
                                                                    z2 = false;
                                                                    break;
                                                                }
                                                                i15 += i9;
                                                                i8 = i8;
                                                                it2 = it2;
                                                            }
                                                        }
                                                    }
                                                }
                                                it = it2;
                                                i = i8;
                                                z2 = false;
                                                list = H30.N;
                                                ArrayList arrayList5 = new ArrayList();
                                                for (Object obj5 : list) {
                                                    Double d2 = (Double) c2893ak0.l((String) obj5);
                                                    if (!((d2 == null || d2.doubleValue() <= -4.0d) ? z2 : true)) {
                                                        arrayList5.add(obj5);
                                                    }
                                                }
                                                ArrayList arrayList6 = new ArrayList();
                                                Iterator it9 = arrayList5.iterator();
                                                while (it9.hasNext()) {
                                                    Object next = it9.next();
                                                    if (c2893ak0.l((String) next) != null) {
                                                        arrayList6.add(next);
                                                    }
                                                }
                                                List k0 = SK.k0(arrayList6, new F10(c2893ak0, 7));
                                                if (z) {
                                                    k0 = SK.E(SK.d0(arrayList5, k0));
                                                }
                                                linkedHashSet2 = linkedHashSet;
                                                linkedHashSet2.addAll(SK.l0(k0, 4));
                                                sg16 = sg13;
                                                sg17 = sg14;
                                                i8 = i;
                                                interfaceC0543Ff0 = c2893ak0;
                                                i9 = 1;
                                                it2 = it;
                                                linkedHashSet4 = linkedHashSet2;
                                                sg15 = sg12;
                                            }
                                        } else {
                                            sg15.N += i9;
                                        }
                                    }
                                }
                                linkedHashSet2 = linkedHashSet4;
                            }
                        }
                        valueOf = Integer.valueOf(i8);
                        if (valueOf != null) {
                        }
                        linkedHashSet2 = linkedHashSet4;
                    }
                }
                valueOf = Integer.valueOf(i9);
                if (valueOf != null) {
                }
                linkedHashSet2 = linkedHashSet4;
            } else {
                linkedHashSet2 = linkedHashSet4;
            }
            sg16 = sg13;
            sg17 = sg14;
            linkedHashSet4 = linkedHashSet2;
            sg15 = sg12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, SG1] */
    public static C20 b(List list, List list2, C2893ak0 c2893ak0) {
        if (!list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!AbstractC2396Xa2.p((String) it.next())) {
                    ArrayList d0 = SK.d0(list, a);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    HashSet hashSet = new HashSet();
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    ?? obj3 = new Object();
                    Object obj4 = new Object();
                    Iterator it2 = d0.iterator();
                    while (it2.hasNext()) {
                        a(obj, hashSet, c2893ak0, obj3, obj2, obj4, linkedHashSet, (String) it2.next(), false);
                        obj4 = obj4;
                    }
                    SG1 sg1 = obj4;
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        a(obj, hashSet, c2893ak0, obj3, obj2, sg1, linkedHashSet, (String) it3.next(), true);
                    }
                    int i = obj.N;
                    int i2 = obj2.N;
                    int i3 = obj3.N;
                    int i4 = sg1.N;
                    C20 c20 = new C20(linkedHashSet, i, i2, i3, i4);
                    if (i4 > 0) {
                        return c20;
                    }
                    return null;
                }
            }
        }
        return null;
    }
}
