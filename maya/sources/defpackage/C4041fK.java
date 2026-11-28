package defpackage;

import java.io.File;

/* renamed from: fK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4041fK extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ FI S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4041fK(C6544pK c6544pK, FI fi, String str, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = fi;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4041fK) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4041fK(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5540lJ c5540lJ = this.R.f;
        FI fi = this.S;
        File k = c5540lJ.k(fi);
        return Boolean.valueOf(k == null ? false : c5540lJ.h(fi, k, this.T));
    }
}
