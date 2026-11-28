package defpackage;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public abstract class FS2 {
    public static C1854Rv0 a;
    public static volatile C3452cy2 b;

    public static final int a(int i, C3370ce0 c3370ce0) {
        boolean z = c3370ce0.compareTo(C3370ce0.Q) >= 0;
        boolean a2 = C2510Yd0.a(i, 1);
        if (a2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return a2 ? 2 : 0;
    }

    public static boolean b(byte[] bArr) {
        int min = Math.min(bArr.length, 8000);
        for (int i = 0; i < min; i++) {
            if (bArr[i] == 0) {
                return false;
            }
        }
        return true;
    }

    public static String c(byte[] bArr) {
        return AbstractC6140ni.y(MessageDigest.getInstance("SHA-256").digest(bArr), "", null, null, C0551Fh0.V, 30);
    }
}
