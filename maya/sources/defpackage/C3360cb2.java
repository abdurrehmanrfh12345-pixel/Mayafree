package defpackage;

import java.util.List;

/* renamed from: cb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3360cb2 extends QK1 implements InterfaceC0959Jf0 {
    public OA1 P;
    public IA1 Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C3861eb2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3360cb2(C3861eb2 c3861eb2, CS cs) {
        super(cs);
        this.T = c3861eb2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3360cb2) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3360cb2 c3360cb2 = new C3360cb2(this.T, cs);
        c3360cb2.S = obj;
        return c3360cb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0158 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0164  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0156 -> B:7:0x0159). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00c6 -> B:28:0x00c9). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        Object b;
        C0017Ad2 c0017Ad22;
        IA1 ia1;
        OA1 oa1;
        Object b2;
        List list;
        int size;
        int i;
        C0017Ad2 c0017Ad23;
        Object obj2;
        OA1 oa12;
        OA1 oa13;
        C0017Ad2 c0017Ad24;
        Object b3;
        int size2;
        int i2;
        Object obj3;
        OA1 oa14;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        IA1 ia12 = IA1.N;
        C3861eb2 c3861eb2 = this.T;
        int i4 = 2;
        if (i3 == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.S;
            this.S = c0017Ad2;
            this.R = 1;
            b = AbstractC3380cg2.b(c0017Ad2, true, ia12, this);
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i3 == 1) {
            c0017Ad2 = (C0017Ad2) this.S;
            LX2.c(obj);
            b = obj;
        } else {
            if (i3 == 2) {
                ia1 = this.Q;
                oa1 = this.P;
                c0017Ad22 = (C0017Ad2) this.S;
                LX2.c(obj);
                b2 = obj;
                list = ((HA1) b2).a;
                size = list.size();
                i = 0;
                while (true) {
                    if (i >= size) {
                        c0017Ad23 = c0017Ad22;
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i);
                    OA1 oa15 = (OA1) obj2;
                    List list2 = list;
                    if (!oa15.b()) {
                        c0017Ad23 = c0017Ad22;
                        if (NA1.a(oa15.a, oa1.a) && oa15.d) {
                            break;
                        }
                    } else {
                        c0017Ad23 = c0017Ad22;
                    }
                    i++;
                    c0017Ad22 = c0017Ad23;
                    list = list2;
                }
                oa12 = (OA1) obj2;
                if (oa12 != null) {
                    if (oa12.b - oa1.b < c0017Ad23.g().c()) {
                        if (C7891ui1.d(C7891ui1.h(oa12.c, oa1.c)) <= c0017Ad23.g().e()) {
                            c0017Ad22 = c0017Ad23;
                            i4 = 2;
                            this.S = c0017Ad22;
                            this.P = oa1;
                            this.Q = ia1;
                            this.R = i4;
                            b2 = c0017Ad22.b(ia1, this);
                            if (b2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            list = ((HA1) b2).a;
                            size = list.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                }
                                i++;
                                c0017Ad22 = c0017Ad23;
                                list = list2;
                            }
                            oa12 = (OA1) obj2;
                            if (oa12 != null) {
                            }
                        }
                        if (oa12 != null || !((Boolean) c3861eb2.c0.a()).booleanValue()) {
                            return c0589Fq2;
                        }
                        oa12.a();
                        oa13 = oa1;
                        c0017Ad24 = c0017Ad23;
                        this.S = c0017Ad24;
                        this.P = oa13;
                        this.Q = null;
                        this.R = 3;
                        b3 = c0017Ad24.b(ia12, this);
                        if (b3 == enumC7579tT) {
                        }
                        List list3 = ((HA1) b3).a;
                        size2 = list3.size();
                        i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                            }
                            i2++;
                        }
                        oa14 = (OA1) obj3;
                        if (oa14 == null) {
                        }
                    }
                }
                oa12 = null;
                if (oa12 != null) {
                }
                return c0589Fq2;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oa13 = this.P;
            c0017Ad24 = (C0017Ad2) this.S;
            LX2.c(obj);
            b3 = obj;
            List list32 = ((HA1) b3).a;
            size2 = list32.size();
            i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    obj3 = null;
                    break;
                }
                obj3 = list32.get(i2);
                OA1 oa16 = (OA1) obj3;
                if (!oa16.b()) {
                    if (NA1.a(oa16.a, oa13.a) && oa16.d) {
                        break;
                    }
                }
                i2++;
            }
            oa14 = (OA1) obj3;
            if (oa14 == null) {
                return c0589Fq2;
            }
            oa14.a();
            this.S = c0017Ad24;
            this.P = oa13;
            this.Q = null;
            this.R = 3;
            b3 = c0017Ad24.b(ia12, this);
            if (b3 == enumC7579tT) {
                return enumC7579tT;
            }
            List list322 = ((HA1) b3).a;
            size2 = list322.size();
            i2 = 0;
            while (true) {
                if (i2 >= size2) {
                }
                i2++;
            }
            oa14 = (OA1) obj3;
            if (oa14 == null) {
            }
        }
        OA1 oa17 = (OA1) b;
        if (!AbstractC5333kT2.j(oa17.i, 3) && !AbstractC5333kT2.j(oa17.i, 4)) {
            return c0589Fq2;
        }
        long j = oa17.c;
        c0017Ad22 = c0017Ad2;
        ia1 = (c3861eb2.d0 || ((C7891ui1.e(j) > 0.0f ? 1 : (C7891ui1.e(j) == 0.0f ? 0 : -1)) >= 0 && (C7891ui1.e(j) > ((float) ((int) (c0017Ad2.R.j0 >> 32))) ? 1 : (C7891ui1.e(j) == ((float) ((int) (c0017Ad2.R.j0 >> 32))) ? 0 : -1)) < 0 && (C7891ui1.f(j) > 0.0f ? 1 : (C7891ui1.f(j) == 0.0f ? 0 : -1)) >= 0 && (C7891ui1.f(j) > ((float) ((int) (c0017Ad2.R.j0 & 4294967295L))) ? 1 : (C7891ui1.f(j) == ((float) ((int) (c0017Ad2.R.j0 & 4294967295L))) ? 0 : -1)) < 0)) ? ia12 : IA1.O;
        oa1 = oa17;
        this.S = c0017Ad22;
        this.P = oa1;
        this.Q = ia1;
        this.R = i4;
        b2 = c0017Ad22.b(ia1, this);
        if (b2 == enumC7579tT) {
        }
        list = ((HA1) b2).a;
        size = list.size();
        i = 0;
        while (true) {
            if (i >= size) {
            }
            i++;
            c0017Ad22 = c0017Ad23;
            list = list2;
        }
        oa12 = (OA1) obj2;
        if (oa12 != null) {
        }
        oa12 = null;
        if (oa12 != null) {
        }
        return c0589Fq2;
    }
}
