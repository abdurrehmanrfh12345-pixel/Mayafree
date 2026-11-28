package defpackage;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: nV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6089nV0 {
    public static final C6089nV0 a = new Object();
    public static final UUID b = UUID.fromString("4d415941-484f-4d45-0001-000000000001");
    public static final UUID c = UUID.fromString("4d415941-484f-4d45-0001-000000000002");
    public static final UUID d = UUID.fromString("4d415941-484f-4d45-0001-000000000003");
    public static final UUID e = UUID.fromString("4d415941-484f-4d45-0001-000000000004");
    public static final UUID f = UUID.fromString("4d415941-484f-4d45-0001-000000000005");
    public static final UUID g = UUID.fromString("4d415941-484f-4d45-0001-000000000006");
    public static final UUID h = UUID.fromString("4d415941-484f-4d45-0001-000000000007");
    public static final UUID i = UUID.fromString("4d415941-484f-4d45-0001-000000000008");
    public static final UUID j = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    public static final byte[] k;
    public static final byte[] l;
    public static final C6534pH1 m;
    public static final C6534pH1 n;

    /* JADX WARN: Type inference failed for: r0v0, types: [nV0, java.lang.Object] */
    static {
        Charset charset = GC.b;
        k = "MAYA-OK".getBytes(charset);
        l = "MAYA-KEY".getBytes(charset);
        m = new C6534pH1("^[0-9a-f]{32}$");
        n = new C6534pH1("^[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){5}$");
    }

    public static String a(String str) {
        String upperCase = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
        if (n.e(upperCase)) {
            return upperCase;
        }
        return null;
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
            return mac.doFinal(bArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Integer c(String str, String str2) {
        String str3;
        C3577dT0 a2 = YV2.a(Pattern.compile("\"" + Pattern.quote(str2) + "\"\\s*:\\s*(\\d+)").matcher(str), 0, str);
        if (a2 == null || (str3 = (String) ((C3076bT0) a2.a()).get(1)) == null) {
            return null;
        }
        return AbstractC2292Wa2.k(10, str3);
    }

    public static C5839mV0 d(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return null;
        }
        byte b2 = bArr[1];
        return new C5839mV0(bArr[0] & 255, (b2 & 1) != 0, (b2 & 2) != 0, (b2 & 4) != 0, (b2 & 8) != 0, (b2 & 16) != 0);
    }

    public static String e(String str, String str2) {
        C3577dT0 a2 = YV2.a(Pattern.compile("\"" + Pattern.quote(str2) + "\"\\s*:\\s*\"([^\"]*)\"").matcher(str), 0, str);
        if (a2 != null) {
            return (String) ((C3076bT0) a2.a()).get(1);
        }
        return null;
    }
}
