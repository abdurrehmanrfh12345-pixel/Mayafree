package defpackage;

import java.util.List;

/* renamed from: gf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4379gf2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4379gf2(int i, int i2) {
        super(3);
        this.O = i2;
        this.P = i;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                ((Number) obj3).intValue();
                C4128ff2 c4128ff2 = C4128ff2.a;
                c4128ff2.a(0.0f, 3072, 0L, (TO) obj2, CP0.a(C9113zb1.b, new I4((C3627df2) ((List) obj).get(this.P), 29)));
                return C0589Fq2.a;
            default:
                List list = (List) obj;
                TO to = (TO) obj2;
                ((Number) obj3).intValue();
                int size = list.size();
                int i = this.P;
                if (i < size) {
                    C4128ff2.a.a(0.0f, 3072, 0L, to, CP0.a(C9113zb1.b, new I4((C3627df2) list.get(i), 29)));
                }
                return C0589Fq2.a;
        }
    }
}
