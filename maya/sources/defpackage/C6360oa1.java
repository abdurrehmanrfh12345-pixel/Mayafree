package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: oa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6360oa1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C9109za1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6360oa1(C9109za1 c9109za1, CS cs) {
        super(2, cs);
        this.S = c9109za1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6360oa1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6360oa1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(20000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C9109za1 c9109za1 = this.S;
        T5 t5 = c9109za1.l;
        if (t5 == null) {
            t5 = new T5(1, 56, "", null, H30.N);
        }
        T5 a = T5.a(t5, null, 0, "Model jawab dene me der laga raha hai, ruki hoon…", null, null, 55);
        c9109za1.l = a;
        MayaForegroundService.p6.i(a);
        return C0589Fq2.a;
    }
}
