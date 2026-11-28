package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: s61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7239s61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ E61 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7239s61(E61 e61, CS cs) {
        super(2, cs);
        this.S = e61;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C7239s61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7239s61(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            ME1 me1 = MayaForegroundService.j6;
            C5740m61 c5740m61 = new C5740m61(this.S, 3);
            this.R = 1;
            if (me1.N.a(c5740m61, this) == enumC7579tT) {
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
