package defpackage;

import java.util.ArrayList;

/* renamed from: Rk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1811Rk1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2227Vk1 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ TG1 Q;
    public final /* synthetic */ TG1 R;
    public final /* synthetic */ QG1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ ArrayList U;
    public final /* synthetic */ long V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ TG1 Z;
    public final /* synthetic */ TG1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1811Rk1(int i, long j, long j2, long j3, C2227Vk1 c2227Vk1, QG1 qg1, TG1 tg1, TG1 tg12, TG1 tg13, TG1 tg14, String str, ArrayList arrayList, boolean z) {
        super(2);
        this.O = c2227Vk1;
        this.P = i;
        this.Q = tg1;
        this.R = tg12;
        this.S = qg1;
        this.T = j;
        this.U = arrayList;
        this.V = j2;
        this.W = str;
        this.X = z;
        this.Y = j3;
        this.Z = tg13;
        this.a0 = tg14;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fa  */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        boolean z;
        long j;
        int i;
        int i2;
        int i3;
        long j2;
        boolean z2;
        boolean z3;
        boolean z4;
        byte[] bArr = (byte[]) obj;
        int intValue = ((Number) obj2).intValue();
        if (this.O.b0.get() != this.P || this.O.c0) {
            z = false;
        } else {
            this.Q.N += intValue;
            C2227Vk1 c2227Vk1 = this.O;
            TG1 tg1 = this.R;
            QG1 qg1 = this.S;
            long j3 = this.T;
            ArrayList arrayList = this.U;
            long j4 = this.V;
            String str = this.W;
            boolean z5 = this.X;
            long j5 = this.Y;
            TG1 tg12 = this.Z;
            TG1 tg13 = this.a0;
            TT1 tt1 = c2227Vk1.m0;
            long longValue = ((Number) c2227Vk1.T.a()).longValue();
            if (tt1.v == 1) {
                tt1.a(longValue);
            }
            int i4 = tt1.l;
            byte[] bArr2 = tt1.k;
            int i5 = tt1.b;
            if (i4 > 0) {
                i2 = Math.min(i5 - i4, intValue);
                j = j4;
                i = 0;
                System.arraycopy(bArr, 0, bArr2, tt1.l, i2);
                int i6 = tt1.l + i2;
                tt1.l = i6;
                if (i6 == i5) {
                    tt1.l = 0;
                    tt1.e(bArr2, 0, i5);
                }
            } else {
                j = j4;
                i = 0;
                i2 = 0;
            }
            while (true) {
                i3 = intValue - i2;
                if (i3 < i5) {
                    break;
                }
                tt1.e(bArr, i2, i5);
                i2 += i5;
            }
            if (i2 < intValue) {
                System.arraycopy(bArr, i2, bArr2, i, i3);
                tt1.l = i3;
            }
            if (tt1.v == 4) {
                C1391Nj1 c1391Nj1 = tt1.h;
                if (c1391Nj1.b > 0) {
                    long max = Math.max((tt1.r / 1000) - longValue, 0L);
                    C1391Nj1 c1391Nj12 = tt1.m;
                    j2 = j3;
                    if (((c1391Nj12.b * 1000) / (tt1.a * 2)) + max <= 80) {
                        int i7 = tt1.o;
                        int i8 = c1391Nj1.b;
                        tt1.o = i7 + i8;
                        z2 = false;
                        c1391Nj12.a(c1391Nj1.a, 0, i8);
                        c1391Nj1.b = 0;
                        byte[] b = tt1.b(longValue);
                        if (c2227Vk1.r0) {
                            if (b.length == 0) {
                                z3 = true;
                                z4 = true;
                            } else {
                                z4 = z2;
                                z3 = true;
                            }
                            if (!z4) {
                                b = c2227Vk1.o0.b(b.length, b);
                            }
                        } else {
                            z3 = true;
                        }
                        C1915Sk1.c(tg1, c2227Vk1, qg1, j2, arrayList, j, str, z5, j5, tg12, tg13, b);
                        z = z3;
                    }
                    z2 = false;
                    byte[] b2 = tt1.b(longValue);
                    if (c2227Vk1.r0) {
                    }
                    C1915Sk1.c(tg1, c2227Vk1, qg1, j2, arrayList, j, str, z5, j5, tg12, tg13, b2);
                    z = z3;
                }
            }
            j2 = j3;
            z2 = false;
            byte[] b22 = tt1.b(longValue);
            if (c2227Vk1.r0) {
            }
            C1915Sk1.c(tg1, c2227Vk1, qg1, j2, arrayList, j, str, z5, j5, tg12, tg13, b22);
            z = z3;
        }
        return Boolean.valueOf(z);
    }
}
