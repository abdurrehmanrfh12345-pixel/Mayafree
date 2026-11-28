package defpackage;

import java.util.List;

/* renamed from: hA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4503hA extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public final /* synthetic */ LY1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4503hA(LY1 ly1, String str, String str2, String str3, String str4, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.T = ly1;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = str4;
        this.Y = interfaceC1367Nd1;
        this.Z = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4503hA) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4503hA(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Z;
        if (i == 0) {
            LX2.c(obj);
            LY1 ly1 = this.T;
            if (ly1 == null) {
                return c0589Fq2;
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.Y;
            long longValue = ((Number) interfaceC1367Nd12.getValue()).longValue();
            long j = ly1.a;
            if (j == longValue) {
                return c0589Fq2;
            }
            interfaceC1367Nd12.setValue(Long.valueOf(j));
            MY1 my1 = ly1.h;
            if (my1.f) {
                str = this.U;
            } else {
                int i2 = my1.h;
                if (i2 == 3) {
                    str = this.V;
                } else if (i2 == 2) {
                    str = this.W;
                } else {
                    List list = my1.c;
                    if (!list.isEmpty()) {
                        int size = list.size();
                        String str2 = this.X;
                        str = size > 1 ? AbstractC4244g8.k(str2, list.size(), " x") : str2;
                    } else {
                        str = null;
                    }
                }
            }
            if (str == null) {
                return c0589Fq2;
            }
            long a = ly1.a() + 120;
            this.R = str;
            this.S = 1;
            if (AbstractC4040fJ2.d(a, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            }
            str = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue(str);
        this.R = null;
        this.S = 2;
        if (AbstractC4040fJ2.d(1400L, this) == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd1.setValue(null);
        return c0589Fq2;
    }
}
