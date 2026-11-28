package defpackage;

import android.hardware.camera2.CameraManager;

/* loaded from: classes.dex */
public final class V62 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public QG1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ CameraManager U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V62(CameraManager cameraManager, String str, CS cs) {
        super(2, cs);
        this.U = cameraManager;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((V62) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        V62 v62 = new V62(this.U, this.V, cs);
        v62.T = obj;
        return v62;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        QG1 qg1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            qg1 = new Object();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            QG1 qg12 = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            LX2.c(obj);
            qg1 = qg12;
        }
        do {
            boolean d = AbstractC5815mP0.d(interfaceC7329sT);
            String str = this.V;
            CameraManager cameraManager = this.U;
            if (!d) {
                try {
                    cameraManager.setTorchMode(str, false);
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            }
            boolean z = !qg1.N;
            qg1.N = z;
            try {
                cameraManager.setTorchMode(str, z);
            } catch (Throwable unused2) {
            }
            this.T = interfaceC7329sT;
            this.R = qg1;
            this.S = 1;
        } while (AbstractC4040fJ2.d(450L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
