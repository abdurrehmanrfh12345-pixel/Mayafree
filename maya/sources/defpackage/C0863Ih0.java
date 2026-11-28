package defpackage;

import androidx.security.crypto.MasterKey;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* renamed from: Ih0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0863Ih0 {
    public final ByteBuffer a;
    public final int b;
    public final int c;
    public final String d;
    public final int[] e;
    public final int[] f;
    public final int[] g = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public final ArrayList h;
    public final Set i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;

    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, SG1] */
    public C0863Ih0(MappedByteBuffer mappedByteBuffer) {
        int i;
        this.a = mappedByteBuffer;
        mappedByteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byte[] bArr = new byte[4];
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i2] = this.a.get(i2);
        }
        if (!new String(bArr, GC.b).equals("MTK1")) {
            throw new IllegalArgumentException("not a tokenizer.bin".toString());
        }
        ?? obj = new Object();
        obj.N = 4;
        if (a(this, obj) != 1) {
            throw new IllegalArgumentException("tokenizer.bin version".toString());
        }
        this.b = a(this, obj);
        this.c = a(this, obj);
        a(this, obj);
        a(this, obj);
        a(this, obj);
        int a = a(this, obj);
        this.e = new int[a];
        this.f = new int[a];
        for (int i3 = 0; i3 < a; i3++) {
            this.e[i3] = a(this, obj);
            this.f[i3] = a(this, obj);
        }
        for (int i4 = 0; i4 < 256; i4++) {
            this.g[i4] = a(this, obj);
        }
        int a2 = a(this, obj);
        ArrayList arrayList = new ArrayList(a2);
        for (int i5 = 0; i5 < a2; i5++) {
            int a3 = a(this, obj);
            int a4 = a(this, obj);
            byte[] bArr2 = new byte[a4];
            for (int i6 = 0; i6 < a4; i6++) {
                bArr2[i6] = this.a.get(obj.N + i6);
            }
            obj.N += a4;
            arrayList.add(new C1727Qp1(new String(bArr2, GC.a), Integer.valueOf(a3)));
        }
        this.h = arrayList;
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Character.valueOf(((String) ((C1727Qp1) it.next()).N).charAt(0)));
        }
        this.i = SK.t0(arrayList2);
        this.j = a(this, obj);
        while (true) {
            i = obj.N;
            if (i % 8 == 0) {
                break;
            } else {
                obj.N = i + 1;
            }
        }
        this.k = i;
        int i7 = this.j;
        int i8 = (i7 * 8) + i;
        this.l = i8;
        int i9 = i7 * 4;
        int i10 = i8 + i9;
        this.m = i10;
        int i11 = i9 + i10;
        if (this.a.capacity() != i11 + 32) {
            throw new IllegalArgumentException("tokenizer.bin size".toString());
        }
        byte[] bArr3 = new byte[32];
        for (int i12 = 0; i12 < 32; i12++) {
            bArr3[i12] = this.a.get(i11 + i12);
        }
        this.d = AbstractC6140ni.y(bArr3, "", null, null, C0551Fh0.P, 30);
    }

    public static final int a(C0863Ih0 c0863Ih0, SG1 sg1) {
        int i = c0863Ih0.a.getInt(sg1.N);
        sg1.N += 4;
        return i;
    }

    public static int[] c(C0863Ih0 c0863Ih0, String str) {
        c0863Ih0.getClass();
        C0655Gh0 c0655Gh0 = new C0655Gh0(0, false);
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            C1727Qp1 c1727Qp1 = null;
            if (c0863Ih0.i.contains(Character.valueOf(str.charAt(i)))) {
                Iterator it = c0863Ih0.h.iterator();
                while (it.hasNext()) {
                    C1727Qp1 c1727Qp12 = (C1727Qp1) it.next();
                    if (str.startsWith((String) c1727Qp12.N, i) && (c1727Qp1 == null || ((String) c1727Qp12.N).length() > ((String) c1727Qp1.N).length())) {
                        c1727Qp1 = c1727Qp12;
                    }
                }
            }
            if (c1727Qp1 == null) {
                i++;
            } else {
                if (i > i2) {
                    c0863Ih0.b(str.substring(i2, i), c0655Gh0);
                }
                int intValue = ((Number) c1727Qp1.O).intValue();
                int i3 = c0655Gh0.b;
                int[] iArr = c0655Gh0.a;
                if (i3 == iArr.length) {
                    c0655Gh0.a = Arrays.copyOf(iArr, i3 * 2);
                }
                int[] iArr2 = c0655Gh0.a;
                int i4 = c0655Gh0.b;
                c0655Gh0.b = i4 + 1;
                iArr2[i4] = intValue;
                i2 = ((String) c1727Qp1.N).length() + i;
                i = i2;
            }
        }
        if (i2 < str.length()) {
            c0863Ih0.b(str.substring(i2), c0655Gh0);
        }
        int min = Math.min(c0655Gh0.b, Math.max(0, 510));
        int[] iArr3 = new int[min + 2];
        iArr3[0] = c0863Ih0.b;
        System.arraycopy(c0655Gh0.a, 0, iArr3, 1, min);
        iArr3[min + 1] = c0863Ih0.c;
        return iArr3;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [Hh0, java.lang.Object] */
    public final void b(String str, C0655Gh0 c0655Gh0) {
        int i;
        int i2;
        ByteBuffer byteBuffer;
        int i3;
        int d;
        int d2;
        int d3;
        if (str.length() == 0) {
            return;
        }
        int[] iArr = new int[64];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = -1;
            if (i5 >= str.length()) {
                break;
            }
            int codePointAt = str.codePointAt(i5);
            i5 += Character.charCount(codePointAt);
            if (codePointAt == 32) {
                codePointAt = 9601;
            }
            if (55296 <= codePointAt && codePointAt < 57344) {
                codePointAt = 65533;
            }
            int[] iArr2 = this.e;
            int length = iArr2.length - 1;
            int i7 = 0;
            while (true) {
                if (i7 > length) {
                    break;
                }
                int i8 = (i7 + length) >>> 1;
                int i9 = iArr2[i8];
                if (i9 >= codePointAt) {
                    if (i9 <= codePointAt) {
                        i = this.f[i8];
                        break;
                    }
                    length = i8 - 1;
                } else {
                    i7 = i8 + 1;
                }
            }
            if (i >= 0) {
                if (i6 == iArr.length) {
                    iArr = Arrays.copyOf(iArr, i6 * 2);
                }
                iArr[i6] = i;
                i6++;
            } else {
                byte[] bytes = new String(Character.toChars(codePointAt)).getBytes(GC.a);
                int length2 = bytes.length;
                int i10 = 0;
                while (i10 < length2) {
                    int i11 = this.g[bytes[i10] & 255];
                    if (i6 == iArr.length) {
                        iArr = Arrays.copyOf(iArr, i6 * 2);
                    }
                    iArr[i6] = i11;
                    i10++;
                    i6++;
                }
            }
        }
        int[] iArr3 = new int[i6];
        for (int i12 = 0; i12 < i6; i12++) {
            iArr3[i12] = i12 - 1;
        }
        int[] iArr4 = new int[i6];
        int i13 = 0;
        while (i13 < i6) {
            int i14 = i13 + 1;
            iArr4[i13] = i14 < i6 ? i14 : -1;
            i13 = i14;
        }
        boolean[] zArr = new boolean[i6];
        int max = Math.max(16, i6);
        ?? obj = new Object();
        obj.b = new long[max];
        int i15 = i6 - 1;
        int i16 = 0;
        while (true) {
            i2 = this.l;
            byteBuffer = this.a;
            if (i16 >= i15) {
                break;
            }
            int i17 = i16 + 1;
            int d4 = d(iArr[i16], iArr[i17]);
            if (d4 >= 0) {
                obj.c(C3841eW2.e(byteBuffer.getInt((d4 * 4) + i2), i16, d4));
            }
            i16 = i17;
        }
        while (true) {
            int i18 = obj.a;
            if (i18 <= 0) {
                break;
            }
            long[] jArr = obj.b;
            long j = jArr[i4];
            int i19 = i18 - 1;
            obj.a = i19;
            if (i19 > 0) {
                jArr[i4] = jArr[i19];
                int i20 = i4;
                while (true) {
                    int i21 = i20 * 2;
                    int i22 = i21 + 1;
                    int i23 = obj.a;
                    if (i22 >= i23) {
                        break;
                    }
                    int i24 = i21 + 2;
                    if (i24 < i23) {
                        long[] jArr2 = obj.b;
                        if (jArr2[i24] < jArr2[i22]) {
                            i22 = i24;
                        }
                    }
                    long[] jArr3 = obj.b;
                    long j2 = jArr3[i20];
                    long j3 = jArr3[i22];
                    if (j2 <= j3) {
                        break;
                    }
                    jArr3[i20] = j3;
                    jArr3[i22] = j2;
                    i20 = i22;
                }
            }
            int i25 = (int) ((j >>> 20) & 8388607);
            int i26 = (int) (1048575 & j);
            if (!zArr[i25] && (i3 = iArr4[i25]) != i && (d = d(iArr[i25], iArr[i3])) >= 0) {
                int i27 = this.m;
                int i28 = i26 * 4;
                if (byteBuffer.getInt((d * 4) + i27) != byteBuffer.getInt(i28 + i27)) {
                    i4 = 0;
                    i = -1;
                } else {
                    iArr[i25] = byteBuffer.getInt(i28 + i27);
                    zArr[i3] = true;
                    int i29 = iArr4[i3];
                    iArr4[i25] = i29;
                    if (i29 != -1) {
                        iArr3[i29] = i25;
                    }
                    int i30 = iArr3[i25];
                    if (i30 >= 0 && (d3 = d(iArr[i30], iArr[i25])) >= 0) {
                        obj.c(C3841eW2.e(byteBuffer.getInt((d3 * 4) + i2), i30, d3));
                    }
                    if (i29 != -1 && (d2 = d(iArr[i25], iArr[i29])) >= 0) {
                        obj.c(C3841eW2.e(byteBuffer.getInt((d2 * 4) + i2), i25, d2));
                    }
                    i = -1;
                }
            }
            i4 = 0;
        }
        for (int i31 = 0; i31 < i6; i31++) {
            if (!zArr[i31]) {
                int i32 = iArr[i31];
                int i33 = c0655Gh0.b;
                int[] iArr5 = c0655Gh0.a;
                if (i33 == iArr5.length) {
                    c0655Gh0.a = Arrays.copyOf(iArr5, i33 * 2);
                }
                int[] iArr6 = c0655Gh0.a;
                int i34 = c0655Gh0.b;
                c0655Gh0.b = i34 + 1;
                iArr6[i34] = i32;
            }
        }
    }

    public final int d(int i, int i2) {
        long j = (i2 & 4294967295L) | (i << 32);
        int i3 = this.j - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j2 = this.a.getLong((i5 * 8) + this.k);
            if (j2 < j) {
                i4 = i5 + 1;
            } else {
                if (j2 <= j) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return -1;
    }
}
