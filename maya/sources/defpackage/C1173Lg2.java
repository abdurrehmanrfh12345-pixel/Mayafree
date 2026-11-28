package defpackage;

import java.util.List;

/* renamed from: Lg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1173Lg2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ List U;
    public final /* synthetic */ C2663Zp1 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ C2663Zp1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1173Lg2(String str, List list, C2663Zp1 c2663Zp1, int i, C2663Zp1 c2663Zp12, CS cs) {
        super(2, cs);
        this.T = str;
        this.U = list;
        this.V = c2663Zp1;
        this.W = i;
        this.X = c2663Zp12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1173Lg2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1173Lg2(this.T, this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long longValue;
        long longValue2;
        int h;
        List list;
        C2609Zc c2609Zc;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C7002r92 c7002r92 = C7002r92.n0;
            this.S = 1;
            obj = AbstractC7542tJ2.h(c7002r92, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    longValue = this.R;
                    LX2.c(obj);
                    while (this.V.h() < this.T.length()) {
                        C1069Kg2 c1069Kg2 = new C1069Kg2(this.T, longValue, this.W, this.V);
                        this.R = longValue;
                        this.S = 2;
                        if (AbstractC7542tJ2.h(c1069Kg2, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    C7002r92 c7002r922 = C7002r92.o0;
                    this.S = 3;
                    obj = AbstractC7542tJ2.h(c7002r922, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    longValue2 = ((Number) obj).longValue();
                    do {
                        C2663Zp1 c2663Zp1 = this.X;
                        h = c2663Zp1.h();
                        list = this.U;
                        if (h < list.size()) {
                        }
                    } while (AbstractC7542tJ2.h(c2609Zc, this) != enumC7579tT);
                    return enumC7579tT;
                }
                if (i == 3) {
                    LX2.c(obj);
                    longValue2 = ((Number) obj).longValue();
                    do {
                        C2663Zp1 c2663Zp12 = this.X;
                        h = c2663Zp12.h();
                        list = this.U;
                        if (h < list.size()) {
                        }
                    } while (AbstractC7542tJ2.h(c2609Zc, this) != enumC7579tT);
                    return enumC7579tT;
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                longValue2 = this.R;
                LX2.c(obj);
                do {
                    C2663Zp1 c2663Zp122 = this.X;
                    h = c2663Zp122.h();
                    list = this.U;
                    if (h < list.size()) {
                        return C0589Fq2.a;
                    }
                    c2609Zc = new C2609Zc(longValue2, list, c2663Zp122, 4);
                    this.R = longValue2;
                    this.S = 4;
                } while (AbstractC7542tJ2.h(c2609Zc, this) != enumC7579tT);
                return enumC7579tT;
            }
            LX2.c(obj);
        }
        longValue = ((Number) obj).longValue();
        while (this.V.h() < this.T.length()) {
        }
        C7002r92 c7002r9222 = C7002r92.o0;
        this.S = 3;
        obj = AbstractC7542tJ2.h(c7002r9222, this);
        if (obj == enumC7579tT) {
        }
        longValue2 = ((Number) obj).longValue();
        do {
            C2663Zp1 c2663Zp1222 = this.X;
            h = c2663Zp1222.h();
            list = this.U;
            if (h < list.size()) {
            }
        } while (AbstractC7542tJ2.h(c2609Zc, this) != enumC7579tT);
        return enumC7579tT;
    }
}
