package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: a52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2731a52 {
    public static final C0556Fi1 a = new C0556Fi1(9);
    public static final Object b = new Object();
    public static Z42 c;
    public static int d;
    public static final C1905Si e;
    public static final C3874ef f;
    public static List g;
    public static List h;
    public static final AtomicReference i;
    public static final V42 j;
    public static final C0970Ji k;

    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.atomic.AtomicInteger, Ji] */
    /* JADX WARN: Type inference failed for: r1v2, types: [Si, java.lang.Object] */
    static {
        Z42 z42 = Z42.R;
        c = z42;
        d = 2;
        ?? obj = new Object();
        obj.P = new int[16];
        obj.Q = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        obj.R = iArr;
        e = obj;
        C3874ef c3874ef = new C3874ef(9, (byte) 0);
        c3874ef.P = new int[16];
        c3874ef.Q = new HA2[16];
        f = c3874ef;
        H30 h30 = H30.N;
        g = h30;
        h = h30;
        int i4 = d;
        d = i4 + 1;
        C8144vj0 c8144vj0 = new C8144vj0(i4, z42);
        c = c.i(c8144vj0.b);
        AtomicReference atomicReference = new AtomicReference(c8144vj0);
        i = atomicReference;
        j = (V42) atomicReference.get();
        k = new AtomicInteger(0);
    }

    public static final void a() {
        f(RU1.e0);
    }

    public static final InterfaceC0543Ff0 b(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        return (interfaceC0543Ff0 == null || interfaceC0543Ff02 == null || interfaceC0543Ff0 == interfaceC0543Ff02) ? interfaceC0543Ff0 == null ? interfaceC0543Ff02 : interfaceC0543Ff0 : new C7894uj0(interfaceC0543Ff0, interfaceC0543Ff02, 2);
    }

    public static final HashMap c(C1263Md1 c1263Md1, C1263Md1 c1263Md12, Z42 z42) {
        long[] jArr;
        int i2;
        Z42 z422;
        long[] jArr2;
        int i3;
        Z42 z423;
        C1056Kd1 w = c1263Md12.w();
        int d2 = c1263Md1.d();
        if (w != null) {
            Z42 h2 = c1263Md12.e().i(c1263Md12.d()).h(c1263Md12.j);
            Object[] objArr = w.b;
            long[] jArr3 = w.a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i4 = 0;
            HashMap hashMap = null;
            loop0: while (true) {
                long j2 = jArr3[i4];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8;
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((255 & j2) < 128) {
                            S92 s92 = (S92) objArr[(i4 << 3) + i7];
                            V92 d3 = s92.d();
                            V92 s = s(d3, d2, z42);
                            if (s == null) {
                                jArr2 = jArr3;
                            } else {
                                jArr2 = jArr3;
                                V92 s2 = s(d3, d2, h2);
                                if (s2 != null && !s.equals(s2)) {
                                    i3 = d2;
                                    z423 = h2;
                                    V92 s3 = s(d3, c1263Md12.d(), c1263Md12.e());
                                    if (s3 == null) {
                                        r();
                                        throw null;
                                    }
                                    V92 e2 = s92.e(s2, s, s3);
                                    if (e2 == null) {
                                        break loop0;
                                    }
                                    if (hashMap == null) {
                                        hashMap = new HashMap();
                                    }
                                    hashMap.put(s, e2);
                                    hashMap = hashMap;
                                }
                            }
                            i3 = d2;
                            z423 = h2;
                        } else {
                            jArr2 = jArr3;
                            i3 = d2;
                            z423 = h2;
                        }
                        j2 >>= 8;
                        i7++;
                        i5 = 8;
                        jArr3 = jArr2;
                        d2 = i3;
                        h2 = z423;
                    }
                    jArr = jArr3;
                    i2 = d2;
                    z422 = h2;
                    if (i6 != i5) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    i2 = d2;
                    z422 = h2;
                }
                if (i4 == length) {
                    break;
                }
                i4++;
                jArr3 = jArr;
                d2 = i2;
                h2 = z422;
            }
            return hashMap;
        }
        return null;
    }

    public static final void d(V42 v42) {
        int i2;
        if (c.f(v42.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(v42.d());
        sb.append(", disposed=");
        sb.append(v42.c);
        sb.append(", applied=");
        C1263Md1 c1263Md1 = v42 instanceof C1263Md1 ? (C1263Md1) v42 : null;
        sb.append(c1263Md1 != null ? Boolean.valueOf(c1263Md1.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (b) {
            C1905Si c1905Si = e;
            i2 = c1905Si.N > 0 ? ((int[]) c1905Si.P)[0] : -1;
        }
        sb.append(i2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final Z42 e(Z42 z42, int i2, int i3) {
        while (i2 < i3) {
            z42 = z42.i(i2);
            i2++;
        }
        return z42;
    }

    public static final Object f(InterfaceC0543Ff0 interfaceC0543Ff0) {
        Object obj;
        C1056Kd1 c1056Kd1;
        Object v;
        synchronized (b) {
            try {
                obj = i.get();
                c1056Kd1 = ((C8144vj0) obj).h;
                if (c1056Kd1 != null) {
                    k.addAndGet(1);
                }
                v = v((V42) obj, interfaceC0543Ff0);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c1056Kd1 != null) {
            try {
                List list = g;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((InterfaceC0959Jf0) list.get(i2)).j(new ZN1(c1056Kd1), obj);
                }
            } finally {
                k.addAndGet(-1);
            }
        }
        synchronized (b) {
            g();
            if (c1056Kd1 != null) {
                Object[] objArr = c1056Kd1.b;
                long[] jArr = c1056Kd1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    q((S92) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                        }
                        if (i3 == length) {
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        return v;
    }

    public static final void g() {
        C3874ef c3874ef = f;
        int i2 = c3874ef.O;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            HA2 ha2 = ((HA2[]) c3874ef.Q)[i3];
            if ((ha2 != null ? ha2.get() : null) != null && !(!p((S92) r5))) {
                if (i4 != i3) {
                    ((HA2[]) c3874ef.Q)[i4] = ha2;
                    int[] iArr = (int[]) c3874ef.P;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((HA2[]) c3874ef.Q)[i5] = null;
            ((int[]) c3874ef.P)[i5] = 0;
        }
        if (i4 != i2) {
            c3874ef.O = i4;
        }
    }

    public static final V42 h(V42 v42, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z) {
        boolean z2 = v42 instanceof C1263Md1;
        if (z2 || v42 == null) {
            return new C2140Uo2(z2 ? (C1263Md1) v42 : null, interfaceC0543Ff0, null, false, z);
        }
        return new C2244Vo2(v42, interfaceC0543Ff0, z);
    }

    public static final V92 i(V92 v92) {
        V92 s;
        V42 k2 = k();
        V92 s2 = s(v92, k2.d(), k2.e());
        if (s2 != null) {
            return s2;
        }
        synchronized (b) {
            V42 k3 = k();
            s = s(v92, k3.d(), k3.e());
        }
        if (s != null) {
            return s;
        }
        r();
        throw null;
    }

    public static final V92 j(V92 v92, V42 v42) {
        V92 s = s(v92, v42.d(), v42.e());
        if (s != null) {
            return s;
        }
        r();
        throw null;
    }

    public static final V42 k() {
        V42 v42 = (V42) a.g();
        return v42 == null ? (V42) i.get() : v42;
    }

    public static final InterfaceC0543Ff0 l(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, boolean z) {
        if (!z) {
            interfaceC0543Ff02 = null;
        }
        return (interfaceC0543Ff0 == null || interfaceC0543Ff02 == null || interfaceC0543Ff0 == interfaceC0543Ff02) ? interfaceC0543Ff0 == null ? interfaceC0543Ff02 : interfaceC0543Ff0 : new C7894uj0(interfaceC0543Ff0, interfaceC0543Ff02, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final V92 m(V92 v92, S92 s92) {
        V92 d2 = s92.d();
        int i2 = d;
        C1905Si c1905Si = e;
        if (c1905Si.N > 0) {
            i2 = ((int[]) c1905Si.P)[0];
        }
        int i3 = i2 - 1;
        V92 v922 = null;
        V92 v923 = null;
        while (true) {
            if (d2 != null) {
                int i4 = d2.a;
                if (i4 == 0) {
                    break;
                }
                if (i4 != 0 && i4 <= i3) {
                    if ((r6 = i4 + 0) >= 0) {
                    }
                    boolean z = false;
                    if (z) {
                        continue;
                    } else if (v923 == null) {
                        v923 = d2;
                    } else if (d2.a >= v923.a) {
                        v922 = v923;
                    }
                }
                d2 = d2.b;
            } else {
                break;
            }
        }
        v922 = d2;
        if (v922 != null) {
            v922.a = Reader.READ_DONE;
            return v922;
        }
        V92 b2 = v92.b();
        b2.a = Reader.READ_DONE;
        b2.b = s92.d();
        s92.f(b2);
        return b2;
    }

    public static final void n(V42 v42, S92 s92) {
        v42.s(v42.h() + 1);
        InterfaceC0543Ff0 i2 = v42.i();
        if (i2 != null) {
            i2.l(s92);
        }
    }

    public static final V92 o(V92 v92, S92 s92, V42 v42, V92 v922) {
        V92 m;
        if (v42.g()) {
            v42.n(s92);
        }
        int d2 = v42.d();
        if (v922.a == d2) {
            return v922;
        }
        synchronized (b) {
            m = m(v92, s92);
        }
        m.a = d2;
        if (v922.a != 1) {
            v42.n(s92);
        }
        return m;
    }

    public static final boolean p(S92 s92) {
        V92 v92;
        int i2 = d;
        C1905Si c1905Si = e;
        if (c1905Si.N > 0) {
            i2 = ((int[]) c1905Si.P)[0];
        }
        V92 v922 = null;
        V92 v923 = null;
        int i3 = 0;
        for (V92 d2 = s92.d(); d2 != null; d2 = d2.b) {
            int i4 = d2.a;
            if (i4 != 0) {
                if (i4 >= i2) {
                    i3++;
                } else if (v922 == null) {
                    i3++;
                    v922 = d2;
                } else {
                    if (i4 < v922.a) {
                        v92 = v922;
                        v922 = d2;
                    } else {
                        v92 = d2;
                    }
                    if (v923 == null) {
                        v923 = s92.d();
                        V92 v924 = v923;
                        while (true) {
                            if (v923 == null) {
                                v923 = v924;
                                break;
                            }
                            int i5 = v923.a;
                            if (i5 >= i2) {
                                break;
                            }
                            if (v924.a < i5) {
                                v924 = v923;
                            }
                            v923 = v923.b;
                        }
                    }
                    v922.a = 0;
                    v922.a(v923);
                    v922 = v92;
                }
            }
        }
        return i3 > 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(S92 s92) {
        if (p(s92)) {
            C3874ef c3874ef = f;
            int i2 = c3874ef.O;
            int identityHashCode = System.identityHashCode(s92);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = c3874ef.O - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) c3874ef.P)[i6];
                    if (i7 < identityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > identityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        HA2 ha2 = ((HA2[]) c3874ef.Q)[i6];
                        if (s92 == (ha2 != null ? ha2.get() : null)) {
                            i3 = i6;
                        } else {
                            int i8 = i6 - 1;
                            while (-1 < i8 && ((int[]) c3874ef.P)[i8] == identityHashCode) {
                                HA2 ha22 = ((HA2[]) c3874ef.Q)[i8];
                                if ((ha22 != null ? ha22.get() : null) == s92) {
                                    break;
                                } else {
                                    i8--;
                                }
                            }
                            int i9 = c3874ef.O;
                            i8 = i6 + 1;
                            while (true) {
                                if (i8 >= i9) {
                                    i8 = -(c3874ef.O + 1);
                                    break;
                                } else {
                                    if (((int[]) c3874ef.P)[i8] != identityHashCode) {
                                        i8 = -(i8 + 1);
                                        break;
                                    }
                                    HA2 ha23 = ((HA2[]) c3874ef.Q)[i8];
                                    if ((ha23 != null ? ha23.get() : null) == s92) {
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            i3 = i8;
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            HA2[] ha2Arr = (HA2[]) c3874ef.Q;
            int length = ha2Arr.length;
            if (i2 == length) {
                int i11 = length * 2;
                HA2[] ha2Arr2 = new HA2[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                AbstractC6140ni.i(ha2Arr, ha2Arr2, i12, i10, i2);
                AbstractC6140ni.l((HA2[]) c3874ef.Q, ha2Arr2, 0, i10, 6);
                AbstractC6140ni.g(i12, i10, i2, (int[]) c3874ef.P, iArr);
                AbstractC6140ni.j(0, i10, 6, (int[]) c3874ef.P, iArr);
                c3874ef.Q = ha2Arr2;
                c3874ef.P = iArr;
            } else {
                int i13 = i10 + 1;
                AbstractC6140ni.i(ha2Arr, ha2Arr, i13, i10, i2);
                int[] iArr2 = (int[]) c3874ef.P;
                AbstractC6140ni.g(i13, i10, i2, iArr2, iArr2);
            }
            ((HA2[]) c3874ef.Q)[i10] = new WeakReference(s92);
            ((int[]) c3874ef.P)[i10] = identityHashCode;
            c3874ef.O++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final V92 s(V92 v92, int i2, Z42 z42) {
        V92 v922 = null;
        while (v92 != null) {
            int i3 = v92.a;
            if (i3 != 0 && i3 <= i2 && !z42.f(i3) && (v922 == null || v922.a < v92.a)) {
                v922 = v92;
            }
            v92 = v92.b;
        }
        if (v922 != null) {
            return v922;
        }
        return null;
    }

    public static final V92 t(V92 v92, S92 s92) {
        V92 s;
        V42 k2 = k();
        InterfaceC0543Ff0 f2 = k2.f();
        if (f2 != null) {
            f2.l(s92);
        }
        V92 s2 = s(v92, k2.d(), k2.e());
        if (s2 != null) {
            return s2;
        }
        synchronized (b) {
            V42 k3 = k();
            s = s(s92.d(), k3.d(), k3.e());
            if (s == null) {
                r();
                throw null;
            }
        }
        return s;
    }

    public static final void u(int i2) {
        int i3;
        C1905Si c1905Si = e;
        int i4 = ((int[]) c1905Si.R)[i2];
        c1905Si.c(i4, c1905Si.N - 1);
        c1905Si.N--;
        int[] iArr = (int[]) c1905Si.P;
        int i5 = iArr[i4];
        int i6 = i4;
        while (i6 > 0) {
            int i7 = ((i6 + 1) >> 1) - 1;
            if (iArr[i7] <= i5) {
                break;
            }
            c1905Si.c(i7, i6);
            i6 = i7;
        }
        int[] iArr2 = (int[]) c1905Si.P;
        int i8 = c1905Si.N >> 1;
        while (i4 < i8) {
            int i9 = (i4 + 1) << 1;
            int i10 = i9 - 1;
            if (i9 < c1905Si.N && (i3 = iArr2[i9]) < iArr2[i10]) {
                if (i3 >= iArr2[i4]) {
                    break;
                }
                c1905Si.c(i9, i4);
                i4 = i9;
            } else {
                if (iArr2[i10] >= iArr2[i4]) {
                    break;
                }
                c1905Si.c(i10, i4);
                i4 = i10;
            }
        }
        ((int[]) c1905Si.R)[i2] = c1905Si.O;
        c1905Si.O = i2;
    }

    public static final Object v(V42 v42, InterfaceC0543Ff0 interfaceC0543Ff0) {
        Object l = interfaceC0543Ff0.l(c.e(v42.d()));
        synchronized (b) {
            int i2 = d;
            d = i2 + 1;
            Z42 e2 = c.e(v42.d());
            c = e2;
            i.set(new C8144vj0(i2, e2));
            v42.c();
            c = c.i(i2);
        }
        return l;
    }

    public static final V92 w(V92 v92, S92 s92, V42 v42) {
        V92 s;
        if (v42.g()) {
            v42.n(s92);
        }
        int d2 = v42.d();
        V92 s2 = s(v92, d2, v42.e());
        if (s2 == null) {
            r();
            throw null;
        }
        if (s2.a == v42.d()) {
            return s2;
        }
        synchronized (b) {
            s = s(s92.d(), d2, v42.e());
            if (s == null) {
                r();
                throw null;
            }
            if (s.a != d2) {
                V92 m = m(s, s92);
                m.a(s);
                m.a = v42.d();
                s = m;
            }
        }
        if (s2.a != 1) {
            v42.n(s92);
        }
        return s;
    }
}
