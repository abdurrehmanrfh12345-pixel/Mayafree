package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Sk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1915Sk1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C2227Vk1 O;
    public final /* synthetic */ List P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ TG1 R;
    public final /* synthetic */ TG1 S;
    public final /* synthetic */ TG1 T;
    public final /* synthetic */ QG1 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ String X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ TG1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1915Sk1(int i, long j, long j2, long j3, C2227Vk1 c2227Vk1, QG1 qg1, TG1 tg1, TG1 tg12, TG1 tg13, TG1 tg14, String str, ArrayList arrayList, boolean z) {
        super(1);
        this.O = c2227Vk1;
        this.P = arrayList;
        this.Q = i;
        this.R = tg1;
        this.S = tg12;
        this.T = tg13;
        this.U = qg1;
        this.V = j;
        this.W = j2;
        this.X = str;
        this.Y = z;
        this.Z = j3;
        this.a0 = tg14;
    }

    public static final void c(TG1 tg1, C2227Vk1 c2227Vk1, QG1 qg1, long j, ArrayList arrayList, long j2, String str, boolean z, long j3, TG1 tg12, TG1 tg13, byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        if (tg1.N < 0) {
            tg1.N = ((Number) c2227Vk1.T.a()).longValue();
        }
        if (!qg1.N && j > 0 && ((Number) c2227Vk1.T.a()).longValue() - tg1.N < j) {
            arrayList.add(bArr);
        } else {
            e(arrayList, qg1, c2227Vk1, j2, str, tg1, j, z, j3, tg12, tg13);
            f(qg1, c2227Vk1, j2, str, tg1, j, z, j3, tg12, tg13, bArr);
        }
    }

    public static final void e(ArrayList arrayList, QG1 qg1, C2227Vk1 c2227Vk1, long j, String str, TG1 tg1, long j2, boolean z, long j3, TG1 tg12, TG1 tg13) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((byte[]) it.next()).length;
        }
        byte[] bArr = new byte[i];
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            byte[] bArr2 = (byte[]) it2.next();
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        arrayList.clear();
        f(qg1, c2227Vk1, j, str, tg1, j2, z, j3, tg12, tg13, bArr);
    }

    public static final void f(QG1 qg1, C2227Vk1 c2227Vk1, long j, String str, TG1 tg1, long j2, boolean z, long j3, TG1 tg12, TG1 tg13, byte[] bArr) {
        if (!qg1.N) {
            qg1.N = true;
            InterfaceC0543Ff0 interfaceC0543Ff0 = c2227Vk1.R;
            InterfaceC0439Ef0 interfaceC0439Ef0 = c2227Vk1.T;
            long longValue = ((Number) interfaceC0439Ef0.a()).longValue() - j;
            int length = str.length();
            long j4 = tg1.N;
            if (j4 < 0) {
                j4 = ((Number) interfaceC0439Ef0.a()).longValue();
            }
            StringBuilder sb = new StringBuilder("VOICE hunter_local first-audio ms=");
            sb.append(longValue);
            sb.append(" chars=");
            sb.append(length);
            YK1.f(sb, " made_ms=", j4 - j, " hold_ms=");
            sb.append(j2);
            sb.append(" first=");
            sb.append(z);
            sb.append(" ahead_ms=");
            sb.append(j3);
            interfaceC0543Ff0.l(sb.toString());
        }
        long longValue2 = ((Number) c2227Vk1.T.a()).longValue();
        c2227Vk1.Q.l(bArr);
        long j5 = tg12.N;
        InterfaceC0439Ef0 interfaceC0439Ef02 = c2227Vk1.T;
        tg12.N = (((Number) interfaceC0439Ef02.a()).longValue() - longValue2) + j5;
        tg13.N += bArr.length;
        int length2 = bArr.length;
        long longValue3 = ((Number) interfaceC0439Ef02.a()).longValue() - tg12.N;
        C6006nA1 c6006nA1 = c2227Vk1.h0;
        if (length2 <= 0) {
            c6006nA1.getClass();
            return;
        }
        long j6 = (length2 * 1000000) / c6006nA1.a;
        long j7 = longValue3 * 1000;
        c6006nA1.a(longValue3);
        if (c6006nA1.b) {
            if (c6006nA1.c < 0) {
                c6006nA1.c = longValue3;
            }
            long j8 = c6006nA1.d + j6;
            c6006nA1.d = j8;
            if (j8 >= 200000) {
                c6006nA1.b = false;
                c6006nA1.e = j7 + j8;
                c6006nA1.d = 0L;
                c6006nA1.c = -1L;
            }
        } else {
            long j9 = c6006nA1.e;
            if (j9 < j7) {
                long j10 = (j7 - j9) / 1000;
                if (c6006nA1.f && j10 >= 5) {
                    c6006nA1.g++;
                    c6006nA1.h += j10;
                    c6006nA1.i = Math.max(c6006nA1.i, j10);
                }
                c6006nA1.e = j7;
            }
            c6006nA1.e += j6;
        }
        c6006nA1.f = true;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, TG1] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        TG1 tg1;
        C1915Sk1 c1915Sk1;
        C1371Ne1 c1371Ne1;
        D72 d72;
        TG1 tg12;
        TG1 tg13;
        long j2;
        long j3;
        String str;
        boolean z;
        int i;
        int i2;
        byte[] b;
        C1915Sk1 c1915Sk12 = this;
        C1371Ne1 c1371Ne12 = (C1371Ne1) obj;
        long longValue = ((Number) c1915Sk12.O.T.a()).longValue();
        D72 d722 = B72.a;
        ArrayList arrayList = new ArrayList();
        ?? obj2 = new Object();
        obj2.N = -1L;
        TG1 tg14 = obj2;
        for (C1291Mk1 c1291Mk1 : c1915Sk12.P) {
            if (c1915Sk12.O.b0.get() != c1915Sk12.Q || c1915Sk12.O.c0) {
                j = longValue;
                tg1 = tg14;
                d722 = C8994z72.a;
                break;
            }
            C2227Vk1 c2227Vk1 = c1915Sk12.O;
            c2227Vk1.m0.a(((Number) c2227Vk1.T.a()).longValue());
            String str2 = c1291Mk1.a;
            String str3 = c1291Mk1.b;
            C2227Vk1 c2227Vk12 = c1915Sk12.O;
            j = longValue;
            tg1 = tg14;
            C1371Ne1 c1371Ne13 = c1371Ne12;
            D72 b2 = c1371Ne13.b(str2, str3, new C1811Rk1(c1915Sk12.Q, c1915Sk12.V, c1915Sk12.W, c1915Sk12.Z, c2227Vk12, c1915Sk12.U, c1915Sk12.T, tg1, c1915Sk12.S, c1915Sk12.a0, c1915Sk12.X, arrayList, c1915Sk12.Y));
            if ((b2 instanceof C8994z72) || (b2 instanceof A72)) {
                c1915Sk1 = this;
                d722 = b2;
                break;
            }
            if (c1915Sk12.O.b0.get() != c1915Sk12.Q || c1915Sk12.O.c0) {
                c1371Ne1 = c1371Ne13;
                d72 = b2;
            } else {
                C2227Vk1 c2227Vk13 = c1915Sk12.O;
                QG1 qg1 = c1915Sk12.U;
                long j4 = c1915Sk12.V;
                long j5 = c1915Sk12.W;
                String str4 = c1915Sk12.X;
                boolean z2 = c1915Sk12.Y;
                c1371Ne1 = c1371Ne13;
                long j6 = c1915Sk12.Z;
                TG1 tg15 = c1915Sk12.S;
                TG1 tg16 = c1915Sk12.a0;
                TT1 tt1 = c2227Vk13.m0;
                d72 = b2;
                long longValue2 = ((Number) c2227Vk13.T.a()).longValue();
                if (tt1.v == 1) {
                    b = TT1.w;
                    i2 = 1;
                    j2 = j4;
                    tg12 = tg16;
                    j3 = j5;
                    str = str4;
                    z = z2;
                    tg13 = tg15;
                    i = 0;
                } else {
                    int i3 = tt1.l;
                    if (i3 > 0) {
                        tt1.l = 0;
                        tg12 = tg16;
                        tt1.e(tt1.k, 0, i3);
                    } else {
                        tg12 = tg16;
                    }
                    int C = AbstractC8195vw.C(tt1.v);
                    C1391Nj1 c1391Nj1 = tt1.m;
                    C1391Nj1 c1391Nj12 = tt1.h;
                    tg13 = tg15;
                    if (C != 2) {
                        if (C != 3) {
                            j2 = j4;
                            j3 = j5;
                            str = str4;
                            z = z2;
                        } else {
                            z = z2;
                            int min = Math.min(c1391Nj12.b, Math.max(0, tt1.c - tt1.o)) & (-2);
                            if (min > 0) {
                                int min2 = Math.min(tt1.e, min);
                                byte[] bArr = c1391Nj12.a;
                                int i4 = min - min2;
                                int i5 = min2 / 2;
                                str = str4;
                                int i6 = 0;
                                while (i6 < i5) {
                                    int i7 = (i6 * 2) + i4;
                                    int i8 = i6 + 1;
                                    long j7 = j4;
                                    int i9 = (int) (((bArr[i7] & 255) | (bArr[r12] << 8)) * (1.0d - (i8 / i5)));
                                    bArr[i7] = (byte) i9;
                                    bArr[i7 + 1] = (byte) (i9 >> 8);
                                    j5 = j5;
                                    j4 = j7;
                                    i5 = i5;
                                    i6 = i8;
                                }
                                j2 = j4;
                                j3 = j5;
                                c1391Nj1.a(c1391Nj12.a, 0, min);
                            } else {
                                j2 = j4;
                                j3 = j5;
                                str = str4;
                            }
                            tt1.s += c1391Nj12.b - min;
                        }
                        i = 0;
                    } else {
                        j2 = j4;
                        j3 = j5;
                        str = str4;
                        z = z2;
                        c1391Nj1.getClass();
                        i = 0;
                        c1391Nj1.a(c1391Nj12.a, 0, c1391Nj12.b);
                    }
                    c1391Nj12.b = i;
                    tt1.j = i;
                    i2 = 1;
                    tt1.v = 1;
                    b = tt1.b(longValue2);
                }
                if (c2227Vk13.r0) {
                    if (((b.length == 0 ? i2 : i) ^ 1) != 0) {
                        b = c2227Vk13.o0.b(b.length, b);
                    }
                }
                c(tg1, c2227Vk13, qg1, j2, arrayList, j3, str, z, j6, tg13, tg12, b);
            }
            c1915Sk12 = this;
            c1371Ne12 = c1371Ne1;
            tg14 = tg1;
            d722 = d72;
            longValue = j;
        }
        j = longValue;
        tg1 = tg14;
        c1915Sk1 = this;
        C2227Vk1 c2227Vk14 = c1915Sk1.O;
        if (c2227Vk14.r0 && !(d722 instanceof C8994z72) && !(d722 instanceof A72) && c2227Vk14.b0.get() == c1915Sk1.Q && !c1915Sk1.O.c0) {
            C2227Vk1 c2227Vk15 = c1915Sk1.O;
            c(tg1, c2227Vk15, c1915Sk1.U, c1915Sk1.V, arrayList, c1915Sk1.W, c1915Sk1.X, c1915Sk1.Y, c1915Sk1.Z, c1915Sk1.S, c1915Sk1.a0, c2227Vk15.o0.a());
        }
        if (!(d722 instanceof C8994z72) && !(d722 instanceof A72) && c1915Sk1.O.b0.get() == c1915Sk1.Q && !c1915Sk1.O.c0) {
            e(arrayList, c1915Sk1.U, c1915Sk1.O, c1915Sk1.W, c1915Sk1.X, tg1, c1915Sk1.V, c1915Sk1.Y, c1915Sk1.Z, c1915Sk1.S, c1915Sk1.a0);
        }
        c1915Sk1.R.N = (((Number) c1915Sk1.O.T.a()).longValue() - j) - c1915Sk1.S.N;
        return d722;
    }
}
