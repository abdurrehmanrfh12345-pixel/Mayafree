package defpackage;

import android.content.Context;

/* renamed from: po, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6664po implements InterfaceC0705Gt2, InterfaceC3970f20 {
    public int N;

    @Override // defpackage.InterfaceC3970f20
    public int c(Context context, String str) {
        return this.N;
    }

    @Override // defpackage.InterfaceC3970f20
    public int d(Context context, String str, boolean z) {
        return 0;
    }

    public boolean e(int i, String str) {
        if (i > 0) {
            C0123Be0 c0123Be0 = AbstractC6914qo.a;
            if (i == AbstractC6914qo.c || i == AbstractC6914qo.d) {
                return false;
            }
        }
        return (i > 0 && i == this.N && AbstractC0054An.a(str).a == 1) ? false : true;
    }

    @Override // defpackage.InterfaceC0705Gt2
    public int f() {
        return this.N;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud m(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return abstractC7869ud3;
    }

    @Override // defpackage.InterfaceC0705Gt2
    public int n() {
        return 0;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud o(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return j < ((long) this.N) * 1000000 ? abstractC7869ud : abstractC7869ud2;
    }
}
