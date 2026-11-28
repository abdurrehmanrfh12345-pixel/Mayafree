package defpackage;

import java.util.List;

/* renamed from: kM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5303kM0 extends QK1 implements InterfaceC0959Jf0 {
    public OA1 P;
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC2640Zj2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5303kM0(InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        super(cs);
        this.S = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5303kM0) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5303kM0 c5303kM0 = new C5303kM0(this.S, cs);
        c5303kM0.R = obj;
        return c5303kM0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:6:0x0054). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        C0017Ad2 c0017Ad22;
        OA1 oa1;
        int size;
        int i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.Q;
        InterfaceC2640Zj2 interfaceC2640Zj2 = this.S;
        if (i2 == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.R;
            this.R = c0017Ad2;
            this.Q = 1;
            obj = AbstractC3380cg2.c(c0017Ad2, null, this, 2);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oa1 = this.P;
                c0017Ad22 = (C0017Ad2) this.R;
                LX2.c(obj);
                List list = ((HA1) obj).a;
                size = list.size();
                i = 0;
                while (i < size) {
                    OA1 oa12 = (OA1) list.get(i);
                    if (NA1.a(oa12.a, oa1.a) && oa12.d) {
                        this.R = c0017Ad22;
                        this.P = oa1;
                        this.Q = 2;
                        obj = c0017Ad22.b(IA1.O, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        List list2 = ((HA1) obj).a;
                        size = list2.size();
                        i = 0;
                        while (i < size) {
                        }
                    } else {
                        i++;
                    }
                }
                interfaceC2640Zj2.b();
                return C0589Fq2.a;
            }
            c0017Ad2 = (C0017Ad2) this.R;
            LX2.c(obj);
        }
        OA1 oa13 = (OA1) obj;
        long j = oa13.c;
        interfaceC2640Zj2.d();
        c0017Ad22 = c0017Ad2;
        oa1 = oa13;
        this.R = c0017Ad22;
        this.P = oa1;
        this.Q = 2;
        obj = c0017Ad22.b(IA1.O, this);
        if (obj == enumC7579tT) {
        }
        List list22 = ((HA1) obj).a;
        size = list22.size();
        i = 0;
        while (i < size) {
        }
        interfaceC2640Zj2.b();
        return C0589Fq2.a;
    }
}
