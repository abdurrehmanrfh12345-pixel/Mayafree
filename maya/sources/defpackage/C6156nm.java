package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: nm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6156nm extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6156nm(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6156nm) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6156nm(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C6656pm c6656pm = C6656pm.a;
        String str = AbstractC4084fU2.g(new File(this.R.getFilesDir(), "avatar_catalog.json"), C2085Ub.p0).a;
        if (str == null) {
            return null;
        }
        C4905im c4905im = C4905im.a;
        return C4905im.f(str);
    }
}
