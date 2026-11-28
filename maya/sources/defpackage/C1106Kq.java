package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: Kq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1106Kq extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ float P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1106Kq(float f, float f2) {
        super(2);
        this.O = f;
        this.P = f2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            AbstractC5426kr.a(d.m(C9113zb1.b, this.O, this.P), to, 0);
        }
        return C0589Fq2.a;
    }
}
