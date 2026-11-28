package defpackage;

import android.content.Context;

/* renamed from: dh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3635dh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3635dh2(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3635dh2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3635dh2(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            C4395gj2 c4395gj2 = C4395gj2.a;
            C0973Ji2 j = C4395gj2.j(this.S, "find \"/data/data/com.termux/files/home/.maya/live\" -name '*.log' -mmin +2880 -delete 2>/dev/null; echo MAYA_LIVE_READ-clean");
            if (j == null) {
                return c0589Fq2;
            }
            this.R = 1;
            if (c4395gj2.b(j, 10000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
