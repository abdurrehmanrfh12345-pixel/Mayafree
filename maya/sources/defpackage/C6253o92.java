package defpackage;

import android.content.Context;

/* renamed from: o92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6253o92 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ W82 T;
    public /* synthetic */ long U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC0439Ef0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C6253o92(Context context, AbstractC5016jD0 abstractC5016jD0, CS cs, int i) {
        super(3, cs);
        this.R = i;
        this.V = context;
        this.W = (InterfaceC0439Ef0) abstractC5016jD0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        W82 w82 = (W82) obj;
        Number number = (Number) obj2;
        switch (this.R) {
            case 0:
                long longValue = number.longValue();
                C7252s92 c7252s92 = (C7252s92) this.W;
                C6253o92 c6253o92 = new C6253o92(this.V, c7252s92, (CS) obj3, 0);
                c6253o92.T = w82;
                c6253o92.U = longValue;
                return c6253o92.u(C0589Fq2.a);
            default:
                long longValue2 = number.longValue();
                C7252s92 c7252s922 = (C7252s92) this.W;
                C6253o92 c6253o922 = new C6253o92(this.V, c7252s922, (CS) obj3, 1);
                c6253o922.T = w82;
                c6253o922.U = longValue2;
                return c6253o922.u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    W82 w82 = this.T;
                    long j = this.U;
                    C0460Ek1 f = C7752u92.a.f(this.V);
                    this.S = 1;
                    obj = KX2.h(f.k, new C7899uk1(f, w82, this.W, j, null), this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            default:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    W82 w822 = this.T;
                    long j2 = this.U;
                    C0460Ek1 f2 = C7752u92.a.f(this.V);
                    this.S = 1;
                    obj = KX2.h(f2.k, new C7899uk1(f2, w822, this.W, j2, null), this);
                    if (obj == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
        }
    }
}
