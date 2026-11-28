package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: n8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5996n8 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C5996n8(Context context, AbstractC5016jD0 abstractC5016jD0, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = context;
        this.Q = (InterfaceC0439Ef0) abstractC5016jD0;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                EnumC8867yc1 enumC8867yc1 = (EnumC8867yc1) obj;
                SharedPreferences.Editor e = AbstractC8195vw.e(0, this.P, "maya_agentic");
                e.putString("live_voice_model", enumC8867yc1.N);
                e.apply();
                B7.d.a();
                EnumC8867yc1 enumC8867yc12 = AbstractC9117zc1.a;
                AbstractC9117zc1.a = enumC8867yc1;
                this.R.setValue(enumC8867yc1);
                this.Q.a();
                return C0589Fq2.a;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Context context = this.P;
                SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                edit.putBoolean("llm_think", booleanValue);
                edit.apply();
                B7.d.a();
                AbstractC1444Nw2.g(this.Q, context, this.R);
                return C0589Fq2.a;
        }
    }
}
