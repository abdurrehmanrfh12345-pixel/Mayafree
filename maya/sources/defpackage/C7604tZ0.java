package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: tZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7604tZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7604tZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C7604tZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7604tZ0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            throw new RuntimeException();
        }
        LX2.c(obj);
        M92 m92 = MayaForegroundService.D5;
        C6355oZ0 c6355oZ0 = new C6355oZ0(this.S, 0);
        this.R = 1;
        m92.a(c6355oZ0, this);
        return enumC7579tT;
    }
}
