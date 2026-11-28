package defpackage;

/* renamed from: b, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC2956b {
    public static final byte[] a = "0123456789abcdef".getBytes(GC.a);

    public static final String a(C1945Ss c1945Ss, long j) {
        if (j > 0) {
            long j2 = j - 1;
            if (c1945Ss.g(j2) == 13) {
                String J = c1945Ss.J(j2, GC.a);
                c1945Ss.r(2L);
                return J;
            }
        }
        String J2 = c1945Ss.J(j, GC.a);
        c1945Ss.r(1L);
        return J2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0053, code lost:
    
        if (r19 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0055, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0056, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(C1945Ss c1945Ss, C7161rn1 c7161rn1, boolean z) {
        int i;
        int i2;
        FR1 fr1;
        byte[] bArr;
        int i3;
        FR1 fr12 = c1945Ss.N;
        int i4 = -2;
        if (fr12 != null) {
            int i5 = fr12.b;
            int i6 = fr12.c;
            byte[] bArr2 = fr12.a;
            FR1 fr13 = fr12;
            int i7 = -1;
            int i8 = 0;
            loop0: while (true) {
                int i9 = i8 + 1;
                int[] iArr = c7161rn1.O;
                int i10 = iArr[i8];
                int i11 = i8 + 2;
                int i12 = iArr[i9];
                if (i12 != -1) {
                    i7 = i12;
                }
                if (fr13 == null) {
                    break;
                }
                if (i10 >= 0) {
                    int i13 = i5 + 1;
                    int i14 = bArr2[i5] & 255;
                    int i15 = i11 + i10;
                    while (i11 != i15) {
                        if (i14 == iArr[i11]) {
                            i = iArr[i11 + i10];
                            if (i13 == i6) {
                                fr13 = fr13.f;
                                i2 = fr13.b;
                                i6 = fr13.c;
                                bArr2 = fr13.a;
                                if (fr13 == fr12) {
                                    fr13 = null;
                                }
                            } else {
                                i2 = i13;
                            }
                        } else {
                            i11++;
                        }
                    }
                    return i7;
                }
                int i16 = (i10 * (-1)) + i11;
                while (true) {
                    int i17 = i5 + 1;
                    int i18 = i11 + 1;
                    if ((bArr2[i5] & 255) != iArr[i11]) {
                        return i7;
                    }
                    boolean z2 = i18 == i16;
                    if (i17 == i6) {
                        FR1 fr14 = fr13.f;
                        i3 = fr14.b;
                        int i19 = fr14.c;
                        bArr = fr14.a;
                        if (fr14 != fr12) {
                            fr1 = fr14;
                            i6 = i19;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            i6 = i19;
                            fr1 = null;
                        }
                    } else {
                        fr1 = fr13;
                        bArr = bArr2;
                        i3 = i17;
                    }
                    if (z2) {
                        i = iArr[i18];
                        i2 = i3;
                        bArr2 = bArr;
                        fr13 = fr1;
                        break;
                    }
                    i5 = i3;
                    bArr2 = bArr;
                    fr13 = fr1;
                    i11 = i18;
                }
                if (i >= 0) {
                    return i;
                }
                i8 = -i;
                i5 = i2;
                i4 = -2;
            }
        } else {
            return z ? -2 : -1;
        }
    }
}
