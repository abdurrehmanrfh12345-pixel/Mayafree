package defpackage;

import com.getmaya.android.ui.facelock.WatchmanActivity;

/* renamed from: yA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8756yA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ WatchmanActivity S;
    public final /* synthetic */ DA2 T;
    public final /* synthetic */ byte[] U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8756yA2(WatchmanActivity watchmanActivity, DA2 da2, byte[] bArr, CS cs) {
        super(2, cs);
        this.S = watchmanActivity;
        this.T = da2;
        this.U = bArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8756yA2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8756yA2(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (WatchmanActivity.n(this.S, this.T, this.U, this) == enumC7579tT) {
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
