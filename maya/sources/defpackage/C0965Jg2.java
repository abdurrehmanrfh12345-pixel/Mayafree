package defpackage;

import java.util.List;

/* renamed from: Jg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0965Jg2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0965Jg2(C3076bT0 c3076bT0, InterfaceC0543Ff0 interfaceC0543Ff0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c3076bT0;
        this.Q = interfaceC0543Ff0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.R | 1);
                HJ2.b((C3076bT0) this.P, this.Q, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.R | 1);
                HJ2.b((C3076bT0) this.P, this.Q, to, h2);
                return C0589Fq2.a;
        }
    }
}
