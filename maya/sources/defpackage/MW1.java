package defpackage;

import androidx.compose.foundation.layout.d;

/* loaded from: classes.dex */
public final class MW1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AU1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MW1(AU1 au1, int i) {
        super(2);
        this.O = i;
        this.P = au1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        AU1 au1 = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(au1.c, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to, 0, 3072, 122878);
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC0699Gs0.a(AbstractC2842aX1.h(au1.h), null, d.l(C9113zb1.b, 16), 0L, to2, 432, 8);
                }
                return c0589Fq2;
        }
    }
}
