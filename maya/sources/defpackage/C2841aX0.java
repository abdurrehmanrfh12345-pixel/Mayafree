package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: aX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2841aX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ T5 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2841aX0(T5 t5, CS cs) {
        super(2, cs);
        this.S = t5;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2841aX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2841aX0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(6000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        T5 t5 = this.S;
        if (t5 != null) {
            M92 m92 = MayaForegroundService.p6;
            T5 t52 = (T5) m92.getValue();
            if (TX2.b(t52 != null ? t52.a : null, t5.a)) {
                m92.i(null);
            }
        }
        return C0589Fq2.a;
    }
}
