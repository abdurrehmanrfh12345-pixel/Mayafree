package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: m8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5746m8 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5746m8(Context context, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                SharedPreferences.Editor edit = this.P.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                edit.putString("voice", "live");
                edit.apply();
                B7.d.a();
                this.Q.a();
                return C0589Fq2.a;
            case 1:
                SharedPreferences.Editor edit2 = this.P.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                edit2.putString("voice", "live");
                edit2.apply();
                B7.d.a();
                this.Q.a();
                return C0589Fq2.a;
            case 2:
                C0767Hj0.X = true;
                new Thread(new RunnableC2971b3(this.P, 2), "hstt-retire").start();
                this.Q.a();
                return C0589Fq2.a;
            default:
                SharedPreferences.Editor edit3 = this.P.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                edit3.putString("voice", "ultra");
                edit3.apply();
                B7.d.a();
                this.Q.a();
                return C0589Fq2.a;
        }
    }
}
