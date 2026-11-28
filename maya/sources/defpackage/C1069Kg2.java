package defpackage;

import java.util.List;

/* renamed from: Kg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1069Kg2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ long P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ C2663Zp1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1069Kg2(String str, long j, int i, C2663Zp1 c2663Zp1) {
        super(1);
        this.O = str;
        this.P = j;
        this.Q = i;
        this.R = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long longValue = ((Number) obj).longValue();
        List list = WJ0.a;
        this.R.i(WJ0.a(this.O.length(), (longValue - this.P) * this.Q));
        return C0589Fq2.a;
    }
}
