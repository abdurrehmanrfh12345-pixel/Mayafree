package defpackage;

import java.util.List;
import java.util.Map;

/* renamed from: u7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7741u7 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7741u7() {
        super(1);
        this.O = 14;
        this.P = C7711u.S;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, TG1] */
    public static final InterfaceC2639Zj1 c(InterfaceC0439Ef0 interfaceC0439Ef0, QG1 qg1, C1371Ne1 c1371Ne1, String str) {
        long longValue = ((Number) interfaceC0439Ef0.a()).longValue();
        ?? obj = new Object();
        obj.N = -1L;
        ?? obj2 = new Object();
        qg1.N = false;
        D72 b = c1371Ne1.b(str, "आज ऑफिस में मीटिंग बहुत लंबी चली और मुझे लगा कि शाम तक काम खत्म नहीं होगा लेकिन फिर टीम ने मिलकर", new HG0(interfaceC0439Ef0, longValue, (TG1) obj, (TG1) obj2, qg1));
        long longValue2 = ((Number) interfaceC0439Ef0.a()).longValue() - longValue;
        long j = (obj2.N * 1000) / 48000;
        if (b instanceof A72) {
            return new C2327Wj1(((A72) b).a, null);
        }
        if (qg1.N) {
            return new C2431Xj1(j > 0 ? longValue2 / j : 99.0d, Math.max(obj.N, 0L));
        }
        if (b instanceof C8994z72) {
            return new C2327Wj1("cut", null);
        }
        long j2 = obj.N;
        if (j < 1500 || j2 < 0) {
            return new C2327Wj1(AbstractC1815Rl1.f(j, "only ", " ms of speech was made"), null);
        }
        double d = longValue2 / j;
        return d <= 0.55d ? new C2535Yj1(d, j2, 0L, 12) : new C2431Xj1(d, j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0101, code lost:
    
        if (r8 < r6) goto L60;
     */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, QG1] */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        InterfaceC2639Zj1 c;
        boolean z;
        boolean z2;
        double d;
        boolean z3 = true;
        int i = 0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.P;
        switch (this.O) {
            case 0:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 1:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 2:
                C3934eu c3934eu = (C3934eu) obj;
                return c3934eu.b(new C3683du(i, new C1810Rk0(C5716m02.c(c3934eu.N.d()) / 78.0f, (InterfaceC0543Ff0) interfaceC0439Ef0.a(), i)));
            case 3:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 4:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 5:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 6:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 7:
                long j = ((C7891ui1) obj).a;
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 8:
                long j2 = ((C7891ui1) obj).a;
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 9:
                C1371Ne1 c1371Ne1 = (C1371Ne1) obj;
                Map map = C1395Nk1.a;
                String d2 = C1395Nk1.d("neutral", c1371Ne1.c);
                if (!c1371Ne1.a(d2)) {
                    return new C2327Wj1("the voice could not be primed", null);
                }
                D72 b = c1371Ne1.b(d2, "आज मौसम बहुत अच्छा है", MF0.T);
                if (b instanceof A72) {
                    return new C2327Wj1(((A72) b).a, null);
                }
                ?? obj2 = new Object();
                InterfaceC2639Zj1 c2 = c(interfaceC0439Ef0, obj2, c1371Ne1, d2);
                boolean z4 = c2 instanceof C2431Xj1;
                if (z4 && !obj2.N && !((z = (c = c(interfaceC0439Ef0, obj2, c1371Ne1, d2)) instanceof C2327Wj1))) {
                    boolean z5 = c2 instanceof C2327Wj1;
                    if (!z5 && (!((z2 = c instanceof C2535Yj1)) || (c2 instanceof C2535Yj1))) {
                        boolean z6 = c2 instanceof C2535Yj1;
                        if (!z6 || z2) {
                            double d3 = Double.MAX_VALUE;
                            if (z2) {
                                d = ((C2535Yj1) c).a;
                            } else if (c instanceof C2431Xj1) {
                                d = ((C2431Xj1) c).a;
                            } else {
                                if (!z) {
                                    throw new RuntimeException();
                                }
                                d = Double.MAX_VALUE;
                            }
                            if (z6) {
                                d3 = ((C2535Yj1) c2).a;
                            } else if (z4) {
                                d3 = ((C2431Xj1) c2).a;
                            } else if (!z5) {
                                throw new RuntimeException();
                            }
                            break;
                        }
                    }
                    c2 = c;
                }
                return c2;
            case 10:
                C5768mD1 c5768mD1 = new C5768mD1(((Number) interfaceC0439Ef0.a()).floatValue(), new ZG(0.0f, 1.0f), 0);
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.c;
                WA0 wa0 = AbstractC9081zT1.a[1];
                at1.a((C6332oT1) obj, c5768mD1);
                return c0589Fq2;
            case 11:
                long j3 = ((C7891ui1) obj).a;
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 12:
                return new C7891ui1(((C7891ui1) interfaceC0439Ef0.a()).a);
            case TYPE_UINT32_VALUE:
                List list = (List) obj;
                Float f = (Float) interfaceC0439Ef0.a();
                if (f == null) {
                    z3 = false;
                } else {
                    list.add(f);
                }
                return Boolean.valueOf(z3);
            case TYPE_ENUM_VALUE:
                return interfaceC0439Ef0.a();
            default:
                return new C7891ui1(((C7891ui1) interfaceC0439Ef0.a()).a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7741u7(InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC0439Ef0;
    }
}
