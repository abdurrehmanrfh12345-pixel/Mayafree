package defpackage;

import com.getmaya.android.MainActivity;

/* renamed from: fP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4062fP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MainActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4062fP0(MainActivity mainActivity, CS cs) {
        super(2, cs);
        this.S = mainActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4062fP0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4062fP0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C4536hI0 c4536hI0 = this.S.h0;
            if (c4536hI0 == null) {
                c4536hI0 = null;
            }
            this.R = 1;
            C2566Yr0 c2566Yr0 = C4536hI0.w;
            if (c4536hI0.C(300000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
