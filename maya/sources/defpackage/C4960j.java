package defpackage;

import android.content.ContentResolver;
import android.provider.Settings;

/* renamed from: j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4960j extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ ContentResolver S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4960j(ContentResolver contentResolver, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.S = contentResolver;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4960j) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4960j c4960j = new C4960j(this.S, this.T, this.U, this.V, cs);
        c4960j.R = obj;
        return c4960j;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        ContentResolver contentResolver = this.S;
        String str = this.T;
        try {
            rk1 = Boolean.valueOf(Settings.Secure.putString(contentResolver, str, AbstractC6571pQ2.k(Settings.Secure.getString(contentResolver, str), this.U, this.V)));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
