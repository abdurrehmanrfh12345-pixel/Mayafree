package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: Pu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1642Pu0 {
    public static final C6216o02 a;
    public static final C6216o02 b;
    public static final C6216o02 c;
    public static final List d;
    public static final C6216o02 e;

    static {
        C6216o02 c6216o02 = new C6216o02(1080, 1350, "instagram_portrait", "Instagram feed (portrait 4:5)", TK.m("ig_portrait", "insta_portrait", "instagram_post", "ig_post", "insta_post", "instagram", "insta", "ig", "feed", "feed_portrait", "post"));
        a = c6216o02;
        C6216o02 c6216o022 = new C6216o02(1080, 1080, "instagram_square", "Instagram feed (square 1:1)", TK.m("ig_square", "insta_square", "square_post", "instagram_1_1"));
        C6216o02 c6216o023 = new C6216o02(1080, 566, "instagram_landscape", "Instagram feed (landscape 1.91:1)", TK.m("ig_landscape", "insta_landscape"));
        C6216o02 c6216o024 = new C6216o02(1080, 1920, "instagram_story", "Instagram story / reel cover (9:16)", TK.m("ig_story", "insta_story", "story", "reel", "instagram_reel", "ig_reel", "reel_cover", "stories"));
        b = c6216o024;
        C6216o02 c6216o025 = new C6216o02(1200, 1200, "facebook_post", "Facebook feed post (1:1)", TK.m("fb_post", "facebook", "fb"));
        C6216o02 c6216o026 = new C6216o02(1080, 1350, "facebook_portrait", "Facebook feed post (portrait 4:5)", Collections.singletonList("fb_portrait"));
        C6216o02 c6216o027 = new C6216o02(1200, 630, "facebook_link", "Facebook shared-link image (1.91:1)", TK.m("fb_link", "link_preview", "og_image", "fb_shared"));
        C6216o02 c6216o028 = new C6216o02(1080, 1920, "facebook_story", "Facebook story / reel (9:16)", TK.m("fb_story", "facebook_reel", "fb_reel"));
        C6216o02 c6216o029 = new C6216o02(1640, 856, "facebook_cover", "Facebook cover photo", TK.m("fb_cover", "cover", "cover_photo", "banner"));
        C6216o02 c6216o0210 = new C6216o02(1080, 1920, "whatsapp_status", "WhatsApp status (9:16)", TK.m("wa_status", "status_image", "whatsapp"));
        C6216o02 c6216o0211 = new C6216o02(1280, 720, "youtube_thumbnail", "YouTube thumbnail (16:9)", TK.m("yt_thumbnail", "thumbnail", "youtube", "yt"));
        C6216o02 c6216o0212 = new C6216o02(1080, 1920, "wallpaper", "Phone wallpaper (9:16)", TK.m("phone_wallpaper", "lockscreen", "background"));
        C6216o02 c6216o0213 = new C6216o02(1024, 1024, "square", "Square");
        c = c6216o0213;
        d = TK.m(c6216o02, c6216o022, c6216o023, c6216o024, c6216o025, c6216o026, c6216o027, c6216o028, c6216o029, c6216o0210, c6216o0211, c6216o0212, c6216o0213, new C6216o02(1024, 1536, "portrait", "Portrait", TK.m("vertical", "tall")), new C6216o02(1536, 1024, "landscape", "Landscape", TK.m("horizontal", "wide")));
        e = c6216o0213;
    }

    public static C1727Qp1 a(C6216o02 c6216o02) {
        int i = c6216o02.c;
        int i2 = c6216o02.d;
        int max = Math.max(i, i2);
        double d2 = max > 2048 ? 2048.0d / max : 1.0d;
        long j = 8;
        int round = (int) (Math.round((i * d2) / 8.0d) * j);
        if (round < 64) {
            round = 64;
        }
        Integer valueOf = Integer.valueOf(round);
        int round2 = (int) (Math.round((i2 * d2) / 8.0d) * j);
        return new C1727Qp1(valueOf, Integer.valueOf(round2 >= 64 ? round2 : 64));
    }

    public static String b(C6216o02 c6216o02) {
        Object obj;
        Iterator it = TK.m(new C1727Qp1("1:1", Double.valueOf(1.0d)), new C1727Qp1("3:4", Double.valueOf(0.75d)), new C1727Qp1("4:3", Double.valueOf(1.3333333333333333d)), new C1727Qp1("9:16", Double.valueOf(0.5625d)), new C1727Qp1("16:9", Double.valueOf(1.7777777777777777d))).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                double c2 = c(((Number) ((C1727Qp1) next).O).doubleValue(), c6216o02.b());
                do {
                    Object next2 = it.next();
                    double c3 = c(((Number) ((C1727Qp1) next2).O).doubleValue(), c6216o02.b());
                    if (Double.compare(c2, c3) > 0) {
                        next = next2;
                        c2 = c3;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (String) ((C1727Qp1) obj).N;
    }

    public static double c(double d2, double d3) {
        return Math.abs(Math.log(d2) - Math.log(d3));
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r11v3, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r2v14, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r2v16, types: [zy0, xy0] */
    public static C6216o02 d(String str, C6216o02 c6216o02) {
        Object obj;
        Object obj2;
        String t0 = AbstractC1564Pa2.t0(AbstractC1815Rl1.l("_+", AbstractC1815Rl1.l("[\\s\\-.:/]+", AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), "_"), "_"), '_');
        C6216o02 c6216o022 = null;
        if (t0.length() != 0) {
            List list = d;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (TX2.b(((C6216o02) obj).a, t0)) {
                    break;
                }
            }
            C6216o02 c6216o023 = (C6216o02) obj;
            if (c6216o023 != null) {
                c6216o022 = c6216o023;
            } else {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    if (((C6216o02) obj2).e.contains(t0)) {
                        break;
                    }
                }
                C6216o02 c6216o024 = (C6216o02) obj2;
                if (c6216o024 != null) {
                    c6216o022 = c6216o024;
                } else {
                    Pattern compile = Pattern.compile("^(\\d{2,5})[x*](\\d{2,5})$");
                    String s = AbstractC2396Xa2.s(t0, "_", "", false);
                    C3577dT0 a2 = YV2.a(compile.matcher(s), 0, s);
                    if (a2 != null) {
                        Integer k = AbstractC2292Wa2.k(10, (String) ((C3076bT0) a2.a()).get(1));
                        Integer k2 = AbstractC2292Wa2.k(10, (String) ((C3076bT0) a2.a()).get(2));
                        if (k != null && k2 != null && new C8704xy0(64, 4096, 1).e(k.intValue()) && new C8704xy0(64, 4096, 1).e(k2.intValue())) {
                            c6216o022 = new C6216o02(k.intValue(), k2.intValue(), "custom", "Custom " + k + "x" + k2);
                        }
                    }
                    C3577dT0 a3 = YV2.a(Pattern.compile("^(\\d{1,2})_(\\d{1,2})$").matcher(t0), 0, t0);
                    if (a3 != null) {
                        Integer k3 = AbstractC2292Wa2.k(10, (String) ((C3076bT0) a3.a()).get(1));
                        Integer k4 = AbstractC2292Wa2.k(10, (String) ((C3076bT0) a3.a()).get(2));
                        if (k3 != null && k4 != null && new C8704xy0(1, 32, 1).e(k3.intValue()) && new C8704xy0(1, 32, 1).e(k4.intValue())) {
                            int round = k3.intValue() <= k4.intValue() ? 1080 : (int) Math.round((k3.intValue() * 1080) / k4.intValue());
                            int round2 = k3.intValue() <= k4.intValue() ? (int) Math.round((k4.intValue() * 1080) / k3.intValue()) : 1080;
                            int max = Math.max(round, round2);
                            if (max > 4096) {
                                double d2 = 4096.0d / max;
                                round = (int) Math.round(round * d2);
                                if (round < 64) {
                                    round = 64;
                                }
                                int round3 = (int) Math.round(round2 * d2);
                                round2 = round3 >= 64 ? round3 : 64;
                            }
                            c6216o022 = new C6216o02(round, round2, "custom", "Custom " + k3 + ":" + k4);
                        }
                    }
                }
            }
        }
        return c6216o022 == null ? c6216o02 : c6216o022;
    }
}
