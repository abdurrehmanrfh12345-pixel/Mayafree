package defpackage;

import java.io.File;

/* renamed from: es0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3927es0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C7680ts0 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3927es0(CS cs, C7680ts0 c7680ts0, String str) {
        super(2, cs);
        this.R = c7680ts0;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3927es0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3927es0(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C7680ts0 c7680ts0 = this.R;
        c7680ts0.getClass();
        return Boolean.valueOf(AbstractC4084fU2.j(new File(c7680ts0.a, "index.json"), this.S));
    }
}
