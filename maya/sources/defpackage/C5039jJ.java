package defpackage;

import java.io.File;

/* renamed from: jJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5039jJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5540lJ R;
    public final /* synthetic */ FI S;
    public final /* synthetic */ File T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5039jJ(C5540lJ c5540lJ, FI fi, File file, String str, CS cs) {
        super(2, cs);
        this.R = c5540lJ;
        this.S = fi;
        this.T = file;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5039jJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5039jJ(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(this.R.h(this.S, this.T, this.U));
    }
}
