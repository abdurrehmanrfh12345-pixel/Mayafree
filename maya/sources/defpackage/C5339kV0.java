package defpackage;

import com.getmaya.android.MayaApplication;

/* renamed from: kV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5339kV0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaApplication T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5339kV0(MayaApplication mayaApplication, CS cs) {
        super(2, cs);
        this.T = mayaApplication;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5339kV0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5339kV0 c5339kV0 = new C5339kV0(this.T, cs);
        c5339kV0.S = obj;
        return c5339kV0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                throw new RuntimeException();
            }
            LX2.c(obj);
            MayaApplication mayaApplication = this.T;
            M92 m92 = C4536hI0.w.r(mayaApplication).g;
            C5862mb c5862mb = new C5862mb(mayaApplication, 5);
            this.R = 1;
            m92.a(c5862mb, this);
            return enumC7579tT;
        } catch (Throwable unused) {
            return C0589Fq2.a;
        }
    }
}
