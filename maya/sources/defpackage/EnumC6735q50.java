package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: q50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC6735q50 {
    public static final C7363sb1 S;
    public static final EnumC6735q50 T;
    public static final EnumC6735q50 U;
    public static final EnumC6735q50 V;
    public static final EnumC6735q50 W;
    public static final EnumC6735q50 X;
    public static final EnumC6735q50 Y;
    public static final EnumC6735q50 Z;
    public static final EnumC6735q50 a0;
    public static final EnumC6735q50 b0;
    public static final EnumC6735q50 c0;
    public static final EnumC6735q50 d0;
    public static final EnumC6735q50 e0;
    public static final EnumC6735q50 f0;
    public static final EnumC6735q50 g0;
    public static final EnumC6735q50 h0;
    public static final EnumC6735q50 i0;
    public static final EnumC6735q50 j0;
    public static final EnumC6735q50 k0;
    public static final EnumC6735q50 l0;
    public static final /* synthetic */ EnumC6735q50[] m0;
    public static final /* synthetic */ C2980b50 n0;
    public final String N;
    public final String O;
    public final EnumC6485p50 P;
    public final boolean Q;
    public final List R;

    static {
        EnumC6485p50 enumC6485p50 = EnumC6485p50.N;
        EnumC6735q50 enumC6735q50 = new EnumC6735q50("POWER_CONNECTED", 0, "power_connected", "Charger plugged in", enumC6485p50, true, TK.m("charging", "charger", "charge", "power", "battery"));
        T = enumC6735q50;
        EnumC6735q50 enumC6735q502 = new EnumC6735q50("POWER_DISCONNECTED", 1, "power_disconnected", "Charger unplugged", enumC6485p50, true, TK.m("charging", "charger", "charge", "power", "battery", "unplug", "nikal"));
        U = enumC6735q502;
        EnumC6735q50 enumC6735q503 = new EnumC6735q50("BATTERY_FULL", 2, "battery_full", "Battery full", enumC6485p50, true, TK.m("battery", "full", "charge", "charging", "100"));
        V = enumC6735q503;
        EnumC6735q50 enumC6735q504 = new EnumC6735q50("BATTERY_LOW", 3, "battery_low", "Battery low (20%)", enumC6485p50, true, TK.m("battery", "low", "kam", "khatam"));
        W = enumC6735q504;
        EnumC6735q50 enumC6735q505 = new EnumC6735q50("BATTERY_CRITICAL", 4, "battery_critical", "Battery critical (10%)", enumC6485p50, true, TK.m("battery", "critical", "low", "khatam"));
        X = enumC6735q505;
        EnumC6735q50 enumC6735q506 = new EnumC6735q50("POWER_SAVE_ON", 5, "power_save_on", "Battery saver on", enumC6485p50, false, TK.m("saver", "power", "battery", "saving"));
        Y = enumC6735q506;
        EnumC6735q50 enumC6735q507 = new EnumC6735q50("POWER_SAVE_OFF", 6, "power_save_off", "Battery saver off", enumC6485p50, false, TK.m("saver", "power", "battery", "saving"));
        Z = enumC6735q507;
        EnumC6485p50 enumC6485p502 = EnumC6485p50.O;
        EnumC6735q50 enumC6735q508 = new EnumC6735q50("HEADSET_IN", 7, "headset_in", "Headphones plugged in", enumC6485p502, true, TK.m("headphone", "headphones", "headset", "earphone", "wire", "aux"));
        a0 = enumC6735q508;
        EnumC6735q50 enumC6735q509 = new EnumC6735q50("HEADSET_OUT", 8, "headset_out", "Headphones unplugged", enumC6485p502, true, TK.m("headphone", "headphones", "headset", "earphone", "wire", "aux"));
        b0 = enumC6735q509;
        EnumC6735q50 enumC6735q5010 = new EnumC6735q50("BLUETOOTH_CONNECTED", 9, "bt_connected", "Bluetooth device connected", enumC6485p502, true, TK.m("bluetooth", "bt", "speaker", "buds", "earbuds", "airpods"));
        c0 = enumC6735q5010;
        EnumC6735q50 enumC6735q5011 = new EnumC6735q50("BLUETOOTH_DISCONNECTED", 10, "bt_disconnected", "Bluetooth device disconnected", enumC6485p502, true, TK.m("bluetooth", "bt", "speaker", "buds", "earbuds", "airpods"));
        d0 = enumC6735q5011;
        EnumC6485p50 enumC6485p503 = EnumC6485p50.P;
        EnumC6735q50 enumC6735q5012 = new EnumC6735q50("WIFI_CONNECTED", 11, "wifi_connected", "Wi-Fi connected", enumC6485p503, false, TK.m("wifi", "internet", "net", "network"));
        e0 = enumC6735q5012;
        EnumC6735q50 enumC6735q5013 = new EnumC6735q50("WIFI_LOST", 12, "wifi_lost", "Wi-Fi lost", enumC6485p503, false, TK.m("wifi", "internet", "net", "network"));
        f0 = enumC6735q5013;
        EnumC6735q50 enumC6735q5014 = new EnumC6735q50("AIRPLANE_ON", 13, "airplane_on", "Airplane mode on", enumC6485p503, true, TK.m("airplane", "flight", "aeroplane", "hawai"));
        g0 = enumC6735q5014;
        EnumC6735q50 enumC6735q5015 = new EnumC6735q50("AIRPLANE_OFF", 14, "airplane_off", "Airplane mode off", enumC6485p503, true, TK.m("airplane", "flight", "aeroplane", "hawai"));
        h0 = enumC6735q5015;
        EnumC6485p50 enumC6485p504 = EnumC6485p50.Q;
        EnumC6735q50 enumC6735q5016 = new EnumC6735q50("SILENT_ON", 15, "silent_on", "Phone put on silent", enumC6485p504, false, TK.m("silent", "ringer", "vibrate", "chup", "awaaz"));
        i0 = enumC6735q5016;
        EnumC6735q50 enumC6735q5017 = new EnumC6735q50("SILENT_OFF", 16, "silent_off", "Ringer back on", enumC6485p504, false, TK.m("silent", "ringer", "vibrate", "chup", "awaaz"));
        j0 = enumC6735q5017;
        EnumC6735q50 enumC6735q5018 = new EnumC6735q50("APP_INSTALLED", 17, "app_installed", "App installed", enumC6485p504, true, TK.m("app", "install", "apps", "application"));
        k0 = enumC6735q5018;
        EnumC6735q50 enumC6735q5019 = new EnumC6735q50("APP_REMOVED", 18, "app_removed", "App uninstalled", enumC6485p504, true, TK.m("app", "uninstall", "remove", "apps", "application", "hatana"));
        l0 = enumC6735q5019;
        EnumC6735q50[] enumC6735q50Arr = {enumC6735q50, enumC6735q502, enumC6735q503, enumC6735q504, enumC6735q505, enumC6735q506, enumC6735q507, enumC6735q508, enumC6735q509, enumC6735q5010, enumC6735q5011, enumC6735q5012, enumC6735q5013, enumC6735q5014, enumC6735q5015, enumC6735q5016, enumC6735q5017, enumC6735q5018, enumC6735q5019};
        m0 = enumC6735q50Arr;
        n0 = new C2980b50(enumC6735q50Arr);
        S = new C7363sb1(27, (byte) 0);
    }

    public EnumC6735q50(String str, int i, String str2, String str3, EnumC6485p50 enumC6485p50, boolean z, List list) {
        this.N = str2;
        this.O = str3;
        this.P = enumC6485p50;
        this.Q = z;
        this.R = list;
    }

    public static EnumC6735q50 valueOf(String str) {
        return (EnumC6735q50) Enum.valueOf(EnumC6735q50.class, str);
    }

    public static EnumC6735q50[] values() {
        return (EnumC6735q50[]) m0.clone();
    }
}
