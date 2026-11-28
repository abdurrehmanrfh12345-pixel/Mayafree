package defpackage;

import androidx.security.crypto.MasterKey;
import java.io.ByteArrayOutputStream;

/* renamed from: Ei1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0452Ei1 {
    public static final int[] a;

    static {
        int[] iArr = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        for (int i = 0; i < 256; i++) {
            int i2 = i << 24;
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = Integer.MIN_VALUE & i2;
                i2 <<= 1;
                if (i4 != 0) {
                    i2 ^= 79764919;
                }
            }
            iArr[i] = i2;
        }
        a = iArr;
    }

    public static int a(byte[] bArr) {
        int i = 0;
        for (byte b : bArr) {
            i = a[((i >>> 24) ^ (b & 255)) & 255] ^ (i << 8);
        }
        return i;
    }

    public static long b(int i, byte[] bArr) {
        long j = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            j |= (bArr[i + i2] & 255) << (i2 * 8);
        }
        return j;
    }

    public static void c(ByteArrayOutputStream byteArrayOutputStream, long j) {
        for (int i = 0; i < 4; i++) {
            byteArrayOutputStream.write((int) ((j >>> (i * 8)) & 255));
        }
    }

    public static Integer d(byte[] bArr) {
        byte[] bytes = "OpusHead".getBytes(GC.b);
        int length = bArr.length - 19;
        if (length < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            int length2 = bytes.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (bArr[i + i2] != bytes[i2]) {
                    if (i == length) {
                        return null;
                    }
                    i++;
                }
            }
            int i3 = ((bArr[i + 11] & 255) << 8) | (bArr[i + 10] & 255);
            Integer valueOf = Integer.valueOf(i3);
            if (i3 < 0 || i3 >= 48001) {
                return null;
            }
            return valueOf;
        }
    }

    public static void e(byte[] bArr, long j, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) ((j >>> (i2 * 8)) & 255);
        }
    }
}
