package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: mw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5949mw2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5949mw2(int i, Context context, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd1, int i2) {
        super(0);
        this.O = i2;
        this.P = i;
        this.Q = context;
        this.R = c3417cq;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                if (this.P != 1) {
                    Context context = this.Q;
                    SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                    edit.putString("llm_routing", "fastest");
                    edit.apply();
                    B7.d.a();
                    AbstractC1444Nw2.g(this.R, context, this.S);
                }
                return C0589Fq2.a;
            default:
                if (this.P != 2) {
                    Context context2 = this.Q;
                    SharedPreferences.Editor edit2 = context2.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                    edit2.putString("llm_routing", "default");
                    edit2.apply();
                    B7.d.a();
                    AbstractC1444Nw2.g(this.R, context2, this.S);
                }
                return C0589Fq2.a;
        }
    }
}
