package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public enum HX1 {
    WIFI("Wi-Fi", TK.m("use wi-fi", "use wlan", "wi-fi", "wifi", "wlan", "वाई-फाई का इस्तेमाल करें", "वाई-फाई", "वाईफाई", "ওয়াই-ফাই", "ওয়াইফাই")),
    BLUETOOTH("Bluetooth", TK.m("use bluetooth", "bluetooth", "ब्लूटूथ का इस्तेमाल करें", "ब्लूटूथ", "ব্লুটুথ")),
    MOBILE_DATA("Mobile data", TK.m("mobile data", "cellular data", "data connection", "mobile network", "mobile networks", "मोबाइल डेटा", "मोबाइल डाटा", "मोबाइल नेटवर्क", "মোবাইল ডেটা", "মোবাইল ডাটা")),
    AIRPLANE("Airplane mode", TK.m("airplane mode", "aeroplane mode", "flight mode", "airplane", "aeroplane", "हवाई जहाज मोड", "फ्लाइट मोड", "एयरप्लेन मोड", "বিমান মোড", "ফ্লাইট মোড")),
    LOCATION("Location", TK.m("use location", "location services", "location", "gps", "जगह की जानकारी का इस्तेमाल करें", "जगह की जानकारी", "लोकेशन", "स्थान", "লোকেশন", "অবস্থান")),
    NFC("NFC", TK.m("use nfc", "nfc", "एनएफसी")),
    HOTSPOT("Hotspot", TK.m("use wi-fi hotspot", "wi-fi hotspot", "wlan hotspot", "personal hotspot", "mobile hotspot", "portable hotspot", "hotspot", "वाई-फाई हॉटस्पॉट", "पर्सनल हॉटस्पॉट", "मोबाइल हॉटस्पॉट", "हॉटस्पॉट", "ওয়াই-ফাই হটস্পট", "হটস্পট")),
    DARK_MODE("Dark mode", TK.m("use dark theme", "dark theme", "dark mode", "गहरे रंग वाली थीम का इस्तेमाल करें", "गहरे रंग वाली थीम", "डार्क मोड", "डार्क थीम", "ডার্ক থিম", "ডার্ক মোড")),
    AUTO_ROTATE("Auto-rotate", TK.m("auto-rotate screen", "use auto-rotate", "auto-rotate", "auto rotate", "auto-rotation", "auto rotation", "स्क्रीन अपने-आप घुमाएं", "ऑटो-रोटेट", "অটো-রোটেট")),
    BATTERY_SAVER("Battery saver", TK.m("use battery saver", "battery saver", "power saving mode", "power saving", "power saver", "बैटरी सेवर का इस्तेमाल करें", "बैटरी सेवर", "पावर सेविंग मोड", "ব্যাটারি সেভার")),
    DND("Do not disturb", TK.m("use do not disturb", "do not disturb", "dnd", "परेशान न करें", "বিরক্ত করবে না"));

    public final String N;
    public final List O;

    HX1(String str, List list) {
        this.N = str;
        this.O = list;
    }
}
