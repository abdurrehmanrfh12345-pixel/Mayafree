package defpackage;

import java.io.File;

/* renamed from: fJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4037fJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5540lJ R;
    public final /* synthetic */ File S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4037fJ(C5540lJ c5540lJ, File file, CS cs) {
        super(2, cs);
        this.R = c5540lJ;
        this.S = file;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4037fJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4037fJ(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(this.R.f(this.S));
    }
}
