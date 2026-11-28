package defpackage;

import java.util.Map;

/* renamed from: Sf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1893Sf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C2876ag S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1893Sf(C2876ag c2876ag, CS cs, String str) {
        super(2, cs);
        this.R = str;
        this.S = c2876ag;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1893Sf) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1893Sf(this.S, cs, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Boolean valueOf;
        LX2.c(obj);
        Map map = AbstractC0862Ih.a;
        String a = AbstractC0862Ih.a(this.R);
        C2876ag c2876ag = this.S;
        synchronized (c2876ag.c) {
            c2876ag.d();
            boolean z = c2876ag.f.remove(a) != null;
            if (z) {
                c2876ag.e();
            }
            valueOf = Boolean.valueOf(z);
        }
        return valueOf;
    }
}
