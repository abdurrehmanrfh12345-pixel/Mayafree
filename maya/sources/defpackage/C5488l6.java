package defpackage;

import java.util.Map;
import org.json.JSONObject;

/* renamed from: l6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5488l6 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8741y7 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5488l6(C8741y7 c8741y7, int i) {
        super(1);
        this.O = i;
        this.P = c8741y7;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.l0(new C8670xp2(true, AbstractC2422Xh0.f((String) obj)));
                return C0589Fq2.a;
            case 1:
                C8741y7.H(this.P, (byte[]) obj);
                return C0589Fq2.a;
            case 2:
                this.P.k.i((String) obj);
                return C0589Fq2.a;
            case 3:
                C8741y7.H(this.P, (byte[]) obj);
                return C0589Fq2.a;
            case 4:
                return (JSONObject) ((Map) ((C0021Ae2) this.P.e.O).getValue()).get((String) obj);
            default:
                this.P.E0 = ((Number) obj).longValue();
                return C0589Fq2.a;
        }
    }
}
