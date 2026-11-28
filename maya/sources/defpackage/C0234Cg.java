package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.List;

/* renamed from: Cg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0234Cg extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0234Cg(InterfaceC1367Nd1 interfaceC1367Nd1, Context context, boolean z) {
        super(1);
        this.O = 4;
        this.P = z;
        this.R = context;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putBoolean;
        switch (this.O) {
            case 0:
                String str = (String) obj;
                if (!this.P) {
                    ((InterfaceC1367Nd1) this.Q).setValue(str);
                    ((InterfaceC1367Nd1) this.R).setValue(null);
                }
                return C0589Fq2.a;
            case 1:
                C6986r52 c6986r52 = (C6986r52) ((List) this.R);
                boolean z = this.P;
                C1995Te1 c1995Te1 = (C1995Te1) this.Q;
                C3095bY c3095bY = new C3095bY(c1995Te1, c6986r52, z);
                c1995Te1.U.a(c3095bY);
                return new C0002Aa(2, c1995Te1, c3095bY);
            case 2:
                M92 m92 = AbstractC2988b70.a;
                AbstractC2988b70.b = true;
                return new C6243o70(this.P, (C6458oz) this.Q, (C2737a70) this.R);
            case 3:
                List list = LC.a;
                ((C9024zF0) obj).p(list.size(), null, new MR0(21, list), new C5802mM(new C2171Uw1(list, this.P, (String) this.Q, (InterfaceC0543Ff0) this.R), true, -632812321));
                return C0589Fq2.a;
            default:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                if (this.P) {
                    ((InterfaceC1367Nd1) this.Q).setValue(bool);
                    SharedPreferences r = C0900Iq1.a.r((Context) this.R);
                    if (r != null && (edit = r.edit()) != null && (putBoolean = edit.putBoolean("enabled", booleanValue)) != null) {
                        putBoolean.apply();
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0234Cg(C1995Te1 c1995Te1, C6986r52 c6986r52, boolean z) {
        super(1);
        this.O = 1;
        this.Q = c1995Te1;
        this.P = z;
        this.R = c6986r52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0234Cg(boolean z, Object obj, Object obj2, int i) {
        super(1);
        this.O = i;
        this.P = z;
        this.Q = obj;
        this.R = obj2;
    }
}
