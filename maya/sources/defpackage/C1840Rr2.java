package defpackage;

import java.io.File;

/* renamed from: Rr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1840Rr2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2360Wr2 R;
    public final /* synthetic */ File S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1840Rr2(C2360Wr2 c2360Wr2, File file, String str, CS cs) {
        super(2, cs);
        this.R = c2360Wr2;
        this.S = file;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1840Rr2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1840Rr2(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C2360Wr2 c2360Wr2 = this.R;
        File file = this.S;
        String k = c2360Wr2.k(file, true);
        if (k == null) {
            return "unreadable";
        }
        String str = this.T;
        if (str != null && !k.equalsIgnoreCase(str)) {
            return "hash";
        }
        int C = AbstractC8195vw.C(c2360Wr2.l(file));
        if (C == 0) {
            return "";
        }
        if (C == 1) {
            return "signer";
        }
        if (C == 2) {
            return "signer-unread";
        }
        throw new RuntimeException();
    }
}
