package defpackage;

import java.util.Arrays;

/* renamed from: xY1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C8601xY1 extends AbstractC8462x0 implements InterfaceC1160Ld1, InterfaceC1047Kb0, InterfaceC2206Vf0 {
    public final int R;
    public final int S;
    public final int T;
    public Object[] U;
    public long V;
    public long W;
    public int X;
    public int Y;

    public C8601xY1(int i, int i2, int i3) {
        this.R = i;
        this.S = i2;
        this.T = i3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(7:(2:3|(10:5|6|7|(2:9|(1:(1:(7:13|14|15|16|17|(2:18|(9:26|(2:31|32)|34|(1:36)|15|16|17|18|(0)(1:20))(0))|23)(2:37|38))(5:39|40|17|(2:18|(0)(0))|23))(4:41|42|43|44))(1:55)|45|46|16|17|(2:18|(0)(0))|23))|45|46|16|17|(2:18|(0)(0))|23)|57|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0038, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0031, B:18:0x0077, B:20:0x007f, B:28:0x0092, B:31:0x0099, B:32:0x009d, B:34:0x009e, B:40:0x004b), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r5v1, types: [x0] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [xY1] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [Lb0] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [y0] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [yY1] */
    /* JADX WARN: Type inference failed for: r9v8, types: [yY1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ac -> B:15:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(C8601xY1 c8601xY1, InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        C8351wY1 c8351wY1;
        EnumC7579tT enumC7579tT;
        int i;
        ?? r5;
        InterfaceC1151Lb0 interfaceC1151Lb02;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        InterfaceC1974Sz0 interfaceC1974Sz02;
        InterfaceC1151Lb0 interfaceC1151Lb03;
        Object u;
        C8851yY1 c8851yY1;
        try {
            if (cs instanceof C8351wY1) {
                c8351wY1 = (C8351wY1) cs;
                int i2 = c8351wY1.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c8351wY1.W = i2 - Integer.MIN_VALUE;
                    Object obj = c8351wY1.U;
                    enumC7579tT = EnumC7579tT.N;
                    i = c8351wY1.W;
                    if (i != 0) {
                        LX2.c(obj);
                        interfaceC1151Lb02 = interfaceC1151Lb0;
                        interfaceC1151Lb0 = (C8851yY1) c8601xY1.c();
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                interfaceC1974Sz02 = c8351wY1.T;
                                C8851yY1 c8851yY12 = c8351wY1.S;
                                interfaceC1151Lb03 = c8351wY1.R;
                                C8601xY1 c8601xY12 = c8351wY1.Q;
                                LX2.c(obj);
                                r5 = c8601xY12;
                                interfaceC1151Lb0 = c8851yY12;
                                do {
                                    u = r5.u(interfaceC1151Lb0);
                                    if (u == AbstractC4315gP2.a) {
                                    }
                                } while (r5.h(interfaceC1151Lb0, c8351wY1) != enumC7579tT);
                                return;
                            }
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC1974Sz02 = c8351wY1.T;
                            C8851yY1 c8851yY13 = c8351wY1.S;
                            interfaceC1151Lb03 = c8351wY1.R;
                            C8601xY1 c8601xY13 = c8351wY1.Q;
                            LX2.c(obj);
                            C8601xY1 c8601xY14 = c8601xY13;
                            C8851yY1 c8851yY14 = c8851yY13;
                            interfaceC1151Lb02 = interfaceC1151Lb03;
                            interfaceC1974Sz0 = interfaceC1974Sz02;
                            c8601xY1 = c8601xY14;
                            c8851yY1 = c8851yY14;
                            r5 = c8601xY1;
                            interfaceC1974Sz02 = interfaceC1974Sz0;
                            interfaceC1151Lb03 = interfaceC1151Lb02;
                            interfaceC1151Lb0 = c8851yY1;
                            do {
                                u = r5.u(interfaceC1151Lb0);
                                if (u == AbstractC4315gP2.a) {
                                    if (interfaceC1974Sz02 != null && !interfaceC1974Sz02.c()) {
                                        throw interfaceC1974Sz02.W();
                                    }
                                    c8351wY1.Q = r5;
                                    c8351wY1.R = interfaceC1151Lb03;
                                    c8351wY1.S = interfaceC1151Lb0;
                                    c8351wY1.T = interfaceC1974Sz02;
                                    c8351wY1.W = 3;
                                    c8601xY14 = r5;
                                    c8851yY14 = interfaceC1151Lb0;
                                    if (interfaceC1151Lb03.n(u, c8351wY1) == enumC7579tT) {
                                        return;
                                    }
                                    interfaceC1151Lb02 = interfaceC1151Lb03;
                                    interfaceC1974Sz0 = interfaceC1974Sz02;
                                    c8601xY1 = c8601xY14;
                                    c8851yY1 = c8851yY14;
                                    r5 = c8601xY1;
                                    interfaceC1974Sz02 = interfaceC1974Sz0;
                                    interfaceC1151Lb03 = interfaceC1151Lb02;
                                    interfaceC1151Lb0 = c8851yY1;
                                    u = r5.u(interfaceC1151Lb0);
                                    if (u == AbstractC4315gP2.a) {
                                        c8351wY1.Q = r5;
                                        c8351wY1.R = interfaceC1151Lb03;
                                        c8351wY1.S = interfaceC1151Lb0;
                                        c8351wY1.T = interfaceC1974Sz02;
                                        c8351wY1.W = 2;
                                    }
                                }
                            } while (r5.h(interfaceC1151Lb0, c8351wY1) != enumC7579tT);
                            return;
                        }
                        interfaceC1151Lb0 = c8351wY1.S;
                        InterfaceC1151Lb0 interfaceC1151Lb04 = c8351wY1.R;
                        C8601xY1 c8601xY15 = c8351wY1.Q;
                        try {
                            LX2.c(obj);
                            interfaceC1151Lb02 = interfaceC1151Lb04;
                            c8601xY1 = c8601xY15;
                            interfaceC1151Lb0 = interfaceC1151Lb0;
                        } catch (Throwable th) {
                            th = th;
                            r5 = c8601xY15;
                            r5.f(interfaceC1151Lb0);
                            throw th;
                        }
                    }
                    interfaceC1974Sz0 = (InterfaceC1974Sz0) c8351wY1.O.P(C1779Rc1.S);
                    c8851yY1 = interfaceC1151Lb0;
                    r5 = c8601xY1;
                    interfaceC1974Sz02 = interfaceC1974Sz0;
                    interfaceC1151Lb03 = interfaceC1151Lb02;
                    interfaceC1151Lb0 = c8851yY1;
                    do {
                        u = r5.u(interfaceC1151Lb0);
                        if (u == AbstractC4315gP2.a) {
                        }
                    } while (r5.h(interfaceC1151Lb0, c8351wY1) != enumC7579tT);
                    return;
                }
            }
            interfaceC1974Sz0 = (InterfaceC1974Sz0) c8351wY1.O.P(C1779Rc1.S);
            c8851yY1 = interfaceC1151Lb0;
            r5 = c8601xY1;
            interfaceC1974Sz02 = interfaceC1974Sz0;
            interfaceC1151Lb03 = interfaceC1151Lb02;
            interfaceC1151Lb0 = c8851yY1;
            do {
                u = r5.u(interfaceC1151Lb0);
                if (u == AbstractC4315gP2.a) {
                }
            } while (r5.h(interfaceC1151Lb0, c8351wY1) != enumC7579tT);
            return;
        } catch (Throwable th2) {
            r5 = c8601xY1;
            th = th2;
            r5.f(interfaceC1151Lb0);
            throw th;
        }
        c8351wY1 = new C8351wY1(c8601xY1, cs);
        Object obj2 = c8351wY1.U;
        enumC7579tT = EnumC7579tT.N;
        i = c8351wY1.W;
        if (i != 0) {
        }
    }

    @Override // defpackage.InterfaceC1047Kb0
    public final Object a(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        j(this, interfaceC1151Lb0, cs);
        return EnumC7579tT.N;
    }

    @Override // defpackage.InterfaceC2206Vf0
    public final InterfaceC1047Kb0 b(InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        return AbstractC4315gP2.g(this, interfaceC5580lT, i, i2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [yY1, y0, java.lang.Object] */
    @Override // defpackage.AbstractC8462x0
    public final AbstractC8712y0 d() {
        ?? obj = new Object();
        obj.a = -1L;
        return obj;
    }

    @Override // defpackage.AbstractC8462x0
    public final AbstractC8712y0[] e() {
        return new C8851yY1[2];
    }

    public final Object h(C8851yY1 c8851yY1, C8351wY1 c8351wY1) {
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(c8351wY1));
        c1865Ry.w();
        synchronized (this) {
            if (t(c8851yY1) < 0) {
                c8851yY1.b = c1865Ry;
            } else {
                c1865Ry.k(C0589Fq2.a);
            }
        }
        Object u = c1865Ry.u();
        return u == EnumC7579tT.N ? u : C0589Fq2.a;
    }

    public final void i() {
        if (this.S != 0 || this.Y > 1) {
            Object[] objArr = this.U;
            while (this.Y > 0) {
                long q = q();
                int i = this.X;
                int i2 = this.Y;
                if (objArr[((int) ((q + (i + i2)) - 1)) & (objArr.length - 1)] != AbstractC4315gP2.a) {
                    return;
                }
                this.Y = i2 - 1;
                AbstractC4315gP2.e(objArr, q() + this.X + this.Y, null);
            }
        }
    }

    public final void k() {
        AbstractC8712y0[] abstractC8712y0Arr;
        AbstractC4315gP2.e(this.U, q(), null);
        this.X--;
        long q = q() + 1;
        if (this.V < q) {
            this.V = q;
        }
        if (this.W < q) {
            if (this.O != 0 && (abstractC8712y0Arr = this.N) != null) {
                for (AbstractC8712y0 abstractC8712y0 : abstractC8712y0Arr) {
                    if (abstractC8712y0 != null) {
                        C8851yY1 c8851yY1 = (C8851yY1) abstractC8712y0;
                        long j = c8851yY1.a;
                        if (j >= 0 && j < q) {
                            c8851yY1.a = q;
                        }
                    }
                }
            }
            this.W = q;
        }
    }

    public final void l(Object obj) {
        int i = this.X + this.Y;
        Object[] objArr = this.U;
        if (objArr == null) {
            objArr = r(null, 0, 2);
        } else if (i >= objArr.length) {
            objArr = r(objArr, i, objArr.length * 2);
        }
        AbstractC4315gP2.e(objArr, q() + i, obj);
    }

    @Override // defpackage.InterfaceC1160Ld1
    public final void m() {
        synchronized (this) {
            v(q() + this.X, this.W, q() + this.X, q() + this.X + this.Y);
        }
    }

    @Override // defpackage.InterfaceC1151Lb0
    public final Object n(Object obj, CS cs) {
        CS[] csArr;
        C8101vY1 c8101vY1;
        if (o(obj)) {
            return C0589Fq2.a;
        }
        C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
        c1865Ry.w();
        CS[] csArr2 = AbstractC7583tU.a;
        synchronized (this) {
            try {
                if (s(obj)) {
                    c1865Ry.k(C0589Fq2.a);
                    csArr = p(csArr2);
                    c8101vY1 = null;
                } else {
                    C8101vY1 c8101vY12 = new C8101vY1(this, this.X + this.Y + q(), obj, c1865Ry);
                    l(c8101vY12);
                    this.Y++;
                    if (this.S == 0) {
                        csArr2 = p(csArr2);
                    }
                    csArr = csArr2;
                    c8101vY1 = c8101vY12;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c8101vY1 != null) {
            AbstractC7602tY2.b(c1865Ry, new C1034Jy(c8101vY1, 2));
        }
        for (CS cs2 : csArr) {
            if (cs2 != null) {
                cs2.k(C0589Fq2.a);
            }
        }
        Object u = c1865Ry.u();
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        if (u != enumC7579tT) {
            u = C0589Fq2.a;
        }
        return u == enumC7579tT ? u : C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1160Ld1
    public final boolean o(Object obj) {
        int i;
        boolean z;
        CS[] csArr = AbstractC7583tU.a;
        synchronized (this) {
            if (s(obj)) {
                csArr = p(csArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (CS cs : csArr) {
            if (cs != null) {
                cs.k(C0589Fq2.a);
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CS[] p(CS[] csArr) {
        AbstractC8712y0[] abstractC8712y0Arr;
        C8851yY1 c8851yY1;
        C1865Ry c1865Ry;
        int length = csArr.length;
        if (this.O != 0 && (abstractC8712y0Arr = this.N) != null) {
            int length2 = abstractC8712y0Arr.length;
            int i = 0;
            csArr = csArr;
            while (i < length2) {
                AbstractC8712y0 abstractC8712y0 = abstractC8712y0Arr[i];
                if (abstractC8712y0 != null && (c1865Ry = (c8851yY1 = (C8851yY1) abstractC8712y0).b) != null && t(c8851yY1) >= 0) {
                    int length3 = csArr.length;
                    csArr = csArr;
                    if (length >= length3) {
                        csArr = Arrays.copyOf(csArr, Math.max(2, csArr.length * 2));
                    }
                    csArr[length] = c1865Ry;
                    c8851yY1.b = null;
                    length++;
                }
                i++;
                csArr = csArr;
            }
        }
        return csArr;
    }

    public final long q() {
        return Math.min(this.W, this.V);
    }

    public final Object[] r(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i2];
        this.U = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long q = q();
        for (int i3 = 0; i3 < i; i3++) {
            long j = i3 + q;
            AbstractC4315gP2.e(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean s(Object obj) {
        int i = this.O;
        int i2 = this.R;
        if (i == 0) {
            if (i2 != 0) {
                l(obj);
                int i3 = this.X + 1;
                this.X = i3;
                if (i3 > i2) {
                    k();
                }
                this.W = q() + this.X;
            }
            return true;
        }
        int i4 = this.X;
        int i5 = this.S;
        if (i4 >= i5 && this.W <= this.V) {
            int C = AbstractC8195vw.C(this.T);
            if (C == 0) {
                return false;
            }
            if (C == 2) {
                return true;
            }
        }
        l(obj);
        int i6 = this.X + 1;
        this.X = i6;
        if (i6 > i5) {
            k();
        }
        long q = q() + this.X;
        long j = this.V;
        if (((int) (q - j)) > i2) {
            v(j + 1, this.W, q() + this.X, q() + this.X + this.Y);
        }
        return true;
    }

    public final long t(C8851yY1 c8851yY1) {
        long j = c8851yY1.a;
        if (j < q() + this.X) {
            return j;
        }
        if (this.S <= 0 && j <= q() && this.Y != 0) {
            return j;
        }
        return -1L;
    }

    public final Object u(C8851yY1 c8851yY1) {
        Object obj;
        CS[] csArr = AbstractC7583tU.a;
        synchronized (this) {
            try {
                long t = t(c8851yY1);
                if (t < 0) {
                    obj = AbstractC4315gP2.a;
                } else {
                    long j = c8851yY1.a;
                    Object obj2 = this.U[((int) t) & (r0.length - 1)];
                    if (obj2 instanceof C8101vY1) {
                        obj2 = ((C8101vY1) obj2).P;
                    }
                    c8851yY1.a = t + 1;
                    Object obj3 = obj2;
                    csArr = w(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (CS cs : csArr) {
            if (cs != null) {
                cs.k(C0589Fq2.a);
            }
        }
        return obj;
    }

    public final void v(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long q = q(); q < min; q++) {
            AbstractC4315gP2.e(this.U, q, null);
        }
        this.V = j;
        this.W = j2;
        this.X = (int) (j3 - min);
        this.Y = (int) (j4 - j3);
    }

    public final CS[] w(long j) {
        long j2;
        long j3;
        CS[] csArr;
        long j4;
        AbstractC8712y0[] abstractC8712y0Arr;
        long j5 = this.W;
        CS[] csArr2 = AbstractC7583tU.a;
        if (j > j5) {
            return csArr2;
        }
        long q = q();
        long j6 = this.X + q;
        int i = this.S;
        if (i == 0 && this.Y > 0) {
            j6++;
        }
        if (this.O != 0 && (abstractC8712y0Arr = this.N) != null) {
            for (AbstractC8712y0 abstractC8712y0 : abstractC8712y0Arr) {
                if (abstractC8712y0 != null) {
                    long j7 = ((C8851yY1) abstractC8712y0).a;
                    if (j7 >= 0 && j7 < j6) {
                        j6 = j7;
                    }
                }
            }
        }
        if (j6 <= this.W) {
            return csArr2;
        }
        long q2 = q() + this.X;
        int min = this.O > 0 ? Math.min(this.Y, i - ((int) (q2 - j6))) : this.Y;
        long j8 = this.Y + q2;
        R50 r50 = AbstractC4315gP2.a;
        if (min > 0) {
            CS[] csArr3 = new CS[min];
            Object[] objArr = this.U;
            long j9 = q2;
            int i2 = 0;
            while (true) {
                if (q2 >= j8) {
                    j2 = j6;
                    j3 = j8;
                    break;
                }
                j2 = j6;
                Object obj = objArr[((int) q2) & (objArr.length - 1)];
                if (obj != r50) {
                    C8101vY1 c8101vY1 = (C8101vY1) obj;
                    int i3 = i2 + 1;
                    j3 = j8;
                    csArr3[i2] = c8101vY1.Q;
                    AbstractC4315gP2.e(objArr, q2, r50);
                    AbstractC4315gP2.e(objArr, j9, c8101vY1.P);
                    j4 = 1;
                    j9++;
                    if (i3 >= min) {
                        break;
                    }
                    i2 = i3;
                } else {
                    j3 = j8;
                    j4 = 1;
                }
                q2 += j4;
                j6 = j2;
                j8 = j3;
            }
            csArr = csArr3;
            q2 = j9;
        } else {
            j2 = j6;
            j3 = j8;
            csArr = csArr2;
        }
        int i4 = (int) (q2 - q);
        long j10 = this.O == 0 ? q2 : j2;
        long max = Math.max(this.V, q2 - Math.min(this.R, i4));
        if (i == 0 && max < j3) {
            if (TX2.b(this.U[((int) max) & (r0.length - 1)], r50)) {
                q2++;
                max++;
            }
        }
        v(max, j10, q2, j3);
        i();
        return (csArr.length == 0) ^ true ? p(csArr) : csArr;
    }
}
