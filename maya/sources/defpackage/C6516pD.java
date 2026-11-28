package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: pD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6516pD extends QK1 implements InterfaceC0959Jf0 {
    public OA1 P;
    public InterfaceC0543Ff0 Q;
    public float R;
    public float S;
    public int T;
    public int U;
    public int V;
    public long W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ J92 a0;
    public final /* synthetic */ J92 b0;
    public final /* synthetic */ C2663Zp1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ C2663Zp1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;
    public final /* synthetic */ C2663Zp1 g0;
    public final /* synthetic */ J92 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6516pD(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd13, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd14, C2663Zp1 c2663Zp13, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(cs);
        this.Z = z;
        this.a0 = interfaceC1367Nd1;
        this.b0 = interfaceC1367Nd12;
        this.c0 = c2663Zp1;
        this.d0 = interfaceC1367Nd13;
        this.e0 = c2663Zp12;
        this.f0 = interfaceC1367Nd14;
        this.g0 = c2663Zp13;
        this.h0 = interfaceC1367Nd15;
    }

    public static final boolean x(InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd13, int i, int i2, boolean z) {
        int i3 = AbstractC7515tD.c;
        List list = (List) interfaceC1367Nd1.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int intValue = ((Number) obj).intValue();
            if ((intValue & 63) == i && ((intValue >> 6) & 63) == i2) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        AbstractC7515tD.b(-1, c2663Zp1);
        if (arrayList.size() > 1) {
            interfaceC1367Nd12.setValue(arrayList);
            return true;
        }
        if (z) {
            c2663Zp12.i(((Number) arrayList.get(0)).intValue());
        }
        ((InterfaceC0543Ff0) interfaceC1367Nd13.getValue()).l(arrayList.get(0));
        return true;
    }

    public static final int y(float f, float f2, boolean z, long j) {
        int e = (int) ((C7891ui1.e(j) - f) / f2);
        int f3 = (int) ((C7891ui1.f(j) - f) / f2);
        if (C7891ui1.e(j) < f || C7891ui1.f(j) < f || e < 0 || e >= 8 || f3 < 0 || f3 >= 8) {
            return -1;
        }
        if (z) {
            e = 7 - e;
        }
        if (!z) {
            f3 = 7 - f3;
        }
        return (f3 * 8) + e;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6516pD) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6516pD c6516pD = new C6516pD(this.Z, (InterfaceC1367Nd1) this.a0, (InterfaceC1367Nd1) this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, (InterfaceC1367Nd1) this.h0, cs);
        c6516pD.Y = obj;
        return c6516pD;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x01d0, code lost:
    
        if (x((defpackage.InterfaceC1367Nd1) r17, r2, r32.f0, r32.g0, (defpackage.InterfaceC1367Nd1) r1, r2.h(), r12, false) == false) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00f8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e1 -> B:6:0x00e4). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        Object c;
        int i;
        C0017Ad2 c0017Ad22;
        int i2;
        int i3;
        OA1 oa1;
        float f;
        float f2;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        int i4;
        long j;
        Object b;
        OA1 oa12;
        J92 j92;
        boolean z;
        long j2;
        int i5;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i6 = this.X;
        J92 j922 = this.b0;
        boolean z2 = this.Z;
        C2663Zp1 c2663Zp1 = this.c0;
        if (i6 == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.Y;
            this.Y = c0017Ad2;
            this.X = 1;
            c = AbstractC3380cg2.c(c0017Ad2, null, this, 3);
            if (c == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.W;
                i2 = this.V;
                i4 = this.U;
                i3 = this.T;
                f = this.S;
                f2 = this.R;
                interfaceC0543Ff0 = this.Q;
                oa1 = this.P;
                c0017Ad22 = (C0017Ad2) this.Y;
                LX2.c(obj);
                b = obj;
                oa12 = (OA1) SK.M(((HA1) b).a);
                EnumC7579tT enumC7579tT2 = enumC7579tT;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.d0;
                long j3 = j;
                C2663Zp1 c2663Zp12 = this.e0;
                if (oa12 == null) {
                    i5 = i4;
                    j92 = j922;
                    z = z2;
                    j2 = j3;
                } else {
                    boolean z3 = oa12.d;
                    j92 = j922;
                    z = z2;
                    j2 = oa12.c;
                    if (z3) {
                        int i7 = AbstractC7515tD.c;
                        if (c2663Zp1.h() >= 0) {
                            oa12.a();
                        }
                        int i8 = i4;
                        if (c2663Zp1.h() < 0 || C7891ui1.d(C7891ui1.h(j2, oa1.c)) <= c0017Ad22.g().d()) {
                            i4 = i8;
                            j = j2;
                            enumC7579tT = enumC7579tT2;
                            j922 = j92;
                            z2 = z;
                        } else {
                            interfaceC1367Nd1.setValue(new C7891ui1(j2));
                            AbstractC7515tD.b(c2663Zp1.h(), c2663Zp12);
                            oa12.a();
                            i4 = i8;
                            j = j2;
                            enumC7579tT = enumC7579tT2;
                            j922 = j92;
                            z2 = z;
                            i2 = 1;
                        }
                        this.Y = c0017Ad22;
                        this.P = oa1;
                        this.Q = interfaceC0543Ff0;
                        this.R = f2;
                        this.S = f;
                        this.T = i3;
                        this.U = i4;
                        this.V = i2;
                        this.W = j;
                        this.X = 2;
                        b = c0017Ad22.b(IA1.O, this);
                        if (b == enumC7579tT) {
                            return enumC7579tT;
                        }
                        oa12 = (OA1) SK.M(((HA1) b).a);
                        EnumC7579tT enumC7579tT22 = enumC7579tT;
                        InterfaceC1367Nd1 interfaceC1367Nd12 = this.d0;
                        long j32 = j;
                        C2663Zp1 c2663Zp122 = this.e0;
                        if (oa12 == null) {
                        }
                    } else {
                        i5 = i4;
                    }
                }
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (interfaceC0543Ff0 == null) {
                    if (i3 >= 0) {
                        interfaceC0543Ff0.l(new Integer(i3));
                    }
                    return c0589Fq2;
                }
                int i9 = AbstractC7515tD.c;
                int h = c2663Zp1.h();
                c2663Zp1.i(-1);
                interfaceC1367Nd12.setValue(null);
                J92 j923 = this.h0;
                if (i2 != 0) {
                    if (!x((InterfaceC1367Nd1) j92, this.e0, this.f0, this.g0, (InterfaceC1367Nd1) j923, h, y(f2, f, z, j2), true)) {
                        AbstractC7515tD.b(-1, c2663Zp122);
                    }
                } else {
                    if (c2663Zp122.h() >= 0 && i3 >= 0) {
                        C2663Zp1 c2663Zp13 = this.e0;
                    }
                    if (i5 != 0) {
                        if (c2663Zp122.h() == i3) {
                            i3 = -1;
                        }
                        AbstractC7515tD.b(i3, c2663Zp122);
                    } else {
                        AbstractC7515tD.b(-1, c2663Zp122);
                    }
                }
                return c0589Fq2;
            }
            c0017Ad2 = (C0017Ad2) this.Y;
            LX2.c(obj);
            c = obj;
        }
        OA1 oa13 = (OA1) c;
        float f3 = (int) (c0017Ad2.R.j0 >> 32);
        float f4 = 0.0f * f3;
        float f5 = (f3 - (2 * f4)) / 8.0f;
        int y = y(f4, f5, z2, oa13.c);
        int i10 = AbstractC7515tD.c;
        InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) this.a0.getValue();
        if (y >= 0) {
            List list = (List) j922.getValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if ((((Number) it.next()).intValue() & 63) == y) {
                        i = 1;
                        break;
                    }
                }
            }
        }
        i = 0;
        if (i != 0 && interfaceC0543Ff02 == null) {
            c2663Zp1.i(y);
        }
        long j4 = oa13.c;
        c0017Ad22 = c0017Ad2;
        i2 = 0;
        i3 = y;
        oa1 = oa13;
        int i11 = i;
        f = f5;
        f2 = f4;
        interfaceC0543Ff0 = interfaceC0543Ff02;
        i4 = i11;
        j = j4;
        this.Y = c0017Ad22;
        this.P = oa1;
        this.Q = interfaceC0543Ff0;
        this.R = f2;
        this.S = f;
        this.T = i3;
        this.U = i4;
        this.V = i2;
        this.W = j;
        this.X = 2;
        b = c0017Ad22.b(IA1.O, this);
        if (b == enumC7579tT) {
        }
        oa12 = (OA1) SK.M(((HA1) b).a);
        EnumC7579tT enumC7579tT222 = enumC7579tT;
        InterfaceC1367Nd1 interfaceC1367Nd122 = this.d0;
        long j322 = j;
        C2663Zp1 c2663Zp1222 = this.e0;
        if (oa12 == null) {
        }
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (interfaceC0543Ff0 == null) {
        }
    }
}
