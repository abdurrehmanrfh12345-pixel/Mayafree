package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: Nr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1424Nr2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2360Wr2 S;
    public final /* synthetic */ JZ T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1424Nr2(C2360Wr2 c2360Wr2, HZ hz, Context context, CS cs) {
        super(2, cs);
        this.S = c2360Wr2;
        this.T = hz;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1424Nr2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1424Nr2(this.S, (HZ) this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            File file = ((HZ) this.T).a;
            this.R = 1;
            if (C2360Wr2.b(this.S, file, this.U, this) == enumC7579tT) {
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
