package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;

/* renamed from: Ow1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1547Ow1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;
    public final /* synthetic */ BroadcastReceiver.PendingResult V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1547Ow1(Context context, String str, BroadcastReceiver.PendingResult pendingResult, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = str;
        this.V = pendingResult;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1547Ow1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1547Ow1 c1547Ow1 = new C1547Ow1(this.T, this.U, this.V, cs);
        c1547Ow1.S = obj;
        return c1547Ow1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        BroadcastReceiver.PendingResult pendingResult = this.V;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                C0204By1 n = C0204By1.Y.n(this.T);
                String str = this.U;
                this.S = interfaceC7329sT;
                this.R = 1;
                if (n.e(str, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        try {
            pendingResult.finish();
        } catch (Throwable unused2) {
        }
        return C0589Fq2.a;
    }
}
