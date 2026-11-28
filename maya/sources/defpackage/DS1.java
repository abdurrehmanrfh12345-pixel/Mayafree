package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class DS1 implements CS1 {
    public static final C4275gF2 l;
    public boolean a;
    public final ArrayList b = new ArrayList();
    public final C7871ud1 c;
    public final AtomicLong d;
    public InterfaceC0543Ff0 e;
    public InterfaceC1167Lf0 f;
    public InterfaceC1270Mf0 g;
    public InterfaceC0439Ef0 h;
    public InterfaceC0543Ff0 i;
    public InterfaceC0543Ff0 j;
    public final C3419cq1 k;

    static {
        C8807yN1 c8807yN1 = C8807yN1.a0;
        C3315cQ1 c3315cQ1 = C3315cQ1.l0;
        C4275gF2 c4275gF2 = AbstractC8057vN1.a;
        l = new C4275gF2(15, c8807yN1, c3315cQ1);
    }

    public DS1(long j) {
        C7871ud1 c7871ud1 = AbstractC3799eM0.a;
        this.c = new C7871ud1();
        this.d = new AtomicLong(j);
        this.k = AbstractC6217o03.g(AbstractC3799eM0.a, C7562tO2.d0);
    }

    public final C7871ud1 a() {
        return (C7871ud1) this.k.getValue();
    }

    public final boolean b(GD0 gd0, long j, long j2, XR1 xr1, boolean z) {
        InterfaceC1270Mf0 interfaceC1270Mf0 = this.g;
        if (interfaceC1270Mf0 != null) {
            return ((Boolean) interfaceC1270Mf0.g(Boolean.valueOf(z), gd0, new C7891ui1(j), new C7891ui1(j2), Boolean.FALSE, xr1)).booleanValue();
        }
        return true;
    }

    public final ArrayList c(GD0 gd0) {
        boolean z = this.a;
        ArrayList arrayList = this.b;
        if (!z) {
            XK.v(arrayList, new KL(new RM1(gd0, 2), 1));
            this.a = true;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        r14 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(C2507Yc1 c2507Yc1) {
        int i;
        long j = c2507Yc1.a;
        C7871ud1 c7871ud1 = this.c;
        if (c7871ud1.b(j)) {
            this.b.remove(c2507Yc1);
            long j2 = c2507Yc1.a;
            int hashCode = Long.hashCode(j2) * (-862048943);
            int i2 = hashCode ^ (hashCode << 16);
            int i3 = i2 & 127;
            int i4 = c7871ud1.d;
            int i5 = (i2 >>> 7) & i4;
            int i6 = 0;
            loop0: while (true) {
                long[] jArr = c7871ud1.a;
                int i7 = i5 >> 3;
                int i8 = (i5 & 7) << 3;
                long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
                long j4 = (i3 * 72340172838076673L) ^ j3;
                long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L);
                while (true) {
                    if (j5 == 0) {
                        break;
                    }
                    i = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                    if (c7871ud1.b[i] == j2) {
                        break loop0;
                    } else {
                        j5 &= j5 - 1;
                    }
                }
                i6 += 8;
                i5 = (i5 + i6) & i4;
            }
            if (i >= 0) {
                c7871ud1.e--;
                long[] jArr2 = c7871ud1.a;
                int i9 = c7871ud1.d;
                int i10 = i >> 3;
                int i11 = (i & 7) << 3;
                long j6 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
                jArr2[i10] = j6;
                jArr2[(((i - 7) & i9) + (i9 & 7)) >> 3] = j6;
                Object[] objArr = c7871ud1.c;
                Object obj = objArr[i];
                objArr[i] = null;
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.j;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(Long.valueOf(j2));
            }
        }
    }
}
