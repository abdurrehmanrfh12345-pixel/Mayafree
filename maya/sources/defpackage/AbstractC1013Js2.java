package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* renamed from: Js2 */
/* loaded from: classes2.dex */
public abstract class AbstractC1013Js2 {
    public static final byte[] a;
    public static final C0675Gm0 b = NT2.e(new String[0]);
    public static final YE1 c;
    public static final C7161rn1 d;
    public static final TimeZone e;
    public static final C6534pH1 f;
    public static final String g;

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0111, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r11v0, types: [Ss, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [Ss, kt, java.lang.Object] */
    static {
        int i = 0;
        byte[] bArr = new byte[0];
        a = bArr;
        ?? obj = new Object();
        obj.c0(bArr, 0, 0);
        long j = 0;
        c = new YE1(null, j, obj, 1);
        c(j, j, j);
        C2677Zt[] c2677ZtArr = {C1779Rc1.q("efbbbf"), C1779Rc1.q("feff"), C1779Rc1.q("fffe"), C1779Rc1.q("0000ffff"), C1779Rc1.q("ffff0000")};
        ArrayList arrayList = new ArrayList(new C3636di(c2677ZtArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(5);
        for (int i2 = 0; i2 < 5; i2++) {
            C2677Zt c2677Zt = c2677ZtArr[i2];
            arrayList2.add(-1);
        }
        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
        ArrayList o = TK.o(Arrays.copyOf(numArr, numArr.length));
        int i3 = 0;
        int i4 = 0;
        while (i3 < 5) {
            o.set(TK.j(arrayList, c2677ZtArr[i3]), Integer.valueOf(i4));
            i3++;
            i4++;
        }
        if (((C2677Zt) arrayList.get(0)).d() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        }
        int i5 = 0;
        while (i5 < arrayList.size()) {
            C2677Zt c2677Zt2 = (C2677Zt) arrayList.get(i5);
            int i6 = i5 + 1;
            int i7 = i6;
            while (i7 < arrayList.size()) {
                C2677Zt c2677Zt3 = (C2677Zt) arrayList.get(i7);
                c2677Zt3.getClass();
                if (c2677Zt3.k(0, c2677Zt2, c2677Zt2.d())) {
                    if (c2677Zt3.d() == c2677Zt2.d()) {
                        throw new IllegalArgumentException(("duplicate option: " + c2677Zt3).toString());
                    }
                    if (((Number) o.get(i7)).intValue() > ((Number) o.get(i5)).intValue()) {
                        arrayList.remove(i7);
                        o.remove(i7);
                    } else {
                        i7++;
                    }
                }
            }
            i5 = i6;
        }
        ?? obj2 = new Object();
        RP2.a(0L, obj2, 0, arrayList, 0, arrayList.size(), o);
        int[] iArr = new int[(int) (obj2.O / 4)];
        while (!obj2.K()) {
            iArr[i] = obj2.readInt();
            i++;
        }
        d = new C7161rn1((C2677Zt[]) Arrays.copyOf(c2677ZtArr, 5), iArr);
        e = TimeZone.getTimeZone("GMT");
        f = new C6534pH1("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        g = AbstractC1564Pa2.Z(AbstractC1564Pa2.X("okhttp3.", C0868Ii1.class.getName()), "Client");
    }

    public static final boolean a(C1414Np0 c1414Np0, C1414Np0 c1414Np02) {
        return TX2.b(c1414Np0.d, c1414Np02.d) && c1414Np0.e == c1414Np02.e && TX2.b(c1414Np0.a, c1414Np02.a);
    }

    public static final int b(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalStateException(str.concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null".toString());
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str.concat(" too large.").toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str.concat(" too small.").toString());
    }

    public static final void c(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!TX2.b(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i, int i2, String str, String str2) {
        while (i < i2) {
            if (AbstractC1564Pa2.y(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, char c2, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int h(String str, char c2, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return g(str, c2, i, i2);
    }

    public static final String i(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0033, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean j(String[] strArr, String[] strArr2, Comparator comparator) {
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str = strArr[i];
                int i2 = 0;
                while (true) {
                    if (i2 < strArr2.length) {
                        int i3 = i2 + 1;
                        try {
                            if (comparator.compare(str, strArr2[i2]) == 0) {
                                return true;
                            }
                            i2 = i3;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            throw new NoSuchElementException(e2.getMessage());
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long k(JK1 jk1) {
        String d2 = jk1.S.d("Content-Length");
        if (d2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(d2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List l(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        return Collections.unmodifiableList(TK.m(Arrays.copyOf(objArr2, objArr2.length)));
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (TX2.c(charAt, 31) <= 0 || TX2.c(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int n(int i, String str, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int o(int i, String str, int i2) {
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char charAt = str.charAt(i3);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final String[] p(String[] strArr, String[] strArr2, Comparator comparator) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean q(String str) {
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int r(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset s(InterfaceC5434kt interfaceC5434kt, Charset charset) {
        Charset charset2;
        int d0 = interfaceC5434kt.d0(d);
        if (d0 == -1) {
            return charset;
        }
        if (d0 == 0) {
            return StandardCharsets.UTF_8;
        }
        if (d0 == 1) {
            return StandardCharsets.UTF_16BE;
        }
        if (d0 == 2) {
            return StandardCharsets.UTF_16LE;
        }
        if (d0 == 3) {
            Charset charset3 = GC.a;
            charset2 = GC.e;
            if (charset2 == null) {
                charset2 = Charset.forName("UTF-32BE");
                GC.e = charset2;
            }
        } else {
            if (d0 != 4) {
                throw new AssertionError();
            }
            Charset charset4 = GC.a;
            charset2 = GC.d;
            if (charset2 == null) {
                charset2 = Charset.forName("UTF-32LE");
                GC.d = charset2;
            }
        }
        return charset2;
    }

    public static final int t(InterfaceC5434kt interfaceC5434kt) {
        return (interfaceC5434kt.readByte() & 255) | ((interfaceC5434kt.readByte() & 255) << 16) | ((interfaceC5434kt.readByte() & 255) << 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [Ss, java.lang.Object] */
    public static final boolean u(InterfaceC6994r72 interfaceC6994r72, int i, TimeUnit timeUnit) {
        long nanoTime = System.nanoTime();
        long c2 = interfaceC6994r72.f().e() ? interfaceC6994r72.f().c() - nanoTime : Long.MAX_VALUE;
        interfaceC6994r72.f().d(Math.min(c2, timeUnit.toNanos(i)) + nanoTime);
        try {
            ?? obj = new Object();
            while (interfaceC6994r72.X(obj, 8192L) != -1) {
                obj.c();
            }
            if (c2 == Long.MAX_VALUE) {
                interfaceC6994r72.f().a();
            } else {
                interfaceC6994r72.f().d(nanoTime + c2);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (c2 == Long.MAX_VALUE) {
                interfaceC6994r72.f().a();
            } else {
                interfaceC6994r72.f().d(nanoTime + c2);
            }
            return false;
        } catch (Throwable th) {
            if (c2 == Long.MAX_VALUE) {
                interfaceC6994r72.f().a();
            } else {
                interfaceC6994r72.f().d(nanoTime + c2);
            }
            throw th;
        }
    }

    public static final C0675Gm0 v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0571Fm0 c0571Fm0 = (C0571Fm0) it.next();
            String p = c0571Fm0.a.p();
            String p2 = c0571Fm0.b.p();
            arrayList.add(p);
            arrayList.add(AbstractC1564Pa2.s0(p2).toString());
        }
        return new C0675Gm0((String[]) arrayList.toArray(new String[0]));
    }

    public static final String w(C1414Np0 c1414Np0, boolean z) {
        String str = c1414Np0.d;
        if (AbstractC1564Pa2.x(str, ":", false)) {
            str = "[" + str + ']';
        }
        int i = c1414Np0.e;
        if (!z) {
            String str2 = c1414Np0.a;
            if (i == (str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1)) {
                return str;
            }
        }
        return str + ':' + i;
    }

    public static final List x(List list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static final int y(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Reader.READ_DONE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static final String z(int i, String str, int i2) {
        int n = n(i, str, i2);
        return str.substring(n, o(n, str, i2));
    }
}
