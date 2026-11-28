package defpackage;

import android.content.Context;

/* renamed from: tg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7632tg0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7632tg0(CS cs, Context context, boolean z) {
        super(2, cs);
        this.S = context;
        this.T = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7632tg0 c7632tg0 = (C7632tg0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7632tg0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7632tg0 c7632tg0 = new C7632tg0(cs, this.S, this.T);
        c7632tg0.R = obj;
        return c7632tg0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            this.S.getSharedPreferences("games_sound", 0).edit().putBoolean("games_sound_on", this.T).apply();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
