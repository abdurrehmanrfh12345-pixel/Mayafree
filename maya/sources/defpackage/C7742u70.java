package defpackage;

/* renamed from: u70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7742u70 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ C8707xz P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7742u70(boolean z, C8707xz c8707xz, boolean z2, float f, int i) {
        super(2);
        this.O = z;
        this.P = c8707xz;
        this.Q = z2;
        this.R = f;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.S | 1);
        boolean z = this.Q;
        float f = this.R;
        AbstractC8992z70.e(this.O, this.P, z, f, (TO) obj, h);
        return C0589Fq2.a;
    }
}
