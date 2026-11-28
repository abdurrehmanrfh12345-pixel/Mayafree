package defpackage;

import java.util.Arrays;

/* renamed from: De1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0332De1 {
    public static final C0779Hm0 f = new Object();
    public final long[] a;
    public final int[] b;
    public final boolean[] c;
    public final int d;
    public final C0779Hm0 e;

    public C0332De1(long[] jArr, int[] iArr, boolean[] zArr, int i, C0779Hm0 c0779Hm0) {
        this.a = jArr;
        this.b = iArr;
        this.c = zArr;
        this.d = i;
        this.e = c0779Hm0;
    }

    public final int a(int i, String str) {
        if (i < 0) {
            return -1;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            int binarySearch = Arrays.binarySearch(this.a, (i << 16) | str.charAt(i2));
            if (binarySearch < 0) {
                return -1;
            }
            i = this.b[binarySearch];
        }
        return i;
    }
}
