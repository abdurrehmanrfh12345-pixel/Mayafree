package defpackage;

import androidx.camera.core.ImageProcessingUtil;

/* renamed from: iu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4937iu0 implements InterfaceC7374se0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ InterfaceC7188ru0 O;
    public final /* synthetic */ InterfaceC7188ru0 P;

    public /* synthetic */ C4937iu0(InterfaceC7188ru0 interfaceC7188ru0, InterfaceC7188ru0 interfaceC7188ru02, int i) {
        this.N = i;
        this.O = interfaceC7188ru0;
        this.P = interfaceC7188ru02;
    }

    @Override // defpackage.InterfaceC7374se0
    public final void c(InterfaceC7188ru0 interfaceC7188ru0) {
        InterfaceC7188ru0 interfaceC7188ru02 = this.P;
        InterfaceC7188ru0 interfaceC7188ru03 = this.O;
        switch (this.N) {
            case 0:
                int i = ImageProcessingUtil.a;
                if (interfaceC7188ru03 == null || interfaceC7188ru02 == null) {
                    return;
                }
                interfaceC7188ru02.close();
                return;
            default:
                int i2 = ImageProcessingUtil.a;
                if (interfaceC7188ru03 == null || interfaceC7188ru02 == null) {
                    return;
                }
                interfaceC7188ru02.close();
                return;
        }
    }
}
