package defpackage;

import android.content.SharedPreferences;

/* renamed from: Hn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0785Hn2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0993Jn2 P;
    public final /* synthetic */ C2663Zp1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0785Hn2(C0993Jn2 c0993Jn2, C2663Zp1 c2663Zp1, int i) {
        super(0);
        this.O = i;
        this.P = c0993Jn2;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C0993Jn2 c0993Jn2 = this.P;
        C2663Zp1 c2663Zp1 = this.Q;
        switch (this.O) {
            case 0:
                int h = c2663Zp1.h();
                SharedPreferences.Editor edit = c0993Jn2.b.edit();
                C0161Bn2 c0161Bn2 = C0161Bn2.a;
                edit.putInt("photos", BU2.l(h, 0, 6)).apply();
                return c0589Fq2;
            default:
                int h2 = c2663Zp1.h();
                SharedPreferences.Editor edit2 = c0993Jn2.b.edit();
                C0161Bn2 c0161Bn22 = C0161Bn2.a;
                edit2.putInt("siren_sec", BU2.l(h2, 0, 120)).apply();
                return c0589Fq2;
        }
    }
}
