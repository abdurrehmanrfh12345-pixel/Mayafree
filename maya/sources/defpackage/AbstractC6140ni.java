package defpackage;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: ni, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC6140ni extends PT2 {
    public static String A(Object[] objArr, String str, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC9107za.c(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static int B(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[iArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Object C(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        return objArr[objArr.length - 1];
    }

    public static byte[] D(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] copyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, copyOf, length, length2);
        return copyOf;
    }

    public static void E(Object[] objArr) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException("null element found in " + objArr + '.');
            }
        }
    }

    public static List F(Object[] objArr, Comparator comparator) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            if (objArr.length > 1) {
                Arrays.sort(objArr, comparator);
            }
        }
        return Arrays.asList(objArr);
    }

    public static List G(int i, byte[] bArr) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Requested element count ", i, " is less than zero.").toString());
        }
        H30 h30 = H30.N;
        if (i == 0) {
            return h30;
        }
        int i2 = 0;
        if (i >= bArr.length) {
            int length = bArr.length;
            if (length == 0) {
                return h30;
            }
            if (length == 1) {
                return Collections.singletonList(Byte.valueOf(bArr[0]));
            }
            ArrayList arrayList = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i2 < length2) {
                arrayList.add(Byte.valueOf(bArr[i2]));
                i2++;
            }
            return arrayList;
        }
        if (i == 1) {
            return Collections.singletonList(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList2 = new ArrayList(i);
        int length3 = bArr.length;
        int i3 = 0;
        while (i2 < length3) {
            arrayList2.add(Byte.valueOf(bArr[i2]));
            i3++;
            if (i3 == i) {
                break;
            }
            i2++;
        }
        return arrayList2;
    }

    public static List H(float[] fArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Requested element count ", i, " is less than zero.").toString());
        }
        H30 h30 = H30.N;
        if (i == 0) {
            return h30;
        }
        int i2 = 0;
        if (i >= fArr.length) {
            int length = fArr.length;
            if (length == 0) {
                return h30;
            }
            if (length == 1) {
                return Collections.singletonList(Float.valueOf(fArr[0]));
            }
            ArrayList arrayList = new ArrayList(fArr.length);
            int length2 = fArr.length;
            while (i2 < length2) {
                arrayList.add(Float.valueOf(fArr[i2]));
                i2++;
            }
            return arrayList;
        }
        if (i == 1) {
            return Collections.singletonList(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList2 = new ArrayList(i);
        int length3 = fArr.length;
        int i3 = 0;
        while (i2 < length3) {
            arrayList2.add(Float.valueOf(fArr[i2]));
            i3++;
            if (i3 == i) {
                break;
            }
            i2++;
        }
        return arrayList2;
    }

    public static final void I(Object[] objArr, AbstractSet abstractSet) {
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    public static List J(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return H30.N;
        }
        if (length == 1) {
            return Collections.singletonList(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List K(Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? new ArrayList(new C3636di(objArr, false)) : Collections.singletonList(objArr[0]) : H30.N;
    }

    public static double d(int[] iArr) {
        double d = 0.0d;
        int i = 0;
        for (int i2 : iArr) {
            d += i2;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static boolean e(char[] cArr, char c) {
        int length = cArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (c == cArr[i]) {
                break;
            }
            i++;
        }
        return i >= 0;
    }

    public static boolean f(Object[] objArr, Object obj) {
        return x(objArr, obj) >= 0;
    }

    public static void g(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void h(char[] cArr, char[] cArr2, int i, int i2, int i3) {
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
    }

    public static void i(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static void j(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        System.arraycopy(iArr, 0, iArr2, i, i2);
    }

    public static void k(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void l(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        System.arraycopy(objArr, i, objArr2, 0, i2 - i);
    }

    public static byte[] m(byte[] bArr, int i, int i2) {
        PT2.a(i2, bArr.length);
        return Arrays.copyOfRange(bArr, i, i2);
    }

    public static void n(int i, int[] iArr) {
        Arrays.fill(iArr, 0, iArr.length, i);
    }

    public static void o(byte[] bArr) {
        Arrays.fill(bArr, 0, bArr.length, (byte) 0);
    }

    public static void p(char[] cArr) {
        Arrays.fill(cArr, 0, cArr.length, (char) 0);
    }

    public static void q(double[] dArr, double d) {
        Arrays.fill(dArr, 0, dArr.length, d);
    }

    public static void r(float[] fArr, float f) {
        Arrays.fill(fArr, 0, fArr.length, f);
    }

    public static void s(long[] jArr, long j) {
        Arrays.fill(jArr, 0, jArr.length, j);
    }

    public static void t(Object[] objArr, Object obj) {
        Arrays.fill(objArr, 0, objArr.length, obj);
    }

    public static void u(boolean[] zArr) {
        Arrays.fill(zArr, 0, zArr.length, false);
    }

    public static ArrayList v(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object w(Object[] objArr, int i) {
        if (i < 0 || i > objArr.length - 1) {
            return null;
        }
        return objArr[i];
    }

    public static int x(Object[] objArr, Object obj) {
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static String y(byte[] bArr, String str, String str2, String str3, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        if ((i & 32) != 0) {
            interfaceC0543Ff0 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (interfaceC0543Ff0 != null) {
                sb.append((CharSequence) interfaceC0543Ff0.l(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static String z(char[] cArr) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (char c : cArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ".");
            }
            sb.append(c);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }
}
