package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: Ih, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0862Ih {
    public static final Map a = CP0.f(new C1727Qp1("yt music", Collections.singletonList("com.google.android.apps.youtube.music")), new C1727Qp1("youtube music", Collections.singletonList("com.google.android.apps.youtube.music")), new C1727Qp1("ytmusic", Collections.singletonList("com.google.android.apps.youtube.music")), new C1727Qp1("youtube", Collections.singletonList("com.google.android.youtube")), new C1727Qp1("yt", Collections.singletonList("com.google.android.youtube")), new C1727Qp1("spotify", Collections.singletonList("com.spotify.music")), new C1727Qp1("gaana", Collections.singletonList("com.gaana")), new C1727Qp1("jiosaavn", Collections.singletonList("com.jio.media.jiobeats")), new C1727Qp1("saavn", Collections.singletonList("com.jio.media.jiobeats")), new C1727Qp1("wynk", Collections.singletonList("com.bsbportal.music")), new C1727Qp1("amazon music", Collections.singletonList("com.amazon.mp3")), new C1727Qp1("whatsapp", TK.m("com.whatsapp", "com.whatsapp.w4b")), new C1727Qp1("whats app", TK.m("com.whatsapp", "com.whatsapp.w4b")), new C1727Qp1("whatsapp business", TK.m("com.whatsapp.w4b", "com.whatsapp")), new C1727Qp1("business whatsapp", TK.m("com.whatsapp.w4b", "com.whatsapp")), new C1727Qp1("wa business", TK.m("com.whatsapp.w4b", "com.whatsapp")), new C1727Qp1("instagram", Collections.singletonList("com.instagram.android")), new C1727Qp1("insta", Collections.singletonList("com.instagram.android")), new C1727Qp1("facebook", Collections.singletonList("com.facebook.katana")), new C1727Qp1("fb", Collections.singletonList("com.facebook.katana")), new C1727Qp1("messenger", Collections.singletonList("com.facebook.orca")), new C1727Qp1("telegram", Collections.singletonList("org.telegram.messenger")), new C1727Qp1("snapchat", Collections.singletonList("com.snapchat.android")), new C1727Qp1("twitter", Collections.singletonList("com.twitter.android")), new C1727Qp1("x", Collections.singletonList("com.twitter.android")), new C1727Qp1("chrome", Collections.singletonList("com.android.chrome")), new C1727Qp1("maps", Collections.singletonList("com.google.android.apps.maps")), new C1727Qp1("google maps", Collections.singletonList("com.google.android.apps.maps")), new C1727Qp1("gmail", Collections.singletonList("com.google.android.gm")), new C1727Qp1("play store", Collections.singletonList("com.android.vending")), new C1727Qp1("netflix", Collections.singletonList("com.netflix.mediaclient")), new C1727Qp1("hotstar", TK.m("in.startv.hotstar", "in.startv.hotstar.dplus")), new C1727Qp1("prime video", Collections.singletonList("com.amazon.avod.thirdpartyclient")), new C1727Qp1("paytm", Collections.singletonList("net.one97.paytm")), new C1727Qp1("phonepe", Collections.singletonList("com.phonepe.app")), new C1727Qp1("gpay", Collections.singletonList("com.google.android.apps.nbu.paisa.user")), new C1727Qp1("google pay", Collections.singletonList("com.google.android.apps.nbu.paisa.user")), new C1727Qp1("google play store", Collections.singletonList("com.android.vending")), new C1727Qp1("google play", Collections.singletonList("com.android.vending")), new C1727Qp1("playstore", Collections.singletonList("com.android.vending")), new C1727Qp1("google chrome", Collections.singletonList("com.android.chrome")), new C1727Qp1("google photos", Collections.singletonList("com.google.android.apps.photos")), new C1727Qp1("google drive", Collections.singletonList("com.google.android.apps.docs")), new C1727Qp1("google", Collections.singletonList("com.google.android.googlequicksearchbox")));
    public static final C7314sP0 b;
    public static final Set c;
    public static final C6534pH1 d;

    static {
        C7314sP0 c7314sP0 = new C7314sP0();
        Iterator it = TK.m("gallery", "gallary", "galery", "gallerry", "photos", "photo", "photoes", "photo gallery", "gallery app", "photo app", "album", "albums", "images", "image gallery", "pictures", "picture gallery", "photu", "photos app").iterator();
        while (it.hasNext()) {
            c7314sP0.put((String) it.next(), EnumC1277Mh.N);
        }
        Iterator it2 = TK.m("camera", "kamera", "camera app", "kaimra").iterator();
        while (it2.hasNext()) {
            c7314sP0.put((String) it2.next(), EnumC1277Mh.O);
        }
        Iterator it3 = TK.m("settings", "setting", "settings app", "phone settings", "system settings", "mobile settings", "sattings", "setings").iterator();
        while (it3.hasNext()) {
            c7314sP0.put((String) it3.next(), EnumC1277Mh.P);
        }
        Iterator it4 = TK.m("phone", "dialer", "dialler", "phone app", "dial pad", "dialpad", "keypad", "call app", "phone dialer", "caller").iterator();
        while (it4.hasNext()) {
            c7314sP0.put((String) it4.next(), EnumC1277Mh.Q);
        }
        Iterator it5 = TK.m("contacts", "contact", "contacts app", "contact app", "phonebook", "phone book", "address book").iterator();
        while (it5.hasNext()) {
            c7314sP0.put((String) it5.next(), EnumC1277Mh.R);
        }
        Iterator it6 = TK.m("messages", "message", "messages app", "message app", "sms", "sms app", "messaging", "text messages", "texts").iterator();
        while (it6.hasNext()) {
            c7314sP0.put((String) it6.next(), EnumC1277Mh.S);
        }
        Iterator it7 = TK.m("browser", "web browser", "internet browser", "internet").iterator();
        while (it7.hasNext()) {
            c7314sP0.put((String) it7.next(), EnumC1277Mh.T);
        }
        Iterator it8 = TK.m("clock", "alarm", "alarms", "alarm clock", "timer", "stopwatch").iterator();
        while (it8.hasNext()) {
            c7314sP0.put((String) it8.next(), EnumC1277Mh.U);
        }
        Iterator it9 = TK.m("email", "e mail", "mail", "email app", "mail app").iterator();
        while (it9.hasNext()) {
            c7314sP0.put((String) it9.next(), EnumC1277Mh.V);
        }
        Iterator it10 = TK.m("calendar", "calender", "calendar app").iterator();
        while (it10.hasNext()) {
            c7314sP0.put((String) it10.next(), EnumC1277Mh.W);
        }
        b = c7314sP0.b();
        c = AbstractC7835uU1.h("app", "apps", "application", "wala", "wali", "waala", "waali", "khol", "kholo", "kholna", "open", "the", "my", "mera", "meri", "vo", "wo", "ye");
        d = new C6534pH1("\\s+");
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (!Character.isLetterOrDigit(charAt)) {
                charAt = ' ';
            }
            sb.append(charAt);
        }
        return d.g(AbstractC4244g8.l(sb), " ");
    }

    public static C7420sp2 b(C9127zf c9127zf, String str) {
        boolean z = false;
        String a2 = a(c9127zf.b);
        List d0 = AbstractC1564Pa2.d0(a2, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        Integer valueOf = Integer.valueOf(arrayList.size());
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (TX2.b(str2, str) || (str.length() >= 3 && AbstractC2396Xa2.u(str2, str, false))) {
                    z = true;
                    break;
                }
            }
        }
        return new C7420sp2(valueOf, Boolean.valueOf(z), Integer.valueOf(a2.length()));
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x031b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02fe A[LOOP:12: B:181:0x02d6->B:191:0x02fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02fc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC0550Fh c(String str, List list, LinkedHashMap linkedHashMap) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        C9127zf c9127zf;
        C9127zf c9127zf2;
        int i3 = 10;
        String a2 = a(str);
        if (a2.length() == 0) {
            return new C0446Eh(H30.N);
        }
        int e = CP0.e(UK.t(list, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(e);
        for (Object obj : list) {
            linkedHashMap2.put(((C9127zf) obj).a, obj);
        }
        String str2 = (String) linkedHashMap.get(a2);
        if (str2 != null && (c9127zf2 = (C9127zf) linkedHashMap2.get(str2)) != null) {
            return new C0238Ch(c9127zf2, EnumC0342Dh.N);
        }
        List list2 = (List) a.get(a2);
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C9127zf c9127zf3 = (C9127zf) linkedHashMap2.get((String) it.next());
                if (c9127zf3 != null) {
                    return new C0238Ch(c9127zf3, EnumC0342Dh.O);
                }
            }
        }
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        char c2 = ' ';
        if (AbstractC1564Pa2.y(obj2, '.') && !AbstractC1564Pa2.y(obj2, ' ') && obj2.length() > 3 && (c9127zf = (C9127zf) linkedHashMap2.get(AbstractC1564Pa2.s0(str).toString())) != null) {
            return new C0238Ch(c9127zf, EnumC0342Dh.P);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (a(((C9127zf) obj3).b).equals(a2)) {
                arrayList.add(obj3);
            }
        }
        if (arrayList.size() == 1) {
            return new C0238Ch((C9127zf) arrayList.get(0), EnumC0342Dh.Q);
        }
        if (arrayList.size() > 1) {
            return new C0134Bh(SK.l0(arrayList, 4));
        }
        int i4 = 6;
        List d0 = AbstractC1564Pa2.d0(a2, new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : d0) {
            if (!AbstractC2396Xa2.p((String) obj4)) {
                arrayList2.add(obj4);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : list) {
            List d02 = AbstractC1564Pa2.d0(a(((C9127zf) obj5).b), new char[]{' '}, 0, 6);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj6 : d02) {
                if (!AbstractC2396Xa2.p((String) obj6)) {
                    arrayList4.add(obj6);
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str3 = (String) it2.next();
                    if (arrayList4.isEmpty()) {
                        break;
                    }
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        if (AbstractC2396Xa2.u((String) it3.next(), str3, false)) {
                            break;
                        }
                    }
                }
            }
            arrayList3.add(obj5);
        }
        int size = arrayList3.size();
        EnumC0342Dh enumC0342Dh = EnumC0342Dh.R;
        if (size == 1) {
            return new C0238Ch((C9127zf) arrayList3.get(0), enumC0342Dh);
        }
        if (arrayList3.size() > 1) {
            List k0 = SK.k0(arrayList3, new C6108na(i3));
            int length = a(((C9127zf) k0.get(0)).b).length();
            if (k0.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it4 = k0.iterator();
                i2 = 0;
                while (it4.hasNext()) {
                    if (a(((C9127zf) it4.next()).b).length() == length && (i2 = i2 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            return i2 == 1 ? new C0238Ch((C9127zf) k0.get(0), enumC0342Dh) : new C0134Bh(SK.l0(k0, 4));
        }
        if (arrayList2.size() >= 2) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj7 : list) {
                List d03 = AbstractC1564Pa2.d0(a(((C9127zf) obj7).b), new char[]{c2}, 0, i4);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj8 : d03) {
                    if (!AbstractC2396Xa2.p((String) obj8)) {
                        arrayList6.add(obj8);
                    }
                }
                if (!arrayList6.isEmpty()) {
                    if (!arrayList6.isEmpty()) {
                        Iterator it5 = arrayList6.iterator();
                        while (it5.hasNext()) {
                            if (((String) it5.next()).length() >= 3) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (z2) {
                        if (!arrayList6.isEmpty()) {
                            Iterator it6 = arrayList6.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    z3 = true;
                                    break;
                                }
                                String str4 = (String) it6.next();
                                if (!arrayList2.isEmpty()) {
                                    Iterator it7 = arrayList2.iterator();
                                    while (true) {
                                        if (!it7.hasNext()) {
                                            z4 = false;
                                            break;
                                        }
                                        String str5 = (String) it7.next();
                                        if (!TX2.b(str4, str5) && (str5.length() < 3 || !AbstractC2396Xa2.u(str4, str5, false))) {
                                            z5 = false;
                                            if (!z5) {
                                                z4 = true;
                                                break;
                                            }
                                        }
                                        z5 = true;
                                        if (!z5) {
                                        }
                                    }
                                } else {
                                    z4 = false;
                                }
                                if (!z4) {
                                    z3 = false;
                                    break;
                                }
                            }
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            z = true;
                            if (z) {
                                arrayList5.add(obj7);
                            }
                            i4 = 6;
                            c2 = ' ';
                        }
                        z = false;
                        if (z) {
                        }
                        i4 = 6;
                        c2 = ' ';
                    }
                }
                z = false;
                if (z) {
                }
                i4 = 6;
                c2 = ' ';
            }
            if (!arrayList5.isEmpty()) {
                String str6 = (String) SK.S(arrayList2);
                List k02 = SK.k0(arrayList5, new C0758Hh(new C0758Hh(new C0654Gh(str6, 0), str6, 1), str6, 0));
                C7420sp2 b2 = b((C9127zf) k02.get(0), str6);
                if (k02.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it8 = k02.iterator();
                    i = 0;
                    while (it8.hasNext()) {
                        if (b((C9127zf) it8.next(), str6).equals(b2) && (i = i + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                return i == 1 ? new C0238Ch((C9127zf) k02.get(0), EnumC0342Dh.S) : new C0134Bh(SK.l0(k02, 4));
            }
        }
        List k = AbstractC8824yR2.k(a2, list, 0.4f, C2085Ub.a0);
        ArrayList arrayList7 = new ArrayList();
        for (Object obj9 : k) {
            if (((Number) ((C1727Qp1) obj9).O).floatValue() >= 0.62f) {
                arrayList7.add(obj9);
            }
        }
        if (arrayList7.isEmpty()) {
            List l0 = SK.l0(k, 4);
            ArrayList arrayList8 = new ArrayList(UK.t(l0, 10));
            Iterator it9 = l0.iterator();
            while (it9.hasNext()) {
                arrayList8.add((C9127zf) ((C1727Qp1) it9.next()).N);
            }
            return new C0446Eh(arrayList8);
        }
        int size2 = arrayList7.size();
        EnumC0342Dh enumC0342Dh2 = EnumC0342Dh.U;
        if (size2 != 1 && ((Number) ((C1727Qp1) arrayList7.get(0)).O).floatValue() - ((Number) ((C1727Qp1) arrayList7.get(1)).O).floatValue() < 0.08f) {
            List l02 = SK.l0(arrayList7, 4);
            ArrayList arrayList9 = new ArrayList(UK.t(l02, 10));
            Iterator it10 = l02.iterator();
            while (it10.hasNext()) {
                arrayList9.add((C9127zf) ((C1727Qp1) it10.next()).N);
            }
            return new C0134Bh(arrayList9);
        }
        return new C0238Ch((C9127zf) ((C1727Qp1) arrayList7.get(0)).N, enumC0342Dh2);
    }

    public static Set d(LinkedHashMap linkedHashMap, List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((C9127zf) it.next()).a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!hashSet.contains((String) entry.getValue())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return SK.t0(linkedHashMap2.keySet());
    }
}
