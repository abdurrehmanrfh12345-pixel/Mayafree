package defpackage;

import android.content.Context;
import android.view.View;

/* renamed from: Kc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1050Kc extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ Context O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ VO Q;
    public final /* synthetic */ InterfaceC4055fN1 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1050Kc(Context context, InterfaceC0543Ff0 interfaceC0543Ff0, RO ro, InterfaceC4055fN1 interfaceC4055fN1, int i, View view) {
        super(0);
        this.O = context;
        this.P = interfaceC0543Ff0;
        this.Q = ro;
        this.R = interfaceC4055fN1;
        this.S = i;
        this.T = view;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        InterfaceC1723Qo1 interfaceC1723Qo1 = (InterfaceC1723Qo1) this.T;
        return new C6445ov2(this.O, this.P, (RO) this.Q, this.R, this.S, interfaceC1723Qo1).getLayoutNode();
    }
}
