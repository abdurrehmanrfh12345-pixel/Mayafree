package defpackage;

import android.content.Context;

/* renamed from: Lj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1184Lj1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1287Mj1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC0543Ff0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184Lj1(C1287Mj1 c1287Mj1, String str, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.S = c1287Mj1;
        this.T = str;
        this.U = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1184Lj1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1184Lj1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1080Kj1 c1080Kj1 = C1080Kj1.a;
            C1287Mj1 c1287Mj1 = this.S;
            Context context = c1287Mj1.a;
            Object obj2 = c1287Mj1.b;
            this.R = 1;
            obj = c1080Kj1.g(context, this.T, obj2, this.U, this);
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
    }
}
