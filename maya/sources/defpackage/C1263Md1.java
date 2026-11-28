package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Md1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1263Md1 extends V42 {
    public static final int[] n = new int[0];
    public final InterfaceC0543Ff0 e;
    public final InterfaceC0543Ff0 f;
    public int g;
    public C1056Kd1 h;
    public ArrayList i;
    public Z42 j;
    public int[] k;
    public int l;
    public boolean m;

    public C1263Md1(int i, Z42 z42, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        super(i, z42);
        this.e = interfaceC0543Ff0;
        this.f = interfaceC0543Ff02;
        this.j = Z42.R;
        this.k = n;
        this.l = 1;
    }

    public void A(C1056Kd1 c1056Kd1) {
        this.h = c1056Kd1;
    }

    public C1263Md1 B(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        C1064Kf1 c1064Kf1;
        if (!(!this.c)) {
            BT2.f("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.m && this.d < 0) {
            BT2.g("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = AbstractC2731a52.b;
        synchronized (obj) {
            int i = AbstractC2731a52.d;
            AbstractC2731a52.d = i + 1;
            AbstractC2731a52.c = AbstractC2731a52.c.i(i);
            Z42 e = e();
            r(e.i(i));
            c1064Kf1 = new C1064Kf1(i, AbstractC2731a52.e(e, d() + 1, i), AbstractC2731a52.l(interfaceC0543Ff0, f(), true), AbstractC2731a52.b(interfaceC0543Ff02, i()), this);
        }
        if (!this.m && !this.c) {
            int d = d();
            synchronized (obj) {
                int i2 = AbstractC2731a52.d;
                AbstractC2731a52.d = i2 + 1;
                q(i2);
                AbstractC2731a52.c = AbstractC2731a52.c.i(d());
            }
            r(AbstractC2731a52.e(e(), d + 1, d()));
        }
        return c1064Kf1;
    }

    @Override // defpackage.V42
    public final void b() {
        AbstractC2731a52.c = AbstractC2731a52.c.e(d()).d(this.j);
    }

    @Override // defpackage.V42
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (AbstractC2731a52.b) {
            int i = this.d;
            if (i >= 0) {
                AbstractC2731a52.u(i);
                this.d = -1;
            }
        }
        l();
    }

    @Override // defpackage.V42
    public boolean g() {
        return false;
    }

    @Override // defpackage.V42
    public int h() {
        return this.g;
    }

    @Override // defpackage.V42
    public InterfaceC0543Ff0 i() {
        return this.f;
    }

    @Override // defpackage.V42
    public void k() {
        this.l++;
    }

    @Override // defpackage.V42
    public void l() {
        int i = this.l;
        if (!(i > 0)) {
            BT2.f("no pending nested snapshots");
            throw null;
        }
        int i2 = i - 1;
        this.l = i2;
        if (i2 != 0 || this.m) {
            return;
        }
        C1056Kd1 w = w();
        if (w != null) {
            if (!(true ^ this.m)) {
                BT2.g("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int d = d();
            Object[] objArr = w.b;
            long[] jArr = w.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                for (V92 d2 = ((S92) objArr[(i3 << 3) + i5]).d(); d2 != null; d2 = d2.b) {
                                    int i6 = d2.a;
                                    if (i6 == d || SK.D(this.j, Integer.valueOf(i6))) {
                                        d2.a = 0;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        }
                    }
                    if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.V42
    public void m() {
        if (this.m || this.c) {
            return;
        }
        u();
    }

    @Override // defpackage.V42
    public void n(S92 s92) {
        C1056Kd1 w = w();
        if (w == null) {
            int i = XN1.a;
            w = new C1056Kd1();
            A(w);
        }
        w.a(s92);
    }

    @Override // defpackage.V42
    public final void o() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            AbstractC2731a52.u(this.k[i]);
        }
        int i2 = this.d;
        if (i2 >= 0) {
            AbstractC2731a52.u(i2);
            this.d = -1;
        }
    }

    @Override // defpackage.V42
    public void s(int i) {
        this.g = i;
    }

    @Override // defpackage.V42
    public V42 t(InterfaceC0543Ff0 interfaceC0543Ff0) {
        C1168Lf1 c1168Lf1;
        if (!(!this.c)) {
            BT2.f("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.m && this.d < 0) {
            BT2.g("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int d = d();
        z(d());
        Object obj = AbstractC2731a52.b;
        synchronized (obj) {
            int i = AbstractC2731a52.d;
            AbstractC2731a52.d = i + 1;
            AbstractC2731a52.c = AbstractC2731a52.c.i(i);
            c1168Lf1 = new C1168Lf1(i, AbstractC2731a52.e(e(), d + 1, i), AbstractC2731a52.l(interfaceC0543Ff0, f(), true), this);
        }
        if (!this.m && !this.c) {
            int d2 = d();
            synchronized (obj) {
                int i2 = AbstractC2731a52.d;
                AbstractC2731a52.d = i2 + 1;
                q(i2);
                AbstractC2731a52.c = AbstractC2731a52.c.i(d());
            }
            r(AbstractC2731a52.e(e(), d2 + 1, d()));
        }
        return c1168Lf1;
    }

    public final void u() {
        z(d());
        if (this.m || this.c) {
            return;
        }
        int d = d();
        synchronized (AbstractC2731a52.b) {
            int i = AbstractC2731a52.d;
            AbstractC2731a52.d = i + 1;
            q(i);
            AbstractC2731a52.c = AbstractC2731a52.c.i(d());
        }
        r(AbstractC2731a52.e(e(), d + 1, d()));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0 A[LOOP:1: B:31:0x00be->B:32:0x00c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC5216k03 v() {
        HashMap hashMap;
        C1056Kd1 c1056Kd1;
        int size;
        int i;
        C1056Kd1 w = w();
        if (w != null) {
            AtomicReference atomicReference = AbstractC2731a52.i;
            hashMap = AbstractC2731a52.c((C1263Md1) atomicReference.get(), this, AbstractC2731a52.c.e(((C8144vj0) atomicReference.get()).b));
        } else {
            hashMap = null;
        }
        List list = H30.N;
        synchronized (AbstractC2731a52.b) {
            try {
                AbstractC2731a52.d(this);
                if (w != null && w.d != 0) {
                    C8144vj0 c8144vj0 = (C8144vj0) AbstractC2731a52.i.get();
                    AbstractC5216k03 y = y(AbstractC2731a52.d, hashMap, AbstractC2731a52.c.e(c8144vj0.b));
                    if (!y.equals(X42.a)) {
                        return y;
                    }
                    b();
                    AbstractC2731a52.v(c8144vj0, RU1.f0);
                    c1056Kd1 = c8144vj0.h;
                    A(null);
                    c8144vj0.h = null;
                    list = AbstractC2731a52.g;
                    this.m = true;
                    if (c1056Kd1 != null) {
                        ZN1 zn1 = new ZN1(c1056Kd1);
                        if (true ^ c1056Kd1.g()) {
                            int size2 = list.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((InterfaceC0959Jf0) list.get(i2)).j(zn1, this);
                            }
                        }
                    }
                    if (w != null && w.h()) {
                        ZN1 zn12 = new ZN1(w);
                        size = list.size();
                        for (i = 0; i < size; i++) {
                            ((InterfaceC0959Jf0) list.get(i)).j(zn12, this);
                        }
                    }
                    synchronized (AbstractC2731a52.b) {
                        try {
                            o();
                            AbstractC2731a52.g();
                            if (c1056Kd1 != null) {
                                Object[] objArr = c1056Kd1.b;
                                long[] jArr = c1056Kd1.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i3 = 0;
                                    while (true) {
                                        long j = jArr[i3];
                                        long[] jArr2 = jArr;
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                                            for (int i5 = 0; i5 < i4; i5++) {
                                                if ((j & 255) < 128) {
                                                    AbstractC2731a52.q((S92) objArr[(i3 << 3) + i5]);
                                                }
                                                j >>= 8;
                                            }
                                            if (i4 != 8) {
                                                break;
                                            }
                                        }
                                        if (i3 == length) {
                                            break;
                                        }
                                        i3++;
                                        jArr = jArr2;
                                    }
                                }
                            }
                            if (w != null) {
                                Object[] objArr2 = w.b;
                                long[] jArr3 = w.a;
                                int length2 = jArr3.length - 2;
                                if (length2 >= 0) {
                                    int i6 = 0;
                                    while (true) {
                                        long j2 = jArr3[i6];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                            for (int i8 = 0; i8 < i7; i8++) {
                                                if ((j2 & 255) < 128) {
                                                    AbstractC2731a52.q((S92) objArr2[(i6 << 3) + i8]);
                                                }
                                                j2 >>= 8;
                                            }
                                            if (i7 != 8) {
                                                break;
                                            }
                                        }
                                        if (i6 == length2) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                            ArrayList arrayList = this.i;
                            if (arrayList != null) {
                                int size3 = arrayList.size();
                                for (int i9 = 0; i9 < size3; i9++) {
                                    AbstractC2731a52.q((S92) arrayList.get(i9));
                                }
                            }
                            this.i = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return X42.a;
                }
                b();
                C8144vj0 c8144vj02 = (C8144vj0) AbstractC2731a52.i.get();
                AbstractC2731a52.v(c8144vj02, RU1.f0);
                c1056Kd1 = c8144vj02.h;
                if (c1056Kd1 == null || !c1056Kd1.h()) {
                    c1056Kd1 = null;
                } else {
                    list = AbstractC2731a52.g;
                }
                this.m = true;
                if (c1056Kd1 != null) {
                }
                if (w != null) {
                    ZN1 zn122 = new ZN1(w);
                    size = list.size();
                    while (i < size) {
                    }
                }
                synchronized (AbstractC2731a52.b) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C1056Kd1 w() {
        return this.h;
    }

    @Override // defpackage.V42
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public InterfaceC0543Ff0 f() {
        return this.e;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, k03] */
    public final AbstractC5216k03 y(int i, HashMap hashMap, Z42 z42) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Z42 z422;
        Object[] objArr;
        long[] jArr;
        Z42 z423;
        Object[] objArr2;
        long[] jArr2;
        int i2;
        V92 s;
        V92 e;
        Z42 h = e().i(d()).h(this.j);
        C1056Kd1 w = w();
        Object[] objArr3 = w.b;
        long[] jArr3 = w.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i3 = 0;
            arrayList4 = null;
            arrayList3 = null;
            while (true) {
                long j = jArr3[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j & 255) < 128) {
                            S92 s92 = (S92) objArr3[(i3 << 3) + i6];
                            V92 d = s92.d();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            V92 s2 = AbstractC2731a52.s(d, i, z42);
                            if (s2 == null || (s = AbstractC2731a52.s(d, d(), h)) == null) {
                                z423 = h;
                            } else {
                                z423 = h;
                                if (s.a != 1 && !s2.equals(s)) {
                                    V92 s3 = AbstractC2731a52.s(d, d(), e());
                                    if (s3 == null) {
                                        AbstractC2731a52.r();
                                        throw null;
                                    }
                                    if (hashMap == null || (e = (V92) hashMap.get(s2)) == null) {
                                        e = s92.e(s, s2, s3);
                                    }
                                    if (e == null) {
                                        return new Object();
                                    }
                                    if (!e.equals(s3)) {
                                        if (e.equals(s2)) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(new C1727Qp1(s92, s2.b()));
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(s92);
                                        } else {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(!e.equals(s) ? new C1727Qp1(s92, e) : new C1727Qp1(s92, s.b()));
                                        }
                                    }
                                }
                            }
                            i2 = 8;
                        } else {
                            z423 = h;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i2 = i4;
                        }
                        j >>= i2;
                        i6++;
                        i4 = i2;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        h = z423;
                    }
                    z422 = h;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i5 != i4) {
                        break;
                    }
                } else {
                    z422 = h;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i3 == length) {
                    arrayList2 = arrayList4;
                    arrayList = arrayList3;
                    break;
                }
                i3++;
                objArr3 = objArr;
                jArr3 = jArr;
                h = z422;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        arrayList3 = arrayList;
        arrayList4 = arrayList2;
        if (arrayList4 != null) {
            u();
            int size = arrayList4.size();
            for (int i7 = 0; i7 < size; i7++) {
                C1727Qp1 c1727Qp1 = (C1727Qp1) arrayList4.get(i7);
                S92 s922 = (S92) c1727Qp1.N;
                V92 v92 = (V92) c1727Qp1.O;
                v92.a = d();
                synchronized (AbstractC2731a52.b) {
                    v92.b = s922.d();
                    s922.f(v92);
                }
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i8 = 0; i8 < size2; i8++) {
                w.j((S92) arrayList3.get(i8));
            }
            ArrayList arrayList5 = this.i;
            if (arrayList5 != null) {
                arrayList3 = SK.d0(arrayList3, arrayList5);
            }
            this.i = arrayList3;
        }
        return X42.a;
    }

    public final void z(int i) {
        synchronized (AbstractC2731a52.b) {
            this.j = this.j.i(i);
        }
    }
}
