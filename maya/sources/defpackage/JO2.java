package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public abstract class JO2 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static final long a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i + ", end: " + i2 + ']').toString());
        }
        if (i2 >= 0) {
            long j = (i2 & 4294967295L) | (i << 32);
            int i3 = C4904il2.c;
            return j;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i + ", end: " + i2 + ']').toString());
    }

    public static void b(C3642dj1 c3642dj1, InterfaceC9036zI0 interfaceC9036zI0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        X70 x70 = new X70(interfaceC0543Ff0, true);
        if (interfaceC9036zI0 != null) {
            c3642dj1.a(interfaceC9036zI0, x70);
        } else {
            c3642dj1.b(x70);
        }
    }

    public static final long c(int i, long j) {
        int i2 = C4904il2.c;
        int i3 = (int) (j >> 32);
        int l = BU2.l(i3, 0, i);
        int i4 = (int) (4294967295L & j);
        int l2 = BU2.l(i4, 0, i);
        return (l == i3 && l2 == i4) ? j : a(l, l2);
    }

    public static byte[] d(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static byte[] e(OX[] oxArr, byte[] bArr) {
        int i = 0;
        for (OX ox : oxArr) {
            i += ((((ox.g * 2) + 7) & (-8)) / 8) + (ox.e * 2) + f(ox.a, ox.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + ox.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, MO2.c)) {
            for (OX ox2 : oxArr) {
                q(byteArrayOutputStream, ox2, f(ox2.a, ox2.b, bArr));
                s(byteArrayOutputStream, ox2);
                int[] iArr = ox2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    u(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                r(byteArrayOutputStream, ox2);
            }
        } else {
            for (OX ox3 : oxArr) {
                q(byteArrayOutputStream, ox3, f(ox3.a, ox3.b, bArr));
            }
            for (OX ox4 : oxArr) {
                s(byteArrayOutputStream, ox4);
                int[] iArr2 = ox4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    u(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                r(byteArrayOutputStream, ox4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String f(String str, String str2, byte[] bArr) {
        byte[] bArr2 = MO2.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = MO2.d;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return "!".equals(str3) ? str2.replace(":", "!") : ":".equals(str3) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return AbstractC6454oy.g(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static byte[] g(InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read < 0) {
                throw new IllegalStateException(AbstractC4244g8.j("Not enough bytes to read: ", i));
            }
            i2 += read;
        }
        return bArr;
    }

    public static int[] h(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) n(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] i(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int i4 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i4 += inflater.inflate(bArr, i4, i2 - i4);
                    i3 += read;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } finally {
            inflater.end();
        }
    }

    public static OX[] j(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, OX[] oxArr) {
        byte[] bArr3 = MO2.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, MO2.g)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int n = (int) n(fileInputStream, 2);
            byte[] i = i(fileInputStream, (int) n(fileInputStream, 4), (int) n(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(i);
            try {
                OX[] l = l(byteArrayInputStream, bArr2, n, oxArr);
                byteArrayInputStream.close();
                return l;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(MO2.a, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int n2 = (int) n(fileInputStream, 1);
        byte[] i2 = i(fileInputStream, (int) n(fileInputStream, 4), (int) n(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(i2);
        try {
            OX[] k = k(byteArrayInputStream2, n2, oxArr);
            byteArrayInputStream2.close();
            return k;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static OX[] k(ByteArrayInputStream byteArrayInputStream, int i, OX[] oxArr) {
        if (byteArrayInputStream.available() == 0) {
            return new OX[0];
        }
        if (i != oxArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int n = (int) n(byteArrayInputStream, 2);
            iArr[i2] = (int) n(byteArrayInputStream, 2);
            strArr[i2] = new String(g(byteArrayInputStream, n), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            OX ox = oxArr[i3];
            if (!ox.b.equals(strArr[i3])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            ox.e = i4;
            ox.h = h(byteArrayInputStream, i4);
        }
        return oxArr;
    }

    public static OX[] l(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, OX[] oxArr) {
        if (byteArrayInputStream.available() == 0) {
            return new OX[0];
        }
        if (i != oxArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            n(byteArrayInputStream, 2);
            String str = new String(g(byteArrayInputStream, (int) n(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long n = n(byteArrayInputStream, 4);
            int n2 = (int) n(byteArrayInputStream, 2);
            OX ox = null;
            if (oxArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i3 = 0;
                while (true) {
                    if (i3 >= oxArr.length) {
                        break;
                    }
                    if (oxArr[i3].b.equals(substring)) {
                        ox = oxArr[i3];
                        break;
                    }
                    i3++;
                }
            }
            if (ox == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            ox.d = n;
            int[] h = h(byteArrayInputStream, n2);
            if (Arrays.equals(bArr, MO2.e)) {
                ox.e = n2;
                ox.h = h;
            }
        }
        return oxArr;
    }

    public static OX[] m(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, MO2.b)) {
            throw new IllegalStateException("Unsupported version");
        }
        int n = (int) n(fileInputStream, 1);
        byte[] i = i(fileInputStream, (int) n(fileInputStream, 4), (int) n(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(i);
        try {
            OX[] o = o(byteArrayInputStream, str, n);
            byteArrayInputStream.close();
            return o;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long n(InputStream inputStream, int i) {
        byte[] g = g(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (g[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    public static OX[] o(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new OX[0];
        }
        OX[] oxArr = new OX[i];
        for (int i2 = 0; i2 < i; i2++) {
            int n = (int) n(byteArrayInputStream, 2);
            int n2 = (int) n(byteArrayInputStream, 2);
            oxArr[i2] = new OX(str, new String(g(byteArrayInputStream, n), StandardCharsets.UTF_8), n(byteArrayInputStream, 4), n2, (int) n(byteArrayInputStream, 4), (int) n(byteArrayInputStream, 4), new int[n2], new TreeMap());
        }
        for (int i3 = 0; i3 < i; i3++) {
            OX ox = oxArr[i3];
            int available = byteArrayInputStream.available() - ox.f;
            int i4 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = ox.i;
                if (available2 <= available) {
                    break;
                }
                i4 += (int) n(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i4), 1);
                for (int n3 = (int) n(byteArrayInputStream, 2); n3 > 0; n3--) {
                    n(byteArrayInputStream, 2);
                    int n4 = (int) n(byteArrayInputStream, 1);
                    if (n4 != 6 && n4 != 7) {
                        while (n4 > 0) {
                            n(byteArrayInputStream, 1);
                            for (int n5 = (int) n(byteArrayInputStream, 1); n5 > 0; n5--) {
                                n(byteArrayInputStream, 2);
                            }
                            n4--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != available) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            ox.h = h(byteArrayInputStream, ox.e);
            int i5 = ox.g;
            BitSet valueOf = BitSet.valueOf(g(byteArrayInputStream, (((i5 * 2) + 7) & (-8)) / 8));
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = valueOf.get(i6) ? 2 : 0;
                if (valueOf.get(i6 + i5)) {
                    i7 |= 4;
                }
                if (i7 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i6));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i6), Integer.valueOf(i7 | num.intValue()));
                }
            }
        }
        return oxArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean p(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, OX[] oxArr) {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = MO2.a;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = MO2.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] e = e(oxArr, bArr3);
                t(byteArrayOutputStream, oxArr.length, 1);
                t(byteArrayOutputStream, e.length, 4);
                byte[] d = d(e);
                t(byteArrayOutputStream, d.length, 4);
                byteArrayOutputStream.write(d);
                return true;
            }
            byte[] bArr4 = MO2.d;
            if (Arrays.equals(bArr, bArr4)) {
                t(byteArrayOutputStream, oxArr.length, 1);
                for (OX ox : oxArr) {
                    int size = ox.i.size() * 4;
                    String f = f(ox.a, ox.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    u(byteArrayOutputStream, f.getBytes(charset).length);
                    u(byteArrayOutputStream, ox.h.length);
                    t(byteArrayOutputStream, size, 4);
                    t(byteArrayOutputStream, ox.c, 4);
                    byteArrayOutputStream.write(f.getBytes(charset));
                    Iterator it = ox.i.keySet().iterator();
                    while (it.hasNext()) {
                        u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        u(byteArrayOutputStream, 0);
                    }
                    for (int i2 : ox.h) {
                        u(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr5 = MO2.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] e2 = e(oxArr, bArr5);
                t(byteArrayOutputStream, oxArr.length, 1);
                t(byteArrayOutputStream, e2.length, 4);
                byte[] d2 = d(e2);
                t(byteArrayOutputStream, d2.length, 4);
                byteArrayOutputStream.write(d2);
                return true;
            }
            byte[] bArr6 = MO2.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            u(byteArrayOutputStream, oxArr.length);
            for (OX ox2 : oxArr) {
                String f2 = f(ox2.a, ox2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                u(byteArrayOutputStream, f2.getBytes(charset2).length);
                TreeMap treeMap = ox2.i;
                u(byteArrayOutputStream, treeMap.size());
                u(byteArrayOutputStream, ox2.h.length);
                t(byteArrayOutputStream, ox2.c, 4);
                byteArrayOutputStream.write(f2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : ox2.h) {
                    u(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            u(byteArrayOutputStream2, oxArr.length);
            int i4 = 2;
            int i5 = 2;
            for (OX ox3 : oxArr) {
                t(byteArrayOutputStream2, ox3.c, 4);
                t(byteArrayOutputStream2, ox3.d, 4);
                t(byteArrayOutputStream2, ox3.g, 4);
                String f3 = f(ox3.a, ox3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = f3.getBytes(charset3).length;
                u(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(f3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            FF2 ff2 = new FF2(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(ff2);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < oxArr.length) {
                try {
                    OX ox4 = oxArr[i6];
                    u(byteArrayOutputStream3, i6);
                    u(byteArrayOutputStream3, ox4.e);
                    i7 = i7 + 4 + (ox4.e * 2);
                    int[] iArr = ox4.h;
                    int length3 = iArr.length;
                    int i8 = i;
                    while (i < length3) {
                        int i9 = iArr[i];
                        u(byteArrayOutputStream3, i9 - i8);
                        i++;
                        i8 = i9;
                    }
                    i6++;
                    i = 0;
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            FF2 ff22 = new FF2(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(ff22);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i10 = 0;
            int i11 = 0;
            while (i10 < oxArr.length) {
                try {
                    OX ox5 = oxArr[i10];
                    Iterator it3 = ox5.i.entrySet().iterator();
                    int i12 = 0;
                    while (it3.hasNext()) {
                        i12 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        r(byteArrayOutputStream4, ox5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            s(byteArrayOutputStream4, ox5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            u(byteArrayOutputStream3, i10);
                            int length4 = byteArray3.length + i4 + byteArray4.length;
                            int i13 = i11 + 6;
                            ArrayList arrayList4 = arrayList3;
                            t(byteArrayOutputStream3, length4, 4);
                            u(byteArrayOutputStream3, i12);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i11 = i13 + length4;
                            i10++;
                            arrayList3 = arrayList4;
                            i4 = 2;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i11 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray5.length);
            }
            FF2 ff23 = new FF2(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(ff23);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + (arrayList2.size() * 16);
            t(byteArrayOutputStream, arrayList2.size(), 4);
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                FF2 ff24 = (FF2) arrayList2.get(i14);
                int i15 = ff24.a;
                if (i15 == 1) {
                    j = 0;
                } else if (i15 == 2) {
                    j = 1;
                } else if (i15 == 3) {
                    j = 2;
                } else if (i15 == 4) {
                    j = 3;
                } else {
                    if (i15 != 5) {
                        throw null;
                    }
                    j = 4;
                }
                t(byteArrayOutputStream, j, 4);
                t(byteArrayOutputStream, size2, 4);
                boolean z = ff24.c;
                byte[] bArr7 = ff24.b;
                if (z) {
                    long length5 = bArr7.length;
                    byte[] d3 = d(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(d3);
                    t(byteArrayOutputStream, d3.length, 4);
                    t(byteArrayOutputStream, length5, 4);
                    length = d3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    t(byteArrayOutputStream, bArr7.length, 4);
                    t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i14++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i16));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, OX ox, String str) {
        Charset charset = StandardCharsets.UTF_8;
        u(byteArrayOutputStream, str.getBytes(charset).length);
        u(byteArrayOutputStream, ox.e);
        t(byteArrayOutputStream, ox.f, 4);
        t(byteArrayOutputStream, ox.c, 4);
        t(byteArrayOutputStream, ox.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, OX ox) {
        byte[] bArr = new byte[(((ox.g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : ox.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + ox.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, OX ox) {
        int i = 0;
        for (Map.Entry entry : ox.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                u(byteArrayOutputStream, intValue - i);
                u(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, int i) {
        t(byteArrayOutputStream, i, 2);
    }
}
