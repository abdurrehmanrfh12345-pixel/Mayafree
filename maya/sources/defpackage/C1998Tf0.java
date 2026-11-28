package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: Tf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1998Tf0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1998Tf0(CS cs, Context context, String str) {
        super(2, cs);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1998Tf0 c1998Tf0 = (C1998Tf0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1998Tf0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1998Tf0 c1998Tf0 = new C1998Tf0(cs, this.S, this.T);
        c1998Tf0.R = obj;
        return c1998Tf0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String str = this.T;
        try {
            File file = W5.a;
            W5.b(this.S);
            W5.c(str);
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
