package defpackage;

import java.io.File;

/* renamed from: ob, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C6362ob extends AbstractC1790Rf0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int V = 0;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6362ob(InterfaceC7329sT interfaceC7329sT, File file) {
        super(1, AbstractC6209nz0.class, "step", "invokeSuspend$step(Lkotlinx/coroutines/CoroutineScope;Ljava/io/File;Ljava/lang/String;)V", 0);
        this.W = file;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.V) {
            case 0:
                float[] fArr = ((C4329gT0) obj).a;
                GD0 gd0 = (GD0) ((C5783mH0) this.W).d0.getValue();
                if (gd0 != null) {
                    if (!gd0.I()) {
                        gd0 = null;
                    }
                    if (gd0 != null) {
                        gd0.K(fArr);
                    }
                }
                return C0589Fq2.a;
            default:
                C7243s71.x((File) this.W, (String) obj);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6362ob(C5783mH0 c5783mH0) {
        super(1, AbstractC6209nz0.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.W = c5783mH0;
    }
}
