package defpackage;

import android.content.Context;

/* renamed from: oB0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6259oB0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public C6675pq2 S;
    public int T;
    public final /* synthetic */ C4006fB0 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6259oB0(C4006fB0 c4006fB0, Context context, String str, CS cs) {
        super(2, cs);
        this.U = c4006fB0;
        this.V = context;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6259oB0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6259oB0(this.U, this.V, this.W, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a6  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String c;
        Object h;
        C6675pq2 c6675pq2;
        C3004bB0 c3004bB0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str = this.W;
        Context context = this.V;
        C4006fB0 c4006fB0 = this.U;
        if (i == 0) {
            LX2.c(obj);
            c4006fB0.d.setValue(null);
            c = c4006fB0.c();
            if (AbstractC2396Xa2.p(c)) {
                c4006fB0.d(false);
                return c0589Fq2;
            }
            IW1.g.getClass();
            if (UU1.b(c) != null) {
                c4006fB0.d(false);
                this.T = 1;
                if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                AS as = AbstractC2102Uf0.a;
                AbstractC2102Uf0.b(context, "KEYGUIDE check outcome=wrong_text from=" + str);
                return c0589Fq2;
            }
            c4006fB0.d(true);
            this.R = c;
            this.T = 2;
            if (AbstractC4040fJ2.d(500L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            C3004bB0 c3004bB02 = C3004bB0.a;
            C6675pq2 c6675pq22 = new C6675pq2(context);
            this.R = c3004bB02;
            this.S = c6675pq22;
            this.T = 3;
            h = KX2.h(AbstractC7349sY.b, new C9123ze(c, null), this);
            if (h != enumC7579tT) {
            }
        } else {
            if (i == 1) {
                LX2.c(obj);
                AS as2 = AbstractC2102Uf0.a;
                AbstractC2102Uf0.b(context, "KEYGUIDE check outcome=wrong_text from=" + str);
                return c0589Fq2;
            }
            if (i == 2) {
                c = (String) this.R;
                LX2.c(obj);
                C3004bB0 c3004bB022 = C3004bB0.a;
                C6675pq2 c6675pq222 = new C6675pq2(context);
                this.R = c3004bB022;
                this.S = c6675pq222;
                this.T = 3;
                h = KX2.h(AbstractC7349sY.b, new C9123ze(c, null), this);
                if (h != enumC7579tT) {
                    return enumC7579tT;
                }
                c6675pq2 = c6675pq222;
                c3004bB0 = c3004bB022;
                obj = h;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6675pq2 = this.S;
                c3004bB0 = (C3004bB0) this.R;
                LX2.c(obj);
            }
        }
        c3004bB0.getClass();
        C2753aB0 a = C3004bB0.a(c6675pq2, (InterfaceC8873ye) obj);
        c4006fB0.d.setValue(a);
        c4006fB0.d(false);
        AS as3 = AbstractC2102Uf0.a;
        AbstractC2102Uf0.b(context, "KEYGUIDE check outcome=" + AbstractC3637di0.g(a.a) + " from=" + str);
        return c0589Fq2;
    }
}
