package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: md0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5871md0 {
    public static final HashMap a;
    public static final Set b;
    public static final List c;

    static {
        HashMap hashMap = new HashMap();
        C4118fd0 c4118fd0 = new C4118fd0(new I(new String[]{"whatsapp"}, 26), "WhatsApp Images");
        Iterator it = TK.m("whatsapp", "whatsap", "watsapp", "vhatsapp", "votsap", "votsaip", "vhaatsep").iterator();
        while (it.hasNext()) {
            hashMap.put((String) it.next(), c4118fd0);
        }
        C4118fd0 c4118fd02 = new C4118fd0(new C5621ld0("download", 0, "download"), "Download");
        Iterator it2 = TK.m("download", "downloads", "downlod").iterator();
        while (it2.hasNext()) {
            hashMap.put((String) it2.next(), c4118fd02);
        }
        C4118fd0 c4118fd03 = new C4118fd0(new C5621ld0("camera", 0, "dcim/camera"), "Camera");
        Iterator it3 = TK.m("camera", "dcim", "kaimra", "kaimre").iterator();
        while (it3.hasNext()) {
            hashMap.put((String) it3.next(), c4118fd03);
        }
        C4118fd0 c4118fd04 = new C4118fd0(new I(new String[]{"screenshot"}, 26), "Screenshots");
        Iterator it4 = TK.m("screenshot", "screenshots").iterator();
        while (it4.hasNext()) {
            hashMap.put((String) it4.next(), c4118fd04);
        }
        hashMap.put("telegram", new C4118fd0(new I(new String[]{"telegram"}, 26), "Telegram"));
        C4118fd0 c4118fd05 = new C4118fd0(new I(new String[]{"instagram"}, 26), "Instagram");
        Iterator it5 = TK.m("instagram", "insta").iterator();
        while (it5.hasNext()) {
            hashMap.put((String) it5.next(), c4118fd05);
        }
        hashMap.put("snapchat", new C4118fd0(new I(new String[]{"snapchat"}, 26), "Snapchat"));
        hashMap.put("maya", new C4118fd0(new C5621ld0("", 0, "pictures/maya"), "Maya"));
        a = hashMap;
        b = AbstractC7835uU1.h("folder", "folders", "album", "wala", "wale", "wali", "waala", "waale", "waali", "vala", "vale", "vali", "me", "mein", "se", "ka", "ki", "ke", "ko", "the", "from", "in", "of", "photos", "photo", "pics", "pic", "images", "image", "gallery", "jo", "hai", "wo", "woh", "us", "is");
        c = TK.m("/storage/emulated/0/", "/sdcard/", "/storage/self/primary/", "/mnt/sdcard/", "storage/emulated/0/", "sdcard/");
    }

    public static InterfaceC5371kd0 a(ArrayList arrayList) {
        return arrayList.size() == 1 ? new C4871id0((C4369gd0) arrayList.get(0)) : new C5120jd0(SK.l0(SK.k0(arrayList, new IT(14)), 5));
    }

    public static String b(String str) {
        return AbstractC1815Rl1.l("(?<=[bcdgjkpt])h", AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC1815Rl1.l("[^a-z0-9]", str.toLowerCase(Locale.ROOT), ""), "aa", "a", false), "ee", "i", false), "oo", "u", false), "");
    }
}
