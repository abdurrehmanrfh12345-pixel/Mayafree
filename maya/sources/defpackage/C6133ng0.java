package defpackage;

import android.content.Context;

/* renamed from: ng0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6133ng0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C6383og0 R;
    public int S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6133ng0(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6133ng0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6133ng0(this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C6383og0 c6383og0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C6383og0 c6383og02 = C6383og0.a;
            this.R = c6383og02;
            this.S = 1;
            Object a = C6383og0.a(this.T, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
            c6383og0 = c6383og02;
            obj = a;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6383og0 = this.R;
            LX2.c(obj);
        }
        C6383og0 c6383og03 = C6383og0.a;
        c6383og0.getClass();
        C6383og0.c((InterfaceC5633lg0) obj);
        return C0589Fq2.a;
    }
}
