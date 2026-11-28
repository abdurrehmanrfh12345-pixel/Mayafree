package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: ez2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3957ez2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ EnumC4208fz2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3957ez2(Context context, EnumC4208fz2 enumC4208fz2, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = enumC4208fz2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3957ez2 c3957ez2 = (C3957ez2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3957ez2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3957ez2(this.R, this.S, cs);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, QG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3706dz2 c3706dz2 = C3706dz2.a;
        long g = C3706dz2.g();
        ?? obj2 = new Object();
        c3706dz2.h(this.R, false, new C0626Ga((Object) obj2, g, 3));
        if (obj2.N) {
            File file = W5.a;
            AbstractC8195vw.z(new StringBuilder("WAKE health hint shown cause="), this.S.N, " via=card");
        }
        return C0589Fq2.a;
    }
}
