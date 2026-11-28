package defpackage;

import java.util.List;
import java.util.Set;

/* renamed from: ee2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3873ee2 {
    public static final List a = TK.m("google", "motorola", "nothing", "hmd", "nokia", "fairphone", "sony", "lava", "micromax");
    public static final Set b = AbstractC7835uU1.h(HX1.MOBILE_DATA, HX1.HOTSPOT, HX1.AIRPLANE, HX1.DARK_MODE);
    public static final List c = TK.m("wlan", "ap", "swlan", "softap", "wifi", "wl");
    public static final List d = TK.m("rndis", "usb", "ncm", "bt", "bnep", "eth");

    public static C3623de2 a(String str) {
        return new C3623de2(2, 12, str, null, null);
    }
}
