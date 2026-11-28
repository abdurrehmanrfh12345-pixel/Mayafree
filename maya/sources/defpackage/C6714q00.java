package defpackage;

import java.util.List;

/* renamed from: q00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6714q00 extends QK1 implements InterfaceC0959Jf0 {
    public HA1 P;
    public int Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ UG1 T;
    public final /* synthetic */ UG1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6714q00(UG1 ug1, UG1 ug12, CS cs) {
        super(cs);
        this.T = ug1;
        this.U = ug12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6714q00) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6714q00 c6714q00 = new C6714q00(this.T, this.U, cs);
        c6714q00.S = obj;
        return c6714q00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0092, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3 A[EDGE_INSN: B:68:0x00c3->B:13:0x00c3 BREAK  A[LOOP:0: B:7:0x00b0->B:10:0x00c0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00a4 -> B:6:0x00a7). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        int i;
        Object obj2;
        int size;
        int i2;
        int size2;
        int i3;
        Object b;
        Object obj3;
        Object obj4;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.R;
        int i5 = 1;
        int i6 = 2;
        HA1 ha1 = null;
        if (i4 == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.S;
            i = 0;
            if (i != 0) {
            }
        } else if (i4 == 1) {
            i = this.Q;
            c0017Ad2 = (C0017Ad2) this.S;
            LX2.c(obj);
            obj2 = obj;
            HA1 ha12 = (HA1) obj2;
            List list = ha12.a;
            size = list.size();
            i2 = 0;
            while (true) {
                if (i2 >= size) {
                }
                i2++;
            }
            List list2 = ha12.a;
            size2 = list2.size();
            while (i3 < size2) {
            }
            IA1 ia1 = IA1.P;
            this.S = c0017Ad2;
            this.P = ha12;
            this.Q = i;
            this.R = i6;
            b = c0017Ad2.b(ia1, this);
            if (b != enumC7579tT) {
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.Q;
            HA1 ha13 = this.P;
            C0017Ad2 c0017Ad22 = (C0017Ad2) this.S;
            LX2.c(obj);
            b = obj;
            List list3 = ((HA1) b).a;
            int size3 = list3.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size3) {
                    break;
                }
                if (((OA1) list3.get(i7)).b()) {
                    i = i5;
                    break;
                }
                i7++;
            }
            UG1 ug1 = this.T;
            boolean f = AbstractC8463x00.f(ha13, ((OA1) ug1.N).a);
            UG1 ug12 = this.U;
            List list4 = ha13.a;
            if (!f) {
                int size4 = list4.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list4.get(i8);
                    if (((OA1) obj4).d) {
                        break;
                    }
                    i8++;
                }
                OA1 oa1 = (OA1) obj4;
                if (oa1 != null) {
                    ug1.N = oa1;
                    ug12.N = oa1;
                } else {
                    i = i5;
                    c0017Ad2 = c0017Ad22;
                    ha1 = null;
                    if (i != 0) {
                        return C0589Fq2.a;
                    }
                    IA1 ia12 = IA1.O;
                    this.S = c0017Ad2;
                    this.P = ha1;
                    this.Q = i;
                    this.R = i5;
                    obj2 = c0017Ad2.b(ia12, this);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    HA1 ha122 = (HA1) obj2;
                    List list5 = ha122.a;
                    size = list5.size();
                    i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            i = i5;
                            break;
                        }
                        if (!AbstractC2827aT2.c((OA1) list5.get(i2))) {
                            break;
                        }
                        i2++;
                    }
                    List list22 = ha122.a;
                    size2 = list22.size();
                    for (i3 = 0; i3 < size2; i3++) {
                        OA1 oa12 = (OA1) list22.get(i3);
                        if (oa12.b() || AbstractC2827aT2.g(oa12, c0017Ad2.R.j0, c0017Ad2.e())) {
                            break;
                        }
                    }
                    IA1 ia13 = IA1.P;
                    this.S = c0017Ad2;
                    this.P = ha122;
                    this.Q = i;
                    this.R = i6;
                    b = c0017Ad2.b(ia13, this);
                    if (b != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0017Ad22 = c0017Ad2;
                    ha13 = ha122;
                    List list32 = ((HA1) b).a;
                    int size32 = list32.size();
                    int i72 = 0;
                    while (true) {
                        if (i72 >= size32) {
                        }
                        i72++;
                    }
                    UG1 ug13 = this.T;
                    boolean f2 = AbstractC8463x00.f(ha13, ((OA1) ug13.N).a);
                    UG1 ug122 = this.U;
                    List list42 = ha13.a;
                    if (!f2) {
                        int size5 = list42.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size5) {
                                obj3 = null;
                                break;
                            }
                            obj3 = list42.get(i9);
                            if (NA1.a(((OA1) obj3).a, ((OA1) ug13.N).a)) {
                                break;
                            }
                            i9++;
                        }
                        ug122.N = obj3;
                    }
                }
            }
            c0017Ad2 = c0017Ad22;
            i5 = 1;
            i6 = 2;
            ha1 = null;
            if (i != 0) {
            }
        }
    }
}
