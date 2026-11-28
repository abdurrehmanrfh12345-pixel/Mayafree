package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: u61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7739u61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ E61 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7739u61(E61 e61, CS cs) {
        super(2, cs);
        this.S = e61;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C7739u61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7739u61(this.S, cs);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, TG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            ?? obj2 = new Object();
            ME1 me1 = MayaForegroundService.l6;
            C7655tm c7655tm = (C7655tm) me1.N.getValue();
            obj2.N = c7655tm != null ? c7655tm.a : 0L;
            C3112bc0 c3112bc0 = new C3112bc0(4, (Object) obj2, this.S);
            this.R = 1;
            if (me1.N.a(c3112bc0, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        throw new RuntimeException();
    }
}
