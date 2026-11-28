package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: On, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1509On extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(0);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = context;
        this.T = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                if (((Integer) interfaceC1367Nd1.getValue()) == null) {
                    interfaceC1367Nd1.setValue(Integer.valueOf(R.string.settings_safety_backup_exporting));
                    KX2.d(this.P, null, 0, new C1405Nn(null, this.Q, this.R, this.T, this.S), 3);
                }
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                    interfaceC1367Nd12.setValue(Boolean.TRUE);
                    this.R.setValue(null);
                    KX2.d(this.P, null, 0, new C5065jP1(null, this.R, this.T, this.Q, this.S), 3);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1509On(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(0);
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.S = context;
        this.R = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }
}
