package defpackage;

import android.content.Context;

/* renamed from: yd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8870yd0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C9120zd0 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C6121nd0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8870yd0(Context context, C6121nd0 c6121nd0, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c6121nd0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8870yd0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8870yd0(this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C9120zd0 c9120zd0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C9120zd0 c9120zd02 = C9120zd0.a;
            this.R = c9120zd02;
            this.S = 1;
            Object a = C9120zd0.a(this.T, this.U, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
            c9120zd0 = c9120zd02;
            obj = a;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9120zd0 = this.R;
            LX2.c(obj);
        }
        C9120zd0 c9120zd03 = C9120zd0.a;
        c9120zd0.getClass();
        C9120zd0.b((InterfaceC8370wd0) obj);
        return C0589Fq2.a;
    }
}
