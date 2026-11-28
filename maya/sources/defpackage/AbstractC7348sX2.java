package defpackage;

import java.io.IOException;

/* renamed from: sX2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7348sX2 {
    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static void b(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (!f(b2)) {
            if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !f(b3) && !f(b4)) {
                int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw new IOException("Protocol message had invalid UTF-8.");
    }

    public static void c(byte b, byte b2, byte b3, char[] cArr, int i) {
        if (!f(b2)) {
            if (b == -32) {
                if (b2 >= -96) {
                    b = -32;
                }
            }
            if (b == -19) {
                if (b2 < -96) {
                    b = -19;
                }
            }
            if (!f(b3)) {
                cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                return;
            }
        }
        throw new IOException("Protocol message had invalid UTF-8.");
    }

    public static void d(byte b, byte b2, char[] cArr, int i) {
        if (b < -62 || f(b2)) {
            throw new IOException("Protocol message had invalid UTF-8.");
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    public static /* bridge */ /* synthetic */ boolean e(byte b) {
        return b >= 0;
    }

    public static boolean f(byte b) {
        return b > -65;
    }
}
