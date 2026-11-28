package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: hP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4565hP1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4565hP1(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putInt;
        switch (this.O) {
            case 0:
                C0900Iq1.a.s(this.P);
                this.Q.setValue(Boolean.FALSE);
                this.R.setValue(null);
                return C0589Fq2.a;
            default:
                C0900Iq1 c0900Iq1 = C0900Iq1.a;
                int intValue = ((Number) this.Q.getValue()).intValue();
                SharedPreferences r = c0900Iq1.r(this.P);
                if (r != null && (edit = r.edit()) != null && (putInt = edit.putInt("segment_ms", BU2.l(intValue, 80, 400))) != null) {
                    putInt.apply();
                }
                this.R.setValue(null);
                return C0589Fq2.a;
        }
    }
}
