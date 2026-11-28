package defpackage;

import android.util.Base64;
import java.net.URI;

/* renamed from: Ko0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1099Ko0 {
    public static final int[] a = {92, 46, 167, 19, 96, 248, 137, 75, 210, 55, 30, 197, 170, 6, 113, 233};
    public static final C0021Ae2 b = new C0021Ae2(C1378Ng0.r0);
    public static final C0021Ae2 c = new C0021Ae2(C1378Ng0.s0);
    public static final C0021Ae2 d = new C0021Ae2(C0995Jo0.P);

    public static final String a(String str) {
        Object rk1;
        if (str.length() == 0) {
            return "";
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            int length = decode.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) ((decode[i] & 255) ^ a[i % 16]);
            }
            rk1 = new String(bArr, GC.a);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? "" : rk1);
    }

    public static boolean b(String str) {
        Object rk1;
        if (((String) b.getValue()).length() == 0 && ((String) c.getValue()).length() == 0 && ((String) d.getValue()).length() == 0) {
            return true;
        }
        try {
            rk1 = new URI(str).getHost();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str2 = (String) rk1;
        if (str2 == null) {
            str2 = "";
        }
        C0021Ae2 c0021Ae2 = b;
        if (((String) c0021Ae2.getValue()).length() > 0 && str2.equalsIgnoreCase((String) c0021Ae2.getValue())) {
            return true;
        }
        C0021Ae2 c0021Ae22 = c;
        if (((String) c0021Ae22.getValue()).length() > 0 && str2.equalsIgnoreCase((String) c0021Ae22.getValue())) {
            return true;
        }
        C0021Ae2 c0021Ae23 = d;
        if (((String) c0021Ae23.getValue()).length() > 0 && str2.equalsIgnoreCase((String) c0021Ae23.getValue())) {
            return true;
        }
        int[] iArr = C0723Gy0.a;
        C0723Gy0.c = true;
        return false;
    }
}
