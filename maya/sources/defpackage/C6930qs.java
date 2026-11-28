package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: qs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6930qs extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1854Rv0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6930qs(C1854Rv0 c1854Rv0, int i) {
        super(2);
        this.O = i;
        this.P = c1854Rv0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(this.P, null, null, C1589Ph.c().q, to, 48, 4);
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC0699Gs0.a(this.P, null, d.l(C9113zb1.b, 20), 0L, to2, 432, 8);
                }
                return c0589Fq2;
        }
    }
}
