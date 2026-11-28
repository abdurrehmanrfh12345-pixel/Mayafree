package defpackage;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* loaded from: classes.dex */
public final class EO extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ HO S;
    public final /* synthetic */ ScrollCaptureSession T;
    public final /* synthetic */ Rect U;
    public final /* synthetic */ Consumer V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EO(HO ho, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, CS cs) {
        super(2, cs);
        this.S = ho;
        this.T = scrollCaptureSession;
        this.U = rect;
        this.V = consumer;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((EO) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new EO(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            ScrollCaptureSession scrollCaptureSession = this.T;
            Rect rect = this.U;
            C0099Ay0 c0099Ay0 = new C0099Ay0(rect.left, rect.top, rect.right, rect.bottom);
            this.R = 1;
            obj = HO.a(this.S, scrollCaptureSession, c0099Ay0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        this.V.accept(VU2.e((C0099Ay0) obj));
        return C0589Fq2.a;
    }
}
