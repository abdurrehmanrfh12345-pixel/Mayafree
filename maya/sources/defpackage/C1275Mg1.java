package defpackage;

import android.content.Context;

/* renamed from: Mg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1275Mg1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ IW1 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1275Mg1(String str, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, IW1 iw1, Context context, int i) {
        super(0);
        this.O = i;
        this.P = str;
        this.Q = as;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = iw1;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                if (!TX2.b(this.P, "swift")) {
                    AS as = (AS) this.Q;
                    Boolean bool = Boolean.FALSE;
                    this.R.setValue(bool);
                    this.S.setValue(bool);
                    this.T.setValue("");
                    KX2.d(as, null, 0, new C1899Sg1(this.U, "", this.V, null), 3);
                }
                return C0589Fq2.a;
            default:
                if (!TX2.b(this.P, "gemini-3.8-live")) {
                    AS as2 = (AS) this.Q;
                    Boolean bool2 = Boolean.FALSE;
                    this.R.setValue(bool2);
                    this.S.setValue(bool2);
                    this.T.setValue("gemini-3.8-live");
                    KX2.d(as2, null, 0, new C1899Sg1(this.U, "gemini-3.8-live", this.V, null), 3);
                }
                return C0589Fq2.a;
        }
    }
}
