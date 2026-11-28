package defpackage;

import android.content.Context;

/* renamed from: h80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4496h80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ byte[] U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4496h80(Context context, String str, String str2, byte[] bArr, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = str;
        this.T = str2;
        this.U = bArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4496h80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4496h80(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return new Long(VJ2.a(this.R, this.S, this.T, "not_recognised", this.U));
    }
}
