package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class VX1 extends AbstractC1790Rf0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VX1(Context context, int i) {
        super(1, AbstractC6209nz0.class, "granted", "PermissionsStep$granted(Landroid/content/Context;Ljava/lang/String;)Z", 0);
        this.V = i;
        switch (i) {
            case 1:
                this.W = context;
                super(1, AbstractC6209nz0.class, "granted", "PermissionsStep$granted(Landroid/content/Context;Ljava/lang/String;)Z", 0);
                return;
            default:
                this.W = context;
                return;
        }
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.V) {
            case 0:
                return Boolean.valueOf(RQ2.b(this.W, (String) obj) == 0);
            default:
                return Boolean.valueOf(RQ2.b(this.W, (String) obj) == 0);
        }
    }
}
