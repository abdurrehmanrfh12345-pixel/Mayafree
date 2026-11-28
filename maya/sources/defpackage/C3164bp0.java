package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* renamed from: bp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3164bp0 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public final Object g;
    public Object h;

    public C3164bp0(int i) {
        this.a = 1;
        this.f = new C5435kt0(15);
        if (i > 0) {
            this.c = i;
            this.g = new HashMap(0, 0.75f);
            this.h = new LinkedHashSet();
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0".toString());
    }

    public int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = ((C0571Fm0[]) this.h).length;
            while (true) {
                length--;
                i2 = this.c;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = ((C0571Fm0[]) this.h)[length].c;
                i -= i4;
                this.e -= i4;
                this.d--;
                i3++;
            }
            C0571Fm0[] c0571Fm0Arr = (C0571Fm0[]) this.h;
            System.arraycopy(c0571Fm0Arr, i2 + 1, c0571Fm0Arr, i2 + 1 + i3, this.d);
            this.c += i3;
        }
        return i3;
    }

    public Object b(Object obj) {
        synchronized (((C5435kt0) this.f)) {
            Object obj2 = ((HashMap) this.g).get(obj);
            if (obj2 == null) {
                this.e++;
                return null;
            }
            ((LinkedHashSet) this.h).remove(obj);
            ((LinkedHashSet) this.h).add(obj);
            this.d++;
            return obj2;
        }
    }

    public C2677Zt c(int i) {
        if (i >= 0) {
            C0571Fm0[] c0571Fm0Arr = AbstractC3664dp0.a;
            if (i <= c0571Fm0Arr.length - 1) {
                return c0571Fm0Arr[i].a;
            }
        }
        int length = this.c + 1 + (i - AbstractC3664dp0.a.length);
        if (length >= 0) {
            C0571Fm0[] c0571Fm0Arr2 = (C0571Fm0[]) this.h;
            if (length < c0571Fm0Arr2.length) {
                return c0571Fm0Arr2[length].a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public void d(C0571Fm0 c0571Fm0) {
        ((ArrayList) this.f).add(c0571Fm0);
        int i = this.b;
        int i2 = c0571Fm0.c;
        if (i2 > i) {
            AbstractC6140ni.t((C0571Fm0[]) this.h, null);
            this.c = ((C0571Fm0[]) this.h).length - 1;
            this.d = 0;
            this.e = 0;
            return;
        }
        a((this.e + i2) - i);
        int i3 = this.d + 1;
        C0571Fm0[] c0571Fm0Arr = (C0571Fm0[]) this.h;
        if (i3 > c0571Fm0Arr.length) {
            C0571Fm0[] c0571Fm0Arr2 = new C0571Fm0[c0571Fm0Arr.length * 2];
            System.arraycopy(c0571Fm0Arr, 0, c0571Fm0Arr2, c0571Fm0Arr.length, c0571Fm0Arr.length);
            this.c = ((C0571Fm0[]) this.h).length - 1;
            this.h = c0571Fm0Arr2;
        }
        int i4 = this.c;
        this.c = i4 - 1;
        ((C0571Fm0[]) this.h)[i4] = c0571Fm0;
        this.d++;
        this.e += i2;
    }

    public Object e(Object obj, Object obj2) {
        Object put;
        Object obj3;
        Object obj4;
        if (obj == null) {
            throw null;
        }
        if (obj2 == null) {
            throw null;
        }
        synchronized (((C5435kt0) this.f)) {
            try {
                this.b = i() + 1;
                put = ((HashMap) this.g).put(obj, obj2);
                if (put != null) {
                    this.b = i() - 1;
                }
                if (((LinkedHashSet) this.h).contains(obj)) {
                    ((LinkedHashSet) this.h).remove(obj);
                }
                ((LinkedHashSet) this.h).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        int i = this.c;
        while (true) {
            synchronized (((C5435kt0) this.f)) {
                try {
                    if (i() >= 0) {
                        if (((HashMap) this.g).isEmpty() && i() != 0) {
                            break;
                        }
                        if (((HashMap) this.g).isEmpty() != ((LinkedHashSet) this.h).isEmpty()) {
                            break;
                        }
                        if (i() <= i || ((HashMap) this.g).isEmpty()) {
                            obj3 = null;
                            obj4 = null;
                        } else {
                            obj3 = SK.J((LinkedHashSet) this.h);
                            obj4 = ((HashMap) this.g).get(obj3);
                            if (obj4 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            AbstractC1416Np2.g((HashMap) this.g).remove(obj3);
                            AbstractC1416Np2.e((LinkedHashSet) this.h).remove(obj3);
                            this.b = i() - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (obj3 == null && obj4 == null) {
                return put;
            }
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [Ss, java.lang.Object] */
    public C2677Zt f() {
        int i;
        PE1 pe1 = (PE1) this.g;
        byte readByte = pe1.readByte();
        byte[] bArr = AbstractC1013Js2.a;
        int i2 = readByte & 255;
        int i3 = 0;
        boolean z = (readByte & 128) == 128;
        long g = g(i2, 127);
        if (!z) {
            return pe1.o(g);
        }
        ?? obj = new Object();
        C1265Me c1265Me = AbstractC1107Kq0.c;
        C1265Me c1265Me2 = c1265Me;
        int i4 = 0;
        for (long j = 0; j < g; j++) {
            byte readByte2 = pe1.readByte();
            byte[] bArr2 = AbstractC1013Js2.a;
            i3 = (i3 << 8) | (readByte2 & 255);
            i4 += 8;
            while (i4 >= 8) {
                c1265Me2 = ((C1265Me[]) c1265Me2.P)[(i3 >>> (i4 - 8)) & 255];
                if (((C1265Me[]) c1265Me2.P) == null) {
                    obj.f0(c1265Me2.N);
                    i4 -= c1265Me2.O;
                    c1265Me2 = c1265Me;
                } else {
                    i4 -= 8;
                }
            }
        }
        while (i4 > 0) {
            C1265Me c1265Me3 = ((C1265Me[]) c1265Me2.P)[(i3 << (8 - i4)) & 255];
            if (((C1265Me[]) c1265Me3.P) != null || (i = c1265Me3.O) > i4) {
                break;
            }
            obj.f0(c1265Me3.N);
            i4 -= i;
            c1265Me2 = c1265Me;
        }
        return obj.o(obj.O);
    }

    public int g(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte readByte = ((PE1) this.g).readByte();
            byte[] bArr = AbstractC1013Js2.a;
            int i5 = readByte & 255;
            if ((readByte & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (readByte & Byte.MAX_VALUE) << i4;
            i4 += 7;
        }
    }

    public Object h(Object obj) {
        Object remove;
        synchronized (((C5435kt0) this.f)) {
            remove = ((HashMap) this.g).remove(obj);
            ((LinkedHashSet) this.h).remove(obj);
            if (remove != null) {
                this.b = i() - 1;
            }
        }
        return remove;
    }

    public int i() {
        int i;
        synchronized (((C5435kt0) this.f)) {
            i = this.b;
        }
        return i;
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                synchronized (((C5435kt0) this.f)) {
                    try {
                        int i = this.d;
                        int i2 = this.e + i;
                        str = "LruCache[maxSize=" + this.c + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C3164bp0(C0271Cp0 c0271Cp0) {
        this.a = 0;
        this.b = 4096;
        this.f = new ArrayList();
        this.g = new PE1(c0271Cp0);
        this.h = new C0571Fm0[8];
        this.c = 7;
    }
}
