package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;

/* renamed from: Gp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0686Gp extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC6168np R;
    public int S;
    public final /* synthetic */ C0894Ip T;
    public final /* synthetic */ BluetoothGattCharacteristic U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0686Gp(C0894Ip c0894Ip, CS cs, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(2, cs);
        this.T = c0894Ip;
        this.U = bluetoothGattCharacteristic;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0686Gp) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0686Gp(this.T, cs, this.U);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002a -> B:5:0x002d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC6168np interfaceC6168np;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            interfaceC6168np = null;
            if (interfaceC6168np == null) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6168np = this.R;
            LX2.c(obj);
            InterfaceC6168np interfaceC6168np2 = (InterfaceC6168np) obj;
            if (!(interfaceC6168np2 instanceof C4917ip) && !((C4917ip) interfaceC6168np2).a) {
                return null;
            }
            if ((interfaceC6168np2 instanceof C5918mp) && TX2.b(((C5918mp) interfaceC6168np2).a, this.U.getUuid())) {
                interfaceC6168np = interfaceC6168np2;
            }
            if (interfaceC6168np == null) {
                C4181ft c4181ft = this.T.c;
                this.R = interfaceC6168np;
                this.S = 1;
                obj = c4181ft.r(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                InterfaceC6168np interfaceC6168np22 = (InterfaceC6168np) obj;
                if (!(interfaceC6168np22 instanceof C4917ip)) {
                }
                if (interfaceC6168np22 instanceof C5918mp) {
                    interfaceC6168np = interfaceC6168np22;
                }
                if (interfaceC6168np == null) {
                    return interfaceC6168np;
                }
            }
        }
    }
}
